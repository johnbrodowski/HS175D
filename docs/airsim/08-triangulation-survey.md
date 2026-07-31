# 08 — Triangulation & Manual Survey

Files: [`ObjectTriangulation.cs`](../../ObjectTriangulation.cs) (329), [`TriangulationMapForm.cs`](../../TriangulationMapForm.cs) (+`.Designer.cs`, 472), [`Survey3DForm.cs`](../../Survey3DForm.cs) (+`.Designer.cs`, 240), [`Waypoint.cs`](../../Waypoint.cs) (52), [`WaypointListForm.cs`](../../WaypointListForm.cs) (+`.Designer.cs`, 44), [`AnalysisWorkspaceForm.cs`](../../AnalysisWorkspaceForm.cs) (+`.Designer.cs`, 57), [`KmlExporter.cs`](../../KmlExporter.cs) (110)

This is the **older, 2D-bearing-based** triangulation system — predates the 3D point cloud/world model ([07-point-cloud-world-model.md](07-point-cloud-world-model.md)) and still does two distinct jobs: (1) auto-fusing repeated YOLO sightings of the same object from different viewpoints into one fixed position, and (2) a manual "Mark Point" survey workflow the user described as already-working infrastructure that later inspired the World Grid feature (see [04-airsimpanel.md](04-airsimpanel.md)).

## `ObjectTriangulation.cs` — the 2D geometry + shared store

### `Ray2D` (readonly record struct: OriginX, OriginY, BearingDeg)
A 2D world-frame bearing line. `BearingDeg` uses the exact same convention as AirSim's own NED yaw (0=+X/north, 90=+Y/east) — a raw vehicle `YawDeg` **is** a bearing in this frame with zero conversion, which is why this system was cheap to build directly on telemetry.

### `RayGeometry` (static) — the 2D sibling of `RayGeometry3D`
- **`Intersect(a, b) → (X,Y)?`** — pairwise line intersection; `null` if parallel (a question with no answer, not a garbage point).
- **`Fuse(rays) → (X,Y)?`** — least-squares closest point to N≥2 bearing lines (same perpendicular-projector normal-equations technique as `RayGeometry3D.FuseRays3D`, just 2×2 instead of 3×3). Same eigenvalue/conditioning defense as the 3D version: even with a nonzero determinant, an eigenvalue ratio below `MinConditionRatio` (0.02) rejects the fix. The code comment records a real incident this caught: a near-collinear flight path (flying mostly straight *at* an object instead of around it) once produced a confidently-wrong fix hundreds of metres out along the poorly-constrained direction.
- **`Distance(x1,y1,x2,y2)`** — plain Euclidean distance.

### `DetectionTrack` — one auto-detected object
Starts **unconfirmed** (`Estimate = null`) with a single ray — just a line, nowhere to put a marker — and gets a real `Estimate` the moment `Refit()` (called once ≥2 rays exist) finds two-or-more bearings that actually cross near each other.

### `SurveyCapture` / `SurveyGroup` — the manual "Mark Point" workflow
`SurveyCapture` is one trigger: **either** a `Ray2D` (forward-camera capture — a bearing only, ambiguous along its length until a second angle fixes it) **or** a direct `(PointX, PointY)` (bottom-camera capture — pointed straight down, the crosshair/frame-centre *is by definition* the point directly below the drone, so one shot is already an exact fix with no triangulation needed at all).

`SurveyGroup` is a manually-named collection (e.g. "CornerEast") — every "Mark Point" trigger given the same name adds another capture to the same group; since the operator names it directly, there's no auto-detection-style association ambiguity. `Refit()` prioritizes **direct points** over bearing rays: if any direct (bottom-cam) captures exist in the group, the estimate is simply their average, and any angled rays in the same group are left as context lines on the map rather than blended into an approximate position — because a direct point is an exact fix and a ray isn't, mixing them would make the estimate *worse*, not better.

### `TriangulationStore` — shared mutable state
Threading pattern shared with `PointCloudModel`/`WorldObjectRegistry`: one `_gate` lock guards all mutation; `GetSnapshot()` clones everything into an immutable `Snapshot` for the UI thread to read.

