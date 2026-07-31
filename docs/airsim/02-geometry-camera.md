# 02 — Geometry & Camera Core

Files: [`RayGeometry3D.cs`](../../RayGeometry3D.cs) (112 lines), [`CameraProjection.cs`](../../CameraProjection.cs) (192 lines)

Pure math, no UI/threading/AirSim-RPC dependencies. This is the geometric foundation every vision feature builds on: the point cloud, the Lines/wireframe pipeline, the World Grid overlay, and the crosshair rangefinder all go through `CameraModel` to turn a 2D pixel + drone pose into a 3D world position, and through `RayGeometry3D` to actually intersect/fuse those rays.

## `RayGeometry3D.cs`

### `Vec3` (readonly record struct: X, Y, Z — all `double`)
Minimal 3-vector. Deliberately **double**, not `System.Numerics.Vector3` (float) — at metre scale over ~150m ranges, float rounding on repeated ray/normal-equation math was worth avoiding. Frame is whatever the caller uses; the point-cloud/line pipelines build these in AirSim **NED** (X=north, Y=east, Z=down). Operators: `+`, `-`, `* scalar`, `Dot`, `Length`, `Normalized()` (returns `this` unchanged if length < 1e-12, avoiding a divide-by-zero on a degenerate vector rather than throwing).

### `Ray3D` (readonly record struct: Origin `Vec3`, Dir `Vec3`)
An origin + a **unit** direction. The 3D analog of the 2D triangulator's `Ray2D` (which collapses everything to a compass bearing) — this keeps the full line-of-sight so a pixel can be projected onto the ground plane or crossed against other views in 3D.

### `RayGeometry3D` static class
Three pure functions, all documented in detail in their own doc comments (reproduced/summarized here):

- **`IntersectGround(ray, groundZ=0.0, maxRangeM=150.0) → Vec3?`**
  Where a ray meets the horizontal plane `Z = groundZ` (NED convention: ground is `Z=0`, a camera above it sits at negative Z). Returns `null` if: the ray isn't pointing down (`dz <= 1e-6`), the intersection point is behind the ray's origin (`t <= 0`), or the hit is farther than `maxRangeM` (a near-horizontal ray otherwise projects kilometres out — rejected as noise, not fabricated as a measurement). **This is the single most load-bearing function in the whole vision stack** — it's the dense, correspondence-free backbone for the point cloud, the Lines ground-cast pass, and the World Grid's footprint computation. Its near-horizon instability (tiny angle change → huge distance change) is the root cause behind the "starburst" artifacts chased repeatedly through this project's history (see [05-line-wireframe.md](05-line-wireframe.md) and [04-airsimpanel.md](04-airsimpanel.md)).

- **`IntersectVerticalLine(ray, baseX, baseY) → Vec3?`**
  The **single-view-metrology** trick: given a known vertical real-world line (constant X,Y, varying Z — e.g. a building's wall corner, anchored via a trusted ground-cast base point), find where an arbitrary ray comes horizontally **closest** to that line (least-squares closest approach, not an exact intersection, since pixel noise/lens distortion mean a real ray almost never crosses the line exactly). Returns `null` if the ray is itself near-vertical (its XY direction is ~0 — the horizontal closest-point is undefined) or if the closest approach falls behind the camera. This is the mechanism behind `LineGraphLift`'s "borrow height from a connected wall-base vertex" pass — see [05-line-wireframe.md](05-line-wireframe.md).

- **`FuseRays3D(rays) → Vec3?`**
  Least-squares fusion of **N≥2** rays to the single 3D point minimizing total squared perpendicular distance to all of them. Each ray contributes its perpendicular-projector matrix `(I − d·dᵀ)` to a symmetric 3×3 normal-equations system, solved via cofactor inverse (no external linear-algebra dependency). This is the 3D sibling of the 2D triangulator's `RayGeometry.Fuse`. Two rejection gates, both returning `null` rather than a garbage point: (1) `|det| < 1e-9` — a fully singular (near-parallel) bundle; (2) `det/diagProd < MinConditionRatio (0.02)` — a **conditioning** check beyond a merely-nonzero determinant: this ratio collapses toward 0 exactly when the rays converge from too narrow a spread of viewing angles (high off-diagonal correlation eating the matrix's effective rank) even while the determinant stays technically nonzero. This specific check was added after a real bug where a near-parallel ray bundle fused one real object's position 100+ metres off from reality. Used by `PointCloudModel`'s "lift elevated" feature and (optionally) object triangulation.

## `CameraProjection.cs` — `CameraModel`

`readonly struct CameraModel`. The pinhole-camera + drone-attitude model that is the geometric heart of every vision feature: it turns a 2D pixel into a 3D world-space line of sight, computed once per frame (not per pixel) via `Build`.

