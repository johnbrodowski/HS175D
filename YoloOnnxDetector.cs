using System.Drawing.Imaging;
using System.Runtime.InteropServices;
using Microsoft.ML.OnnxRuntime;
using Microsoft.ML.OnnxRuntime.Tensors;

namespace HS175D
{
    /// <summary>
    /// Local YOLOv5s object detection via ONNX Runtime - runs entirely in this process against
    /// whatever Bitmap it's handed (the AirSim chase-cam frame), unlike <see cref="NpuDetector"/>
    /// which offloads to the real drone's own NPU over adb and only works with actual hardware
    /// attached. Uses models/yolov5s.onnx - the SAME export docs-hub/pages/npu.html describes
    /// downloading to build the drone's own .rknn model, just run directly here instead of
    /// cross-compiled for the NPU.
    ///
    /// That export target matters: probing this file's InputMetadata/OutputMetadata (a throwaway
    /// console app, not shipped) showed it is NOT the single-output [1,25200,85] "everything
    /// already decoded" export some yolov5 ONNX exports use - it's the RAW three-scale feature
    /// maps ([1,255,80,80] / [1,255,40,40] / [1,255,20,20], stride 8/16/32), i.e. the Detect
    /// layer's grid-decode was left OUT of the graph (RKNN toolkit/runtime does that decode itself
    /// on-device instead). So this class does that decode by hand - the standard YOLOv5 v5/v6
    /// formula (sigmoid + "*2-0.5" grid offset + "(*2)^2 * anchor" box size, replacing v3's
    /// unstable exp()) - before running the usual confidence-threshold + per-class NMS.
    /// </summary>
    public sealed class YoloOnnxDetector : IDisposable
    {
        const int InputSize = 640;
        const float ConfThreshold = 0.35f;
        const float IouThreshold = 0.45f;

        // (stride, anchor widths/heights in pixels at the 640 input) - straight from yolov5s.yaml,
        // same for every yolov5s export regardless of training data since these are fixed priors,
        // not learned weights.
        static readonly (int Stride, (float W, float H)[] Anchors)[] Scales =
        {
            (8,  new[] { (10f, 13f), (16f, 30f), (33f, 23f) }),
            (16, new[] { (30f, 61f), (62f, 45f), (59f, 119f) }),
            (32, new[] { (116f, 90f), (156f, 198f), (373f, 326f) }),
        };

        static readonly string[] CocoNames =
        {
            "person","bicycle","car","motorcycle","airplane","bus","train","truck","boat","traffic light",
            "fire hydrant","stop sign","parking meter","bench","bird","cat","dog","horse","sheep","cow",
            "elephant","bear","zebra","giraffe","backpack","umbrella","handbag","tie","suitcase","frisbee",
            "skis","snowboard","sports ball","kite","baseball bat","baseball glove","skateboard","surfboard",
            "tennis racket","bottle","wine glass","cup","fork","knife","spoon","bowl","banana","apple",
            "sandwich","orange","broccoli","carrot","hot dog","pizza","donut","cake","chair","couch",
            "potted plant","bed","dining table","toilet","tv","laptop","mouse","remote","keyboard","cell phone",
            "microwave","oven","toaster","sink","refrigerator","book","clock","vase","scissors","teddy bear",
            "hair drier","toothbrush"
        };

        readonly InferenceSession _session;
        readonly string _inputName;

        // Diagnostics for AirSimPanel's on-screen detect log - so "no boxes visible" can be told
        // apart from "model genuinely sees nothing" vs "sees something but below threshold" vs
        // "crashed mid-inference", instead of a silent empty list either way.
        public int LastCandidateCount { get; private set; }     // pre-NMS, passed ConfThreshold
        public int LastKeptCount { get; private set; }           // post-NMS - what's actually returned/drawn
        public float LastMaxConfidence { get; private set; }     // best obj*classScore seen across ALL cells, even below threshold
        public long LastInferenceMs { get; private set; }
        public string? LastError { get; private set; }

        /// <summary>Loads the model with DirectML if a compatible GPU/driver is present, silently
        /// falling back to the CPU execution provider (always available) otherwise - this machine's
        /// integrated Intel graphics supports DirectML, but a bad driver shouldn't make detection
        /// unusable, just slower.</summary>
        public YoloOnnxDetector(string modelPath)
        {
            var options = new SessionOptions();
            try { options.AppendExecutionProvider_DML(0); }
            catch { /* no compatible GPU/driver - falls through to CPU */ }
            _session = new InferenceSession(modelPath, options);
            _inputName = _session.InputMetadata.Keys.First();
        }

