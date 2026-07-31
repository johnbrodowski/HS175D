# 06 — Autonomy Routines & Their Front-End Wizards

Files: [`VoxelCarver.cs`](../../VoxelCarver.cs) (104), [`OrbitWizardForm.cs`](../../OrbitWizardForm.cs) (+`.Designer.cs`, 141), [`AutoTuneForm.cs`](../../AutoTuneForm.cs) (+`.Designer.cs`, 260), [`SceneManagerForm.cs`](../../SceneManagerForm.cs) (+`.Designer.cs`, 251)

These four files share one architectural pattern worth naming up front: **each wizard form owns zero flight/scan/tune state of its own.** Every one is constructed with a bag of `Func<T>`/`Action<T>` get/set delegates that read through and write through to fields that actually live in `AirSimPanel`. This means the main panel and any open wizard can never drift out of sync with each other, and it's why [04-airsimpanel.md](04-airsimpanel.md) is where the *real* orbit/tune/scan logic (`StartOrbitScan`, `DriveOrbit`, the four `Start*Tune` routines) is documented — these four files are strictly presentation over that logic.

## `VoxelCarver` — shape-from-silhouette (visual hull) reconstruction

Pure static geometry, no WinForms/threading — same division of labour as `RayGeometry3D`/`RayGeometry` (AirSimPanel owns frame buffering, threading, and point-cloud injection).

**Why it exists:** the single-depth "billboard" fill (`CameraModel.ProjectAtDepth`) is fundamentally flat — every point from one billboard frame is coplanar (same depth), so stacking several flat cards from different viewing angles just superimposes cutouts instead of reconstructing volume. This was **confirmed empirically across many real captures**: no amount of tuning triangulation accuracy, voxel merge size, or boundary/interior sampling density turned a billboard fill into a recognizable 3D shape. Carving is the deliberate alternative for a **locked** target observed from many angles.

**The algorithm (`Carve(region, frames) → CarveResult`):**
1. Discretize a box (`CarveRegion`: centred on `(CenterX, CenterY)`, `±RadiusM` horizontally, from `GroundZ` up to `GroundZ - HeightM` — NED Z is down, so "up" is more negative) into a 3D voxel grid, cell edge `VoxelM`. **This is a separate, one-shot notion from `PointCloudModel.VoxelSizeM`** (that one is a persistent display/merge tolerance; this one is thrown away once `ShellPoints` is produced).
2. For every voxel centre, project it into **every** buffered `CarveFrame` (`(CameraModel, YoloSegDetector.SegDetection, FrameW, FrameH)` — the pose that produced it, the locked target's own decoded mask that frame, and that frame's pixel size). Three outcomes per frame, and the distinction between the first two is **load-bearing**:
   - Behind the camera, or outside that frame's field of view entirely → **no information**, don't carve (frame simply didn't see this voxel this time, which is not evidence of anything).
   - Projects inside the frame but **outside** the detected box → definitely background → **carve away**.
   - Projects inside the box but the corresponding mask cell is 0 → outside the actual silhouette → **carve away**.
   
   A voxel survives only if it's never carved away by any frame that actually had a view of it.
3. **Surface-shell extraction**: a naive carve keeps every surviving *interior* voxel too, producing a solid block. The final result keeps only survivors with at least one carved-away or out-of-grid 6-connected face-neighbour — so the output reads as a recognizable outline, not a blob.

**Known, accepted limitation** (explicitly documented as "not a bug"): concavities the silhouette can never see into from any buffered angle (e.g. a tight gap between two legs that no viewpoint ever showed background through) stay filled in. More/better-spread viewpoints shrink this but don't eliminate it — an inherent limit of the classical visual-hull technique, not something to keep chasing.

`CarveResult.ShellPoints` feeds straight into `PointCloudModel.AddGroundObservation` — see [07-point-cloud-world-model.md](07-point-cloud-world-model.md) and `AirSimPanel.RunCarve`/`Solidify` in [04-airsimpanel.md](04-airsimpanel.md).

## `OrbitWizardForm` — "pick a target, set params, Go"

Streamlined front end over `AirSimPanel.RunAutoScan` (which sequences `StartOrbitScan` → carve → export — see [04-airsimpanel.md](04-airsimpanel.md)). Modeless singleton, opened the same way as `SceneManagerForm`.

- **`TargetInfo`** — a candidate orbit target, sourced either from Scene Manager's "Use as target" (a scene actor's `SimGetObjectPose` — `CenterZ` set, but the exact base/pivot convention of that ground-truth value is unknown/unverified) or from `AirSimPanel`'s own current vision lock (`CenterZ` null — `AirSimPanel` tracks its own `BaseZ` internally for that case instead).
- **Radius/Height/Speed/Zoom fields** are pure read-through/write-through to `AirSimPanel`'s existing sliders via the constructor's `Func`/`Action` pairs — moving a field in the wizard moves the corresponding slider in the main panel and vice versa.
- **`UpdateTiltPreview`** — calls `AirSimPanel.ComputeOrbitTiltDeg` (the same formula `StartOrbitScan` itself uses) to show what camera tilt will be auto-computed, kept as a live computed preview rather than hardcoded so it can never drift from what will actually happen.
- **`previewBox_Paint`** — a small top-down schematic: target dot at centre, dashed orbit ring at the set radius (scaled to fit the preview box), a drone marker on the ring nose-in toward the centre — visually matching `DriveOrbit`'s actual yaw-slaved-to-target behaviour, so the operator sees "where it is and what it's looking at" before committing.
- **`btnGo`** — packages the current `ExportOptions` (Ply/Kml/Csv/MapKml checkboxes) and calls the injected `_go` delegate (`AirSimPanel.RunAutoScan`), which reports progress back via a `setStatus` callback.
- **`btnStop`** → the injected `_cancel` delegate (`AirSimPanel.CancelAutoScan`).

