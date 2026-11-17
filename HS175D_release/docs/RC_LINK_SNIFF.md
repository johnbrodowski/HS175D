# RC Link Sniffing — Tapping the MM32 ⇄ BK2425 SPI Bus

_Workstream started 2026-07-01. This is the newest control vector: intercept (and
ultimately impersonate) the **2.4 GHz RC link** that carries the drone's **arm
authority** — the one gate that WiFi (`CMD_VEHICLE_MODE_SET` = NULL handler) and SWD
never cleanly solved. See the main [`README.md`](../README.md) §5 for why arm/mode is
RC-only, and [`docs/RESEARCH.md`](RESEARCH.md) for protocol-family context._

---

## 1. Why the RC link

The flight controller (MM32F103) is armed **only** by the RC transmitter over its own
RF link, invisible to the SoC. Every software/WiFi path bottoms out at the NULL
`CMD_VEHICLE_MODE_SET` handler, and the SWD SRAM-hold is a brute-force *overpower* of
firmware outputs, not a clean arm. **The RC link is the real lever.** If we can read
(then replay/impersonate) what the RC MCU sends its radio, we get the arm/bind/channel
protocol directly — the black box at the center of the project.

Rather than sniff the RF over the air (needs a matching transceiver, hop-sequence,
bind), we tap the **SPI bus between the RC transmitter's MCU and its radio chip** on the
bench — ground truth, no RF demod required.

---

## 2. The target hardware

The **RC243** 2.4 GHz transmitter link is:

- **Radio:** **BK2425** — a Beken nRF24L01+ **clone** (same SPI command set, register
  map, and air protocol family as the Nordic nRF24L01+). 1.9–3.6 V.
- **PA:** an **AT2401C-class** front-end (QFN marked `82D` / `AJI`) — transparent to the
  digital protocol; it only boosts the RF output.

Because the BK2425 is nRF24-compatible, an **nRF24L01+ module can impersonate the link**
once the protocol/channel/hopping are known — that is the endgame tool (see §9).

### BK2425 pinout (from the module datasheet — iot-rf.com)

Pin 1 is nearest the RF-die corner; count down the header:

| Pin | Name | Role | Tap? |
|----:|------|------|------|
| 1 | **VDD** | 1.9–3.6 V supply | ❌ never probe |
| 2 | **CE** | Chip-enable (TX/RX activate) | optional (dropped — see §6) |
| 3 | **CSN** | SPI chip-select, **active-low** ("CSN=0 valid") | yes (via resistor) |
| 4 | **SCLK** | SPI clock | yes |
| 5 | **MOSI** | SPI data in (MCU → radio) — **the payload we want** | yes |
| 6 | **MISO** | SPI data out (radio → MCU) | later |
| 7 | **IRQ** | Interrupt | no |
| 8 | **GND** | Ground | yes (shared reference) |

---

## 3. The tool: Raspberry Pi Pico as a logic analyzer

We use a **Raspberry Pi Pico flashed with the `sigrok-pico` firmware** (pico-coder
build) as a cheap SPI logic analyzer. It enumerates over **USB CDC** as a virtual COM
port: **VID `2E8A` / PID `000A`**, e.g. `COM8`.

> This is a **different Pico role** from the SWD probe (`debugprobe`) in README §6. Same
> board, different firmware. Keep them straight.

**Silkscreen convention (locked):** hold the Pico with **USB at the top**; down the left
edge the pins run `GP0, GP1, GND, GP2, GP3, GP4, GP5`. We use the contiguous block
**physical pins 3–7**. The sigrok channel number **matches the GP number** (GP2→D2,
GP3→D3, …), which is the mnemonic that keeps wiring sane.

Always wire by **silkscreen label (GPn / GND)**, never by physical pin number.

---

## 4. Wiring — soldered pigtails + color code

Thin wires are **soldered directly to the module header pads** and led out to **Dupont
female ends**; the Pico jumper harness clips onto those. (Soldered stubs are low-
capacitance and don't slip/short like IC clips on a fine-pitch header — verified clean
under magnifier + multimeter.)

### Locked wire-color code

| Wire color | Pico pin | Pico silkscreen | sigrok ch | BK2425 pad | Signal (nominal) | **Decode-verified (TRUST THIS)** |
|------------|---------:|-----------------|-----------|------------|-------------------|-----------------------------------|
| **Purple** | 3 | **GND** | ground ref | pin 8 GND | ground (mandatory) | ground (agrees) |
| **Green**  | 4 | **GP2** | **D2** | pin 3 CSN | chip-select (via 1 kΩ — §6) | **SCLK** (contradicts nominal) |
| **Yellow** | 5 | **GP3** | **D3** | pin 4 SCLK | clock | **MISO** (contradicts nominal) |
| **Blue**   | 6 | **GP4** | **D4** | pin 5 MOSI | data in | flat / no signal observed (contradicts nominal) |
| **Orange** | 7 | **GP5** | **D5** | pin 2 CE | chip-enable (dropped — §6) | **MOSI** (contradicts nominal) |
| _red / tan_ | 9 | GP6 | D6 | pin 6 MISO | radio replies (reserve — add later) | not yet captured (D6 excluded from the contiguous D2-D5 pick) |

