# 03 — Vision / Detection Layer

Files: [`YoloOnnxDetector.cs`](../../YoloOnnxDetector.cs) (248 lines), [`YoloSegDetector.cs`](../../YoloSegDetector.cs) (304 lines), [`CvLineDetector.cs`](../../CvLineDetector.cs) (62 lines)

Three independent, swappable "frame in → detections out" engines. None of them know about AirSim, poses, or 3D — they operate purely on a `Bitmap` and hand back 2D pixel-space results. Everything 3D (ground-casting, lifting, fusing) happens one layer up, in `AirSimPanel` using `CameraModel`/`RayGeometry3D` (see [02-geometry-camera.md](02-geometry-camera.md)).

## `YoloOnnxDetector` — box-only object detection

Local YOLOv5s inference via ONNX Runtime, running in-process against any `Bitmap` (the AirSim chase-cam frame) — unlike `NpuDetector` (real-drone-only), which offloads to the physical drone's NPU over adb. Uses `models/yolov5s.onnx`, the same export the drone's own `.rknn` NPU model is built from, just run directly here instead of cross-compiled.

**Why the hand-rolled decode exists:** probing this exact model file's input/output metadata (via a disposable console app, not shipped) showed it is **not** the single-output `[1,25200,85]` "everything already decoded" export some YOLOv5 ONNX exports use. It's the **raw three-scale feature maps** — `[1,255,80,80]`/`[1,255,40,40]`/`[1,255,20,20]` at strides 8/16/32 — meaning the `Detect` layer's grid-decode was left **out** of the graph (the RKNN toolkit/runtime does that decode itself on-device). So `YoloOnnxDetector` does the standard YOLOv5 v5/v6 decode formula by hand.

| Member | Purpose |
|---|---|
| `Scales` (static) | `(stride, anchors[])` triples straight from `yolov5s.yaml` — fixed priors, not learned weights, so identical for every yolov5s export regardless of training data. |
| `CocoNames` (static) | The 80 COCO class names, in training order — index = class ID everywhere in this file. |
| Ctor `(modelPath)` | Creates the ONNX `InferenceSession`, trying DirectML first (`AppendExecutionProvider_DML(0)`) and silently falling back to CPU if unavailable — a bad GPU driver should make detection slower, not unusable. |
| `LastCandidateCount`/`LastKeptCount`/`LastMaxConfidence`/`LastInferenceMs`/`LastError` | Diagnostics so the UI's detect log can distinguish "model genuinely sees nothing," "sees something but below threshold," and "crashed mid-inference" — all of which would otherwise look identical (an empty list). |
| `Detect(frame) → List<(Label, Box, Confidence)>` | The full pipeline: letterbox → tensor → session run → per-scale decode (`DecodeScale`) → NMS → map boxes back from the padded/scaled letterbox space into the original frame's own pixel coordinates. Never throws. |
| `DecodeScale(...)` | Per grid-cell, per-anchor decode. **Important, previously-broken subtlety documented inline:** the objectness channel is read **without re-applying sigmoid** — a diagnostic probe confirmed this model's raw output is already bounded to `[0, ~0.94]`, meaning the export bakes the `Detect` layer's `sigmoid()` in and only omits the grid/anchor math. An earlier version of this code *did* re-apply `Sigmoid()`, which pushed near-zero background objectness up toward ~0.5 and swamped every real detection with false-positive noise — the reason no boxes ever showed up. Box decode is the standard v5/v6 formula: centre can land up to half a cell outside the cell (`*2 - 0.5` offset), size is `(sigmoid*2)² * anchor` (replacing v3's unstable `exp()`). |
| `NonMaxSuppression(candidates)` | Per-class greedy NMS: sort by confidence, keep the best, drop everything with IoU over threshold against it, repeat. |
| `IoU(a, b)` | Standard intersection-over-union on two `RectangleF`s. |
| `Letterbox(source, size, out scale, out padX, out padY)` | Aspect-preserving resize onto a fixed square canvas, padded with **gray (114,114,114)** — matching Ultralytics' own letterbox fill colour, which is what the model was trained/exported to expect (not black). |
| `ToTensor(img)` | GDI+'s `Format24bppRgb` stores bytes as **B,G,R** in memory despite the name — the model expects R,G,B (Ultralytics' `cv2` pipeline reverses channels before export), hence the explicit swap rather than a straight `Marshal.Copy`. |

## `YoloSegDetector` — instance segmentation (masks, not just boxes)

Sibling of `YoloOnnxDetector`; additionally decodes the 32 mask-prototype coefficients every Ultralytics **seg** head emits, so the point cloud can project real object *outlines* instead of just box corners.

**Deliberately version-agnostic** — auto-detects the export's output layout so one class handles YOLOv5-seg through v12-seg:
- v5-seg: detection output `[1, N, 117]` (117 = 4 box + 1 objectness + 80 class + 32 mask coeffs), row-major.
- v8/9/11/12-seg: detection output `[1, 116, N]` (116 = 4 box + 80 class + 32 mask, **no objectness**), channels-first/transposed.
- Both also emit a proto output `[1, 32, maskH, maskW]`.

Which tensor is which is found dynamically: the proto tensor is rank-4, and whichever axis of the detection tensor is 116 or 117 elements wide tells you both the family (`hasObj = attr==117`) and whether it's channels-first.

