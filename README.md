# HS175D — Reverse-Engineering a Consumer GPS Drone for RC-Free Control

A complete, replicable reverse-engineering study of the **Holy Stone HS175D** GPS
drone (a rebadged **SYMA X30 Pro**, firmware identity `SMX30PRO`). The end goal:
**fly the aircraft with the stock 2.4 GHz RC transmitter switched off**, by driving
the software- and debug-reachable control paths instead of the RF link.

This README is written as a **method guide**, not a manual for any one tool. Every
result below was obtained with commodity equipment (a USB SWD probe, OpenOCD, `adb`,
and a way to emit UDP/TCP packets). Where this repo happens to include a custom
Windows app, that is incidental — everything here can be reproduced from a shell.

> ⚠️ **Safety.** Driving the control path spins motors and can cause uncommanded
> thrust, flyaway, or injury. **All testing is done props-off, the airframe physically
> clamped, battery within reach.** Never send throttle without first confirming the
> aircraft is restrained.

> 🔐 **Scope.** This documents interoperability and security research on a drone you
> physically own. Credentials shown are the manufacturer's own factory defaults,
> identical on every unit.

<p>
  <img src="images/drone.jpg" width="420" alt="HS175D opened on the bench with FC board and Raspberry Pi Pico" />
  <img src="images/re_studio.jpg" width="420" alt="Drone RE Studio desktop app showing live video, telemetry, live debug, and RE Workbench" />
</p>

---

## 1. The one idea that explains everything: two brains

The HS175D is **two independent computers** wired together by a single serial cable.
Almost every confusing behavior comes from forgetting that, and that they sit at two
different trust levels.

| | **Application SoC** | **Flight Controller (FC)** |
|---|---|---|
| Chip | **Rockchip RV1109** (vision/AI SoC) | **MM32F103CBT6** (MindMotion, STM32F103 clone) |
| Core | Dual Cortex-A7 + RISC-V + NPU + ISP | single Cortex-M3, ~72 MHz |
| Memory | 16 MiB SPI NOR (external) | 128 KB flash + 20 KB SRAM (internal) |
| OS | **Embedded Linux** (Buildroot, kernel 4.19.111) | bare-metal / tiny RTOS, one control loop |
| Runs | camera, H.264/265 video, WiFi AP, `img_trans_app` | IMU fusion, PID, motor PWM, **arm authority** |
| You reach it via | **root shell** (adb 5555 / FTP 21) over WiFi | **SWD** + a TX-only boot-log UART |
| Trust level | open to you | locked: flash read-protected, **armed only by the RC** |

The two talk over **one UART, `/dev/ttyS1`**. The SoC's `img_trans_app` daemon
translates WiFi packets into the FC's serial protocol and relays telemetry back. The
RC transmitter talks to the **FC directly over its own RF link**, invisible to the SoC.

A deeper chip-by-chip breakdown (NPU, power, boot, sensor buses) is in
[`DRONE_ARCHITECTURE.md`](DRONE_ARCHITECTURE.md).

```
   [ Phone app / your packet source ]
        │  WiFi 2.4/5 GHz   (AP = 192.168.100.1)
        ▼
 ┌──────────────────────────┐
 │   RV1109  (Linux)        │  ← root: adb :5555, FTP :21
 │   camera · video · WiFi  │
 │   img_trans_app          │
 └───────────┬──────────────┘
             │  ttyS1 (UART) — the ONE internal bridge
             ▼
 ┌──────────────────────────┐
 │   MM32F103  Flight MCU    │  ← SWD (DAT/CLK/RST) + boot-UART
 │   IMU · PID · motors      │
 └─┬───┬───┬───┬────────────┘
   │   │   │   └── 2.4 GHz RC receiver  → ARM authority
   │   │   └────── GPS module (UART)
   │   └────────── gyro/compass/baro (I²C: SDA/SCL/INT)
   └────────────── optical-flow camera (down-facing) + 4× ESC/motor (PWM)
```

---

## 2. Board access — pads and chips

The FC board carries the MM32 on one side (next to the SWD pads) and a screw-down
gyro/IMU on the reverse (on the I²C bus). Silkscreen on the FC board: `X3C` /
`LGS79011RX7` / `REV:07` / `2021.07.21`.

