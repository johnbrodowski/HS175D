# NETGEAR AirCard 797S (AC797S) — Root & Firmware Dump

> ⚠️ **Hardware status (2026-12-23):** This bench AC797S unit is currently **bricked / out of service** after firmware modification and is **not** part of the active HS175D networking path (use direct PC-to-drone-AP Wi-Fi instead). This notebook is preserved as complete reference material.

**A complete, replicable walkthrough of gaining root on a NETGEAR AirCard 797S
mobile hotspot and dumping its firmware — done 2026‑07‑10.**

This is a standalone lab notebook. It is *not* part of the HS175D drone project
(the AirCard is just being repurposed as a router for that bench). Everything
below can be reproduced from scratch on any AC797S with only a USB cable and the
device's admin password.

---

## 0. TL;DR

| | |
|---|---|
| **Device** | NETGEAR AirCard 797S, HW 1.0, FW `NTG9X40C_30.00.08.04` (2019‑11‑21) |
| **SoC** | Qualcomm **MDM9640** (MDM9x40 family), ARMv7, Linux 3.10.49 |
| **Attack chain** | USB‑RNDIS → web admin API → AT‑command port (TCP 5510) → crack Sierra OEM lock → enable telnet → **unauthenticated root shell** |
| **Result** | Full root, complete browsable filesystem + 11 raw partition images |
| **Reversible?** | Yes — set `TELNETENABLE`/`ADBENABLE` back to 0 and reboot |

Nothing in this process **writes** to the device except two engineering flags
(telnet + adb enable). Reads cannot corrupt flash. The device rebooted twice
during raw dumping (see §6) but recovered cleanly every time.

---

## 1. The device

