# ATTENTION — drift, unverified claims & open loose ends

_A living checklist of things across both projects (HS175D drone, AC797 hotspot) that
are **inconsistent between docs**, **unverified**, or **left in a state that needs
reverting/finishing**. This is the "don't let it rot" list — separate from the
per-topic "open items" sections in each doc, which are about *decoding* work still to do._

> Created 2026-07-11 after a full docs re-read. First = HS175D (mature, ~11 days).
> Second = AC797 (new — only a couple hours 2026-07-10/11, so expect rough edges).
>
> **Convention:** each item has **What · Where · Why it matters · Next action · Status.**
> Status = 🔴 needs action · 🟡 verify/watch · 🟢 resolved (leave a dated note, then archive).
> When you fix one, update the source doc too, then move the item to §"Resolved" at the bottom.

---

## A. HS175D — known drift & unverified claims

### A1. 🔴 `fix:false` decoder bug (telemetry lies about GPS lock)
- **Where:** `docs/RC_LINK_SNIFF.md` §11.1, `docs/STATUS_2026-07-07.md` §2, `docs/SENSORS.md` §4,
  **`docs/PROTOCOL.md` §5** (the `fix = (byte[14]>>7)&1` formula is stated uncaveated here too — line
  ~252; when the real fix bit is found, correct this occurrence in the same pass).
- **Why:** with 13 sats + valid lat/lon the drone is clearly locked, yet the decoder's
  `fix = (q>>7)&1` on the `58 8b` frame reads **false**. Any test that keys off "is it
  locked" (esp. the planned foil-diff GPS-lock experiment) is untrustworthy until this is fixed.
- **Next action:** re-derive which bit of `58 8b` is the real fix flag from a known-locked
  capture; correct it in `Form1.cs`; re-confirm against a foil-drop capture.
- **Status:** 🔴 open (sats are confirmed-correct; only the boolean `fix` is wrong).

### A3. 🟡 Battery voltage↔`BatVal` table is bench-only (GPS unplugged, no load)
- **Where:** `docs/PROTOCOL.md` §5a.
- **Why:** the byte offsets + bitfield math (`BatVal=byte[11]&0x7F`, `LowBat` 2-bit) are
  vendor-confirmed and solid. The **voltage numbers** (4-bar≈8.15V etc.) were taken with the
  **GPS module unplugged and no motor load** — real sag/cutoff will differ on the full stack.
  Only one sample per bar was taken (not a dense sweep).
- **Next action:** re-run the PSU sweep on the **full assembled stack, under motor load
  (props off)**; fill in the between-bar values and the >4-bar region.
- **Status:** 🟡 math trustworthy, voltage table provisional.

### A4. 🔴 `0x20000bad` has per-boot variance — meaning not settled
- **Where:** `docs-hub/pages/flight-controller.html` (absorbed historical `RESUME.md`), `README.md` §6 note.
- **Why:** first read as a clean flight-state counter (`00→02→04`), but a later boot showed
  `01→02` — so it is **not** a reliable clean enum. It's still written as part of the SWD hold
  *set*, but don't attribute a fixed meaning to its `0x02`. Risk: building logic on a byte that
  drifts per boot.
- **Next action:** capture the staircase across ≥3 fresh boots; decide if it's a counter, a
  seeded value, or noise; if unreliable, demote it in the hold set and document that plainly.
- **Lead worth chasing (surfaced 2026-07-11):** `dumps/control_map_2026-07-01.txt` (line 9) recorded a
  clean **`ARM latch = 0x2000021C : 0→1`** (flipped on the throttle-down gesture) — a crisp 0→1 arm
  indicator that `0x20000bad` (fuzzy counter) is *not*. This address never made it into `README.md`'s
  `hold_optical` set or `RESUME.md`. Cross-check it across boots alongside `0x20000bad`; if stable it
  may be the clean arm flag to read/hold instead of the fuzzy counter.
- **Status:** 🔴 open (load-bearing mode flag is `0x20000230`; `0xbad` is the fuzzy one;
  `0x2000021C` is an un-promoted clean-arm-latch candidate).


### A6. 🟡 Unverified leads still worded like near-facts
- **Where:** `docs/PROTOCOL.md` §1 (UDP **1563** "2nd video path" — a *lead*), §8 (`CMD 89
  BIND_APP_UDP` telemetry-enable — untested), discrete `payload[6]` bit→action map (names known,
  wire values NOT confirmed).
