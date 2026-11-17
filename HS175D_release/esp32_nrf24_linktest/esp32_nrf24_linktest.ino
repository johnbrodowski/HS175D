/*
  esp32_nrf24_linktest  —  are the two ESP32 + nRF24 talking?
  ============================================================
  Flash this SAME sketch on BOTH boards. Change ONE line below so each
  board knows its role:

      Board A:   #define IS_PINGER 1     // sends, waits for echo
      Board B:   #define IS_PINGER 0     // listens, echoes back

  What it tells you:
    1. WIRING  - if the nRF24 SPI wire isn't fully seated, radio.begin()
                 fails and it prints "SPI/wiring FAIL" once a second.
    2. LINK    - Pinger sends a counter every 500 ms; Ponger echoes it.
                 Both print live status so you can watch them talk.

  Hardware (SAME as all the other sketches):
    ESP32 (NodeMCU-32S) + nRF24L01+
    CE = GPIO4, CSN = GPIO5, SPI = VSPI (SCK18 / MISO19 / MOSI23)
    3V3 + a decoupling cap across the module, common GND.
*/

#include <SPI.h>
#include "RF24.h"

// ======= SET THIS PER BOARD =======
#define IS_PINGER 1        // 1 on one board, 0 on the other
// ==================================

RF24 radio(4, 5);          // CE=GPIO4, CSN=GPIO5

// two addresses so ping and pong don't collide
const uint8_t addrPing[5] = { 'P', 'i', 'n', 'g', '1' };   // pinger -> ponger
const uint8_t addrPong[5] = { 'P', 'o', 'n', 'g', '1' };   // ponger -> pinger

uint32_t counter = 0;      // pinger's outgoing number
uint32_t lastTx  = 0;      // pinger send timer
uint32_t rxCount = 0;      // how many good packets we've received

void radioCommonConfig() {
  radio.setChannel(25);              // ch 25 = same band you've been using
  radio.setDataRate(RF24_1MBPS);
  radio.setPALevel(RF24_PA_LOW);     // LOW is plenty across a bench; avoids brownouts
  radio.setPayloadSize(sizeof(uint32_t));
  radio.setAutoAck(true);            // simple ack for a clean pass/fail
}

void setup() {
  Serial.begin(115200);
  while (!Serial) {}
  delay(200);

  Serial.println();
  Serial.print("=== nRF24 LINK TEST  role: ");
  Serial.println(IS_PINGER ? "PINGER ===" : "PONGER ===");

  if (!radio.begin()) {
    // this is the check that catches the unplugged wire
    Serial.println(">> SPI/wiring FAIL - nRF24 not responding.");
    Serial.println(">> Check: CE=GPIO4, CSN=GPIO5, SCK18/MISO19/MOSI23, 3V3, GND, cap.");
    while (1) {
      Serial.println(">> SPI/wiring FAIL - radio.begin() returned false");
      delay(1000);
    }
  }
  Serial.println("OK - nRF24 detected on SPI (wire is seated).");

  radioCommonConfig();

#if IS_PINGER
  radio.openWritingPipe(addrPing);       // I transmit on Ping
  radio.openReadingPipe(1, addrPong);    // I listen for the echo on Pong
  radio.stopListening();
  Serial.println("Pinging every 500 ms... watching for echoes.");
#else
  radio.openWritingPipe(addrPong);       // I echo back on Pong
  radio.openReadingPipe(1, addrPing);    // I listen for pings
  radio.startListening();
  Serial.println("Listening for pings... will echo them back.");
#endif
  Serial.println();
}

void loop() {
#if IS_PINGER
  // ---- PINGER: send a counter every 500 ms, then listen briefly for the echo ----
  if (millis() - lastTx >= 500) {
    lastTx = millis();
    radio.stopListening();
    bool ok = radio.write(&counter, sizeof(counter));   // true = ponger ACKed
    Serial.print("sent #");
    Serial.print(counter);
    Serial.println(ok ? "   [ACK ok - THEY'RE TALKING]" : "   [no ACK - no reply yet]");
    counter++;

    // now flip to RX for a moment to catch the echoed value
    radio.startListening();
    uint32_t start = millis();
    while (millis() - start < 200) {
      if (radio.available()) {
        uint32_t echoed;
        radio.read(&echoed, sizeof(echoed));
        rxCount++;
        Serial.print("   <- echo #");
        Serial.print(echoed);
        Serial.print("   (good packets: ");
        Serial.print(rxCount);
        Serial.println(")");
        break;
      }
    }
  }
#else
  // ---- PONGER: whenever a ping arrives, print it and echo it straight back ----
  if (radio.available()) {
    uint32_t got;
    radio.read(&got, sizeof(got));
    rxCount++;
    Serial.print("got ping #");
    Serial.print(got);
    Serial.print("   (total: ");
    Serial.print(rxCount);
    Serial.println(") - echoing back");

    radio.stopListening();
    radio.write(&got, sizeof(got));   // bounce the same number back
    radio.startListening();
  }
#endif
}