## `AutoTuneForm` — front end over four PID auto-tune routines

Fronts `AirSimPanel`'s `StartAltitudeTune`/`StartTiltTune`/`StartHorizontalTune`/`StartYawTune`. Same zero-owned-state pattern as `OrbitWizardForm`, scaled up to four independent sections (altitude, tilt, horizontal, yaw), each with its own Go/Stop/Apply.

**Design principle documented directly in the file:** all four routines are **single-pass/iterative "measure, report, you click Apply"** by design — reviewing the numbers before they take effect is the actual safety mechanism, not an afterthought. Nothing here auto-applies a tune result.

- **Result types** (`AltResult`/`TiltResult`/`HorizResult`/`YawResult`, all readonly record structs) carry measured gains (`Kp/Ki/Kd`), a measured plant characteristic (`VelocityGain`, `DeadTimeSec`, or tilt-specific peak accel/decel + settle time), and a free-text `Note`.
- **Reopening the form re-shows the last result** — the constructor checks `_getAltResult()` etc. immediately and calls the matching `Show*Result` if a result already exists from earlier this session, so closing and reopening the form doesn't make a previous tune run's numbers look lost.
- **`OnAltTuneFinished`/`OnTiltTuneFinished`/`OnHorizTuneFinished`/`OnYawTuneFinished`** — one-shot completion callbacks `AirSimPanel` invokes (wired fresh each time `EnsureAutoTuneForm`/a tune Start is called) whenever a run ends, clean or aborted; each just re-displays the status text and, if a result landed, shows it and enables the matching Apply button.
- **`FixInfoOverlap`/`PinBelowStatus`** — layout-repair helpers, notable mainly for the history behind them: an earlier version of this form used runtime-created/reparented "collapsible card" chrome, which was **explicitly removed** in favour of plain, always-expanded `GroupBox`es laid out entirely in the VS Designer (every control here is a real Designer field) — per the project's own strong preference against hand-coded-in-constructor UI (see the `ui-no-runtime-dynamic-controls` memory). `FixInfoOverlap` shifts a group's controls down if a wrapping info label turns out taller than the Designer's fixed layout assumed; `PinBelowStatus` re-pins the result label/Apply button to the status label's live bottom edge every time the status text's `SizeChanged` fires (status text goes from a short "Ready." placeholder to much longer real progress text at runtime).
- The `ShowScrollBar` P/Invoke + `flowMain.HandleCreated`/`Layout` handlers forcibly hide a spurious horizontal scrollbar `AutoScroll` occasionally decides it needs (its own vertical-scrollbar reservation nibbles into the width it measures against) — the form is fixed-width by design (`MinimumSize == MaximumSize`), so a horizontal bar is always wrong and just suppressed outright.