- **Why:** these are honestly marked as leads/hypotheses, but they're the kind of thing that
  hardens into "fact" on the next read-through. Keep them explicitly untested until a capture
  confirms each.
- **Next action:** one targeted capture each (send `d8 c0 d9` to :1563; send `CMD 89`; one-
  action-per-capture for takeoff/land/RTH). Then promote or kill.
- **Status:** 🟡 correctly labeled today; watch for status creep.

### A7. 🟡 FC firmware dump — "blocked" verdict has one un-run test left
- **Where:** `docs/SWD_REREAD_PROCEDURE.md` (L1/L2/L3), `README.md` §8.
- **Why:** the scrambler verdict is well-supported, but the **exception/VTOR ICode-leak** dump
  (the technique actually matched to our symptom — clean instruction fetch) has **not** been
  attempted. "Blocked" is true for the direct dump; it's not fully exhausted.
- **Correction 2026-07-11:** the old wording here ("the real MM32 part-ID reads `0x40007080` were
  never done") was **stale** — L1 *was* run 2026-06-30 (`dumps/swd_reread_2026-06-30.txt`):
  `0x40007080` = `0xcc888047` (clean, non-scrambled). The remaining L1 task is only to *interpret*
  that value against the expected MM32 ROM part-ID `0x4c3`. Doc fixed in `SWD_REREAD_PROCEDURE.md`.
- **Next action:** the genuinely un-run test is **L3** (VTOR/ICode-leak dump; prerequisite = clean
  instruction fetch, which we have). Interpret the L1 `0xcc888047` value while at it. **Never
  `stm32f1x unlock`.**
- **Status:** 🟡 blocked-but-not-exhausted (L1 done, L3 outstanding); keep off the "done" pile.

### A8. 🔴 WRITEUP.md accuracy gaps — two claims need live re-verification
- **Where:** `docs/WRITEUP.md` §2.4 (mode-pulse duration), §2.6 (bind-address triangulation).
- **Why (found 2026-07-11, WRITEUP.md accuracy review):**
  1. **Mode-pulse duration mismatch.** §2.4 states the optical/GPS mode command holds for
     **~1.75 s**, but the actual source capture (`dumps/rc_boot_config_2026-07-01.txt`) measured
     **~17 frames (≈75 ms)** — a ~23x discrepancy, already flagged once (F1, resolved section) as
     "not re-measured." WRITEUP.md now carries an inline caveat, but the true duration is still
     unknown.
  2. **Bind-address triangulation overclaimed.** §2.6 originally claimed three independent sources
     (SPI + **I²C EEPROM** + OTA). The EEPROM read (`docs/RC_LINK_SNIFF.md` §11.5) was only ever
     planned — "in progress when storm hit" — and was superseded by the SPI/byte-order fix before
     being carried out. The real verification was SPI capture + OTA listen (control address) plus a
     functional re-bind check (bind address) — solid, but not the "three independent sources" the
     writeup claimed. WRITEUP.md now reflects this correctly; the EEPROM read itself is still undone.
- **Next action (needs bench time, not just docs):**
  1. Live-capture the mode-toggle button press with the Pico/sigrok tap and count frames/timestamp
     the assertion directly, to settle the real hold duration once and for all.
  2. Optionally complete the `esp32_24c02_dump` EEPROM read (tool already exists, wiring documented in
     `RC_LINK_SNIFF.md` §11.5) to get a genuine third independent confirmation of the bind address.
- **Status:** 🔴 open — both are "go get one more real capture" items, not doc-only fixes.

---

## B. AC797 (AirCard 797S) — paused / bench unit currently bricked

> **Status update (2026-12-23):** The bench AirCard 797S unit is currently **bricked / out of service** after firmware modification and is excluded from active HS175D networking. Items B1–B6 below are preserved for reference if the unit is ever recovered (e.g., via Qualcomm EDL) or replaced.

### B1. 🔴 Telnet + adb root are ON and UNAUTHENTICATED right now
- **Where:** `aircard_dump/README.md` §7 (Reverting / cleanup).
- **Why:** anyone on this hotspot's WiFi/USB currently gets a passwordless root shell. Fine for
  a sealed bench, **not** fine if the device is ever carried/powered near untrusted WiFi.
- **Next action:** when the bench work pauses, set `TELNETENABLE`/`ADBENABLE` back to `0`
  (via AT port, re-unlock first) + `AT!RESET`. Or at minimum keep it off any public network.
- **Status:** 🔴 intentional-but-exposed; decide bench-only vs lock-it-down.

### B2. 🔴 Factory-default root password hash unchanged
- **Where:** `aircard_dump/README.md` §6 (`root:C98ULvDZe7zQ2`, DES, "likely factory-default").
- **Why:** DES-crypt, almost certainly the OEM default → trivially cracked / identical across
  units. Combined with B1 it's a wide-open door.
- **Next action:** confirm whether it *is* the known OEM default (crack it offline / compare to
  MR1100 writeups); note it in the README either way. Changing it is optional on a bench unit.
- **Status:** 🔴 unconfirmed default; document the finding.

### B3. 🔴 Multi-drone hub: slot 2+ never verified on real hardware
- **Where:** `aircard_dump/README.md` §3 Phase 8 + §11.
- **Why:** only **slot 1** is proven end-to-end (PC `ping 10.9.1.1` → TTL 63). Slot 2 (new
  `wlan2` VAP + dedicated `wpa_supplicant`) is **built but untested** — and QCMAP may contend
  for the extra VAP. The headline "multiple drones at once" rests on an unverified half.
- **Next action:** power a **second** Holy Stone drone, run `multidrone.sh add 2 …`, confirm
  `10.9.2.1` reachable *simultaneously* with slot 1; watch for QCMAP re-grabbing the VAP.
- **Status:** 🔴 core claim half-proven.

### B4. 🟡 The whole hub setup is non-persistent (RAM + QCMAP-owned)
- **Where:** `aircard_dump/README.md` Phase 7–8.
- **Why:** `multidrone.sh`, the `wpa_cli` networks, and the zeroed standby timers live in RAM /
  are owned by QCMAP → a reboot or a drone-sleep wipes them. Easy to think it's "set up" when it
  isn't after a power cycle.
- **Next action:** decide if a persistent install is wanted (NV / init hook) or if "re-run after
  boot" is acceptable; if persistent, find a safe hook that survives QCMAP's reconfig. Test with
  a **full power-cycle**, not a soft reboot.
- **Status:** 🟡 by-design for now; flag before relying on it.

### B5. 🟡 Standby timers were zeroed — remember the revert
- **Where:** `aircard_dump/README.md` Phase 7 + §7.
- **Why:** `Power.Standby*IdleTimer 0` keeps WiFi up on USB but means the unit **never
  idle-sleeps** → more drain/heat off-USB. This persists to NV, so it's easy to forget it's set.
- **Next action:** revert to `300` when done (`dx -c Power.Standby*IdleTimer 300`), or leave it
  and just note the tradeoff in the device's known-state.
- **Status:** 🟡 intentional NV change; track it so it isn't a mystery later.

### B6. 🟡 `wpa_cli`-added STA networks may fight QCMAP
- **Where:** `aircard_dump/README.md` Phase 7.
- **Why:** QCMAP owns `wpa_supplicant`; networks we add by hand may be overwritten by QCMAP's own
  reconfig. Association also needs the **target AP powered on** (drone awake) to even test.
- **Next action:** during slot-2 testing, watch whether QCMAP clobbers the hand-added network;
  if so, find where QCMAP sources its STA config and add there instead.
- **Status:** 🟡 suspected contention, unconfirmed.

---

## C. Organizational / cross-project

### C1. 🟡 AC797 notebook lives inside the HS175D repo
- **Where:** `aircard_dump/` (its README says "not part of the HS175D drone project").
- **Why:** it's explicitly a separate project sharing the bench. Fine for now (it *is* the drone
  router), but if the AC797 work grows it deserves its own repo so the drone history stays clean.
