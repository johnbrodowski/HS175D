/*
  esp32_nrf24_optical_tx  —  RC243 / HS175D link IMPERSONATOR (replay)
  ====================================================================
  Full RC-free replay: streams the neutral heartbeat, holds OPTICAL, and fires
  the discrete ARM (motor-idle) command — all captured byte-for-byte off the real
  link and confirmed over the air (esp32_nrf24_rc_listen, 2026-07-03).

  Hardware: ESP32 (NodeMCU-32S) + nRF24L01+  (CE=GPIO4, CSN=GPIO5, VSPI, 3V3 + cap).

  LINK (CONFIRMED over the air):
     ADDRESS  = 2F 6D 23 58 A1   (RF24-lib order; = on-air A1 58 23 6D 2F reversed)
     Hop set  = ch 0x19/0x29/0x39/0x49, 2 packets per channel, ~4.4 ms apart
     DataRate = 1 Mbps,  CRC = 16-bit,  AutoAck = OFF,  addr width 5,  payload 10

  FRAMES (exact captures; byte0 is a heartbeat toggle 7E<->7F, checksum tracks it):
     NEUTRAL  : 7E 00 00 00 00 20 00 00 00 B3  /  7F .. 00 .. B4
     OPTICAL  : 7E 00 00 00 00 20 40 00 00 73  /  7F .. 40 .. 74   (byte6=0x40 HELD)
     ARM burst: 9D 00 00 00 00 20 00 00 00 12       (precursor, once)
                FF 00 00 00 00 20 00 00 01 33       (flag frame)
                53 10 02 03 04 05 06 07 08 9F       (motor-idle / arm opcode)

  Serial (115200):
     n / g = stream NEUTRAL (idle, byte6=00)
     o     = stream OPTICAL (byte6=40 held)
     a     = fire the ARM burst once (then resume current neutral/optical stream)
     s     = pause / resume streaming
     ?     = radio details

  ⚠ SAFETY: this arms a real drone. PROPS OFF, drone secured, before pressing 'a'.
*/

#include <SPI.h>
#include "RF24.h"
#include "printf.h"

RF24 radio(4, 5);                 // CE=GPIO4, CSN=GPIO5

// CONTROL address — CONFIRMED over the air 2026-07-03 (RXed live RC packets on reversed pipe).
static const uint8_t LINK_ADDR[5] = { 0x2F, 0x6D, 0x23, 0x58, 0xA1 };
// BIND address — READ DIRECTLY off the RC's power-on config via the SPI tap 2026-07-04:
// the TX_ADDR write "30 AB AC AD AE AF" precedes the bind sweep. THIS is the address the
// waiting/unpaired drone listens on for the "here I am" shout. (Written LSB-first = array order.)
static const uint8_t BIND_ADDR[5] = { 0xAB, 0xAC, 0xAD, 0xAE, 0xAF };

static const uint8_t HOP[]        = { 0x19, 0x29, 0x39, 0x49 };
static const uint8_t N_HOP        = sizeof(HOP);
static const uint8_t  PKTS_PER_CH = 2;
static const uint16_t PKT_US      = 4400;

// exact 10-byte frames (index [0]=heartbeat 7E, [1]=heartbeat 7F)
static const uint8_t NEUTRAL[2][10] = {
  { 0x7E,0x00,0x00,0x00,0x00,0x20,0x00,0x00,0x00,0xB3 },
  { 0x7F,0x00,0x00,0x00,0x00,0x20,0x00,0x00,0x00,0xB4 },
};
static const uint8_t OPTICAL[2][10] = {
  { 0x7E,0x00,0x00,0x00,0x00,0x20,0x40,0x00,0x00,0x73 },
  { 0x7F,0x00,0x00,0x00,0x00,0x20,0x40,0x00,0x00,0x74 },
};
static const uint8_t ARM_PRE[10] = { 0x9D,0x00,0x00,0x00,0x00,0x20,0x00,0x00,0x00,0x12 };
static const uint8_t ARM_FLAG[10]= { 0xFF,0x00,0x00,0x00,0x00,0x20,0x00,0x00,0x01,0x33 };
static const uint8_t ARM_CMD[10] = { 0x53,0x10,0x02,0x03,0x04,0x05,0x06,0x07,0x08,0x9F };

