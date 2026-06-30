# HS175D — Wi-Fi Ground Station & Protocol Reverse-Engineering

A reverse-engineering project for the **Holy Stone HS175D** GPS drone (a rebadged
**SYMA X30 Pro**, firmware `SMX30PRO`). The goal is to **command the drone over Wi-Fi**
— from a Windows app today and an **ESP32** eventually — with the stock 2.4 GHz RC
transmitter powered off, by driving the software-reachable control path instead of the
RF link.

> ⚠️ **Safety.** Generating flight frames can spin the motors and cause uncommanded
> thrust, flyaway, or injury. **All testing is done props-off, drone physically clamped,
> battery within reach.** The app boots **disarmed** and streams neutral sticks +
> zero-throttle until you explicitly tick "Enable flight commands."

---

## What this is

The drone runs embedded Linux (Buildroot, kernel 4.19) on a **Rockchip RV1109** camera
SoC, with a **separate flight-control MCU** (`PT-GPS-SYMA`, called *"YT"* in the firmware)
on UART `/dev/ttyS1`. A bridge daemon, `img_trans_app`, translates Wi-Fi packets to the
MCU's serial protocol. The stock RC transmitter talks to the MCU over its **own RF link**,
which is invisible to Wi-Fi and not replicable — so we drive the Wi-Fi control path that
the phone app uses.

**Key finding:** *full* RC-free flight is off the table — **arming is RC-only** (the
transmitter unlocks the motors over RF). But **once the RC has armed the drone, the Wi-Fi
side (phone, this app, or an ESP32) can take off and control it.** That is the achievable
target.

---

## Repository layout

```
HS175D/
├── Form1.cs / Form1.Designer.cs   — the Windows ground-station app (WinForms, .NET 10)
├── Program.cs                     — entry point
├── HS175D.csproj                  — build (excludes docs/, drone_protocol/, WiFiClientBasic/, archive/)
│
├── WiFiClientBasic/
│   └── WiFiClientBasic.ino        — ESP32 ground-station sketch (Wi-Fi join, UDP stick stream, TCP CMD client)
│
├── drone_protocol/                — binary RE workbench (see docs/ for decoded protocol)
│   ├── PROTOCOL.md                — binary-analysis notes (points to docs/PROTOCOL.md)
│   ├── img_trans_app.bin          — the on-drone bridge binary (stripped ARM32)
│   ├── img_trans_strings.txt      — full string table
│   ├── armdis.py                  — capstone disassembler (func / callers / xref / cmdptrs)
│   ├── cmd_table.txt              — decoded TCP-4646 CMD dispatch table
│   ├── ProtocolDesc.json          — pulled firmware protocol descriptor
│   ├── DroneID.json               — pulled hardware identity
│   └── repoStatus.json
│
├── docs/                          — decoded protocol, captures & analysis (authoritative)
│   ├── REFERENCE.md               — complete device reference (everything, inside & out) ← start here
│   ├── PROTOCOL.md                — Wi-Fi wire protocol (ports, frames, checksums) ← authoritative
│   ├── COMMANDS.md                — TCP-4646 CMD table (166 entries) + RTSP creds
│   ├── TIMINGS.md                 — every protocol cadence in one place
│   ├── SENSORS.md                 — cameras, optical flow, GPS/IMU, onboard hardware
│   ├── DEVICE_ACCESS.md           — root shell, filesystem map, Wi-Fi channel how-to
│   ├── RESEARCH.md                — OEM lineage / protocol-family placement
│   ├── PCAPdroid_*.pcap           — phone↔drone packet captures (ground truth)
│   ├── pcap_*.py / extract_cmds.py — capture analysis scripts
│   └── jadx_out/                  — decompiled stock Android APK
│
└── archive/                       — APK, firmware duplicate, recon scripts, old tooling (not built)
```

---

## Build & run (Windows app)

Requires **.NET 10 SDK** with the Windows Desktop workload.

```powershell
dotnet build HS175D.csproj
dotnet run --project HS175D.csproj
```

Connect the PC to the drone's Wi-Fi AP (`192.168.100.1`), launch the app, **Connect**,
then arm only when ready to test.

---

## Wi-Fi protocol summary

For the complete inside-and-out picture (hardware, OS, radio, every flight function/mode, telemetry,
camera and app settings) start at [`docs/REFERENCE.md`](docs/REFERENCE.md). Wire-level detail lives in
[`docs/PROTOCOL.md`](docs/PROTOCOL.md) (with [`docs/TIMINGS.md`](docs/TIMINGS.md),
[`docs/COMMANDS.md`](docs/COMMANDS.md), [`docs/SENSORS.md`](docs/SENSORS.md), and
[`docs/DEVICE_ACCESS.md`](docs/DEVICE_ACCESS.md)); the below is the working subset the app implements.