**Frame convention:** everything is AirSim's own NED (X=north, Y=east, Z=DOWN), so the drone's Euler angles from telemetry drop straight in with no re-derivation — same convention the 2D bearing triangulator already used (yaw 0 = +X/north, 90 = +Y/east). **Sanity anchors worth remembering** (from the class's own doc comment, and independently re-verified via the scratchpad test harness on 2026-07-30): at level attitude and tilt=0, the boresight ray points along the current yaw heading, horizontal. At tilt=−90° (camera pitched fully down), the boresight points straight down (+Z), hitting the ground directly below the drone.

### Construction

**`Build(droneX, droneY, droneAltM, yawDeg, pitchDeg, rollDeg, cameraTiltRad, cameraOffsetForwardM, cameraOffsetDownM, hFovDeg, imageW, imageH) → CameraModel`**

Folds the whole per-frame transform into one 3×3 rotation matrix + an origin point, so a frame with thousands of sampled pixels only pays for a matrix-vector multiply each (`Ray(u,v)`), not a full re-composition per pixel. Steps:
1. Builds the standard aerospace 3-2-1 (yaw, pitch, roll) body→NED direction-cosine matrix (`r00..r22`).
2. Builds `Ry(cameraTiltRad)` — the camera-tilt-as-extra-pitch-about-body-Y rotation (+tilt raises the boresight, −tilt lowers it toward the ground) — and composes `M = R_bn · Ry(tilt)` (camera axes → NED).
3. Computes the camera's actual **origin**: the drone's own NED position (`droneX, droneY, -droneAltM`) plus the mount offset (`cameraOffsetForwardM` along body +X, `cameraOffsetDownM` along body +Z) **rotated into NED** by the body attitude — i.e. the offset isn't just added in world axes, it rotates with the vehicle.
4. Precomputes `tanH`/`tanV` from the horizontal FOV and image aspect ratio (square pixels assumed — vertical FOV follows from `imageH/imageW`).

**This `cameraOffsetForwardM`/`cameraOffsetDownM` pair is exactly `AirSimPanel`'s `CameraOffsetX`/`CameraOffsetZ` constants** — see [04-airsimpanel.md](04-airsimpanel.md) for the 2026-07-30 investigation that found the camera-vs-vehicle-origin mismatch and settled on `(0, 0)` (camera coincident with the body/GPS origin) after AirSim's own `simGetCameraInfo` proved unreliable as an auto-calibration source.

### Instance members

| Member | Purpose |
|---|---|
| `Origin` | The camera's world-space position (post-offset). |
| `Forward` | Unit boresight direction in NED — equivalent to `Ray(imageCenter)` but without the pixel-math overhead. |
| `Ray(u, v) → Ray3D` | Pixel (u right, v down, origin top-left — same convention YOLO boxes/masks use) → a unit-direction world-space ray. Builds the camera-frame ray `(1, xn·tanH, yn·tanV)` from normalized pixel coordinates, then rotates it into NED via the precomputed matrix. |
| `AzimuthDeg(u, v)` | True compass bearing of the ray through a pixel, projected onto the horizontal plane (0=north/+X, 90=east/+Y) — feeds directly into the 2D bearing triangulator. Explicitly documented as replacing an older, WRONG approximation (`yaw + pixel-offset-fraction * halfFOV`) that implicitly assumed a level, untilted camera and silently drifted as soon as the camera tilted or the pixel moved toward the frame edge on a wide FOV. This is exact at any attitude/tilt because it's just the already-correct 3D ray's horizontal component. |
| `GroundPoint(u, v, groundZ=0.0, maxRangeM=150.0) → Vec3?` | Convenience wrapper: `RayGeometry3D.IntersectGround(Ray(u,v), ...)`. |
| `ProjectAtDepth(ray, depthAlongBoresight) → Vec3` | The "billboard" alternative to `GroundPoint`: places a ray at a **fixed depth along the boresight** rather than intersecting the ground plane. Used once one pixel of an object (its ground-contact point) establishes real depth — every other pixel of that same object is placed at that same depth instead of being independently ground-cast, which is what previously smeared tall objects into long streaks (a pixel near an object's top travels much further before its own ray would reach the ground than a pixel at its feet). |
| `EstimateSpanM(left, top, right, bottom, depthAlongBoresight) → (WidthM, HeightM)` | Rough real-world width/height of a detection box at a known depth: casts rays through the box's left/right and top/bottom edge midpoints, projects each to the given depth via `ProjectAtDepth`, measures the resulting 3D spans. Explicitly a "flat billboard" approximation — enough to size a placeholder box/cylinder for the Tier-1 world model, not a precise measurement. |
| `Project(worldPoint) → PointF?` | The **inverse** of `Ray()`: world NED point → the image pixel it projects to, or `null` if it's behind the camera (`cf <= 1e-6`). Rotates the point into camera axes via `Mᵀ` (valid since M is orthonormal), then does the perspective divide. Used to draw world-anchored overlays onto the live video: the World Grid, the ground reticle/boresight look-line, the align-target ring. Caller is responsible for clipping the result to the visible frame. |
| `ForwardDepth(worldPoint) → double` | Exposes `Project`'s own "cf" (camera-frame forward component) directly — positive means in front of the image plane. Added specifically so a caller drawing a **line** (not just a point) can clip it to the visible half at the exact near-plane crossing via linear interpolation between two `ForwardDepth` values, instead of dropping the whole segment when only one endpoint fails `Project`. This is what fixed the World Grid's "only one line orientation visible" bug — see [04-airsimpanel.md](04-airsimpanel.md). |

## How this connects to the rest of the app

`CameraModel.Build` is called fresh every frame everywhere a pixel needs to become a 3D point or a 3D point needs to become a pixel: `AirSimPanel`'s detection/point-cloud pipeline, the Lines/wireframe lift (`LineGraphLift`), the World Grid overlay, the crosshair rangefinder, and the look-vector overlays. `RayGeometry3D`'s three functions are the only place actual ray/plane/line intersection math happens — every "where is this thing in 3D" question in the codebase reduces to one of `IntersectGround`, `IntersectVerticalLine`, or `FuseRays3D`.
