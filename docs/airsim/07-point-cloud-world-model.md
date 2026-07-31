# 07 — Point Cloud & World Model (Tier 1)

Files: [`PointCloudModel.cs`](../../PointCloudModel.cs) (312), [`PointCloudForm.cs`](../../PointCloudForm.cs) (+`.Designer.cs`, 366), [`PointCloudExporter.cs`](../../PointCloudExporter.cs) (106), [`WorldObjectRegistry.cs`](../../WorldObjectRegistry.cs) (162), [`WorldMapForm.cs`](../../WorldMapForm.cs) (+`.Designer.cs`, 259), [`OrbitCamera3D.cs`](../../OrbitCamera3D.cs) (80)

Two parallel, independently-evolved "what's around the drone" models, both fed passively from the same YOLO-seg detections as the drone flies, both rendered in their own orbitable 3D window:

| | **`PointCloudModel`** (Cloud View) | **`WorldObjectRegistry`** (World Map, Tier 1) |
|---|---|---|
| Unit of storage | One point per **voxel** (dense, LiDAR-like) | One instance per **real object** (sparse, semantic) |
| Merge tolerance | ~1.2m (`MergeDistanceM`) — fine enough that a leg and a body are separate points | ~3m (`MergeRadiusM`) — object-scale, so two nearby readings of the same car stay one car |
| Count | Thousands of points | Dozens of objects |
| Index | Hash grid (`Dictionary<VoxelKey,...>`) — O(1) | Plain linear scan — fine at this count |
| Rendered as | Coloured dots + the `LineCloud3D` wireframe overlay | Primitives: box / cylinder+sphere / capsule |

Both use the exact same statistical machinery (Welford running mean + variance) and the exact same confidence formula — described once here, applies to both.

## `PointCloudModel` — the dense semantic cloud

**Spatial index:** a hash grid keyed by `(quantized voxel, classId)` — `VoxelKey(X,Y,Z,Cls)`, cell edge = `VoxelSizeM` (default 1.0m, live-adjustable). Class is part of the key so a tree overhanging a road stays two points, not an averaged mush. `FindNear` checks the point's own voxel plus all 26 neighbours for the nearest same-class point within `MergeDistanceM` (default 1.2m).

**`CloudPoint` (private class):** running Welford mean (`MeanX/Y/Z`, `M2X/Y/Z`) — refines with every observation rather than being overwritten. `ErrorM` is the pooled positional spread (`sqrt(sum of M2 / (n-1))`), doubling as the reported "estimated positional error." `Elevated` flags whether this point came from the multi-view ray-fusion path (see below) rather than a plain single-ray ground-cast.

### Two ways a point gets its depth

