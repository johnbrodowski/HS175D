# MM32 Flash Re-Read — Controlled Procedure ("is the lock real?")

**Purpose.** Settle whether our unit's MM32F103 flash is *genuinely* read-protected or whether
some portion of the "scrambled/lossy read" is a method/timing/power artifact — the open question
behind the Florida Tech "clean SWD dump" contradiction (paper 2605.11040v1). Run this **once,
carefully**, changing **one variable at a time** (per the three-confounds discipline). Props OFF.

> **NEVER run `stm32f1x unlock`** — mass-erases the FC firmware with no recovery image = brick.

---

## What we already know (don't re-derive)

- SWD link is perfect: SRAM (`0x20000000`) reads real, stable, read+write works.
- Flash (`0x08000000`) returns scrambled/lossy garbage: adjacent words identical
  (`02ff02ff 02ff02ff …`) = information *lost*, not merely permuted.
- **Selective corruption:** CPU *instruction fetch* is clean (drone runs), but CPU *data read*
  (LDR copy-stub) AND debug-AHB read are BOTH scrambled. → argues a real data-bus scrambler,
  not pure noise.
- Garbage is **clock-dependent**: `02ff…` @100 kHz, `9364e3cb…` @1 MHz; deterministic within a
  session. → a timing component is also present.
