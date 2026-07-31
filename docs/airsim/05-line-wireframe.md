# 05 — Line / Wireframe Pipeline (Tier-2 World Model)

Files: [`LineGraph.cs`](../../LineGraph.cs) (246 lines), [`LineGraphLift.cs`](../../LineGraphLift.cs) (90 lines), [`LineCloud3D.cs`](../../LineCloud3D.cs) (42 lines)

Built 2026-07-30 as the concrete "Tier-2 building wireframe" step of the `airsim-world-model-goal` roadmap: Tier-1 (see [07-point-cloud-world-model.md](07-point-cloud-world-model.md)) drops rough primitives (box/cylinder/capsule) at detected-object positions; Tier-2 aims to actually outline structures (houses, walls, streets) as real wireframes. The pipeline is four stages, each its own file/class:

```
CvLineDetector.Detect()        →  raw LSD line segments (2D pixels, noisy/duplicated)
        ↓
LineGraph.Build()               →  cleaned vertex/edge graph (2D pixels)
        ↓
LineGraphLift.Lift()             →  per-vertex 3D position (NED) via single-view metrology
        ↓
LineCloud3D.AddEdges()           →  accumulated 3D wireframe (Z-up), rendered in Cloud View
```

(`CvLineDetector` itself is documented in [03-vision-detection.md](03-vision-detection.md).)

## `LineGraph` — 2D cleanup

LSD returns a "soup" of disconnected segments: both sides of every thick stroke, fence/grass texture, and no notion that two segments meeting at a roof peak share a point. `LineGraph.Build` turns that into a real graph via **four sequential passes**:

**`Build(segs, mergeRadiusPx=10, minEdgeLengthPx=15, collinearToleranceDeg=15, parallelAngleToleranceDeg=8, parallelOffsetTolerancePx=12, parallelMaxGapPx=40) → LineGraph`**

1. **Endpoint clustering** (inline `VertexFor` local function): each segment endpoint either joins an existing vertex within `mergeRadiusPx` (nearest-match, not first-match) or creates a new one. Degenerate edges (both endpoints merged to the same vertex) and exact-duplicate edges are dropped via a `HashSet<(int,int)>`.
2. **Length prune**: edges shorter than `minEdgeLengthPx` *after* merging are dropped — a merge can shrink a short segment to near-zero length (two nearby texture fragments collapsing onto each other).
3. **`MergeCollinear(graph, collinearToleranceDeg)`**: repeatedly finds a degree-2 vertex whose two edges point in nearly opposite directions from it (dot-product/cosine test) — i.e. a straight line passes *through* it, not a real corner — and fuses the two edges into one, restarting the whole scan after each fuse (counts are small, tens–low hundreds of vertices per frame, so simplicity beats incremental adjacency patching). A genuine 90° building corner has a ~0 dot product between its outgoing edges and is correctly left alone.
4. **`CompactOrphans(graph)`**: drops vertices no surviving edge references and remaps indices, so a consumer walking `Vertices` never needs to separately check "is this one actually connected to anything." Called after both the collinear pass and the parallel pass.
5. **`MergeParallel(graph, parallelAngleToleranceDeg, parallelOffsetTolerancePx, parallelMaxGapPx)`**: catches what `MergeCollinear` structurally can't — edges that **don't share an endpoint at all** but lie on nearly the same infinite line (both edges of one thick painted stroke, a fan of shingle-row segments). Groups edges by `(orientation mod 180°, signed perpendicular offset from origin)` within tolerance, **and** requires proximity along that line (`parallelMaxGapPx`) so two coincidentally-collinear-but-distant edges (a fence and an unrelated distant roofline) don't bridge into one long fake edge spanning the frame. Each group of 2+ collapses into a single edge spanning the group's combined extent along its own averaged direction; a tight exact-match vertex dedup (`GetOrAddVertex`, 0.25px² tolerance — much tighter than `mergeRadiusPx`) keeps a genuine shared corner between two differently-oriented groups as one vertex rather than forking into coincident duplicates.

**All six numeric parameters are exposed as live sliders in `AirSimPanel`** (see [04-airsimpanel.md](04-airsimpanel.md)) — this is the exact set of knobs the 2026-07-30 "lines are messy" debugging session was tuning. Key lesson from that session: pushing `mergeRadiusPx`/`parallelAngleToleranceDeg`/`parallelOffsetTolerancePx` too far below their defaults (10px/8°/12px) means near-duplicate LSD detections of the same real edge never consolidate, and each survives into the 3D lift independently — a direct cause of "fan of spikes" artifacts in the accumulated wireframe.

## `LineGraphLift` — 2D → 3D via single-view metrology

**`Lift(graph, cam, groundZ, maxGroundRangeM, maxLiftLenM, verticalToleranceDeg=25, maxHeightM=30) → Result`**, `Result = (Vec3?[] Positions, bool[] GroundTrusted)` (one entry per graph vertex).

