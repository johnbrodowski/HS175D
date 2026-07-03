/*
  esp32_nrf24_antenna_test — repeatable antenna A/B benchmark (RPD energy)
  =======================================================================
  Measures how much of the RC's 2.4 GHz signal an antenna pulls in, as a single
  repeatable SCORE, so you can swap antennas and compare apples-to-apples.

  Method (address-agnostic — works even before we've nailed the RC address):
    - Sample the nRF24 RPD (received-power detector, trips ~-64 dBm) many times on
      each RC hop channel {25,41,57,73}  -> "RC%"  (how busy the RC's channels are).
    - Do the same on quiet reference channels {2,14,80,120} -> "noise%".
    - SCORE = RC% - noise%  -> signal above ambient. Higher = better antenna/position.
  Subtracting the noise floor cancels out drifting WiFi/BT so the comparison is fair.

  START-ON-CONNECT: waits for the host to open the serial port (matches the C# monitor).
  Prints one summary line per ~1 s window; leave it running and watch the score settle.

  HOW TO RUN A FAIR TEST:
    1. RC ON. Put it far enough away that RC% is PARTIAL (~40-85%), not pinned at 100%
       — a saturated detector can't tell two antennas apart. Move it back if needed.
    2. Keep EVERYTHING fixed: RC position/orientation, your body, the module position,
       distance, this code. Change ONLY the antenna between runs.
    3. In the C# monitor, type the antenna name and hit Mark, then let ~8-10 windows
       print and eyeball the average SCORE. Swap antenna, Mark, repeat.

  Hardware: ESP32 DevKit v1 + nRF24L01+ (CE=D4, CSN=D5, SCK=D18, MISO=D19, MOSI=D23, 3V3+cap).
*/

#include <SPI.h>
#include "RF24.h"

RF24 radio(4, 5);
const uint8_t rcCh[]  = { 25, 41, 57, 73 };    // RC hop set (0x19/29/39/49)
const uint8_t refCh[] = { 2, 14, 80, 120 };    // quiet reference channels (noise floor)
const int SAMPLES = 800;                       // RPD reads per channel per window
bool armed = false;
unsigned long win = 0;

// average RPD-trip percentage across a channel list, and fill per-channel detail
float scan(const uint8_t* chs, int n, float* detail) {
  float sum = 0;
  for (int i = 0; i < n; i++) {
    long hits = 0;
    for (int s = 0; s < SAMPLES; s++) {
      radio.setChannel(chs[i]);
      radio.startListening();
      delayMicroseconds(130);
      if (radio.testRPD()) hits++;
      radio.stopListening();
    }
    float pct = 100.0f * hits / SAMPLES;
    if (detail) detail[i] = pct;
    sum += pct;
  }
  return sum / n;
}

void setup() {
  Serial.begin(115200);
  radio.begin();
  radio.setAutoAck(false);
  radio.setDataRate(RF24_1MBPS);
  radio.stopListening();
  Serial.println("antenna_test ready — open the serial port to start. RC must be ON.");
}

void loop() {
 // if (!armed) {
  //  if (Serial.available()) { while (Serial.available()) Serial.read(); armed = true; win = 0; Serial.println("START"); }
  //  return;
  //}

    //if (Serial.available()) { while (Serial.available()) Serial.read(); armed = true; win = 0; Serial.println("START"); }



  float d[4];
  float rc = scan(rcCh, 4, d);
  float nf = scan(refCh, 4, nullptr);
  win++;

  Serial.print("WIN "); Serial.print(win);
  Serial.print(" | ch25:"); Serial.print(d[0], 0);
  Serial.print(" 41:");     Serial.print(d[1], 0);
  Serial.print(" 57:");     Serial.print(d[2], 0);
  Serial.print(" 73:");     Serial.print(d[3], 0);
  Serial.print(" | RC:");   Serial.print(rc, 1);
  Serial.print(" noise:");  Serial.print(nf, 1);
  Serial.print(" | SCORE ");Serial.println(rc - nf, 1);
}
