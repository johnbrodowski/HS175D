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

| Wire color | Pico pin | Pico silkscreen | sigrok ch | BK2425 pad | Signal |
|------------|---------:|-----------------|-----------|------------|--------|
| **Purple** | 3 | **GND** | ground ref | pin 8 GND | ground (mandatory) |
| **Green**  | 4 | **GP2** | **D2** | pin 3 CSN | chip-select (via 1 kΩ — §6) |
| **Yellow** | 5 | **GP3** | **D3** | pin 4 SCLK | clock |
| **Blue**   | 6 | **GP4** | **D4** | pin 5 MOSI | data in |
| **Orange** | 7 | **GP5** | **D5** | pin 2 CE | chip-enable (dropped — §6) |
| _red / tan_ | 9 | GP6 | D6 | pin 6 MISO | radio replies (reserve — add later) |

**Rules:**
1. **No power wire.** The analyzer only *listens*; the module is powered by the RC.
   Never run 3V3 to the module. **Purple = GND (pin 8) is the only ground and is
   mandatory** — it's the shared reference for both boards.
2. **Nothing on VDD (pin 1)** — touching the rail can back-feed the Pico or drag supply.
3. Colors ↔ Pico pins are fixed; only the *module-side* pad each color clips to varies.

### Empirically confirmed live mapping

During a working capture the **decoder-verified** roles are:
- **D2 = SCLK** (clean, even, continuous clock — the SPI clock signature)
- **D3 = MOSI** (carries real data: boot config bytes, then idle)
- **D4 / D5** flat (MOSI-blue and CE-orange either idle or intentionally dropped)

> ⚠️ The physical pad-to-color assignment drifted during bring-up; trust the
> **decode-verified** roles above (CLK on D2, MOSI on D3) over the nominal color table
> until the pigtail order is re-reconciled against the §2 pinout. Functionally the tap
> works: we get correct MOSI bytes.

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

# capture + decode MOSI (CLK=D2, MOSI=D3, free-running; add cs=D4 once resistor is in)
& $cli --driver raspberrypi-pico:conn=COM8 `
    -c samplerate=4000000 `
    --channels D2,D3 `
    --samples 8000000 `                 # 8M @ 4MHz = 2s (raise for longer windows)
    -P spi:clk=D2:mosi=D3:cpol=0:cpha=0:bitorder=msb-first:wordsize=8 `
    -A spi=mosi-data
```

**SPI decoder settings:** CLK on the clock line (D2), MOSI on the data line (D3),
**CS# = active-low** (add once CSN is wired through the 1 kΩ), **CPOL 0 / CPHA 0**,
**MSB-first, 8-bit word** (nRF24/BK24xx convention).

**Capture-window math:** `time = samples ÷ samplerate`. 1 M @ 4 MHz = 0.25 s (too short
to catch a stick move). Raise **sample count** (8 M→2 s, 16 M→4 s); keep ≥4 MHz so the
~0.5–1 MHz SPI clock stays resolvable. Disable unused channels (D4/D5) for throughput.
sigrok-cli max samples = 1e9; the practical limit is the Pico's USB streaming bandwidth
(step down if it reports dropped samples).

---

## 8. Findings so far (2026-07-01)

- ✅ **Full tap chain works** end-to-end: probe → Pico (`sigrok-pico`) → `raspberrypi-pico`
  driver → SPI decoder → decoded MOSI bytes. Confirmed identical in PulseView and
  sigrok-cli.
- ✅ **Clean SPI clock on D2**, real MOSI data on D3.
- ✅ **Idle heartbeat decoded:** MOSI = repeating **`0x2E 0x00`** (with long `00` runs).
  `0x2E = 0x20 | 0x0E` = **W_REGISTER** to reg `0x0E` — i.e. the RC MCU polling/refreshing
  the radio while nothing is happening.
- ⏳ **Not yet captured:** the **control payload**. Expect a break in the `2E/00` idle
  into **`0xA0` (W_TX_PAYLOAD)** followed by a burst of changing bytes = stick positions +
  arm bits. Requires capturing **while working the sticks** (and possibly with the drone
  powered so the RC actually keys up its radio).
- ⚠️ **Byte alignment is provisional** until CS# framing is added (free-running decode).

### nRF24 / BK2425 command bytes to look for (the acceptance test)

| Byte | Command | Meaning |
|------|---------|---------|
| `0x00`–`0x1F` | R_REGISTER | read register |
| `0x20`–`0x3F` | W_REGISTER (`0x20\|reg`) | write register (**boot config = RF ch, address, rate**) |
| `0xA0` | W_TX_PAYLOAD | **outgoing air packet — the flight-control data** |
| `0x61` | R_RX_PAYLOAD | incoming payload |
| `0xE1` / `0xE2` | FLUSH_TX / FLUSH_RX | flush FIFOs |
| `0xFF` | NOP | status poll |

---

## 9. Next steps

1. **Active capture** — record while sweeping sticks + arming; find the `0xA0` payload
   burst; decode the stick/arm frame structure.
2. **Add CS# framing** — solder the **1 kΩ** into the CSN line, wire to a Pico channel,
   set `cs=` in the decoder → trustworthy, aligned bytes.
3. **Add MISO** (reserve wire → GP6/D6) — capture the radio's replies for the full
   two-way conversation (STATUS, RX payloads).
4. **Extract the boot config** — the `0x2x` W_REGISTER burst at RC power-on gives RF
   channel, TX address, data rate, packet width — the parameters needed to impersonate.
5. **Impersonate / inject** — reproduce the link on an **nRF24L01+** (host MCU); cross-
   reference the **Multiprotocol-TX** Beken/Syma modules and `nrf24_multipro` as protocol
   skeletons. Pull the **RC243 FCC** filing for channel/power specifics.
6. **Endgame — ESP32 + nRF24L01+:** a WiFi-bridged impersonator that holds/sends the arm
   sequence untethered, converging with the ESP32 wireless-SWD implant (README §6) into a
   single onboard RC-free controller.

---

## 10. Related

- [`README.md`](../README.md) §5–6 — the arm/mode gate and the SWD approach it complements.
- [`docs/RESEARCH.md`](RESEARCH.md) — OEM lineage / protocol-family placement.
- Memory: `rc-link-radio-arm-path`, `rf-tooling-inventory`, `alt-app-wifi-commands`,
  `optical-mode-gate` — the intel that framed this workstream.