- `FLASH_OBR=0x03fffc1c` (ST RDPRT bit = 0, i.e. ST RDP reads OFF and is MEANINGLESS on this clone);
  `device id=0x00000000` (clone doesn't answer ST DBGMCU_IDCODE → don't use the stm32f1x flash
  driver's auto_probe; use raw `mdw`/`dump_image`).

**Decisive logic:** if a clean read appears under *any* controlled condition below, the "lock"
was (at least partly) an artifact and direct dump is back on the table. If all conditions still
scramble identically, the per-batch scrambler is confirmed and we stay on the SRAM-lever route
(`optical-mode-gate`).

---

## Pre-flight (constant across all runs)

1. FC board on its **own battery**, props OFF, **GND-only** to the probe (do NOT tie 3V3 rails).
2. Single fresh OpenOCD session (no SWD watch/poll running — that was confound #1). Detach any
   `mwb`/monitor loop first.
3. `halt` → **verify** the core is actually halted before any read:
   `targets` should show `halted`; `reg` returns sane values. Abort the read if not cleanly halted.
4. Capture a known-good control each run: `mdw 0x20000000 4` (SRAM) must be stable/real. If SRAM
   is ever garbage, the link/power is bad — fix that before trusting any flash result.

---

## Variable sweep (one at a time)

### V1 — SWD clock sweep (cheapest, #1 suspect for the timing component)
Re-read the same 16 words at several speeds; compare byte-for-byte.
```
adapter speed 100      ; mdw 0x08000000 16
adapter speed 50       ; mdw 0x08000000 16
adapter speed 25       ; mdw 0x08000000 16
adapter speed 500      ; mdw 0x08000000 16
```
- If a slow clock yields non-repeating, plausible-firmware-looking words (vector table at
  `0x08000000`: first word ≈ a `0x20xxxxxx` SP, second ≈ a `0x0800xxxx` reset vector) → **artifact,
  partially won.**
- If every speed gives lossy/adjacent-identical words → timing isn't the cause; scrambler stands.

### V2 — Power isolation / brown-out (paper saw brown-outs on the RC EEPROM)
Re-read with the camera/WiFi SoC and all non-essential peripherals **unpowered** (FC MCU only).
Watch for Vdd sag. Clean read here that V1 didn't give → supply-noise artifact.

### V3 — Halt-state integrity
Confirm the core is in debug halt (not racily re-running). Read flash via `dump_image` of a small
region twice back-to-back; if the two dumps differ, the core wasn't cleanly stopped (a running
firmware racing the data bus). Stable-but-scrambled across repeats → mechanism, not race.

### V4 — Read-path / tool variation
If available, repeat the `0x08000000` read with an **ST-Link** (what Florida Tech used) instead of
the Pico/CMSIS-DAP path, same low clock. ST-Link clean + OpenOCD scrambled → AHB-AP setup delta.

### V5 — Capture the real option bytes (knowledge, not a fix)
Read the option-byte / config region directly so we KNOW the protection state rather than infer it:
```
mdw 0x1FFFF800 8          ; option bytes (low byte 0xA5 = ST "no RDP"; clone may store its own scheme elsewhere)
mdw 0x40022000 8          ; FLASH controller regs (OBR/WRPR window)
```
Goal: locate whether the clone keeps a **non-ST** read-protect enable bit that the Florida Tech
unit had clear and ours has set. If found AND clearable without mass-erase → candidate unlock
(HIGH RISK — verify it's not erase-coupled before touching).

---

## Decision matrix

| Outcome | Meaning | Next |
|---|---|---|
| Clean vectors at low clock / isolated power | Lock was (partly) artifact | Full `dump_image 0x08000000 0x20000` (128 KB, CBT6), RE the firmware directly |
| Scrambled at every condition, identical | Real per-batch data-read scrambler | Stay on SRAM-lever (`optical-mode-gate`); pursue author's MM32 dump |
| ST-Link clean, OpenOCD scrambled | Tool/AHB artifact | Switch to ST-Link path, dump |
| Non-ST enable bit found & clearable | Per-unit config delta | Risk-assess clearing it (NOT `unlock`) |

Log every raw word read into `dumps/` with the exact condition in the filename
(`flash_v1_25khz.bin`, etc.) so results are diffable and not lost to session variance.

---

## Leads for next session (2026-06-30 web research)

Our signature — **ST RDP byte = 0xA5 (OFF), data reads SCRAMBLED (not zeros, not blocked),
instruction-fetch CLEAN** — is NOT standard ST RDP-1 (that *blocks*) and NOT GD32 (that returns
*zeros*, standard option bytes — PT SWARM "GigaVulnerability"). The "MM32 + RDP-off + scrambled"
combo appears unreported. But the underlying **DCode(data)-dead / ICode(instruction)-alive** model
is well-trodden and has a published defeat. Three concrete, non-destructive moves:

### L1 — Read the real MM32 part ID (cheapest) — ✅ DONE 2026-06-30
Black Magic Debug detects MM32 Cortex-M3 via product ID at **`0x40007080`** (M0/M0+ at
`0x40013400`), NOT the ST DBGMCU_IDCODE that returns `0x00000000` on our clone.
```
mdw 0x40007080 1     ; real MM32 product ID -> tells us the exact variant
mdw 0x40013400 1     ; (alt location, M0 family)
```
Routes us to correct flash semantics (MM32 isn't ST-binary-compatible; even halfword writes differ).
BMD ref: black-magic.org/hacking/target-mm32.html (probe `mm32f3xx_probe()`, ROM part ID 0x4c3).

> **✅ Done 2026-06-30** (`dumps/swd_reread_2026-06-30.txt`): `0x40007080` = **`0xcc888047`** — a
> real, non-scrambled peripheral read (`0x40013400` = 0 = M0 location, N/A for our M3). So the read
> itself succeeded; the **remaining** L1 work is *interpreting* `0xcc888047` to pin the exact MM32
> variant (vs BMD's expected ROM part ID `0x4c3`). Don't re-list L1 as "never attempted."

### L2 — Power-cycle single-read race test (rule scrambler-vs-lock-on-access)
Read `0x08000000` exactly ONCE immediately after power-up, before any other flash access; record;
power-cycle; repeat. If the FIRST read differs from later reads -> lock-on-first-access race
(GD32/Obermaier style, race dumpers apply). If identical across cycles -> permanent scrambler.

### L3 — Exception/VTOR ICode leak (highest payoff — the technique matched to our symptom)
Obermaier "Shedding Too Much Light…" (USENIX WOOT'17) / zapb "Exception(al) Failure"
(blog.zapb.de/stm32f1-exceptional-failure): read flash through the ICode bus via exceptions —
relocate vector table with VTOR into flash, trigger faults (NMI/BusFault/MemManage), recover the
fetched word from PC, word-by-word (~90% in <1h). **Prerequisite = clean instruction fetch, which
WE HAVE.** Sidesteps the scrambled DCode path entirely. Caveat: papers targeted *blocking* RDP not
a *scrambler*; open question is whether the scrambler is DCode-only (then this works) or also taints
ICode in a way the running drone tolerates but a dump won't. Pico port exists (racerxdl/
stm32f0-pico-dump) but it's the *power-cycle race* variant, not the exception variant — use as
reference code only.

---

## ⚠ Power-integrity confound (2026-06-30) — RE-TEST AFFECTED AREAS

The SWD probe's USB was on a **shared, non-charging USB hub** alongside ~4-5 devices INCLUDING the
**USB Wi-Fi adapter used to talk to the drone**. When that adapter is active (i.e. during every
WiFi-throttle / co-injection / flag-hold test) it draws more current -> possible VBUS sag + noise on
the probe. FIXED: probe moved to its own dedicated **USB 3.0** port, no hub.
- Does NOT overturn the scrambler verdict (reads were byte-identical across 25-500kHz and SRAM
  control was clean — USB noise can't produce clock-invariant byte-identical garbage).
- DOES warrant re-testing anything where the probe and the WiFi adapter were active simultaneously,
  especially SRAM idle-vs-armed / baseline-vs-optical diffs ([[optical-mode-gate]]) and the
  inter-session scramble seed (819c../02ff../bb16.. — re-read on clean power; if now stable across
  power-cycles, even stronger silicon evidence).

> **Partly completed 2026-06-30** (`dumps/swd_reread_2026-06-30.txt`): on the dedicated USB 3.0 port
> the **SRAM write path was re-validated** (walking-pattern read-back 8/8, save/restore clean) and the
> **max stable SWD clock rose from <1 MHz to ≥12 MHz** (byte-identical double-reads, zero DAP retries)
> — so the write/flag-hold lever's foundation is confirmed good on clean power. The scramble seed was
> also re-read clean (still deterministic-within / varies-between; XOR stride `0x02000200` constant).
> **Still outstanding:** re-running the **optical-mode SRAM idle-vs-armed / baseline-vs-optical diffs**
> on clean power (those specific captures ran under WiFi-adapter load and haven't been redone).