- **Next action:** revisit if AC797 work expands past the hub role; otherwise leave it.
- **Status:** 🟡 fine today; watch for scope growth.

### C2. 🟡 Memory index vs docs — spot-check on each session
- **Where:** `memory/MEMORY.md` + files.
- **Why:** the auto-memory encodes point-in-time findings (e.g. the sat-byte retraction, the
  reversed `LINK_ADDR`). Today they match the docs — but memory is where drift hides first,
  because it's written mid-session and rarely re-read against final docs.
- **Next action:** when a doc fact changes (esp. A1 fix-bug, A4 `0xbad`), update the matching
  memory file in the same pass. Run the `consolidate-memory` skill occasionally.
- **Status:** 🟡 in sync as of 2026-07-11; keep it that way.

---

## Resolved (dated — archive after a while)

### Repository doc audit, un-redaction & AI bridge docs (2026-12-23)
- **Un-redacted RF specifics in `docs/WRITEUP.md` & `docs/OUTREACH.md`:** restored exact `LINK_ADDR`, `BIND_ADDR`, `HOP` (`0x19/0x29/0x39/0x49`), `BIND_HOP` (`0x09/0x20/0x30/0x40`), `NEUTRAL`/`OPTICAL`/`ARM_*`/`BIND_*` frames, 10-byte byte map, and solved checksum `CK = ((XOR b0..b8) + 0x55) & 0xFF` directly from verified working code (`esp32_nrf24_optical_tx.ino`, `esp32_nrf24_bind_ack.ino`, `esp32_xbox_rf_controller.ino`).
- **Documented `tools/npu_api_bridge/`:** added `tools/npu_api_bridge/README.md`, `docs-hub/pages/ai-bridge.html`, sidebar link in `docs-hub/index.html`, and cross-links from `README.md`, `PROJECT_STATUS.md`, `DRONE_ARCHITECTURE.md`, `DOCS_INDEX.md`, and `docs-hub/pages/npu.html`.
- **Synced stale docs & paths:** marked AirCard 797S bricked/inactive (`aircard_dump/README.md`, `docs-hub/pages/aircard.html`, `ATTENTION.md` §B), resolved dead `RESUME.md` references (absorbed into `docs-hub/pages/flight-controller.html`), updated `Desktop\platform-tools` references to repo-local `adb-platform-tools\adb.exe`, reconciled `Pair Sniff` in `docs-hub/pages/esp32-tools.html`, and indexed the 4 newer ESP32 sketches (`bind_ack`, `button_capture`, `xbox_controller`, `xbox_rf_controller`).