NETGEAR's AirCard 797S is a Qualcomm‑based LTE mobile hotspot. Internally it is
a small ARM Linux computer (the "application processor") sharing silicon with the
cellular baseband. It is a close sibling of the **NETGEAR MR1100 ("Nighthawk
M1")** and **AC815s** — they share the MDM9x40 platform, so MR1100 rooting notes
apply almost verbatim.

```
Manufacturer : Netgear, Incorporated
Model        : AirCard 797S
Revision     : NTG9X40C_30.00.08.04 r6048  2019/11/21
Hardware     : Qualcomm Technologies, Inc MDM9640
Kernel       : Linux 3.10.49-svn5662 armv7l (BusyBox v1.20.2)
RAM          : ~150 MB
```

---

## 2. Prerequisites

- The hotspot connected to the PC by **USB**. It enumerates as a *Remote NDIS*
  network adapter; the PC gets `192.168.1.4`, the device is `192.168.1.1`.
- The device **admin password** (printed value for this unit: `7bLAKi2P`).
- Python 3 on the PC. No special drivers — everything is done over TCP/IP.
- (Everything below uses the helper scripts in [`tools/`](tools/).)

---

## 3. Process — step by step

### Phase 1 — Web admin & the hidden JSON API
The admin UI lives at `http://192.168.1.1`. It is session‑cookie based
(`sessionId`) with a CSRF `secToken`. Logging in and reading full device state:

```bash
# log in (grab the secToken from the home page first), then read everything:
curl -s -c cj.txt -b cj.txt http://192.168.1.1/ -o home.html          # get secToken
TOKEN=$(grep -oE '"secToken":\s*"[^"]+"' home.html | grep -oE '[A-Za-z0-9]{20,}')
curl -s -b cj.txt -c cj.txt http://192.168.1.1/Forms/config \
     --data-urlencode "session.password=7bLAKi2P" \
     --data-urlencode "session.lang=en" \
     --data-urlencode "token=$TOKEN"
curl -s -b cj.txt http://192.168.1.1/model.json      # <-- entire device state tree
```

Control endpoints (all `POST`): `/Forms/config · profile · pinChange · portCfg ·
portFilter · wifiACL · accesscontrol · SchedulerList`.

### Phase 2 — The AT‑command port (TCP 5510)
A full TCP port scan of `192.168.1.1` shows **53, 80, and 5510**. Port 5510 is a
raw **AT‑command modem interface** (it is literally `netcat` piping to the AT
channel, started by `/etc/init.d/atotcp.sh` → `runatotcp.sh`):

```bash
printf 'ATI\r\n' | nc 192.168.1.1 5510        # returns modem identity
```

Many read‑only `AT!` commands work with no auth (`ATI`, `AT!GSTATUS?`,
`AT!CUSTOM?`, `AT!BAND?`). The powerful ones (`AT!USBCOMP`, `AT!CUSTOM=`, band
writes) are gated behind Sierra's OEM engineering lock.

### Phase 3 — Cracking the Sierra OEM lock  ⭐
The gate is a challenge/response:

```
AT!OPENLOCK?  →  <16 hex-char challenge>          (changes every query)
AT!OPENLOCK="<computed response>"  →  OK          (unlocks engineering cmds)
```

The stock password (`A710`) does **not** work — NETGEAR changed it. Instead the
response is computed with the reverse‑engineered **Sierra MDM9x40 keygen**
(algorithm from `bkerler/edl`, `sierrakeygen.py`). We reimplemented it cleanly in
[`tools/openlock.py`](tools/openlock.py) and validated it against a known‑answer
test vector before touching the device:

```
Device generation : MDM9x40
Key (keytable[11]) : 8A 56 03 F0 BB 9C 13 D2 4E B2 45 AD C4 0A E7 52
Init vector        : [7, 3, 0, 1, 5]
Per-byte op        : SierraAlgo(challenge[i], 4,2,1,0,3, 2,0,0)
Self-test          : BE96CBBEE0829BCA  ->  1033773720F6EE66   ✓
```

Run it live (queries the challenge and answers it in one TCP session):

```bash
python tools/unlock.py         # -> "AT!OPENLOCK=... : OK", then AT!CUSTOM=? works
```

### Phase 4 — Enable telnet (+ adb) and reboot
Once unlocked, `AT!CUSTOM=?` lists every engineering flag, including
`TELNETENABLE`, `ADBENABLE`, `NMEAENABLE`, `USBDMDISABLE (DIAG)`, `LOGENABLE`.
Turning on telnet gives a root shell on the LAN with no USB reconfiguration:

```bash
python tools/setflags.py       # re-unlock, set TELNETENABLE=1 + ADBENABLE=1, verify
# then reboot to apply (re-unlock is required after the socket resets):
#   AT!OPENLOCK? / AT!OPENLOCK="..." / AT!RESET
```

The `TELNETENABLE` flag is stored in NV, so **telnet survives reboots** (including
the accidental ones in §6).

### Phase 5 — Root shell
After ~60 s the device returns and telnet is open on port 23, dropping **straight
to a root prompt with no password**:

```
$ telnet 192.168.1.1
/ # id
uid=0(root) gid=0(root)
```

(The scripts talk raw sockets and handle telnet IAC negotiation — see
[`tools/sh.py`](tools/sh.py), a reusable "run commands as root" helper.)

### Phase 6 — Firmware dump
No SD card, but the device has `nc`, `dd`, `tar`. To avoid Windows inbound‑firewall
issues, the **PC connects *to* the device**: the device runs a one‑shot listener
per file, the PC drains it to disk.

```
device:  <producer> | nc -l -p 9000        # e.g. cat /dev/mtdblock6, or tar czf - ...
PC:      connect 192.168.1.1:9000 → write file
```

Two dump types (both done by [`tools/pull.py`](tools/pull.py)):

1. **Browsable filesystem** — `tar czf -` of the live rootfs → `rootfs_full.tar.gz`.
2. **Raw partition images** — `cat /dev/mtdblockN` per partition → `raw/mtdN_name.img`
   (uses the ECC‑corrected `mtdblock` nodes, not the raw `mtd` char devices).

```bash
python tools/pull.py tar        # the browsable filesystem archive
python tools/pull.py safe       # data/Linux partitions, health-checked, one at a time
```

> ### ⚠️ Watchdog gotcha (important!)
> **Raw‑reading partitions that the live modem/boot subsystem owns crashes the
> device** (a hardware watchdog reboots it). Confirmed offenders: **`mibib`,
> `efs2`** (and by extension `tz`, `rpm`, `modem`). Ordinary Linux/data
> partitions read fine. This is *not* damage — reads never corrupt flash, and the
> box recovers with root intact — but do **not** try to dump the modem/boot
> partitions on a running system. Get them offline via Qualcomm EDL mode if you
> ever truly need them (and never write them back).
>
> `pull.py safe` skips the dangerous partitions and runs a uptime/temp health
> check between each read so it aborts the moment anything wobbles.

### Phase 7 — WiFi Offload (outward‑to‑drone) & WiFi/USB coexistence  ⭐
Goal: make the AirCard join an *existing* WiFi network as a **client** (station),
so PC → AirCard → drone AP. Investigated 2026‑07‑11.

**The dx offload list is a dead end — do not use it.** The data engine exposes
`Wlan.Offload.SimplifiedNetworkList` (schema hint
`<SSID>,<passphrase>,<encryption_type>,<display_name>,<priority>`) but the
record‑store path is **OEM‑gated/stubbed**:

- `dx -c Wlan.Offload.SimplifiedNetworkList -a '<data>'` → `Error: Format/Parse`
  for **any** value — swept every encryption enum (0–10 + strings) and every
  field count (1–15), even a bare `AAA`. (The `-a` mechanism itself works: adding
  a correctly‑formatted record to `Wlan.Offload.BlockList` returns `tag:0`.)
- The privileged web handler `POST /Forms/offloadNetwork` returns HTTP 204 but
  persists **nothing** (neither in‑memory nor NV).
- Static RE of `NetgearWebApp` confirms the stored record is 5 fields
  (`formatOffloadNetwork` → `snprintf "%s,%s,%s,%s,%u"`); the 17‑field template
  `%s,%u,%u,%u.%u.%u.%u,…` belongs to the *enterprise* `NetworkList`, not
  Simplified. So no format trick is missing — the store path is simply dead.

**The real offload path is live and driveable.** QCMAP (`QCMAP_ConnectionManager
/etc/mobileap_cfg.xml`) runs the device in **`<WlanMode>AP-STA`**:

| iface | role | process |
|-------|------|---------|
| **wlan1** | Access Point | `hostapd -B /tmp/hostapd.conf` (SSID `NTGR_ACE7`) |
| **wlan0** | **Station** (outward client) | `wpa_supplicant -i wlan0 -Dnl80211 -c /tmp/wpa_supplicant.conf` |

Drive the station directly, bypassing the gated list:

```bash
wpa_cli -i wlan0 status          # wpa_state=DISCONNECTED (ctrl sock /var/run/wpa_supplicant/wlan0)
wpa_cli -i wlan0 add_network     # → 0
wpa_cli -i wlan0 set_network 0 ssid '"DRONE_SSID"'
wpa_cli -i wlan0 set_network 0 psk '"DRONE_PASS"'
wpa_cli -i wlan0 enable_network 0
# then route wlan0 (uplink) → wlan1 / rndis0
```

Requires the **target AP powered on** to associate. Caveat: QCMAP owns the
supplicant, so `wpa_cli`‑added networks may need to coexist with / beat QCMAP's
own reconfig. `QCMAP_StaInterface` (8 KB ELF) is only event‑notify glue
(→ `/etc/qcmap_sta_uds_file`), not where networks are set.

> **Automated in the HS175D app.** The AirCard tab's **Enable + Connect** button
> (`OffloadStation.Connect` → `/tmp/offload-connect.sh`) drives exactly this
> `wpa_cli` station path — **not** the dead `Wlan.Offload.*` dx keys — and first
> calls `AircardRoot.EnsureRoot`, which auto‑runs Phase 3–4 (AT!OPENLOCK keygen →
> `TELNETENABLE`/`ADBENABLE` → `AT!RESET`) if telnet isn't already up. Leave the
> passphrase blank for an open AP (a drone), fill it for a WPA2 AP.

**WiFi + USB at the same time — it's a power‑save behavior, not a lock.**
Two flags already permit WiFi on USB (`Power.WiFiOffOnPCUsb=0`,
`Power.WiFiOffOnTethered=0`), but `<WLANEnableAtBootup>0` (off at boot) plus the
**idle‑standby timers** put the whole radio subsystem to sleep — which is why the
hotspot vanished from the WiFi list when the screen went off. Fix (persists to NV):

```bash
dx -c Power.StandbyOnUsbIdleTimer  0   # was 300 — the USB culprit
dx -c Power.StandbyOnAcIdleTimer   0   # was 300 — wall charger, no PC
dx -c Power.StandbyOnBattIdleTimer 0   # was 300 — battery only
dx -c Wlan.WifiEnabled 1
dx -c Wlan.WifiRestart 1               # QCMAP respawns hostapd + wpa_supplicant
```

After this the LCD can still dim/sleep, but the radio stays up → SSID remains in
the WiFi list and associable while USB is connected. Revert any timer with
`dx -c Power.Standby...IdleTimer 300`. (Trade‑off: with all three at 0 the unit
never idle‑sleeps, so slightly more battery drain / heat off‑USB.) Note the main
AP encryption uses the **compact** enum `WPA2AES`; offload uses the underscore
form `WPA2_Personal_AES` — different tables.

### Phase 8 — Multiple drones at once, non-colliding  ⭐
Every Holy Stone drone is `192.168.100.1` handing out `192.168.100.x`, so joining
two would collide. Solved **entirely on the AirCard** — **the drones are never
touched** (critical: their only recovery path is their own WiFi; no SWD/UART).

Radio capability (`iw phy` interface combos): one PHY, `#{managed} <= 3, #channels
<= 2` → **2 drones on different channels, or 3 sharing channels.** Throughput is
time-sliced (fine for control + ~one video stream).

Mechanism (needs no `veth`/`macvlan` — neither is compiled in): per-drone station
VAP + **1:1 NETMAP** remap + **fwmark policy routing**. Each drone is presented to
the PC as a private subnet:

```
drone A  wlan0 → 10.9.1.1        drone B  wlan2 → 10.9.2.1   (both really 192.168.100.1)
```
Packet path: PC→10.9.N.1 → mangle marks it N → NETMAP rewrites dst to the real
`192.168.100.x` → fwmark routes it out that drone's radio → MASQUERADE so the drone
replies to us → conntrack reverses everything. Per-interface neigh entries
(`192.168.100.1 dev wlanN`) prevent ARP conflict.

Tool: [`tools/multidrone.sh`](tools/multidrone.sh) (install to `/tmp` on the AirCard):
```bash
sh /tmp/multidrone.sh add 1 HolyStoneFPV_2.4G_50043d   # slot1 → 10.9.1.1 (reuses QCMAP's wlan0 STA)
sh /tmp/multidrone.sh add 2 HolyStoneFPV_2.4G_xxxxxx   # slot2 → 10.9.2.1 (new wlan2 VAP + own supplicant)
sh /tmp/multidrone.sh status
sh /tmp/multidrone.sh del 2
```
On the PC, one summary route covers all slots: `route add 10.9.0.0 mask 255.255.0.0
192.168.1.1`. Then drone A = `10.9.1.1:{21,5555,4646}`, drone B = `10.9.2.1:…`.

Status 2026-07-11: **slot 1 verified end-to-end** (PC `ping 10.9.1.1` → TTL 63,
0% loss). Slot 2+ (VAP + dedicated supplicant) is built but **unverified until a
2nd drone is powered**; QCMAP may contend for extra VAPs. Not persistent (RAM +
QCMAP-owned) — re-run after a reboot or drone sleep.

> **Automated in the HS175D app (slot 1).** The AirCard tab's **One-Click Bridge**
> (`DroneBridge.Run`) now does the whole slot-1 path as staged, fail-fast steps:
> preflight reachability → auto-root → keep the radio awake (all three standby
> timers) → push `multidrone.sh` + join → verify from the AirCard → **run the PC
> side itself** (`PcNet.Ensure` applies this Phase-8 static-IP + route setup,
> elevated, only if not already present) → **verify 10.9.1.1 answers from the PC**.
> So `fix-ac797-route.ps1` no longer has to be run by hand; it remains the manual
> reference (and `PcNet` embeds its exact logic).

---

## 4. What's in this folder

```
aircard_dump/
├─ README.md                ← this file
├─ MANIFEST.txt             ← md5 + byte sizes of every dumped file
├─ .gitignore               ← keeps the big binaries out of git (docs/tools tracked)
├─ rootfs_full.tar.gz       ← the complete BROWSABLE filesystem (4037 files, 85 MB)
├─ tools/                   ← the exact scripts used (reproducible)
│   ├─ openlock.py          ← Sierra MDM9x40 OPENLOCK keygen (self-validating)
│   ├─ unlock.py            ← live: query challenge → answer → unlock
│   ├─ setflags.py          ← unlock → enable TELNETENABLE + ADBENABLE
│   ├─ sh.py                ← reusable root-telnet "run command" helper
│   └─ pull.py              ← firmware/partition dumper (health-checked)
└─ raw/                     ← byte-exact partition images (11 of 20; see below)
```

### Partitions captured (raw, byte‑exact)
`sbl · boot · scrub · misc · recovery · fota_none · recoveryfs · pad1 · userrw ·
cust · persist` — **103.7 MB total**, checksums in `MANIFEST.txt`.

### Partitions intentionally **not** captured
- **Modem/boot‑owned (unsafe to read live):** `mibib · efs2 · tz · rpm · modem`
  — these reboot the device; they are also *never‑rewrite* partitions.
- **Redundant with the tar:** `system` (= the rootfs, already browsable in the
  tarball) and `hdata` (= `/mnt/hdata`, also in the tarball).
- **Skipped by choice:** `ntgfota` (117 MB FOTA update store — the only genuinely
  new item left; not pulled to avoid another watchdog reboot).

### Full flash map (for reference)
```
mtd0  sbl        mtd5  aboot     mtd10 recovery    mtd15 userrw
mtd1  mibib      mtd6  boot      mtd11 fota_none   mtd16 hdata
mtd2  efs2       mtd7  scrub     mtd12 recoveryfs  mtd17 ntgfota
mtd3  tz         mtd8  modem     mtd13 system      mtd18 cust
mtd4  rpm        mtd9  misc      mtd14 pad1        mtd19 persist
```

---

## 5. Using the dump

**Browse the filesystem** (everything readable, no special tools):
```bash
mkdir rootfs && tar xzf rootfs_full.tar.gz -C rootfs
# then explore rootfs/etc, rootfs/usr, rootfs/firmware/image (modem+wifi blobs), ...
```

**Unpack the UBIFS raw images** (`userrw`, and if you ever grab `system`/`hdata`)
with `ubi_reader`:
```bash
pip install ubi_reader
ubireader_extract_files raw/mtd15_userrw.img -o userrw_extracted
```

**Firmware blobs** — `rootfs/firmware/image/` holds the loadable modem
(`modem.b00`–`modem.b20`, `modem.mdt`), WiFi (`qwlan30.bin`, `bdwlan30*.bin`), and
DSP/BT firmware as files. Load these directly into Ghidra/IDA; no partition
extraction needed.

---

## 6. Access & credentials reference (this unit)

| What | Value / location |
|---|---|
| Device IP / host | `192.168.1.1` / `mywebui` |
| Admin web password | `7bLAKi2P`  (also in `/mnt/userrw/ntgnv/ADMINPASS`) |
| WiFi SSID / pass | `NTGR_ACE7` / `d436UoP6` (guest `NTGR_ACE7-5G`) |
| Root shell | `telnet 192.168.1.1` (port 23, no password) |
| Root pw hash | `/etc/passwd`: `root:C98ULvDZe7zQ2` (DES; likely factory‑default) |
| AT port | `nc 192.168.1.1 5510` |
| Config engine | `dx <group>` to read, `dx -c <group.item> <val>` to write |
| NV store | 329 plaintext files in `/mnt/userrw/ntgnv/` |

---

## 7. Reverting / cleanup

Telnet + adb root are currently **on and unauthenticated** — anyone on this
device's WiFi/USB can reach the root shell. Fine for a bench unit; to close it
back up when finished:

```
# via the AT port (re-unlock first), or from the root shell using dx / at:
AT!OPENLOCK?  /  AT!OPENLOCK="..."
AT!CUSTOM="TELNETENABLE",0
AT!CUSTOM="ADBENABLE",0
AT!RESET
```

A factory reset (web UI or `AT!` ) also clears the flags. The device additionally
has a `recovery` partition and Qualcomm EDL mode as independent fallbacks.

To restore **stock power/standby behavior** (see Phase 7 — these were zeroed so
WiFi stays up on USB):

```
dx -c Power.StandbyOnUsbIdleTimer  300
dx -c Power.StandbyOnAcIdleTimer   300
dx -c Power.StandbyOnBattIdleTimer 300
```

---

## 8. Don't‑brick rules

- **Never write** `aboot`, `tz`, `rpm`, `mibib`, `modem`, `efs2` — bricking or
  loss of cellular calibration lives here.
- **Never** `nandwrite` a raw image back unless you fully understand OOB/ECC; the
  images here are ECC‑corrected `mtdblock` reads, not raw‑with‑spare.
- Don't cut power during any flag write / reboot — let it reboot itself.
- Reads are always safe; the reboots seen here were watchdog resets from reading
  modem‑owned partitions, not corruption.

---

## 9. Prior art — who's done this before (and where they stopped)

Short version: **the family method is well documented on sibling models; this
exact model — and this depth — is not.** None of the work below was used here
(this was done independently from the AT port up), but it's worth recording for
context.

### On the sibling models (MDM9x40 family) — extensively documented
The **NETGEAR MR1100 "Nighthawk M1"** shares the same Qualcomm MDM9x40 platform.
Two independent public routes to root exist:

1. **AT!OPENLOCK + sierrakeygen → enable telnet** — the same chain used here.
   Documented on forums like *Wireless Joint* and *cdmagurus*. The keygen
   (`bkerler/edl`) explicitly supports device generation `MDM9x40`.
2. **Command‑injection vuln** — Michael Callahan's Medium writeup used a DefCon 27
   config‑API injection bug plus a firmware downgrade to inject `busybox telnetd`,
   landing at `root/oelinux123`.

**How far they got:** almost everyone **stopped at "I have a root shell."**
Callahan's article ends at the shell (it was step 1 of a carrier‑conversion
project). The forum community mostly used root for **LTE band‑locking** and
**carrier conversion** — not filesystem/partition archaeology. No sibling writeup
found does a full partition‑level firmware dump.

