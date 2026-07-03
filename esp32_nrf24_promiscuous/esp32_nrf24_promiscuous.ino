#include <SPI.h>
#include "RF24.h"
#include "printf.h"

#define PRINT_MODE_BYTES 0
#define PRINT_MODE_BITS  1
#define PRINT_MODE_COUNT 2

// --- Radio object: ESP32 branch added ---
#if defined(__AVR_ATmega2560__)
  RF24 myRF24(49, 53);
#elif defined(__AVR_ATmega328P__)
  RF24 myRF24(9, 10);
#else                       // ESP32 (NodeMCU-32S) + everything else
  RF24 myRF24(4, 5);        // CE = GPIO4, CSN = GPIO5
#endif

const uint8_t maxBufferSize = 32;
uint8_t myBuffer[maxBufferSize];
uint8_t bufferSize = 16;

uint8_t channel = 60;
boolean addressMode = true;
uint8_t printMode = 0;
boolean isRunning = false;
boolean isListening = false;
boolean hasHeartbeat = false;
uint8_t heartbeatCounter = 0;
long timer;
long timerThreshold = 1000;

void initBuffer() { memset(myBuffer, 0, bufferSize); }

void setup() {
  Serial.begin(115200);
  while (!Serial) {}
  printf_begin();
  initBuffer();

  if (!myRF24.begin()) {                 // added: fail loudly if wiring/power is off
    Serial.println("radio NOT responding - check 3.3V, cap, common GND, wiring");
    while (1) {}
  }

  myRF24.setChannel(channel);
  myRF24.disableCRC();
  myRF24.setAutoAck(false);
  myRF24.setDataRate(RF24_1MBPS);        // <-- may need RF24_250KBPS (see notes)
  myRF24.setAddressWidth(3);
  myRF24.openReadingPipe(0, 0xAA);       // added: open a pipe so it hears on start
  myRF24.printDetails();
  Serial.println("OK.  s=start/stop  a=toggle addr  p=print mode  h=heartbeat");
}

void printBits() {
  String readerStr = "";
  for (int i = 0; i < bufferSize; i++) {
    for (int j = 0; j < 7; j++) readerStr += (((myBuffer[i] << j) & 128) ? 1 : 0) + " ";
    readerStr += (((myBuffer[i] << 7) & 128) ? 1 : 0);
  }
  Serial.println(readerStr);
}

void printBytes() {
  String readerStr = "";
  for (int i = 0; i < bufferSize - 1; i++) {
    if (myBuffer[i] < 10) readerStr += "  ";
    else if (myBuffer[i] < 100) readerStr += " ";
    readerStr += String(myBuffer[i]) + " ";
  }
  readerStr += String(myBuffer[bufferSize - 1]);
  Serial.println(readerStr);
}

void toggleAddress() {
  if (isListening) myRF24.stopListening();
  if (addressMode) {
    myRF24.openReadingPipe(0, 0xAA);
    myRF24.openReadingPipe(1, 0xAA);
  } else {
    myRF24.openReadingPipe(0, 0x55);
    myRF24.openReadingPipe(1, 0x55);
  }
  addressMode = !addressMode;            // FIXED: was "addressMode != addressMode;" (a no-op)
  if (isListening) myRF24.startListening();
}

void loop() {
  if (isRunning) {
    if (!isListening) { myRF24.startListening(); isListening = true; }
    if (hasHeartbeat) {
      timer = millis();
      while (!myRF24.available() && ((millis() - timer) < timerThreshold)) asm("nop");
      if (heartbeatCounter++ >= 10) { Serial.println("."); heartbeatCounter = 0; }
      else Serial.print(".");
    }
    if (myRF24.available()) {
      myRF24.read(myBuffer, bufferSize);
      switch (printMode) {
        case PRINT_MODE_BYTES: printBytes(); break;
        case PRINT_MODE_BITS:  printBits();  break;
      }
      initBuffer();
    }
  } else {
    if (isListening) { myRF24.stopListening(); isListening = false; }
  }

  if (Serial.available()) {
    char inChar = Serial.read();
    if (inChar == 'a') toggleAddress();
    else if (inChar == 'b' && Serial.available()) {
      inChar = Serial.read();
      if (inChar == '+') { if (bufferSize < maxBufferSize) bufferSize++; }
      else if (inChar == '-') { if (bufferSize > 0) bufferSize--; }
    }
    else if (inChar == 'p') { if (printMode < PRINT_MODE_COUNT) printMode++; else printMode = 0; }
    else if (inChar == 'h') hasHeartbeat = !hasHeartbeat;
    else if (inChar == 's') isRunning = !isRunning;
  }
}