        /// <summary>One inference + full decode/NMS pass. Boxes are returned in <paramref name="frame"/>'s
        /// own pixel coordinates (already un-letterboxed), same tuple shape NpuDetector/DetectionOverlay
        /// use. Never throws - callers get an empty list on any failure.</summary>
        public List<(string Label, Rectangle Box, float Confidence)> Detect(Bitmap frame)
        {
            var sw = System.Diagnostics.Stopwatch.StartNew();
            LastError = null;
            try
            {
                using var letterboxed = Letterbox(frame, InputSize, out float scale, out int padX, out int padY);
                var input = ToTensor(letterboxed);
                using var results = _session.Run(new[] { NamedOnnxValue.CreateFromTensor(_inputName, input) });

                var candidates = new List<(RectangleF Box, float Conf, int Cls)>();
                float maxConf = 0f;
                foreach (var value in results)
                {
                    var tensor = value.AsTensor<float>();
                    int gridH = tensor.Dimensions[2], gridW = tensor.Dimensions[3];
                    var (stride, anchors) = Scales.First(s => s.Stride == InputSize / gridH && gridH == gridW);
                    DecodeScale(tensor, stride, anchors, gridH, gridW, candidates, ref maxConf);
                }
                LastCandidateCount = candidates.Count;
                LastMaxConfidence = maxConf;

                var kept = NonMaxSuppression(candidates);
                LastKeptCount = kept.Count;
                var outList = new List<(string, Rectangle, float)>();
                foreach (var (box, conf, cls) in kept)
                {
                    float x1 = Math.Clamp((box.X - padX) / scale, 0, frame.Width);
                    float y1 = Math.Clamp((box.Y - padY) / scale, 0, frame.Height);
                    float x2 = Math.Clamp((box.X + box.Width - padX) / scale, 0, frame.Width);
                    float y2 = Math.Clamp((box.Y + box.Height - padY) / scale, 0, frame.Height);
                    string label = cls >= 0 && cls < CocoNames.Length ? CocoNames[cls] : $"class{cls}";
                    outList.Add((label, Rectangle.FromLTRB((int)x1, (int)y1, (int)x2, (int)y2), conf));
                }
                return outList;
            }
            catch (Exception ex) { LastError = ex.Message; return new List<(string, Rectangle, float)>(); }
            finally { LastInferenceMs = sw.ElapsedMilliseconds; }
        }

        static void DecodeScale(Tensor<float> t, int stride, (float W, float H)[] anchors, int gridH, int gridW, List<(RectangleF Box, float Conf, int Cls)> candidates, ref float maxConf)
        {
            const int attrsPerAnchor = 85;   // 4 box + 1 obj + 80 class
            for (int a = 0; a < anchors.Length; a++)
            {
                int baseCh = a * attrsPerAnchor;
                for (int gy = 0; gy < gridH; gy++)
                {
                    for (int gx = 0; gx < gridW; gx++)
                    {
                        // NOT re-sigmoided here - a diagnostic probe against this exact model file
                        // confirmed its raw output is already bounded to [0, ~0.94] (never negative,
                        // never >1) for every channel, meaning the export bakes in the Detect
                        // layer's y = x.sigmoid() call and only leaves the grid/anchor decode below
                        // out. Applying Sigmoid() again here (an earlier version of this code did)
                        // pushes near-zero background objectness up toward ~0.5, swamping real
                        // detections with false-positive noise - which is why no boxes ever showed.
                        float obj = t[0, baseCh + 4, gy, gx];
                        if (obj < ConfThreshold) continue;   // cheap early-out before scanning 80 class channels

                        float bestScore = 0f; int bestCls = 0;
                        for (int c = 0; c < 80; c++)
                        {
                            float s = t[0, baseCh + 5 + c, gy, gx];
                            if (s > bestScore) { bestScore = s; bestCls = c; }
                        }
                        float conf = obj * bestScore;
                        if (conf > maxConf) maxConf = conf;
                        if (conf < ConfThreshold) continue;

                        // YOLOv5 v5/v6 decode: box centre can land up to half a cell outside the
                        // cell's own bounds ("*2-0.5"), box size is (sigmoid*2)^2 * anchor - not the
                        // exp()-based decode older YOLO versions used.
                        float tx = t[0, baseCh + 0, gy, gx];
                        float ty = t[0, baseCh + 1, gy, gx];
                        float tw = t[0, baseCh + 2, gy, gx];
                        float th = t[0, baseCh + 3, gy, gx];
                        float cx = (tx * 2f - 0.5f + gx) * stride;
                        float cy = (ty * 2f - 0.5f + gy) * stride;
                        float w = (tw * 2f) * (tw * 2f) * anchors[a].W;
                        float h = (th * 2f) * (th * 2f) * anchors[a].H;

                        candidates.Add((new RectangleF(cx - w / 2f, cy - h / 2f, w, h), conf, bestCls));
                    }
                }
            }
        }