> ✅ **Silkscreen conflict resolved 2026-07-11:** confirmed by direct read of the board — the marking
> is **`X3C`**, not `X30`. `Bench_Plan_2026-06-28.md`'s `X30` reading was a photo `0`↔`C` misread and
> has been corrected there too.

**Test pads broken out at the FC (5 wires + shared ground):**

| Pad(s) | Bus | Reaches |
|---|---|---|
| `DAT` (SWDIO/PA13), `CLK` (SWCLK/PA14), `RST` (NRST), `GND`, `VDD` | **SWD** | FC core debug — SRAM read/write, our main lever |
| `TX` (+ `RX`) | **UART** | the FC's serial link = the SoC-side `ttyS1` |
| `SDA`, `SCL`, `INT` | **I²C** | the gyro/IMU/compass (sensor inputs) |

<p>
  <img src="images/fc_board.jpg" width="240" alt="Annotated HS175D flight controller board showing SWD, GPS, and sensor test pads" />
  <img src="images/fc_swd_port.jpg" width="220" alt="Close-up of GND, DAT, CLK, RST, VDD, INT, and SDA SWD pads on the FC board" />
  <img src="images/drone_fc_re.jpg" width="260" alt="SWD and UART wires soldered to the HS175D flight controller board" />
  <img src="images/external_port_for_swd_tx_rx_3.jpg" width="260" alt="Permanent 5-pin SWD/UART header broken out above the front camera" />
</p>

<details>
<summary>More FC board, MM32 pinout &amp; nose-header photos</summary>
<p>
  <img src="images/fc_uart.png" width="520" alt="MM32F103CBT6 silkscreen and LQFP48 PB6/PB7 USART1_TX/RX pinout" />
  <img src="images/fc_ic.jpg" width="340" alt="MM32F103 / STM32F103 LQFP48 pinout diagram" />
</p>
<p>
  <img src="images/external_port_for_swd_tx_rx.jpg" width="260" alt="Internal routing of 5-pin nose header over FC board" />
  <img src="images/external_port_for_swd_tx_rx_2.jpg" width="260" alt="Close-up of nose header wiring and LEDs" />
  <img src="images/i_abused_the_board_a_little.png" width="220" alt="Close-up of MM32 pin tacking during bench testing" />
</p>
</details>

So there are **three independent buses into the flight controller** at one corner of
the board. SWD is the one that produced results; UART and I²C are open avenues.

> **BOOT0 note:** there is no broken-out BOOT0 pad, so the MM32's ROM UART-bootloader
> cannot be requested in software — entering it would need a hardware tack to BOOT0 +
> reset. Relevant if you ever attempt a UART reflash of the FC.

---

## 3. Getting into the OS (the RV1109 Linux side)

The drone is its own WiFi access point at **`192.168.100.1`**. Join it, then:

- **ADB — port 5555:** `adb connect 192.168.100.1:5555` → **root shell** (uid 0).
  This is the silent, undocumented door and the most useful one.
- **FTP — port 21:** user `HY819` / password `1663819` (*stupid-ftpd*, serverroot `/`,
  full read/write). Hardcoded in the stock Android app; identical on every unit.

> The drone **idle-powers-off in ~1–2 min** without an active control stream, which
> kills adb/FTP mid-task. Keep a control/keepalive stream running, or work quickly.

### Flash map (`cat /proc/mtd`) — this is the **SoC's** flash, not the FC's

| Partition | Size | Contents |
|---|---|---|
| mtd0 | 192 KB | IDBlock |
| mtd1 | 320 KB | u-boot |
| mtd2 | 128 KB | vnvm |
| mtd3 | 3 MB | boot (kernel) |
| **mtd4** | **11 MB** | **rootfs — read-only squashfs** (`/etc/*` cannot be edited in place) |
| mtd5 | 1.3 MB | userdata → **`/netPrivate`** (vfat rw, the only persistent writable area) |

Total ≈ 16 MiB = the external **XT25F128F-W** SPI NOR. Because you have root, you can
dump the entire SoC image with `dd if=/dev/mtdblockN` over adb — **no programmer
needed.** (An external CH341A + SOP8 clip reads the same chip in-circuit if you lack
root; see §8.)

