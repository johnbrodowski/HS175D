# HS175D / SYMA X30 Pro — Wi-Fi Control Protocol

The authoritative wire-protocol reference. Derived from the phone↔drone captures
(`docs/PCAPdroid_*.pcap`), the firmware protocol descriptor (`drone_protocol/ProtocolDesc.json`),
disassembly of the bridge daemon (`drone_protocol/img_trans_app.bin`), and live bench testing.

> **Confidence is marked per item.** Live bench findings (props-off, drone clamped) supersede earlier
> capture-only guesses where they conflict — those corrections are called out inline.

Companion docs: [COMMANDS.md](COMMANDS.md) (the TCP-4646 CMD table), [TIMINGS.md](TIMINGS.md) (all
cadences), [SENSORS.md](SENSORS.md) (telemetry sources), [DEVICE_ACCESS.md](DEVICE_ACCESS.md) (root
shell / logging), [RESEARCH.md](RESEARCH.md) (OEM lineage).

---

## 1. Network & ports

| Item | Value |
|------|-------|
| Drone IP | `192.168.100.1` |
| Host IP (DHCP) | `.2`–`.x` (phone was `.4`, our app `.8`, ESP32 `.30` — **not** source-IP-gated) |
| AP SSID | `HolyStoneFPV_5G_50043d` (5 GHz ch36 stock) |
| Model ID (telemetry) | `SMLGM401` · firmware `1.0.127` · DroneID `SMX30PRO` |

| Port | Proto | Role | Confidence |
|------|-------|------|-----------|
| **19798** | UDP | **flight control** (sticks `68 01`) + telemetry (`58 xx`) back to host:9961 | confirmed |
| **23333** | UDP | **session keepalive** (`52 00 1d…`, ~10 Hz) — **gates** Wi-Fi control | confirmed |
| **4646** | TCP | JSON command channel `{"CMD":n,"PARAM":…}` — camera/media/system, **no flight** | confirmed |
| **19200** | TCP | RTSP video (H.264, RTP interleaved over TCP) | confirmed |
| **9961** | UDP | the app's fixed **local** source port — bind it or telemetry is starved | confirmed |
| 10004 | UDP | bound by `img_trans_app`, no pcap traffic — role unknown | unknown |
| 19799 | UDP | minor `aa 33 35…` (camera/record?) — **not** flight control | unverified |
| **1563** | UDP | **likely a 2nd video path** — `d8 c0 d9` is the **stream handshake** in this family (sibling `hs260`: app sends `D8 C0 D9` to :1563, drone replies raw H.264 NAL). Earlier "negligible" was wrong — **re-probe** | lead |

> **Two earlier port claims were WRONG and are corrected here:** the CMD channel is **TCP 4646**, not
> "udp 10004"; flight control is **udp 19798**, not "udp 19799". Both corrected from pcap.

---

## 2. Stick / control frame (host → drone, UDP 9961 → 19798)

