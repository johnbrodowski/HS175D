#!/bin/sh
# deploy_sidecar.sh — RAM-only launcher for npu_api_sidecar on the HS175D RV1109.
# Usage: /tmp/npu/deploy_sidecar.sh <relay_ip> [relay_port] [img_path|none] [cooldown_sec] [min_conf]

RELAY_IP="$1"
RELAY_PORT="${2:-8787}"
IMG_PATH="${3:-/tmp/npu/yolov5/live_in.jpg}"
COOLDOWN="${4:-3}"
MIN_CONF="${5:--1}"
QUALITY="${6:-45}"
WATCH_PATH="${7:-/tmp/npu/yolov5/live_out.txt}"

if [ -z "$RELAY_IP" ]; then
  echo "usage: $0 <relay_ip> [relay_port] [img_path|none] [cooldown_sec] [min_conf]"
  exit 1
fi

# 1. Verify/enforce OOM protection on img_trans_app (-1000)
IMG_PID=$(pidof img_trans_app | awk '{print $1}')
if [ -n "$IMG_PID" ]; then
  echo -1000 > "/proc/$IMG_PID/oom_score_adj" 2>/dev/null
  echo "img_trans_app pid=$IMG_PID oom_score_adj=$(cat /proc/$IMG_PID/oom_score_adj 2>/dev/null)"
else
  echo "WARN: img_trans_app not running"
fi

# 2. Stop any prior sidecar cleanly (use pidof so we never match our own shell cmdline)
OLD_PID=$(pidof npu_api_sidecar)
if [ -n "$OLD_PID" ]; then
  kill $OLD_PID 2>/dev/null
  sleep 1
fi

# 3. Launch detached at lowest CPU priority (nice -n 19) with fresh capped log
: > /tmp/npu/api_sidecar.log
nohup nice -n 19 /tmp/npu/npu_api_sidecar "$RELAY_IP" "$RELAY_PORT" \
  "$WATCH_PATH" "$IMG_PATH" /tmp/npu/api_last_reply.txt \
  "$COOLDOWN" "$MIN_CONF" "$QUALITY" > /tmp/npu/api_sidecar.log 2>&1 &
sleep 1

# 4. Verify running and mark as FIRST OOM sacrifice (+1000)
NEW_PID=$(pidof npu_api_sidecar | awk '{print $1}')
if [ -z "$NEW_PID" ]; then
  echo "ERROR: npu_api_sidecar failed to stay up"
  cat /tmp/npu/api_sidecar.log
  exit 1
fi

echo 1000 > "/proc/$NEW_PID/oom_score_adj" 2>/dev/null
echo "npu_api_sidecar pid=$NEW_PID oom_score_adj=$(cat /proc/$NEW_PID/oom_score_adj 2>/dev/null)"
cat /tmp/npu/api_sidecar.log
free -m
