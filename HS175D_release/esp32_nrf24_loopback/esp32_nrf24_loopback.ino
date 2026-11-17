#include <SPI.h>
#include "RF24.h"
#include "printf.h"

RF24 radio(4, 5);                 // CE=GPIO4, CSN=GPIO5 (same wiring as before)
const uint8_t addr[5] = { 0xAB, 0xAC, 0xAD, 0xAE, 0xAF };   // our TX_ADDR

void setup() {
  Serial.begin(115200);
  while (!Serial) {}
  printf_begin();
  if (!radio.begin()) { Serial.println("radio NOT responding"); while (1) {} }

  radio.setAddressWidth(5);
  radio.setChannel(25);           // 0x19 — one of the TX hop channels
  radio.setDataRate(RF24_1MBPS);
  radio.setCRCLength(RF24_CRC_16);
  radio.setAutoAck(false);
  radio.setPayloadSize(10);
  radio.disableDynamicPayloads();
  radio.openReadingPipe(1, addr); // listen on our address
  radio.startListening();
  radio.printDetails();
  Serial.println("\nLOOPBACK RX on ch25 - waiting for TX frames...");
}

void loop() {
  if (radio.available()) {
    uint8_t buf[10];
    radio.read(buf, 10);
    for (int i = 0; i < 10; i++) { if (buf[i] < 16) Serial.print('0'); Serial.print(buf[i], HEX); Serial.print(' '); }
    Serial.println();
  }
}