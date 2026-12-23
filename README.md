<div align="center">

# HS175D — Reverse-Engineering a Consumer GPS Drone

**End-to-end hardware, RF, Wi-Fi, embedded Linux, and onboard NPU study of the Holy Stone HS175D / SYMA X30 Pro (`SMX30PRO`)**

[![Platform](https://img.shields.io/badge/Platform-HS175D%20%2F%20SYMA%20X30%20Pro-0f766e?style=flat-square)](#1-the-one-idea-that-explains-everything-two-brains)
[![SoC](https://img.shields.io/badge/SoC-Rockchip%20RV1109%20(Linux%204.19)-2563eb?style=flat-square)](#3-getting-into-the-os-the-rv1109-linux-side)
[![MCU](https://img.shields.io/badge/FC-MM32F103CBT6%20(SWD)-7c3aed?style=flat-square)](#6-the-breakthrough-rc-free-control-via-swd)
[![RF](https://img.shields.io/badge/RF-BK2425%20%2F%20nRF24L01%2B-d97706?style=flat-square)](#6b-the-rc-link--sniffing-the-arm-authority-directly)
[![NPU](https://img.shields.io/badge/NPU-YOLOv5s%20%2B%20Gemini%20Bridge-059669?style=flat-square)](#10-status)

<br />

<img width="848" height="294" alt="image" src="https://github.com/user-attachments/assets/c6028614-a411-405a-983d-e8fe96aeb436" />

<br />

[Architecture](#1-the-one-idea-that-explains-everything-two-brains) ·
[Board Access](#2-board-access--pads-and-chips) ·
[Linux & Wi-Fi](#3-getting-into-the-os-the-rv1109-linux-side) ·
[Protocols](#4-how-communication-works) ·
[SWD Bypass](#6-the-breakthrough-rc-free-control-via-swd) ·
[RF Replication](#6b-the-rc-link--sniffing-the-arm-authority-directly) ·
[Walkthrough](#9-replication-walkthrough-equipment-agnostic) ·
[Status](#10-status) ·
[Docs](#11-companion-documents)

</div>

---

The end goal: **fly the aircraft with the stock 2.4 GHz RC transmitter switched off**, by driving the software- and debug-reachable control paths instead of the RF link — and document every layer of the hardware stack so anyone with commodity tools (a USB SWD probe, OpenOCD, `adb`, and a UDP/TCP sender) can reproduce it.

Where this repo includes a custom Windows app, that is incidental — everything here can be reproduced from a shell.

### Why This Project Is Unique

To the best of our knowledge, this is the **first publicly documented end-to-end reverse engineering of the Holy Stone HS175D / SYMA X30 Pro** — covering the entire dual-link GPS/RTH/FPV stack in a single repository:

| Layer | What This Repo Covers | Closest Prior Public Work |
|---|---|---|
| **2.4 GHz BK2425 RF link** | Full bind/pair handshake, hopping table (`0x19/0x29/0x39/0x49`), 10-byte frame map, checksum, ESP32 + nRF24L01+ TX & Bluetooth Xbox controller | RF-only protocols for older toy drones (`DIY-Multiprotocol-TX-Module`, `DeviationTX`, `nrf24_multipro`) |
| **Wi-Fi (2.4 / 5 GHz) + FPV** | UDP/TCP control frames, `23333` keepalive, RTSP stream, and AP band switching | Wi-Fi/app-only repos on other Holy Stone models (`HS720`, `h120d-protocol`) |
| **Flight controller access** | MM32F103CBT6 SWD live SRAM read/write, UART, and I²C bus mapping | Not covered in HS175D RF/app repos |
| **Embedded Linux SoC** | RV1109 Buildroot (kernel `4.19.111`) root shell (`adb` / FTP) & full SPI NOR map | SPI flash acquisition/static analysis (More, Sudhakaran & Carvalho, Florida Tech) |
| **Onboard NPU & AI bridge** | Reconstructed runtime (`galcore_puma.ko` + OpenVX mini + `rknn_server`) running **YOLOv5s** in `/tmp`, plus RAM-only Gemini visual-servoing bridge ([`tools/npu_api_bridge/`](tools/npu_api_bridge/)) | Camera-only RV1109 NPU integration (`OpenIPC/majestic`) |

> [!WARNING]
> **Safety.** Driving the control path spins motors and can cause uncommanded thrust, flyaway, or injury. **All testing is done props-off, the airframe physically clamped, battery within reach.** Never send throttle without first confirming the aircraft is restrained.

> [!NOTE]
> **Scope.** This documents interoperability and security research on a drone you physically own. Credentials shown are the manufacturer's own factory defaults, identical on every unit.

---

## 1. The one idea that explains everything: two brains

The HS175D is **two independent computers** wired together by a single serial cable. Almost every confusing behavior comes from forgetting that, and that they sit at two different trust levels.

| | **Application SoC** | **Flight Controller (FC)** |
|---|---|---|
| **Chip** | **Rockchip RV1109** (vision/AI SoC) | **MM32F103CBT6** (MindMotion, STM32F103 clone) |
| **Core** | Dual Cortex-A7 + RISC-V + NPU + ISP | Single Cortex-M3, ~72 MHz |
| **Memory** | 16 MiB SPI NOR (external) | 128 KB flash + 20 KB SRAM (internal) |
| **OS** | **Embedded Linux** (Buildroot, kernel 4.19.111) | Bare-metal / tiny RTOS, one control loop |
| **Runs** | Camera, H.264/265 video, WiFi AP, `img_trans_app` | IMU fusion, PID, motor PWM, **arm authority** |
| **Access** | **Root shell** (`adb :5555` / `FTP :21`) over WiFi | **SWD** + a TX-only boot-log UART |
| **Trust level** | Open to you | Locked: flash read-protected, **armed only by the RC** |

The two talk over **one UART, `/dev/ttyS1`**. The SoC's `img_trans_app` daemon translates WiFi packets into the FC's serial protocol and relays telemetry back. The RC transmitter talks to the **FC directly over its own RF link**, invisible to the SoC. A deeper chip-by-chip breakdown (NPU, power, boot, sensor buses) is in [`DRONE_ARCHITECTURE.md`](DRONE_ARCHITECTURE.md).

```mermaid
flowchart TB
    Phone["Phone App / Packet Source"] -->|"WiFi 2.4/5 GHz · AP 192.168.100.1"| SoC

    subgraph SoC["Rockchip RV1109 (Embedded Linux)"]
        SoCDesc["root: adb :5555 · FTP :21<br/>camera · video · WiFi · img_trans_app · NPU"]
    end

    SoC -->|"ttyS1 (UART) — the ONE internal bridge"| FC

    subgraph FC["MM32F103CBT6 Flight Controller"]
        FCDesc["SWD (DAT/CLK/RST) + boot-UART<br/>IMU · PID · motors"]
    end

    FC --> RF["2.4 GHz RC Receiver (BK2425) → ARM authority"]
    FC --> GPS["GPS Module (UART)"]
    FC --> IMU["Gyro / Compass / Baro (I²C: SDA/SCL/INT)"]
    FC --> OF["Optical-Flow Camera + 4× ESC / Motor (PWM)"]
```

<p align="center">
  <img src="images/re_studio.jpg" width="600" alt="Drone RE Studio desktop app showing live video, telemetry, live debug, and RE Workbench" /><br />
  <sub><b>Drone RE Studio (Windows desktop app)</b> — live FPV video, telemetry readout, onboard NPU/YOLOv5s integration, live debug console, and the RE Workbench used to drive and inspect the drone during reverse engineering.</sub>
</p>

<br />

<p align="center">
  <img src="images/drone.jpg" width="420" alt="HS175D opened on the bench with FC board and Raspberry Pi Pico" /><br />
  <sub><b>Bench setup</b> — HS175D opened up with the flight controller board exposed alongside the Raspberry Pi Pico probe.</sub>
</p>

<br />

<p align="center">
  <img src="images/android-app-screenshot.jpg" width="600" alt="Custom Android MAUI control app showing live FPV video, artificial horizon, virtual sticks, Batt 4/4, Sats 19, and Arm toggle" /><br />
  <sub><b>Custom Android control app (.NET MAUI)</b> — connected directly to <code>192.168.100.1</code> with live RTSP video, artificial horizon overlay, dual virtual sticks, battery/GPS telemetry (<code>Batt: 4/4</code>, <code>Sats: 19</code>), an <code>Arm</code> toggle, and gimbal controls.</sub>
</p>

---

## 2. Board access — pads and chips

The FC board carries the MM32 on one side (next to the SWD pads) and a screw-down gyro/IMU on the reverse (on the I²C bus). Silkscreen on the FC board: `X3C` / `LGS79011RX7` / `REV:07` / `2021.07.21`.

> [!IMPORTANT]
> **Silkscreen note (2026-07-11):** Confirmed by direct read of the board — the marking is **`X3C`**, not `X30` (an earlier photo misread `0`↔`C`).

**Test pads broken out at the FC (5 wires + shared ground):**

| Pad(s) | Bus | Reaches |
|---|---|---|
| `DAT` (SWDIO/PA13), `CLK` (SWCLK/PA14), `RST` (NRST), `GND`, `VDD` | **SWD** | FC core debug — SRAM read/write, our main lever |
| `TX` (+ `RX`) | **UART** | The FC's serial link = the SoC-side `ttyS1` |
| `SDA`, `SCL`, `INT` | **I²C** | The gyro/IMU/compass (sensor inputs) |

<p align="center">
<img width="250" height="450" alt="fc_swd_port" src="https://github.com/user-attachments/assets/b40671a5-4ce3-45ad-b161-54f2fe309495" />
<img width="250" height="333" alt="drone_fc_re" src="https://github.com/user-attachments/assets/e10f32b5-97e8-48d2-a72d-7279514176c3" />
<img width="274" height="476" alt="{78C0AC03-BD4E-4136-9214-FE0B0AD60ACF}" src="https://github.com/user-attachments/assets/645a245e-505e-4fa9-876f-155b33e888ea" />
</p>

<p align="center">
  <img src="images/fc_board.jpg" width="240" alt="Annotated HS175D flight controller board showing SWD, GPS, and sensor test pads" />
  <img src="images/external_port_for_swd_tx_rx_3.jpg" width="240" alt="Permanent 5-pin SWD/UART header broken out above the front camera" />
  <img src="images/external_port_for_swd_tx_rx.jpg" width="240" alt="Internal routing of 5-pin nose header over FC board" />
  <img src="images/external_port_for_swd_tx_rx_2.jpg" width="240" alt="Close-up of nose header wiring and LEDs" />
</p>
<p align="center">
  <img src="images/fc_uart.png" width="440" alt="MM32F103CBT6 silkscreen and LQFP48 PB6/PB7 USART1_TX/RX pinout" />
  <img src="images/fc_ic.jpg" width="290" alt="MM32F103 / STM32F103 LQFP48 pinout diagram" />
  <img src="images/i_abused_the_board_a_little.png" width="190" alt="Close-up of MM32 pin tacking during bench testing" />
</p>

So there are **three independent buses into the flight controller** at one corner of the board. SWD is the one that produced results; UART and I²C are open avenues.

> [!TIP]
> **BOOT0 note:** There is no broken-out `BOOT0` pad, so the MM32's ROM UART-bootloader cannot be requested in software — entering it would need a hardware tack to `BOOT0` + reset. Relevant if you ever attempt a UART reflash of the FC.

---

## 3. Getting into the OS (the RV1109 Linux side)

The drone is its own WiFi access point at **`192.168.100.1`**. Join it, then:

| Service | Port | Access | Notes |
|---|---|---|---|
| **ADB** | `5555` | `adb connect 192.168.100.1:5555` → **root shell** (`uid 0`) | Silent, undocumented door — most useful |
| **FTP** | `21` | user `HY819` / pass `1663819` (*stupid-ftpd*, root `/`, R/W) | Hardcoded in stock Android app; identical on every unit |

> [!IMPORTANT]
> The drone **idle-powers-off in ~1–2 min** without an active control stream, which kills `adb`/FTP mid-task. Keep a control/keepalive stream running (`UDP 23333`), or work quickly.

### Flash map (`cat /proc/mtd`) — the **SoC's** flash, not the FC's

| Partition | Size | Contents |
|---|---|---|
| `mtd0` | 192 KB | IDBlock |
| `mtd1` | 320 KB | `u-boot` |
| `mtd2` | 128 KB | `vnvm` |
| `mtd3` | 3 MB | `boot` (kernel) |
| **`mtd4`** | **11 MB** | **rootfs — read-only squashfs** (`/etc/*` cannot be edited in place) |
| `mtd5` | 1.3 MB | userdata → **`/netPrivate`** (`vfat` rw, the only persistent writable area) |

Total ≈ 16 MiB = external **XT25F128F-W** SPI NOR. With root, dump the entire SoC image via `dd if=/dev/mtdblockN` over `adb` — **no programmer needed** (an external CH341A + SOP8 clip reads the same chip in-circuit if you lack root; see §8).

> [!WARNING]
> **`/netPrivate` is `vfat` over `mtdblock` (NOT power-safe).** A bare `sync` only reaches the block cache; an unclean power loss (battery yank) rolls it back to the factory state. Force a real NAND commit with `umount /netPrivate && mount -t vfat /dev/mtdblock5 /netPrivate`, then re-read to confirm. Upside: this makes persistent edits provably non-bricking — a hard power loss self-reverts to stock.

<details>
<summary><b>WiFi band / AP configuration (2.4 GHz ↔ 5 GHz for ESP32 access)</b></summary>

<br />

- Live config = **`/tmp/hostapd.conf`** (RAM); `hostapd /tmp/hostapd.conf -B` runs it.
- **`/etc/hostapd.conf`** = stock baseline (5 GHz on some firmwares); **`/netPrivate/hostapd.conf`** = persistent override (boot copies it over `/tmp` via `/etc/wifi_switch.sh`).
- Band is `hw_mode` + `channel` (`g`/ch1–14 = 2.4 GHz, `a`/ch36+ = 5 GHz). Multiple stations that can talk to each other require **`ap_isolate=0`** (default when absent) and a sufficient `max_num_sta`.
- To apply: edit the conf, then `killall hostapd; hostapd /tmp/hostapd.conf -B` — **fire it detached**, because restarting `hostapd` drops the WiFi/`adb` link you're on. On this busybox, `setsid -f` and `start-stop-daemon -b` do **not** work; plain `setsid … &` gets reaped — use `nohup setsid sh script </dev/null >/dev/null 2>&1 &`.
- **Self-heal:** a boot watchdog (`/netPrivate/selfheal.sh`) reverts to the stock AP if `hostapd` fails to start within ~120 s — your lockout net for band/config mistakes. It does **not** catch a *valid* config with a password you then can't match (no confirmed SoC-side recovery console). Treat SSID/password changes as high-risk.

</details>

Full filesystem/OS detail: [`docs/DEVICE_ACCESS.md`](docs/DEVICE_ACCESS.md).

---

## 4. How communication works

### 4a. WiFi ⇄ SoC (the phone-app protocol)

| Port | Proto | Role |
|---|---|---|
| `4646` | TCP | JSON `{"CMD":n,"PARAM":…}` — camera/video/files/system/firmware. **No flight commands** (returns "not supported"). |
| `19798` | UDP | Binary **stick/control** packets out, **telemetry** back (client binds local port `9961`). |
| `23333` | UDP | Sustained **session/keepalive token** (~10 Hz) that **gates** the control path. |
| `19200` | TCP | RTSP video (`rtsp://hy_syma:ls155633@192.168.100.1:19200/HYSymaH264VideoSMS`). |

**Stick frame** (`UDP → 19798`): wrapper `48 00 04 LL` + inner `68 01 0d <13-byte payload> XS`, where `XS = XOR(inner[1 .. end-1])`.

- **Four axes**, one byte each, `0–255`, **center `0x80`** (all axes self-center). Order: **roll, pitch, throttle, yaw**; **byte 2 = throttle** (confirmed live). Throttle is a climb-*rate* request to an autonomous controller, not raw motor PWM — `0x80` = hold altitude, `>0x80` = climb, `<0x80` = descend.
- **Discrete actions** (takeoff/land/…) = a bit pulsed for ~1 s into **`payload[6]`**.
- **Gimbal / calibration** = **`payload[7]`**.
- **Sequence matters:** control packets must advance their sequence/counter — a static stream gets de-duplicated and ignored (see §7).

Authoritative wire detail: [`docs/PROTOCOL.md`](docs/PROTOCOL.md), [`docs/COMMANDS.md`](docs/COMMANDS.md), [`docs/TIMINGS.md`](docs/TIMINGS.md).

### 4b. SoC ⇄ FC (the internal `ttyS1` protocol)

Decoded from `/img_trans/bin/ProtocolDesc.json` (the firmware's own descriptor):

- Frame format: `head = 0x58`, then `type`, `len`, payload, checksum.
- **`0x8b` = FC→SoC status/telemetry.** Payload byte 13 carries positioning mode (`0x0e` = GPS, `0x02` = optical) — **read-only telemetry, not a control input.**
- **`0x68` = optical-flow frame** the SoC feeds *to* the FC (`flowX/flowY/quality`, ~25 Hz).
- Stick spec, photo/record flags, etc.

> [!IMPORTANT]
> There is **no arm or mode-set command anywhere in this protocol.** The SoC can request camera/telemetry actions, but **flight mode and arming are decided inside the FC from the RC link** — `CMD_VEHICLE_MODE_SET` exists on the SoC side with a **NULL handler**. That is *why* WiFi-only control can't arm indoors.

---

## 5. The control problem, stated precisely

Two nested gates, both driven by the RC, block a pure-software takeoff:

1. **Arm gate** — motors won't spin until the RC sends the unlock gesture. RC-only over RF.
2. **Mode gate** — GPS vs optical positioning is chosen by the RC mode button, and only *after* arming.

In **GPS mode** the FC also refuses to fly without a GPS fix (indoors = no fix = refusal). In **optical mode** there is no GPS dependency. So the path to RC-free flight is: get the FC into **optical mode** and convince it it's armed — *without the RC.*

A pure-WiFi attack cannot do this **indoors / without a GPS fix**. The hardware debug vector can — and so can WiFi **once the FC holds a real GPS lock**:

> [!TIP]
> **Exception found (2026-07-02): WiFi arm *does* work under a real GPS lock.** With a genuine GPS fix (≈13 sats, valid lat/lon) and the **RC never switched to optical**, motors arm from an **over-WiFi throttle gesture** — throttle dragged up past ~240 then snapped back to `0x80`. So the arm gate is really *"RC **or** a satisfied positioning gate"*; a real GPS fix opens the WiFi arm path with no RC and no SWD, making **GPS-fix spoofing** a candidate lever alongside the SWD hold (§6) and RC-link impersonation (§6b). Detail in [`docs/RC_LINK_SNIFF.md`](docs/RC_LINK_SNIFF.md) §11.1–11.2.

---

## 6. The breakthrough: RC-free control via SWD

The FC's **internal flash is read-protected**, but its **SRAM (`0x20000000`, 20 KB) is fully readable *and writable* over SWD while the core runs.** By overwriting the optical-mode state faster than the firmware recomputes it, you can hold the FC in optical mode with **no RC and no GPS** — and WiFi accepts throttle and flies the aircraft.

**Equipment:** any CMSIS-DAP or ST-Link SWD probe (we used a Raspberry Pi Pico flashed with `debugprobe`), wired `GP→CLK`, `GP→DAT`, `GND→GND` to the FC SWD pads; FC on its own battery; props off. Driver: **OpenOCD**.

**Confirm the link and read SRAM:**

```sh
openocd -f interface/cmsis-dap.cfg -c "transport select swd" -f target/stm32f1x.cfg \
        -c init -c "dump_image sram.bin 0x20000000 0x5000" -c shutdown
```

Expected: `DPIDR 0x2ba01477`, `Cortex-M3 r2p1`. (The clone returns `device id = 0` to the `stm32f1x` flash driver, so use raw `mdw`/`mwb`/`dump_image`.)

**Find the mode flags** *(values drift per boot):* capture SRAM in three states with the RC on — *locked-GPS*, *unlocked-GPS*, *unlocked-optical* — diff with a within-state noise filter, and exclude float/exponent runs (freezing live math triggers an alarm). The load-bearing discrete flag is **`0x20000230` (`00` = GPS → `01` = optical)**.

**Hold the mode (~20 ms continuous rewrite on the running target — no halt):**

```tcl
proc hold_optical {} {
  while {1} {
    mwb 0x20000230 0x01   ;# mode enum → optical (load-bearing)
    mwb 0x2000010d 0x00 ; mwb 0x2000010e 0x00 ; mwb 0x2000010f 0x00
    mwb 0x2000011f 0x00 ; mwb 0x200006c2 0x05 ; mwb 0x200006cb 0x05
    mwb 0x20000730 0x00 ; mwb 0x20000731 0x00 ; mwb 0x20000bad 0x02
    sleep 20
  }
}
```

> [!NOTE]
> **On `0x20000bad`:** later analysis (see [`docs-hub/pages/flight-controller.html`](docs-hub/pages/flight-controller.html)) found this byte is a **flight-state sequence counter** (`00` = RC off → `02` = RC on → `04` = armed …) with **per-boot variance**, **not** a clean GPS/optical flag. It is held as part of the *set*, while `0x20000230` is the load-bearing mode flag.

With this loop running (RC off, GPS unplugged), WiFi throttle spins the motors, and a **pure throttle-up takes off** — genuine optical-mode behavior, props-off demonstrated. Because forcing candidates individually showed **no single SRAM byte is a usable input lever**, this is a continuous *overpower* of firmware outputs. Endgame: an **ESP32 wireless SWD probe (CMSIS-DAP over WiFi)** holding the set untethered.

---

## 6b. The RC link — sniffing the arm authority directly

The SWD hold (§6) *overpowers* firmware outputs; it never cleanly **arms**. Arm authority lives on the **2.4 GHz RC link** (§5), so this workstream taps the SPI bus between the RC transmitter's MCU and its radio chip to read — and impersonate — the arm/bind/channel protocol.

<p align="center">
<img width="750" height="563" alt="drone_rf_re" src="https://github.com/user-attachments/assets/2a6d2758-deea-4684-898b-85c305361da4" />
</p>

<p align="center">
<img width="331" height="451" alt="{E3B9AD67-1416-45A3-B0AD-E89023819998}" src="https://github.com/user-attachments/assets/c3809bb6-4fd7-4978-ad8a-9cae9336b9e8" />
<img width="246" height="392" alt="{2369DE67-0B71-4EF8-97DB-E8E8A3353623}" src="https://github.com/user-attachments/assets/960a05b7-44e3-4da0-86c6-c4a0cffb20c7" />
</p>

<p align="center">
  <img src="images/rf_board.jpg" width="380" alt="RC transmitter PCB SM-227-8KT V1 with BK2425-PA-1ST radio daughterboard" />
  <img src="images/rf_ic.jpg" width="220" alt="Close-up of Beken BK2425 transceiver and PA on daughterboard" />
</p>
<p align="center">
  <img src="images/esp32_with_nrf24l01.jpeg" width="280" alt="Custom ESP32 and nRF24L01+ PA/LNA impersonator with decoupling cap" />
  <img src="images/xbox_controller_to_esp32.jpg" width="310" alt="Xbox Bluetooth controller paired to ESP32 and nRF24L01+ alongside the HS175D" />
  <img src="images/phone_for_power_only.jpg" width="310" alt="Android MAUI control app with phone powering the ESP32 and nRF24L01+ over USB-OTG" />
</p>
<p align="center">
  <img src="images/rf_ic_pins_1.jpg" width="440" alt="BK2425 8-pin VDD/CE/CSN/SCLK/MOSI/MISO/IRQ/GND pinout table" />
  <img src="images/rf_ic_pins_2.jpg" width="180" alt="BK2425 pin header diagram" />
</p>
<p align="center">
  <img src="images/rf_ic_wire_3.jpg" width="200" alt="Color-coded SPI pigtails soldered to BK2425 header" />
  <img src="images/rf_ic_wire_2.jpg" width="320" alt="SPI pigtails and 24C02 I2C EEPROM enamel taps on RC PCB" />
  <img src="images/rf_ic_wire_1.jpg" width="320" alt="Logic analyzer clips and inline 1 kOhm CSN series resistor on bench" />
</p>

| Component | Detail |
|---|---|
| **Radio** | **BK2425** (Beken nRF24L01+ clone) behind an AT2401C-class PA — impersonatable by a stock **nRF24L01+** |
| **Sniffer** | **Raspberry Pi Pico** flashed with `sigrok-pico` + nightly **sigrok-cli / PulseView** (different role from §6 `debugprobe`) |
| **Probing fix** | Probing `CE`/`CSN` directly halts RC boot. **Drop `CE`** and add a **1 kΩ series resistor on `CSN`** |
| **Frame format** | `25 <ch>  A0 <10-byte payload>` (`0x25` = W_RF_CH, `0xA0` = W_TX_PAYLOAD); optical flag = `payload[6] = 0x40` |
| **Addresses & hops** | `LINK_ADDR = 2F 6D 23 58 A1` on hop `19/29/39/49` (2 pkts/ch, ~4.4 ms); `BIND_ADDR = AB AC AD AE AF` on `09/20/30/40` |
| **Checksum** | `CK = ((XOR b0..b8) + 0x55) & 0xFF` (24/24 match) |
| **Replay status** | **Confirmed over the air (2026-07-03/04)** — [`esp32_nrf24_optical_tx`](esp32_nrf24_optical_tx/esp32_nrf24_optical_tx.ino) does full RC-free replay (neutral/optical/ARM) |

> Full method, wiring color-code, install notes, capture recipe, and unredacted writeup: [`docs/RC_LINK_SNIFF.md`](docs/RC_LINK_SNIFF.md) · [`docs/WRITEUP.md`](docs/WRITEUP.md).

---

## 7. What we got wrong (corrected)

Three undiagnosed bugs poisoned most of the early **negative** results. If you replicate, avoid these:

1. **A second debug session steals the SWD probe.** Opening a separate "watch" (2nd OpenOCD/gdb/telnet) pulls the probe away from the holding session, killing the hold — misread as the *firmware* gating us. **Run one OpenOCD session only.**
2. **Throttle/neutral must be centered at `0x80`.** Early frames sent throttle from `0`; inputs that "did nothing" were malformed, not refused.
3. **Control packets must increment their sequence.** A static stream is de-duplicated and dropped — misread as a refusal.

<details>
<summary><b>Other corrected assumptions</b></summary>

- **"Arming is RC-only / RC-free flight is impossible"** — *wrong.* The SWD SRAM hold achieves RC-free, GPS-free flight (§6); a pure-WiFi throttle gesture arms under a real GPS lock (§5). Pure-WiFi still can't arm *indoors / without a fix*.
- **`0x8b` byte-13 mode value is telemetry, not the gate** — forcing it does nothing.
- **GPS is not the gate** — the optical hold works with the GPS module physically unplugged.
- **SWD-forced SRAM bytes are outputs, not inputs** — firmware recomputes them unless held continuously.
- **The 16 MiB flash is the camera SoC's, not the FC's** (§8).

</details>

---

## 8. Firmware acquisition (state of play)

| Target | Status | Details |
|---|---|---|
| **SoC (RV1109)** | ✅ Fully obtainable | 16 MiB `XT25F128F` — `u-boot`, `tee.bin`, ARM kernel, **xz SquashFS rootfs**, all unencrypted & unsigned. Dump via `/dev/mtdblock*` (root) or CH341A + SOP8 clip + `flashrom`. Cross-reference: *More, Sudhakaran, Carvalho, arXiv:2605.11040*. |
| **FC (MM32F103)** | 🔒 Blocked on our unit | Internal flash is clone read-protected (debug reads *and* CPU copy-stub return scrambled data while instruction fetch stays clean). The Florida Tech paper read an MM32 cleanly, so **RDP state varies per unit/revision**. |
| **FC copy on SoC** | ❌ None | Rootfs contains no FC blob and no SoC→MCU reflash path (`img_trans_app` flashes only `mtd3`/`mtd4`). The FC is a **sealed island**. |

---

## 9. Replication walkthrough (equipment-agnostic)

**Equipment:** drone + RC (for capturing armed/optical states) · WiFi host · `adb` · USB SWD probe + OpenOCD · *optional:* USB-UART adapter and CH341A + SOP8 clip.

1. **Open the OS** — Join `192.168.100.1`; `adb connect 192.168.100.1:5555`; dump `mtdblock*` for offline analysis.
2. **Map the WiFi protocol** — Capture phone↔drone traffic (no `tcpdump` on device). Confirm ports `4646`/`19798`/`23333`/`19200` and send `23333` keepalive + advancing, `0x80`-centered stick frames to `19798`.
3. **Wire SWD to the FC** — Attach probe to `DAT/CLK/RST/GND` by the MM32; confirm `DPIDR` and clean SRAM dump (§6).
4. **Capture the mode states** — `dump_image` SRAM in *locked-GPS*, *unlocked-GPS*, and *unlocked-optical*; diff with noise filter to isolate `0x20000230` and the discrete cluster.
5. **Hold optical, RC off** — Run the continuous `mwb` hold loop (one OpenOCD session, no watchpoints), then drive throttle over WiFi. **Props off.**
6. **(Endgame) Untether** — Port the hold loop onto an ESP32 wireless SWD probe joined to the drone's AP.

> [!CAUTION]
> Watch out for the idle-off timer (§3), the three measurement confounds (§7), per-boot SRAM value drift (capture fresh each boot), and the not-power-safe `/netPrivate` (§3).

---

## 10. Status

### Core Access & Protocols
- [x] Root OS access (`adb`/FTP); SoC flash fully dumpable; filesystem & flash map mapped
- [x] WiFi protocol decoded (`19798` control, `23333` gate, `4646` CMD, `19200` RTSP); stick frame + XOR checksum; throttle = byte 2; sequence requirement found
- [x] `img_trans_app` / `ProtocolDesc.json` decoded; **no SoC-side arm/mode lever** confirmed
- [x] Three measurement confounds identified and corrected (probe-theft, throttle, sequence)

### Flight Controller & RC-Link Bypass
- [x] SWD into the MM32; SRAM read/write on the running core
- [x] **RC-free, GPS-free optical flight demonstrated** via continuous SRAM hold (props off)
- [x] Single-byte "clean latch" ruled out (cascade tests negative) — hold is inherent
- [x] **WiFi arm via GPS lock demonstrated** (2026-07-02) — throttle gesture arms with real GPS fix, no RC, no SWD
- [x] **RC-link SPI tap working** — Pico logic analyzer on MM32⇄BK2425 bus (`CLK=D2`, `MOSI=D5`)
- [x] **RC-link protocol decoded** — `25<ch> A0<10B>`; optical = byte 6 `0x40`; `LINK_ADDR = 2F 6D 23 58 A1` on `19/29/39/49`; `BIND_ADDR = AB AC AD AE AF` on `09/20/30/40`
- [x] **ESP32 + nRF24L01+ RC-link impersonator working** — full RC-free replay confirmed over the air ([`esp32_nrf24_optical_tx`](esp32_nrf24_optical_tx/esp32_nrf24_optical_tx.ino), [`docs/WRITEUP.md`](docs/WRITEUP.md))
- [x] **Full 10-byte RF frame map + checksum solved (2026-08-04)** — `CK = ((XOR b0..b8) + 0x55) & 0xFF` (24/24 match), echo-reply bind probe ([`esp32_nrf24_bind_ack`](esp32_nrf24_bind_ack/esp32_nrf24_bind_ack.ino)), Xbox Bluetooth → RF controller ([`esp32_xbox_rf_controller`](esp32_xbox_rf_controller/esp32_xbox_rf_controller.ino))

### Onboard NPU & AI Vision
- [x] **Reconstructed RV1109 onboard NPU stack in `/tmp`** — missing `galcore_puma.ko` + OpenVX mini + `rknn_server` pushed over `adb` to run persistent `yolov5s` live inside the desktop app (`NpuBringup.cs`, `VideoPanel.cs`); see [`docs-hub/pages/npu.html`](docs-hub/pages/npu.html)
- [x] **RAM-only RV1109 → Gemini AI vision & visual-servoing bridge (2026-12-23)** — static Cortex-A7 musl sidecar built via local Zig 0.13.0, on-device JPEG quality + scaling, decoupled 10 FPS `libmpv` feeder + 10 Hz UDP `23333` keepalive, live centering box/arrow dashboard; see [`tools/npu_api_bridge/README.md`](tools/npu_api_bridge/README.md)

### Open / Blocked
- [ ] FC (MM32) firmware — RDP-locked on this unit; no SoC-side copy; blocked
- [ ] Untethered ESP32 wireless-SWD hold — design stage
- [ ] Waypoint/follow-me coordinate frame (autonomous GPS primitive) — partially decoded

---

## 11. Companion documents

| Document | Focus |
|---|---|
| [`DRONE_ARCHITECTURE.md`](DRONE_ARCHITECTURE.md) | Chip-by-chip hardware breakdown |
| [`docs-hub/index.html`](docs-hub/index.html) | Browsable HTML documentation hub (fast-lookup tables) |
| [`docs/WRITEUP.md`](docs/WRITEUP.md) | Complete, unredacted RC-link bypass writeup (exact bind/hop/frame/checksum values) |
| [`tools/npu_api_bridge/README.md`](tools/npu_api_bridge/README.md) | RAM-only RV1109 → Gemini visual-servoing bridge |
| [`docs/RC_LINK_SNIFF.md`](docs/RC_LINK_SNIFF.md) | RC-link SPI tap (BK2425), Pico analyzer, wiring, 1 kΩ fix, sigrok recipe |
| [`docs/REFERENCE.md`](docs/REFERENCE.md) | Full inside-and-out device reference |
| [`docs/PROTOCOL.md`](docs/PROTOCOL.md) | WiFi wire protocol (ports, frames, checksums) |
| [`docs/COMMANDS.md`](docs/COMMANDS.md) | TCP-4646 CMD table |
| [`docs/SENSORS.md`](docs/SENSORS.md) | Cameras, optical flow, GPS/IMU |
| [`docs/DEVICE_ACCESS.md`](docs/DEVICE_ACCESS.md) | Root shell, filesystem, WiFi how-to |
| [`docs/TIMINGS.md`](docs/TIMINGS.md) | Protocol cadences |
| [`docs/RESEARCH.md`](docs/RESEARCH.md) | OEM lineage / protocol-family placement |
| [`drone_protocol/`](drone_protocol/) | The `img_trans_app` binary, strings, disassembly tooling |

> [!NOTE]
> This repo also contains a custom Windows automation app, but it is **not** required to reproduce any result here — it only wraps the `adb` / OpenOCD / packet operations described above.
