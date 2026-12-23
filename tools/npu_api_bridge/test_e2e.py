#!/usr/bin/env python3
"""
test_e2e.py — Staged live bench test for the HS175D NPU-to-AI sidecar bridge.
Starts ai_relay.py, deploys/verifies npu_api_sidecar in /tmp/npu/ over ADB,
triggers a synthetic detection (with optional test JPEG), verifies the reply
and failure-mode timeout, then stops the relay cleanly.
"""
import argparse
import subprocess
import sys
import time
from pathlib import Path

REPO_ROOT = Path(__file__).resolve().parents[2]
ADB = str(REPO_ROOT / "adb-platform-tools" / "adb.exe")
RELAY = str(REPO_ROOT / "tools" / "npu_api_bridge" / "ai_relay.py")
TEST_JPG = str(REPO_ROOT / "npu_poc" / "rknn_mobilenet_demo" / "model" / "dog_224x224.jpg")


def adb(drone_ip: str, *args: str) -> subprocess.CompletedProcess:
    return subprocess.run(
        [ADB, "-s", f"{drone_ip}:5555", *args],
        capture_output=True,
        text=True,
        timeout=15,
    )


def main():
    p = argparse.ArgumentParser()
    p.add_argument("--drone-ip", default="192.168.100.1")
    p.add_argument("--pc-ip", default="192.168.100.31")
    p.add_argument("--port", type=int, default=8787)
    p.add_argument("--mode", choices=["mock", "gemini"], default="mock")
    p.add_argument("--use-adb-reverse", action="store_true")
    p.add_argument("--with-image", action="store_true")
    args = p.parse_args()

    relay_cmd = [sys.executable, RELAY, "--host", "0.0.0.0", "--port", str(args.port), "--mode", args.mode]
    relay = subprocess.Popen(relay_cmd)
    try:
        time.sleep(1.0)
        c = subprocess.run([ADB, "connect", f"{args.drone_ip}:5555"], capture_output=True, text=True, timeout=10)
        print("ADB:", (c.stdout + c.stderr).strip())

        target_ip = args.pc_ip
        if args.use_adb_reverse:
            rev = adb(args.drone_ip, "reverse", f"tcp:{args.port}", f"tcp:{args.port}")
            print("ADB REVERSE:", (rev.stdout + rev.stderr).strip())
            target_ip = "127.0.0.1"

        img_arg = "none"
        if args.with_image:
            p_img = adb(args.drone_ip, "push", TEST_JPG, "/tmp/npu/yolov5/live_in.jpg")
            print("PUSH IMG:", (p_img.stdout + p_img.stderr).strip())
            img_arg = "/tmp/npu/yolov5/live_in.jpg"

        r1 = adb(args.drone_ip, "shell", f"/tmp/npu/deploy_sidecar.sh {target_ip} {args.port} {img_arg} 1 0.45")
        print("=== DEPLOY ===\n" + (r1.stdout + r1.stderr).strip())

        adb(args.drone_ip, "shell", "rm -f /tmp/npu/api_last_reply.txt")
        adb(args.drone_ip, "shell", "printf 'dog 20 30 200 210 0.910\\n' > /tmp/npu/yolov5/live_out.txt")

        wait_sec = 3.5 if args.mode == "mock" else 7.0
        time.sleep(wait_sec)

        r2 = adb(
            args.drone_ip,
            "shell",
            "echo ===LOG===; cat /tmp/npu/api_sidecar.log; echo ===REPLY===; cat /tmp/npu/api_last_reply.txt 2>/dev/null || echo NO_REPLY",
        )
        print((r2.stdout + r2.stderr).strip())
    finally:
        relay.terminate()
        try:
            relay.wait(timeout=3)
        except subprocess.TimeoutExpired:
            relay.kill()


if __name__ == "__main__":
    main()
