# Docs Index — table of contents for every project `.md` file

_Updated 2026-12-23 (originally generated 2026-07-11). Covers this project's own docs only — excludes vendored tool docs
(`openocd`, `zig`, `jaylink`, `hidapi` READMEs, etc.) which aren't project documentation._

---

## Root level

| File | Summary |
|---|---|
| [README.md](README.md) | Main entry point — architecture overview, board/chip access (SWD pads, silkscreen), current state of the RC-free bypass. |
| [ATTENTION.md](ATTENTION.md) | Living checklist of doc drift, unverified claims, and loose ends across both projects (HS175D + AC797); the "don't let it rot" list. |
| [Bench_Plan_2026-06-28.md](Bench_Plan_2026-06-28.md) | Historical bench-day plan (chip IDs, pin maps, objectives) — kept for structure, with inline corrections for later findings (RV1109 not RV1126, CBT6 not C8T6, etc.). |
| [DRONE_ARCHITECTURE.md](DRONE_ARCHITECTURE.md) | Semantic map of the whole quadcopter's hardware/architecture — chips, how they talk, confidence-tagged (✅/🔶/❓). |
| [PLAN_TOMORROW.md](PLAN_TOMORROW.md) | Historical (2026-06-29) phase-by-phase action plan for proving RC-free motor control; superseded by later RC-link work. |
| [PROJECT_STATUS.md](PROJECT_STATUS.md) | Narrative "story so far" — companion to PLAN_TOMORROW/DRONE_ARCHITECTURE, the journey table of what's been tried and found. |
| `RESUME.md` *(removed)* | Historical session note on the SWD/SRAM "staircase" findings and `0x20000bad` — **absorbed into [`docs-hub/pages/flight-controller.html`](docs-hub/pages/flight-controller.html)** and no longer present at root. |

## docs/

| File | Summary |
|---|---|
| [docs/PROTOCOL.md](docs/PROTOCOL.md) | **Authoritative** WiFi control-protocol reference — ports, stick/settings frames, telemetry byte layouts, JSON commands, cross-app family notes. |
| [docs/COMMANDS.md](docs/COMMANDS.md) | JSON command map for TCP 4646, extracted from the HS GPS V5 app's `t3.c` enum — CMD number ↔ name ↔ PARAM shape. |
| [docs/SENSORS.md](docs/SENSORS.md) | Onboard hardware by sensor domain — cameras, optical flow, GPS/IMU/compass, WiFi/crypto/flash chips. |
| [docs/REFERENCE.md](docs/REFERENCE.md) | Complete device reference — full telemetry field catalog (`FlyReceiveInfo`/`GPSInfo`), autonomous movement frames. |
| [docs/RESEARCH.md](docs/RESEARCH.md) | Background research — OEM lineage (Holy Stone/Syma/Vison), app family, protocol heritage. |
| [docs/TIMINGS.md](docs/TIMINGS.md) | Every protocol cadence/timing in one place (keepalives, stick rate, etc.), confidence-marked per row. |
| [docs/DEVICE_ACCESS.md](docs/DEVICE_ACCESS.md) | Hands-on guide to shell access (FTP/adb), filesystem layout, and WiFi band/channel switching. |
| [docs/METHODS_PLAYBOOK.md](docs/METHODS_PLAYBOOK.md) | Index of every tap/dump/monitor/inject/sniff technique used across the project, with a "pick-a-technique" matrix. |
| [docs/WRITEUP.md](docs/WRITEUP.md) | **Unredacted**, portfolio-ready writeup of the full RC-link bypass (exact bind/control addresses, hop tables, frames, checksum formula). |
| [docs/OUTREACH.md](docs/OUTREACH.md) | Companion outreach kit — who to send the writeup to and how, bypassing HR/recruiters (keeps optional public-safe outreach framing separate from the unredacted repo docs). |
| [docs/STATUS_2026-07-07.md](docs/STATUS_2026-07-07.md) | Dated correlation review of one capture session — cross-checks pcaps against the docs, flags what's newly confirmed/corrected/open. |
| [docs/RC_LINK_SNIFF.md](docs/RC_LINK_SNIFF.md) | Deep-dive RF/SPI sniffing log for the RC's 2.4GHz link — BK2425 decode, hop table, GPS-lock arm lever, EEPROM plans. |
| [docs/SWD_REREAD_PROCEDURE.md](docs/SWD_REREAD_PROCEDURE.md) | Controlled procedure + results testing whether the MM32 flash read-lock is real silicon or a measurement artifact. |

## drone_protocol/

| File | Summary |
|---|---|
| [drone_protocol/PROTOCOL.md](drone_protocol/PROTOCOL.md) | Short pointer/workbench note — redirects to `docs/PROTOCOL.md` for the real protocol reference; this one only covers the binary RE artifacts in that folder. |

## docs-hub/ & tools/npu_api_bridge/

| File | Summary |
|---|---|
| [docs-hub/index.html](docs-hub/index.html) | Interactive HTML documentation hub — sidebar navigation over fast-lookup summary pages. |
| [docs-hub/pages/npu.html](docs-hub/pages/npu.html) | Full RV1109 NPU reconstruction guide (`galcore_puma.ko`, OpenVX mini, `rknn_server`, `yolov5s`, OOM fixes, RTSP reconnect). |
| [docs-hub/pages/ai-bridge.html](docs-hub/pages/ai-bridge.html) | Summary of the RAM-only RV1109 → Gemini visual-servoing bridge (benchmarks, fail-safes, live controls). |
| [tools/npu_api_bridge/README.md](tools/npu_api_bridge/README.md) | Full guide for `npu_api_sidecar.c` (Zig musl), `build_sidecar.ps1`, `deploy_sidecar.sh`, `ai_relay.py`, `rtsp_feeder.py`, and `test_e2e.py`. |

## aircard_dump/ *(historical — bench unit currently bricked)*

| File | Summary |
|---|---|
| [aircard_dump/README.md](aircard_dump/README.md) | Standalone walkthrough of rooting/dumping the NETGEAR AirCard 797S hotspot (unit currently bricked/out of service after firmware modification; excluded from active HS175D networking). |

## archive/

| File | Summary |
|---|---|
| [archive/README.md](archive/README.md) | Index of decluttered/archived inputs (old APKs, jadx tool distro, duplicate scripts) — nothing deleted, just moved out of the active area. |