> ⚠️ **`/netPrivate` is vfat over `mtdblock`, which is NOT power-safe.** A bare `sync`
> only reaches the block cache; an unclean power loss (battery yank) rolls it back to
> the factory state. Force a real NAND commit with
> `umount /netPrivate && mount -t vfat /dev/mtdblock5 /netPrivate`, then re-read to
> confirm. Upside: this makes persistent edits provably non-bricking — a hard power
> loss self-reverts to stock.

### WiFi band / AP (so a 2.4 GHz-only ESP32 can join)

- Live config = **`/tmp/hostapd.conf`** (RAM); `hostapd /tmp/hostapd.conf -B` runs it.
- **`/etc/hostapd.conf`** = stock baseline (5 GHz on some firmwares); **`/netPrivate/hostapd.conf`**
  = persistent override (boot copies it over `/tmp` via `/etc/wifi_switch.sh`).
- Band is `hw_mode` + `channel` (`g`/ch1–14 = 2.4 GHz, `a`/ch36+ = 5 GHz). Multiple
  stations that can talk to each other require **`ap_isolate=0`** (the default when the
  line is absent) and a sufficient `max_num_sta`.
- To apply: edit the conf, then `killall hostapd; hostapd /tmp/hostapd.conf -B` —
  but **fire it detached** (`setsid sh -c '…' &`) because restarting hostapd drops the
  very WiFi/adb link you're issuing the command over. On this busybox, `setsid -f` and
  `start-stop-daemon -b` do **not** work; plain `setsid … &` gets reaped — use
  `nohup setsid sh script </dev/null >/dev/null 2>&1 &`.
- **Self-heal:** a boot watchdog (`/netPrivate/selfheal.sh`) reverts to the stock AP if
  hostapd fails to start within ~120 s — your lockout net for band/config mistakes. It
  does **not** catch a *valid* config with a password you then can't match, which is why
  setting an AP password is the one change that can truly lock you out (no confirmed
  SoC-side recovery console). Treat SSID/password changes as high-risk.

Full filesystem/OS detail: [`docs/DEVICE_ACCESS.md`](docs/DEVICE_ACCESS.md).

---

## 4. How communication works

### 4a. WiFi ⇄ SoC (the phone-app protocol)

| Port | Proto | Role |
|---|---|---|
| `4646` | TCP | JSON `{"CMD":n,"PARAM":…}` — camera/video/files/system/firmware. **No flight commands** (they return "not supported" here). |
| `19798` | UDP | binary **stick/control** packets out, **telemetry** back (client binds local port `9961`). |
| `23333` | UDP | a sustained **session/keepalive token** (~10 Hz) that **gates** the control path. |
| `19200` | TCP | RTSP video (`rtsp://hy_syma:ls155633@192.168.100.1:19200/HYSymaH264VideoSMS`). |

**Stick frame** (UDP → 19798): wrapper `48 00 04 LL` + inner `68 01 0d <13-byte payload> XS`,
where `XS = XOR(inner[1 .. end-1])`.

- **Four axes**, one byte each, `0–255`, **center `0x80`** (all axes self-center).
  Byte order **roll, pitch, throttle, yaw**; **byte 2 = throttle** (confirmed live).
  Throttle is a climb-*rate* request to an autonomous controller, not raw motor PWM —
  `0x80` = hold altitude, `>0x80` = climb, `<0x80` = descend.
- **Discrete actions** (takeoff/land/…) = a bit pulsed for ~1 s into **payload[6]**.
- **Gimbal / calibration** = **payload[7]**.
- **Sequence matters:** the control packets must advance their sequence/counter — a
  static stream gets de-duplicated and ignored (see §7, corrections).

Authoritative wire detail: [`docs/PROTOCOL.md`](docs/PROTOCOL.md),
[`docs/COMMANDS.md`](docs/COMMANDS.md), [`docs/TIMINGS.md`](docs/TIMINGS.md).

### 4b. SoC ⇄ FC (the internal `ttyS1` protocol)

