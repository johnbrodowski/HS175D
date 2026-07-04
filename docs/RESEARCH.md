# HS175D — Research Notes (OEM lineage, app, protocol family)

Background research to support the reverse-engineering effort. Summarises where this drone and
its protocol sit in the wider ecosystem, and the fastest paths to the commands we haven't decoded.

## 1. Identity chain (who actually made this thing)

| Layer | Identity | Evidence |
|-------|----------|----------|
| Brand | Holy Stone **HS175D** | the box |
| Airframe / flight controller | **Syma X30 Pro** (`SMX30PRO`, FC `PT-GPS-SYMA`) | CMD 91 `DroneID` |
| Camera / WiFi board + SDK | **Vison/Macrochip "A17"** platform | platform string `A17-720P-…`, JSON protocol |
| Protocol heritage | Lewei → Vison "Hy" → **A17 JSON** | port/packet lineage (below) |

So: Syma builds the airframe + GPS flight controller; **Vison Electronics (macrochip)** supplies the
camera/WiFi daughterboard and the phone-app SDK; Holy Stone re-brands the bundle. The WiFi side we're
talking to is entirely Vison's board — it has no real visibility into the Syma flight controller
beyond a serial link, which is why WiFi telemetry is so thin.

## 2. The controlling app (the decompile target)

Per the HS175D manual, the phone app is **"HS GPS V5"** — Android package **`com.hy.hs_fly2`**
(an alternate is `con.macrochip.holy.hs.gps` "HS GPS PRO"). The `hy` package prefix matches the RTSP
server banner `rtsp://hy_syma:…` seen in our capture, confirming this is the right app.

**This app's APK is the single best source for everything we're still missing.** The full command set
is almost certainly a Java enum / constants table:
- The `{"CMD":n,"PARAM":…}` numbers → names (photo, takeoff, land, RTH, headless, calibrate, etc.).
- The stick flag-byte meanings (we know 0x40/0x80=gimbal, 0x04/0x08=calibrate by test).
- Which CMD is the "poison" reset (the one near 13–29 / 127 that needs a power cycle).

### How to extract it (suggested)
1. Pull `com.hy.hs_fly2` APK (from the phone, or APKMirror/apkpure).
2. Decompile with **jadx** (`jadx-gui app.apk`) → search for `"CMD"`, `PARAM`, `takePhoto`,
   `takePicture`, `recordVideo`, `calibrat`, `takeoff`, `oneKey`, `gohome`.
3. Look for the class that builds the `{"CMD":...}` JSON (likely `*Command*`, `*Protocol*`,
   `*SendData*`). The flag-byte map will be in the stick/control packet builder.

Or just run **`docs/extract_cmds.py`** at the jadx output (or the APK, if `jadx` is on PATH):
```
python docs/extract_cmds.py path\to\jadx_out --out docs/cmds.md
```
It pulls every `CMD` constant and every `{"CMD":n}` build-site (with the enclosing method),
cross-references the commands we already confirmed, and keyword-flags likely photo/takeoff/
calibrate/reset commands. Tested: it correctly resolves e.g. `takePhoto() -> CMD 61`.

## 3. Protocol family map (where ours fits)

Three generations of the Vison/Lewei phone protocol exist; ours is the newest:

| Generation | Wire format | Ports | Example | Public RE |
|------------|-------------|-------|---------|-----------|
| Lewei `lewei_cmd` (binary) | `lewei_cmd\0` + LE32 cmd | 7060/8060/9060 | HS156, LW9621 | meekworth (Medium), `re-hs156` |
| Vison "Hy" / S2x (binary) | `5A 55 …` / `66 … 99` | 8080/8888/8088 | H120D, S20/S29 | `h120d-protocol`, TurboDrone |
| **Vison "A17" (JSON)** ← us | `{"CMD":n,"PARAM":…}` + UDP `68xx/58xx` + RTSP | 4646 / 19798 / 19200 | **HS175D / Syma X30 Pro** | **none — this project is first** |

Key takeaway: **no public project documents the A17 JSON variant.** TurboDrone covers s2x/wifi_uav/
cooingdv/wifi_cam but not this; the meekworth articles and `re-hs156` cover the older Lewei binary
protocol. So this repo is charting new ground — worth writing up.

## 4. Useful related resources

- **TurboDrone** — https://github.com/marshallrichards/turbodrone — closest active project; same app
  *family* (`com.vison.macrochip`), different wire format. Good reference for control-loop structure,
  RTSP handling (`x69_lg` model), and APK/Ghidra methodology.