// COLD-START BIND handshake (what the RC does at power-on). Same LINK_ADDR, but on
// the bind channels 09/20/30/40. Captured off the cold-boot SPI (rc_spi_config.sr).
static const uint8_t BIND_HOP[]  = { 0x09, 0x20, 0x30, 0x40 };
static const uint8_t N_BIND      = sizeof(BIND_HOP);
static const uint8_t BIND_ANN[10]= { 0xA1,0x58,0x23,0x6D,0x2F,0xAA,0xAA,0xBB,0xB1,0xE7 }; // address announce
static const uint8_t BIND_ALT[10]= { 0x0A,0x1A,0x2A,0x3A,0x12,0x22,0x32,0x42,0xB1,0x46 }; // interspersed

bool opticalMode = false;         // false=neutral, true=optical (byte6=40)
bool streaming   = false;         // control stream on/off
bool binding     = false;         // continuous cold-start bind on/off
bool coldStart   = false;         // act like a remote that just turned on: bind + control interleaved
uint8_t hb       = 0;             // heartbeat toggle 0/1

void configureRadio() {
  radio.setAddressWidth(5);
  radio.setDataRate(RF24_1MBPS);
  radio.setCRCLength(RF24_CRC_16);
  radio.setAutoAck(false);
  radio.setRetries(0, 0);
  radio.setPayloadSize(10);
  radio.setPALevel(RF24_PA_HIGH);
  radio.disableDynamicPayloads();
  radio.openWritingPipe(LINK_ADDR);
  radio.stopListening();
}

// send one 10-byte frame on the current hop channel, advance heartbeat
void tx(const uint8_t* f) { radio.write(f, 10); }

// Emulate one RC hop cycle streaming the current mode's frame.
void streamHopCycle() {
  radio.openWritingPipe(LINK_ADDR);        // control goes to the CONTROL address
  for (uint8_t h = 0; h < N_HOP; h++) {
    radio.setChannel(HOP[h]);
    for (uint8_t p = 0; p < PKTS_PER_CH; p++) {
      const uint8_t* f = opticalMode ? OPTICAL[hb] : NEUTRAL[hb];
      tx(f);
      hb ^= 1;
      delayMicroseconds(PKT_US);
    }
  }
}

// Fire the discrete ARM burst across the hop set (precursor once, then flag/cmd pairs).
void fireArmBurst() {
  Serial.println("ARM burst -> drone (PROPS OFF!)");
  for (uint8_t h = 0; h < N_HOP; h++) { radio.setChannel(HOP[h]); tx(ARM_PRE); delayMicroseconds(PKT_US); }
  for (uint8_t rep = 0; rep < 6; rep++) {
    for (uint8_t h = 0; h < N_HOP; h++) {
      radio.setChannel(HOP[h]);
      tx(ARM_FLAG); delayMicroseconds(PKT_US);
      tx(ARM_CMD);  delayMicroseconds(PKT_US);
    }
  }
}

// ---- BRUTE-FORCE pairing scan -------------------------------------------------
// Walk candidate bind addresses with AUTO-ACK ON. If the drone is listening on one
// (with EN_AA), radio.write() returns true = ACK = we found it. Also watch the drone
// LED for the RED pairing flash during each candidate's window.
struct Cand { const char* name; uint8_t addr[5]; };
static Cand CANDS[] = {
  { "E7E7E7E7E7",     { 0xE7,0xE7,0xE7,0xE7,0xE7 } },
  { "C2C2C2C2C2",     { 0xC2,0xC2,0xC2,0xC2,0xC2 } },
  { "A1 58 23 6D 2F", { 0xA1,0x58,0x23,0x6D,0x2F } },
  { "2F 6D 23 58 A1", { 0x2F,0x6D,0x23,0x58,0xA1 } },
};
static const uint8_t N_CANDS = sizeof(CANDS)/sizeof(CANDS[0]);
// channels to try: bind sweep + control hop
static const uint8_t SCAN_CH[] = { 0x09,0x20,0x30,0x40, 0x19,0x29,0x39,0x49 };
static const uint8_t N_SCAN_CH = sizeof(SCAN_CH);

