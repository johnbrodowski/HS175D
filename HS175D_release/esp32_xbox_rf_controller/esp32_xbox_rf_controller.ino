/*
  esp32_xbox_rf_controller — fly the drone directly from an Xbox Bluetooth controller
  =======================================================================================
  Combines esp32_xbox_controller.ino (Bluepad32) and the confirmed control-link protocol
  from esp32_nrf24_optical_tx.ino / this session's button-capture work into ONE board:
  reads the Xbox controller and transmits real stick/button data on the drone's actual
  control-link address, computing a real checksum for arbitrary values — not just
  replaying fixed captured frames like optical_tx.ino does.

  Standalone file, does not touch any other .ino in this repo.

  REQUIRES THE BLUEPAD32 ARDUINO CORE — same requirement as esp32_xbox_controller.ino,
  see that file's header comment for setup. SPI/RF24 works fine under this core; the only
  thing that does NOT mix is Bluepad32 (BTstack) with the old BluetoothSerial/Bluedroid
  used by optical_tx.ino — this sketch doesn't use BluetoothSerial at all, so no conflict.

  ==== Bind + OPTICAL, ported from esp32_nrf24_optical_tx.ino ====
  A live control stream alone does nothing if the drone was never bound to us in the
  first place, and per this project's prior findings (docs/RC_LINK_SNIFF.md, the
  "optical-mode-gate" work) the drone only accepts RC-free control while CMD byte
  (index 6) = 0x40 is held — that's the confirmed bypass, not optional. Both pieces are
  copied verbatim from optical_tx.ino's proven-working implementation:
    - BIND_ADDR + BIND_ANN/BIND_ALT + bind channels 09/20/30/40: the cold-start announce
      a freshly-powered RC does, so an unbound drone has something to pair to.
    - CMD=0x40 held continuously in every live stick frame (not pulsed) — same trick
      optical_tx.ino uses; the drone accepts held just as well as pulsed.
  X button toggles COLD START mode (interleave bind sweep with live stream, like
  optical_tx's 'c' command) — use it once at the start of a session so the drone has a
  chance to bind, same as you'd press 'c' before powering the drone on with optical_tx.

  ==== Protocol summary (derived this session, byte positions 0-indexed) ====
    b0 = throttle   : 0x00 down .. 0xFF up, rest ~0x7E/0x7F (centered analog range)
    b1 = pitch      : rest 0x00, forward -> 0x7F max, back -> 0xFF max (asymmetric!)
    b2 = yaw        : rest 0x00, left -> 0x7F max, right -> 0xFF max
    b3 = roll       : rest 0x00, left -> 0x7F max, right -> 0xFF max
    b5 = flags      : 0x20 baseline always set, OR 0x80 in for trim-mode (right stick click)
    b6 = CMD        : held at 0x40 (OPTICAL) during live control — see above
    b4 = camera     : 0x80 video record (L1), 0x40 take picture (L2)
    b7 = one-shot cmds: 0x01 arm-flag (internal to ARM burst), 0x40 takeoff/land (misc 0x02),
         0x80 headless toggle (misc 0x08)
    b8 = cam tilt   : 0x80 tilt up (R1), 0x40 tilt down (R2)
    b9 = checksum   : XOR of bytes 0..8, then + 0x55 (mod 256) — confirmed against 24
         known frames captured this session, 24/24 match.
  Button mapping (L1/L2/R1/R2 + misc bits) comes from a real controller session logged
  with Controller/Controller.ino's BUTTON_MAP_MODE — see loop() for the exact bit values.

  ==== SAFETY ====
  - PROPS OFF until you've verified the ARM burst / stick mapping does what you expect.
  - On controller disconnect, this sends a safe failsafe frame (centered throttle,
    everything else neutral) instead of freezing on the last real command.
  - Axis sign conventions (which way is "up"/"right" on Bluepad32's axisX/Y/RX/RY) and
    the AXIS_LIM range constant are BEST-GUESS, not verified against real hardware —
    watch the Serial output / drone behavior on first test and flip signs or adjust
    AXIS_LIM if something moves backwards or doesn't reach full deflection.
  - BUTTON_A / BUTTON_B / BUTTON_X / BUTTON_THUMB_R constant names are Bluepad32's
    documented ones as of when this was written; if this doesn't compile, check the
    exact names in your installed Bluepad32 version's uni_gamepad.h.

  Hardware: ESP32 (Bluepad32 core) + nRF24L01+, CE=GPIO4, CSN=GPIO5, VSPI, 3V3 + cap.
*/

