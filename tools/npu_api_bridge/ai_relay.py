#!/usr/bin/env python3
"""
ai_relay.py — Local PC HTTP-to-HTTPS relay + Live Visual-Servoing Web Dashboard
for the HS175D RV1109 sidecar.

Features:
  - Smooth 10 FPS live MJPEG video (/video.mjpg) decoupled from async Gemini calls
  - Transparent overlay canvas with auto-clear when target disappears or changes
  - Live Target switcher (text input + Enter + quick presets: hand/person/face/cup/phone/dog)
  - Live JPEG Quality slider (5%..95%) synced to on-device compression via next_quality
  - Toggle to view either the smooth 10 FPS live feed OR the exact compressed JPEG sent to Gemini
"""

import argparse
import http.client
import json
import os
import re
import sys
import threading
import time
from collections import deque
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer

DASHBOARD_HTML = """<!doctype html>
<html lang="en">
<head>
<meta charset="utf-8">
<title>HS175D → Gemini Visual Servoing</title>
<style>
  :root { color-scheme: dark; --bg:#0d1117; --card:#161b22; --border:#30363d; --fg:#e6edf3; --muted:#8b949e; --accent:#58a6ff; --ok:#3fb950; --warn:#f0a830; --bad:#f85149; }
  body { margin:0; font-family: system-ui, -apple-system, sans-serif; background:var(--bg); color:var(--fg); padding:16px; }
  .top { display:flex; align-items:center; justify-content:space-between; gap:12px; margin-bottom:14px; flex-wrap:wrap; }
  h1 { margin:0; font-size:18px; }
  .pill { padding:4px 10px; border-radius:999px; font-size:12px; border:1px solid var(--border); background:var(--card); }
  .pill.ok { border-color:var(--ok); color:var(--ok); }
  .pill.paused { border-color:var(--warn); color:var(--warn); }
  .grid { display:grid; grid-template-columns: minmax(360px, 1.35fr) minmax(300px, 1fr); gap:14px; }
  @media (max-width: 900px) { .grid { grid-template-columns: 1fr; } }
  .card { background:var(--card); border:1px solid var(--border); border-radius:10px; padding:14px; }
  .card h2 { margin:0 0 10px; font-size:13px; color:var(--muted); text-transform:uppercase; letter-spacing:.05em; display:flex; justify-content:space-between; align-items:center; }
  .stage { position:relative; width:100%; background:#000; border-radius:8px; overflow:hidden; }
  .stage img { width:100%; height:auto; display:block; }
  .stage canvas { position:absolute; inset:0; width:100%; height:100%; pointer-events:none; }
  .banner { font-size:18px; font-weight:700; padding:12px 14px; border-radius:8px; border:1px solid var(--border); background:#0d1117; min-height:28px; }
  .banner.locked { border-color:var(--ok); color:var(--ok); background:rgba(63,185,80,0.12); }
  .banner.guide  { border-color:var(--warn); color:var(--warn); background:rgba(240,168,48,0.12); }
  .banner.search { border-color:var(--border); color:var(--muted); }
  .meta { font-size:12px; color:var(--muted); margin-top:8px; display:flex; gap:12px; flex-wrap:wrap; }
  input[type=text], select, textarea { background:#0d1117; color:var(--fg); border:1px solid var(--border); border-radius:6px; padding:7px 9px; font:inherit; font-size:13px; }
  textarea { width:100%; box-sizing:border-box; }
  .row { display:flex; gap:8px; margin-top:8px; align-items:center; flex-wrap:wrap; }
  button { background:var(--accent); color:#0d1117; border:none; border-radius:6px; padding:7px 14px; font-weight:600; cursor:pointer; }
  button.sec { background:#21262d; color:var(--fg); border:1px solid var(--border); padding:5px 10px; font-size:12px; }
  button.sec.active { border-color:var(--accent); color:var(--accent); }
  .hist { max-height:200px; overflow-y:auto; font-size:12px; }
  .hitem { border-top:1px solid var(--border); padding:6px 0; }
  .hitem:first-child { border-top:none; }
  .ts { color:var(--muted); margin-right:6px; }
  .thumb { margin-top:10px; display:flex; gap:10px; align-items:center; font-size:12px; color:var(--muted); }
  .thumb img { width:128px; height:72px; object-fit:cover; border-radius:6px; border:1px solid var(--border); background:#000; }
</style>
</head>
<body>
  <div class="top">
    <h1>HS175D RV1109 → Gemini Visual Servoing</h1>
    <div style="display:flex; gap:8px; align-items:center; flex-wrap:wrap;">
      <span id="statusPill" class="pill">connecting…</span>
      <span id="frameCount" class="pill">frames: 0</span>
      <button id="pauseBtn" class="sec" onclick="togglePause()">Pause</button>
    </div>
  </div>
  <div class="grid">
    <div class="card">
      <h2>
        <span>Live Camera + Async Overlay</span>
        <span>
          <button id="viewLiveBtn" class="sec active" onclick="setViewMode('live')">Smooth 10 FPS</button>
          <button id="viewAiBtn" class="sec" onclick="setViewMode('ai')">What Gemini Sees</button>
        </span>
      </h2>
      <div class="stage">
        <img id="liveImg" src="/video.mjpg" alt="Live drone camera">
        <canvas id="overlay" width="1280" height="720"></canvas>
      </div>
    </div>
    <div style="display:flex; flex-direction:column; gap:14px;">
      <div class="card">
        <h2>Flight Guidance / Gemini Status</h2>
        <div id="reply" class="banner search">Waiting for first live frame from drone…</div>
        <div id="meta" class="meta"></div>
        <div class="thumb">
          <img id="aiThumb" alt="Compressed frame">
          <div id="compStats">Waiting for compressed frame stats…</div>
        </div>
      </div>
      <div class="card">
        <h2>Search Target &amp; Controls</h2>
        <div class="row">
          <label style="font-size:12px; color:var(--muted);">Mode:</label>
          <select id="taskMode" onchange="saveControls()">
            <option value="track">Target Centering (Box + Arrow)</option>
            <option value="describe">Describe Scene</option>
          </select>
          <label style="font-size:12px; color:var(--muted);">Model:</label>
          <select id="modelBox" onchange="saveControls()">
            <option value="gemini-flash-lite-latest">gemini-flash-lite-latest (fastest ~640ms)</option>
            <option value="gemini-3.1-flash-lite">gemini-3.1-flash-lite (~670ms)</option>
            <option value="gemini-robotics-er-2-preview">gemini-robotics-er-2-preview (~690ms)</option>
            <option value="gemini-3.5-flash-lite">gemini-3.5-flash-lite (~720ms)</option>
            <option value="gemini-helium">gemini-helium</option>
          </select>
        </div>
        <div class="row">
          <label for="targetBox" style="font-size:12px; color:var(--muted);">Find object:</label>
          <input id="targetBox" type="text" value="hand" placeholder="e.g. hand, cup, phone" style="flex:1; min-width:120px;" onkeydown="if(event.key==='Enter'){saveControls();}">
          <button onclick="saveControls()">Set Target</button>
        </div>
        <div class="row" style="gap:5px;">
          <button class="sec" onclick="pickTarget('hand')">hand</button>
          <button class="sec" onclick="pickTarget('face')">face</button>
          <button class="sec" onclick="pickTarget('person')">person</button>
          <button class="sec" onclick="pickTarget('cup')">cup</button>
          <button class="sec" onclick="pickTarget('phone')">phone</button>
          <button class="sec" onclick="pickTarget('chair')">chair</button>
        </div>
        <div class="row" style="margin-top:10px;">
          <label for="qualSlider" style="font-size:12px; color:var(--muted); white-space:nowrap;">JPEG Quality:</label>
          <input id="qualSlider" type="range" min="5" max="95" step="5" value="45" style="flex:1;" oninput="document.getElementById('qualVal').textContent=this.value+'%'" onchange="saveControls()">
          <span id="qualVal" style="font-size:13px; font-weight:600; min-width:38px;">45%</span>
        </div>
        <div class="row">
          <label for="scaleBox" style="font-size:12px; color:var(--muted);">Image Scale:</label>
          <select id="scaleBox" onchange="saveControls()">
            <option value="100">100% (1280×720)</option>
            <option value="50" selected>50% (640×360 — fast)</option>
            <option value="35">35% (448×252 — faster)</option>
            <option value="25">25% (320×180 — ultra-fast)</option>
          </select>
        </div>
        <div class="row" id="promptRow" style="display:none;">
          <textarea id="promptBox" rows="2"></textarea>
        </div>
        <div class="row" style="min-height:18px;">
          <span id="saveMsg" style="font-size:12px; color:var(--ok);"></span>
        </div>
      </div>
      <div class="card">
        <h2>Recent Telemetry Log</h2>
        <div id="hist" class="hist"></div>
      </div>
    </div>
  </div>
<script>
let lastSeq = -1;
let isPaused = false;
let initialized = false;
let viewMode = 'live';
let lastOverlayAt = 0;
let lastTrack = null;

function setViewMode(m) {
  viewMode = m;
  document.getElementById('viewLiveBtn').className = 'sec' + (m === 'live' ? ' active' : '');
  document.getElementById('viewAiBtn').className = 'sec' + (m === 'ai' ? ' active' : '');
  const img = document.getElementById('liveImg');
  if (m === 'live') {
    img.src = '/video.mjpg?t=' + Date.now();
  } else {
    const t = document.getElementById('aiThumb').src;
    if (t) img.src = t;
  }
}

function drawArrow(ctx, x1, y1, x2, y2, color) {
  const headLen = Math.max(22, ctx.canvas.width * 0.032);
  const angle = Math.atan2(y2 - y1, x2 - x1);
  ctx.save();
  ctx.strokeStyle = color;
  ctx.fillStyle = color;
  ctx.lineWidth = Math.max(6, ctx.canvas.width * 0.009);
  ctx.lineCap = 'round';
  ctx.beginPath();
  ctx.moveTo(x1, y1);
  ctx.lineTo(x2, y2);
  ctx.stroke();

  ctx.beginPath();
  ctx.moveTo(x2, y2);
  ctx.lineTo(x2 - headLen * Math.cos(angle - Math.PI / 6), y2 - headLen * Math.sin(angle - Math.PI / 6));
  ctx.lineTo(x2 - headLen * Math.cos(angle + Math.PI / 6), y2 - headLen * Math.sin(angle + Math.PI / 6));
  ctx.closePath();
  ctx.fill();
  ctx.restore();
}

function drawOverlay(track) {
  const img = document.getElementById('liveImg');
  const canvas = document.getElementById('overlay');
  const W = img.naturalWidth || 1280;
  const H = img.naturalHeight || 720;
  if (canvas.width !== W || canvas.height !== H) {
    canvas.width = W;
    canvas.height = H;
  }
  const ctx = canvas.getContext('2d');
  ctx.clearRect(0, 0, W, H);

  if (!track) return;

  // Draw subtle center deadzone reticle (+-15% of frame)
  const dzW = W * 0.30, dzH = H * 0.30;
  const cx = W / 2, cy = H / 2;
  ctx.save();
  ctx.strokeStyle = (track.found && track.centered) ? 'rgba(63,185,80,0.85)' : 'rgba(255,255,255,0.42)';
  ctx.lineWidth = Math.max(2, W / 420);
  ctx.setLineDash([8, 6]);
  ctx.strokeRect(cx - dzW / 2, cy - dzH / 2, dzW, dzH);
  ctx.setLineDash([]);
  ctx.beginPath();
  ctx.moveTo(cx - 14, cy); ctx.lineTo(cx + 14, cy);
  ctx.moveTo(cx, cy - 14); ctx.lineTo(cx, cy + 14);
  ctx.stroke();
  ctx.restore();

  if (track.found && track.box && track.box.length === 4) {
    const [ymin, xmin, ymax, xmax] = track.box;
    const bx1 = (xmin / 1000) * W;
    const by1 = (ymin / 1000) * H;
    const bx2 = (xmax / 1000) * W;
    const by2 = (ymax / 1000) * H;
    const bcx = (bx1 + bx2) / 2;
    const bcy = (by1 + by2) / 2;

    const color = track.centered ? '#3fb950' : '#f0a830';
    ctx.save();
    ctx.strokeStyle = color;
    ctx.lineWidth = Math.max(4, W / 220);
    ctx.strokeRect(bx1, by1, bx2 - bx1, by2 - by1);
    if (track.centered) {
      ctx.fillStyle = 'rgba(63,185,80,0.18)';
      ctx.fillRect(bx1, by1, bx2 - bx1, by2 - by1);
    }

    const label = track.centered
      ? `${track.target.toUpperCase()} — CENTERED`
      : `${track.target.toUpperCase()} — ${track.command}`;
    ctx.font = 'bold ' + Math.max(16, Math.round(W / 38)) + 'px sans-serif';
    const tw = ctx.measureText(label).width + 16;
    const th = Math.max(26, Math.round(W / 28));
    const ly = Math.max(0, by1 - th - 4);
    ctx.fillStyle = 'rgba(0,0,0,0.78)';
    ctx.fillRect(bx1, ly, tw, th);
    ctx.fillStyle = color;
    ctx.fillText(label, bx1 + 8, ly + th - 7);
    ctx.restore();

    if (!track.centered) {
      const dx = bcx - cx;
      const dy = bcy - cy;
      const dist = Math.hypot(dx, dy);
      const len = Math.min(dist * 0.85, Math.min(W, H) * 0.28);
      if (dist > 1) {
        drawArrow(ctx, cx, cy, cx + (dx / dist) * len, cy + (dy / dist) * len, '#f0a830');
      }
    }
  }
}

// Auto-clear stale box/arrow if no fresh detection arrives within 4 seconds
setInterval(() => {
  if (lastTrack && lastTrack.found && (Date.now() - lastOverlayAt > 4000)) {
    lastTrack = { ...lastTrack, found: false, centered: false, box: null };
    drawOverlay(lastTrack);
  }
}, 500);

async function poll() {
  try {
    const r = await fetch('/state');
    const s = await r.json();
    isPaused = s.paused;
    const pill = document.getElementById('statusPill');
    pill.textContent = s.paused
      ? 'PAUSED'
      : (s.task_mode === 'track' ? `TRACK: "${s.target}" · ${s.model}` : `DESCRIBE · ${s.model}`);
    pill.className = 'pill ' + (s.paused ? 'paused' : 'ok');
    document.getElementById('pauseBtn').textContent = s.paused ? 'Resume' : 'Pause';
    document.getElementById('frameCount').textContent = 'frames: ' + s.seq;
    if (!initialized) {
      document.getElementById('taskMode').value = s.task_mode || 'track';
      document.getElementById('modelBox').value = s.model || 'gemini-flash-lite-latest';
      document.getElementById('targetBox').value = s.target || 'hand';
      document.getElementById('promptBox').value = s.prompt || '';
      document.getElementById('qualSlider').value = s.jpeg_quality || 45;
      document.getElementById('qualVal').textContent = (s.jpeg_quality || 45) + '%';
      document.getElementById('scaleBox').value = String(s.scale_pct || 50);
      document.getElementById('promptRow').style.display = s.task_mode === 'describe' ? 'flex' : 'none';
      initialized = true;
    }
    if (s.seq !== lastSeq && s.latest) {
      lastSeq = s.seq;
      const L = s.latest;
      lastTrack = L.track;
      lastOverlayAt = Date.now();
      drawOverlay(L.track);

      if (L.image_jpeg_b64) {
        const dataUri = 'data:image/jpeg;base64,' + L.image_jpeg_b64;
        document.getElementById('aiThumb').src = dataUri;
        if (viewMode === 'ai') {
          document.getElementById('liveImg').src = dataUri;
        }
      }

      const rep = document.getElementById('reply');
      rep.textContent = L.reply || L.error || '(empty)';
      if (L.track) {
        rep.className = 'banner ' + (L.track.centered ? 'locked' : (L.track.found ? 'guide' : 'search'));
      } else {
        rep.className = 'banner search';
      }
      const pct = L.orig_bytes > 0 ? Math.round((1 - (L.sent_bytes / L.orig_bytes)) * 100) : 0;
      document.getElementById('meta').textContent =
        `Time: ${L.time} · Gemini Latency: ${L.latency_ms} ms`;
      document.getElementById('compStats').innerHTML = L.orig_bytes > 0
        ? `<b>On-device JPEG Q=${L.jpeg_quality}%</b> (${L.img_w}×${L.img_h})<br>${(L.orig_bytes/1024).toFixed(1)} KB → <b>${(L.sent_bytes/1024).toFixed(1)} KB</b> (saved ${pct}%)`
        : 'No JPEG stats';
      document.getElementById('hist').innerHTML = (s.history || []).map(h =>
        `<div class="hitem"><span class="ts">[${h.time}]</span><b>Q=${h.quality}%</b> (${h.latency_ms}ms): ${h.reply}</div>`
      ).join('');
    }
  } catch (e) {}
}

async function togglePause() {
  const next = !isPaused;
  if (next) {
    lastTrack = null;
    drawOverlay(null);
  }
  await fetch('/control', {method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify({paused: next})});
  poll();
}

function pickTarget(name) {
  document.getElementById('taskMode').value = 'track';
  document.getElementById('targetBox').value = name;
  saveControls();
}

async function saveControls() {
  const task_mode = document.getElementById('taskMode').value;
  const model = document.getElementById('modelBox').value;
  const target = document.getElementById('targetBox').value.trim() || 'hand';
  const prompt = document.getElementById('promptBox').value.trim();
  const jpeg_quality = parseInt(document.getElementById('qualSlider').value, 10);
  const scale_pct = parseInt(document.getElementById('scaleBox').value, 10);
  document.getElementById('promptRow').style.display = task_mode === 'describe' ? 'flex' : 'none';
  lastTrack = task_mode === 'track' ? { target, found: false, centered: false, box: null } : null;
  drawOverlay(lastTrack);
  await fetch('/control', {method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify({task_mode, model, target, prompt, jpeg_quality, scale_pct})});
  document.getElementById('saveMsg').textContent = `Active: ${model}, target="${target}", scale=${scale_pct}%, Q=${jpeg_quality}%`;
  setTimeout(() => document.getElementById('saveMsg').textContent = '', 2500);
  poll();
}

poll();
setInterval(poll, 500);
</script>
</body>
</html>
"""