1. **`AddGroundObservation(ned, classId, label, detConf, when)`** — the dense, correspondence-free backbone: one ray → `IntersectGround` → one point, stored via `AddObservation(..., elevated: false)`.
2. **`AddRayObservation(ray, classId, label, detConf, when, anchorXY?)`** — multi-view least-squares fusion (**"M4"**, the documented real fix for single-view depth noise). Only active if `EnableElevatedLift` (default **true** — it's the primary depth refinement now, not an opt-in extra). Rays are bucketed by `(classId, floor(X/LiftCellM), floor(Y/LiftCellM))` — bucketed by an externally-supplied `anchorXY` (typically the 2D bearing-triangulated fix for the same detection) when available, specifically **not** by the ray's own noisy ground-cast, because that would be circular: the very instability this exists to fix would scatter the same real object's rays into different buckets before convergence gets a chance to run. Falls back to the ray's own ground-cast only for a first, not-yet-triangulated sighting. Once a bucket has ≥`MinLiftRays` (4) rays spanning ≥`MinBaselineM` (3m) of real separation, `RayGeometry3D.FuseRays3D` is tried; the fused point is only accepted if its average distance from all contributing ray origins stays under `MaxGroundRangeM` (rejects a near-degenerate/near-parallel bundle that can fuse to an implausibly distant point while still reporting a deceptively low residual — the exact failure mode that once put a real object 100+ metres off) **and** the average perpendicular residual (`PointRayDistance`) stays under `MaxLiftResidualM` (1.0m). Returns the fused point (or `null`) so a caller like the orbit-scan lock can re-anchor itself on a converged fuse instead of a single noisy ground-cast.

**Confidence formula** (`ComputeConfidence`, shared conceptually with `WorldObjectRegistry`): `0.5·obsFactor + 0.3·detConfAvg + 0.2·agreement`, where `obsFactor = 1 - e^(-observations/4)` (saturating: ~0.22 at 1 sighting, ~0.63 at 4, ~0.92 at 10) and `agreement = 1/(1+errorM)` (1m of spread → 0.5). Blends "seen it a lot," "the detector was confident," and "the sightings actually agree spatially" into one `[0,1]` number.

**Maintenance:** `Prune(minConfidence, maxUnseenAge)` drops points that never earned trust *and* haven't been re-seen recently — clears one-off phantom crossings without touching solid, well-supported geometry. `RemoveLabel(label)` drops every point under a label — used by `AirSimPanel.RunCarve` right before injecting a fresh Solidify shell, so the old passively-accumulated "billboard fill" points for that object don't sit alongside the new carved shell (a correct tight deer next to a stale coarse blob of the same label).

**Geo-referencing:** `UpdateDronePosition` captures a live `(lat, lon, x, y)` anchor whenever real GPS telemetry arrives; `ToLatLon(x,y)` converts any local X/Y via a flat-earth offset from that anchor (same approximation AirSim itself uses internally, and the same one `TriangulationStore`/`KmlExporter` use — see [08-triangulation-survey.md](08-triangulation-survey.md)).

**Tunables surfaced live in `PointCloudForm`:** `VoxelSizeM`/`MergeDistanceM` (via the detail slider, kept at a fixed 1.2x ratio), `EnableElevatedLift`/`ContactOnly` (checkboxes), `GroundZ`/`MaxGroundRangeM`/`MaxObjectSpanM` (billboard-depth sanity — an over-far depth anchor would inflate a small object into a giant sheet; if a mask would project wider than this at its chosen depth, the frame's depth is untrusted and only the bounded contact point is kept).

## `PointCloudForm` — Cloud View window

Orbitable 3D viewer (`UserControl`, hosted inside `AnalysisWorkspaceForm`). Deliberately its **own** hand-rolled orthographic orbit camera (yaw/pitch, drag-rotate/right-drag-pan/wheel-zoom) — a near-duplicate of `Survey3DForm`'s, kept separate on purpose (see `OrbitCamera3D`'s own doc comment below) rather than shared, so improving one view can't regress the other.

Notable behavior beyond plain rendering:
- **Class filter + color mode**: a checklist of every label seen so far (`RefreshClassList`, syncs new classes in as checked, preserves user's own unchecked choices), plus a color-by-class vs color-by-confidence toggle (`FromHsv` red→green ramp for confidence).
- **`btnFit`**: recenters/rescales the camera to bound the current filtered point set.
- Canonical view snap buttons (`btnViewTop/Front/Side`) — snaps the same orbit camera to a fixed angle rather than building a true split multi-pane view; enough to sanity-check a shape lines up the same way from three canonical directions.
- **Renders `_lineCloud.GetSnapshot()`** (the `LineCloud3D` wireframe — see [05-line-wireframe.md](05-line-wireframe.md)) as orange lines, drawn *under* the point cloud so denser point clusters still read on top; `btnClear` clears both the point cloud and the line cloud together.
- `btnExport` → `PointCloudExporter.Export` (PLY always available; KML/KMZ only if the cloud has a GPS fix).
- `btnPrune` → `PointCloudModel.Prune` with the current confidence-slider floor and a fixed 10s unseen-age.
- `DrawGroundAndAxes` — a real ground grid (not just a ring) at Z=0, spacing snapped to a 1-2-5 sequence to stay ~55px per cell at any zoom (same cue reused in `WorldMapForm`), plus N/E/Up axis gizmo.

## `PointCloudExporter` — PLY / CSV / KML / KMZ

Static export helper, format picked by the target file's extension. **PLY is primary** — the universal point-cloud interchange MeshLab/CloudCompare open directly, carrying per-point RGB (colour-by-class via `TriangulationMapForm.ColorForLabel`) so semantics survive the trip; frame is remapped `(Y,X,Z)` so it opens right-side-up as a right-handed PLY (x=east,y=north,z=up). **CSV** is the flat tabular alternative (one row per point, lat/lon blank if no GPS anchor yet). **KML/KMZ** groups points into one Google-Earth folder per class (toggle a whole class's visibility in Earth's own tree) — this file builds its **own** inline KML string; it is a **separate** implementation from `KmlExporter.cs` (which serves the triangulation map instead — see [08-triangulation-survey.md](08-triangulation-survey.md)), not a shared helper.

## `WorldObjectRegistry` + `WorldMapForm` — Tier 1 "rough world model"

This is the feature that reframed the whole vision-pipeline goal (per the `airsim-world-model-goal` memory): not precise single-object scanning, but a **live rough map** — drop a simple primitive at each detected object's estimated position/size as the drone flies, no locking or orbiting required, refined over time.

**`WorldObjectRegistry`**: identity = `label + spatial proximity` (nearest same-label instance within `MergeRadiusM`, else a new instance) — deliberately much coarser than `PointCloudModel`'s voxel merge, because here two nearby sightings of the same car *should* collapse to one car. `Observe(label, classId, position, widthM, heightM, detConf, when)` folds in a sighting exactly like `PointCloudModel.AddObservation` (Welford mean on position, plus a running mean on width/height — `widthM`/`heightM` ≤0 means "no measurement this frame," leaving the mean untouched). Same `ComputeConfidence` shape as `PointCloudModel`'s. `GetSnapshot()` falls each object's width/height back to its class's `ShapeRecipe` default until real measurements (`> 0.05m` mean) have converged — so a just-detected object still draws at a plausible size instead of a zero-size point.

**`ShapeRecipe` table**: explicit `(PrimitiveKind, DefaultWidthM, DefaultHeightM)` entries for the COCO-80 classes plausible in an AirSimNH-style scene (car/truck/bus/motorcycle/bicycle/bench → `Box`; person/dog/cat/horse/cow/sheep/bird/elephant/bear/"animal" → `Capsule`; potted plant → `CylinderSphere`), everything else falls back to a small generic `Box` rather than being silently dropped. **Adding a future "house"/"tree" class only needs a new row here** — no other code changes, per the design note in the file. The `"animal"` entry is a stand-in for `AirSimPanel`'s unified-animal-classes feature (see [04-airsimpanel.md](04-airsimpanel.md)).

**`WorldMapForm`**: the live renderer — `Form` (not a docked `UserControl` like `PointCloudForm`), same drag/pan/zoom UX via the shared `OrbitCamera3D`. Renders each object as one of three primitives:
- **`DrawBox`**: an axis-aligned 8-vertex box, 6 faces depth-sorted and drawn back-to-front (translucent fill + outline, or wireframe-only via the `chkWireframe` checkbox).
- **`DrawCylinderSphere`**: an 8-gon trunk prism + a screen-space filled-circle "canopy" billboard at the top — a rudimentary tree stand-in; at this fidelity a flat disc facing the camera reads fine as a canopy.
- **`DrawCapsule`**: a single screen-space vertical ellipse at the object's centre height — "something upright is here," deliberately not over-built for a person/animal stand-in.

`Shades(baseColor, confidence)` fades a primitive in by confidence — low confidence renders faint/tentative, firming up (higher fill/line alpha) as more sightings accumulate, giving a visible "converging" feel as the drone flies. Optional per-object label overlay (`chkLabels`) shows `"{label} ({observations})"`.

## `OrbitCamera3D` — the shared orbit-camera math (used only by `WorldMapForm`)

A **fresh, standalone extraction** of the same hand-rolled orthographic yaw/pitch orbit-camera math that `Survey3DForm` and `PointCloudForm` each still carry their own independent copy of. Deliberately **not** wired into those two older views (per the file's own doc comment) — they keep working exactly as-is, untouched, so refactoring this extraction can't regress them; this exists purely so a *third* copy didn't need to be pasted inline into `WorldMapForm`.

World frame X=north, Y=east, Z=up. **Orthographic on purpose** — no perspective divide/near-plane clipping to get wrong, and it reads fine at this scale; "depth" (`Projector.Project`'s second tuple element) only feeds the painter's-algorithm back-to-front draw order, it never scales rendered size. `Scale` is a direct pixels-per-metre zoom factor. `BuildProjector(w,h)` bakes the camera basis + canvas size into an immutable `Projector` struct once per paint pass, so every vertex that frame projects consistently without rebuilding the basis per point; `Projector.PixelsPerMetre` is exposed specifically so billboards (capsules, tree canopies) can be sized in pixels without projecting extra reference points.

## How this all fits together

`AirSimPanel`'s `RunSegFrame`/`ProjectDetectionToCloud` is the single feed point: every `YoloSegDetector.SegDetection` from a passing frame gets ground-cast/lifted via `CameraModel`/`RayGeometry3D` and pushed into **both** `PointCloudModel` (dense visualization, PLY/KML export, ground-truth comparison) **and** `WorldObjectRegistry` (the Tier-1 rough map) — see [04-airsimpanel.md](04-airsimpanel.md) for exactly where and how that projection happens, plus the Scan/Orbit/Solidify autonomy routines that (optionally) refine a *locked* object's shape further via `VoxelCarver` (see [06-autonomy-routines.md](06-autonomy-routines.md)).
