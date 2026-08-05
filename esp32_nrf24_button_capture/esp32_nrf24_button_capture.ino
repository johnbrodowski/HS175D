/*
  esp32_nrf24_button_capture — fully automatic, timed capture of every RC button/control
  =========================================================================================
  Same confirmed control-link config as esp32_nrf24_rc_listen.ino (addr A1 58 23 6D 2F
  both byte orders, hop 19/29/39/49, 1 Mbps, CRC-16, AutoAck off, 10-byte payload).

  No serial input needed. It just runs through CHECKLIST[] below on its own:
    1. Announces the next item and waits PREP_MS (get to the control).
    2. Captures for CAPTURE_MS, printing only payloads that differ from the pre-press
       baseline, changed bytes in [brackets] — same layout as rc_listen.ino's
       "(b0 b1 b2 b3 b4 b5 CMD b7 b8 CK)".
    3. Moves to the next item automatically. Loops back to the start when the list ends.

  Edit CHECKLIST[] to match the real RC's actual buttons/switches before running.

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

// Edit this to match the real RC's actual buttons/switches — just a starting checklist.
static const char* CHECKLIST[] = {
  "roll_right", "roll_left", "pitch_forward", "pitch_back",
  "throttle_up", "throttle_down", "yaw_left", "yaw_right",
  "flip", "headless_on", "headless_off", "return_to_home",
  "speed_low", "speed_mid", "speed_high",
  "photo", "video", "calibrate_trim", "emergency_stop"
};
static const uint8_t N_CHECK = sizeof(CHECKLIST) / sizeof(CHECKLIST[0]);

static const uint32_t PREP_MS = 2000;      // time to get to the control after the announce
static const uint32_t CAPTURE_MS = 2000;   // how long it logs for

uint8_t baseline[10];
bool haveBaseline = false;
uint8_t hopIdx = 0;
uint32_t lastHop = 0;

void applyAddr() {
  radio.openReadingPipe(1, ADDR_FWD);
  radio.openReadingPipe(0, ADDR_REV);
}

void hopIfDue() {
  if (millis() - lastHop > 120) { lastHop = millis(); hopIdx = (hopIdx + 1) % N_HOP; radio.setChannel(HOP[hopIdx]); }
}

// drains radio without printing, keeps baseline current
void quietWindow(uint32_t ms) {
  uint32_t start = millis();
  while (millis() - start < ms) {
    hopIfDue();
    if (radio.available()) {
      uint8_t buf[10];
      radio.read(buf, 10);
      memcpy(baseline, buf, 10);
      haveBaseline = true;
    }
    yield();   // starve-the-idle-task fix: avoids the ~5s idle-watchdog panic/reboot
  }
}

void captureWindow(const char* label) {
  Serial.printf("===> CAPTURING \"%s\" now (%lums)\n", label, (unsigned long)CAPTURE_MS);
  uint8_t last[10];
  bool haveLast = false;
  uint32_t start = millis();
  while (millis() - start < CAPTURE_MS) {
    hopIfDue();
    if (radio.available()) {
      uint8_t buf[10];
      radio.read(buf, 10);
      if (!haveLast || memcmp(buf, last, 10) != 0) {
        Serial.print("    ");
        for (int i = 0; i < 10; i++) {
          bool chg = haveBaseline && buf[i] != baseline[i];
          Serial.printf(chg ? "[%02X]" : " %02X ", buf[i]);
        }
        Serial.println("  (b0 b1 b2 b3 b4 b5 CMD b7 b8 CK)");
        memcpy(last, buf, 10);
        haveLast = true;
      }
    }
    yield();   // same idle-watchdog fix as quietWindow()
  }
  if (haveLast) { memcpy(baseline, last, 10); haveBaseline = true; }
  Serial.printf("---- done: \"%s\" ----\n\n", label);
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

  Serial.println("\nBUTTON CAPTURE (auto/timed) — addr A1 58 23 6D 2F, 4-ch hop, 1Mbps, CRC16, no-ACK");
  Serial.printf("PREP %lums, CAPTURE %lums per item, %u items, then loops.\n\n", (unsigned long)PREP_MS, (unsigned long)CAPTURE_MS, N_CHECK);
  quietWindow(1000);   // settle baseline before the first item
}

void loop() {
  for (uint8_t i = 0; i < N_CHECK; i++) {
    Serial.printf(">> [%u/%u] get ready: \"%s\"\n", i + 1, N_CHECK, CHECKLIST[i]);
    quietWindow(PREP_MS);
    captureWindow(CHECKLIST[i]);
  }
  Serial.println("==== checklist complete, looping back to the start ====\n");
}
