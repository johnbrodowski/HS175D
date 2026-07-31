# 09 — Shared Infrastructure Used by the AirSim Tab

Files: [`AppSettings.cs`](../../AppSettings.cs) (126), [`DebugBus.cs`](../../DebugBus.cs) (350)

Neither file is AirSim-specific — both are app-wide utilities — but both are heavily used by, and important to understand for, the AirSim tab specifically, so they're documented here.

## `AppSettings` — tiny JSON preference persistence

`internal static class`, one JSON file (`app-settings.json`, next to the exe) holding every nullable preference. **Never throws** — `Load()`/`Save()` are both wrapped in `try/catch { /* best-effort */ }`, since settings are a convenience, not a correctness requirement. Mirrors the same best-effort load/save convention `Theme` uses for `theme.json`.

**Pattern used throughout**: every preference is a nullable static property (`int?`, `double?`, `string?`). `null` specifically means **"never saved — use the slider/control's own built-in default,"** not zero or any other sentinel — this is what lets a fresh install (or a setting added in a later version) behave exactly as if the persistence system didn't exist yet, with no migration step required. A private nested `Data` class mirrors every property 1:1 purely for `System.Text.Json` (de)serialization.

**What it currently holds (as of 2026-07-30):**
- `DroneIp` — last-used real-drone IP (not AirSim-specific).
- `SavedX/Y/Z/YawDeg` (+`HasSavedLocation`) — the AirSim "Save Loc"/"Go Loc" teleport spot (see [04-airsimpanel.md](04-airsimpanel.md) and `SimSetVehiclePose` in [01-rpc-transport.md](01-rpc-transport.md)); also the anchor `StartLinePass` teleports to before every reproducible test pass.
- Ten `Line*` properties (`LineMergeRadiusPx` through `LineMaxWallHeightM`) — every tunable of the `LineGraph.Build`/`LineGraphLift.Lift` pipeline (see [05-line-wireframe.md](05-line-wireframe.md)).
- Three `LineCaptureMin{Time,Dist,Rot}` properties — the 2026-07-30 capture-cadence gate (see [04-airsimpanel.md](04-airsimpanel.md)).
- `WorldGridSpacingM`/`WorldGridRadiusM` — the AR World Grid overlay's two tunables.

**Adding a new persisted setting** is a strict four-place mechanical change (property, `Load`, `Save`, `Data` class) — every entry added during the 2026-07-30 session followed this exact pattern, visible as parallel additions across all four spots in the diff.

## `DebugBus` — localhost JSON control surface

Static class, one background `HttpListener` thread, bound to `localhost` only (no admin rights or URL-ACL reservation needed). Two layers of capability, and understanding the split matters for anyone driving the app externally:

### Layer 1 — Named commands (`Register`)
Any window registers a semantic handler: `DebugBus.Register(name, help, owner, handler)` where `handler: Func<JsonElement, object?>`. If `owner` is a non-null `Control`, the handler is automatically wrapped to marshal onto that control's UI thread (`OnUi`) — a registering window never has to think about threading itself. `Dispatch(cmd, args)` invokes a registered command **in-process**, the identical path the HTTP layer uses — this is how one window can drive another's command without a network round-trip.

**AirSim-specific registered commands** (both added 2026-07-30, both in `AirSimPanel`'s constructor — see [04-airsimpanel.md](04-airsimpanel.md)):
- `airsim.camerainfo` — compares AirSim's actual `simGetCameraInfo` readback against the app's assumed `CameraOffsetX`/`CameraOffsetZ`/tilt/FOV. The diagnostic that found the camera-offset root cause.
- `lines.clear` / `lines.metrics` — clears/quantifies the accumulated `LineCloud3D` wireframe (edge count, total length, % of length above ground, a rough connected-components object count), built specifically so an external script can objectively compare Lines slider combinations instead of eyeballing Cloud View.

### Layer 2 — Generic UI automation (`ui.*`, built-in)
Reflects over `Application.OpenForms` to list, read, set, and click **any** control by name, with zero per-control registration required anywhere in the app:
- **`ui.windows`** — lists every open top-level form (`name`, `title`, `type`, `visible`).
- **`ui.tree {window}`** — dumps every control under a window (walked recursively via `Walk`), each tagged with a positional `#N` id — this exists specifically for windows built with runtime-generated/unnamed controls, where addressing by `Name` isn't possible.
- **`ui.get {window,control}`** — reads one control's current value/state (`Describe`).
- **`ui.set {window,control,value}`** — writes a value, type-aware: `CheckBox.Checked`, `RadioButton.Checked=true`, `TrackBar.Value` (clamped to Min/Max), `ComboBox.Text`, else falls back to `.Text`. **This is what let the 2026-07-30 Lines-slider tuning happen entirely without new code** — every `TrackBar` added for Lines/World Grid settings was automatically drivable via `ui.set` the moment it existed, no registration needed.
- **`ui.click {window,control[,value]}`** — toggles a `CheckBox`/selects a `RadioButton`/calls `IButtonControl.PerformClick()`, or reflection-invokes a `PerformClick()` method on anything else that has one.
- **Control lookup (`FindControl`)** tries, in order: exact `Name` match, `Name` with a leading underscore trimmed (so `_btnLines` matches `btnLines`), then falls back to matching visible `Text` (so a button can be addressed by its caption if its field name isn't known).

### HTTP surface
```
GET  /              → help text (command list, auto-generated from Register calls)
GET  /log?n=200     → last N global log lines
GET  /c/<cmd>?k=v   → run <cmd> with the query string as its args object   (the convenience form used throughout this project's sessions, e.g. curl http://localhost:8731/c/lines.metrics)
POST /              → body {"cmd":"name","args":{...}} → {"ok":true,"cmd":...,"result":...,"error":null}
```

### How this became central to the AirSim workflow
Originally built for the real-drone RE workbench (per the `app-re-tooling` memory — driving CommLog/PacketCatalog/etc. headlessly), `DebugBus` turned out to already fully satisfy a request made mid-way through the 2026-07-30 AirSim session ("add an HTTP listener so you can send commands to the app and change settings") **with zero new code** — every slider added for Lines/World Grid tuning was automatically controllable the moment it existed, purely because `ui.set` reflects generically. The only genuinely new DebugBus work that session was the three **named** commands (`airsim.camerainfo`, `lines.clear`, `lines.metrics`) — diagnostics that need real logic beyond "read or write one control," which is exactly what Layer 1 (`Register`) is for.
