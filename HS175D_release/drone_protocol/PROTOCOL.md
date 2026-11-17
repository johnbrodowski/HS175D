# drone_protocol/ — Binary RE workbench

> **The authoritative wire-protocol reference now lives in [`../docs/PROTOCOL.md`](../docs/PROTOCOL.md).**
> This folder is the reverse-engineering workbench that sits next to the binary and the pulled firmware
> descriptors. This file only covers what's specific to *analyzing the binary* — the decoded protocol,
> ports, frame layouts, timings, sensors, and commands are all documented under `../docs/`:
> [PROTOCOL.md](../docs/PROTOCOL.md) · [COMMANDS.md](../docs/COMMANDS.md) ·
> [TIMINGS.md](../docs/TIMINGS.md) · [SENSORS.md](../docs/SENSORS.md) ·
> [DEVICE_ACCESS.md](../docs/DEVICE_ACCESS.md).

## Artifacts in this folder
| File | What |
|------|------|
| `img_trans_app.bin` | the on-drone Wi-Fi⇄MCU bridge (542 KB, stripped ARM32 ET_EXEC) |
| `img_trans_strings.txt` | full string table with offsets |
| `armdis.py` | capstone-based gap-tolerant ARM disassembler |
| `cmd_table.txt` | decoded TCP-4646 CMD dispatch table (`0x77ccc`) |
| `ProtocolDesc.json` | pulled firmware protocol descriptor (v17) — stick scaling, MCU frame defs, timings |
| `DroneID.json` | pulled hardware identity — sensors, cameras, flight-controller version |
| `repoStatus.json` | pulled build/repo status |

## Disassembler usage (`armdis.py`)
Run **from this folder**:
```
python armdis.py func 0xADDR [n]   # disassemble a function
python armdis.py callers 0xADDR    # find callers of an address
python armdis.py xref SUBSTR       # find xrefs to a string
python armdis.py cmdptrs           # dump the CMD dispatch-table pointers
python armdis.py strxref 0xRODATA  # xrefs to a .rodata offset
```
Gotchas: gap-tolerant linear sweep (restarts +4 past each literal-pool stop); don't rename it `dis.py`
(shadows stdlib); pipe through `grep` to strip the import-time help banner; Windows console dies on
non-cp1252 bytes (the tool uses `errors='replace'`). Binary = stripped ARM32 ET_EXEC, PLT via
`.rel.plt` (stub = `plt+20+12*i`). The dispatch-table base `0x77ccc` is never materialized as an
address in code — found only via the dispatcher's `ldr r2,[pc]` literal pool.

## Key decoded entry points (into `img_trans_app.bin`)
| Symbol (named by us) | Addr | Role |
|---|---|---|
| `flight_control_tx_pt` | `0x223d0` | parses/relays the `0x48` flight frame to the MCU |
| `gimbal_control_tx_pt` | `0x220f4` | `0xAA` gimbal frame; `app ot yt` log path (gates on `loglevel & 4`) |
| CMD dispatcher | `0x1f4fc` | `cJSON_Parse` → table-scan `0x77ccc` → `handler(resp, PARAM)` |
| `CMD_SET_HY_LOGLEVEL` handler | `0x1ee28` | reads `PARAM.loglevel`, sets global immediately |
| TCP-4646 task | `0x192bc` | `listen(backlog=32)`, `select()` over 8 clients |
| UDP socket init | `0x19aa4` | creates `19798` (`g_udpFCSock`) + `10004` |

Frame-parsing details and the full CMD table are written up in [`../docs/PROTOCOL.md`](../docs/PROTOCOL.md)
§6 and [`../docs/COMMANDS.md`](../docs/COMMANDS.md).
