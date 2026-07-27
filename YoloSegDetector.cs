using System.Drawing.Imaging;
using System.Runtime.InteropServices;
using Microsoft.ML.OnnxRuntime;
using Microsoft.ML.OnnxRuntime.Tensors;

namespace HS175D
{
    /// <summary>
    /// YOLO **segmentation** via ONNX Runtime - returns per-object instance masks, not just boxes, so
    /// the vision point cloud can project real object outlines instead of box corners. Sibling of
    /// <see cref="YoloOnnxDetector"/> (which stays the box-only path); this one additionally decodes the
    /// 32 mask-prototype coefficients every ultralytics seg head emits.
    ///
    /// Deliberately **version-agnostic** - it auto-detects the export's output layout so one class
    /// handles v5 through v12:
    ///   • v5-seg  : det output [1, N, 117]  (117 = 4 box + 1 obj + 80 cls + 32 mask), row-major.
    ///   • v8/9/11/12-seg : det output [1, 116, N]  (116 = 4 box + 80 cls + 32 mask, NO objectness),
    ///                      channels-first / transposed.
    /// plus a proto output [1, 32, mh, mw]. Which is which is found by tensor rank (proto = rank 4) and
    /// which axis carries the ~116/117 attributes. COCO 80-class names, same order as the box detector.
    /// </summary>
    public sealed class YoloSegDetector : IDisposable
    {
        const float ConfThreshold = 0.35f;
        const float IouThreshold = 0.45f;
        const int MaskChannels = 32;
        const int MaskMaxSide = 96;      // per-object mask is stored at most this many cells on its long edge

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
        readonly int _inputSize;

        public int LastKeptCount { get; private set; }
        public float LastMaxConfidence { get; private set; }
        public long LastInferenceMs { get; private set; }
        public string? LastError { get; private set; }
        public string ModelName { get; }

        /// <summary>One decoded object: box in the ORIGINAL frame's pixels, plus a low-res binary mask
        /// (<see cref="MaskW"/>×<see cref="MaskH"/> cells) covering exactly that box - 1 = object.</summary>
        public sealed class SegDetection
        {
            public string Label = "";
            public int ClassId;
            public float Confidence;
            public Rectangle Box;                 // original-frame pixels
            public byte[] Mask = Array.Empty<byte>();
            public int MaskW, MaskH;
        }

        public YoloSegDetector(string modelPath)
        {
            var options = new SessionOptions();
            try { options.AppendExecutionProvider_DML(0); }
            catch { /* no DirectML - CPU */ }
            _session = new InferenceSession(modelPath, options);
            _inputName = _session.InputMetadata.Keys.First();
            var dims = _session.InputMetadata[_inputName].Dimensions;   // [1,3,H,W]
            _inputSize = dims.Length == 4 && dims[3] > 0 ? dims[3] : 640;
            ModelName = Path.GetFileNameWithoutExtension(modelPath);
        }

        public List<SegDetection> Detect(Bitmap frame)
        {
            var sw = System.Diagnostics.Stopwatch.StartNew();
            LastError = null;
            try
            {
                using var letterboxed = Letterbox(frame, _inputSize, out float scale, out int padX, out int padY);
                var input = ToTensor(letterboxed, _inputSize);
                using var results = _session.Run(new[] { NamedOnnxValue.CreateFromTensor(_inputName, input) });

                Tensor<float>? det = null, proto = null;
                foreach (var v in results)
                {
                    var t = v.AsTensor<float>();
                    if (t.Dimensions.Length == 4 && t.Dimensions[1] == MaskChannels) proto = t;
                    else if (t.Dimensions.Length == 3) det = t;
                }
                if (det == null || proto == null) { LastError = "unexpected model outputs (need a detection + a [1,32,h,w] proto)"; return new(); }

                var kept = DecodeAndNms(det, out float maxConf);
                LastMaxConfidence = maxConf;

                int protoH = proto.Dimensions[2], protoW = proto.Dimensions[3];
                var outList = new List<SegDetection>();
                foreach (var k in kept)
                {
                    // Box: letterboxed-640 xywh -> original frame pixels.
                    float x1 = Math.Clamp((k.Cx - k.W / 2f - padX) / scale, 0, frame.Width - 1);
                    float y1 = Math.Clamp((k.Cy - k.H / 2f - padY) / scale, 0, frame.Height - 1);
                    float x2 = Math.Clamp((k.Cx + k.W / 2f - padX) / scale, 0, frame.Width - 1);
                    float y2 = Math.Clamp((k.Cy + k.H / 2f - padY) / scale, 0, frame.Height - 1);
                    int bw = (int)(x2 - x1), bh = (int)(y2 - y1);
                    if (bw < 2 || bh < 2) continue;

                    var det1 = new SegDetection
                    {
                        Label = k.Cls >= 0 && k.Cls < CocoNames.Length ? CocoNames[k.Cls] : $"class{k.Cls}",
                        ClassId = k.Cls,
                        Confidence = k.Conf,
                        Box = new Rectangle((int)x1, (int)y1, bw, bh)
                    };
                    BuildMask(det1, k.Coeffs, proto, protoH, protoW, scale, padX, padY);
                    outList.Add(det1);
                }
                LastKeptCount = outList.Count;
                return outList;
            }
            catch (Exception ex) { LastError = ex.Message; return new(); }
            finally { LastInferenceMs = sw.ElapsedMilliseconds; }
        }