#include <Bluepad32.h>
#include <SPI.h>
#include "RF24.h"

RF24 radio(4, 5);
ControllerPtr controllers[BP32_MAX_GAMEPADS];

static const uint8_t LINK_ADDR[5] = { 0x2F, 0x6D, 0x23, 0x58, 0xA1 };   // RF24-lib order, matches optical_tx.ino
static const uint8_t BIND_ADDR[5] = { 0xAB, 0xAC, 0xAD, 0xAE, 0xAF };   // ported from optical_tx.ino
static const uint8_t HOP[] = { 0x19, 0x29, 0x39, 0x49 };
static const uint8_t N_HOP = sizeof(HOP);
static const uint8_t BIND_HOP[] = { 0x09, 0x20, 0x30, 0x40 };
static const uint8_t N_BIND = sizeof(BIND_HOP);
static const uint8_t BIND_ANN[10] = { 0xA1,0x58,0x23,0x6D,0x2F,0xAA,0xAA,0xBB,0xB1,0xE7 };
static const uint8_t BIND_ALT[10] = { 0x0A,0x1A,0x2A,0x3A,0x12,0x22,0x32,0x42,0xB1,0x46 };
static const uint32_t PKT_US = 4400;   // matches the real RC's ~4.4ms inter-packet spacing

static const int32_t AXIS_LIM = 512;   // Bluepad32 stick range guess — verify/tune against real hardware

bool trimMode = false;
bool coldStart = false;   // X button toggles this — interleave bind sweep with live stream

// one pass of the bind sweep, ported verbatim from optical_tx.ino's bindSweepOnce()
void bindSweepOnce() {
  radio.openWritingPipe(BIND_ADDR);
  for (uint8_t h = 0; h < N_BIND; h++) {
    radio.setChannel(BIND_HOP[h]);
    radio.write(BIND_ALT, 10); delayMicroseconds(PKT_US); yield();
    radio.write(BIND_ANN, 10); delayMicroseconds(PKT_US); yield();
    radio.write(BIND_ANN, 10); delayMicroseconds(PKT_US); yield();
  }
  radio.openWritingPipe(LINK_ADDR);   // hand the pipe back for the live stream that follows
}

void onConnectedController(ControllerPtr ctl) {
  for (int i = 0; i < BP32_MAX_GAMEPADS; i++) {
    if (controllers[i] == nullptr) { controllers[i] = ctl; Serial.printf("Controller connected, slot %d\n", i); return; }
  }
}
void onDisconnectedController(ControllerPtr ctl) {
  for (int i = 0; i < BP32_MAX_GAMEPADS; i++) {
    if (controllers[i] == ctl) { controllers[i] = nullptr; Serial.printf("Controller disconnected, slot %d\n", i); return; }
  }
}

uint8_t mapThrottle(int32_t v) {
  long m = map(v, -AXIS_LIM, AXIS_LIM, 0, 255);
  if (m < 0) m = 0; if (m > 255) m = 255;
  return (uint8_t)m;
}

// rest = 0x00; negative input scales toward negMax, positive input scales toward posMax
uint8_t mapAsym(int32_t v, uint8_t negMax, uint8_t posMax) {
  if (v < 0) {
    long m = map(-v, 0, AXIS_LIM, 0, negMax);
    if (m > negMax) m = negMax;
    return (uint8_t)m;
  } else {
    long m = map(v, 0, AXIS_LIM, 0, posMax);
    if (m > posMax) m = posMax;
    return (uint8_t)m;
  }
}

uint8_t checksum(const uint8_t* b) {
  uint8_t x = 0;
  for (int i = 0; i < 9; i++) x ^= b[i];
  return (uint8_t)(x + 0x55);
}

void buildFrame(uint8_t* out, ControllerPtr ctl) {
  memset(out, 0, 10);
  if (ctl) {
    out[0] = mapThrottle(-ctl->axisY());          // left stick Y — up = throttle up
    out[1] = mapAsym(ctl->axisRY(), 0x7F, 0xFF);   // right stick Y — up = forward(7F), down = back(FF)
    out[2] = mapAsym(ctl->axisX(), 0x7F, 0xFF);    // left stick X — left = 7F, right = FF (yaw)
    out[3] = mapAsym(ctl->axisRX(), 0x7F, 0xFF);   // right stick X — left = 7F, right = FF (roll)
  } else {
    out[0] = 0x7F;   // failsafe: centered throttle, everything else already zeroed above
  }
  out[5] = 0x20 | (trimMode ? 0x80 : 0x00);
  out[6] = 0x40;   // OPTICAL held — confirmed RC-free bypass, see header comment
  out[9] = checksum(out);
}