## `SceneManagerForm` — runtime scene actor control

Since a packaged AirSim level's deer/cars/people are baked-in actors with no `settings.json` count knob, the only lever is the scene RPCs (`SimListSceneObjects`/`SimDestroyObject`/`SimSpawnObject`/`SimListAssets` — see [01-rpc-transport.md](01-rpc-transport.md)). Modeless, everything runs on a background `Task.Run` (the RPC client itself only serializes one call at a time, but a stalled/slow call must never freeze the panel), results marshalled back via `Ui`/`SetStatus`.

- **`Categories`** (`internal`, not `private`) — curated best-guess actor-name keyword groups (Animals/Vehicles/People) for the AirSimNH neighbourhood, explicitly documented as **unverified against a real actor listing** ("genuinely undocumented upstream") — `btnCopyList` exists specifically so the operator can Refresh with an empty filter, see the real names, and extend these by hand. Marked `internal` specifically so `AirSimPanel`'s detection-side "animals only"/"unify animal classes" filters can reuse the **same** taxonomy instead of carrying a second, driftable copy — see [04-airsimpanel.md](04-airsimpanel.md).
- **`RefreshScene`** — always lists *everything* from AirSim (`SimListSceneObjects(".*")`) then filters **client-side** by plain substring match (a selected Category takes priority over free-text, matching any of that category's keywords) — deliberately not relying on the server-side regex for filtering, so "bench" matches "bench", "bench_2", "Brown_Bench", etc. the same way the asset-list filter already worked.
- **Destroy/Cull**: `btnDestroySel`/`btnDestroyAll` (the latter behind a confirmation dialog) and three quick-cull shortcuts (`btnCullDeer/Vehicles/People`) sharing the same `Categories` keyword groups, so the dropdown and the quick-cull buttons can never disagree about what "Animals" means.
- **`btnUseAsTarget`** — hands the selected actor's name to whichever caller is listening (`_onUseAsTarget`, wired to `AirSimPanel.OnUseAsOrbitTarget`), which resolves it to a position via `SimGetObjectPose` and pre-fills the Orbit Wizard. **Explicitly flagged as sim-only ground truth** in the code's own comment: this only exists because AirSim can be asked "where is this actor really" — a physical drone has no such oracle, so this is for validating/tuning the Solidify carve algorithm against a known-correct position, the same role `QueryGroundTruth` plays for the passive cloud (see [07-point-cloud-world-model.md](07-point-cloud-world-model.md)'s "sim ground truth ≠ production" callout) — deliberately **not** part of the production, vision-only lock path.
- **Spawn** (`btnSpawn`): picks an asset from the list (or typed filter text), an optional count (fanned out on a small grid — `i%5, i/5` offsets — so multiples don't all stack on one point), near-drone or explicit X/Y/Z, and a scale/blueprint flag, calling `SimSpawnObject` per instance.

## How these fit together

`AirSimPanel` is the only thing that constructs any of these four forms (as modeless singletons, `EnsureOrbitWizard`/`EnsureAutoTuneForm`/direct construction for `SceneManagerForm`), and is the only thing whose state they actually read or mutate. None of these four files talk to AirSim's RPC layer directly except `SceneManagerForm` (which owns its own `AirSimMultirotorClient` reference passed in from `AirSimPanel`) — `OrbitWizardForm` and `AutoTuneForm` never touch RPC at all, purely delegate-driven.
