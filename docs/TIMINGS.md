# HS175D / SYMA X30 Pro — Protocol Timings

Every cadence the protocol cares about, in one place. Numbers come from the phone↔drone
captures (`docs/PCAPdroid_*.pcap`), the firmware protocol descriptor
(`drone_protocol/ProtocolDesc.json`, `PT-GPS-SYMA`), and live bench observation. Confidence is
marked per row.

> Why timing matters: the Wi-Fi control path is **soft-real-time**. Miss the stick cadence or drop
> the `23333` keepalive and the drone stops accepting control (or idle-powers-off). The MCU side runs
> at a *different, faster* rate than the Wi-Fi wire — don't conflate them.

---

## 1. The five concurrent streams (steady-state flight)

When the phone is flying the drone, these run **simultaneously**:

| Stream | Direction | Transport | Rate | Source | Confidence |
|--------|-----------|-----------|------|--------|-----------|
| **Stick / control** | host → drone | UDP `9961 → 19798` | **~45 Hz** | pcap (37 s flight, all-neutral) | confirmed |
| **Session keepalive** | host → drone | UDP `23333 → 23333` | **~10 Hz** | pcap (143 pkts) | confirmed |
| **Telemetry** | drone → host | UDP `19798 → 9961` | returns on request | pcap | confirmed |
| **CMD status polls** | host ⇄ drone | TCP `4646` | occasional (0/63/100/136) | pcap | confirmed |
| **Video (RTSP/RTP)** | drone → host | TCP `19200` | H.264 stream | pcap | confirmed |

During that 37 s capture the 4 axis bytes stayed at neutral `0x80` the entire time — because the
**stock HS175D app has no on-screen joysticks** (they're gated to the `HS790` model only) and so it only
ever sends neutral sticks plus buttons. Variable sticks come from injection (our app / ESP32), not the
phone — see [PROTOCOL.md §2](PROTOCOL.md).

---

## 2. Control stream — UDP 9961 → 19798

| Property | Value | Notes |
|----------|-------|-------|
| Phone send rate | **~45 Hz** | measured over a real flight capture |
| Our C# app (`ControlLoop`) | **~60 Hz** | raised to match/exceed the phone |
| ESP32 sketch | **~18 Hz** | conservative; bench-only default |
| Ping (`68 0a`) interleave | **~3 Hz** | app sends one every 5th control tick; elicits telemetry |
| Axis neutral | `0x80` (128) | center for all 4 axes |
| Throttle at rest | `0x80` | self-centers to `0x80` = HOLD, like the other 3 axes (corrected 2026-07-02; was mis-modeled as `0x00`). `>0x80` climb (deadzone to ~`0x8C`), `<0x80` descend |

**Rule of thumb:** send neutral sticks continuously at ≥ ~20 Hz from the moment you connect. The stream
itself is part of what keeps the drone "awake" and the control path latched.

---

## 3. Session keepalive — UDP 23333 → 23333 (the control gate)

This is the stream that *gates* Wi-Fi control. Without it, stick packets are ignored.

| Property | Value | Confidence |
|----------|-------|-----------|
| Rate | **~10 Hz** | confirmed |
| Frame size | 32 bytes, head `52 00 1d` (`0x1d`=29=inner len) | confirmed |
| Per-second counter | byte **23**, **+1 per second** | confirmed |
| Token re-key interval | the two ~5-byte changing blocks re-key **every ~2 s** | confirmed |
| **Stale-token replay** | a token captured from an *old* pcap **still passes** | confirmed (decisive) |

The drone does **not** hard-validate the token contents (despite the `sw2001` crypto chip) — it just
needs *a* `23333` heartbeat present at ~10 Hz. Our app replays a captured token and advances the
byte-23 counter; that was enough to get post-arm motor control. See `Session23333Loop` in `Form1.cs`.

---

## 4. MCU serial side — PT-GPS-SYMA over UART (ttyS1)

These are **internal** to the drone (`img_trans_app` ⇄ flight MCU), from `ProtocolDesc.json`
→ `PT-GPS-SYMA`. They are *faster* than the Wi-Fi wire; `img_trans_app` rate-adapts between the two.

| Frame | Field | Value | Rate | Notes |
|-------|-------|-------|------|-------|
| Control (app→MCU) | `tx_delay_us` | **15000 µs** | **~66.7 Hz** | `GeneraData` |
| Telemetry (MCU→app) | `rx_delay_us` | **15000 µs** | **~66.7 Hz** | `GeneraData` |
| Optical flow (`OF`) | `delay_us` | **40000 µs** | **25 Hz** | down-cam flow frame, head `0x68` |

Stick scaling on this side: each axis `min 0 / middle 128 / max 255`, all polarities `+1`
(`yaw_pol`/`roll_pol`/`pitch_pol`/`thro_pol` all `1`). This is the **SYMA** variant — *not* the YJ
variant (`-100..+100`, center 0, `pitch_pol -1`), which also lives in `ProtocolDesc.json`. Don't mix them.

---

## 5. TCP 4646 CMD channel — connection-time sequence

The phone's init handshake order (each is `{"CMD":n,"PARAM":…}` → reply):

```
0  →  138  →  126  →  29  →  63  →  100  →  136
hello  fmt    reso  time  stat  rec   temp
```

| CMD | Role | PARAM |
|-----|------|-------|
| 0 | hello / version | `-1` |
| 138 | negotiate stream format | `{operation:1,format:""}` |
| 126 | camera resolution caps | `{camera:0}` |
| 29 | time sync | `{YEAR,MONTH,DAY,HOUR,MINUTE,SECOND}` |
| 63 | video stream status | `-1` |
| 100 | recording status | `0` |
| 136 | CPU temp report | `-1` |

During flight, TCP 4646 carries only occasional status polls (0/63/100/136) — **no flight commands**
ride this channel (flight is UDP + native). Full command list: [COMMANDS.md](COMMANDS.md).

---

## 6. Lifecycle / housekeeping timers

| Event | Timing | Consequence |
|-------|--------|-------------|
| **Idle auto-power-off** | **~1–2 min** with no control stream | kills FTP/adb mid-task — keep a stream alive |
| Discrete-command pulse (takeoff/land/…) | bit held in `payload[6]` for **~1 s** | single pulse, then back to 0 |
| Gimbal tilt hold | flag in `payload[7]` held **while button down** | continuous, not pulsed |
| 23333 counter tick | byte 23 increments every **1 s** | keep advancing it or the heartbeat looks frozen |

> **adb (5555) is independent of the app channel.** Keep the stock app (or our app) streaming for the
> keepalive while you work over adb, or the drone powers off under you.

---

## 7. Quick reference — minimum viable control loop

To hold the drone controllable over Wi-Fi (post-RC-arm), run these in parallel:

```
UDP 9961→19798 : neutral sticks  @ ~45–60 Hz   (all 4 axes incl. throttle = 0x80 = HOLD)
UDP 23333→23333: replayed token  @ ~10 Hz       (advance byte-23 counter +1/s)
TCP 4646       : the 7-step init once, then idle (optional status polls)
```

See also: [PROTOCOL.md](PROTOCOL.md) (frame formats), [SENSORS.md](SENSORS.md) (optical-flow timing
origin), and `drone_protocol/ProtocolDesc.json` (`PT-GPS-SYMA`, the authoritative timing source).