| Member | Purpose |
|---|---|
| `SegDetection` (class) | One decoded object: `Label`, `ClassId`, `Confidence`, `Box` (original-frame pixels), and a **low-resolution binary mask** (`Mask`/`MaskW`/`MaskH`) covering exactly that box. |
| Ctor `(modelPath)` | Same DirectML-then-CPU pattern as the box detector; also reads the model's actual expected input size from `InputMetadata` (falls back to 640) since seg exports aren't guaranteed to be 640×640. |
| `Detect(frame) → List<SegDetection>` | Letterbox → tensor → session run → identify det/proto outputs by shape → `DecodeAndNms` → for each kept candidate, map its box back to original-frame pixels and call `BuildMask`. |
| `DecodeAndNms(det, out maxConf)` | Locates the attribute axis (116 vs 117) and prediction axis, reads objectness only if present (v8-family bakes `obj≡1` into the class score instead), finds the best class per candidate, and threshold-filters before NMS — same shape of logic as the box detector's `DecodeScale`, generalized over the layout difference. |
| `BuildMask(d, coeffs, proto, ...)` | Computes the object's mask as `sigmoid(coeffs · proto)`, sampled at each output mask cell and thresholded at 0.5. Mask resolution is capped at `MaskMaxSide=96` cells on the long edge (aspect-preserving) — a resolution/memory tradeoff, not a precision requirement, since downstream consumers only need "is this pixel part of the object," not a fine boundary. Each mask cell maps back through the same letterbox transform used going in, so it lines up with the *original* frame's pixels (what the point-cloud projection expects). |
| `SampleProto(proto, coeffs, px, py, ...)` | Nearest-cell dot product of the 32 mask coefficients against the proto tensor at one location — the per-pixel piece of the `coeffs · proto` mask formula. |
| `SamplePixels(d, boundaryStride, interiorStride)` (static, `IEnumerable`) | Enumerates object pixels in **original-frame coordinates**, split into boundary cells (mask edge — used for outline/ray-lift) and a sparser interior grid (used for ground fill). `interiorStride <= 0` disables interior sampling entirely — deliberately *not* the same as stride 1 (every pixel), which the `Math.Max(1, interiorStride)` guard would otherwise produce by accident. This is the function `AirSimPanel`'s point-cloud capture (`RunSegFrame`) iterates to turn one segmentation mask into many individually ground-cast/lifted rays. |
| `NonMaxSuppression`/`IoU` | Same per-class greedy NMS as the box detector, operating on the `Cand` record struct instead of `RectangleF` directly. |
| `Letterbox`/`ToTensor` | Same logic as `YoloOnnxDetector`'s (gray-pad letterbox, BGR→RGB channel swap), just parameterized by the model's actual detected input size rather than a hardcoded 640. |

## `CvLineDetector` — classical line-segment detection (Tier-2 wireframe input)

Experimental, and explicitly **not** a learned model — wraps OpenCvSharp's binding to OpenCV's **LSD** (Line Segment Detector). This is the concrete first step of the Tier-2 building-wireframe roadmap (see `airsim-world-model-goal` memory / [05-line-wireframe.md](05-line-wireframe.md)): find generic straight edges (rooflines, wall corners, fences) rather than object classes, then cluster them into a graph and lift to 3D.

| Member | Purpose |
|---|---|
| `LineSeg` (readonly record struct: X1,Y1,X2,Y2) | One straight segment in the source frame's own pixel coordinates; `LengthPx` computed on demand. |
| `LastError`/`LastRawCount`/`LastRunMs` (static) | Same diagnostic pattern as the YOLO detectors' instance properties, but **static** here since `CvLineDetector` itself is a static class (no per-instance state — LSD has no model weights to load) — without these, a native-load failure or Mat-conversion error would look indistinguishable from "genuinely no edges in this frame." |
| `Detect(frame, minLengthPx=20f) → List<LineSeg>` | Converts the `Bitmap` to an OpenCV `Mat`, grayscales it (LSD operates on single-channel intensity), runs `LineSegmentDetector.Create().Detect(...)`, then filters out anything shorter than `minLengthPx` before it ever reaches a caller — a wireframe pass only cares about edges long enough to be structural, and this cheaply prunes fence/grass texture fragments up front. **Never throws** — returns an empty list on any failure so a bad/disposed frame can't take down whatever loop polls this every tick; callers check `LastError` to tell a real failure apart from "ran fine, found nothing above threshold." |

## How these three connect downstream

- `YoloOnnxDetector` feeds `AirSimPanel`'s box-overlay "Detect" mode (`_detections`) — pure 2D visualization plus the 2D bearing-triangulator's older detection-to-bearing path.
- `YoloSegDetector` feeds the vision **point cloud** (`PointCloudModel` via `RunSegFrame`/`ProjectDetectionToCloud`) and the Tier-1 **world model** (`WorldObjectRegistry`) — see [07-point-cloud-world-model.md](07-point-cloud-world-model.md).
- `CvLineDetector` feeds the **Lines/wireframe** pipeline: its raw segments go into `LineGraph.Build` for 2D cleanup, then `LineGraphLift.Lift` for 3D height recovery, then `LineCloud3D` for accumulation — see [05-line-wireframe.md](05-line-wireframe.md).

All three run on a background loop inside `AirSimPanel` (`DetectionLoop`), each independently throttled/gated, and all three are optional/toggleable — you can run any combination (or none) simultaneously.