### On the AC797S specifically — essentially nobody, and not for this
Search the AC797S / "AT&T Unite Express 2" and virtually **everything is carrier
SIM‑unlocking** (Howard Forums, DC‑unlocker, cellcorner, YouTube) — a completely
different goal (unlock the *SIM* for another network, not root the OS). No public
writeup of rooting the AC797S, enabling telnet, or dumping its firmware was found.
Tellingly, sierrakeygen's MDM9x40 device list names the **MR1100, AC815s, AC785s**
— **not** the AC797S. The family method was proven on cousins; this exact unit
wasn't in anyone's published list.

### What this notebook adds
| | Typical sibling writeups | This work |
|---|---|---|
| Target model | MR1100 / AC81x / AC78x | **AC797S** (not in documented lists) |
| Method | AT!OPENLOCK keygen *or* injection vuln | AT!OPENLOCK keygen (reimplemented + self‑validated) |
| Endpoint reached | root shell | root shell **+ full recon** |
| Firmware dump | not documented | **browsable rootfs + 11 byte‑exact partitions** |
| New findings | — | **modem‑owned‑partition watchdog reboot**; dormant `Wlan.Offload` (`Supported=1`) station mode |

They proved the door could be opened on the cousins and walked away at the
threshold. Here we opened it on a model nobody had published, then mapped the
whole house.

