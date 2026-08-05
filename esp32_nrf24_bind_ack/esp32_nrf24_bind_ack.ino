/*
  esp32_nrf24_bind_ack — act as the drone using hardware Auto-Ack, no reply payload known
  ==========================================================================================
  We don't know the drone's real bind-reply protocol (see esp32_nrf24_pair_sniff.ino —
  its capture of that reply "isn't recorded as resolved"). This sketch sidesteps that: it
  opens the RC's confirmed cold-boot bind address (TX_ADDR AB AC AD AE AF, from the SPI
  capture in dumps/rc_boot_config) as an RX pipe with the nRF24's Enhanced ShockBurst
  Auto-Ack turned ON. The radio hardware then auto-transmits an empty ACK back to the RC
  the instant it receives any valid packet on that address/channel — no software-crafted
  reply required. If the real RC treats that bare hardware ACK as "found a drone" and
  completes pairing (LED goes solid, or it moves on to streaming control), we've bound
  without ever knowing the true reply payload.

  Watches BOTH byte orders (forward AB AC AD AE AF on pipe0, reversed AF AE AD AC AB on
  pipe1) across the 4 bind channels — 2026-08-04 pair_sniff capture confirmed the on-air
  order is AF AE AD AC AB, matching pipe0's RF24-lib-order config, same relationship
  already established for the control-link address.

  2026-08-04 update: the RC's own boot-config capture shows EN_AA (Auto-Ack) OFF on the
  RC's transmitter, so it likely never opens an RX window for our hardware ACK at all —
  that alone probably isn't enough. Added a SOFTWARE echo-back: the instant we receive a
  bind packet, we flip to TX and immediately write the identical payload back out on the
  same address, on the same channel, before resuming listening. We don't know the real
  drone reply protocol (that's still open research — see esp32_nrf24_pair_sniff.ino), so
  this is a best-guess "I heard you" rather than a confirmed-correct reply. Also dropped
  hop dwell to 60ms (matching pair_sniff's proven-working cadence) since the previous
  120ms dwell caught nothing during a real cold-boot test.

  Hardware: ESP32 (NodeMCU-32S) + nRF24L01+, CE=GPIO4, CSN=GPIO5, VSPI, 3V3 + cap.
  Auto-Ack requires CRC enabled (CRC-16, matching the RC's known link params).

  PROCEDURE: flash + open serial, power this board first, THEN cold-boot the RC next to
  it. Watch for any received bind packets (should match the known BIND_ANN/BIND_ALT
  shapes) and watch the RC itself for any pairing indication. There's no serial-side way
  to confirm the RC accepted the reply — ACK/handshake success is only observable from
  the RC's own side (LED/behavior), same as every other tool in this set.
*/

#include <SPI.h>
#include "RF24.h"
#include "printf.h"

RF24 radio(4, 5);                 // CE=GPIO4, CSN=GPIO5

static const uint8_t ADDR_FWD[5] = { 0xAB, 0xAC, 0xAD, 0xAE, 0xAF };
static const uint8_t ADDR_REV[5] = { 0xAF, 0xAE, 0xAD, 0xAC, 0xAB };

static const uint8_t CHANS[] = { 0x09, 0x20, 0x30, 0x40 };
static const uint8_t N_CH = sizeof(CHANS);

uint32_t rxTotal = 0;

void setup() {
  Serial.begin(115200);
  while (!Serial) {}
  printf_begin();
  if (!radio.begin()) { Serial.println("radio NOT responding - check 3V3/cap/GND/wiring"); while (1) {} }

  radio.setAddressWidth(5);
  radio.setDataRate(RF24_1MBPS);
  radio.setCRCLength(RF24_CRC_16);      // required for Auto-Ack
  radio.setAutoAck(true);               // <-- the whole point: hardware ACKs for us
  radio.setPayloadSize(10);
  radio.disableDynamicPayloads();
  radio.setRetries(0, 0);               // we're the RX side; no retried sends of our own
  radio.openReadingPipe(0, ADDR_FWD);
  radio.openReadingPipe(1, ADDR_REV);
  radio.setChannel(CHANS[0]);
  radio.startListening();

  Serial.println("\nBIND ACK — addr AB AC AD AE AF (both byte orders), 4-ch bind sweep, AutoACK ON");
  Serial.println("Power me first, then cold-boot the RC. Hardware ACKs any matching packet automatically.\n");
}

void loop() {
  static uint8_t h = 0;
  static uint32_t lastHop = 0;
  if (millis() - lastHop > 60) {            // dwell 60 ms per channel, matches pair_sniff
    lastHop = millis();
    h = (h + 1) % N_CH;
    radio.setChannel(CHANS[h]);
  }

  uint8_t pipe;
  if (radio.available(&pipe)) {
    uint8_t buf[10];
    radio.read(buf, 10);
    rxTotal++;
    Serial.printf("[%6lu pipe%u ch=0x%02X] ", (unsigned long)rxTotal, pipe, CHANS[h]);
    for (int i = 0; i < 10; i++) Serial.printf("%02X ", buf[i]);
    Serial.print(" <- auto-ACK by hardware, echoing back... ");

    // Best-guess software reply: echo the exact payload back on the same address/channel.
    radio.stopListening();
    radio.openWritingPipe(pipe == 0 ? ADDR_FWD : ADDR_REV);
    bool ok = radio.write(buf, 10);
    radio.startListening();
    Serial.println(ok ? "sent+ACKed" : "sent (no ack seen)");
  }
}
