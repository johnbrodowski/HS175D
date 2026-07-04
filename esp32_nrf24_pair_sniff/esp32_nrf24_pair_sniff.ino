/*
  esp32_nrf24_pair_sniff — dual-node promiscuous capture of the PAIRING exchange
  =============================================================================
  Goal: catch the DRONE's half of the bind handshake. Our impersonator's one-way
  announce doesn't reliably pair, so pairing is likely TWO-WAY — the drone replies
  on its own (unknown) address and the real RC confirms. Promiscuous mode (no CRC,
  short address, preamble match) catches packets from ANY address, so it can reveal
  drone-originated packets we've never seen.

  Run on BOTH ESP32+nRF24 boards, changing NODE per board:
     NODE 0 -> bind channels 09/20/30/40, preamble 0xAA
     NODE 1 -> hop  channels 19/29/39/49, preamble 0x55
  Between them they cover both bands and both preamble halves during one real pair.

  PROCEDURE: start both sniffers -> power the DRONE on (it waits ~30s to pair) ->
  power the REAL RC on -> let them pair. Watch both serial outputs. Any packet that
  is NOT the RC's known frames (7E../A1 58 23 6D 2F../25../A0..) is the drone talking.

  Hardware: ESP32 + nRF24L01+, CE=GPIO4, CSN=GPIO5.
*/

#include <SPI.h>
#include "RF24.h"
#include "printf.h"

// ===== set per board =====
#define NODE 0
// =========================

RF24 radio(4, 5);

// Both nodes watch the BIND channels (where the power-on "here I am" shout lives);
// they differ only by preamble, so whichever first-address-bit the shout uses, one catches it.
#if NODE == 0
  static const uint8_t CHANS[] = { 0x09, 0x20, 0x30, 0x40 };
  static const uint8_t PREAMBLE = 0xAA;
  static const char* NODE_NAME = "NODE0 bind AA";
#else
  static const uint8_t CHANS[] = { 0x09, 0x20, 0x30, 0x40 };
  static const uint8_t PREAMBLE = 0x55;
  static const char* NODE_NAME = "NODE1 bind 55";
#endif
static const uint8_t N_CH = sizeof(CHANS);

uint8_t buf[32];

void promiscOn(uint8_t ch) {
  radio.setChannel(ch);
  radio.setDataRate(RF24_1MBPS);
  radio.setAutoAck(false);
  radio.disableCRC();
  radio.setAddressWidth(3);
  radio.openReadingPipe(0, PREAMBLE);   // preamble-match trick catches raw packets
  radio.startListening();
}

void setup() {
  Serial.begin(115200);
  while (!Serial) {}
  printf_begin();
  if (!radio.begin()) { Serial.println("radio NOT responding - check 3V3/cap/GND/wiring"); while (1) {} }
  radio.setPayloadSize(32);
  promiscOn(CHANS[0]);
  Serial.printf("\n%s — promiscuous. Start me, then power DRONE, then RC. Non-RC bytes = drone.\n", NODE_NAME);
}

void loop() {
  // hop across this node's channel set so we don't miss whichever the drone replies on
  static uint8_t ci = 0;
  static uint32_t lastHop = 0;
  if (millis() - lastHop > 60) { lastHop = millis(); ci = (ci + 1) % N_CH; radio.setChannel(CHANS[ci]); }

  if (radio.available()) {
    radio.read(buf, 32);
    Serial.printf("[%s ch=0x%02X] ", NODE_NAME, CHANS[ci]);
    for (int i = 0; i < 16; i++) Serial.printf("%02X ", buf[i]);   // first 16 bytes is plenty
    Serial.println();
  }
}