**Sources:** Callahan – *Gaining root on the MR1100* (Medium) · Wireless Joint –
*enable root telnet* (wirelessjoint.com) · cdmagurus – *MR1100 adb/root* ·
`bkerler/edl` sierrakeygen · DC‑unlocker & Howard Forums – *AC797S carrier unlock*.

---

## 10. References

- `bkerler/edl` → `edlclient/Tools/sierrakeygen.py` (the OPENLOCK algorithm)
- MR1100 rooting write‑ups (mt‑tech.fi "Enable diag on Netgear MR1100") — same
  MDM9x40 recipe, applies to the AC797S.
- Qualcomm MDM9640 / Sierra Wireless AT command reference.

---

## 11. The multi-drone hub — what it is, prior art & why it's novel

The end product of Phases 7–8 is a **rooted LTE hotspot repurposed as a
transparent multi-drone gateway**: a PC on USB reaches several Holy Stone drones
at once — each remapped to its own non-colliding subnet — **without modifying a
single drone.** This section records what that actually is, since it doesn't map
cleanly onto any one existing category.

### The one-line description
> A **concurrent multi-STA Wi-Fi-to-USB gateway** that transparently aggregates
> multiple **identical-subnet, unmodifiable endpoints** via **1:1 NAT (NETMAP) +
> fwmark policy routing**, running on **repurposed carrier hardware**.