def compute_guidance(target: str, found: bool, box: list | None, deadzone: float = 0.15) -> dict:
    if not found or not box or len(box) != 4:
        return {
            "target": target,
            "found": False,
            "centered": False,
            "command": "SEARCHING",
            "box": None,
            "reply": f"Searching for {target}…",
        }
    ymin, xmin, ymax, xmax = [max(0, min(1000, int(v))) for v in box]
    cx = (xmin + xmax) / 2000.0
    cy = (ymin + ymax) / 2000.0
    dx = cx - 0.5
    dy = cy - 0.5

    dirs = []
    if dy < -deadzone:
        dirs.append("UP")
    elif dy > deadzone:
        dirs.append("DOWN")
    if dx < -deadzone:
        dirs.append("LEFT")
    elif dx > deadzone:
        dirs.append("RIGHT")

    if not dirs:
        return {
            "target": target,
            "found": True,
            "centered": True,
            "command": "CENTERED",
            "box": [ymin, xmin, ymax, xmax],
            "dx": round(dx, 3),
            "dy": round(dy, 3),
            "reply": f"OK — {target} is in the middle!",
        }

    cmd = "MOVE " + "-".join(dirs)
    return {
        "target": target,
        "found": True,
        "centered": False,
        "command": cmd,
        "box": [ymin, xmin, ymax, xmax],
        "dx": round(dx, 3),
        "dy": round(dy, 3),
        "reply": f"{target.capitalize()} not in middle → {cmd}",
    }


