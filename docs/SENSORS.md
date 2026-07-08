# HS175D / SYMA X30 Pro — Sensors & Onboard Hardware

What's on the drone and how each piece is reached. Anchored in the pulled firmware descriptors
`drone_protocol/DroneID.json` (this unit's identity) and `drone_protocol/ProtocolDesc.json` (the
platform's full sensor catalog), cross-checked against live behavior.

> Two processors, two sensor domains. The **RV1109 camera-SoC** owns the cameras, optical flow, and
> Wi-Fi. The **PT-GPS-SYMA flight MCU** owns GPS, IMU (gyro/accel), and compass. The SoC reaches the
> MCU only over UART, which is why Wi-Fi telemetry is thin. See [PROTOCOL.md](PROTOCOL.md).

---

## 1. Cameras (RV1109 side, MIPI-CSI)

This unit reports **2 cameras** (`cameraNums: 2`, `videoFormat: 264` = H.264, `resolution: 720P`):

| Role | Sensor | DroneID ID | IQ profile | Driver | i2c addr | MIPI lanes | freq |
|------|--------|-----------|-----------|--------|----------|-----------|------|
| **Front (main)** | **GalaxyCore GC1064** | `0003` | `gc1064mipi_xhlc` | `gc1064mipi` | `120` (`0x78`) | **2** | 436 |
| **Down (under)** | **GalaxyCore GC0328** | `0015` | `gc0328` | `gc0328` | — | — | — |

- The GC1064 (1.3 MP) is the FPV/recording camera on the gimbal; the GC0328 (VGA-class) is the
  **down-facing** camera feeding the optical-flow positioning (§3).
- Camera IQ tuning files live on-device under `products/x/system/etc/sensor0/`; driver names under
  `system/hlibcamsensor/include/sensors/sensor_name.h` (per `ProtocolDesc.json` comments).
- The platform catalog (`ProtocolDesc.json → cameras`) lists ~20 supported GC sensors; only the two
  above are populated for `SMX30PRO`.
- **Capabilities** (`DroneID.functions`): `REC_1080`, `PIC_1080` (interpolated 1080 from the 720p
  sensor), `ANTI_SHAKE`, `ePTZ` (electronic gimbal/pan-tilt-zoom), `MV`, `CAMERA_RESO_SW`.

### Camera settings surface (TCP 4646)
Image tuning is exposed as `*_SET` commands on the JSON channel — `AUTO_AWB_SET` (17), `AE_SET` (18),
`AG_SET` (19), `HUE_SET` (20), `SATURATION_SET` (21), `BRIGHTNESS_SET` (22), `CONTRAST_SET` (23),
`SHAPNESS_SET` (24), `ISO_SET` (25), `FLIP_SET` (26), `AUTO_FOCUS_SET` (27), `FRM_RATE_SET` (28),
`RESOLUTION_SET` (16), `CAMERA_RESO_FPS_SET` (127). ⚠️ The low-range hardware setters (≈13–30) and
**127** are *poison* — a bad PARAM resets the command server. See [COMMANDS.md](COMMANDS.md).

---

## 2. Video pipeline

| Item | Value |
|------|-------|
| Encoder | H.264 (`videoFormat 264`; `EX1: H264`). H.265 path also present in firmware. |
| Transport | RTSP over TCP **19200**, RTP interleaved (`$`/`0x24` framing) |
| H.264 URL | `rtsp://hy_syma:ls155633@192.168.100.1:19200/HYSymaH264VideoSMS` |
| H.265 URL | `rtsp://hy_syma:ls155633@192.168.100.1:19200/HYSymaH265VideoSMS` |

---

## 3. Optical flow (down-cam positioning)

Position-hold indoors comes from the **down-facing GC0328** feeding an optical-flow frame on the MCU
link. From `ProtocolDesc.json → PT-GPS-SYMA → OF`:

| Field | Value | Meaning |
|-------|-------|---------|
| `head` | `104` (`0x68`) | frame sync byte |
| `data` template | `[104, 5, 5, 0, 0, 0, 0, 0, 0]` | 9-byte frame |
| `flowX_offs` | `3` | X flow value |
| `flowY_offs` | `5` | Y flow value |
| `qlty_offs` | `7` | flow quality |
| `chksm_start_offs` / `chksm_len` | `1` / `7` | **additive** checksum over bytes[1..7] |
| `chksm_bit_offs` | `8` | checksum stored in byte 8 |
| `delay_us` | `40000` | **25 Hz** update |

Per-unit flow tuning (`DroneID`): `flowCorrection 162`, `flowDir 0`, `flowCamFlip 0`,
`flowQualityOff 0`, `mainCamFlip 0`.

> Note the optical-flow checksum is **additive**, unlike the Wi-Fi `0x48/0x68/0x58` family which is
> **XOR**. The `0x68` head is reused between the Wi-Fi stick wrapper's inner frame and this internal
> OF frame — they are *different frames on different links*. Don't conflate them.

---

## 4. GPS / IMU / compass (PT-GPS-SYMA flight MCU)

These live on the flight MCU (`flyCtrlVer: PT-GPS-SYMA`, ver `1000`/`1002`), reachable from Wi-Fi only
via the bridge. Capability flag `GPS` is set; this is a GPS-stabilized airframe.

| Sensor | How it surfaces | Notes |
|--------|----------------|-------|
| **GPS** | telemetry frame `58 8c`: `lon = int32LE@3 / 1e7`, `lat = int32LE@7 / 1e7` | zero indoors (no fix) |
| **GPS quality** | telemetry frame `58 8b`: `sats = (status>>2)&0x1f`, `fix = (status>>7)&1` | HS156-family layout |
| **Gyro / accel (IMU)** | no raw telemetry; **calibrate** via stick flag `payload[7] = 0x04` (`LevelCor`) | one LED blink on accept |
| **Compass (magnetometer)** | calibrate via stick flag `payload[7] = 0x08` (`MagCor`) | blink-blink-blink pattern |

Takeoff/land/RTH are gated on a GPS fix — flag-byte actions that "do nothing" indoors may simply be
fix-gated, not wrong. Get an outdoor fix to unblock them and the `58 8c` GPS frames.

> **The GPS fix is also an arm lever (2026-07-02).** With a real lock (≈13 sats), a **Wi-Fi throttle
> gesture arms the motors with no RC and no SWD** — so a genuine fix *opens the Wi-Fi arm path*. This
> makes **GPS-fix spoofing on the flight MCU's UART** a candidate way to arm without the radio. See
> [PROTOCOL.md §4](PROTOCOL.md) and [RC_LINK_SNIFF.md §11.1–11.2](RC_LINK_SNIFF.md).

---

## 5. Other onboard hardware

| Component | Identity | Path / access |
|-----------|----------|---------------|
| **Wi-Fi** | **MediaTek MT7663** (`wifi: M9`/id 6; SDIO id `0x7663`) | iface `ap0`, dual-band 2.4/5 GHz |
| **Crypto chip** | **`sw2001`** (`cryptoChip`) | `/dev/hy2001_enc` — present but control path doesn't hard-validate it |
| **Flash (SPI-NOR)** | **`XT25F128F-W`** (128 Mbit / **16 MiB**) | holds the MTD partitions — see [DEVICE_ACCESS.md](DEVICE_ACCESS.md). *(Earlier "T25S32/32 Mbit" was a misread — 16 MiB confirmed.)* |
| **SoC** | Rockchip **RV1109** ("A17", armv7l) | Buildroot Linux, kernel 4.19.111 |
| **Flight MCU** | **MM32F103CBT6** (MindMotion; clone of STM32F103CBT6, 128 KB flash; confirmed off a clear photo of the chip's own silkscreen; firmware ID **PT-GPS-SYMA** / "YT") | UART `/dev/ttyS1` |
| **SD card** | removable | `CARD_INFO_GET` (63), `FORMAT` (62) over TCP 4646 |

---

## 6. Follow-me / vision tracking PID

The unit ships tracking PID parameters in `DroneID.json` for person/palm follow modes
(`FOLLOW_ME`, `HAND_CTRL`, `GESTURE_PHOTO/VIDEO` capabilities). 10-element vectors:

| Param | Vector (`[enable, Kp, …, max]`) | Use |
|-------|--------------------------------|-----|
| `PersonXCtrl` | `[1, 0.4, 0.4, 0.35, 0.08, 1.0, 1.0, 15.0, 100, 100]` | person horizontal |
| `PersonZCtrl` | `[1, 0.95, 0.4, 0.35, 0.08, 0.8, 0.7, 15.0, 660, 600]` | person distance |
| `PlamXCtrl` | `[1, 0.5, 0.4, 0.35, 0.08, 1.0, 1.0, 15.0, 110, 110]` | palm horizontal |
| `PlamYCtrl` | `[1, 0.60, 0.4, 0.35, 0.08, 0.7, 0.7, 15.0, 40, 40]` | palm vertical |

These drive the **autonomous** movement primitives (`FollowMe`/`VisionFollow`/`PointFly`), one of the
two ways the Wi-Fi side moves the drone — the other being the app's manual rockers (variable 0–255
sticks; see [PROTOCOL.md §2](PROTOCOL.md)). Decoding the waypoint/follow coordinate frame's byte layout
(GPS = degrees × 1e7) is the main open protocol item. See [PROTOCOL.md](PROTOCOL.md) § "Open items".

---

## Source of truth
- `drone_protocol/DroneID.json` — this unit's exact sensor population.
- `drone_protocol/ProtocolDesc.json` — the platform's full sensor catalog + MCU frame definitions.
- Telemetry frame layouts: [PROTOCOL.md](PROTOCOL.md). Camera setting commands: [COMMANDS.md](COMMANDS.md).
