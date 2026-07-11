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
- **Where:** `docs/RC_LINK_SNIFF.md` §11.1, `docs/STATUS_2026-07-07.md` §2, `docs/SENSORS.md` §4.
- **Why:** with 13 sats + valid lat/lon the drone is clearly locked, yet the decoder's
  `fix = (q>>7)&1` on the `58 8b` frame reads **false**. Any test that keys off "is it
  locked" (esp. the planned foil-diff GPS-lock experiment) is untrustworthy until this is fixed.
- **Next action:** re-derive which bit of `58 8b` is the real fix flag from a known-locked
  capture; correct it in `Form1.cs`; re-confirm against a foil-drop capture.
- **Status:** 🔴 open (sats are confirmed-correct; only the boolean `fix` is wrong).

### A2. 🟡 RC-link wire-color table vs decode-verified pin roles are UN-reconciled
- **Where:** `docs/RC_LINK_SNIFF.md` §4 (color table) vs §4 "Empirically confirmed live mapping."
- **Why:** the nominal color table assigns GP2=CSN, GP3=SCLK, GP4=MOSI, GP5=CE, but the
  **decode-verified** roles are **CLK=D2, MOSI=D5** (with D3=MISO). The doc itself flags the
  pad→color assignment "drifted during bring-up." Anyone re-wiring from the color table
  will tap the wrong lines. This already cost days once (MISO-not-MOSI).
- **Next action:** physically re-buzz the pigtail order, then rewrite the §4 color table so it
  matches the decode-verified roles (or add a bold "TRUST THIS ROW" marker). One source of truth.
- **Status:** 🟡 works in practice (we know CLK=D2/MOSI=D5), but the doc is internally contradictory.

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
- **Where:** `RESUME.md` (KEY FINDING + CAVEAT), `README.md` §6 note.
- **Why:** first read as a clean flight-state counter (`00→02→04`), but a later boot showed
  `01→02` — so it is **not** a reliable clean enum. It's still written as part of the SWD hold
  *set*, but don't attribute a fixed meaning to its `0x02`. Risk: building logic on a byte that
  drifts per boot.
- **Next action:** capture the staircase across ≥3 fresh boots; decide if it's a counter, a
  seeded value, or noise; if unreliable, demote it in the hold set and document that plainly.
- **Status:** 🔴 open (load-bearing mode flag is `0x20000230`; `0xbad` is the fuzzy one).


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
  attempted, and the real MM32 part-ID reads (`0x40007080`) were never done. "Blocked" is true
  for the direct dump; it's not fully exhausted.
- **Next action:** do L1 (part-ID) first — cheap; then decide on L3. **Never `stm32f1x unlock`.**
- **Status:** 🟡 blocked-but-not-exhausted; keep off the "done" pile.

---

## B. AC797 (AirCard 797S) — new, rough edges from the first sitting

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
