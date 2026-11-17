/*
  esp32_24c02_dump  —  read the RC243 controller's 24C02 EEPROM (256 bytes)
  =========================================================================
  Dumps the little 8-pin I2C EEPROM on the RC board. That chip almost
  certainly holds the bind/pairing address, channel/hop config, and stick
  calibration — i.e. the ground-truth link params we've been trying to
  recover off the SPI bus. 3.3V ESP32 = safe reader for 3.3V board logic.

  WIRING (ESP32 DevKit v1 -> 24C02, SOIC-8):
     ESP32 3V3   -> pin 8  VCC
     ESP32 GND   -> pin 4  GND   (and pin 7 WP -> GND to be safe, though we only read)
     ESP32 GPIO21-> pin 5  SDA
     ESP32 GPIO22-> pin 6  SCL
     (pins 1/2/3 = A0/A1/A2 address selects — usually tied to GND = addr 0x50)

  IN-CIRCUIT read (recommended first): remove the RC battery so the board is
  fully OFF, then clip on. The RC's MCU pins go high-impedance when unpowered,
  and the board's own SDA/SCL pull-ups are reused. If reads NACK or look like
  garbage, the MCU is contending — desolder the 24C02 and read it standalone
  (then enable ENABLE_INTERNAL_PULLUPS below).

  Serial 115200: prints an I2C scan, then a 16-wide hex+ASCII dump, then one
  raw hex line for easy copy/parse.
*/

#include <Wire.h>

#define SDA_PIN 21
#define SCL_PIN 22
#define EE_SIZE 256                 // 24C02 = 2 Kbit = 256 bytes
#define ENABLE_INTERNAL_PULLUPS 1   // ON: in-circuit board-OFF kills the board's pull-ups (tied to a
                                    // dead 0V rail), so we must supply our own. External 4.7k-10k from
                                    // SDA->3V3 and SCL->3V3 is stronger/more reliable than these weak
                                    // internal ones if it still won't answer.

uint8_t eeAddr = 0x50;              // updated by the scan if the chip answers elsewhere

void hexdump(const uint8_t* buf, int len) {
  for (int i = 0; i < len; i += 16) {
    if (i < 16) Serial.print('0');
    if (i < 256) Serial.print(i < 16 ? "0" : "");
    Serial.printf("%03X  ", i);
    for (int j = 0; j < 16; j++) {
      if (i + j < len) Serial.printf("%02X ", buf[i + j]);
      else Serial.print("   ");
      if (j == 7) Serial.print(' ');
    }
    Serial.print(" |");
    for (int j = 0; j < 16 && i + j < len; j++) {
      uint8_t c = buf[i + j];
      Serial.print((c >= 32 && c < 127) ? (char)c : '.');
    }
    Serial.println('|');
  }
}

bool readEeprom(uint8_t addr, uint8_t* out, int len) {
  // 24C02 sequential read: set the byte address (0), then read len bytes.
  Wire.beginTransmission(addr);
  Wire.write((uint8_t)0x00);                 // word address
  if (Wire.endTransmission(false) != 0) return false;  // repeated-start
  int got = 0;
  while (got < len) {
    int chunk = min(32, len - got);          // Wire buffer is 32 bytes on ESP32
    int n = Wire.requestFrom((int)addr, chunk, (int)true);
    if (n == 0) return false;
    while (Wire.available() && got < len) out[got++] = Wire.read();
  }
  return got == len;
}

void setup() {
  Serial.begin(115200);
  while (!Serial) {}
  delay(300);

#if ENABLE_INTERNAL_PULLUPS
  pinMode(SDA_PIN, INPUT_PULLUP);
  pinMode(SCL_PIN, INPUT_PULLUP);
#endif
  // --- BUS HEALTH: read SDA/SCL idle levels BEFORE taking the pins for I2C ---
  // No internal pull-up here, so we see the TRUE external/board pull-up state.
  //   both HIGH  -> bus healthy, pull-ups live, wires reach a real bus (good).
  //   any LOW    -> line held low: miswired pin, a short, or the RC MCU holding it.
  //   flickery   -> floating: that wire isn't actually on a pulled-up I2C line.
  pinMode(SDA_PIN, INPUT);
  pinMode(SCL_PIN, INPUT);
  delay(5);
  int sdaIdle = digitalRead(SDA_PIN), sclIdle = digitalRead(SCL_PIN);
  Serial.printf("\nbus idle (no internal pullup): SDA=%s  SCL=%s\n",
                sdaIdle ? "HIGH" : "LOW", sclIdle ? "HIGH" : "LOW");
  if (!sdaIdle || !sclIdle)
    Serial.println("  ^ a LOW line = miswired pin / short / MCU holding the bus. Fix before trusting a scan.");

  Wire.begin(SDA_PIN, SCL_PIN);
  Wire.setClock(50000);                      // 50 kHz — gentle, tolerant of weak/internal pull-ups

  Serial.println("\n=== 24C02 EEPROM dump ===");
  Serial.println("I2C scan:");
  bool found = false;
  for (uint8_t a = 0x08; a < 0x78; a++) {
    Wire.beginTransmission(a);
    if (Wire.endTransmission() == 0) {
      Serial.printf("  device at 0x%02X\n", a);
      if (a >= 0x50 && a <= 0x57) { eeAddr = a; found = true; }
    }
  }
  if (!found) {
    Serial.println("  no EEPROM (0x50-0x57) answered.");
    Serial.println("  check: VCC/GND/SDA/SCL, board OFF, pull-ups present, WP->GND.");
    return;
  }

  Serial.printf("\nReading 256 bytes from 0x%02X...\n\n", eeAddr);
  uint8_t buf[EE_SIZE];
  if (!readEeprom(eeAddr, buf, EE_SIZE)) {
    Serial.println("READ FAILED (NACK). If in-circuit, MCU may be contending — desolder & retry.");
    return;
  }

  hexdump(buf, EE_SIZE);

  Serial.println("\nraw hex (256 bytes):");
  for (int i = 0; i < EE_SIZE; i++) Serial.printf("%02X", buf[i]);
  Serial.println();
  Serial.println("=== done ===");
}

void loop() {}