| Port | Proto | Role |
|---|---|---|
| `4646`  | TCP | `CMD_*` JSON channel `{"CMD":n,"PARAM":…}` — camera/video/files/system (no flight cmds) |
| `19798` | UDP | flight control (sticks) out + telemetry back, app binds local port **9961** |
| `23333` | UDP | sustained session/keepalive token (`52 00 1d…`, ~10 Hz) that **gates** Wi-Fi control |
| `19200` | TCP | RTSP video (`rtsp://hy_syma:ls155633@192.168.100.1:19200/HYSymaH264VideoSMS`) |

**Stick frame** (UDP 9961 → 19798): wrapper `48 00 04 LL` + inner `68 01 0d <13-byte payload> XS`,
where `XS = XOR(inner[1 .. len-1))`.

- **Axes** = 4 bytes, each `0–255`, **center `0x80`**. Byte order **roll, pitch, throttle, yaw**;
  **byte 2 = throttle (confirmed live)**. Neutral `0x80` = hover (altitude-hold), so throttle is
  held at min `0x00` until deliberately raised.
- **Discrete actions** (takeoff / land / …) = a bit pulsed for ~1 s into **payload[6]**
  (observed `0x02`/`0x08`/`0x10`).
- **Gimbal / cal flag** = the separate **payload[7]** (`0x40`/`0x80` gimbal tilt, `0x04` gyro-cal,
  `0x08` mag-cal).
- **Control gate:** the phone runs a `23333` session token alongside the stick stream. A *stale
  replayed token* gave partial control — the drone doesn't hard-validate its contents.

### Code map (`Form1.cs`)

| Area | Where |
|---|---|
| Protocol constants (ports, neutral/min bytes, captured 23333 token) | top of `Form1` (`~L32`) |
| Connect / disconnect, loop startup | `OnConnectClick`, `Disconnect` |
| Control loop — sticks @ ~60 Hz, ping every 5th tick | `ControlLoop` |
| Session keepalive replay @ ~10 Hz with advancing counter | `Session23333Loop` |
| Frame builders (`BuildStick`, `BuildInner`, `WrapUdp`, `BuildGimbal`, `BuildPing`) | `~L426–463` |
| Discrete-command pulses (Photo/Video/Takeoff/Land/GoHome/Stop) | `PulseCommand`, `Btn*_Click` |
| TCP CMD channel (`SendJson`, sweep, loglevel) | `SendJson`, `BtnSweep_Click`, `SetLogLevel` |
| **Safety gate** — `_flightArmed` mirrors the arm checkbox | `Form1()` ctor, `ControlLoop` |

---

## Device access (for protocol work)

### Hardware / OS

Holy Stone **HS175D** = **SYMA X30 Pro** (model IDs seen: box `X52R`, telemetry `SMLGM401`,
firmware/DroneID `SMX30PRO`, fw v1.0.127). Embedded **Linux** (Buildroot 2018.02, kernel
**4.19.111**, armv7l) on a **Rockchip RV1109** camera-SoC, with a **separate flight-control
MCU** = **PT-GPS-SYMA** (called *"YT"* in the binary) on UART **`/dev/ttyS1`** (`/dev/ttyS0`
= the other UART). Wi-Fi chip = **MediaTek MT7663** (dual-band, iface `ap0`).

The bridge daemon is **`/img_trans/bin/img_trans_app`** (542 KB stripped ARM ELF), data-driven
by `/img_trans/bin/ProtocolDesc.json` (v17). It is the Wi-Fi ⇄ MCU translator. There is also a
hardware crypto chip at `/dev/hy2001_enc` (`sw2001`).

### Two ways into the OS

