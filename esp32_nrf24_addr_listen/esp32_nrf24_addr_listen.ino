/*
  esp32_nrf24_addr_listen — addressed receive on the real RC link
  ================================================================
  Ground-truth address recovered from the promiscuous air capture (scan_logs/,
  2026-07-02): the RC link uses address 0A C1 1B 69 at 1 Mbps. This sketch does a
  PROPER addressed receive (not promiscuous), so packets come out clean/aligned.

  Two features for the two-board workflow:
   1. START-ON-CONNECT — it does NOT capture until the host opens the serial port.
      The C# Serial Monitor sends a wake byte on connect; we wait for it. (Requires
      DTR/RTS off on the host side so the board isn't reset — the app already does this.)
   2. PER-UNIT PARAMS — set CHANNEL + ADDR_REVERSED below so two boards split the job:
        - Board A: CHANNEL 25, ADDR_REVERSED 0   (forward address, first hop channel)
        - Board B: CHANNEL 41, ADDR_REVERSED 0   (cover a second hop channel)
      or, to resolve byte order fast, run both on ch25 with A=0 and B=1.

  Print-on-change: the link's beacon is static, so we only print when the packet
  changes — stick moves and mode toggles jump right out.

  Hardware: ESP32 DevKit v1 + nRF24L01+  (CE=GPIO4 / D4, CSN=GPIO5 / D5,
            SCK=D18, MISO=D19, MOSI=D23, VCC=3V3 + cap).
*/

#include <SPI.h>
#include "RF24.h"

#define CHANNEL        25     // 0x19; try 41 / 57 / 73 (0x29/39/49) on the 2nd board
#define ADDR_REVERSED   0     // 0 = 0A C1 1B 69 ; 1 = reversed 69 1B C1 0A

RF24 radio(4, 5);
uint8_t addrF[4] = { 0x0A, 0xC1, 0x1B, 0x69 };
uint8_t addrR[4] = { 0x69, 0x1B, 0xC1, 0x0A };
uint8_t last[18];
bool armed = false;

void cfg() {
  radio.setChannel(CHANNEL);
  radio.setDataRate(RF24_1MBPS);
  radio.setAutoAck(false);
  radio.disableCRC();                 // accept by address only
  radio.setAddressWidth(4);
  radio.setPayloadSize(18);
  radio.openReadingPipe(1, ADDR_REVERSED ? addrR : addrF);
}

void setup() {
  Serial.begin(115200);
  radio.begin();
  cfg();
  // Intentionally NOT calling startListening() yet — hold until the host connects.
  Serial.println("addr_listen ready — waiting for host to open the serial port…");
}

void loop() {
  if (!armed) {
    if (Serial.available()) {                 // host opened the port + sent the wake byte
      while (Serial.available()) Serial.read();
      radio.startListening();
      armed = true;
      memset(last, 0, sizeof(last));
      Serial.print("STARTED  ch="); Serial.print(CHANNEL);
      Serial.print("  addr="); Serial.println(ADDR_REVERSED ? "69 1B C1 0A" : "0A C1 1B 69");
    }
    return;
  }

  if (radio.available()) {
    uint8_t b[18]; radio.read(b, 18);
    if (memcmp(b, last, 18) != 0) {           // print only on change
      memcpy(last, b, 18);
      for (int i = 0; i < 18; i++) { if (b[i] < 16) Serial.print('0'); Serial.print(b[i], HEX); Serial.print(' '); }
      Serial.println();
    }
  }
}