_gemini_lock = threading.Lock()
_gemini_conn: http.client.HTTPSConnection | None = None


def gemini_post(api_key: str, model: str, payload: dict) -> dict:
    """Persistent TLS keep-alive POST to Gemini (avoids ~200ms handshake per frame)."""
    global _gemini_conn
    path = f"/v1beta/models/{model}:generateContent?key={api_key}"
    body = json.dumps(payload).encode("utf-8")
    headers = {"Content-Type": "application/json", "Connection": "keep-alive"}
    with _gemini_lock:
        for attempt in range(2):
            try:
                if _gemini_conn is None:
                    _gemini_conn = http.client.HTTPSConnection("generativelanguage.googleapis.com", timeout=15)
                _gemini_conn.request("POST", path, body=body, headers=headers)
                resp = _gemini_conn.getresponse()
                raw = resp.read().decode("utf-8", errors="replace")
                if resp.status != 200:
                    raise RuntimeError(f"http {resp.status}: {raw[:240]}")
                return json.loads(raw)
            except Exception:
                if _gemini_conn is not None:
                    try:
                        _gemini_conn.close()
                    except Exception:
                        pass
                    _gemini_conn = None
                if attempt == 1:
                    raise
    raise RuntimeError("unreachable")


def call_gemini_track(api_key: str, model: str, target: str, image_b64: str | None) -> dict:
    if not image_b64:
        g = compute_guidance(target, False, None)
        return {"ok": True, "provider": "gemini", "model": model, "reply": g["reply"], "track": g}

    prompt = (
        f"Locate the single most prominent '{target}' in this image. "
        "Return ONLY valid JSON: "
        '{"found": true/false, "box_2d": [ymin, xmin, ymax, xmax]} '
        "(integers 0..1000). If not clearly visible, set found=false and box_2d=null."
    )
    payload = {
        "contents": [{
            "parts": [
                {"text": prompt},
                {"inline_data": {"mime_type": "image/jpeg", "data": image_b64}},
            ]
        }],
        "generationConfig": {
            "responseMimeType": "application/json",
            "maxOutputTokens": 60,
            "temperature": 0.0,
            "thinkingConfig": {"thinkingLevel": "minimal"},
            "mediaResolution": "MEDIA_RESOLUTION_LOW",
        },
    }
    raw = gemini_post(api_key, model, payload)

    text = ""
    cands = raw.get("candidates") or []
    if cands:
        text = "".join(p.get("text", "") for p in cands[0].get("content", {}).get("parts", [])).strip()

    found = False
    box = None
    try:
        clean = re.sub(r"^```(?:json)?|```$", "", text, flags=re.MULTILINE).strip()
        parsed = json.loads(clean)
        found = bool(parsed.get("found"))
        b = parsed.get("box_2d") or parsed.get("box")
        if isinstance(b, list) and len(b) == 1 and isinstance(b[0], list):
            b = b[0]
        if isinstance(b, list) and len(b) == 4:
            box = b
    except Exception:
        pass

    g = compute_guidance(target, found, box)
    return {"ok": True, "provider": "gemini", "model": model, "reply": g["reply"], "track": g}


