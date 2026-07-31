# AirSim Subsystem Documentation

This is a full function-by-function documentation pass over every AirSim/SIM-related file in the HS175D project, written 2026-07-30. It exists because the AirSim tab grew organically over many sessions (RPC transport → camera geometry → vision detection → point cloud → Tier-1 world model → Tier-2 line/wireframe pipeline → AR calibration overlays → autonomy routines) without a single place describing how it all fits together — this is that place.

**How to use this:** each numbered file below documents one subsystem in depth — every class, every non-trivial method, and *why* it's built the way it is (not just what the code does, but the design decisions and bugs that shaped it). Start with the architecture map immediately below if you need the big picture, or jump straight to the file covering whatever you're touching.

## Architecture: how a pixel becomes a 3D point

```mermaid
flowchart TD
    AirSim["AirSim (Unreal sim)"] -->|msgpack-rpc, TCP 41451| RPC["MsgpackRpcClient / AirSimMultirotorClient (01)"]
    RPC -->|telemetry, camera image| Panel["AirSimPanel.cs (04) — the control surface"]
    Panel -->|pose + FOV + tilt| CamModel["CameraModel.Build (02)"]
    Panel -->|video frame| Detectors["YoloOnnxDetector / YoloSegDetector / CvLineDetector (03)"]
    CamModel -->|pixel to world ray| RayGeo["RayGeometry3D: IntersectGround / IntersectVerticalLine / FuseRays3D (02)"]
    Detectors -->|detections + masks| Panel
    RayGeo --> PointCloud["PointCloudModel — dense semantic cloud (07)"]
    RayGeo --> WorldObj["WorldObjectRegistry — Tier-1 rough map (07)"]
    RayGeo --> Triangulation["TriangulationStore — 2D bearing fusion (08)"]
    Detectors -->|LSD segments| LineGraph["LineGraph -> LineGraphLift -> LineCloud3D (05)"]
    Panel -->|locked target, many frames| VoxelCarver["VoxelCarver — shape-from-silhouette (06)"]
    VoxelCarver --> PointCloud
    PointCloud --> CloudView["PointCloudForm / Cloud View"]
    WorldObj --> WorldMap["WorldMapForm"]
    Triangulation --> MapView["TriangulationMapForm / Survey3DForm (08)"]
    LineGraph --> CloudView
    Panel -->|ui.set / named commands| DebugBus["DebugBus — localhost control surface (09)"]
    Panel <-->|persisted sliders| AppSettings["AppSettings (09)"]
```

## File index

| # | Topic | Covers |
|---|---|---|
| [01](01-rpc-transport.md) | RPC Transport | `MsgpackRpcClient`, `AirSimMultirotorClient` — every AirSim RPC call this app makes |
| [02](02-geometry-camera.md) | Geometry & Camera Core | `Vec3`/`Ray3D`, `RayGeometry3D`, `CameraModel` — the pixel↔world math everything else builds on |
| [03](03-vision-detection.md) | Vision / Detection | `YoloOnnxDetector`, `YoloSegDetector`, `CvLineDetector` — frame-in, detections-out |
| [04](04-airsimpanel.md) | **AirSimPanel.cs** | The main control surface — connection lifecycle, flight-control pipeline, video/render loop, detection feed, carve/solidify, all autonomy routines, DebugBus integration |
| [05](05-line-wireframe.md) | Line / Wireframe Pipeline | `LineGraph`, `LineGraphLift`, `LineCloud3D` — the Tier-2 building-wireframe roadmap |
| [06](06-autonomy-routines.md) | Autonomy Routines | `VoxelCarver`, `OrbitWizardForm`, `AutoTuneForm`, `SceneManagerForm` |
| [07](07-point-cloud-world-model.md) | Point Cloud & World Model | `PointCloudModel`/`PointCloudForm`/`PointCloudExporter`, `WorldObjectRegistry`/`WorldMapForm`, `OrbitCamera3D` |
| [08](08-triangulation-survey.md) | Triangulation & Manual Survey | `ObjectTriangulation`, `TriangulationMapForm`, `Survey3DForm`, `Waypoint`/`WaypointListForm`, `AnalysisWorkspaceForm`, `KmlExporter` |
| [09](09-shared-infra.md) | Shared Infrastructure | `AppSettings`, `DebugBus` — not AirSim-specific, but essential to how the tab is tuned/driven |

## The big recurring themes, if you read nothing else

1. **NED frame throughout, Z-up only at the render boundary.** `RayGeometry3D`/`CameraModel`/`AirSimMultirotorClient` all work in AirSim's native NED (X=north, Y=east, Z=**down**). `PointCloudModel`, `WorldObjectRegistry`, and `LineCloud3D` all flip to Z-up (altitude) exactly once, on the way *in* to storage, so every renderer (`PointCloudForm`, `WorldMapForm`, `Survey3DForm`) works in one consistent up-positive world without needing to know NED exists.
2. **Near-horizon ground-casting is the recurring failure mode.** `RayGeometry3D.IntersectGround` is numerically unstable for near-horizontal rays (tiny angle change → huge distance change) — this single fact is the root cause traced through the point-cloud "starburst," the Lines wireframe "fan of spikes," and the original World Grid "vanishes at -64°/-63°" bug. The fix pattern is always the same shape: cap the trusted real-world length after lifting, don't try to fix it upstream in pixel space.
3. **Conditioning matters more than a nonzero determinant.** Both least-squares fusers (`RayGeometry.Fuse` 2D, `RayGeometry3D.FuseRays3D` 3D) reject a solve whose eigenvalue ratio is too low even when the determinant is technically nonzero — a near-collinear flight path or a narrow-baseline ray bundle can pass a naive nonzero-determinant check while still producing a confidently-wrong fix hundreds of metres off.
4. **Sim-only ground truth is explicitly firewalled from the production path.** `SimGetObjectPose`/Scene Manager's "Use as target"/`QueryGroundTruth` all exist purely to validate the vision pipeline against a known-correct position while developing against AirSim — a real drone has no such oracle, and the code comments repeatedly flag this so a future session doesn't accidentally let the deployable algorithm depend on it.
5. **Every camera-offset/ground-truth bug this session (2026-07-30) traced back to one constant.** `CameraOffsetX`/`CameraOffsetZ` being nonzero made "under the camera" and "under the drone" two different points for every single ground-truth comparison in the file — World Grid, crosshair, Lines lift, all of it. It's zero now. If a future change ever reintroduces a nonzero camera mount offset (e.g. to keep the airframe out of frame again), every ground-truth reference point in `AirSimPanel.cs` needs to move together, not just one side — see [04-airsimpanel.md §4](04-airsimpanel.md#4-camera-model--the-offset-bug-2026-07-30).
