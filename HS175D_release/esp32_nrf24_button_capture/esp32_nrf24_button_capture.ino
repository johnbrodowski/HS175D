/*
  esp32_nrf24_button_capture — free-form live capture, prints only on change
  ============================================================================
  Same confirmed control-link config as esp32_nrf24_rc_listen.ino (addr A1 58 23 6D 2F
  both byte orders, hop 19/29/39/49, 1 Mbps, CRC-16, AutoAck off, 10-byte payload).

  No checklist, no timing, no serial input. Just runs continuously and prints a line
  every time the received payload differs from the previous one — press any stick,
  button, or combination in any order and only the actual changes show up. Changed
  bytes vs. the previous printed line are shown in [brackets], same layout as
  rc_listen.ino: "(b0 b1 b2 b3 b4 b5 CMD b7 b8 CK)".

  Plain loop()-based polling (no multi-second busy-wait), so it doesn't hit the
  idle-task watchdog reboot that an earlier busy-loop version of this sketch did.

  Hardware: ESP32 (NodeMCU-32S) + nRF24L01+, CE=GPIO4, CSN=GPIO5, VSPI, 3V3 + cap.
*/

#include <SPI.h>
#include "RF24.h"
#include "printf.h"

RF24 radio(4, 5);

static const uint8_t ADDR_FWD[5] = { 0xA1, 0x58, 0x23, 0x6D, 0x2F };
static const uint8_t ADDR_REV[5] = { 0x2F, 0x6D, 0x23, 0x58, 0xA1 };
static const uint8_t HOP[] = { 0x19, 0x29, 0x39, 0x49 };
static const uint8_t N_HOP = sizeof(HOP);

uint8_t last[10];
bool haveLast = false;
uint8_t hopIdx = 0;
uint32_t lastHop = 0;

void applyAddr() {
  radio.openReadingPipe(1, ADDR_FWD);
  radio.openReadingPipe(0, ADDR_REV);
}

void setup() {
  Serial.begin(115200);
  while (!Serial) {}
  printf_begin();
  if (!radio.begin()) { Serial.println("radio NOT responding - check 3V3/cap/wiring"); while (1) {} }

  radio.setAddressWidth(5);
  radio.setDataRate(RF24_1MBPS);
  radio.setCRCLength(RF24_CRC_16);
  radio.setAutoAck(false);
  radio.setPayloadSize(10);
  radio.disableDynamicPayloads();
  applyAddr();
  radio.setChannel(HOP[0]);
  radio.startListening();

  Serial.println("\nLIVE CAPTURE — addr A1 58 23 6D 2F, 4-ch hop, 1Mbps, CRC16, no-ACK");
  Serial.println("Prints only when the payload changes. Press anything, any combo, any order.\n");
}

// resting throttle heartbeat: b0 dithers 7E/7F while every other field sits at center.
// harmless, but toggling forever makes it print on every single packet — filter it out.
bool isIdleDither(const uint8_t* b) {
  return (b[0] == 0x7E || b[0] == 0x7F) &&
         b[1] == 0 && b[2] == 0 && b[3] == 0 && b[4] == 0 &&
         b[5] == 0x20 && b[6] == 0 && b[7] == 0 && b[8] == 0;
}

void loop() {
  if (millis() - lastHop > 120) { lastHop = millis(); hopIdx = (hopIdx + 1) % N_HOP; radio.setChannel(HOP[hopIdx]); }

  if (radio.available()) {
    uint8_t buf[10];
    radio.read(buf, 10);
    if (isIdleDither(buf)) {
      memcpy(last, buf, 10);   // keep tracking silently, just don't print
      haveLast = true;
    } else if (!haveLast || memcmp(buf, last, 10) != 0) {
      for (int i = 0; i < 10; i++) {
        bool chg = haveLast && buf[i] != last[i];
        Serial.printf(chg ? "[%02X]" : " %02X ", buf[i]);
      }
      Serial.println("  (b0 b1 b2 b3 b4 b5 CMD b7 b8 CK)");
      memcpy(last, buf, 10);
      haveLast = true;
    }
  }
}