// Known-good hardcoded ARM burst frames (from esp32_nrf24_optical_tx.ino / docs) — reused
// verbatim since they're already confirmed working, NOT computed from the checksum formula.
static const uint8_t ARM_PRECURSOR[10] = { 0x9D,0x00,0x00,0x00,0x00,0x20,0x00,0x00,0x00,0x12 };
static const uint8_t ARM_FLAG[10]      = { 0xFF,0x00,0x00,0x00,0x00,0x20,0x00,0x00,0x01,0x33 };
static const uint8_t ARM_CMD[10]       = { 0x53,0x10,0x02,0x03,0x04,0x05,0x06,0x07,0x08,0x9F };

void sendOn(const uint8_t* frame, uint8_t ch) {
  radio.setChannel(ch);
  radio.write(frame, 10);
}

void sendTrimStep(const uint8_t* frame, uint8_t reps) {
  for (uint8_t r = 0; r < reps; r++) {
    sendOn(frame, HOP[r % N_HOP]);
    delayMicroseconds(PKT_US); yield();
  }
}

// One-shot D-pad trim nudge: click (enter trim) -> hold the direction's normal stick
// value -> release -> click (exit trim) — exactly what right-stick-click + a manual
// stick nudge + right-stick-click again would send, just automatic on one press.
// Fully self-contained: does NOT touch the global trimMode flag, so the manual
// right-stick-click path keeps working exactly as before, independent of this.
void sendTrimNudge(uint8_t axisIdx, uint8_t axisVal) {
  uint8_t frame[10];

  memset(frame, 0, 10);           // click: enter trim mode, stick still centered
  frame[5] = 0xA0;
  frame[9] = checksum(frame);
  sendTrimStep(frame, 4);

  memset(frame, 0, 10);           // the nudge itself, still in trim mode
  frame[5] = 0xA0;
  frame[axisIdx] = axisVal;
  frame[9] = checksum(frame);
  sendTrimStep(frame, 6);

  memset(frame, 0, 10);           // release back to center, still in trim mode
  frame[5] = 0xA0;
  frame[9] = checksum(frame);
  sendTrimStep(frame, 4);

  memset(frame, 0, 10);           // click: exit trim mode
  frame[5] = 0x20;
  frame[9] = checksum(frame);
  sendTrimStep(frame, 4);
}

void sendArmBurst() {
  Serial.println("!!! ARM BURST — motors may spin, props should be OFF !!!");
  sendOn(ARM_PRECURSOR, HOP[0]);
  delayMicroseconds(PKT_US); yield();
  for (int rep = 0; rep < 6; rep++) {
    uint8_t ch = HOP[rep % N_HOP];
    sendOn(ARM_FLAG, ch); delayMicroseconds(PKT_US); yield();
    sendOn(ARM_CMD, ch);  delayMicroseconds(PKT_US); yield();
  }
}

void setup() {
  Serial.begin(115200);
  Serial.println("\nXBOX -> RF CONTROLLER. Put the Xbox controller into pairing mode now.");
  BP32.setup(&onConnectedController, &onDisconnectedController);

  if (!radio.begin()) { Serial.println("radio NOT responding - check 3V3/cap/wiring"); while (1) {} }
  radio.setAddressWidth(5);
  radio.setDataRate(RF24_1MBPS);
  radio.setCRCLength(RF24_CRC_16);
  radio.setAutoAck(false);
  radio.setPayloadSize(10);
  radio.disableDynamicPayloads();
  radio.setPALevel(RF24_PA_HIGH);
  radio.openWritingPipe(LINK_ADDR);
  radio.stopListening();

  Serial.println("PROPS OFF until verified.  X=toggle COLD START bind  Right-stick-click=toggle trim");
  Serial.println("misc0x01 x3 within 4s=ARM burst  L1=video  L2=photo  R1=tilt up  R2=tilt down  misc0x02=takeoff/land  misc0x08=headless");
  Serial.println("DPAD=one-press trim nudge (click+move+click) — right-stick-click+manual stick still works too\n");
}