> **The "Signal (nominal)" column is the un-reconciled pad→color hypothesis — do not wire from it.**
> Use the bolded decode-verified column, or jump to "Empirically confirmed live mapping" below.
> The physical pigtail order still needs a re-buzz to explain *why* they disagree (see A2 in
> `ATTENTION.md`); until then this table is the single place both claims live side by side.

**Rules:**
1. **No power wire.** The analyzer only *listens*; the module is powered by the RC.
   Never run 3V3 to the module. **Purple = GND (pin 8) is the only ground and is
   mandatory** — it's the shared reference for both boards.
2. **Nothing on VDD (pin 1)** — touching the rail can back-feed the Pico or drag supply.
3. Colors ↔ Pico pins are fixed; only the *module-side* pad each color clips to varies.

### Empirically confirmed live mapping

During a working capture the **decoder-verified** roles are:
- **D2 = SCLK** (clean, even, continuous clock — the SPI clock signature)
- **D5 = MOSI** (carries real data: boot config bytes, then the live `25<ch> A0<payload>` stream)
- **D3 = MISO** (radio→MCU replies — an early capture mistook this for MOSI; it is **not** MOSI)
- **D4** flat

> ⚠️ The physical pad-to-color assignment drifted during bring-up; trust the
> **decode-verified** roles above (**CLK on D2, MOSI on D5**) over the nominal color table
> until the pigtail order is re-reconciled against the §2 pinout. Capture the **contiguous**
> block `D2,D3,D4,D5` (this sigrok-pico build fails on a non-contiguous pick like `D2,D5`)
> and decode D2/D5. Functionally the tap works: we get correct MOSI bytes.

---

## 5. Why probing kills the remote — and the fix

**Symptom:** with the Pico attached, the RC would not boot (no power-on beep) and the
drone wouldn't respond. Isolation test (pull one probe at a time, listen for the beep):
**the RC won't boot if CE *or* CSN is connected directly to the Pico.** SCK and MOSI are
harmless.

**Cause:** CE and CSN are **level-sensitive control lines**. CSN must idle **high**
(deselected) and CE at a defined level at boot; the Pico's input pin (internal pull /
leakage) tugs those two off their idle level just enough that the radio mis-initializes,
so the MCU never gets "radio OK." SCK/MOSI are hard-driven push-pull with don't-care
idle levels, so a light load doesn't matter.

**Fix — series resistor:**
- **Drop CE entirely** (orange off, permanently). We don't need CE to read the protocol
  — one problem eliminated at zero cost.
- **Put a series resistor (1 kΩ, range 1 k–4.7 k) in the CSN line**, between the CSN
  pigtail and the Pico input. A logic-analyzer input is high-impedance, so the resistor
  barely changes the reading, but it **decouples the Pico from the bus** so the MCU's
  push-pull output wins and CSN idles high again → the RC boots normally **and** the
  decoder gets clean CS# framing.

> Without CS# the SPI decoder **free-runs** (guesses byte boundaries by counting 8
> clocks), so byte values can be misaligned. CS# framing via the 1 kΩ trick is what turns
> guessed bytes into trustworthy, correctly-aligned command bytes.

---

## 6. Software stack

Two front-ends over the **same** libsigrok backend and the **same** `raspberrypi-pico`
driver + SPI protocol decoder:

| Tool | Role | Installed at |
|------|------|--------------|
| **PulseView** | GUI capture/scope | `C:\Program Files\sigrok\PulseView\pulseview.exe` |
| **sigrok-cli** | headless capture + decode (**preferred**) | `C:\Program Files\sigrok\sigrok-cli\sigrok-cli.exe` (v `0.8.0-git`) |

### Install requirements (important)

- **You MUST use NIGHTLY builds.** The `raspberrypi-pico` driver does **not** exist in
  stable PulseView 0.4.2 (or stable sigrok-cli). If the driver list shows only
  `fx2lafw` and no `raspberrypi-pico`, the build is too old — get the nightly from
  <https://sigrok.org/download/binary/>.
- `fx2lafw` is for Cypress-FX2 Saleae clones — **it will never find the Pico.** The
  correct driver is **`raspberrypi-pico`**.
