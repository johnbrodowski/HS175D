#!/usr/bin/env python3
"""
rtsp_feeder.py — Headless low-latency RTSP frame feeder + UDP 23333 keepalive
for the HS175D drone.

Reuses the repo's libmpv-2.dll with the exact low-latency profile + 60s proactive
reconnect + drop-buffers latency watchdog from MpvClient.cs / VideoPanel.cs,
plus the 10 Hz UDP 23333 keepalive from Forms/Form1.cs so the drone does NOT
idle-power-off during bench testing.

Also auto-checks/deploys /tmp/npu/npu_api_sidecar (RAM-only) if not running.
"""

import argparse
import ctypes
import socket
import subprocess
import sys
import tempfile
import threading
import time
import urllib.request
from pathlib import Path

REPO_ROOT = Path(__file__).resolve().parents[2]
ADB = str(REPO_ROOT / "adb-platform-tools" / "adb.exe")
SIDECAR_BIN = str(REPO_ROOT / "tools" / "npu_api_bridge" / "npu_api_sidecar")
DEPLOY_SH = str(REPO_ROOT / "tools" / "npu_api_bridge" / "deploy_sidecar.sh")

LIBMPV_CANDIDATES = [
    REPO_ROOT / "bin/Debug/net10.0-windows/win-x64/libmpv/win-x64/libmpv-2.dll",
    REPO_ROOT / "bin/Debug/net10.0-windows10.0.19041.0/win-x64/libmpv/win-x64/libmpv-2.dll",
    REPO_ROOT / "HS175D_release/bin/Release/net10.0-windows10.0.19041.0/libmpv/win-x64/libmpv-2.dll",
    REPO_ROOT / "HS175D_release/bin/Debug/net10.0-windows10.0.19041.0/libmpv/win-x64/libmpv-2.dll",
]

SESSION_23333 = bytes.fromhex(
    "52001dad2f12da724c454044074af7608455c00000504383fe3a6a0000000000"
)


def find_libmpv() -> Path:
    for p in LIBMPV_CANDIDATES:
        if p.exists():
            return p
    raise FileNotFoundError("libmpv-2.dll not found in repo bin/ folders")


def detect_pc_ip_for_drone(drone_ip: str) -> str:
    s = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    try:
        s.connect((drone_ip, 5555))
        return s.getsockname()[0]
    finally:
        s.close()


def keepalive_23333_loop(drone_ip: str, stop_ev: threading.Event):
    """10 Hz UDP 23333 keepalive (advancing byte[23] +1/s) to prevent drone idle-off."""
    sock = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    try:
        sock.setsockopt(socket.SOL_SOCKET, socket.SO_REUSEADDR, 1)
        try:
            sock.bind(("", 23333))
        except OSError:
            pass
        pkt = bytearray(SESSION_23333)
        t0 = time.monotonic()
        while not stop_ev.is_set():
            pkt[23] = (SESSION_23333[23] + int(time.monotonic() - t0)) & 0xFF
            try:
                sock.sendto(pkt, (drone_ip, 23333))
            except OSError:
                pass
            stop_ev.wait(0.1)
    finally:
        sock.close()


class HeadlessMpv:
    def __init__(self, dll_path: Path):
        self.lib = ctypes.CDLL(str(dll_path))
        self.lib.mpv_create.restype = ctypes.c_void_p
        self.lib.mpv_initialize.argtypes = [ctypes.c_void_p]
        self.lib.mpv_initialize.restype = ctypes.c_int
        self.lib.mpv_terminate_destroy.argtypes = [ctypes.c_void_p]
        self.lib.mpv_set_option_string.argtypes = [ctypes.c_void_p, ctypes.c_char_p, ctypes.c_char_p]
        self.lib.mpv_set_option_string.restype = ctypes.c_int
        self.lib.mpv_get_property_string.argtypes = [ctypes.c_void_p, ctypes.c_char_p]
        self.lib.mpv_get_property_string.restype = ctypes.c_void_p
        self.lib.mpv_free.argtypes = [ctypes.c_void_p]
        self.lib.mpv_command.argtypes = [ctypes.c_void_p, ctypes.POINTER(ctypes.c_char_p)]
        self.lib.mpv_command.restype = ctypes.c_int

        self.ctx = self.lib.mpv_create()
        if not self.ctx:
            raise RuntimeError("mpv_create failed")

        opts = [
            ("vo", "null"),
            ("profile", "low-latency"),
            ("rtsp-transport", "tcp"),
            ("hwdec", "no"),
            ("cache", "no"),
            ("audio", "no"),
            ("untimed", "yes"),
            ("video-sync", "desync"),
            ("framedrop", "vo"),
            ("vd-lavc-threads", "1"),
            ("vd-lavc-o", "flags=low_delay"),
            ("keep-open", "yes"),
            ("terminal", "no"),
            ("osc", "no"),
            ("screenshot-format", "jpg"),
            ("screenshot-jpeg-quality", "90"),
        ]
        for k, v in opts:
            self.set_option(k, v)

        rc = self.lib.mpv_initialize(self.ctx)
        if rc < 0:
            self.close()
            raise RuntimeError(f"mpv_initialize failed (rc={rc})")

    def set_option(self, k: str, v: str):
        self.lib.mpv_set_option_string(self.ctx, k.encode("utf-8"), v.encode("utf-8"))

    def get_prop(self, k: str) -> str | None:
        ptr = self.lib.mpv_get_property_string(self.ctx, k.encode("utf-8"))
        if not ptr:
            return None
        try:
            return ctypes.string_at(ptr).decode("utf-8", errors="replace")
        finally:
            self.lib.mpv_free(ptr)

    def get_float(self, k: str) -> float | None:
        v = self.get_prop(k)
        if v is None:
            return None
        try:
            return float(v)
        except ValueError:
            return None

    def command(self, *args: str) -> int:
        arr = (ctypes.c_char_p * (len(args) + 1))()
        for i, a in enumerate(args):
            arr[i] = a.encode("utf-8")
        arr[len(args)] = None
        return self.lib.mpv_command(self.ctx, arr)

    def load(self, url: str) -> int:
        return self.command("loadfile", url)

    def drop_buffers(self):
        self.command("drop-buffers")

    def screenshot(self, path: str) -> int:
        return self.command("screenshot-to-file", path, "video")

    def close(self):
        if self.ctx:
            self.lib.mpv_terminate_destroy(self.ctx)
            self.ctx = None