- **meekworth** — [Reverse-engineering a Drone Camera Module](https://medium.com/@meekworth/reverse-engineering-a-drone-camera-module-a17f7b6cdc04)
  and [Exploiting the LW9621](https://medium.com/@meekworth/exploiting-the-lw9621-drone-camera-module-773f00081368)
  — the older Lewei `lewei_cmd` board (ports 7060/8060/9060), Linux 3.4.35/ARM, telnet on 23. CMD 4 =
  set time (`system("date …")`). Lineage/exploit ideas; not our exact protocol.
- **h120d-protocol** / **re-hs156** — the two sibling repos already in this workspace (other two generations).

## 5. Highest-value next steps

1. **Decompile `com.hy.hs_fly2`** (§2) — turns blind probing into a lookup. Gets us photo/takeoff/land/
   RTH/calibrate CMD+PARAM and the flag-byte map in one shot, and names the poison command so we can avoid it.
2. **Capture targeted app sessions** (no decompile needed) — with PCAPdroid, do *one action per capture*:
   a photo, a video start/stop, a one-key takeoff+land (outdoors, GPS lock), a slow full-range gimbal
   sweep. Each capture hands us the exact bytes. (Our `docs/pcap_*.py` scripts decode them.)
3. **Telnet check (port 23)** — the older Lewei boards ran telnet/finsh on 23. Worth a `nc 192.168.100.1 23`
   to see if the A17 board exposes a shell (⚠ the H120D's telnet triggered a MAC ban — proceed carefully).
   **UPDATE (2026-06): a Florida Tech study confirms the HS175D exposes Telnet → root** (alongside RTSP
   interception, no-auth control, deauth, Ping-of-Death — see §5a). The HolyStone OEM pattern (sibling
   `HS720` firmware `etc/inetd.conf`) is `23 stream tcp nowait root /sbin/telnetd -i` with a weak
   MD5-crypt root hash. **Verify on our RV1109 unit and document** — likely a second free root shell
   beside adb:5555 / FTP:21.
4. **Get a GPS fix outdoors** — unblocks takeoff/land (flag `0x01`/`0x02` likely gated on fix) and real
   telemetry (`58 8c` GPS frames), which are starved indoors.

## 5a. External security findings — Florida Tech study (HS175D-specific, 2026)

A published security assessment (Florida Institute of Technology; via DroneDJ, 2025-04) names the
**HS175D** directly. Relevant to this project:

- **No-auth control** — third-party apps (Bwine, Ruko MINI) drive the HS175D with **no authentication**.
  This independently confirms our injection approach: control is unauthenticated and not source-gated.
  The arm gate is not on the Wi-Fi *command* surface, but it has been breached without the RC: via a
  forced SRAM state (SWD flag-hold, 2026-06-28) and via a **Wi-Fi throttle gesture under a real GPS lock**
  (2026-07-02) — see PROTOCOL.md §4 + the `lockUnlock` lead.
- **Telnet → root** (see §5.3 above). **Exposed RTSP** — the `:19200` feed is interceptable (we already
  have the hardcoded creds).
- **802.11 deauth** — also a *takeover technique*: deauth the phone and (no-auth) our client becomes the
  sole controller. The clearest argument for putting WPA2 on the AP (see DEVICE_ACCESS.md §4) if we want
  to *defend* it. **Ping-of-Death** — DoS/crash only, not useful for control.

> Authorized/defensive context only — this is a drone we own. Deauth/PoD are documented here as attack
> *surface* (and, for deauth, a controller-takeover lever), not as something to run against others.

## 6. RESOLVED by decompiling the APK (jadx)

The HS GPS V5 APK was decompiled (`docs/jadx_out`). The JSON command set is enum `t3.c`; **the CMD
number is the enum ordinal** (`put("CMD", cVar.ordinal())` in `t4/m.java`), verified against 8+
live-confirmed commands. Full table: **[docs/COMMANDS.md](COMMANDS.md)** (166 commands). Highlights:

- **Photo = CMD 97** (`CMD_IMG_RC_CAPTURE`); **record = 98/99** (`CMD_VID_RC_START/STOP`). But these
  are *sent by the native lib* (`nativeTakePicture`), so the exact PARAM isn't in the base APK —
  one photo-capture pcap will reveal it.
- **Poison command identified: CMD 127 = `CMD_CAMERA_RESO_FPS_SET`** (and the low-range hardware
  `*_SET` commands ≈13–30). A bad PARAM to a hardware setter resets the command server.
- **Calibration confirmed:** stick flag `0x04` = `MSG_FLY_SEND_GYRO_ADJUST`, `0x08` = `MAG_ADJUST`
  (gyro / compass). Gimbal = ePTZ. Takeoff/land/photo are native (`Android_JNI_On*`, `MSG_FLY_*`).
- **CMD 89 = `CMD_BIND_APP_UDP`** — strong candidate for the telemetry-enable we're missing (tells the
  drone where to send the `58xx` frames). Worth trying.
- **RTSP video URL + credentials recovered:**
  `rtsp://hy_syma:ls155633@192.168.100.1:19200/HYSymaH264VideoSMS` (now wired into the app's Open Video).

### Still open
- Exact PARAM for photo/record/bind-UDP, and the takeoff/land flag-byte value (all native → need
  one targeted pcap each).
- Why UDP telemetry only dribbles `58` stubs (likely fixed by sending CMD 89 `BIND_APP_UDP`, or the
  `52 00 1d…` port-23333 session — test next).