Decoded from `/img_trans/bin/ProtocolDesc.json` (the firmware's own descriptor):

- Frame format: `head = 0x58`, then `type`, `len`, payload, checksum.
- **`0x8b` = FC→SoC status/telemetry.** Its payload byte 13 carries positioning mode
  (`0x0e` = GPS, `0x02` = optical) — **read-only telemetry, not a control input.**
- **`0x68` = optical-flow frame** the SoC feeds *to* the FC (`flowX/flowY/quality`, ~25 Hz).
- Stick spec, photo/record flags, etc.

**Critical:** there is **no arm or mode-set command anywhere in this protocol.** The
SoC can request camera/telemetry actions, but **flight mode and arming are decided
inside the FC from the RC link** — `CMD_VEHICLE_MODE_SET` exists on the SoC side with a
**NULL handler**. That is *why* WiFi-only control can't arm: the lever simply isn't
wired on the SoC side.

---

## 5. The control problem, stated precisely

Two nested gates, both driven by the RC, block a pure-software takeoff:

1. **Arm gate** — motors won't spin until the RC sends the unlock gesture. RC-only over RF.
2. **Mode gate** — GPS vs optical positioning is chosen by the RC mode button, and only
   *after* arming.

In **GPS mode** the FC also refuses to fly without a GPS fix (indoors = no fix =
refusal). In **optical mode** there is no GPS dependency. So the path to RC-free flight
is: get the FC into **optical mode** and convince it it's armed — *without the RC.*

A pure-WiFi attack cannot do this **indoors / without a GPS fix** (the mode/arm levers
aren't on the SoC side). The hardware debug vector can — and, importantly, so can WiFi
**once the FC holds a real GPS lock** (see next paragraph).

> **Exception found (2026-07-02): WiFi arm *does* work under a real GPS lock.** With the
> drone holding a genuine GPS fix (≈13 sats, valid lat/lon) and the **RC never switched to
> optical**, the motors arm from an **over-WiFi throttle gesture** — throttle dragged up
> past ~240 then snapped back to `0x80`, mirroring the physical stick motion. So the arm
> gate is really *"RC **or** a satisfied positioning gate"*; a real GPS fix satisfies it and
> opens the WiFi arm path with no RC and no SWD. This makes **GPS-fix spoofing** a candidate
> arm lever alongside the SWD hold (§6) and RC-link impersonation (§6b). Detail in
> [`docs/RC_LINK_SNIFF.md`](docs/RC_LINK_SNIFF.md) §11.1–11.2.

---

## 6. The breakthrough: RC-free control via SWD

The FC's **internal flash is read-protected**, but its **SRAM (`0x20000000`, 20 KB) is
fully readable *and writable* over SWD while the core runs.** The mode/arm state the
firmware computes lives in that SRAM. By overwriting the optical-mode state faster than
the firmware recomputes it, you can hold the FC in optical mode with **no RC and no GPS**
— and the WiFi control path then accepts throttle and flies the aircraft.

**Equipment:** any CMSIS-DAP or ST-Link SWD probe (we used a Raspberry Pi Pico flashed
with `debugprobe`), wired `GP→CLK`, `GP→DAT`, `GND→GND` to the FC SWD pads; the FC on
its own battery; props off. Driver: **OpenOCD**.

**Confirm the link and read SRAM:**
```
openocd -f interface/cmsis-dap.cfg -c "transport select swd" -f target/stm32f1x.cfg \
        -c init -c "dump_image sram.bin 0x20000000 0x5000" -c shutdown
```
You should see `DPIDR 0x2ba01477`, `Cortex-M3 r2p1`. (Note: the clone returns
`device id = 0` to the stm32f1x flash driver, so use raw `mdw`/`mwb`/`dump_image`, not
the flash driver.)

**Find the mode flags (method, since absolute values drift per boot):** capture SRAM in
three states with the RC on — *locked-GPS*, *unlocked-GPS*, *unlocked-optical* — using
`dump_image` for each, then diff them with a within-state noise filter (drop any byte
that differs between two dumps of the *same* state). The bytes that are stable in each
state but change *unlocked-GPS → optical* are the mode set. Float/exponent runs
(e.g. ascending `3f→40`, `c1→c2`) are live control math — **exclude them**; freezing
them triggers an alarm state. The load-bearing discrete flag is **`0x20000230`
(`00`=GPS → `01`=optical)**, consistent across boots.

**Hold the mode (the actual technique):** the firmware reverts a one-shot write within
~0.3–1 s, so you must **re-write the whole set continuously (~every 20 ms) on the
running target — no halt.** An OpenOCD Tcl loop of `mwb` writes does this:
```
proc hold_optical {} {
  while {1} {
    mwb 0x20000230 0x01   ;# mode enum → optical  (load-bearing)
    mwb 0x2000010d 0x00 ; mwb 0x2000010e 0x00 ; mwb 0x2000010f 0x00
    mwb 0x2000011f 0x00 ; mwb 0x200006c2 0x05 ; mwb 0x200006cb 0x05
    mwb 0x20000730 0x00 ; mwb 0x20000731 0x00 ; mwb 0x20000bad 0x02
    sleep 20
  }
}
```
> **On `0x20000bad`:** later analysis (originally `RESUME.md`, now absorbed into
> [`docs-hub/pages/flight-controller.html`](docs-hub/pages/flight-controller.html)) found this byte is a **flight-state
> sequence counter** (`00`=RC off → `02`=RC on → `04`=armed …) with **per-boot variance**,
> **not** a clean GPS/optical flag. It is held here as part of the *set*, but don't read a
> fixed meaning into the `0x02` — the load-bearing mode flag is `0x20000230`, and the
> principle is to hold the whole set (see the "no single-byte input lever" note below).

With this loop running (RC off, GPS unplugged), sending WiFi throttle spins the motors,
and a **pure throttle-up takes off** — genuine optical-mode behavior, no RC, no GPS, no
takeoff command required. This is the achievable RC-free flight target, demonstrated
props-off.

**What it is and isn't:** this is a continuous *overpower* of firmware **outputs**, not
a clean switch. We confirmed (by forcing every discrete candidate one at a time and
watching for a cascade) that **no single SRAM byte is a usable *input* lever** — the
nested RC-gated state machine cannot be tripped by one write; it must be held. The
endgame is therefore an **ESP32 acting as a wireless SWD probe (CMSIS-DAP over WiFi)**
that holds the set untethered, joined to the drone's own AP.

---

## 6b. The RC link — sniffing the arm authority directly

The SWD hold (§6) *overpowers* firmware outputs; it never cleanly **arms**. Arm authority
lives entirely on the **2.4 GHz RC link** (§5), and the newest workstream attacks that
link head-on: **tap the SPI bus between the RC transmitter's MCU and its radio chip** to
read — and ultimately impersonate — the arm/bind/channel protocol.

- **Radio:** the RC243 link uses a **BK2425** (a Beken **nRF24L01+ clone**; same SPI
  command set and air-protocol family) behind an AT2401C-class PA. Because it's nRF24-
  compatible, an **nRF24L01+ module can impersonate it** once the protocol is known.
- **Tool:** a **Raspberry Pi Pico flashed with `sigrok-pico`** used as a cheap SPI logic
  analyzer (a *different* firmware role from the `debugprobe` SWD Pico in §6). Wires are
  soldered to the module header and read with **sigrok-cli / PulseView** (nightly builds —
  the `raspberrypi-pico` driver isn't in stable).
- **Key gotcha:** probing **CE or CSN directly stops the RC from booting** (they're
  level-sensitive; the Pico's input pull tugs them off their idle level). Fix: **drop CE**
  and put a **1 kΩ series resistor in the CSN line** — the analyzer still reads it but no
  longer loads the bus.
- **Status (2026-07-02):** the link protocol is **largely decoded**. Steady-state frame =
  `25 <ch>  A0 <10-byte payload>` (only two commands: `0x25` = W RF_CH set hop channel,
  `0xA0` = W_TX_PAYLOAD). The **optical-mode flag is payload byte 6 = `0x40`** (the real RC pulses
  it *momentarily* at the button-press edge; our impersonator *holds* it continuously and the drone
  accepts both — see [`docs/RC_LINK_SNIFF.md`](docs/RC_LINK_SNIFF.md) §8.1). Hop rotation
  `19→29→39→49`, 2 packets/channel, ~4.4 ms period. Boot-config
  burst captured (TX_ADDR `AB AC AD AE AF`, 1 Mbps, 2-byte CRC, EN_AA off).
- **✅ Resolved 2026-07-03/04:** the address mismatch was a byte-order issue in the free-run
  decode, not a wrong capture — `esp32_nrf24_rc_listen` parked on the address **reversed**
  and heard the real RC's live packets, confirming `LINK_ADDR = 2F 6D 23 58 A1` on hop
  `19/29/39/49`. The bind address (`AB AC AD AE AF`, channels `09/20/30/40`) was confirmed
  separately off the RC's cold-boot SPI burst. `esp32_nrf24_optical_tx` now does full
  RC-free replay (neutral/optical/ARM), confirmed over the air — see
  [`docs/WRITEUP.md`](docs/WRITEUP.md) for the full writeup.

<p>
  <img src="images/rf_board.jpg" width="420" alt="RC transmitter PCB SM-227-8KT V1 with BK2425-PA-1ST radio daughterboard" />
  <img src="images/rf_ic.jpg" width="220" alt="Close-up of Beken BK2425 transceiver and PA on daughterboard" />
  <img src="images/drone_rf_re_1.jpg" width="260" alt="Raspberry Pi Pico sigrok-pico logic analyzer tapping the RC SPI bus" />
</p>
<p>
  <img src="images/esp32_with_nrf24l01.jpeg" width="340" alt="Custom ESP32 and nRF24L01+ PA/LNA impersonator with decoupling cap" />
  <img src="images/xbox_controller_to_esp32.jpg" width="380" alt="Xbox Bluetooth controller paired to ESP32 and nRF24L01+ alongside the HS175D" />
  <img src="images/phone_for_power_only.jpg" width="380" alt="Android MAUI control app with phone powering the ESP32 and nRF24L01+ over USB-OTG" />
</p>

<details>
<summary>BK2425 pinout &amp; SPI/EEPROM tap close-ups</summary>
<p>
  <img src="images/rf_ic_pins_1.jpg" width="460" alt="BK2425 8-pin VDD/CE/CSN/SCLK/MOSI/MISO/IRQ/GND pinout table" />
  <img src="images/rf_ic_pins_2.jpg" width="180" alt="BK2425 pin header diagram" />
</p>
<p>
  <img src="images/rf_ic_wire_3.jpg" width="200" alt="Color-coded SPI pigtails soldered to BK2425 header" />
  <img src="images/rf_ic_wire_2.jpg" width="340" alt="SPI pigtails and 24C02 I2C EEPROM enamel taps on RC PCB" />
  <img src="images/rf_ic_wire_1.jpg" width="340" alt="Logic analyzer clips and inline 1 kOhm CSN series resistor on bench" />
</p>
</details>

Full method, wiring color-code, software/install notes, capture recipe, and the
impersonation/EEPROM plan: [`docs/RC_LINK_SNIFF.md`](docs/RC_LINK_SNIFF.md).

---

## 7. What we got wrong (corrected)

This project ran for days on top of three undiagnosed bugs that poisoned most of the
early **negative** results. If you replicate, avoid these:

1. **A second debug session steals the SWD probe.** Opening a separate "watch"
   (a 2nd OpenOCD/gdb/telnet) against the same target pulls the probe away from the
   holding session, killing the hold — which we misread as the *firmware* gating us.
   **Run one OpenOCD session only.** Use the in-session readback for live values.
2. **Throttle/neutral must be centered at `0x80`.** Early frames sent throttle from 0;
   inputs that "did nothing" were malformed, not refused.
3. **Control packets must increment their sequence.** A static stream is de-duplicated
   and dropped — again read as a refusal.

Other corrections to earlier assumptions:

- **"Arming is RC-only / RC-free flight is impossible"** — *wrong.* The SWD SRAM hold
  achieves RC-free, GPS-free flight (§6); and a **pure-WiFi throttle gesture arms the drone
  whenever it holds a real GPS lock** (§5, 2026-07-02) — no RC, no SWD. Pure-WiFi still
  can't arm *indoors / without a fix*, which is the only case where the original claim held.
- **The `0x8b` byte-13 mode value is telemetry, not the gate** — forcing it does nothing.
- **GPS is not the gate** — the optical hold works with the GPS module physically
  unplugged.
- **SWD-forced SRAM bytes are outputs, not inputs** — the firmware recomputes them from
  real RC/sensor inputs, so they revert unless held continuously.
- **The 16 MiB flash is the camera SoC's, not the FC's** (§8).

---

## 8. Firmware acquisition (state of play)

- **SoC (RV1109) firmware: fully obtainable.** It's the 16 MiB XT25F128F image —
  u-boot, a `tee.bin`, an ARM kernel, and an **xz SquashFS rootfs**, all **unencrypted,
  unsigned, no secure boot.** Dump it via root over `/dev/mtdblock*`, or externally with
  a CH341A + SOP8 clip + `flashrom`. (An academic study by Florida Tech —
  *More, Sudhakaran, Carvalho, arXiv:2605.11040* — independently extracted and validated
  this exact image; it's a useful cross-reference for the SoC side.)
- **FC (MM32) firmware: not obtainable on our unit.** The internal flash is clone
  read-protected: debug reads *and* a CPU-executed copy-stub both return scrambled/lossy
  data while instruction-fetch stays clean — a die-internal protection, not a wiring
  fault. The same paper read an MM32 cleanly on *their* unit, so **RDP state varies per
  unit/revision** — worth one clean attempt, but expect it locked.
- **No FC firmware on the SoC.** We searched the rooted rootfs: there is no FC blob and
  no SoC→MCU reflash path (`img_trans_app`'s update code flashes only the SoC's own
  mtd3/mtd4). The flight controller is a **sealed island**: its firmware is reachable
  only by SWD (locked here) or its UART bootloader (no BOOT0 pad).

So firmware-level RE of the *flight logic* is currently blocked on our unit; the SRAM
behavioral approach (§6) is what works. The SoC side is wide open.

---

## 9. Replication walkthrough (equipment-agnostic)

**You need:** the drone + its RC (for capturing armed/optical states); a WiFi-capable
host; `adb` (any platform-tools); a USB SWD probe + OpenOCD; optionally a USB-UART
adapter (FC boot console) and a CH341A + SOP8 clip (external SoC flash read). No special
software beyond these.

1. **Open the OS.** Join `192.168.100.1`; `adb connect 192.168.100.1:5555`; explore.
   Dump the SoC flash (`dd`/`nanddump` the mtd partitions) for offline analysis.
2. **Map the WiFi protocol.** Capture the phone↔drone traffic (pcap at the wire — the
   device has no tcpdump). Confirm ports 4646/19798/23333/19200 and the stick frame
   (§4a). Reproduce the control stream from any UDP client: 23333 keepalive + advancing,
   `0x80`-centered, sequence-incrementing stick frames to 19798.
3. **Wire SWD to the FC.** Identify the `DAT/CLK/RST/GND` pads by the MM32; attach the
   probe; confirm `DPIDR` and a clean SRAM read with OpenOCD (§6).
4. **Capture the mode states.** With the RC on, `dump_image` SRAM in locked-GPS,
   unlocked-GPS, and unlocked-optical; diff with a noise filter to isolate the mode set;
   identify `0x20000230` and the discrete cluster.
5. **Hold optical, RC off.** Run the continuous `mwb` hold loop (one OpenOCD session,
   no watchpoints, no second session), then drive throttle over WiFi. Motors spin;
   throttle-up takes off. Props **off**.
6. **(Endgame) Untether.** Port the hold loop onto an ESP32 wireless SWD probe joined to
   the drone's AP, so no PC/cable is required.

Pitfalls that will waste your time if ignored: the idle-off timer (§3), the three
confounds (§7), per-boot SRAM value drift (capture fresh each boot), and the
not-power-safe `/netPrivate` (§3).

---

## 10. Status

- [x] Root OS access (adb/FTP); SoC flash fully dumpable; filesystem & flash map mapped
- [x] WiFi protocol decoded (control 19798, gate 23333, CMD 4646, RTSP 19200); stick
      frame + XOR checksum solved; throttle = byte 2; sequence-increment requirement found
- [x] `img_trans_app` / `ProtocolDesc.json` decoded; **no SoC-side arm/mode lever** confirmed
- [x] SWD into the MM32; SRAM read/write on the running core
- [x] **RC-free, GPS-free optical flight demonstrated** via the continuous SRAM hold (props off)
- [x] Single-byte "clean latch" ruled out (cascade tests negative) — hold is inherent
- [x] Three measurement confounds identified and corrected (probe-theft, throttle, sequence)
- [x] **RC-link SPI tap working** — Pico-as-logic-analyzer on the MM32⇄BK2425 bus; SPI
      decoding cleanly (CLK=D2, MOSI=D5)
- [x] **RC-link protocol decoded** — frame `25<ch> A0<10B payload>`; optical flag = payload
      byte 6 `0x40`; hop `19→29→39→49`; boot config captured (free-running decode)
- [x] **WiFi arm via GPS lock demonstrated** (2026-07-02) — throttle gesture arms with a real
      GPS fix, no RC, no SWD
- [x] **RC-link params confirmed (2026-07-03/04)** — `LINK_ADDR = 2F 6D 23 58 A1` (reversed
      byte order from the free-run capture), hop `19/29/39/49`; bind address `AB AC AD AE AF`
      on `09/20/30/40` confirmed off the cold-boot SPI burst
- [x] **ESP32 + nRF24L01+ RC-link impersonator working** — full RC-free replay (neutral,
      held optical, ARM/motor-idle burst), confirmed over the air; see
      [`esp32_nrf24_optical_tx`](esp32_nrf24_optical_tx/esp32_nrf24_optical_tx.ino) and
      [`docs/WRITEUP.md`](docs/WRITEUP.md) (unredacted)
- [x] **Full 10-byte RF control frame map + checksum solved (2026-08-04)** —
      `CK = ((XOR b0..b8) + 0x55) & 0xFF` (24/24 match), echo-reply bind probe
      ([`esp32_nrf24_bind_ack`](esp32_nrf24_bind_ack/esp32_nrf24_bind_ack.ino)), and
      Xbox Bluetooth → RF controller
      ([`esp32_xbox_rf_controller`](esp32_xbox_rf_controller/esp32_xbox_rf_controller.ino))
- [x] **Reconstructed RV1109 onboard NPU stack in `/tmp`** — missing `galcore_puma.ko` +
      OpenVX mini + `rknn_server` pushed over adb to run persistent `yolov5s` live inside
      the desktop app (`NpuBringup.cs`, `VideoPanel.cs`); see
      [`docs-hub/pages/npu.html`](docs-hub/pages/npu.html)
- [x] **RAM-only RV1109 → Gemini AI vision & visual-servoing bridge (2026-12-23)** — static
      Cortex-A7 musl sidecar built via local Zig 0.13.0, on-device JPEG quality + scaling,
      decoupled 10 FPS `libmpv` feeder + 10 Hz UDP `23333` keepalive, live centering
      box/arrow dashboard; see
      [`tools/npu_api_bridge/README.md`](tools/npu_api_bridge/README.md)
- [ ] FC (MM32) firmware — RDP-locked on this unit; no SoC-side copy; blocked
- [ ] Untethered ESP32 wireless-SWD hold — design stage
- [ ] Waypoint/follow-me coordinate frame (autonomous GPS primitive) — partially decoded

---

## 11. Companion documents

- [`DRONE_ARCHITECTURE.md`](DRONE_ARCHITECTURE.md) — chip-by-chip hardware breakdown
- [`docs-hub/index.html`](docs-hub/index.html) — browsable HTML documentation hub (fast-lookup tables)
- [`docs/WRITEUP.md`](docs/WRITEUP.md) — complete, unredacted RC-link bypass writeup (exact bind/hop/frame/checksum values)
- [`tools/npu_api_bridge/README.md`](tools/npu_api_bridge/README.md) — RAM-only RV1109 → Gemini visual-servoing bridge
- [`docs/RC_LINK_SNIFF.md`](docs/RC_LINK_SNIFF.md) — RC-link SPI tap (BK2425), Pico logic
  analyzer, wiring color-code, 1 kΩ fix, sigrok software/install, capture recipe
- [`docs/REFERENCE.md`](docs/REFERENCE.md) — full inside-and-out device reference
- [`docs/PROTOCOL.md`](docs/PROTOCOL.md) — WiFi wire protocol (ports, frames, checksums)
- [`docs/COMMANDS.md`](docs/COMMANDS.md) — TCP-4646 CMD table
- [`docs/SENSORS.md`](docs/SENSORS.md) — cameras, optical flow, GPS/IMU
- [`docs/DEVICE_ACCESS.md`](docs/DEVICE_ACCESS.md) — root shell, filesystem, WiFi how-to
- [`docs/TIMINGS.md`](docs/TIMINGS.md) — protocol cadences
- [`docs/RESEARCH.md`](docs/RESEARCH.md) — OEM lineage / protocol-family placement
- [`drone_protocol/`](drone_protocol/) — the `img_trans_app` binary, strings, disassembly tooling

> This repo also contains a custom Windows automation app, but it is **not** required to
> reproduce any result here — it only wraps the `adb` / OpenOCD / packet operations
> described above.
