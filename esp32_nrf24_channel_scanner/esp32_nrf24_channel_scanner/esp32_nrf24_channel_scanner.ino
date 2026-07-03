#include <SPI.h>
#include "RF24.h"
RF24 radio(4, 5);
const uint8_t addr[5] = { 0xAB, 0xAC, 0xAD, 0xAE, 0xAF };
rf24_datarate_e rates[3] = { RF24_1MBPS, RF24_250KBPS, RF24_2MBPS };
const char* rn[3] = { "1M", "250K", "2M" };
int ri = 0; unsigned long t = 0;

void cfg() {
  radio.setChannel(25);
  radio.setAddressWidth(5);
  radio.setDataRate(rates[ri]);
  radio.setCRCLength(RF24_CRC_16);
  radio.setAutoAck(false);
  radio.setPayloadSize(10);
  radio.openReadingPipe(1, addr);
  radio.startListening();
}
void setup() {
  Serial.begin(115200); while (!Serial) {}
  radio.begin(); cfg();
  Serial.println("ch25, address AB.., cycling data rate every 4s. RC must be ON.");
}
void loop() {
  if (radio.available()) {
    byte b[10]; radio.read(b, 10);
    Serial.print(rn[ri]); Serial.print(": ");
    for (int i = 0; i < 10; i++) { if (b[i] < 16) Serial.print('0'); Serial.print(b[i], HEX); Serial.print(' '); }
    Serial.println();
  }
  if (millis() - t > 4000) { ri = (ri + 1) % 3; radio.stopListening(); cfg(); t = millis();
    Serial.print("-> now trying "); Serial.print(rn[ri]); Serial.println(" @ ch25"); }
}