/*
  esp32_nrf24_rc_listen — confirm the captured RC link address over the air
  =========================================================================
  The MM32->BK2425 SPI tap (2026-07-03) showed the RC bind-broadcasting the
  address A1 58 23 6D 2F on channels 09/20/30/40, then streaming control on the
  hop set 19/29/39/49. This sketch parks an nRF24L01+ on that address + hop set
  and prints anything it receives. If we hear the RC's live packets, the address
  is CONFIRMED and we can impersonate.

  Hardware: ESP32 (NodeMCU-32S) + nRF24L01+, CE=GPIO4, CSN=GPIO5, VSPI, 3V3 + cap.

  Link params (from SPI capture + dumps/rc_boot_config): 1 Mbps, 5-byte address,
  2-byte CRC, AutoAck OFF, 10-byte payload.

  Serial 115200. If NOTHING is heard after ~20 s:
    - flip REVERSE_ADDR to 1 (nRF24 address byte order vs on-air order), re-flash.
    - the RC hops, so we cycle all 4 control channels; if still nothing, add the
      bind channels (09/20/30/40) to the scan list below.
*/

#include <SPI.h>
#include "RF24.h"
#include "printf.h"

RF24 radio(4, 5);                 // CE=GPIO4, CSN=GPIO5

// address as it appears in the bind payload (on-air order) + reversed, tested at once
static const uint8_t ADDR_FWD[5] = { 0xA1, 0x58, 0x23, 0x6D, 0x2F };
static const uint8_t ADDR_REV[5] = { 0x2F, 0x6D, 0x23, 0x58, 0xA1 };

// scan BOTH the bind sweep (09/20/30/40) and the control hop set (19/29/39/49)
static const uint8_t HOP[] = { 0x19, 0x29, 0x39, 0x49, 0x09, 0x20, 0x30, 0x40 };
static const uint8_t N_HOP = sizeof(HOP);

uint32_t rxTotal = 0;

void applyAddr() {
  radio.openReadingPipe(1, ADDR_FWD);   // pipe 1 = on-air order
  radio.openReadingPipe(0, ADDR_REV);   // pipe 0 = reversed (autoack is off, so pipe0 RX is fine)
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

  Serial.println("\nRC LISTEN — addr A1 58 23 6D 2F (both byte orders), 8-ch scan, 1Mbps, CRC16, no-ACK");
  Serial.println("DRONE ON + RC ON + move sticks. Watching for packets...\n");
}

void loop() {
  // Slow channel-hop so we land on whichever channel the RC is dwelling on.
  static uint8_t h = 0;
  static uint32_t lastHop = 0;
  if (millis() - lastHop > 120) {           // dwell 120 ms per channel
    lastHop = millis();
    h = (h + 1) % N_HOP;
    radio.setChannel(HOP[h]);
  }

  uint8_t pipe;
  if (radio.available(&pipe)) {
    uint8_t buf[10];
    radio.read(buf, 10);
    rxTotal++;
    // Print only when the payload CHANGES — so one stick move shows exactly which byte(s) moved.
    static uint8_t last[10];
    static bool have = false;
    if (!have || memcmp(buf, last, 10) != 0) {
      Serial.printf("[%6lu] ", (unsigned long)rxTotal);
      for (int i = 0; i < 10; i++) {
        bool chg = have && buf[i] != last[i];
        Serial.printf(chg ? "[%02X]" : " %02X ", buf[i]);   // changed bytes in [brackets]
      }
      Serial.printf("  (b0 b1 b2 b3 b4 b5 CMD b7 b8 CK)\n");
      memcpy(last, buf, 10);
      have = true;
    }
  }
}