Plain-language names, by framing: **multi-drone bridge hub** / **drone
aggregation gateway** (function) · **overlapping-IP Wi-Fi concentrator** (guts —
essentially a tiny carrier-grade-NAT box, but for Wi-Fi client links) ·
**rogue-hardware drone hub** (a *cellular hotspot* doing it).

### Prior art — the pieces exist separately; the combination wasn't found
| Field | What exists publicly | Why it's not this |
|---|---|---|
| **Drone swarms** (Skybrush, ArduPilot, PX4, CollMot) | Many drones → one GCS; IP collisions solved by **configuring the drones** (static IPs in separate /24s, DHCP off, unique MAVLink IDs) | Requires **open flight stacks you control**. Useless for fixed-firmware consumer drones that hardcode `192.168.100.1` and can't be renumbered. |
| **Overlapping-IP NAT** (Linux netns+veth; pfSense 1:1 NAT) | The canonical fix for two LANs with the same subnet | Always **wired VMs/LANs on a real server/router with `veth`**. Not Wi-Fi client links, and not on an embedded box where `veth`/`macvlan` don't exist. |
| **Consumer Wi-Fi drone RE** (Hackaday, `reversing-wifi-uav`, "landed a drone with my PC") | Reverse a **single** drone, fly it from a PC's own radio | One drone, no hub, no multiplexing, no identical-IP aggregation. |
| **Rooted-hotspot repeater/bridge** (Android/Magisk) | Root a phone for AP+STA / repeater | Single upstream, no multi-endpoint NAT, not aimed at overlapping-IP devices. |