void bruteForce() {
  Serial.println("\n=== BRUTE-FORCE pairing scan (auto-ack ON) — watch drone LED for RED ===");
  radio.setAutoAck(true);
  radio.setRetries(2, 5);
  for (uint8_t c = 0; c < N_CANDS; c++) {
    radio.openWritingPipe(CANDS[c].addr);
    Serial.printf("[%u/%u] trying addr %-16s ", c+1, N_CANDS, CANDS[c].name);
    uint32_t acks = 0, tries = 0;
    uint32_t end = millis() + 2500;            // ~2.5s per candidate so you can see the LED
    while (millis() < end) {
      for (uint8_t k = 0; k < N_SCAN_CH; k++) {
        radio.setChannel(SCAN_CH[k]);
        if (radio.write(BIND_ANN, 10)) acks++;  tries++;
        if (radio.write(BIND_ALT, 10)) acks++;  tries++;
      }
    }
    Serial.printf("-> ACKs %lu / %lu%s\n", (unsigned long)acks, (unsigned long)tries,
                  acks ? "   <<< SOMETHING ACKED — likely the drone!" : "");
  }
  radio.setAutoAck(false);
  configureRadio();
  Serial.println("=== scan done. If the LED flashed RED on a candidate, that's the bind address. ===");
}

// One pass of the bind sweep (ch 09/20/30/40). Called repeatedly while binding=true
// so the announce is ALWAYS on-air — the drone's power-on listen window can't miss it.
void bindSweepOnce() {
  radio.openWritingPipe(BIND_ADDR);        // bind announce goes to the DEFAULT address
  for (uint8_t h = 0; h < N_BIND; h++) {
    radio.setChannel(BIND_HOP[h]);
    radio.write(BIND_ALT, 10); delayMicroseconds(PKT_US);   // interspersed frame
    radio.write(BIND_ANN, 10); delayMicroseconds(PKT_US);   // address announce
    radio.write(BIND_ANN, 10); delayMicroseconds(PKT_US);
  }
}

void setup() {
  Serial.begin(115200);
  while (!Serial) {}
  printf_begin();
  if (!radio.begin()) { Serial.println("radio NOT responding - check 3V3/cap/GND/wiring"); while (1) {} }
  configureRadio();
  radio.printDetails();
  Serial.println("\nHS175D impersonator (addr 2F 6D 23 58 A1).");
  Serial.println("  COLD START (no RC): press 'c', THEN power the drone on. Watch for RED blink = paired to US.");
  Serial.println("  After it pairs (back to green), press n/o/a to control.");
  Serial.println("  c=COLD START(bind+control)  x=BRUTE-FORCE pair scan  b=bind-only  n/g=neutral  o=optical  a=ARM burst  s=pause");
  Serial.println("  >>> PROPS OFF before 'a' <<<");
}

void loop() {
  if (coldStart) {                         // impersonate a remote that just powered on:
    bindSweepOnce();                       //   announce on the bind channels, then
    for (uint8_t i = 0; i < 3; i++) streamHopCycle();  // stream control on the hop channels
  }
  else if (binding)   bindSweepOnce();     // continuous cold-start bind (drone can't miss it)
  else if (streaming) streamHopCycle();    // control stream

  if (Serial.available()) {
    switch (Serial.read()) {
      case 'c': coldStart = true; binding = false; streaming = false;
                Serial.println("-> COLD START (bind+control like a fresh remote). Now power the DRONE on; watch for RED blink = paired."); break;
      case 'b': binding = true;  coldStart = false; streaming = false;
                Serial.println("-> CONTINUOUS BIND (ch 09/20/30/40). Power drone on; when it links press n/o."); break;
      case 'o': binding = false; coldStart = false; streaming = true; opticalMode = true;
                Serial.println("-> CONTROL / OPTICAL (byte6=40 held)"); break;
      case 'g':
      case 'n': binding = false; coldStart = false; streaming = true; opticalMode = false;
                Serial.println("-> CONTROL / NEUTRAL"); break;
      case 'a': fireArmBurst(); break;
      case 'x': coldStart = false; binding = false; streaming = false; bruteForce(); break;
      case 's': streaming = !streaming; binding = false; coldStart = false; Serial.print("stream "); Serial.println(streaming?"ON":"OFF"); break;
      case '?': radio.printDetails(); break;
      default: break;
    }
  }
}