### Deep cross-doc review — findings F1–F7 (2026-07-11)
A full pass over all docs, the working RF impersonator source, and the SWD/RC-link analysis dumps
(beyond the A/B item verification) surfaced 7 cross-document issues; all fixed this pass:
- **F1 — optical-mode "HELD" vs "MOMENTARY" contradiction (the big one).** `RC_LINK_SNIFF.md` §8.1,
  `README.md` §6b, and the `rc-link-boot-config` memory said the optical flag `byte6=0x40` is "held,
  not momentary" — but that **mis-summarized their own source capture**
  (`dumps/rc_boot_config_2026-07-01.txt`: "MOMENTARY … ~17 frames at the toggle edge") and
  `docs/WRITEUP.md` §2.4 (momentary pulse). Ground truth from the **working code**
  (`esp32_nrf24_optical_tx.ino`, holds `0x40` continuously and flies): **real RC = momentary pulse;
  impersonator = held; drone honors both.** Reconciled in all 4 places + a code comment.
- **F2 — "MM32 part-ID never read" was stale.** L1 (`0x40007080`) *was* read 2026-06-30 =
  `0xcc888047` (`dumps/swd_reread_2026-06-30.txt`); `SWD_REREAD_PROCEDURE.md` L1 and A7 said "never."
  Fixed both; the real remaining un-run test is L3 (VTOR/ICode leak).
- **F3 — NPU "2 TOPS" vs "1.2 TOPS".** `Bench_Plan` said 2 TOPS (the RV11**26** figure, leftover from
  the misID); RV1109 = ~1.2 TOPS (per `DRONE_ARCHITECTURE.md`). Annotated in `Bench_Plan`.
- **F4 — FC silkscreen `X3C` (`README`) vs `X30` (`Bench_Plan`).** ✅ Resolved 2026-07-11 by direct
  read of the board: it's **`X3C`**. `Bench_Plan`'s `X30` was a photo `0`↔`C` misread; corrected there.
- **F5 — A1 "Where" list incomplete** — the `fix=(…>>7)&1` bug formula also lives uncaveated in
  `PROTOCOL.md` §5; added to A1.
- **F6 — stranded clean arm-latch** `0x2000021C : 0→1` (`dumps/control_map_2026-07-01.txt`) that may
  sharpen A4's fuzzy `0x20000bad`; added as an A4 lead.