Two-pass approach, chosen specifically to avoid full vanishing-point math:

**Pass 1 (ground-cast):** every vertex is projected onto the ground plane (`Z=groundZ`) via `CameraModel.GroundPoint`/`RayGeometry3D.IntersectGround`. Reliable for edges actually touching the ground (curbs, foundations); numerically unstable for near-horizon rays (rooflines, anything elevated — see `IntersectGround`'s own instability warning in [02-geometry-camera.md](02-geometry-camera.md)). A vertex only becomes **ground-trusted** if at least one of its incident edges' ground-cast length stays under `maxLiftLenM` — the same signal that rejects "starburst" noise, applied per-vertex rather than per-frame.

**Pass 2 (vertical-wall lift):** for each untrusted vertex, look at its trusted neighbours; if the 2D edge to a trusted neighbour is close enough to dead-vertical (`angleFromVerticalDeg <= verticalToleranceDeg`), treat that neighbour's already-known `(X,Y)` as a point on a real-world **vertical line** (a wall corner: constant X,Y, varying Z) and cast the untrusted vertex's own camera ray against that line via `RayGeometry3D.IntersectVerticalLine`. This is what turns a roofline vertex — which pass 1 alone would pin to ground height — into something with a real, approximate altitude, *provided* this frame's graph actually connected it to the building's vertical edge. A roofline with no visible connecting wall edge stays `null` (undetermined) rather than guessing.

**Sanity gate:** the recovered altitude must satisfy `0 < altitude <= maxHeightM`. A "vertical" 2D edge that isn't really a wall corner (noise, a shadow, an unrelated near-vertical LSD segment) produces an arbitrary result through the same math, including physically impossible negative altitudes (below the anchor it was borrowed from) — rejected results simply try the vertex's *other* trusted neighbours instead of accepting garbage.

**2026-07-30 sensitivity findings** (from a scratchpad test harness built specifically to check this): 1px of endpoint jitter on either the anchor or the far vertex only moves the recovered altitude by a few centimetres, even out at 20–30m range/shallow tilt — so this math is *not* the source of the "fan of spikes" artifact users saw. The actual cause was traced to `LineGraph`'s merge/parallel-tolerance sliders being set too tight (see above) plus the **Min 3D lift length** slider (`AirSimPanel`'s `_sldLineMinLiftLenM`) being left at 0m, disabling the one filter specifically built to reject "too small to be a house/street/walkway" clutter.

## `LineCloud3D` — accumulation

Simple accumulator, the wireframe analog of `PointCloudModel`'s point accumulation — feeds Cloud View's line-overlay layer.

| Member | Purpose |
|---|---|
| `MaxSegments` (default 20000) | Ring-buffer cap — oldest segments dropped first once exceeded, bounding growth from a long hover re-observing the same structure. |
| `AddEdges(nedEdges)` | Takes edges in **NED** (Z=down, matching `CameraModel`/`RayGeometry3D`'s frame) and flips them to **Z-up** on the way in (same convention `PointCloudModel.AddGroundObservation` uses), for `Survey3DForm`-style rendering. |
| `Clear()` / `Count` / `GetSnapshot()` | Standard accumulator surface; `GetSnapshot()` returns a locked-then-copied list so a renderer never sees a torn/mid-mutation collection. |

**Explicitly v1, by design** (per its own doc comment): **no cross-frame deduplication or fusion** — re-observing the same real edge just adds another near-duplicate segment rather than refining one. This was a deliberate choice to get the whole pose-capture → ground-cast → accumulate → render pipeline working end-to-end first; real fusion (matching a new segment against nearby existing ones) is a known, planned follow-up. This is also *why* the 2026-07-30 "capture-cadence" sliders (`_sldLineCaptureMinTimeMs/DistCm/RotDeg` in `AirSimPanel`) exist — spacing out *when* a capture is even attempted is currently the only lever against flooding this accumulator with near-identical viewpoints during an automated orbit/path pass, since there's no post-hoc dedup to clean it up afterward.

## Downstream consumption

`AirSimPanel`'s `DetectionLoop` runs this whole pipeline end-to-end at ~4Hz (throttled, with an additional "pose roughly unchanged AND settings unchanged → skip" cache and the capture-cadence gate on top), then hands `_lineCloud3D`'s accumulated segments to:
- **Cloud View** (`PointCloudForm`) — rendered as an orange wireframe layer under the semantic point cloud.
- Two new DebugBus diagnostic commands (`lines.clear`, `lines.metrics`, added 2026-07-30) that let an external script quantify a run (edge count, total length, % of length above ground level, a rough connected-components "distinct object" count) without eyeballing Cloud View — see [04-airsimpanel.md](04-airsimpanel.md) and [09-shared-infra.md](09-shared-infra.md).

See [04-airsimpanel.md](04-airsimpanel.md) for the full live-tunable-slider list, the capture-cadence gate implementation, and the "camera offset" root-cause fix that this whole pipeline's accuracy also depended on.