def call_gemini_describe(api_key: str, model: str, detections: list, image_b64: str | None, prompt_prefix: str) -> dict:
    summary = ", ".join(
        f"{d.get('label', '?')} ({d.get('conf', 0):.2f} at {d.get('box', [])})"
        for d in detections
    ) if detections else "none"
    parts = [{"text": f"{prompt_prefix}\nOnboard detections: {summary}"}]
    if image_b64:
        parts.append({"inline_data": {"mime_type": "image/jpeg", "data": image_b64}})

    payload = {
        "contents": [{"parts": parts}],
        "generationConfig": {
            "maxOutputTokens": 100,
            "temperature": 0.2,
            "thinkingConfig": {"thinkingLevel": "minimal"},
            "mediaResolution": "MEDIA_RESOLUTION_LOW",
        },
    }
    raw = gemini_post(api_key, model, payload)
    candidates = raw.get("candidates") or []
    text = ""
    if candidates:
        cparts = candidates[0].get("content", {}).get("parts", [])
        text = "".join(p.get("text", "") for p in cparts).strip()
    return {"ok": True, "provider": "gemini", "model": model, "reply": text, "track": None}


def make_handler(mode: str, model: str, initial_task: str, initial_target: str, initial_prompt: str, initial_quality: int, initial_scale: int):
    api_key = os.environ.get("GEMINI_API_KEY", "")
    lock = threading.Lock()
    frame_cond = threading.Condition()
    live_frame = {"bytes": None, "seq": 0}
    state = {
        "mode": mode,
        "model": model,
        "task_mode": initial_task,
        "target": initial_target,
        "paused": False,
        "prompt": initial_prompt,
        "jpeg_quality": initial_quality,
        "scale_pct": initial_scale,
        "seq": 0,
        "latest": None,
        "history": deque(maxlen=20),
    }

    class RelayHandler(BaseHTTPRequestHandler):
        def log_message(self, fmt, *args):
            if args and (
                "GET /state" in str(args[0])
                or "GET / " in str(args[0])
                or "GET /video.mjpg" in str(args[0])
                or "POST /frame" in str(args[0])
                or "favicon" in str(args[0])
            ):
                return
            ts = time.strftime("%H:%M:%S")
            print(f"[{ts}] {self.client_address[0]} {fmt % args}", flush=True)

        def _send_json(self, code: int, obj: dict):
            body = json.dumps(obj).encode("utf-8")
            self.send_response(code)
            self.send_header("Content-Type", "application/json")
            self.send_header("Content-Length", str(len(body)))
            self.end_headers()
            self.wfile.write(body)

        def _send_html(self, html: str):
            body = html.encode("utf-8")
            self.send_response(200)
            self.send_header("Content-Type", "text/html; charset=utf-8")
            self.send_header("Content-Length", str(len(body)))
            self.end_headers()
            self.wfile.write(body)

        def do_GET(self):
            if self.path == "/" or self.path == "/index.html":
                self._send_html(DASHBOARD_HTML)
                return
            if self.path.startswith("/video.mjpg"):
                self.send_response(200)
                self.send_header("Content-Type", "multipart/x-mixed-replace; boundary=frame")
                self.send_header("Cache-Control", "no-cache, private")
                self.end_headers()
                last_seq = -1
                try:
                    while True:
                        with frame_cond:
                            frame_cond.wait_for(lambda: live_frame["seq"] != last_seq, timeout=2.0)
                            if live_frame["bytes"] is None or live_frame["seq"] == last_seq:
                                continue
                            jpg = live_frame["bytes"]
                            last_seq = live_frame["seq"]
                        part = (
                            b"--frame\r\n"
                            b"Content-Type: image/jpeg\r\n"
                            + f"Content-Length: {len(jpg)}\r\n\r\n".encode("ascii")
                            + jpg
                            + b"\r\n"
                        )
                        self.wfile.write(part)
                        self.wfile.flush()
                except (BrokenPipeError, ConnectionResetError, OSError):
                    return
            if self.path == "/state":
                with lock:
                    snap = {
                        "mode": state["mode"],
                        "model": state["model"],
                        "task_mode": state["task_mode"],
                        "target": state["target"],
                        "paused": state["paused"],
                        "prompt": state["prompt"],
                        "jpeg_quality": state["jpeg_quality"],
                        "scale_pct": state["scale_pct"],
                        "seq": state["seq"],
                        "latest": state["latest"],
                        "history": list(state["history"]),
                    }
                self._send_json(200, snap)
                return
            if self.path == "/health":
                self._send_json(200, {
                    "ok": True,
                    "mode": mode,
                    "task_mode": state["task_mode"],
                    "target": state["target"],
                    "model": model,
                    "gemini_key_present": bool(api_key),
                })
                return
            self._send_json(404, {"ok": False, "error": "not found"})

        def do_POST(self):
            if self.path == "/frame":
                try:
                    length = int(self.headers.get("Content-Length", "0"))
                    if 0 < length <= 1024 * 1024:
                        jpg = self.rfile.read(length)
                        with frame_cond:
                            live_frame["bytes"] = jpg
                            live_frame["seq"] += 1
                            frame_cond.notify_all()
                        self.send_response(204)
                        self.end_headers()
                        return
                except Exception:
                    pass
                self.send_response(400)
                self.end_headers()
                return

            if self.path == "/control":
                try:
                    length = int(self.headers.get("Content-Length", "0"))
                    req_obj = json.loads(self.rfile.read(length).decode("utf-8"))
                    with lock:
                        if "paused" in req_obj:
                            state["paused"] = bool(req_obj["paused"])
                        if "task_mode" in req_obj and req_obj["task_mode"] in ("track", "describe"):
                            state["task_mode"] = req_obj["task_mode"]
                        if "model" in req_obj and isinstance(req_obj["model"], str) and req_obj["model"].strip():
                            state["model"] = req_obj["model"].strip()
                        if "target" in req_obj and isinstance(req_obj["target"], str) and req_obj["target"].strip():
                            state["target"] = req_obj["target"].strip()
                        if "prompt" in req_obj and isinstance(req_obj["prompt"], str) and req_obj["prompt"].strip():
                            state["prompt"] = req_obj["prompt"].strip()
                        if "jpeg_quality" in req_obj:
                            q = int(req_obj["jpeg_quality"])
                            if 5 <= q <= 100:
                                state["jpeg_quality"] = q
                        if "scale_pct" in req_obj:
                            sp = int(req_obj["scale_pct"])
                            if 20 <= sp <= 100:
                                state["scale_pct"] = sp
                    self._send_json(200, {"ok": True})
                except Exception as e:
                    self._send_json(400, {"ok": False, "error": str(e)})
                return

            if self.path != "/detect":
                self._send_json(404, {"ok": False, "error": "not found"})
                return

            t0 = time.monotonic()
            try:
                length = int(self.headers.get("Content-Length", "0"))
                if length <= 0 or length > 512 * 1024:
                    self._send_json(400, {"ok": False, "error": f"bad length {length}"})
                    return
                raw = self.rfile.read(length)
                req_obj = json.loads(raw.decode("utf-8"))
            except Exception as e:
                self._send_json(400, {"ok": False, "error": f"invalid json: {e}"})
                return

            dets = req_obj.get("detections") or []
            img_b64 = req_obj.get("image_jpeg_b64")
            ts = time.strftime("%H:%M:%S")

            with lock:
                paused = state["paused"]
                task_mode = state["task_mode"]
                cur_model = state["model"]
                cur_target = state["target"]
                cur_prompt = state["prompt"]
                cur_quality = state["jpeg_quality"]
                cur_scale = state["scale_pct"]

            if paused:
                self._send_json(200, {"ok": True, "paused": True, "next_quality": cur_quality, "next_scale": cur_scale, "reply": "PAUSED"})
                return

            orig_b = int(req_obj.get("orig_bytes", 0))
            sent_b = int(req_obj.get("sent_bytes", 0))
            in_q = int(req_obj.get("jpeg_quality", cur_quality))
            img_w = int(req_obj.get("img_w", 0))
            img_h = int(req_obj.get("img_h", 0))

            if mode == "mock":
                dt_ms = int((time.monotonic() - t0) * 1000)
                g = compute_guidance(cur_target, True, [350, 350, 650, 650]) if task_mode == "track" else None
                res = {"ok": True, "mode": "mock", "latency_ms": dt_ms, "reply": g["reply"] if g else "MOCK_OK", "track": g}
            elif not api_key:
                res = {"ok": False, "error": "GEMINI_API_KEY not set in environment", "latency_ms": 0, "track": None}
            else:
                try:
                    if task_mode == "track":
                        res = call_gemini_track(api_key, cur_model, cur_target, img_b64)
                    else:
                        res = call_gemini_describe(api_key, cur_model, dets, img_b64, cur_prompt)
                    res["latency_ms"] = int((time.monotonic() - t0) * 1000)
                    print(
                        f"[{ts}] {cur_model} {task_mode.upper()}({cur_target}) {img_w}x{img_h} Q={in_q}% {orig_b}B->{sent_b}B "
                        f"({res['latency_ms']}ms): {res['reply']}",
                        flush=True,
                    )
                except Exception as e:
                    print(f"[{ts}] GEMINI ERR: {e}", flush=True)
                    res = {"ok": False, "error": str(e), "latency_ms": int((time.monotonic() - t0) * 1000), "track": None}

            res["next_quality"] = cur_quality
            res["next_scale"] = cur_scale
            with lock:
                state["seq"] += 1
                state["latest"] = {
                    "time": ts,
                    "detections": dets,
                    "has_image": bool(img_b64),
                    "image_jpeg_b64": img_b64,
                    "orig_bytes": orig_b,
                    "sent_bytes": sent_b,
                    "jpeg_quality": in_q,
                    "img_w": img_w,
                    "img_h": img_h,
                    "reply": res.get("reply", ""),
                    "error": res.get("error", ""),
                    "latency_ms": res.get("latency_ms", 0),
                    "track": res.get("track"),
                }
                state["history"].appendleft({
                    "time": ts,
                    "quality": in_q,
                    "latency_ms": res.get("latency_ms", 0),
                    "reply": res.get("reply") or res.get("error") or "",
                })

            self._send_json(200 if res.get("ok") else 502, res)

    return RelayHandler


