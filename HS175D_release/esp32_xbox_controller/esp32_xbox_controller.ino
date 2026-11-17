/*
  esp32_xbox_controller — read an Xbox Bluetooth controller via Bluepad32
  =========================================================================
  Standalone sketch, kept completely separate from every nRF24/RF24-based .ino in this
  repo so nothing there is touched. Purpose: connect an Xbox Bluetooth controller to an
  ESP32 and print its stick/button/trigger state to Serial — a first step before wiring
  this into anything that drives the drone.

  REQUIRES A DIFFERENT ARDUINO CORE than every other sketch in this repo. Bluepad32 needs
  its own BTstack-based ESP32 core, not the standard Bluedroid one the other sketches use
  (BluetoothSerial in optical_tx.ino, etc.):
    1. Arduino IDE > Preferences > Additional Board Manager URLs — add the Bluepad32 core
       URL. Get the current one from https://github.com/ricardoquesada/bluepad32 (the
       README's Arduino setup section) since it has changed over time and an old URL
       here could silently point at a stale release.
    2. Boards Manager: install "ESP32 Bluepad32" (a separate entry from plain "ESP32").
    3. Select an "ESP32 Bluepad32" board to flash this sketch — the regular ESP32 Arduino
       core will NOT compile Bluepad32.h at all.

  Controller compatibility: only Bluetooth-capable Xbox controllers pair this way — the
  Xbox One S controller (flat button layout, model 1708) or Xbox Series X|S controller.
  The original Xbox One controller (rounded button, model 1537/1697) has no Bluetooth
  radio, only proprietary Xbox Wireless via USB dongle — it will never show up here.

  Pairing: power the controller on with the Xbox button, then hold the small pair button
  on top until the Xbox button flashes fast. It should show up below as connected.
  Bluepad32 remembers the pairing across ESP32 reboots.

  Hardware: any ESP32 board — Bluetooth only, no SPI/GPIO wiring needed for this sketch.
*/

#include <Bluepad32.h>

ControllerPtr controllers[BP32_MAX_GAMEPADS];

void onConnectedController(ControllerPtr ctl) {
  for (int i = 0; i < BP32_MAX_GAMEPADS; i++) {
    if (controllers[i] == nullptr) {
      Serial.printf("Controller connected, slot %d\n", i);
      controllers[i] = ctl;
      return;
    }
  }
  Serial.println("Controller connected but no free slot");
}

void onDisconnectedController(ControllerPtr ctl) {
  for (int i = 0; i < BP32_MAX_GAMEPADS; i++) {
    if (controllers[i] == ctl) {
      Serial.printf("Controller disconnected, slot %d\n", i);
      controllers[i] = nullptr;
      return;
    }
  }
}

void setup() {
  Serial.begin(115200);
  Serial.println("\nXBOX CONTROLLER — Bluepad32. Put the controller into pairing mode now.");
  BP32.setup(&onConnectedController, &onDisconnectedController);
}

void loop() {
  BP32.update();

  for (int i = 0; i < BP32_MAX_GAMEPADS; i++) {
    ControllerPtr ctl = controllers[i];
    if (ctl && ctl->isConnected() && ctl->hasData() && ctl->isGamepad()) {
      Serial.printf("[%d] LX:%4d LY:%4d RX:%4d RY:%4d  L2:%3d R2:%3d  btns:0x%04X dpad:0x%02X\n",
        i, ctl->axisX(), ctl->axisY(), ctl->axisRX(), ctl->axisRY(),
        ctl->throttle(), ctl->brake(), ctl->buttons(), ctl->dpad());
    }
  }
  delay(20);
}