The novelty is the **mashup**: ISP/datacenter overlapping-IP NAT, applied to
**unmodifiable consumer drones**, on a **rooted LTE hotspot**, driven over USB —
because the endpoints are identical *and* off-limits (their only recovery path is
their own Wi-Fi; there is no trusted SWD/UART). No published work combining these
was found (searched 2026-07-11).

### Why the target matters — "toy" drones are secretly capable platforms
A $200–300 Holy Stone / Syma-class drone already ships with a **Linux SoC
(RV1109) + NPU**, front **and** downward cameras, Wi-Fi, GPS, optical-flow
position hold, and a real-time flight MCU. Building that yourself costs multiples
more. The catch is that the vehicle is **completely locked** — the stock app
exposes a sliver, and everyone else gets a sealed appliance.

This project's drone-side RE (root via FTP/adb, the Wi-Fi + `ttyS1` protocol map,
the control/arm path) **unlocks that hardware**, and the hub here makes it
**multipliable**. Net effect: locked consumer drones become **open, programmable,
swarm-able platforms** — the capability everyone pays for but nobody gets, made
usable, and made to scale, without touching the vehicles.

**Sources:** [Skybrush 250-drone setup](https://skybrush.io/blog/2024-01-11-setting-up-skybrush-for-more-than-250-drones/) ·
[ArduPilot swarm](https://www.beyondrobotix.com/blogs/tutorials/how-to-set-up-a-drone-swarm-with-ardupilot) ·
[overlapping-IP netns/veth NAT](https://blog.christophersmart.com/2020/03/15/using-network-namespaces-with-veth-to-nat-guests-with-overlapping-ips/) ·
[pfSense 1:1 NAT for overlapping LANs](https://forum.netgate.com/topic/190737/nat-to-reach-devices-in-two-different-lans-with-same-ip-addresses) ·
[reversing-wifi-uav](https://github.com/FahrulRPutra/reversing-wifi-uav) ·
[Hackaday drone RE](https://hackaday.io/project/56102-reverse-engineering-a-drone) ·
[HN: reversed a drone, landed with a PC](https://news.ycombinator.com/item?id=42532014).