- **`AddAutoDetection(label, originX, originY, bearingDeg) → (X,Y)?`** — the entry point `AirSimPanel`'s detection loop calls per YOLO box. Throttles near-duplicate rays (drone barely moved since the last one for this label — `<1m` and `<2°`) so a static object detected every ~30ms doesn't flood a track with thousands of near-identical lines; a throttled call still returns the matched track's current best fix. Match logic: for a track that already has an `Estimate`, a new ray matches if its perpendicular distance to that estimate is under `MatchThresholdM` (6.0, widened from an original 4.0 — a wide orbit around one object was fragmenting into multiple tracks, each capturing only part of the sightings). For a track with **no** estimate yet (either exactly 1 ray, or ≥2 rays too near-parallel to fuse), matching is against the track's **most recent** ray rather than requiring exactly 1 — an explicit fix for a real bug where a track stuck at "too parallel to fuse" could never be rescued by a later, wider-angle sighting, permanently fragmenting one real object circled from many angles into several small, weak tracks.
- **`AddSurveyCapture`/`AddSurveyDirectPoint`** — the two Mark Point entry points (forward-bearing vs bottom-cam direct), both funnel through `AddCaptureCore` (find-or-create the named group, append, `Refit()`).
- **`ToggleConnection(a, b)`** — the "connect two survey points into a 3D object" feature the user recalled from memory and confirmed still exists — adds/removes an edge between two group numbers in `_connections`.
- **`ToLatLon`** — same flat-earth-offset-from-live-GPS-anchor approach as `PointCloudModel.ToLatLon` (independently implemented, not shared code — these two stores evolved separately).

## `TriangulationMapForm` — flat 2D bearing map

North-up 2D plot (`UserControl`), deliberately **not** a video overlay — AirSim's world X/Y already matches a compass frame, so a plain top-down plot is the natural view. Non-modal, redraws on a timer while `AirSimPanel` keeps feeding it.

