# HS175D / SYMA X30 Pro — Complete Device Reference

Everything we know about this drone, end to end: hardware, the onboard Linux/ADB surface, the radio,
every flight function and mode, every telemetry value, every camera/image setting, and every app
setting. Sourced from the decompiled stock app (`docs/jadx_out/`, pkg `com.hy.hs_fly2`), the bridge
binary (`drone_protocol/img_trans_app.bin` + strings), the pulled firmware descriptors
(`DroneID.json`, `ProtocolDesc.json`), and live bench testing.

This is the **index of capabilities**. Wire-level detail lives in the focused docs:
[PROTOCOL.md](PROTOCOL.md) · [COMMANDS.md](COMMANDS.md) · [TIMINGS.md](TIMINGS.md) ·
[SENSORS.md](SENSORS.md) · [DEVICE_ACCESS.md](DEVICE_ACCESS.md) · [RESEARCH.md](RESEARCH.md).

---

## 1. Identity at a glance

| | |
|---|---|
| Brand / model | Holy Stone **HS175D** (box `X52R`) |
| Airframe / FC | **SYMA X30 Pro** — FC `PT-GPS-SYMA` (ver 1000/1002) |
| Firmware / DroneID | `SMX30PRO`, fw `1.0.127`, OEM `BL` sub `SYMA-X30PRO` (109) |
| Telemetry model id | `SMLGM401` |
| Camera/Wi-Fi board | Vison/Macrochip **"A17"** platform (RV1109) |
| Phone app | **HS GPS V5** — `com.hy.hs_fly2` (alt `con.macrochip.holy.hs.gps`) |
| Device id (seen) | `650004044138` |

---

## 2. Hardware inventory