The drone AP is `192.168.100.1`. Both of these are **factory defaults baked into the shipped
firmware/app** (the FTP credentials are hardcoded in the stock Android app's `FtpManager`):

- **FTP — port 21**, user **`HY819`** / password **`1663819`**. Server is *stupid-ftpd*,
  serverroot `/`, full read/write over the entire filesystem. Anonymous login is disabled.
- **ADB — port 5555**, `adb connect 192.168.100.1:5555` → **root shell** (uid=0). This was the
  silent/undocumented port. (platform-tools at `C:\Users\johnb\Desktop\platform-tools`.)

> Reference only — these are the manufacturer's own factory credentials, identical on every unit;
> they grant access to a drone you physically own for interoperability research.

### Command channels

| Channel | Role |
|---|---|
| **TCP 4646** | JSON `CMD_*` (camera / video / files / network / config / firmware). **No flight cmds** — flight actions are native and return "not supported" here. |
| **UDP 19798** | Binary stick packet + flag bytes, translated to the MCU's PT-GPS-SYMA serial protocol. Telemetry returns here. |
| **TCP 19200** | RTSP video. |

**Takeoff is a Wi-Fi bit** (stick payload[6]); **ARM is RC-only over RF and not reachable from
Wi-Fi.** See the [Wi-Fi protocol summary](#wi-fi-protocol-summary) above and
[`docs/PROTOCOL.md`](docs/PROTOCOL.md). Full device-access how-to (filesystem, Wi-Fi channel) in
[`docs/DEVICE_ACCESS.md`](docs/DEVICE_ACCESS.md).

### Flash layout (`/proc/mtd`)

| Partition | Contents | Notes |
|---|---|---|
| mtd0 | IDBlock | |
| **mtd1** | **uboot** (verNum 51401) | boot chain; needs UART to read, never entered |
| mtd2 | vnvm | |
| mtd3 | boot | |
| **mtd4** | **rootfs = read-only squashfs** | never written — `/etc/*` can't be edited in place |
| **mtd5** | **userdata → `/netPrivate` (vfat rw)** | the **only** persistent writable partition; holds `/netPrivate/DroneID.json` |

So persistent edits go to **`/netPrivate`** (mtd5); rootfs/uboot/boot are untouched → a bad
`/netPrivate` write is non-fatal (not a brick).

> ⚠️ **`/netPrivate` is vfat over `mtdblock`, which is NOT power-safe.** Writes + `sync` only reach
> the mtdblock RAM cache, not NAND; an unclean power loss (battery yank — common on a drone) discards
> it and rolls back to the last durable factory state. **Force a NAND commit with
> `umount /netPrivate && mount -t vfat /dev/mtdblock5 /netPrivate`** (a bare `sync` is insufficient),
> then read files back *after* the umount to prove they stuck. Silver lining: this makes the whole
> approach provably non-destructive — any hard power loss self-reverts to stock.

### Wi-Fi band switch (5 GHz ↔ 2.4 GHz)

The AP ships as **5 GHz ch36** (`hw_mode=a`), so 2.4 GHz-only radios (ESP32-S3) can't see it as
shipped — but the band is switchable:

- **Live config** is `/tmp/hostapd.conf` (RAM/tmpfs). To switch: copy it, `sed` `hw_mode=g` +
  `channel=6`, comment out `ht_capab=`, `killall hostapd`, restart with `hostapd <conf> -B`.
  **Runtime change is RAM-only** — reboot/battery pull restores stock 5 GHz.
- **Persistent** switch: edit **`/netPrivate/hostapd.conf`** — the boot scripts
  (`/etc/wifi_switch.sh`) copy it over the live conf if present (subject to the NAND-commit caveat
  above). Boot-exec hook: `/netPrivate/A17Startup.sh` is sourced *instead of* `/oem/A17Startup.sh`
  if it exists.
- **Detached launch gotcha:** to run a switch script that survives the AP dropping (which kills the
  adb-over-wifi shell), use `nohup setsid sh /tmp/script.sh </dev/null >/dev/null 2>&1 &`. On this
  busybox, `setsid -f`, `start-stop-daemon -b`, and plain `setsid … &` all fail.
- **Windows/Git-Bash `adb push` gotcha:** prefix with
  `MSYS_NO_PATHCONV=1 MSYS2_ARG_CONV_EXCL='*'` and pass `"$(cygpath -w …)"` for the source, or the
  remote dest gets mangled into a Windows path.

### Operational notes

- The drone **idle-auto-powers-off in ~1–2 min** without a control stream, which kills FTP/adb
  mid-task. adb (5555) is independent of the app channel, so the stock app can hold a keepalive
  while adb works.
- **Logging:** set loglevel via `{"CMD":137,"PARAM":{"loglevel":5}}` on TCP 4646 (frame dumps gate
  on `loglevel & 4`). Logs land in `/tmp/messages` but are flooded by inittab `::respawn` spam —
  filter with `grep -vE "bin/sh|Scheduling for restart|starting pid"`. No tcpdump/strace/socat on
  device; capture at the wire (pcap) instead.

---

## Status

- [x] Device root access (ADB / FTP), filesystem & flash map understood
- [x] `img_trans_app` disassembled; TCP-4646 CMD table decoded
- [x] Wi-Fi socket map resolved from pcaps (control = 19798, gate = 23333)
- [x] Stick frame format + XOR checksum solved; **throttle = byte 2** confirmed live
- [x] `23333` keepalive replay implemented — yields partial post-arm control
- [x] Windows ground-station app + ESP32 sketch written
- [ ] **Takeoff/land/RTH flag values** (payload[6]) — partially observed, not fully mapped
- [x] **Stock HS175D app has no on-screen joysticks** — they're gated to the `HS790` model; the HS175D
      uses the legacy screen and sends neutral sticks only. Stick *encoding* verified (linear 0–255,
      centre 128, 0.6 expo); manual control = inject from our app/ESP32 post-RC-arm, not the phone
- [ ] **Waypoint / follow-me coordinate frame** — the *autonomous* movement primitive (GPS degrees×1e7,
      confirmed); native byte packing needs a tap-to-fly / orbit capture to decode
- [ ] Arm sequence (RC-only today) — confirm whether any Wi-Fi path can influence it

---

## Change log

Track app/protocol changes here as development proceeds.

- **2026-06-24** — README added; repo reorganized (APK, firmware duplicate, recon scripts moved to
  `archive/`). Control loop raised to ~60 Hz to match the phone's cadence. `23333` session replay,
  arm safety gate, gimbal hold, and discrete-command pulse buttons in place.