- **F7 — validated SWD improvements** (write path 8/8, clock ≥12 MHz on clean power) weren't reflected
  in the "re-test needed" framing; noted in `SWD_REREAD_PROCEDURE.md` (optical-mode diffs still to redo).

### A2. RC-link wire-color table vs decode-verified pin roles are UN-reconciled
- **Was:** `docs/RC_LINK_SNIFF.md` §4 — the nominal color table assigned GP2=CSN, GP3=SCLK,
  GP4=MOSI, GP5=CE, but the decode-verified roles are CLK=D2, MOSI=D5, MISO=D3, D4 flat. Both
  claims existed in the doc but only reconciled in prose below the table, not in the table itself.
- **Fixed 2026-07-11 (doc-only — physical pigtail re-buzz still not done, see caveat below):**
  added a **"Decode-verified (TRUST THIS)"** column directly to the §4 color table so every row
  shows the nominal-vs-verified conflict side by side, plus a callout telling readers not to
  wire from the nominal column. Chose this over rewriting the nominal column outright because
  *why* the two disagree is still unexplained — re-buzzing the physical pigtail (bench task,
  needs hands on hardware) is the only way to settle that, tracked as the residual next action.
  Nothing deleted; both hypotheses still visible, now unambiguous about which one to trust.
- **Residual:** physically re-buzz the pigtail order to explain the disagreement — optional,
  since the decode-verified roles already work in practice and are now impossible to miss.

### A5. Historical docs still contain superseded facts in their bodies
- **Was:** `Bench_Plan_2026-06-28.md` (body said **RV1126** throughout, "MX25 FC flash", `C8T6`),
  `PLAN_TOMORROW.md`, `RESUME.md` — all three flagged as having correction banners but
  skimmable stale chip IDs in their bodies.
- **Fixed 2026-07-11:** re-verified scope first (grep + full read of all three), which found
  the original A5 item was itself half-stale:
  - `PLAN_TOMORROW.md` and `RESUME.md` — **zero** stale `RV1126`/`MX25`/`C8T6` mentions found;
    both already say `RV1109` throughout and carry accurate top-of-file banners pointing to
    `PROJECT_STATUS.md` / `docs/RC_LINK_SNIFF.md`. No edit needed — A5 was wrong to list them.
  - `Bench_Plan_2026-06-28.md` — confirmed real drift (11 mentions). Added inline
    `~~wrong~~ correct` strikethrough at every mention in the body (diagram, table, checklist,
    backup matrix, "look up tonight" list), matching the facts already stated in the doc's own
    top banner (RV1109, `XT25F128F-W` = SoC boot flash not a separate FC chip, MM32F103**CB**T6).
    Nothing deleted — banner and historical wording preserved, only annotated.
  - Also checked `drone_protocol/repoStatus.json` + `archive/fw-duplicate/repoStatus.json`
    (contain `rv1126` only inside real upstream Rockchip kernel-branch names, not an error —
    left alone) and the `openocd-*` vendored tool configs (unrelated `imx25`/`mx25` chip
    families from third-party tooling, not ours — left alone).

### B7. PC auto-selects the AC797 as its network adapter (it has no internet)
- **Was:** Windows host side (USB-RNDIS to `192.168.1.1`); relates to `aircard_dump/README.md` Phase 8 host route.
  The AC797 hands out a default gateway (`192.168.1.1`) over DHCP, tying with real adapters at the
  same route metric, so Windows could send general traffic there → "no internet" / traffic
  redirected to the Netgear admin page whenever the hotspot was plugged in.
- **Fixed 2026-07-11:** applied "no gateway on that NIC" via
  `aircard_dump/tools/fix-ac797-route.ps1` (run elevated). Matches the adapter by MAC
  (`00-A0-C6-00-00-00`, alias may shift e.g. "Ethernet 2"), disables DHCP, assigns static
  `192.168.1.50/24` with no gateway/DNS, and adds a persistent route
  `10.9.0.0/255.255.0.0 via 192.168.1.1` so the drone hub subnet stays reachable.
  Verified via `route print`: only the two real adapters hold default routes; AC797 IPv4 DNS
  cleared. Revert with `aircard_dump/tools/unfix-ac797-route.ps1` (also elevated) if ever needed.
  Host-side config only — survives until Windows/DHCP resets it (e.g. adapter reset, driver
  reinstall); re-run the fix script if B7's symptom (Netgear-page redirects) reappears.