        static List<(RectangleF Box, float Conf, int Cls)> NonMaxSuppression(List<(RectangleF Box, float Conf, int Cls)> candidates)
        {
            var kept = new List<(RectangleF, float, int)>();
            foreach (var group in candidates.GroupBy(c => c.Cls))
            {
                var active = group.OrderByDescending(c => c.Conf).ToList();
                while (active.Count > 0)
                {
                    var best = active[0];
                    kept.Add(best);
                    active.RemoveAt(0);
                    active.RemoveAll(c => IoU(best.Box, c.Box) > IouThreshold);
                }
            }
            return kept;
        }

        static float IoU(RectangleF a, RectangleF b)
        {
            float x1 = Math.Max(a.Left, b.Left), y1 = Math.Max(a.Top, b.Top);
            float x2 = Math.Min(a.Right, b.Right), y2 = Math.Min(a.Bottom, b.Bottom);
            float interW = Math.Max(0, x2 - x1), interH = Math.Max(0, y2 - y1);
            float inter = interW * interH;
            float union = a.Width * a.Height + b.Width * b.Height - inter;
            return union <= 0 ? 0 : inter / union;
        }

        /// <summary>Aspect-preserving resize onto a fixed 640x640 canvas, gray-padded (114,114,114 -
        /// ultralytics' own letterbox fill colour) rather than black, matching what the model was
        /// trained/exported to expect. Returns the scale/pad so callers can map boxes back.</summary>
        static Bitmap Letterbox(Bitmap source, int size, out float scale, out int padX, out int padY)
        {
            scale = Math.Min((float)size / source.Width, (float)size / source.Height);
            int newW = Math.Max(1, (int)Math.Round(source.Width * scale));
            int newH = Math.Max(1, (int)Math.Round(source.Height * scale));
            padX = (size - newW) / 2;
            padY = (size - newH) / 2;

            var canvas = new Bitmap(size, size, PixelFormat.Format24bppRgb);
            using var g = Graphics.FromImage(canvas);
            g.InterpolationMode = System.Drawing.Drawing2D.InterpolationMode.Bilinear;
            using (var fill = new SolidBrush(Color.FromArgb(114, 114, 114))) g.FillRectangle(fill, 0, 0, size, size);
            g.DrawImage(source, padX, padY, newW, newH);
            return canvas;
        }

        /// <summary>Format24bppRgb is stored B,G,R per pixel in memory despite the name (a standard
        /// GDI+ quirk) - the model expects R,G,B (ultralytics' cv2 pipeline does im[...,::-1] before
        /// export), hence the swap below rather than a straight copy.</summary>
        static DenseTensor<float> ToTensor(Bitmap img)
        {
            int size = img.Width;
            var data = img.LockBits(new Rectangle(0, 0, size, size), ImageLockMode.ReadOnly, PixelFormat.Format24bppRgb);
            try
            {
                int stride = data.Stride;
                byte[] buffer = new byte[stride * size];
                Marshal.Copy(data.Scan0, buffer, 0, buffer.Length);

                var tensor = new DenseTensor<float>(new[] { 1, 3, size, size });
                for (int y = 0; y < size; y++)
                {
                    int rowStart = y * stride;
                    for (int x = 0; x < size; x++)
                    {
                        int i = rowStart + x * 3;
                        tensor[0, 0, y, x] = buffer[i + 2] / 255f;   // R
                        tensor[0, 1, y, x] = buffer[i + 1] / 255f;   // G
                        tensor[0, 2, y, x] = buffer[i + 0] / 255f;   // B
                    }
                }
                return tensor;
            }
            finally { img.UnlockBits(data); }
        }

        public void Dispose() => _session.Dispose();
    }
}