def main():
    p = argparse.ArgumentParser(description="HS175D NPU-to-Gemini local relay + visual-servoing dashboard")
    p.add_argument("--host", default="0.0.0.0", help="Bind address (default 0.0.0.0)")
    p.add_argument("--port", type=int, default=8787, help="Listen port (default 8787)")
    p.add_argument("--mode", choices=["mock", "gemini"], default="gemini")
    p.add_argument("--task", choices=["track", "describe"], default="track", help="Initial mode (default track)")
    p.add_argument("--target", default="hand", help="Object to track/center in track mode (default hand)")
    p.add_argument("--model", default="gemini-flash-lite-latest", help="Gemini model ID")
    p.add_argument("--quality", type=int, default=45, help="Initial on-device JPEG quality (5-100, default 45)")
    p.add_argument("--scale", type=int, default=50, help="Initial on-device image scale percent (20-100, default 50)")
    p.add_argument(
        "--prompt",
        default="You are a concise drone vision assistant. Describe what is in front of the drone in 1 short sentence.",
        help="Prompt prefix for describe mode",
    )
    args = p.parse_args()

    if args.mode == "gemini" and not os.environ.get("GEMINI_API_KEY"):
        print("ERROR: GEMINI_API_KEY is not set in environment.", file=sys.stderr)
        sys.exit(1)

    srv = ThreadingHTTPServer(
        (args.host, args.port),
        make_handler(args.mode, args.model, args.task, args.target, args.prompt, args.quality, args.scale),
    )
    print(
        f"HS175D visual-servoing dashboard listening on http://127.0.0.1:{args.port}/ "
        f"(task={args.task}, target={args.target}, model={args.model}, Q={args.quality}%)",
        flush=True,
    )
    try:
        srv.serve_forever()
    except KeyboardInterrupt:
        print("\nShutting down relay.")
        srv.server_close()


if __name__ == "__main__":
    main()