def wait_stable_file(path: Path, timeout_s: float = 0.8) -> bool:
    deadline = time.monotonic() + timeout_s
    last_sz = -1
    while time.monotonic() < deadline:
        if path.exists():
            sz = path.stat().st_size
            if sz > 0 and sz == last_sz:
                return True
            last_sz = sz
        time.sleep(0.04)
    return False


def ensure_sidecar_running(drone_ip: str, relay_ip: str, relay_port: int, remote_path: str, quality: int):
    target = f"{drone_ip}:5555"
    try:
        subprocess.run([ADB, "connect", target], capture_output=True, timeout=15)
        chk = subprocess.run(
            [ADB, "-s", target, "shell", "ps | grep npu_api_sidecar | grep -v grep"],
            capture_output=True, text=True, timeout=8,
        )
        if chk.stdout.strip():
            print(f"Sidecar already running: {chk.stdout.strip()}", flush=True)
            return True
        subprocess.run([ADB, "-s", target, "shell", "mkdir -p /tmp/npu/yolov5"], capture_output=True, timeout=8)
        subprocess.run([ADB, "-s", target, "push", SIDECAR_BIN, "/tmp/npu/npu_api_sidecar"], capture_output=True, timeout=10)
        subprocess.run([ADB, "-s", target, "push", DEPLOY_SH, "/tmp/npu/deploy_sidecar.sh"], capture_output=True, timeout=10)
        r = subprocess.run(
            [
                ADB, "-s", target, "shell",
                f"chmod +x /tmp/npu/npu_api_sidecar /tmp/npu/deploy_sidecar.sh && "
                f"/tmp/npu/deploy_sidecar.sh {relay_ip} {relay_port} {remote_path} 3 -1 {quality} {remote_path}",
            ],
            capture_output=True, text=True, timeout=12,
        )
        print("Deployed sidecar:\n" + (r.stdout + r.stderr).strip(), flush=True)
        return r.returncode == 0
    except Exception as e:
        print(f"ensure_sidecar_running error: {e}", flush=True)
        return False


def adb_push_frame(drone_ip: str, local_jpg: Path, remote_path: str) -> bool:
    target = f"{drone_ip}:5555"
    try:
        r1 = subprocess.run(
            [ADB, "-s", target, "push", str(local_jpg), f"{remote_path}.tmp"],
            capture_output=True, text=True, timeout=10,
        )
        if r1.returncode != 0:
            subprocess.run([ADB, "connect", target], capture_output=True, timeout=8)
            r1 = subprocess.run(
                [ADB, "-s", target, "push", str(local_jpg), f"{remote_path}.tmp"],
                capture_output=True, text=True, timeout=10,
            )
            if r1.returncode != 0:
                return False
        r2 = subprocess.run(
            [ADB, "-s", target, "shell", f"mv {remote_path}.tmp {remote_path}"],
            capture_output=True, text=True, timeout=6,
        )
        return r2.returncode == 0
    except Exception as e:
        print(f"[{time.strftime('%H:%M:%S')}] adb_push error: {e}", flush=True)
        return False