        readonly record struct Cand(float Cx, float Cy, float W, float H, float Conf, int Cls, float[] Coeffs);

        List<Cand> DecodeAndNms(Tensor<float> det, out float maxConf)
        {
            // Locate the attribute axis (116 = v8-family, 117 = v5-family) vs the prediction axis.
            int a = det.Dimensions[1], b = det.Dimensions[2];
            bool attrFirst;   // true => det[0, attr, n]  (v8 channels-first);  false => det[0, n, attr] (v5)
            int attr, n;
            if (a is 116 or 117) { attrFirst = true; attr = a; n = b; }
            else { attrFirst = false; attr = b; n = a; }
            bool hasObj = attr == 117;
            int clsStart = hasObj ? 5 : 4;
            int numClasses = attr - clsStart - MaskChannels;
            int coeffStart = attr - MaskChannels;

            float Val(int pred, int k) => attrFirst ? det[0, k, pred] : det[0, pred, k];

            maxConf = 0f;
            var cands = new List<Cand>();
            for (int i = 0; i < n; i++)
            {
                float obj = hasObj ? Val(i, 4) : 1f;
                if (obj < ConfThreshold) continue;             // cheap early-out (v5 only; v8 obj==1)
                float best = 0f; int bestCls = 0;
                for (int c = 0; c < numClasses; c++)
                {
                    float s = Val(i, clsStart + c);
                    if (s > best) { best = s; bestCls = c; }
                }
                float conf = hasObj ? obj * best : best;
                if (conf > maxConf) maxConf = conf;
                if (conf < ConfThreshold) continue;

                var coeffs = new float[MaskChannels];
                for (int m = 0; m < MaskChannels; m++) coeffs[m] = Val(i, coeffStart + m);
                cands.Add(new Cand(Val(i, 0), Val(i, 1), Val(i, 2), Val(i, 3), conf, bestCls, coeffs));
            }
            return NonMaxSuppression(cands);
        }

        // Compute the object's mask: sigmoid(coeffs · proto) sampled at each mask cell, cropped to the
        // box, thresholded. Mask cells map back through the same letterbox so they line up with the
        // original frame's pixels (what the point-cloud projection expects).
        void BuildMask(SegDetection d, float[] coeffs, Tensor<float> proto, int protoH, int protoW,
            float scale, int padX, int padY)
        {
            int longSide = Math.Max(d.Box.Width, d.Box.Height);
            // Scale mask grid so its long edge is <= MaskMaxSide, preserving aspect.
            double f = longSide <= MaskMaxSide ? 1.0 : (double)MaskMaxSide / longSide;
            int maskW = Math.Max(1, (int)Math.Round(d.Box.Width * f));
            int maskH = Math.Max(1, (int)Math.Round(d.Box.Height * f));
            var mask = new byte[maskW * maskH];

            for (int my = 0; my < maskH; my++)
                for (int mx = 0; mx < maskW; mx++)
                {
                    // mask cell center -> original frame pixel -> letterbox 640 -> proto coords
                    double ox = d.Box.Left + (mx + 0.5) / maskW * d.Box.Width;
                    double oy = d.Box.Top + (my + 0.5) / maskH * d.Box.Height;
                    double fx = ox * scale + padX, fy = oy * scale + padY;   // 640 letterbox space
                    double px = fx / _inputSize * protoW, py = fy / _inputSize * protoH;
                    double val = SampleProto(proto, coeffs, px, py, protoW, protoH);
                    if (Sigmoid(val) > 0.5) mask[my * maskW + mx] = 1;
                }
            d.Mask = mask; d.MaskW = maskW; d.MaskH = maskH;
        }