- **Per-class visual identity**: `StyleFor(label)` gives person=circle, vehicles=square, everything else a hash-derived shape from the remaining set (so two arbitrary classes don't look alike); `ColorForLabel`/`LineColorForLabel` derive a deterministic per-label hue (`FromHsv(hash % 360, ...)`) so the same class gets the same colour across a session *and* across restarts — markers are saturated, sighting lines for the same label are a paler shade of the *identical* hue, so a glance associates a line with its marker. **`ColorForLabel` is `internal`, not `private`**, specifically so `KmlExporter` and `PointCloudExporter` can reuse the exact same hash-derived colour rather than maintaining independent copies.
- **Pan/zoom**: `Transform` (a `readonly record struct`) holds `(Scale, CenterWorldX/Y, CenterScreenX/Y)`; `_manualView` is `null` until the operator zooms or pans, at which point it becomes authoritative and stops auto-following new data — "just like any other map app." Mouse-wheel zoom re-centres on the point under the cursor (`ToWorld` → adjust scale → recompute centre so that same world point stays under the cursor); right-drag pan re-derives from a fixed anchor point every move (not incrementally) to avoid drift creep over a long drag.
- **`DrawRay`** — a bounded-length screen-space line draw: extending a *world-space* ray by a fixed metre count breaks at any zoom level (too short when zoomed in, GDI+-hostile huge pixel coordinates when zoomed out); working in screen space and capping at a few canvas-diagonals always reaches the edge and never overflows.
- **Connect mode** (`btnConnectMode`): click one survey point, then a second, to toggle a `TriangulationStore.Connections` edge — drawn with the true 3D distance (`Math.Sqrt(flatDist² + altDelta²)`) labelled at the midpoint. **This is the "manual survey → connect points into a 3D object" feature** referenced from earlier work and confirmed still present.
- Export via `btnExport` → `KmlExporter.Export` (KML/KMZ, disabled without a GPS fix).

## `Survey3DForm` — orbitable 3D view of the same survey data

Separate window (`UserControl`) from the flat 2D map — "flat plan + altitude labels" and "orbit around a point cloud" are different enough jobs that combining them would compromise both. Hand-rolled orthographic yaw/pitch orbit camera, structurally near-identical to `PointCloudForm`'s own copy and the extraction that became `OrbitCamera3D` (see [07-point-cloud-world-model.md](07-point-cloud-world-model.md)) — **all three camera implementations are independent copies by design**, not shared, so that improving one can never regress another. Draws: a Z=0 reference grid + N/E/Up axis gizmo (1-2-5 spacing sequence, same cue used everywhere else in the codebase), each survey group's raw direct-capture points connected in capture order (so shooting several points around a curve, e.g. a rounded pool corner, actually traces the curve instead of collapsing to one averaged blob), each group's fused estimate as an orange diamond, and inter-group `Connections` as 3D lines.

## `Waypoint.cs` — ground-plane station-keeping targets

`Waypoint`: `(Number, X, Y)` — **no altitude**, since these are horizontal station-keeping targets for the bottom-camera ring-alignment autopilot, not full 3D survey fixes (contrast `SurveyGroup`, which does carry altitude). `WaypointList`: an ordered, reorderable, thread-safe list (`Add`/`Remove`/`Move`/renumber-on-every-change). Explicitly described in its own doc comment as "the beginning implementation of waypoints" — right now it only backs one-at-a-time align/station-keeping (`AirSimPanel.StartAlign`); nothing sequences a flight through the whole list yet.

`WaypointListForm` — a simple reorderable list UI (`UserControl`) over `WaypointList`: up/down/remove/fly-to, polling-refreshed but content-diffed so a 250ms poll doesn't flicker or drop the current selection when nothing changed.

## `AnalysisWorkspaceForm` — the shared container

Hosts all four of the above views (Map, 3D Survey, Cloud, Waypoints) as `UserControl`s tiled 2×2 in one window, replacing what used to be four separate floating `Form`s. Each pane's maximize (⛶) collapses the *other* three panes to zero size via the `TableLayoutPanel`'s row/column styles (`SetMaximized`) rather than reparenting anything — `AirSimPanel`'s own per-view toolbar buttons (Map/3D View/Cloud View/Waypoints) call `SetMaximized` directly, so clicking one still feels like "open that view" even though it's really just re-weighting a shared grid.

## `KmlExporter.cs` — triangulation-map KML/KMZ export

**Distinct from `PointCloudExporter`'s own inline KML builder** (see [07-point-cloud-world-model.md](07-point-cloud-world-model.md)) — this one serializes `TriangulationStore` specifically: the flight path (as a `LineString`), each confirmed `DetectionTrack` (as a coloured `Placemark`, reusing `TriangulationMapForm.ColorForLabel`), each `SurveyGroup` (numbered, altitude-tagged), and each `Connections` edge (as a `LineString` with true 3D distance in its name). Deliberately **omits** raw sighting/survey bearing lines from the export — "there can be thousands" — only confirmed fixes, the flight path, and manual connections make it into the file. KMZ is just the same KML zipped (`ZipArchive` with a single `doc.kml` entry), picked automatically from the save dialog's chosen extension.

## How this relates to the 3D point-cloud/world-model system

These two systems (2D triangulation vs 3D point cloud) run **side by side**, fed from the same detection loop, and are not layered on top of each other — `TriangulationStore.AddAutoDetection`'s returned fix is used by `AirSimPanel.ProjectDetectionToCloud` as a **more stable depth anchor** for `PointCloudModel.AddRayObservation`'s ray-bucketing (a multi-viewpoint bearing intersection is far more stable than a single frame's noisy ground-cast — see [07-point-cloud-world-model.md](07-point-cloud-world-model.md)'s `AddRayObservation` section), but neither store depends on the other's internal state. The manual "Mark Point" / connect-points workflow described here is what directly inspired the AR **World Grid** overlay built 2026-07-30 (see [04-airsimpanel.md](04-airsimpanel.md)) — the user recalled this exact vertical-line-crosshair-triangulation technique from memory and asked for a live, camera-projected version of the same idea.