def main():
    p = argparse.ArgumentParser(description="HS175D live RTSP -> /tmp/npu/yolov5/live_in.jpg feeder")
    p.add_argument("--drone-ip", default="192.168.100.1")
    p.add_argument("--relay-port", type=int, default=8787)
    p.add_argument("--quality", type=int, default=45)
    p.add_argument("--interval", type=float, default=2.0, help="Seconds between ADB pushes to drone for Gemini")
    p.add_argument("--fps", type=float, default=10.0, help="Live MJPEG preview FPS pushed to dashboard (default 10)")
    p.add_argument("--reconnect", type=float, default=58.0, help="Proactive RTSP reconnect interval (s)")
    p.add_argument("--remote-path", default="/tmp/npu/yolov5/live_in.jpg")
    p.add_argument("--max-frames", type=int, default=0, help="Stop after N ADB pushes (0 = run forever)")
    args = p.parse_args()

    pc_ip = detect_pc_ip_for_drone(args.drone_ip)
    print(f"PC IP for drone: {pc_ip}", flush=True)

    stop_ev = threading.Event()
    ka = threading.Thread(target=keepalive_23333_loop, args=(args.drone_ip, stop_ev), daemon=True)
    ka.start()
    print("Started 10 Hz UDP 23333 keepalive (prevents drone idle-off).", flush=True)

    ensure_sidecar_running(args.drone_ip, pc_ip, args.relay_port, args.remote_path, args.quality)

    # Background worker thread so ADB push NEVER stalls live MJPEG capture
    latest_lock = threading.Lock()
    latest_bytes = {"jpg": None, "seq": 0}
    pushed_count = {"n": 0}

    def adb_pusher_loop():
        last_pushed_seq = -1
        tmp_adb = Path(tempfile.gettempdir()) / "hs175d_adb_frame.jpg"
        while not stop_ev.is_set():
            with latest_lock:
                jpg = latest_bytes["jpg"]
                seq = latest_bytes["seq"]
            if jpg is not None and seq != last_pushed_seq:
                last_pushed_seq = seq
                tmp_adb.write_bytes(jpg)
                ok = adb_push_frame(args.drone_ip, tmp_adb, args.remote_path)
                pushed_count["n"] += 1
                print(
                    f"[{time.strftime('%H:%M:%S')}] AI-PUSH #{pushed_count['n']} "
                    f"({len(jpg)}B) {'OK' if ok else 'FAIL'}",
                    flush=True,
                )
            stop_ev.wait(args.interval)

    pusher = threading.Thread(target=adb_pusher_loop, daemon=True)
    pusher.start()

    url = f"rtsp://hy_syma:ls155633@{args.drone_ip}:19200/HYSymaH264VideoSMS"
    dll = find_libmpv()
    print(f"Loading libmpv: {dll}", flush=True)
    mpv = HeadlessMpv(dll)
    tmp_jpg = Path(tempfile.gettempdir()) / "hs175d_live_frame.jpg"
    frame_period = 1.0 / max(1.0, args.fps)
    frame_url = f"http://127.0.0.1:{args.relay_port}/frame"

    try:
        print(f"Connecting RTSP: {url}", flush=True)
        mpv.load(url)
        last_reconnect = time.monotonic()
        last_cap = 0.0
        last_pos = None
        last_pos_change = time.monotonic()

        while True:
            now = time.monotonic()

            pos = mpv.get_float("time-pos")
            stalled = False
            if pos is not None:
                if last_pos is None or abs(pos - last_pos) > 0.01:
                    last_pos = pos
                    last_pos_change = now
                elif now - last_pos_change > 4.0:
                    stalled = True

            if (now - last_reconnect > args.reconnect) or stalled:
                reason = "stalled" if stalled else "proactive refresh"
                print(f"[{time.strftime('%H:%M:%S')}] RTSP reconnect ({reason})...", flush=True)
                mpv.load(url)
                last_reconnect = now
                last_pos = None
                last_pos_change = now
                time.sleep(0.5)
                continue

            buf = mpv.get_float("demuxer-cache-duration")
            if buf is not None and buf > 0.5:
                mpv.drop_buffers()

            if pos is not None and (now - last_cap >= frame_period):
                rc = mpv.screenshot(str(tmp_jpg))
                if rc == 0 and tmp_jpg.exists():
                    try:
                        jpg = tmp_jpg.read_bytes()
                        if len(jpg) > 1000:
                            last_cap = now
                            with latest_lock:
                                latest_bytes["jpg"] = jpg
                                latest_bytes["seq"] += 1
                            try:
                                req = urllib.request.Request(frame_url, data=jpg, method="POST")
                                urllib.request.urlopen(req, timeout=0.5).read()
                            except Exception:
                                pass
                    except OSError:
                        pass
                if args.max_frames > 0 and pushed_count["n"] >= args.max_frames:
                    break

            time.sleep(0.02)
    except KeyboardInterrupt:
        print("\nStopping RTSP feeder.")
    finally:
        stop_ev.set()
        mpv.close()


if __name__ == "__main__":
    main()