- Connection: driver `raspberrypi-pico`, serial port = the Pico's COM (e.g. `COM8`),
  baud **921600** (nominal only — it's USB-CDC, speed is really full-USB).

### PulseView connection-jam recovery (it *will* wedge)

The Pico's CDC port has a single owner. A failed "Scan for devices" leaves PulseView
holding the port **and** the firmware mid-handshake; every retry re-jams it. **Never
spam Scan.** To recover:

1. Kill **every** `pulseview.exe` process (not just the window).
2. **Poke the serial port once** to flush the firmware — open it, send `*` (abort), close
   cleanly. (PowerShell `System.IO.Ports.SerialPort`, or `sigrok-cli --scan`.)
3. Reopen PulseView → Scan **once**.

If the Pico vanishes from **all** COM ports (and other serial devices drop too), it's a
**USB cable/power disconnect**, not software — reseat the cable. A Pico in BOOTSEL shows
as an `RPI-RP2` removable drive (VID `2E8A`/PID `0003`), meaning the firmware isn't
running.

**sigrok-cli avoids most of this** — it opens, captures, and releases the port per
command, so there's no lingering GUI owner to wedge.

---

## 7. Capture & decode procedure (sigrok-cli)

Free the port first (`Stop-Process -Name pulseview`), confirm the Pico's COM, then:

```powershell
$cli = "C:\Program Files\sigrok\sigrok-cli\sigrok-cli.exe"

# scan / sanity
& $cli --driver raspberrypi-pico:conn=COM8 --scan

# capture + decode MOSI (CLK=D2, MOSI=D5, free-running; add cs=D4 once resistor is in)
# NOTE: capture the CONTIGUOUS block D2,D3,D4,D5 — this sigrok-pico build fails on a
# non-contiguous pick like D2,D5 ("Cannot remove non-existing event source"). Decode D2/D5.
& $cli --driver raspberrypi-pico:conn=COM8 `
    -c samplerate=6000000 `             # >=6 MHz to lock the ~1 MHz SPI clock reliably
    --channels D2,D3,D4,D5 `
    --samples 12000000 `                # 12M @ 6MHz = 2s (raise for longer windows)
    -P spi:clk=D2:mosi=D5:cpol=0:cpha=0:bitorder=msb-first:wordsize=8 `
    -A spi=mosi-data
```

**SPI decoder settings:** CLK on the clock line (D2), MOSI on the data line (D5),
**CS# = active-low** (add once CSN is wired through the 1 kΩ), **CPOL 0 / CPHA 0**,
**MSB-first, 8-bit word** (nRF24/BK24xx convention).

**Capture-window math:** `time = samples ÷ samplerate`. 1 M @ 6 MHz ≈ 0.17 s (too short
to catch a stick move). Raise **sample count** (12 M→2 s, 24 M→4 s); keep **≥6 MHz** so the
~1 MHz SPI clock locks reliably (4 MHz was marginal — see §8.1).
sigrok-cli max samples = 1e9; the practical limit is the Pico's USB streaming bandwidth
(step down if it reports dropped samples).

---

## 8. Findings so far

### 8.1 SPI tap + decode (2026-07-01) — DONE

- ✅ **Full tap chain works** end-to-end: probe → Pico (`sigrok-pico`) → `raspberrypi-pico`
  driver → SPI decoder → decoded MOSI bytes. Confirmed identical in PulseView and sigrok-cli.
- ✅ **Live mapping = CLK on D2, MOSI on D5** (capture **contiguous** `D2,D3,D4,D5` — this
  sigrok-pico build fails on a non-contiguous pick like `D2,D5` with "Cannot remove
  non-existing event source"; decode D2/D5 out of the four). Needs **6 MHz** to lock.
- ✅ **Steady-state frame decoded:** `25 <ch>  A0 <10-byte payload>`. Only two commands in
  normal operation: `0x25` (W RF_CH, set hop channel) and `0xA0` (W_TX_PAYLOAD).
- ✅ **Air payload (10 bytes):**
  - GPS/idle: `7E 00 00 00 00 20 00 00 00 B3`
  - OPTICAL : `7E 00 00 00 00 20 40 00 00 73`  — **byte 6 = 0x40 = optical-mode flag**.
    byte0 bit0 (`7E→7F`) = a 2nd button.

  > **HELD vs MOMENTARY — reconciled 2026-07-11.** The **real RC transmits the mode change as a
  > *momentary* assertion** at the button-press edge: the source capture
  > [`dumps/rc_boot_config_2026-07-01.txt`](../dumps/rc_boot_config_2026-07-01.txt) notes *"the mode
  > bit is a MOMENTARY command — RC asserts ~17 frames at the toggle edge,"* and
  > [`docs/WRITEUP.md`](WRITEUP.md) §2.4 describes the same transient pulse. This line originally read
  > "HELD continuously," which **mis-summarized that capture** (the error then propagated to
  > `README.md` and the `rc-link-boot-config` memory). **Our impersonator
  > ([`esp32_nrf24_optical_tx.ino`](../esp32_nrf24_optical_tx/esp32_nrf24_optical_tx.ino)) instead
  > *holds* `byte6=0x40` continuously while in optical — and it works**, because the drone accepts a
  > sustained assertion as well as the edge. So: **real RC = momentary pulse; impersonator = held;
  > drone honors both.** (Exact pulse length is unsettled — the capture says ~17 frames ≈ 75 ms, the
  > writeup says ~1.75 s; not re-measured.)
- ✅ **Hop pattern (from gps_base.sr, 8 MHz/6 s):** fixed rotation **19→29→39→49**, exactly
  **2 packets/channel**, packet period **~4.4 ms** (~227 pkt/s), each channel revisited ~35 ms.
- ✅ **Boot config burst captured** (controller power-ON — the radio is configured at
  power-on, NOT at the arm gesture). Full recipe in [`dumps/rc_boot_config_2026-07-01.txt`]:
  TX_ADDR=`AB AC AD AE AF`, AW=5, 1 Mbps, 2-byte CRC, EN_AA off, hop `09→19/29/39/49`.
- ⚠️ **ALL of the above is from a FREE-RUNNING decode — no CS# framing.** Byte boundaries
  are guessed. See §8.2: this is now the prime suspect.

### 8.2 Impersonation attempt (2026-07-02) — TX PROVEN, PARAMS SUSPECT

Built [`esp32_nrf24_optical_tx`](../esp32_nrf24_optical_tx/) — an ESP32 + nRF24L01+ that
emulates the RC's exact cadence/hop pattern and streams the mode frames (`o`=optical,
`g`=GPS). `printDetails` confirms the config took (addr `0xafaeadacab`, 1 Mbps, CRC-16,
RX_PW `0x0a`=10). Results:

- ❌ **Drone: no effect.** Tried burst, continuous hold, and full RC-cadence emulation;
  with the real RC off AND with the C# app connected + flight-controls enabled (co-inject).
  No mode change in any configuration.
- ✅ **TX pipeline is perfect.** `radio.write()` returns `ok=216 fail=0`/s — the chip is
  keying packets out at the right rate.
- ✅ **LOOPBACK PROVES THE TX IS CLEAN.** A 2nd ESP32+nRF24 running the sniffer, tuned to
  our link (addr `AB AC AD AE AF`, ch25, 1 Mbps, CRC-16, AW5), receives our frames
  **byte-perfect** (`7E 00 00 00 00 20 00 00 00 B3`). So our transmitter radiates correct,
  receivable packets. The transmitter is **not** the problem.
- ❗ **KEY: that same RX hears NOTHING from the real RC.** Parked on ch25 (which the RC
  should revisit every 35 ms) with the real controller ON → silence. Our TX and RX agree
  with each other but **disagree with the real controller.**

**Conclusion:** the captured params (address and/or channels) do **not** match what the RC
actually transmits — almost certainly because the free-running decode (no CS#) mis-aligned
the address/channel bytes. We have been transmitting a correct-*looking* frame to the wrong
target, which explains both failures at once (drone can't hear us; we can't hear the RC).

> **✅ RESOLVED 2026-07-03/04 — full working link, see [`esp32_nrf24_optical_tx`](../esp32_nrf24_optical_tx/esp32_nrf24_optical_tx.ino).**
> The address mis-mapping above was a byte-order issue in the free-run decode, not a wrong
> capture. [`esp32_nrf24_rc_listen`](../esp32_nrf24_rc_listen/esp32_nrf24_rc_listen.ino) parked
> on the address in **reversed** byte order and heard the real RC's live packets — confirming
> **`LINK_ADDR = 2F 6D 23 58 A1`** (RF24-lib order) on hop set `19/29/39/49`, 1 Mbps/CRC-16/AutoAck
> off/payload 10, exactly as originally captured, just byte-reversed. The **bind address**
> (`AB AC AD AE AF`, channels `09/20/30/40`) was separately confirmed by reading it straight off
> the RC's cold-boot SPI burst. `esp32_nrf24_optical_tx` now does full RC-free replay — neutral
> heartbeat, held OPTICAL, and the discrete ARM/motor-idle burst — captured byte-for-byte off the
> real link and confirmed over the air. See [`docs/WRITEUP.md`](WRITEUP.md) for the full writeup.
> §9's next-steps list below is superseded by this result; kept for the record of how we got here.

### nRF24 / BK2425 command bytes (reference)

| Byte | Command | Meaning |
|------|---------|---------|
| `0x00`–`0x1F` | R_REGISTER | read register |
| `0x20`–`0x3F` | W_REGISTER (`0x20\|reg`) | write register (boot config = RF ch, address, rate) |
| `0xA0` | W_TX_PAYLOAD | outgoing air packet — the flight-control data |
| `0x61` | R_RX_PAYLOAD | incoming payload |
| `0xE1` / `0xE2` | FLUSH_TX / FLUSH_RX | flush FIFOs |
| `0xFF` | NOP | status poll |

---

## 9. Next steps

> ⚠️ **Superseded 2026-07-03/04 — see the resolution note after §8.2.** The address/channel
> problem this section plans around turned out to be a byte-order issue, fixed directly by
> `esp32_nrf24_rc_listen`. Kept below for the historical record of the diagnostic path.

> **Update (2026-07-02):** the fastest route to the correct address/channels may not be a
> re-capture at all — the RC board carries a **24C02 EEPROM** that likely stores the
> ground-truth TX_ADDR + hop set. See **§11.4–11.5** for the board topology and the EEPROM
> read plan; that supersedes item 2 below as the preferred fix.

1. **Channel scan (in progress).** Run the `testRPD` scanner (address-agnostic RF energy
   detection) RC-off vs RC-on → find the RC's *real* channels independent of decode/address.
   - Peaks at 19/29/39/49 → channels right, **address** is the wrong param.
   - Peaks elsewhere → channels wrong too → whole free-run capture drifted.
2. **CS#-framed re-capture (the real fix).** Solder the **1 kΩ** into the CSN line to a Pico
   channel, set `cs=` in the SPI decoder → trustworthy, aligned bytes. Re-pull the boot
   config (TX_ADDR, RF_CH set, RF_SETUP, SETUP_AW, CONFIG) with confidence. This is what
   turns "correct-looking" into "correct."
3. **Promiscuous confirm.** Once channels are known, promiscuous-sniff the RC on those
   channels to read its true address + frames directly off the air; cross-check vs SPI.
4. **Re-flash impersonator** with the corrected address/channels → re-run the loopback
   (sniff the real RC to confirm we now match) → then the drone test.
5. **If params match but drone still ignores us:** the remaining gate is **bind/phase-sync**
   — capture the RC+drone power-on bind handshake (same method). Arm authority is RC-only
   ([[optical-mode-gate]]); mode-impersonation may require a bind step we haven't captured.
6. **Endgame — ESP32 + nRF24L01+:** WiFi-bridged impersonator that sends the mode/arm
   sequence untethered, converging with the ESP32 wireless-SWD implant (README §6).

### Cross-check references (for the "why can't nRF24 hear the BK2425" question)
- **Multiprotocol-TX** Beken/Syma modules + `nrf24_multipro` — known-good nRF24→Beken-drone
  code; the reference if it turns out to be a BK2425 PHY nuance rather than just address.
- **RC243 FCC** filing — channel/power specifics.

---

## 10. Related

- [`README.md`](../README.md) §5–6 — the arm/mode gate and the SWD approach it complements.
- [`docs/RESEARCH.md`](RESEARCH.md) — OEM lineage / protocol-family placement.
- Memory: `rc-link-radio-arm-path`, `rf-tooling-inventory`, `alt-app-wifi-commands`,
  `optical-mode-gate` — the intel that framed this workstream.

---

## 11. Session 2026-07-02 — WiFi arm gesture, GPS-lock lever, RC board topology

### 11.1 WiFi arm = GESTURE, under GPS lock, no RC optical (BREAKTHROUGH)
- The motor arm/idle trigger is a **stick gesture**, NOT the throttle ramp: drag throttle
  **up past ~240–245**, then **snap back to 128** → motors spool to idle. This replicates
  the physical remote (throttle to top, then center). "pre-gesture state" = RC before this.
- Fired **over WiFi** (app slider + center-sticks) while the drone held a **GPS lock**, with
  the **RC never flipped to optical**. ⇒ **GPS fix opens the WiFi arm path** — no BK2425
  impersonation, no RC optical switch needed. This is the strongest RC-free lever yet.
- Telemetry in that state (`/c/status`): `connected:true, armed:true, mode:null, sats:13,
  lat 42.597 / lon -86.068 (real position lock), lastRaw 588B0E88FF5E01C404FF0028000034000E80`.
  NOTE: decoder `fix:false` is a **bug** (13 sats + valid lat/lon = locked); the `fix` flag
  reads the wrong bit of the 0x8b frame — fix later so it's trustworthy during the foil test.

### 11.2 GPS-lock lever + the foil-diff plan
- GPS lock is rare/slow indoors and connecting WiFi risks losing it; but it's far **easier to
  DESTROY a lock (tinfoil over the GPS antenna) than to acquire one**. So invert the experiment:
  observe locked state, foil the antenna to drop lock, diff. Candidate readouts: WiFi telemetry
  (sats/pos) and/or FC SRAM over the SWD Pico. Delta = the flyable/GPS-lock flag(s) to force.
- Spoofing "3D fix + N sats" (PT-GPS-SYMA MCU on ttyS1?) may arm the drone without the radio.

### 11.3 Throttle model corrected: RATE stick, deadzone, HOLD (not idle)
- Throttle is a **rate request centered at 128**: 128 = HOLD (keep current), **>~140 = climb**
  (there is a **deadzone 128→~138–140** before spool-up), **<128 = descend** (only way down).
  Release = snap to 128 = hold, drone KEEPS its speed; it does not wind down on its own.
- App bug (was): `ReWorkbench.cs` `RunRamp`/`throttle.ramp` treated throttle as absolute and
  "settled" back down to 128 — every value ≥128, so it read as reduce-climb-to-hover, **never
  descends** (the observed lag). Headless ramp still has this; fix = send BELOW 128 to descend.
- **FIX APPLIED (Form1.cs):** the 4 live flight sticks (`_tbThrottle/_tbYaw/_tbPitch/_tbRoll`)
  now **self-center to 128 on MouseUp**, exactly like the remote (all axes, throttle included;
  gimbal excluded). Builds clean. Requires app restart to load. Arm gesture now falls out
  naturally: drag throttle up, release → auto-snaps to 128.

### 11.4 RC controller board topology (photo, back side)
- **USB port = POWER-ONLY** (confirmed under magnifier: no data lines). Dead end for firmware/
  data. Killed the CH55x-USB-MCU theory. Windows enumeration test (RC off & on) = nothing new.
- **20-pin SOIC = the RC main MCU**, markings **lasered off**. Chain: joystick pots → MCU ADC →
  **BK2425** (`BK2425-PA1ST` RF module) over SPI (the bus we tap). Firmware = jackpot but needs a
  debug port (USB out) — scan for a programming header / test pads near it; measure body length.
- **8-pin SOIC = 24C02 I²C EEPROM (256 bytes)** — likely stores **bind/pairing address, channel/
  hop set, stick calibration/trims**. **Reading it may give the ground-truth TX_ADDR + channels**
  that the free-running (no-CS#) SPI decode got WRONG — a cleaner fix than the CS#-framed recapture.

### 11.5 EEPROM read plan (NEXT — in progress when storm hit)
- Tool: **spare ESP32 (3.3V-safe)** running `esp32_24c02_dump/esp32_24c02_dump.ino` (I²C scan +
  256-byte hex/ASCII dump + raw hex line over serial @115200). Dedicated boards untouched.
- Wiring (ESP32 DevKit v1 silkscreen): **D21→SDA (pin5), D22→SCL (pin6), 3V3→VCC (pin8)**, and
  **GND borrowed from any RC board ground** (board ground = EEPROM pin4, same net). WP(pin7)→GND.
- Procedure: **RC battery OUT (board off)** so the MCU is high-Z, clip on, dump, paste hex.
  If NACK/garbage → MCU contends → desolder the 24C02, read standalone, enable internal pull-ups.
- Parse targets: `AB AC AD AE AF` (TX_ADDR, incl. reversed/offset), channel bytes `09/19/29/39/49`,
  stick cal (min/center/max 16-bit pairs), trims.

### 11.6 Hardware inventory (operator bench)
- Dedicated: Pico(SWD debugprobe), Pico(sigrok logic-analyzer probe), 2× ESP32(one per nRF24L01+),
  1× TTL-UART converter. Spares: several ESP32, one extra Pico. Bench rebuilt this session:
  pin-header + F-F Dupont (no clips), **1 kΩ resistors now PERMANENT inline on CSN**, shortened
  2-ft quality data cables (+OTG pigtails — note OTG ID pin can force host mode), reduced RF noise
  (killed ext WiFi adapter/ethernet), FireBeetle → ESP32 DevKit so both RF24 hosts are identical.
- New test sketch: `esp32_nrf24_linktest/` — flash both RF24 ESP32s (flip `IS_PINGER`), verifies
  SPI wiring seated + radios hear each other. Pico currently on COM14 (was COM8).

---

## 12. Later refinements (2026-08-04) — full byte map, bind without a drone, tool corrections

A later session went back over the link with a full guided capture (both sticks, all four
diagonals held + tapped, every discovered button, trim mode) and a full source read of every
`.ino` tool (not just header comments). Supersedes/extends the arm+mode-only picture above.

### 12.1 Arm-gate state machine — both RC-free paths side by side

| Path | Trigger | Requires | Confidence |
|---|---|---|---|
| **RC-link impersonation** (this doc) | ESP32+nRF24 replays the RC's exact address/hop/frame set — neutral heartbeat, held optical (byte6=`0x40`), discrete ARM burst | Decoded link params only, no physical RC | ✅ resolved 2026-07-03/04 — working, confirmed over the air |
| **WiFi arm gesture under GPS lock** | Throttle dragged past ~240–245 then snapped back to 128 (mirrors the physical remote), fired over WiFi with the RC never flipped to optical | Real GPS lock (13 sats confirmed) | 🔶 confirmed once — a GPS fix alone opens the WiFi arm path, no BK2425 impersonation needed |

> The `fix` boolean on the `0x8b` telemetry frame reads the wrong bit and shows `false` even on a
> confirmed 13-sat lock with valid lat/lon — don't trust that flag for a GPS-lock foil-drop test
> until it's fixed (see `docs/PROTOCOL.md` §5).

### 12.2 Bind without ever touching a real drone (✅ partial resolution 2026-08-04)

The drone's exact bind-*reply* payload still isn't captured, but a simpler approach worked: an
ESP32 opening the bind address (`AB AC AD AE AF`, both byte orders) as an RX pipe with Auto-Ack
**ON**, then **echoing the RC's own received bind packet straight back** on the same
address/channel, was enough to flip the RC from its placeholder pre-pair state to live paired
data — **with no real drone present at all** (`esp32_nrf24_bind_ack/esp32_nrf24_bind_ack.ino`).

The RC's own control-link stream (not the bind band) is the cleanest bind-success signal
available — not a physical LED:
- **Pre-pair:** stuck placeholder `00 00 00 00 00 20 00 00 00 75` (byte0 pinned at `0x00`,
  checksum `0x75`).
- **Paired:** normal alternating heartbeat `7E/7F 00 00 00 00 20 00 00 00 B3/B4`.

The dual-node promiscuous capture aimed at catching the drone's real bind-reply
(`esp32_nrf24_pair_sniff/`) had a channel-coverage bug (NODE 1 was listening on the same
bind-only channel set as NODE 0 instead of the hop channels its own header comment claimed) —
fixed 2026-08-04, but the echo-reply approach above made a dedicated drone-side capture
unnecessary for RC-free control.

### 12.3 Full control-frame byte map (confirmed 2026-08-04)

Every packet carries the complete state of both sticks plus flags **together — one combined
frame, not one packet per axis** — confirmed by the fact that moving a single stick only ever
changes that stick's byte(s) while every other field holds its resting value in the same packet.

| Byte | Field | Values | Notes |
|---|---|---|---|
| `b0` | Throttle | `0x00` down .. `0xFF` up | continuous analog; rest dithers `~0x7E/0x7F` unarmed, settles to `0x00` once armed. Pushing to max fires the same bytes as the ARM/motor-idle flag frame — full-up throttle *is* the arm gesture on this link, not just on WiFi. |
| `b1` | Pitch | rest `0x00`, forward→`0x7F`, back→`0xFF` | continuous but **asymmetric** — the two directions scale toward two different ceilings, not a signed range around a shared center. |
| `b2` | Yaw | rest `0x00`, left→`0x7F`, right→`0xFF` | same asymmetric scheme. |
| `b3` | Roll | rest `0x00`, left→`0x7F`, right→`0xFF` | same asymmetric scheme. |
| `b4` | Camera | `0x00` idle, `0x40` photo, `0x80` video start/stop | momentary pulse, reverts to `0x00`. |
| `b5` | Flags | `0x20` baseline (always set), `+0x80` = trim mode active | trim is a persistent *mode toggle* (right-stick-click) layered on otherwise-unchanged stick data — pitch/roll bytes are byte-for-byte identical in/out of trim mode; only this flag differs. The receiver reinterprets, the transmitter doesn't re-encode. |
| `b6` | CMD | `0x00` normal, `0x40` = OPTICAL / no-GPS RTH-fallback / compass-cal | 🔶 **ambiguous** — the same value was captured for both the optical-mode/RTH button (no GPS lock) and a long-press compass-calibration gesture, never disambiguated. The impersonator holds this continuously as the confirmed RC-free bypass (§12.1). |
| `b7` | One-shot commands | `0x00` idle, `0x01` arm-flag (inside the ARM burst only), `0x40` takeoff/land, `0x80` headless toggle | also mirrors whichever of pitch(`b1`)/yaw(`b2`) is currently changing (masked to 7 bits) during active stick motion, dropping to `0x00` once that axis settles — never reflects throttle/roll. Formula not fully nailed down, likely a delta/transition indicator rather than a fixed value. |
| `b8` | Camera tilt | `0x00` idle, `0x40` tilt down, `0x80` tilt up | momentary pulse. |
| `b9` | Checksum | `CK = (XOR of bytes 0–8) + 0x55, mod 256` | ✅ confirmed — fits all 24 known frames captured this session, including the odd-shaped ARM-burst frames. First time this checksum has been solved as a formula rather than only known for a handful of hardcoded captures. |

**This is a genuinely different wire design from the WiFi stick frame**, not the same protocol
at two transports — WiFi uses a uniform axis order (roll/pitch/throttle/yaw) all centered at
`0x80` (see `docs/PROTOCOL.md` §2), while this RF link uses a different axis order
(throttle/pitch/yaw/roll) with the odd per-direction-asymmetric encoding above. Each was
reverse-engineered independently; nobody had reconciled them until this comparison.

The full capture session's raw working notes (per-byte deltas across the guided capture) are in
[`../dumps/control_map_2026-07-01.txt`](../dumps/control_map_2026-07-01.txt).

### 12.4 Per-tool corrections from a full source read

Every ESP32/Arduino sketch in this project (now included alongside this doc — see each
`esp32_*/` and `arduino_nano_24c02_dump/` folder at the repo root) was re-read in full rather than
skimmed from header comments. Several corrections fell out:

| Tool | Correction |
|---|---|
| `esp32_nrf24_addr_listen/` | 🔶 **stale address** — its hardcoded "ground-truth" address (`0A C1 1B 69`, 4-byte width) predates the byte-order fix and does **not** match the confirmed 5-byte control-link address (`2F 6D 23 58 A1`); won't hear real control-link traffic as shipped. The start-on-connect / print-on-change mechanics are still a useful base to fix it from. |
| `esp32_nrf24_antenna_test/` | 🔶 **dead code** — the header comment describes a serial START-ON-CONNECT / Mark-labeling workflow, but that gating block is commented out in `loop()`; the sketch actually free-runs immediately. |
| `esp32_nrf24_channel_scanner/` | ✅ despite the folder name, it fixes channel 25 and the confirmed bind-burst address (`AB AC AD AE AF`) and cycles the *data rate* (1M/250K/2M) every 4s — an early rate-probe against the bind burst, not a spatial channel scanner. |
| `esp32_nrf24_pair_sniff/` | ✅ **channel bug fixed 2026-08-04** — NODE 1 previously used the same bind-only channel set as NODE 0 instead of the hop channels its own header comment claimed. Superseded in practice by `esp32_nrf24_bind_ack`'s echo-reply approach (§12.2), which got RC-free pairing working without needing this capture. |
| `esp32_nrf24_promiscuous/` | 🔶 **bug** — the "count" print mode is reachable via serial command but has no `case` in the switch statement, so it silently prints nothing. |
| `esp32_nrf24_rc_listen/` | ✅ the sketch that actually resolved the byte-order mismatch — parks on the captured address in both byte orders simultaneously, across all 8 candidate channels, printing only on payload change. |
| `esp32_nrf24_optical_tx/` | ✅ the working impersonator — replays NEUTRAL heartbeat, holds OPTICAL, fires the discrete ARM/motor-idle burst, cold-start bind, brute-force pairing scan; dual transport (USB serial + Bluetooth Classic SPP, advertised as `HS175D-ESP32`). |
| `esp32_nrf24_loopback/` | No header comment at all in source — listens on the impersonator's own TX/bind-burst address at channel 25, dumping every received frame as raw hex, to prove the transmitter radiates a receivable signal. |
| `esp32_nrf24_linktest/` | Wiring/link sanity check unrelated to the real RC link — same sketch flashed to two boards with a role `#define` (pinger/ponger), throwaway addresses, fixed channel 25. |
| `esp32_24c02_dump/` (ESP32, 3.3V) | ✅ in-circuit-safe reader for the RC's 24C02 I²C EEPROM (256 bytes) — bus-idle health check before enabling pull-ups; if reads NACK, the theory is the RC's own MCU is contending for the bus, so desolder and read standalone instead. Wiring: `GPIO21→SDA, GPIO22→SCL, 3V3→VCC(pin8), GND→GND(pin4), WP(pin7)→GND`. |
| `arduino_nano_24c02_dump/` (Nano, 5V) | Same job on the electrically-correct 5V part rating for the 24C02C variant — intended for a desoldered/standalone read (pushing 5V in-circuit can stress 3.3V parts if VCC is a shared rail). No pre-flight bus-idle check (unlike the ESP32 variant). Wiring: `A4→SDA, A5→SCL, 5V→VCC(pin8), GND→GND(pin4)`. Both EEPROM readers are read-only — neither sketch ever writes to the chip, and the EEPROM's contents haven't yet been correlated to the confirmed link params above. |
| `WiFiClientBasic/` | Unrelated to the RC link — an ESP32 WiFi ground-station implementing the phone-app WiFi protocol (TCP 4646 JSON, UDP 19798 control) over the drone's own AP. Separate serial connection/firmware from the nRF24 tools (drives the app's "ESP32" GUI tab, not "RC-Link"). |

Raw channel-scan capture logs (RC-on/off × drone-on/off combinations, plus the SPI/I²C `.sr`
sigrok sessions for boot, pairing, and config) are in [`../scan_logs/`](../scan_logs/).
