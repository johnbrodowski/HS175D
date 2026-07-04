# RESUME — Phase 1 SRAM staircase (interrupted by idle-off 2026-06-29)

> ⚠️ **Historical session note (2026-06-29).** Records the SRAM "staircase" findings and
> the `0x20000bad` flight-state enum. Still the reference for the SWD/SRAM approach, but it
> **predates the 2026-07-01/02 RC-link and WiFi-arm-via-GPS-lock work** — see
> **`PROJECT_STATUS.md`** and **`docs/RC_LINK_SNIFF.md`** for current state.

## KEY FINDING (the thread to pull)
`0x20000bad` is a **master flight-state enum**, climbing one step per engage action:
- `00` = RC off · `02` = RC on/connected · `04` = armed
- **Predict:** optical → `06`, motors idling → `08` (CONFIRM next session)
This is likely THE state gate. (Note: `hold_optical.cfg` treats it as 1=GPS/2=optical — that was incomplete; it's a sequence counter.)
Supporting: on arm, constant `0x1963ccb3` replicates into structs at `0x2d0`,`0x762`,`0xbba`; live RC stick floats stream at `0x11dc`.

## Captured & safe (dumps/)
baseline_{A,B}, rcon_{A,B}, armed_{A,B}, b0_{A,B}(fresh RC-off), idling_{A,B}(motors live)
diffs: diff_rcon_armed.txt, diff_b0_idling.txt
** PRIZE: diff_b0_idling.txt = 191-byte COMPLETE engage set (rest -> motors idling). Phase-4 deliverable. **
CAVEAT: 0xbad has boot variance (01->02 this boot vs 00->02->04 last boot) -> NOT a clean counter; trust the byte-SET not that byte.
NEXT REFINE: subtract pure-RC-link bytes (regen `sh tools/diff_states.sh b0 rcon` after a fresh rcon) to get the minimal HOLDABLE subset; then SWD-hold-test it RC-free.

## Resume recipe (fast)
1. Power drone, join WiFi `HolyStoneFPV_5G`, then:
   `MSYS_NO_PATHCONV=1 <adb> connect 192.168.100.1:5555`  (adb = C:/Users/johnb/Desktop/platform-tools/adb.exe)
2. Walk the rest of the staircase, dumping at each NEW step:
   - switch to OPTICAL → `sh tools/dump_sram.sh optical_A; sh tools/dump_sram.sh optical_B`
   - throttle up/down → motors idling → `sh tools/dump_sram.sh idling_A; sh tools/dump_sram.sh idling_B`
3. Diff consecutive steps:
   `sh tools/diff_states.sh armed optical`
   `sh tools/diff_states.sh optical idling`
   Watch `0x20000bad` each step.
4. The union of (rcon→armed→optical→idling) signal MINUS rc-subsystem noise = the **complete engage set** to hold via SWD (hold_optical-style) for RC-free control.

## ttyS1 sniffer — BUILT & STAGED (ready, not yet run)
`/tmp/ttysniff.so` on drone (armv7 glibc2.28 LD_PRELOAD; src in scratchpad/ttysniff.c). Activate during a takeoff capture:
  `adb shell 'kill <img_trans_pid>; cd /img_trans && LD_PRELOAD=/tmp/ttysniff.so ./bin/img_trans_app &'`
  then do the engage sequence; frames land in `/tmp/ttyS1.log` (TX=to FC, RX=from FC). NOTE: img_trans normally PID 127, fd to ttyS1; restart drops app/video briefly.

## CRITICAL FINDINGS 2026-06-29 (late session)
- **WATCH MODE IS DESTRUCTIVE — keep it OFF for every control/engage test.** LiveDebug.cs:585 runs `stty -F /dev/ttyS1 raw -echo 115200; cat /dev/ttyS1 | od` = a SECOND reader on ttyS1 that STEALS bytes from img_trans (the real bridge) AND reconfigures the live port. Corrupts the FC handshake -> blocks throttle-up, likely caused fast/erratic disarms. **Prior "arm-force / mode-force FAILED" results (2026-06-27ish) are now SUSPECT false-negatives** -- they may have been run with watch mode on. Re-test clean. Fix available: point watch mode at the LD_PRELOAD sniffer log instead of cat.
- **Clean idle window = 30s exactly** (watch off, nothing of mine running). Use this as the bench window.
- **DO NOT write 0x11f / 0x123 / 0x127 / 0x128 / 0x12d / 0x275 (no_idleoff.cfg bytes).** That capture was throttle-contaminated; WRITING those bytes POISONS the FC -> immediate disarm (drops idle 30s->5s). no_idleoff.cfg = ABANDONED.
- For retention: use the VALIDATED hold_optical.cfg (10 bytes, never caused disarm), NOT hold_engage/no_idleoff.

## Env facts
Drone 192.168.100.1:5555 · root via adb/FTP · ttyS1 @115200 · libc glibc2.28 armv7hf · /tmp writable, rootfs RO · SWD=CMSIS-DAP+stm32f1x, SRAM 0x20000000 len 0x5000 · noise floor ~1078 bytes/pair.
