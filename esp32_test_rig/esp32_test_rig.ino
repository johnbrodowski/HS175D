/*
 *  ESP32 multi-protocol test rig - for exercising the HS175D_MAUI app's
 *  Network and Serial tabs without needing separate hardware per protocol.
 *  NOT drone-related - this is a standalone echo/heartbeat target.
 *
 *  Three channels, all doing the same thing:
 *    - WiFi:      ESP32 hosts its own AP + a TCP echo server on port 8080.
 *    - Bluetooth: Classic SPP, device name below. Only compiles/runs on
 *                 chips with Classic BT hardware (original ESP32 / WROOM32).
 *                 ESP32-S2/S3/C3 have no Classic BT radio (BLE only), so
 *                 this section is skipped automatically on those chips -
 *                 no board/partition setting can change that, it's a
 *                 hardware limit. WiFi and Serial still work fine there.
 *    - Serial:    USB, 115200 baud.
 *
 *  Whatever you send on any channel gets echoed straight back on that same
 *  channel, and all active channels also print a "beat N" line once a
 *  second so you can confirm data is flowing without typing anything.
 *
 *  NOTE on the Serial/USB channel: most classic ESP32 dev boards (WROOM32)
 *  use an onboard CP2102/CH340 USB-UART bridge chip, not native USB CDC.
 *  The MAUI app's Serial tab currently only speaks CDC-ACM, so on a WROOM32
 *  board the USB serial channel here works fine in Arduino's own Serial
 *  Monitor, but the phone app won't be able to connect to it yet. On an
 *  ESP32-S2/S3 with "USB CDC On Boot" enabled and "USB Mode" set to
 *  "Hardware CDC and JTAG", it presents as proper CDC-ACM and the phone
 *  app's Serial tab will work.
 *
 *  Board: ESP32 Dev Module (Classic BT + WiFi + Serial) or ESP32-S2/S3
 *  (WiFi + Serial, no Bluetooth) via Arduino IDE's ESP32 boards package.
 *  No extra libraries needed - WiFi.h and BluetoothSerial.h ship with the
 *  ESP32 Arduino core.
 */

#include <WiFi.h>

#if defined(CONFIG_BT_ENABLED) && defined(CONFIG_BLUEDROID_ENABLED)
#define HAVE_BT_SERIAL 1
#include "BluetoothSerial.h"
#else
#define HAVE_BT_SERIAL 0
#endif

// ---- WiFi AP + TCP echo server ----
static const char *AP_SSID = "ESP32-Test";
static const char *AP_PASS = "12345678";   // 8+ chars required by softAP
static const uint16_t TCP_PORT = 8080;

// ---- also join the real LAN, so the Android EMULATOR (which has no real WiFi radio and can't
// join the AP above) can reach this board by its normal LAN IP through its NAT. Physical phones
// can keep using the AP_SSID above instead - fill these in with your actual home WiFi. ----
static const char *STA_SSID = "NTGR_ACE7";
static const char *STA_PASS = "d436UoP6";

WiFiServer tcpServer(TCP_PORT);
WiFiClient tcpClient;

// ---- Bluetooth SPP (classic-BT chips only) ----
#if HAVE_BT_SERIAL
BluetoothSerial SerialBT;
#endif

unsigned long lastBeat = 0;
uint32_t beatCount = 0;
unsigned long lastIpPrint = 0;

void setup() {
  Serial.begin(115200);
  delay(300);
  Serial.println("\nESP32 test rig booting...");

  WiFi.mode(WIFI_AP_STA);
  WiFi.softAP(AP_SSID, AP_PASS);
  Serial.printf("WiFi AP \"%s\" up. Physical phone -> join that SSID, then connect to %s : %u\n",
                AP_SSID, WiFi.softAPIP().toString().c_str(), TCP_PORT);

  WiFi.begin(STA_SSID, STA_PASS);
  Serial.printf("Joining LAN \"%s\" (for the Android emulator, which can't join the AP above)...\n", STA_SSID);
  unsigned long staStart = millis();
  while (WiFi.status() != WL_CONNECTED && millis() - staStart < 15000) {
    delay(250);
    Serial.print(".");
  }
  if (WiFi.status() == WL_CONNECTED) {
    Serial.printf("\nJoined LAN. Emulator app Network tab -> connect to %s : %u\n",
                  WiFi.localIP().toString().c_str(), TCP_PORT);
  } else {
    Serial.println("\nLAN join failed/timed out - check STA_SSID/STA_PASS. AP mode still works for a real phone.");
  }

  tcpServer.begin();

#if HAVE_BT_SERIAL
  SerialBT.begin("ESP32-Test");
  Serial.println("Bluetooth SPP \"ESP32-Test\" up - pair, then open a serial connection to it.");
#else
  Serial.println("Bluetooth: not available on this chip (no Classic BT radio) - skipped.");
#endif

  Serial.println("USB serial echo ready at 115200.");
  Serial.println("All active channels echo input and print a heartbeat once a second.\n");
}

void loop() {
  // reprint both IPs every 10s to Serial - so opening the Serial Monitor at any time (not just
  // right at boot) still tells you where to point the app's Network tab, no reboot needed.
  if (millis() - lastIpPrint >= 10000) {
    lastIpPrint = millis();
    Serial.printf("[IP] AP %s : %u (physical phone)   STA %s : %u (emulator/LAN)%s\n",
                  WiFi.softAPIP().toString().c_str(), TCP_PORT,
                  WiFi.localIP().toString().c_str(), TCP_PORT,
                  WiFi.status() == WL_CONNECTED ? "" : "  [STA not connected]");
  }

  // accept a new TCP client if we don't have one
  if (!tcpClient || !tcpClient.connected()) {
    WiFiClient incoming = tcpServer.available();
    if (incoming) {
      tcpClient = incoming;
      Serial.println("TCP client connected");
    }
  }

  // ---- USB serial: echo ----
  while (Serial.available()) {
    int c = Serial.read();
    Serial.write(c);
  }

  // ---- WiFi TCP: echo ----
  if (tcpClient && tcpClient.connected()) {
    while (tcpClient.available()) {
      int c = tcpClient.read();
      tcpClient.write((uint8_t)c);
    }
  }

#if HAVE_BT_SERIAL
  // ---- Bluetooth SPP: echo ----
  while (SerialBT.available()) {
    int c = SerialBT.read();
    SerialBT.write((uint8_t)c);
  }
#endif

  // ---- heartbeat, once a second, on all active channels ----
  if (millis() - lastBeat >= 1000) {
    lastBeat = millis();
    beatCount++;
    char line[24];
    snprintf(line, sizeof(line), "beat %lu\n", (unsigned long)beatCount);

    Serial.print(line);
    if (tcpClient && tcpClient.connected()) tcpClient.print(line);
#if HAVE_BT_SERIAL
    if (SerialBT.hasClient()) SerialBT.print(line);
#endif
  }
}
