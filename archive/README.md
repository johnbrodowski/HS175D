# archive/ — decluttered inputs (nothing deleted)

Moved here on 2026-06-24 to keep the active research area clean. **Nothing was deleted** —
everything is intact and can be moved back at any time. These are older/redundant *inputs*
that have already been processed into the live docs; the current work lives outside this folder.

## What's here

| Folder | Contents | Original location | Created | Why archived |
|---|---|---|---|---|
| `apk/` | `com.hy.hs_fly2.apk`, `config.*.apk`, `assets_pack.apk`, `manifest.json`, `icon.png` | `docs/` | 2026-06-24 ~02:36 | Raw phone APKs (~110 MB). Already decompiled into `docs/jadx_out/`; the raw archives aren't needed for analysis. |
| `jadx-tool/` | the jadx decompiler distribution (bin/lib/…) | `docs/jadx/` | 2026-06-24 ~02:43 | The decompiler tool itself (~61 MB), not data. Decompilation is already done. |
| `apk_docs/` | decompiled Java subset (Volley networking lib + misc classes) | `docs/apk_docs/` | 2026-06-24 ~03:14 | Redundant with the full decompile in `docs/jadx_out/`. |
| `fw-duplicate/` | `img_trans_app`, `repoStatus.json` | `docs/fw/` | 2026-06-24 ~12:18 | Exact duplicate of the working copies in `drone_protocol/`. |
| `recon-scripts/` | `portmap.py`, `probe_silent.py`, `rtos_blitz.py`, `rtos_dump.txt` | `docs/` | 2026-06-24 ~11:5x | One-off device-recon scripts, superseded by the current toolchain. |

## What stayed live (NOT archived)

- The C# app (root), `WiFiClientBasic/` (ESP32 sketch)
- `drone_protocol/` — the active reverse-engineering set (disassembler, decoded tables, firmware binary)
- `docs/` — the authoritative decoded docs (`PROTOCOL.md`, `COMMANDS.md`, `RESEARCH.md`),
  both `.pcap` captures, the `pcap_*.py` decoders, `extract_cmds.py`, and `jadx_out/`
  (decompiled source — still referenced for the in-progress waypoint/native decode)

To restore anything, just move it back to its original location (column 3 above).