        static double SampleProto(Tensor<float> proto, float[] coeffs, double px, double py, int protoW, int protoH)
        {
            int x0 = Math.Clamp((int)Math.Floor(px), 0, protoW - 1);
            int y0 = Math.Clamp((int)Math.Floor(py), 0, protoH - 1);
            double acc = 0;
            for (int k = 0; k < MaskChannels; k++) acc += coeffs[k] * proto[0, k, y0, x0];  // nearest proto cell
            return acc;
        }

        /// <summary>Enumerate object sample pixels in ORIGINAL-frame coordinates: boundary cells (mask
        /// edge) for outline/ray-lift, plus a sparser interior grid for ground fill. Strides trade
        /// density for speed.</summary>
        public static IEnumerable<(float U, float V, bool Boundary)> SamplePixels(SegDetection d, int boundaryStride, int interiorStride)
        {
            int w = d.MaskW, h = d.MaskH;
            byte At(int x, int y) => (x < 0 || y < 0 || x >= w || y >= h) ? (byte)0 : d.Mask[y * w + x];
            int bCount = 0;
            for (int my = 0; my < h; my++)
                for (int mx = 0; mx < w; mx++)
                {
                    if (At(mx, my) == 0) continue;
                    bool boundary = At(mx - 1, my) == 0 || At(mx + 1, my) == 0 || At(mx, my - 1) == 0 || At(mx, my + 1) == 0;
                    if (boundary)
                    {
                        if (bCount++ % Math.Max(1, boundaryStride) != 0) continue;
                    }
                    else
                    {
                        // interiorStride <= 0 disables interior sampling entirely, not "every pixel" -
                        // 0 would otherwise divide-by-zero via Math.Max(1,0)=1 and yield every interior
                        // cell, which is the opposite of what a caller passing 0 means.
                        if (interiorStride <= 0) continue;
                        if (mx % interiorStride != 0 || my % interiorStride != 0) continue;
                    }
                    float u = d.Box.Left + (mx + 0.5f) / w * d.Box.Width;
                    float v = d.Box.Top + (my + 0.5f) / h * d.Box.Height;
                    yield return (u, v, boundary);
                }
        }

        static float Sigmoid(double x) => (float)(1.0 / (1.0 + Math.Exp(-x)));

        List<Cand> NonMaxSuppression(List<Cand> candidates)
        {
            var kept = new List<Cand>();
            foreach (var group in candidates.GroupBy(c => c.Cls))
            {
                var active = group.OrderByDescending(c => c.Conf).ToList();
                while (active.Count > 0)
                {
                    var best = active[0];
                    kept.Add(best);
                    active.RemoveAt(0);
                    active.RemoveAll(c => IoU(best, c) > IouThreshold);
                }
            }
            return kept;
        }

        static float IoU(Cand a, Cand b)
        {
            float ax1 = a.Cx - a.W / 2, ay1 = a.Cy - a.H / 2, ax2 = a.Cx + a.W / 2, ay2 = a.Cy + a.H / 2;
            float bx1 = b.Cx - b.W / 2, by1 = b.Cy - b.H / 2, bx2 = b.Cx + b.W / 2, by2 = b.Cy + b.H / 2;
            float x1 = Math.Max(ax1, bx1), y1 = Math.Max(ay1, by1), x2 = Math.Min(ax2, bx2), y2 = Math.Min(ay2, by2);
            float interW = Math.Max(0, x2 - x1), interH = Math.Max(0, y2 - y1);
            float inter = interW * interH, union = a.W * a.H + b.W * b.H - inter;
            return union <= 0 ? 0 : inter / union;
        }

        static Bitmap Letterbox(Bitmap source, int size, out float scale, out int padX, out int padY)
        {
            scale = Math.Min((float)size / source.Width, (float)size / source.Height);
            int newW = Math.Max(1, (int)Math.Round(source.Width * scale));
            int newH = Math.Max(1, (int)Math.Round(source.Height * scale));
            padX = (size - newW) / 2; padY = (size - newH) / 2;
            var canvas = new Bitmap(size, size, PixelFormat.Format24bppRgb);
            using var g = Graphics.FromImage(canvas);
            g.InterpolationMode = System.Drawing.Drawing2D.InterpolationMode.Bilinear;
            using (var fill = new SolidBrush(Color.FromArgb(114, 114, 114))) g.FillRectangle(fill, 0, 0, size, size);
            g.DrawImage(source, padX, padY, newW, newH);
            return canvas;
        }

        static DenseTensor<float> ToTensor(Bitmap img, int size)
        {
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
