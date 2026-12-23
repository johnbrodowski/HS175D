# RV1109 → Gemini AI Vision & Visual-Servoing Bridge (`tools/npu_api_bridge/`)

A lightweight, **RAM-only** pipeline connecting the HS175D's RV1109 camera/Linux side to Google's **Gemini API** through a local PC HTTP-to-HTTPS relay and live web dashboard (`http://127.0.0.1:8787/`). Designed so it **cannot brick the drone**, works **with or without the onboard NPU (`yolov5s`)**, and keeps TLS, CA certificates, and API keys completely off the drone.

---

## 1. Zero-Brick Safety & Isolation

| Layer | Guardrail |
|---|---|
| **Storage / Flash** | Deployed strictly to `/tmp/npu/` (RAM tmpfs). `mtd0`–`mtd4` (RO) and `mtd5` (`/netPrivate`) are **never modified**. A battery pull restores a 100% stock boot. |
| **Wi-Fi (`ap0` / `hostapd`)** | Stock AP (`192.168.100.1`) is untouched. The PC joins the drone AP and hosts the relay (`192.168.100.x:8787`). |
| **OOM Priority Ladder** | `img_trans_app` locked at `oom_score_adj = -1000` (protected flight/RTSP bridge). `npu_api_sidecar` set to **`nice -n 19`** + **`oom_score_adj = +1000`** (sacrificed first under memory pressure). |
| **Flight Controller** | Sidecar never opens `/dev/ttyS1`, SWD, or UDP `19798`/`23333`. |
| **Hang / Flood Guards** | Hard 3 s connect / 8 s IO socket timeouts, configurable cooldown, capped buffers, atomic reply overwrite (`/tmp/npu/api_last_reply.txt`), drops frames if relay is offline. |
| **Credentials** | `GEMINI_API_KEY` lives **only** in the host PC environment — never pushed to the open-`adb` / open-FTP drone. |

---

## 2. Components

| File | Role |
|---|---|
| [`npu_api_sidecar.c`](npu_api_sidecar.c) | Static Cortex-A7 musl ARM binary (~118 KB, compiled with local Zig 0.13.0). Watches either `/tmp/npu/yolov5/live_out.txt` (NPU mode) or `live_in.jpg` (NPU-free mode) by `mtime`. Re-encodes JPEG quality (`5–95%`) and scales resolution (`20–100%`) **on-device** via `npu_poc/3rdparty/stb_image*.h`, dynamically updated by `next_quality` / `next_scale` in relay replies. |
| [`build_sidecar.ps1`](build_sidecar.ps1) | Cross-compiles `npu_api_sidecar.c` using `tools\zig\zig.exe cc -target arm-linux-musleabihf -mcpu=cortex_a7 -static -O2 -s -lm` (with repo-local `.zig-global-cache` / `.zig-local-cache`). Optional `-Push` pushes binary + launcher to `/tmp/npu/` via `adb-platform-tools\adb.exe`. |
| [`deploy_sidecar.sh`](deploy_sidecar.sh) | On-device RAM-only launcher. Enforces `img_trans_app` at `-1000`, stops any prior sidecar cleanly via `pidof`, starts `nice -n 19` detached (`nohup ... & sleep 1`), sets sidecar `oom_score_adj = +1000`, prints `free -m`. |
| [`ai_relay.py`](ai_relay.py) | Zero-dependency Python 3.12 HTTP-to-HTTPS Gemini relay + live dashboard at `http://127.0.0.1:8787/`. Serves a smooth 10 FPS `/video.mjpg` stream decoupled from an async transparent `<canvas>` overlay (auto-clears on pause, target change, `found=false`, or 4 s TTL). Supports **`track`** mode (single-target visual servoing with ±15% center reticle, green box when centered, amber box + directional arrow when off-center, live target input + presets) and **`describe`** mode. Uses persistent TLS keep-alive (`http.client.HTTPSConnection`), `thinkingLevel: "minimal"`, and `MEDIA_RESOLUTION_LOW`. |
| [`rtsp_feeder.py`](rtsp_feeder.py) | Headless `libmpv-2.dll` RTSP client reusing the low-latency profile from `MpvClient.cs` (`profile=low-latency`, `rtsp-transport=tcp`, `untimed=yes`, `video-sync=desync`, `vd-lavc-o=flags=low_delay`), the **58 s proactive reconnect** + 4 s stall backup + `drop-buffers` (>0.5 s) watchdog from `VideoPanel.cs`, and the **10 Hz UDP `23333` keepalive** from `Forms/Form1.cs` to prevent idle power-off. Streams live frames to `/video.mjpg` at 10 FPS while a background thread pushes frames to `/tmp/npu/yolov5/live_in.jpg` over ADB so uploads never freeze preview video. |
| [`test_e2e.py`](test_e2e.py) | Staged mock/live verification harness for testing deployment and replies without needing live RTSP video. |

