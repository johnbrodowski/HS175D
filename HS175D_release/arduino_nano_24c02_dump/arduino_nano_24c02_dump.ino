/*
  arduino_nano_24c02_dump  —  read a 24C02C (5V I2C EEPROM), 256 bytes
  ====================================================================
  Arduino Nano version of the RC-controller EEPROM dumper. The 24C02C is a
  5V part (4.5-5.5V); the Nano is native 5V and its A4/A5 pins are 5V-tolerant,
  so it's the correct reader for it. Reads only — never writes.

  WIRING (Arduino Nano -> 24C02C, SOIC-8):
     Nano 5V   -> pin 8  VCC
     Nano GND  -> pin 4  GND   (also tie pin 7 WP -> GND, and pins 1/2/3 A0/A1/A2 -> GND = addr 0x50)
     Nano A4   -> pin 5  SDA
     Nano A5   -> pin 6  SCL

  SAFEST: read the chip DESOLDERED / standalone (no RC board attached). Pushing 5V
  into the board in-circuit can stress the RC's 3.3V parts if VCC is a shared rail.
  Standalone also removes the MCU from the bus entirely = cleanest read.

  Pull-ups: the AVR Wire library enables the internal ~30k pull-ups on A4/A5 at
  Wire.begin(). If reads are flaky, add external 4.7k from SDA->5V and SCL->5V.

  Serial 115200: I2C scan, 16-wide hex+ASCII dump, then one raw hex line.
*/

#include <Wire.h>

#define EE_SIZE 256                 // 24C02 = 2 Kbit = 256 bytes
uint8_t eeAddr = 0x50;              // updated by the scan

void p2(uint8_t b) { if (b < 16) Serial.print('0'); Serial.print(b, HEX); }
void p3(int v)     { if (v < 0x10) Serial.print(F("00")); else if (v < 0x100) Serial.print('0'); Serial.print(v, HEX); }

void hexdump(const uint8_t* buf, int len) {
  for (int i = 0; i < len; i += 16) {
    p3(i); Serial.print(F("  "));
    for (int j = 0; j < 16; j++) {
      if (i + j < len) { p2(buf[i + j]); Serial.print(' '); }
      else Serial.print(F("   "));
      if (j == 7) Serial.print(' ');
    }
    Serial.print(F(" |"));
    for (int j = 0; j < 16 && i + j < len; j++) {
      uint8_t c = buf[i + j];
      Serial.print((c >= 32 && c < 127) ? (char)c : '.');
    }
    Serial.println('|');
  }
}

bool readEeprom(uint8_t addr, uint8_t* out, int len) {
  Wire.beginTransmission(addr);
  Wire.write((uint8_t)0x00);                     // set word address = 0
  if (Wire.endTransmission(false) != 0) return false;   // repeated-start
  int got = 0;
  while (got < len) {
    int chunk = min(16, len - got);              // 16-byte chunks (AVR Wire buffer = 32)
    int n = Wire.requestFrom((int)addr, chunk);
    if (n == 0) return false;
    while (Wire.available() && got < len) out[got++] = Wire.read();
  }
  return got == len;
}

void setup() {
  Serial.begin(115200);
  while (!Serial) {}
  delay(300);

  Wire.begin();                 // A4=SDA, A5=SCL on the Nano; internal pull-ups on
  Wire.setClock(50000);         // 50 kHz — gentle/reliable

  Serial.println(F("\n=== 24C02C EEPROM dump (Nano, 5V) ==="));
  Serial.println(F("I2C scan:"));
  bool found = false;
  for (uint8_t a = 0x08; a < 0x78; a++) {
    Wire.beginTransmission(a);
    if (Wire.endTransmission() == 0) {
      Serial.print(F("  device at 0x")); p2(a); Serial.println();
      if (a >= 0x50 && a <= 0x57) { eeAddr = a; found = true; }
    }
  }
  if (!found) {
    Serial.println(F("  no EEPROM (0x50-0x57) answered."));
    Serial.println(F("  check: 5V on VCC(8), GND(4), SDA->A4(5), SCL->A5(6), WP(7)->GND, A0-A2->GND."));
    return;
  }

  Serial.print(F("\nReading 256 bytes from 0x")); p2(eeAddr); Serial.println(F("...\n"));
  static uint8_t buf[EE_SIZE];
  if (!readEeprom(eeAddr, buf, EE_SIZE)) {
    Serial.println(F("READ FAILED (NACK)."));
    return;
  }

  hexdump(buf, EE_SIZE);

  Serial.println(F("\nraw hex (256 bytes):"));
  for (int i = 0; i < EE_SIZE; i++) p2(buf[i]);
  Serial.println();
  Serial.println(F("=== done ==="));
}

void loop() {}