```
48 00 04 LL │ 68 01 0d <13-byte payload> XS
└─wrapper──┘ └────────── inner (LL bytes) ──────────┘
```
- **Wrapper:** `48 00 04` constant, `LL` = length of the inner frame.
- **Inner:** `68` constant, `01` = type, `0d` (=13) = payload length, 13 payload bytes, `XS` checksum.
- **Checksum `XS` = XOR of inner bytes `[1 .. len-1)`** — everything except the leading `68` and the
  `XS` byte itself. (The internal MCU/optical-flow frames use an **additive** sum instead — §6.
  Don't conflate them.)

### Payload layout (the 13 bytes after `68 01 0d`)

| payload idx | inner idx | full-frame idx | field | neutral | notes |
|:-:|:-:|:-:|---|:-:|---|
| 0 | 3 | 7 | **roll** | `0x80` | axis |
| 1 | 4 | 8 | **pitch** | `0x80` | axis |
| **2** | 5 | 9 | **throttle** | `0x80` | **axis — confirmed live; self-centers to `0x80`** |
| 3 | 6 | 10 | **yaw** | `0x80` | axis |
| 4 | 7 | 11 | — | `0x20` | constant (trim/rate?) |
| 5 | 8 | 12 | — | `0x18` | constant |
| **6** | 9 | 13 | **discrete command** | `0x00` | **takeoff/land/etc. bit, pulsed ~1 s** |
| **7** | 10 | 14 | **gimbal / cal flag** | `0x00` | `0x40`/`0x80` gimbal, `0x04` gyro, `0x08` mag |
| 8–12 | 11–15 | 15–19 | reserved | `0x00` | (full-frame[16] = the `XS` byte) |

**Axis order = roll, pitch, throttle, yaw** — matches `FlySendInfo` (`roll/pitch/accelerate/yaw`).
**Byte 2 = throttle is CONFIRMED live** (wiring the app's throttle to byte 2 drove the motors; an
earlier "byte 0" guess was wrong). All axes `0–255`, **center 128**, all polarities `+1`
(`ProtocolDesc.json → PT-GPS-SYMA → GeneraData`).

> **Throttle is a rate stick that self-centers to `0x80` (corrected 2026-07-02).** This is an
> altitude-hold airframe: `0x80` on **all four axes** (throttle included) = **HOLD** — the drone
> keeps its current altitude/attitude and does *not* wind down on release. `>0x80` = climb (with a
> **deadzone ~`0x80`→`0x8C` (~128→140)** before spool-up), `<0x80` = descend (the only way down).
> Earlier docs describing throttle as "held at `0x00` until commanded" reflect the pre-correction
> model and are wrong — the app was fixed to self-center throttle to `0x80` on release
> (`Form1.cs`, see `docs/RC_LINK_SNIFF.md` §11.3). **Arm/idle is a *gesture*:** throttle up past
> ~240 then snap back to `0x80`.

#### Manual sticks — the stock HS175D app does NOT expose them (model-gated)
This has been re-corrected twice; here is the precise picture. The HS GPS V5 app is **multi-model**, and
the on-screen joystick "control panel" (two rockers + the `CtrlPanel` flag) is implemented **only in the
`Main70Activity` flight screen, which the app uses only for the `HS790` model** (`LauncherActivity`:
`if ("HS790".equals(model.y())) → 70-path; else → MainActivity`). **The HS175D takes the `else` branch →
`MainActivity`,** where the rocker-visibility flag is initialized false and **never set true** — so the
HS175D app shows no joysticks and **only ever sends neutral sticks** (plus discrete buttons + GPS /
intelligent-flight commands). This is the simplest explanation for the all-neutral capture, and it means
that at the UI level the HS175D stock app is **center-locked, like the sibling H120D**.

So "the phone sends variable sticks" is true of the **shared code / HS790**, but **NOT of the HS175D in
practice**. (User-confirmed: the HS175D app's controls are limited to max-height + beginner-mode, no
joystick, no gravity toggle.)

**What is still verified and useful** — the stick *encoding* is the firmware/MCU protocol's encoding, so
it applies to anything we inject:
- Axis scaling is **linear about 128**, range `0–255`, expo **0.6 on roll/pitch/yaw, 1.0 on throttle**
  (`u3/e.java`/`u3/f.java`, the HS790 rocker handlers): `out = (in−196)*128*scale/60 + 128`. No trig,
  no degrees, no sign flip.
- The native packer (`getFlySendDataA9HY` → `libmain.so` worker `0x626c8`) reads the `roll`/`pitch`/
  `yaw`/`accelerate` fields via cached `jfieldID`s.

> **The path to manual control is NOT the phone app — it's injection.** `img_trans_app` relays *any*
> well-formed stick frame it receives to the PT-GPS-SYMA MCU (which uses this 0–255/centre-128 scale),
> so our C# app / ESP32 can drive variable sticks **post-RC-arm** regardless of what the phone UI does.
> Open items to confirm on the bench (props off): (1) does the drone honor injected sticks once
> RC-armed; (2) must `CtrlPanel` be set to `1` (the HS790 panel sets it when opened) for sticks to take.
> **`ctrlPanel` is now located** in the Heliway native bitfield (§6a: bit 32 = the low bit of the 4th
> flag byte). If our wire `payload` mirrors the native layout, that's a concrete byte to toggle in the
> injector to unlock variable sticks — try it before assuming sticks are gated elsewhere.

### 2a. Discrete command byte — `payload[6]` (CONFIRMED location)
Takeoff/land/RTH/etc. are **single bits pulsed for ~1 s** into `payload[6]`, observed values `0x02`,
`0x08`, `0x10` during a phone takeoff+land capture. **Exact bit→action assignment is not yet fully
mapped** — needs a one-action-per-capture pass. (Our earlier C# `BuildStick` hardcoded
`payload[6]=0x00`, which is why app takeoff/land never fired.)

> **BENCH 2026-06-25 (props off) — UNEXPLAINED Wi-Fi UNLOCK, NOT yet attributed.** During a session
> the FC went **locked → unlocked over Wi-Fi** (motors armed; a ~1 s motor spin was seen on a "Stop"
> /`0x04` press while armed). **But the trigger is unconfirmed and did NOT reproduce.** Many commands
> were sent in the same window — several discrete `payload[6]` buttons *and* the `lockUnlock` sweep run
> ~2×, which cycles 8+ candidates each — so the unlock **cannot be pinned to any one bit.** The
> operator's impression was "Land/`0x08` or GoHome/`0x10` did it," but that is a weak, unverified
> hunch. What this establishes: **a Wi-Fi-only unlock appears possible at all** (see §4). What it does
> NOT establish: which command, level-vs-latch behavior, or cold-arm vs re-arm. **Re-test one command
> at a time from a cold-locked FC** and read the timestamped log back against the LED change before
> recording any bit→action mapping here.

> **The command vocabulary is now named** (from the sibling `hs260` `org/libsdl/app/FlySendInfo.java`
> — the same class we cite — and the H120D `convertHyControl()` native map, §6a). The app sets named
> fields and the native packer encodes them; the discrete commands are:
> - **`oneKey`** — takeoff **and** land are the *same* field, **pulsed to 1 for ~1 s then back to 0**;
>   the drone toggles based on current flight state (`hs260` `MainActivity`: takeoff and land both do
>   `setOneKey(1)` → reset after 1000 ms). This is almost certainly our `payload[6]` pulse.
> - **`emergencyLand`**, **`roll360`** (flip), **`headless`**, **`altHold`**, **`follow`/`followDirection`/
>   `followType`**, **`speedLevel`** (0/1/2 cycle), **`light`**, **`gesture`**, **`gyroAdjust`** (= our
>   confirmed `0x04` gyro-cal in `payload[7]`).
> The Heliway native bitfield additionally enumerates `autoTakeoff`/`autoLand`/`goHome`/`stop`/`followMe`/
> `circleFly`/waypoint/`photo`/`video`/PTZ — see §6a for exact bit positions to probe against our wire bytes.

### 2b. Gimbal / calibration flag — `payload[7]` (CONFIRMED live, separate byte)
A **command enum**, not a bitfield. Confirmed by sending each and watching the drone:

| Value | Effect | Meaning |
|-------|--------|---------|
| `0x04` | one LED blink | gyro / level calibration (`LevelCor`) |
| `0x08` | blink-blink-blink | compass / mag calibration (`MagCor`) |
| `0x40` | gimbal tilt (one way, while held) | ePTZ |
| `0x80` | gimbal tilt (other way, while held) | ePTZ |
| `0x01`,`0x02`,`0x10`,`0x20` | no visible effect | unused, or GPS-fix-gated |

> **BENCH 2026-06-25:** the **"OneKey T/O"** button (sends `payload[6]=0x02`, our *presumed takeoff*)
> instead **started the calibration dance** — rotate horizontal → then vertical = accel/level + compass
> /mag cal. The `payload[7]=0x02` ("02" flag) button did **not** do this. So either `payload[6]=0x02`
> is **context-dependent** (cal while locked / no-GPS, takeoff once armed) or our "0x02 = takeoff" read
> from the phone trace is mis-scoped. Resolve by capturing the stock app doing a *real* takeoff vs. the
> locked/bench state and diffing `payload[6]`.

Gimbal is held continuously while the button is down (not pulsed). The separate `88 07` packets seen
in early captures produced **no observable effect** on hardware — purpose unknown, ruled out as gimbal.

---

## 3. Session keepalive (host → drone, UDP 23333 → 23333) — the control gate

The phone runs a sustained `23333` session **alongside** the stick stream. Our app omitted it, which
is why "the app did nothing" — adding a replayed token gave post-arm motor control.

| Property | Value |
|----------|-------|
| Frame | 32 bytes, head `52 00 1d` (`0x1d`=29=inner len) |
| Structure | fixed 3-byte markers `4c4540` / `8455c0` / `fe3a6a` around two ~5-byte changing blocks |
| Counter | byte **23**, +1 per second |
| Rate | ~10 Hz |
| Token re-key | the two changing blocks re-key every ~2 s |

**Key finding:** a **stale token replayed from an old pcap still passes.** The drone does **not**
hard-validate the token contents (despite the `sw2001` crypto chip) — it just needs *a* heartbeat
present. Implemented as `Session23333Loop` (10 Hz, counter advancing) in `Form1.cs`.

---

## 4. Arming — RC-only wall BREACHED (SWD 2026-06-28; Wi-Fi-under-GPS-lock 2026-07-02)

> **2026-07-02 — Wi-Fi CAN arm, when the FC holds a real GPS lock.** With the drone holding a
> genuine GPS fix (≈13 sats, valid lat/lon) and the **RC never switched to optical**, a **Wi-Fi
> throttle *gesture*** — throttle dragged up past ~240 then snapped back to `0x80` (mirroring the
> physical stick) — **arms the motors**, no RC and no SWD. So the arm gate is really *"RC **or** a
> satisfied positioning gate"*: a real GPS fix satisfies it and opens the Wi-Fi arm path. This is why
> the 06-28 note below found the software-only baseline "dead" — that was **indoors / without a fix**.
> Consequence: **GPS-fix spoofing** (PT-GPS-SYMA on `ttyS1`) is now a candidate arm lever. See
> `docs/RC_LINK_SNIFF.md` §11.1–11.2.

> **2026-06-28 CONFIRMED — the "RC-only" wall is not absolute; it falls to SWD.** With the GPS module
> physically **unplugged** and the **RC off**, the software-only baseline (Wi-Fi throttle + button, no
> SWD) is **dead** — consistent with the old model below. But a **continuous SWD `mwb` flag-hold loop**
> (writes land on the running Cortex-M3; the firmware reverts one-shot writes, so the mode flags must be
> *held*, not pulsed) **plus** the Wi-Fi throttle stream **spins the motors** — no GPS, no RC. So the FC
> arm/mode state is reachable; it just lives in SRAM behind flash-resident logic, not on the Wi-Fi
> command surface. Endgame = an ESP32 wireless-DAP that holds the complete mode set for permanent
> RC-free control. **Caveat:** holding only a *subset* of the flags yields a hybrid mode (control
> accepts throttle but the takeoff-sequencer stays GPS-style — no clean throttle-takeoff); the firmware
> does **not** cascade one flag to the rest, so the *complete* mode set must be held. The Wi-Fi
> `lockUnlock` bit (§6a bit 18) was never shown to flip this state by itself. **Net: "fully-RC-free
> flight is off the table" (below) is now FALSE** — it's on the table via forced SRAM state; the open
> work is capturing the full optical-mode flag set to hold. See memory `optical-mode-gate`.
>
> **⚠ The 2026-06-25 negative below is also suspect per the `three-confounds` finding** (SWD watch
> halting the core, wrong throttle/neutral pre-128-fix, non-incrementing packet sequence → dedup). The
> "RC-only wall stands" conclusion was reached under those confounds. Original pre-bypass model retained
> below for history.

---

### 4a. (Historical, pre-bypass) Arming — RC-only — model as of 2026-06-25 bench re-test

> **2026-06-25 re-test: the earlier "Wi-Fi unlock" is now attributed to the RC, not Wi-Fi.** The
> operator could **not** reproduce the unlock from any Wi-Fi command; it unlocks **only when the RC
> transmitter arms it**. With the TX on during yesterday's session, the locked→unlocked was almost
> certainly the RC link, not the injector. **The RC-only arm wall stands** — original model below
> (RC arms, then Wi-Fi controls). A Wi-Fi `lockUnlock` (§6a bit 18) may still exist in the protocol,
> but nothing we've sent has demonstrably triggered it. The decisive way to settle whether one exists:
> **sniff the stock phone app** end-to-end (see §7 / capture notes) and look for an arm/unlock command,
> rather than brute-forcing bits blind.

**Arming is RC-only over RF and is NOT reachable from Wi-Fi.** The stock 2.4 GHz transmitter unlocks
the motors via its own RF link (initial throttle push → motors idle-spin). That RF is invisible to the
Wi-Fi side and not replicable. **Once the RC has armed it, the phone / this app / an ESP32 can take
off and fully control over Wi-Fi.** So fully-RC-free flight is off the table; the achievable goal is
**RC arms, then Wi-Fi controls.** (The Wi-Fi control stream *can* intermittently appear to arm — on
connect the status LEDs stop blinking like an RC arm — but it's unreliable; the FC has an
arm/lock state the Wi-Fi path can't deterministically set. Arm sequence not decoded.)

> **NEW LEAD — `lockUnlock`.** The Heliway native flag map (§6a) enumerates a **`lockUnlock` (motor
> arm/disarm)** flag — bit 18, the 3rd bit of the 2nd flag byte. So an arm/disarm command *exists* in
> this protocol family; the open question is whether the **firmware honors it over Wi-Fi** or only from
> the RC link. This is the single most important thing to probe (props OFF): pulse that bit via the
> injector and watch for the motor-unlock LED state. If it works, the RC-only wall falls. Independent
> RE of the sibling H120D reached the same wall ("no Wi-Fi motor-arm command found") — but it never
> tried the `lockUnlock` bit specifically.

---

## 5. Telemetry (drone → host, UDP 19798 → 9961)

Raw `58 xx` frames, no wrapper: `58 CC PL <payload> XS`, `XS = XOR(bytes[1 .. len-1))`. Same family
as the HS156.

| Frame | Bytes | Contents |
|-------|-------|----------|
| `58 8a` | 16 | Model ID — ASCII `SMLGM401` + `06 74 00 00` |
| `58 8b` | 18 | Attitude + GPS quality + **battery**: `sats = (byte[14]>>2)&0x1f`, `fix = (byte[14]>>7)&1`, `BatVal = byte[11]&0x7f`, `LowBat = (byte[11]>>7) \| ((byte[12]&1)<<1)` (2-bit level) |
| `58 8c` | 17 | GPS coords: `lon = int32LE@3 / 1e7`, `lat = int32LE@7 / 1e7` (0 with no fix) |

Indoor captures show GPS all-zero (no fix). Telemetry is **thin** because the RV1109 only sees the
flight MCU over UART. `CMD 89 BIND_APP_UDP` is the suspected lever to enable richer telemetry.

### 5a. Battery telemetry (`58 8b` byte[11]/byte[12]) — bench sweep + vendor confirmation, 2026-07-07

Bench-tested with a lab PSU + Fluke reference, stepping voltage down and back up while polling the
app's live DebugBus (`http://localhost:8731/c/status`) for the raw `58 8b` frame. The initial
bench-only read (`BatVal = byte[11]` raw, no mask) looked nonlinear — 1-bar read *higher* than
4-bar. **Confirmed and corrected by disassembling the official Syma AIR app's `libmain.so`**
(package `com.hy.syma`, **32-bit ARM EABI5** — see §8a below; byte-identical copy confirmed inside
the HS+GPS+V5 app too): the real vendor math masks off the top bit.

**Byte-exact vendor formula** (from `Java_org_libsdl_app_SDLActivity_nativeGetFlyReceiveData`,
real function @ `0x40694` — reached via a JNI thunk @ `0x3cac6`; earlier notes citing `0x61b00`/
`ARM64` were wrong, corrected 2026-07-11 — which reads a little-endian `uint32` at payload offset matching our
`byte[11..14]` and extracts bitfields from it):

```
BatVal  = byte[11] & 0x7F                          // 0-127, the real battery value
LowBat  = (byte[11] >> 7) | ((byte[12] & 1) << 1)   // 2-bit level (0-3), NOT a single flag
```

Re-deriving the bench sweep with the corrected mask — it's now perfectly linear:

| Bars shown on drone | Approx. voltage (this cell/pack) | raw `byte[11]` | **`BatVal` (masked)** | `LowBat` |
|---|---|---|---|---|
| 4 | ~8.15V | `0x50` | **80** | 0 |
| 3 | ~7.75V | `0x3C` | **60** | 0 |
| 2 | ~7.5V | `0x28` | **40** | 0 |
| 1 | ~7.14–7.45V (hysteresis band ~7.35–7.45V) | `0x94` | **20** | 1 |
| critical / flashing | below the 1-bar band | `0x00` | **0** | (byte[12] not captured) |

`BatVal` drops in clean steps of 20 all the way down (80→60→40→20→0) — one bar ≈ 20 `BatVal` units.
What looked like "byte[13] flipping to 0x01 at critical" in the original bench pass was almost
certainly **not** `LowBat` — per the vendor's bitfield layout, byte[13]'s low bits belong to
**`FlyMode`** (an enum spanning byte[12] bits 6-7 + byte[13] bits 0-1), so that observation was
probably catching a flight-mode change (e.g. an automatic battery-protect mode), not a dedicated
low-battery bit. `Form1.cs` now implements the corrected `BatVal`/`LowBat` math directly.

Other notes (still valid):
- **Hysteresis is real**: the drone dropped to 1-bar descending at ~7.45V but didn't climb back to
  2-bar until ~7.35V+ on the way up — don't treat the bar thresholds as single fixed voltages.
- **The drone's Wi-Fi becomes unreliable right around the critical threshold** — it dropped the link
  entirely at least twice during the sweep, right around the critical transition. Likely a brownout
  on the Wi-Fi radio as the battery sags near cutoff, not a coincidence. **Wi-Fi survival depends on
  load**: with low activity (idle bench sweep, no motors) the link can hold down to just under 5V —
  well past the point where the motors would have already given up. So Wi-Fi-alive and
  motors-viable are two *separate* cutoffs, not one; don't use "still connected" as a proxy for
  "still flyable."
- `byte[15]=0xC8` was constant across the entire sweep (4.05V range) — ruled out as battery-related.
- Only one voltage sample per bar level was captured (not a dense sweep), so the exact `BatVal`
  values for voltages *between* bar thresholds, and the behavior above 4-bar/8.15V, are still unknown.
- **⚠ This whole sweep was run with the GPS module unplugged.** Load (and therefore sag under a given
  PSU voltage, and the exact cutoff voltages above) will differ with GPS — and everything else —
  connected. The byte offsets/bitfield math are vendor-confirmed and should hold regardless; the
  *voltage numbers* in the table above are bench-only and need re-validation on the full stack.

### 5b. Height and vertical speed (`58 8c` bytes 11–15) — bench-derived, 2026-10-14

Not vendor-confirmed: found by logging live `58 8c` frames while lifting the drone by hand
(a one-foot / 305 mm test, repeated 3×, drone calibrated, level, optical mode on, `58 8b` byte[16]=`02`).
`58 8c` arrives about every 600 ms (~1.7 Hz). Frame bytes: `58 8c <len> payload… XS`; `f[11..15]` are
the payload bytes that follow the lon/lat int32s at `f[3..10]`.

**Fields**

| Bytes | Decode | Meaning |
|-------|--------|---------|
| `f[11]` + `f[12]` low nibble | `height = ((f[12] & 0x0F) << 8) \| f[11]` (12-bit, 0–4095) | Barometric height counts, ≈ **8 cm per count** (305 mm lift = +4 counts; 0.5 m = +5–6). Only the *change* means anything. |
| `f[15]` | `(sbyte)f[15]` | Signed vertical-speed byte. Direction is right (+ up, − down; about +1 up, −1 to −2 down at hand-lift speed) but **units unconfirmed**, and it sat at `-1` for a long time at rest in one run. Don't integrate it. |
| `f[12]` high nibble, `f[13]`, `f[14]` | — | Not height. Read 0 with 1 GPS satellite and swung widely with 11–13 sats, so probably GPS-related. Mask them off; don't treat the 32-bit word as altitude. |

**How to calculate vertical speed (recommended: differentiate height)**

1. Decode `height` from each `58 8c` frame and stamp it with the receive time.
2. Take a signed difference on the 12-bit counter: `d = (h2 − h1)`, then wrap with
   `if (d > 2048) d −= 4096; if (d < −2048) d += 4096`.
3. `vSpeed [m/s] = d × 0.08 / (t2 − t1 [s])`, `+` = up.
4. Smooth over ~3 samples (about 1.8 s). One count in one 600 ms frame is about 0.13 m/s, so a single
   difference is too coarse to use raw.
5. Treat `height` as relative: zero it at the first sample after connect (or at takeoff).

**Example (3 lifts of 305 mm, resting value 987):** 987 → 991 → 987, 987 → 991 → 987, 987 → 990 → 987.
Every lift returned to exactly 987.

**Caveats**

- **Lag:** a ~1 s lift ramps in over ~3 s. The value is filtered, so quick changes are smeared.
- **It's a barometer — a real pressure change looks like a height change.** A window fan blowing into the
  house moved it 0.2–0.4 m in the AirSim app and it settled back to 0 when the fan was switched off. Doors,
  HVAC and weather will do the same.
- **Calibrate first.** Before gyro/level calibration the reading wandered 2–3 counts at rest (≈ 15–25 cm).
- The absolute value differs per power-up (987, 993, 998, 1000 on different runs) — it is not an altitude.
- Resolution is one count (~8 cm), so lifts under ~25 cm are inside the noise.

### 8a. Cross-app protocol family (2026-07-07 APK survey)

The exact ADB root credentials (`HY819`/`1663819` — see [DEVICE_ACCESS.md](DEVICE_ACCESS.md)) and
the exact same native `FlyReceiveInfo`/`FlyReceiveTmpInfo` telemetry classes (same field names, same
order: `...MagZCalib, CalibProgress, BatVal, LowBat, TempOver, CurrOver, Armed, FlyMode,
GoHomeStatu, Photo, Camera, VideoOn, Takeoff, AutoLand, LandFinish, GpsNum, GpsFine, GpsQuality,
mode_gps, RcFastMode...`) were found — via direct string/class extraction, no full decompile needed
— in at least these app packages, spanning two different consumer brand names:

| App (APKPure filename) | Package | Shares creds+struct? |
|---|---|---|
| SYMA+AIR 1.1.16 (this drone) | `com.hy.syma` | ✅ (source of the `libmain.so` trace above) |
| HS+FPV+V4 1.0.55 | `com.hy.hs260` | ✅ |
| HS+GPS+V5 1.4.12 | `com.hy.hs_fly2` | ✅ |
| HS+FLY 1.7.1 | `com.vison.macrochip.sj.hs.fly` | ✅ (creds + BatVal/LowBat only — different package family, so likely same *base FC SDK* licensed by a second app vendor, not the same app codebase) |

**Ruled out as unrelated** (checked both `classes.dex` and native `.so`, including multi-dex splits
— zero overlap, not just a scan miss): `Ophelia+FLY`, `SYMA_Sky` (uses `libjh_wifi.so`, different
vendor entirely), `HS+GPS+PRO` (different `com.vison.*` app, no markers found). **False-trail
warning**: `BatVal`/`LowBat` also appear in `SYMA+PRO`, `Ophelia+GO`, and `HS+GPS+V1`, but there they
live in `liblgPro.so`/`libLGDataUtils.so` — that's the **camera/SD-card module's** battery field
(`lgPro.lgDevInFo.BatVal`), an unrelated subsystem with a coincidentally identical field name. Don't
conflate the two. Also **don't trust filename alone**: `HS+GPS+PRO` ships a file literally named
`libmain.so` (SDL's default native-lib name) with zero relation to our protocol — always check the
*symbols inside* the file, not just its name.

**Structural anchors, not values** — because credential/field *values* legitimately differ per model
(per-model FTP passwords, different IPs), the reliable way to test "is app X really this family" is a
JNI symbol name baked into the native binary and tied to a fixed Java package path, since renaming it
would break the JNI binding:
- `com.hy.*` family → symbol `Java_org_libsdl_app_SDLActivity_nativeGetFlyReceiveData` (or the bare
  string `nativeGetFlyReceiveData` / `org/libsdl/app/FlyReceiveInfo`) inside `libmain.so`.
- A **third, separate family** exists too (see below) → symbol prefix `com/example/sdk/UAVSDK` /
  `nativeSendCtlMsg` inside `libuav_lib.so`.

Practical takeaway: a single `58 8b`-family parser (this doc's §5) very likely covers the `com.hy.*`
cluster (and possibly `com.vison.*` too, unconfirmed) without per-model changes — not just "similar
drones," but the *same wire protocol and byte offsets*, confirmed at the disassembly level for at
least the Syma AIR case. Not every Holy-Stone/Syma-branded app is this family, though — always
verify markers (`HY819`, `FlyReceiveInfo`, port `19798`/`23333`) before assuming a new model matches.

### 8b. A third, unrelated vendor stack: BL-UAVSDK (`HolyStone-FPV`)

Disassembling `HolyStone-FPV`'s `libuav_lib.so` (32MB, arm64) shows it is **not** MAVLink and **not**
our `58 xx` protocol — it's a licensed third-party product with its own debug paths baked in:
`D:/workspace/code/BL-UAVSDK-Android/BL-UAVSDK/app_android/app/src/main/jni/...`. Confirms this is a
completely independent codebase from both `com.hy.*` and `com.vison.*`, sold to (at least) this app's
publisher and probably others — a third subcontracted vendor, not a rebrand of either family above.

Key markers (the anchor to reuse if checking other apps for this family):
- JNI class **`com/example/sdk/UAVSDK`** — left as the SDK vendor's literal template package name,
  never renamed by the integrating app. Native methods: `nativeInit`, `nativeSendCtlMsg`,
  `nativeSendCustomMsg`, `nativeMcuUpdate`, `nativeSetCameraIndex`, `nativeStartPalmTrack` /
  `nativeStartPersonTrack` (onboard CNN gesture/person tracking — separate `UPCNN*` subsystem).
- Confirms a UDP socket bridge to an **MCU** (their term, matches our own RV1109→MM32 pattern):
  strings `"UDP socket listening on port %s:%u"`, `set_mcu_sock_addr`, `UAV_Flight_Ctl_Picture`,
  `UAV_Flight_Ctl_Record`.
- References **HiSilicon** (314 string hits), SigmaStar, Rockchip SoC families — built to target
  multiple camera-chip vendors, consistent with a broadly-licensed third-party SDK rather than
  something written in-house for one drone line.

**Layered, not monolithic**: `Ophelia+FLY` shares `HolyStone-FPV`'s *video* stack (same `liblx*.so`
vendor: `liblxffmpeg.so`, `liblxAVPlayer.so`, `liblgPro.so`, `libpocketsphinx_jni.so`, and the same
`rtsp://192.168.99.1:554/` camera IP) but has **no `libuav_lib.so` at all** — meaning the video/camera
layer and the flight-control layer can come from two different subcontracted vendors within what
looks like "one product family" from the outside. Don't assume camera-stack similarity implies
flight-control-stack similarity, or vice versa — check each layer independently.

> **Richer telemetry IS in the protocol** — the sibling `hs260` decodes the return frames (native
> `nativeGetFlyReceiveData` → `FlyReceiveInfo`) into: **`batVal`** (battery), **`height6`** (altitude),
> **`motorRunning`**, **`landed`**, **`takeOff`**, **`altHold`**, **`calibrate`**, **`currOver`**
> (over-current?), **`gale`** (high-wind warning), **`headless`**, **`follow`**, camera/record flags.
> We currently decode only `58 8a/8b/8c` (model/sats/gps). The battery + altitude + flight-state fields
> are almost certainly in other `58 xx` subtypes (or unlocked by `CMD 89`) — **capture the full `58 xx`
> set with the drone powered/armed and diff against these field names** to map them.

---

## 6. Frame internals (from `img_trans_app` disassembly)

How the bridge parses each family — useful when crafting/validating frames. Addresses are into
`drone_protocol/img_trans_app.bin` (stripped ARM32). Tools: `drone_protocol/armdis.py`.

| Head | Direction | Parser | Structure |
|------|-----------|--------|-----------|
| **`0x48`** ('H') | host → MCU (flight) | `flight_control_tx_pt` @`0x223d0` | `[0]=0x48`, `[1]=type`, `[2]=pkt_offs` (header size), `[3]=pkt_len`. Validates `total_len − pkt_offs == pkt_len`, then **relays the inner payload to the MCU**. Polarity/scale via `sub_222f0`. |

**Wrapper `[1]` = packet-type enum** (from the APK builder `b4/e.java`, enum `regularPkt/ctrlPkt/BodyFollowPkt/HandFollowPkt`): **`0`=regular control** (our captured `48 00 04`), `1`=ctrl-expand, `2`=body-follow, `3`=hand-follow. The follow types append vision-tracking coords (`SX/SY/EX/EY`).
| **`0xAA`** | host → MCU (gimbal) | `gimbal_control_tx_pt` @`0x220f4` | sync `0xAA`, `uint16 len` @offset 2, `+5` overhead. This is the `app ot yt pkt_len` log path; verbose logging gates on `loglevel & 4`. |
| **`0x58`** | MCU → host (telemetry) | `RetData` | `len_offs 2`, `func_offs 1`, additive `dataSz`. |

**Checksum rule (important):** the **Wi-Fi** `0x48` / `0x68` / `0x58` family uses **XOR** over
`inner[1..len-1)` (pcap-confirmed). The **internal MCU / optical-flow** frames use an **additive**
sum (`"not support CRC16 now!!!"` in strings). They are different links — don't apply one rule to the
other.

> Because `flight_control_tx_pt` only **relays** the inner payload the phone built, enabling loglevel
> shows the same stick bytes as the pcap — it does **not** reveal the native packing. For the discrete
> bit→action map you still need targeted captures (or the native `.so`).

---

## 6a. Heliway "Hy" control bitfield (from sibling H120D `convertHyControl()`)

Our drone is the Heliway/"Hy" variant of this protocol family. The H120D RE
(`libLGDataUtils.so::convertHyControl()`) produces a **13-byte control payload** — the same length as
our inner `68 01 0d <13>` payload — laid out as 4 axis bytes + a 32-bit flag bitfield + ext/overflow.
This is the **semantic map of every discrete command**; use it to pick bytes/bits to probe against our
wire payload (our middle bytes read `20 18 00…` at rest, so the exact wire mapping still needs
bench confirmation, but the *command set* is authoritative):

| Native byte | Bit | Field | Note |
|:-:|:-:|---|---|
| 0–3 | — | pitch / roll / throttle / yaw | axes (H120D orders pitch,roll; our `FlySendInfo` names roll,pitch — **bench-verify** byte0/1). byte2=throttle agrees with our live finding |
| 4 | 0–5 / 6–11 | trim1 / trim2 | our `payload[4]=0x20` lives here |
| 4 | 12 / 13 / 14 / 15 | speed / noHead / flip / **gpsMode** | |
| 5 | 16 / 17 | levelCor (gyro) / magCor (compass) | = our `0x04`/`0x08` cal flags |
| 5 | **18** | **lockUnlock (motor arm/disarm)** | ⭐ the arm lead — see §4 |
| 5 | 19 / 20 / 21 / 22 / 23 | autoTakeoff / autoLand / goHome / stop / followMe | the discrete actions (our `payload[6]`) |
| 6 | 24 / 25 | circleFly / waypoint(`popublicFly`) | the autonomous primitives (§8 #2) |
| 6 | 26 / 27 / 28–29 / 30–31 | photo / video / PTZ_pan / PTZ_tilt | PTZ = our gimbal `payload[7]` 0x40/0x80 |
| 7 | **32** | **ctrlPanel** | ⭐ the variable-stick gate — see §2 |
| 7 | 33 / 34 / 35 / 36 | display / OpticalFlowOn / VisionFollow / Dis_valid | |

> Caveat: the H120D's *wire* packet compresses these 4 flag bytes back down (its `SendControlThread`
> builds a 12-byte packet by hand). Our SYMA wire keeps a 17-byte inner frame, closer to the native
> 13-byte payload — so the bit→byte mapping may be more direct for us. Confirm with the loglevel-5 dump
> or a one-action capture.

---

## 7. TCP 4646 command channel (summary)

Newline/concatenated JSON: `{"CMD":n,"PARAM":…}` → `{"CMD":n,"RESULT":r,"PARAM":{…}}` (`RESULT` 0 ok,
`-1` error/unsupported). `CMD` number = the APK enum ordinal (verified against the firmware dispatch
table at `0x77ccc`). `PARAM` must be non-null or the handler is skipped.

- **Init order:** `0 → 138 → 126 → 29 → 63 → 100 → 136` (see [TIMINGS.md](TIMINGS.md) §5).
- **Flight actions are native** (null handler in this binary) → return "not supported" here.
- ⚠️ **Poison commands:** `CMD 127` (`CAMERA_RESO_FPS_SET`) and the low-range hardware setters (≈13–30)
  reset the command server with a bad PARAM. Avoid blind-sweeping these.
- **Loglevel:** `{"CMD":137,"PARAM":{"loglevel":5}}` enables MCU-frame dumps (gated `loglevel & 4`).

Full 166-entry table and the recovered RTSP credentials: **[COMMANDS.md](COMMANDS.md)**.

---

## 8. Open items (what's left to decode)

1. **Discrete `payload[6]` bit → action map** (takeoff/land/RTH/estop) — names now known (§2a:
   `oneKey`/`emergencyLand`/etc.; Heliway bits §6a). Confirm which **wire** value triggers each via one
   capture per action. Top test: pulse `oneKey` (the takeoff/land toggle).
2. **⭐ `lockUnlock` over Wi-Fi (§4, §6a bit 18)** — does the firmware honor a Wi-Fi motor-arm? If yes,
   the RC-only wall falls. **Highest-value probe** (props off).
3. **`ctrlPanel` (§2, §6a bit 32)** — toggle it to see if variable injected sticks are honored.
4. **Richer telemetry (§5)** — capture full `58 xx` set armed; map `batVal`/`height6`/`motorRunning`/
   `landed`/`takeOff`/`gale` (names from sibling `FlyReceiveInfo`). Try `CMD 89 BIND_APP_UDP` first.
5. **2nd video path (§1)** — send `d8 c0 d9` to UDP **1563** and watch for a raw H.264 NAL stream
   (sibling `hs260` does exactly this) — a lower-latency alternative to RTSP.
6. **Waypoint / follow-me coordinate frame** — the *autonomous* movement primitive. GPS coords are
   **degrees × 1e7** (`setPointGpsLat(deg * 1.0E7)`); orbit radius in decimeters (`radius_m * 10`).
   Native byte packing (`nativeGetFlySendWayPointData`/`CircleData`) TBD → capture a tap-to-fly + orbit.
7. **Phone-position uplink — RESOLVED (2026-07-07):** the phone-position frame is the **20B `68 d0 14`**
   frame, and it's **RemoteID** (FAA operator-GPS broadcast), carrying phone lat/lon as float32. Per the
   Syma app's decoded log, it's *broadcast-only* — the parallel `52 00 1D` RemoteID thread gets ICMP
   **port-unreachable** ⇒ the drone does **not** consume it as a flight/positioning gate. So unlike the
   H120D, phone position here is NOT an arm/takeoff gate. (`follow`/`followType` remain a separate path.)
8. **Gimbal angle mapping** — slow full-range tilt sweep to map the flag-hold duration → angle.

---

## Source of truth
- `drone_protocol/ProtocolDesc.json` (`PT-GPS-SYMA`) — stick scaling, MCU frame defs, timings.
- `docs/PCAPdroid_*.pcap` — ground-truth wire captures (decode with `docs/pcap_*.py`).
- `drone_protocol/img_trans_app.bin` + `armdis.py` — bridge disassembly.
- `org/libsdl/app/FlySendInfo.java` (in `docs/jadx_out`) — the native control-field inventory.
- **Sibling RE projects (same Vison/Macrochip "Hy" family, cross-referenced 2026-06):**
  `hs260-drone-control-api` (full `FlySendInfo`/`FlyReceiveInfo` + working `oneKey`/`gyroAdjust` packing,
  UDP-1563 `d8c0d9` video), `h120d-protocol` (`convertHyControl()` flag bitfield §6a, RC-arm wall),
  `yuiseki/re-hs156` (identical `0x6801`/`0x58xx` wire — confirms our telemetry decode).