void loop() {
  BP32.update();
  ControllerPtr ctl = controllers[0];

  static uint32_t lastPkt = 0;
  static uint8_t hopIdx = 0;
  static uint8_t pktInChannel = 0;
  static bool lastThumbR = false;
  static bool lastX = false;
  static uint32_t lastBind = 0;
  static uint32_t armPressTimes[3] = { 0, 0, 0 };
  static uint8_t armPressCount = 0;
  static bool lastMisc1 = false;
  static bool lastDpadUp = false, lastDpadDown = false, lastDpadLeft = false, lastDpadRight = false;

  bool connected = ctl && ctl->isConnected() && ctl->isGamepad();

  if (connected && ctl->hasData()) {
    bool thumbR = ctl->buttons() & BUTTON_THUMB_R;
    if (thumbR && !lastThumbR) trimMode = !trimMode;   // toggle on press, not while held
    lastThumbR = thumbR;

    bool xBtn = ctl->buttons() & BUTTON_X;
    if (xBtn && !lastX) {
      coldStart = !coldStart;
      Serial.println(coldStart ? "-> COLD START ON (bind + live stream interleaved)" : "-> COLD START OFF (live stream only)");
    }
    lastX = xBtn;

    // ARM burst is deliberately NOT on a, b, x, or y — triple-press misc button 0x01
    // within 4 seconds instead, so it can't fire from one accidental button press.
    bool misc1 = ctl->miscButtons() & 0x01;
    if (misc1 && !lastMisc1) {
      uint32_t now = millis();
      armPressTimes[armPressCount % 3] = now;
      armPressCount++;
      if (armPressCount >= 3) {
        uint32_t oldestOfLast3 = armPressTimes[armPressCount % 3];
        if (now - oldestOfLast3 <= 4000) {
          sendArmBurst();
          armPressCount = 0;
        }
      }
    }
    lastMisc1 = misc1;

    // D-pad = one-press trim nudge shortcut. Sends the full click->move->click sequence
    // by itself; the manual right-stick-click + normal stick movement path above is
    // completely untouched and still works exactly as before.
    uint8_t dp = ctl->dpad();
    bool dUp = dp & DPAD_UP, dDown = dp & DPAD_DOWN, dLeft = dp & DPAD_LEFT, dRight = dp & DPAD_RIGHT;
    if (dUp    && !lastDpadUp)    sendTrimNudge(1, 0x7F);   // pitch forward
    if (dDown  && !lastDpadDown)  sendTrimNudge(1, 0xFF);   // pitch back
    if (dLeft  && !lastDpadLeft)  sendTrimNudge(3, 0x7F);   // roll left
    if (dRight && !lastDpadRight) sendTrimNudge(3, 0xFF);   // roll right
    lastDpadUp = dUp; lastDpadDown = dDown; lastDpadLeft = dLeft; lastDpadRight = dRight;
  }

  // while coldStart is active, run a full bind sweep pass every ~50ms alongside the
  // live stream below, same interleave pattern as optical_tx.ino's coldStart loop
  if (coldStart && millis() - lastBind > 50) {
    lastBind = millis();
    bindSweepOnce();
  }

  if (micros() - lastPkt >= PKT_US) {
    lastPkt = micros();
    uint8_t frame[10];
    buildFrame(frame, connected ? ctl : nullptr);

    // Momentary button-to-byte overrides, mapped from a real controller session
    // (see Controller/Controller.ino's BUTTON_MAP_MODE log). misc bit values are the
    // ones actually observed on this controller — not named Bluepad32 constants,
    // since exact misc-button naming varies by version.
    if (connected) {
      uint16_t btn  = ctl->buttons();
      uint32_t misc = ctl->miscButtons();
      bool changed = false;
      if (btn & BUTTON_SHOULDER_L)      { frame[4] = 0x80; changed = true; }   // L1: video record
      else if (btn & BUTTON_TRIGGER_L)  { frame[4] = 0x40; changed = true; }   // L2: take picture
      if (btn & BUTTON_SHOULDER_R)      { frame[8] = 0x80; changed = true; }   // R1: cam tilt up
      else if (btn & BUTTON_TRIGGER_R)  { frame[8] = 0x40; changed = true; }   // R2: cam tilt down
      if (misc & 0x02)                  { frame[7] = 0x40; changed = true; }   // takeoff/land
      else if (misc & 0x08)             { frame[7] = 0x80; changed = true; }   // headless toggle
      // misc 0x04 (return home/optical) intentionally unbound — CMD=0x40 is already
      // held every frame for the RC-free bypass, so this button would be a no-op.
      if (changed) frame[9] = checksum(frame);   // recompute since a byte changed after the initial checksum
    }

    sendOn(frame, HOP[hopIdx]);
    if (++pktInChannel >= 2) { pktInChannel = 0; hopIdx = (hopIdx + 1) % N_HOP; }
  }
}