| Part | Identity | Reached via |
|------|----------|-------------|
| **Camera SoC** | Rockchip **RV1109** ("A17", armv7l, dual-core) | Buildroot Linux, kernel 4.19.111 |
| **Flight MCU** | **MM32F103CBT6** (MindMotion Microelectronics; clone of STM32F103CBT6, 128 KB flash; confirmed off a clear photo of the chip's own silkscreen `MM32F103 / CBT6 / 732307-M3 / G3D6 116`; firmware ID `PT-GPS-SYMA` / "YT") | UART `/dev/ttyS1` (`/dev/ttyS0` = secondary); SWD debug (README §6) |
| **Wi-Fi** | MediaTek **MT7663** (dual-band; DroneID `wifi=M9`/id 6) | iface `ap0` |
| **Front camera** | GalaxyCore **GC1064** (1.3 MP, i2c `0x78`, 2 MIPI lanes, 436 MHz) | RKMPI `/dev/video*` |
| **Down camera** | GalaxyCore **GC0328** (VGA, optical-flow) | RKMPI + flow task |
| **Crypto chip** | **sw2001** | `/dev/hy2001_enc` |
| **SPI-NOR flash** | **XT25F128F-W** (128 Mbit / **16 MiB**) | MTD partitions (§4). *(An earlier "T25S32 / 32 Mbit" reading was wrong — 32 Mbit can't hold the 11 MB rootfs; 16 MiB confirmed by our dump + the Florida Tech study.)* |
| **SD card** | removable microSD | `/dev/mmcblk2` / `/dev/mmcblk2p1` → `/mnt` |
| **LED** | status/RGB LEDs | `/dev/pwm_led_dev`; `CMD_FLASH_CTRL` (112), `CMD_RGB_LIGHTS_SET` (116) |
| **IMU / baro / compass / GPS** | on the PT-GPS-SYMA MCU | telemetry + calibration only (§7) |

Full sensor detail: [SENSORS.md](SENSORS.md).

---

## 3. Onboard Linux / ADB surface

Root shell over **adb `192.168.100.1:5555`** (uid 0) or **FTP 21** (`HY819`/`1663819`, whole-FS R/W).
Full how-to, idle-off gotcha, and `adb push` path fix: [DEVICE_ACCESS.md](DEVICE_ACCESS.md).

### Device nodes worth knowing
| Node | Purpose |
|------|---------|
| `/dev/ttyS1` / `/dev/ttyS0` | flight-MCU UART / secondary UART |
| `/dev/video0`,`15`,`16`,`17`,`18` | RKMPI (Rockchip Media Process Interface) camera/encode pipeline |
| `/dev/hy2001_enc` | sw2001 crypto chip |
| `/dev/pwm_led_dev` | LED PWM control |
| `/dev/mmcblk2`, `/dev/mmcblk2p1` | SD card (raw / partition) |
| `/dev/mtd0..5`, `/dev/mtdblock5` | flash partitions (§4) |
| `/dev/mem`, `/dev/zero` | raw mem / scratch |

### Media & config paths (on-device)
| Path | Holds |
|------|-------|
| `/mnt/photo/`, `/mnt/video/` | captured stills / clips (SD) |
| `/mnt/thumb/photo/`, `/mnt/thumb/video/` | thumbnails |
| `/mnt/test.bin` | SD speed-test target (`dd if=/dev/zero of=/mnt/test.bin bs=8M count=8`) |
| `/img_trans/bin/` | `img_trans_app`, `ProtocolDesc.json`, `DroneID.json`, `run.sh` |
| `/netPrivate/` | **only** persistent-writable partition (DroneID.json, hostapd.conf, A17Startup.sh) |
| `/tmp/` | live `hostapd.conf`, `messages`, `loglevel`, working `ProtocolDesc.json` (RAM) |

### Image / video software stack (in the binary)
- **RKMPI** media pipeline: `RK_MPI_VI_StartStream`, `RK_MPI_VENC_StartRecvFrame`, `RK_MPI_MUXER_StreamStart`, `RK_MPI_MB_*` buffers.
- **rk_aiq** (Rockchip AI ISP): `rk_aiq_uapi_sysctl_start`/`enumStaticMetas` — auto image-quality tuning, IQ files under `products/x/system/etc/sensor0/`.
- Encode targets: H.264 / H.265 / MJPEG (`EX1`), streamed via RTSP (TCP 19200).

---

## 4. Flash / storage layout (`/proc/mtd`)

| Part | Contents | Writable | Note |
|------|----------|----------|------|
| mtd0 | IDBlock | — | |
| mtd1 | **uboot** (verNum 51401) | no | never entered (needs UART) |
| mtd2 | vnvm | — | |
| mtd3 | boot | no | |
| mtd4 | **rootfs (RO squashfs)** | no | `/etc`,`/oem`,`/img_trans` immutable in place |
| mtd5 | **userdata → `/netPrivate` (vfat)** | **yes** | persistent edits only here; NOT power-safe — see [DEVICE_ACCESS.md](DEVICE_ACCESS.md) |

SD card (`/dev/mmcblk2p1`) mounts at `/mnt` for media. `FORMAT` (CMD 62) / `CARD_INFO_GET` (63) manage it.

---

## 5. Radio / Wi-Fi — features & settings

| Setting | Value / how |
|---------|-------------|
| Default band/channel | **5 GHz, ch 36** (`hw_mode=a`), SSID `HolyStoneFPV_5G_50043d` |
| Band switch (2.4 ⇄ 5 GHz) | edit `hostapd.conf` `hw_mode`/`channel` — runtime (`/tmp`) or persistent (`/netPrivate`). Step-by-step: [DEVICE_ACCESS.md §4](DEVICE_ACCESS.md) |
| App-facing band toggle | `SWITCH_5G` (CMD **81**) — firmware name **`CMD_5G_REGION_SEL`** (handler `0x1da6c`); also a **region** selector (`Get wifi region (%d)`) |
| Capability flag | `WIFI_FREQ_SW` present in DroneID → band switch is officially supported |
| SSID query / set | `NET_SSID` (68) get, `NET_PASSWORD` (69) |
| AP / station control | `AP_ENABLE`/`AP_DISABLE` (106/105), `STATION_ENABLE`/`CONNECT`/`DISABLE` (101/103/104) — relay/repeater modes |
| Signal config | `CMD_GET_WIFI_SIGNAL_CONF` (162) |
| Adaptive bitrate | bitrate auto-scales with link distance (`setting %dkbps,%dfps depend on distance`); `CMD_ADAPTIVE_BIT_RATE_CONF` (152), `CMD_BITRATE_POST` (111) |
| Chip | MT7663, SDIO id `0x7663`, validated against DroneID at boot (`wifi matched DroneID[%d]--Desc[%d]`) |

The firmware reads `wifiMode` / `wifiChannel` / `wifiSSID` / `wifiFreq` / `wifiRegion` from the DroneID
JSON at boot — so the persistent Wi-Fi identity lives in `/netPrivate/DroneID.json` as well as
`hostapd.conf`.

---

## 6. Flight functions & modes (complete — from `FlySendInfo`)

Every field the app can pack into a control frame. Sticks/discrete actions ride the `0x68` UDP frame
(wire bytes in [PROTOCOL.md §2](PROTOCOL.md)); coordinate actions use the waypoint/circle frames (§8).

### Sticks & trim
| Field | Default | Meaning |
|-------|---------|---------|
| `roll` / `pitch` / `yaw` | 128 | axes, 0–255, center 128 (clamped: 256→255) |
| `accelerate` | 128 | **throttle** (wire byte 2; self-centers to 128 = HOLD, `>128` climb / `<128` descend — corrected 2026-07-02) |
| `TrimRoll` / `TrimPitch` | 32 | trims |
| `speedLevel` | 0→1→2 cycle | rate/expo profile (3 steps) |
| `FastMode` | 1 | fast/sport rate flag |

**The stock HS175D app does NOT show on-screen joysticks** — they're model-gated. The joystick "control
panel" lives only in the `Main70Activity` screen, used solely for the `HS790` model; the HS175D takes the
legacy `MainActivity` screen where the rocker panel is never enabled. So the HS175D app sends **neutral
sticks only** (plus buttons + GPS/intelligent commands) — at the UI level it's center-locked like the
H120D. (User-confirmed: only max-height + beginner-mode settings, no joystick, no gravity.) The variable-
stick code is real but dormant for this model. See [PROTOCOL.md §2](PROTOCOL.md) for the full story.

**The stick *encoding* is still verified and is what we inject:** linear about 128, range 0–255, expo
0.6 on roll/pitch/yaw and 1.0 on throttle (`out = (in−196)*128*scale/60 + 128`) — not degrees, not
phone-tilt, not signed. The drone's `img_trans_app` relays any well-formed stick frame to the MCU, so
**our C# app / ESP32 drive sticks post-RC-arm** regardless of the phone UI.

### Discrete flight actions (one-shot)
`AutoTakeoff`, `AutoLand`, `GoHome` (RTH), `Goaway`, `Stop` (emergency), `LockUnlock` (arm/disarm —
**arm itself is RC-only over Wi-Fi, but the wall was breached via forced SRAM state 2026-06-28**, see
[PROTOCOL.md §4](PROTOCOL.md)), `Fastup` (fast ascend), `Turnaround`
(180° / flip-around), `Cruise` (cruise-fly toggle).

### Flight modes
`GpsMode` (GPS hold vs ATTI), `CFMode` (headless / "course-free"), `FlipMode` (acrobatic flip),
`CtrlPanel` (virtual-stick control panel on/off), `display`. Indoor/optical-flow mode is reported back
in telemetry (`IndoorMode`). Mode prefs persisted: `key_acc_mode`, `key_control_mode`, `key_hand_mode`,
`key_detection_mode`, `key_mode`, `KEY_NOVICE_MODE` (§10).

### Calibration
`LevelCor` (gyro/level — stick flag `0x04`), `MagCor` (compass — flag `0x08`), `IMUCor` (IMU).
Live calibration screens: `CalibrationActivity`, `CalibrationMagActivity`.

### Camera / gimbal (from the flight frame)
`Photo`, `Video`, `PTZ_H` (gimbal pan), `PTZ_V` (gimbal tilt — stick flags `0x40`/`0x80`).

### Autonomy / vision
`FollowMe`, `VisionFollow`, `VisionType`, `followType`, `followDirection`, `CircleFly` (orbit),
`PointFly` (tap-to-fly / fly-to-point), plus target coords `SX`/`SY` (start) and `EX`/`EY` (end) for
vision tracking. PID tuning for person/palm tracking is in `DroneID.json` ([SENSORS.md §6](SENSORS.md)).
Frame-length variants the native lib builds: `data[13]`, `data2[17]`, `data3[17]`, `dataA9[17]`,
`dataA9hy[18]`.

---

## 7. Telemetry & status (complete — from `FlyReceiveInfo` / `FlyReceiveGPSInfo`)

Everything the drone reports back (decoded from the `0x58` telemetry family; wire layout in
[PROTOCOL.md §5](PROTOCOL.md)). Most are thin/zero indoors without a GPS fix.

### Flight state
`Armed`, `Takeoff`, `AutoLand`, `LandFinish`, `GoHomeStatu`, `FlyMode`, `firstlock`, `cruise_fly`,
`specialfly`, `time_to_go`, `home_diff`, `home_reset`, `need_120_confirm` (120 m-altitude consent).

### Attitude & control echo
`AttitudeRoll`, `AttitudePitch`, `AttitudeYaw`, `roll`, `pitch`, `yaw`, `thro`, `sp_heading`, `RFval`
(RC signal), `RcFastMode`.

### Sensor init / health (the "ready" flags)
`BaroInitOk`, `FlowInitOk`, `GpsInitOk`, `InsInitOk` (inertial), `MagInitOk`, `TofInitOk`
(time-of-flight/altitude), `nav_initializing`.

### Calibration progress
`CalibProgress`, `imuCalib`, `InsCalib`, `MagXYCalib`, `MagZCalib`, `magstatus`, `magError`, `maggus`.

### Power & faults
`BatVal` (battery), `LowBat`, `power_overload`, `CurrOver` (over-current), `propeller_fail`,
`TempOver` / `temperature`, `GaleWarn` (high-wind), `IndoorMode`.

### GPS / position (`FlyReceiveGPSInfo`)
`AirplaneLat`/`AirplaneLon`, `AirplaneHomeLat`/`AirplaneHomeLon`, `Altitude`, `Distance` (from home),
`Speed`, `Velocity`; plus `GpsNum` (sats), `GpsQuality`, `GpsFine`, `mode_gps`.

### Camera state
`Camera`, `cameraset`, `Photo`, `VideoOn`, `PTZadj`.

---

## 8. Autonomous movement frames (newly decoded — the real Wi-Fi "move" primitives)

Beyond the manual rockers (§6), the app also has **autonomous** GPS-coordinate movement — the way it
flies a map tap or an orbit. Recovered from `FlySendWayPointInfo` / `FlySendCircleInfo` (16-byte data
blocks; exact byte packing is native, but the field set + scaling are now known):

**Waypoint / tap-to-fly (`PointFly`):**
`PointGpsLon`, `PointGpsLat`, `PointAltitude`, `PointSpeed`, `PointNum` (waypoint index), `PointTime`.

**Orbit / circle-fly (`CircleFly`):**
`CircleGpsLon`, `CircleGpsLat`, `CircleAltitude`, `CircleRadius`, `CircleSpeed`, `CircleNumber`.

> **GPS coords = degrees × 1e7** (confirmed in the APK: `setPointGpsLat(deg * 1.0E7)`; home-reset and
> orbit-center use the same scale; orbit `CircleRadius` = metres × 10). Both paths are GPS-fix-gated.
> Native byte packing (`nativeGetFlySendWayPointData`/`CircleData`) is the only TBD — capture one map
> tap-to-fly and one orbit, diff against neutral, to lock the layout.

---

## 9. Camera, video & image settings

| Group | Commands (TCP 4646) |
|-------|---------------------|
| Capture | `IMG_RC_CAPTURE` (97 photo, native), `VID_RC_START`/`STOP` (98/99), `VID_ENC_CAPTURE` (11) |
| Resolution / FPS | `RESOLUTION_SET` (16), `CAMERA_RESO_GET`/`SET` (126/127 — **127 = poison**), `FRM_RATE_SET` (28), `MAINCAMERA_PIXEL_FPS_*` (143/144) |
| Image quality | `AUTO_AWB_SET` (17), `AE_SET` (18), `AG_SET` (19), `HUE_SET` (20), `SATURATION_SET` (21), `BRIGHTNESS_SET` (22), `CONTRAST_SET` (23), `SHAPNESS_SET` (24), `ISO_SET` (25), `AUTO_FOCUS_SET` (27) |
| Orientation | `FLIP_SET` (26), `SCREEN_FLIP_SET` (34), `GSENSOR_SET` (30) |
| Encoding / stream | `VIDEO_ENCODE_FORMAT` (138 → H264/H265/MJPEG), `ADAPTIVE_BIT_RATE_CONF` (152), `BITRATE_POST` (111) |
| Capture modes | timer/auto/sport-orbit shot (13/14/15), time-lapse (9), slow-mo (10), duration (8) |
| Watermark / misc | `TIME_WATER_MARK_SET` (31), `LIGHT_FREQ_SET` (33, 50/60 Hz anti-flicker), `LED_MODE_SET` (32) |
| Files | `DEL_FILE`/`DEL_ALL` (56/57), `LOCK`/`UNLOCK` (58–61), thumbnails (107–110), `FORMAT` (62) |

Full 166-entry table with confirmed replies: [COMMANDS.md](COMMANDS.md). RTSP creds:
`rtsp://hy_syma:ls155633@192.168.100.1:19200/HYSymaH264VideoSMS` (H264) / `…H265VideoSMS` (H265).

> **Firmware vs app naming:** `cmd_table.txt` (device side) and the app enum sometimes differ for the
> same ID — e.g. 81 `SWITCH_5G`→`CMD_5G_REGION_SEL`, 111 `OPTICAL_PARAM_SET`→`BITRATE_POST`, 112
> `TMP_112`→`CMD_FLASH_CTRL`, 135 `CMD_TMP`→`RKNN_LIBS_READY`. Only ~18 IDs have a real handler in
> `img_trans_app`; the rest are native or unimplemented (return "not supported").

---

## 10. App settings (from `SettingHelper`, prefs file `my_prefs`)

| Group | Keys |
|-------|------|
| **Drone identity** | `KEY_DRONE_MODEL`, `KEY_DRONE_VERSION(_NUM)`, `KEY_FW_VERSION`, `KEY_BOOTVersion`, `KEY_HardwareVersion`, `KEY_SoftwareVersion`, `KEY_DEVICE_ID`, `KEY_PLATFORM_*`, `KEY_EquipmentType` |
| **Flight defaults** | `KEY_DEF_HEIGHT`, `KEY_DEF_GOHOME_HEIGHT`, `KEY_DEF_RADIUS`, `KEY_LAST_HEIGHT`, `KEY_LAST_GOHOME_HEIGHT`, `KEY_LAST_RADIUS` |
| **Flight modes** | `key_acc_mode`, `key_control_mode`, `key_hand_mode`, `key_detection_mode`, `key_mode`, `KEY_NOVICE_MODE` |
| **Camera/video** | `key_camera_id`, `key_camera_info`, `key_camera_version`, `KEY_IMAGE_RATIO`, `KEY_TAKE_HD`, `KEY_STREAM_FORMAT`, `KEY_STABILITATION`, `key_record_audio`, `key_mediacodec_mp4_list` |
| **Display / UI** | `KEY_SHOW_OSD`, `KEY_PORTRAIT`, `KEY_MAP_MODEL_SELECT`, `KEY_UNIT_INT` (metric/imperial), `KEY_DEF_LANGUAGE`/`key_language`, `KEY_SOUND_OPEN`, `KEY_SOUND_TIPS`, `KEY_HW_ACC` |
| **Location** | `KEY_PHONE_LAT`/`LON`, `KEY_FLY_LAT`/`LON`, `KEY_LOCATION_CITY`/`PROVINCE`/`COUNTRY` |
| **Account / net** | `KEY_USER_*`, `KEY_EMAIL`, `KEY_BLUETOOTH_MAC`, `key_net_type`, `key_net_first` |

Feature screens in the app (`com/hy/syma/activity/`): `SettingActivity`, `CalibrationActivity`,
`CalibrationMagActivity`, `Explain5GActivity` (band-switch help), `FlyRecorderActivity`, `FolderActivity`,
`PlayerActivity`, `MainActivity` (the flight HUD), plus map/follow UI under `com/hy/syma/map`.

---

## 11. Confidence & open items

**Confirmed (live or pcap):** OS root access, flash map, Wi-Fi band switch, the `0x68`/`0x58` framing +
XOR checksum, throttle = wire byte 2, `payload[7]` gimbal/cal flags, the `23333` keepalive gate (stale
replay works), RTSP creds, the full command/telemetry/settings field inventories above.

**Decoded from APK, byte-packing still TBD (need targeted pcap):** the `payload[6]` discrete-action bit
values (takeoff/land/RTH), the waypoint and orbit frame byte layouts (§8), the `CMD 89 BIND_APP_UDP`
telemetry-enable PARAM.

**Arming — no longer strictly RC-only.** Motor arming is not on the Wi-Fi *command* surface, but it has
been achieved without the RC two ways: (1) a continuous SWD `mwb` flag-hold loop spins the motors with
GPS unplugged and RC off (2026-06-28); and (2) a **Wi-Fi throttle *gesture* (up past ~240, snap to
`0x80`) arms the motors whenever the FC holds a real GPS lock** (2026-07-02) — no RC, no SWD. So the arm
gate is *"RC **or** a satisfied positioning gate."* Once armed by any of these, Wi-Fi controls fully. See
[PROTOCOL.md §4](PROTOCOL.md) and [RC_LINK_SNIFF.md §11.1](RC_LINK_SNIFF.md).

See the per-topic docs for the wire-level specifics behind each item.