---

## 3. NPU Mode vs. NPU-Free Mode

- **NPU mode** (`watch=/tmp/npu/yolov5/live_out.txt`, `min_conf=0.45`): `rknn_yolov5_loop` (`yolov5s`) filters locally on the RV1109 NPU (~54–68 MB RAM free); sidecar calls Gemini only when a matching COCO object appears.
- **NPU-free mode** (`watch=/tmp/npu/yolov5/live_in.jpg`, `min_conf=-1`): skips `galcore_puma.ko`, `rknn_server`, and the 20–28 s model load completely (**~149–165 MB RAM free**) and uses Gemini directly for open-ended vision or single-target visual servoing.

---

## 4. Measured Pitfalls & Decisions (What Didn't Work → Fix)

1. **`arm-linux-gnueabihf.2.28` dynamic binary segfaulted** on the drone's `/lib/ld-2.28.so` at startup. **Fix:** compile static Cortex-A7 musl (`arm-linux-musleabihf -mcpu=cortex_a7 -static -lm`).
2. **`ps | grep npu_api_sidecar` self-matched the parent `sh -c` command** in `deploy_sidecar.sh` and killed the launch shell mid-command. **Fix:** switch to `pidof npu_api_sidecar` / `pidof img_trans_app`.
3. **Synchronous ADB push froze video preview.** **Fix:** decouple capture into a 10 FPS `/video.mjpg` stream + background ADB pusher thread + async `<canvas>` overlay.
4. **JPEG quality alone barely moved Gemini cloud latency.** Unlike small local VLMs, Gemini tokenizes mainly by pixel dimensions (`1280×720`) rather than compressed byte size. **Fix:** added on-device pixel downscaling (`stb_image_resize.h`, default `50%` = `640×360`) alongside `MEDIA_RESOLUTION_LOW`, `thinkingLevel: "minimal"`, and persistent TLS keep-alive.
5. **`gemini-2.5-flash` / `gemini-2.5-flash-lite` returned HTTP 404** for new keys; switched default to `gemini-flash-lite-latest`.
6. **Stale green centered box lingered** after target disappeared or switched. **Fix:** clear immediately on pause/target switch/`found=false` plus a 4 s auto-clear TTL.

---

## 5. Benchmarks & Live Drone Results (2026-12-23)

Warm TLS keep-alive + `thinkingLevel: "minimal"` + `MEDIA_RESOLUTION_LOW`:

| Model | Latency | Notes |
|---|---|---|
| `gemini-flash-lite-latest` | **641 ms** | Fastest overall (default) |
| `gemini-3.1-flash-lite` | **671 ms** | Nearly tied |
| `gemini-robotics-er-2-preview` | **687 ms** | Robotics spatial grounding |
| `gemini-3.5-flash-lite` | **717 ms** | Reliable boxes |
| `gemini-helium` | `1718 ms` | Too slow for live servoing |
| `gemini-2.5-flash` / `-lite` | HTTP 404 | Deprecated for new keys |

- **Live camera compression (`1280×720` → `640×360`, `Q=45%`):** `129 KB → 21.8 KB` (**~83% smaller**), live round-trip **`938 ms`**.
- **Live visual servoing verified** (`OK — hand is in the middle!`, `MOVE UP-LEFT`, `MOVE LEFT`) with `img_trans_app` untouched at `-1000` and `149–165 MB` RAM free.

---

## 6. Quickstart

```powershell
# 1. Build & push RAM-only sidecar (requires drone AP 192.168.100.1 connected)
powershell -ExecutionPolicy Bypass -File tools\npu_api_bridge\build_sidecar.ps1 -Push -DroneIp 192.168.100.1

# 2. Terminal 1 — Start Gemini relay + dashboard (uses GEMINI_API_KEY env var)
python tools\npu_api_bridge\ai_relay.py --host 0.0.0.0 --port 8787 --mode gemini --task track --target hand --model gemini-flash-lite-latest --quality 45 --scale 50

# 3. Terminal 2 — Start decoupled 10 FPS RTSP feeder + 10 Hz UDP 23333 keepalive
python tools\npu_api_bridge\rtsp_feeder.py --fps 10 --interval 2.0

# 4. Open http://127.0.0.1:8787/
```

> Note: the drone's `OnDemandRTSPServer` only supports **one RTSP client** — close the C# desktop app's video stream before running `rtsp_feeder.py`. Also note the **AirCard 797S** hotspot is currently bricked/out of service and not part of this setup.
