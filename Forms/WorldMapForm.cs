using System.Drawing.Drawing2D;

namespace HS175D
{
    /// <summary>
    /// Live, low-fidelity 3D "world model" view (Tier 1). Reads WorldObjectRegistry - one tracked
    /// instance per real object the drone has detected while flying - and draws each as a rough
    /// primitive (box / cylinder+sphere / capsule) sized and placed from its running estimate, faded by
    /// confidence so freshly-seen objects appear tentative and firm up as they're re-sighted. Not a
    /// point cloud and not a precise scan: a rough semantic map of the drone's surroundings that builds
    /// up passively as it flies, no locking or orbiting required.
    ///
    /// Orthographic orbit camera (OrbitCamera3D), same drag-rotate / right-drag-pan / wheel-zoom UX as
    /// the other 3D views. World frame X=north, Y=east, Z=up (metres); each object's stored position is
    /// its ground-contact point, and its primitive rises HeightM from there.
    /// </summary>
    public partial class WorldMapForm : Form
    {
        readonly WorldObjectRegistry _registry;
        readonly OrbitCamera3D _cam = new();

        bool _rotating, _panning;
        Point _dragAnchor;
        double _anchorYaw, _anchorPitch;
        Vec3 _panAnchorTarget;

        public WorldMapForm(WorldObjectRegistry registry)
        {
            _registry = registry;
            InitializeComponent();
            Theme.Apply(this);
            canvas.BackColor = Color.White;
            lblStatus.ForeColor = Theme.Muted;
            canvas.MouseWheel += canvas_MouseWheel;
        }

        void redrawTimer_Tick(object? sender, EventArgs e) => canvas.Invalidate();

        void btnClear_Click(object? sender, EventArgs e) { _registry.Clear(); canvas.Invalidate(); }

        void btnFit_Click(object? sender, EventArgs e)
        {
            var objs = _registry.GetSnapshot();
            if (objs.Count == 0) { _cam.Target = default; _cam.Scale = 20; _cam.YawDeg = 45; _cam.PitchDeg = 28; canvas.Invalidate(); return; }
            double minX = objs.Min(o => o.X), maxX = objs.Max(o => o.X);
            double minY = objs.Min(o => o.Y), maxY = objs.Max(o => o.Y);
            double minZ = objs.Min(o => o.Z), maxZ = objs.Max(o => o.Z + o.HeightM);
            _cam.Target = new Vec3((minX + maxX) / 2, (minY + maxY) / 2, (minZ + maxZ) / 2);
            double span = Math.Max(Math.Max(maxX - minX, maxY - minY), Math.Max(maxZ - minZ, 5));
            _cam.Scale = Math.Min(canvas.Width, canvas.Height) * 0.35 / span;
            _cam.YawDeg = 45; _cam.PitchDeg = 28;
            canvas.Invalidate();
        }

        void canvas_MouseWheel(object? sender, MouseEventArgs e)
        {
            _cam.Scale = Math.Clamp(_cam.Scale * (e.Delta > 0 ? 1.15 : 1 / 1.15), 0.5, 500);
            canvas.Invalidate();
        }

        void canvas_MouseDown(object? sender, MouseEventArgs e)
        {
            _dragAnchor = e.Location;
            if (e.Button == MouseButtons.Left) { _rotating = true; _anchorYaw = _cam.YawDeg; _anchorPitch = _cam.PitchDeg; }
            else if (e.Button == MouseButtons.Right) { _panning = true; _panAnchorTarget = _cam.Target; }
        }

        void canvas_MouseMove(object? sender, MouseEventArgs e)
        {
            if (_rotating)
            {
                _cam.YawDeg = _anchorYaw + (e.X - _dragAnchor.X) * 0.4;
                _cam.PitchDeg = Math.Clamp(_anchorPitch - (e.Y - _dragAnchor.Y) * 0.4, -89.0, 89.0);
                canvas.Invalidate();
            }
            else if (_panning)
            {
                var proj = _cam.BuildProjector(canvas.Width, canvas.Height);
                double dx = (e.X - _dragAnchor.X) / _cam.Scale, dy = (e.Y - _dragAnchor.Y) / _cam.Scale;
                _cam.Target = new Vec3(
                    _panAnchorTarget.X - dx * proj.Right.X + dy * proj.Up.X,
                    _panAnchorTarget.Y - dx * proj.Right.Y + dy * proj.Up.Y,
                    _panAnchorTarget.Z - dx * proj.Right.Z + dy * proj.Up.Z);
                canvas.Invalidate();
            }
        }

        void canvas_MouseUp(object? sender, MouseEventArgs e) { _rotating = false; _panning = false; }

        void canvas_Paint(object? sender, PaintEventArgs e)
        {
            var g = e.Graphics;
            g.SmoothingMode = SmoothingMode.AntiAlias;
            var proj = _cam.BuildProjector(canvas.Width, canvas.Height);
            var objs = _registry.GetSnapshot();

            DrawGround(g, proj);
            DrawAxis(g, proj, new Vec3(1, 0, 0), Color.Firebrick, "N");
            DrawAxis(g, proj, new Vec3(0, 1, 0), Color.ForestGreen, "E");
            DrawAxis(g, proj, new Vec3(0, 0, 1), Color.RoyalBlue, "Up");

            using var font = new Font("Segoe UI", 8f);
            using var labelBrush = new SolidBrush(Color.Black);
            bool wire = chkWireframe.Checked, labels = chkLabels.Checked;

            // Objects far-to-near so nearer primitives occlude farther ones.
            var ordered = objs
                .Select(o => (o, Depth: proj.Project(new Vec3(o.X, o.Y, o.Z + o.HeightM / 2)).Depth))
                .OrderByDescending(t => t.Depth);
            foreach (var (o, _) in ordered)
            {
                var baseColor = TriangulationMapForm.ColorForLabel(o.Label);
                var recipe = WorldObjectRegistry.RecipeFor(o.Label);
                var pos = new Vec3(o.X, o.Y, o.Z);
                switch (recipe.Kind)
                {
                    case PrimitiveKind.Box: DrawBox(g, proj, pos, o.WidthM, o.HeightM, baseColor, o.Confidence, wire); break;
                    case PrimitiveKind.CylinderSphere: DrawCylinderSphere(g, proj, pos, o.WidthM, o.HeightM, baseColor, o.Confidence, wire); break;
                    default: DrawCapsule(g, proj, pos, o.WidthM, o.HeightM, baseColor, o.Confidence, wire); break;
                }
                if (labels)
                {
                    var (top, _) = proj.Project(new Vec3(o.X, o.Y, o.Z + o.HeightM));
                    g.DrawString($"{o.Label} ({o.Observations})", font, labelBrush, top.X + 4, top.Y - 14);
                }
            }

            lblStatus.Text = $"Left-drag = rotate, right-drag = pan, scroll = zoom   ·   {objs.Count} object(s)";
        }

        // Faint z=0 ground grid + brighter centre lines, so rotation isn't disorienting. Spacing snaps
        // to a 1-2-5 sequence to stay ~55 px per cell at any zoom - same cue the other 3D views use.
        void DrawGround(Graphics g, OrbitCamera3D.Projector proj)
        {
            double gridTarget = 55.0 / Math.Max(_cam.Scale, 0.01);
            double spacing = 1000;
            foreach (var s in new[] { 0.5, 1.0, 2, 5, 10, 20, 50, 100, 200, 500, 1000 }) if (s >= gridTarget) { spacing = s; break; }
            const int half = 8; double ext = half * spacing;
            double gx0 = Math.Round(_cam.Target.X / spacing) * spacing, gy0 = Math.Round(_cam.Target.Y / spacing) * spacing;
            using var gridPen = new Pen(Color.FromArgb(50, 200, 200, 200), 1f);
            using var midPen = new Pen(Color.FromArgb(110, 200, 200, 200), 1.3f);
            for (int i = -half; i <= half; i++)
            {
                var pen = i == 0 ? midPen : gridPen;
                double gx = gx0 + i * spacing, gy = gy0 + i * spacing;
                g.DrawLine(pen, proj.Project(new Vec3(gx, gy0 - ext, 0)).Screen, proj.Project(new Vec3(gx, gy0 + ext, 0)).Screen);
                g.DrawLine(pen, proj.Project(new Vec3(gx0 - ext, gy, 0)).Screen, proj.Project(new Vec3(gx0 + ext, gy, 0)).Screen);
            }
        }

        void DrawAxis(Graphics g, OrbitCamera3D.Projector proj, Vec3 dir, Color color, string label)
        {
            double len = Math.Max(2.0, Math.Min(canvas.Width, canvas.Height) / (2.0 * _cam.Scale) * 0.15);
            var p0 = proj.Project(_cam.Target).Screen;
            var p1 = proj.Project(_cam.Target + dir * len).Screen;
            using var pen = new Pen(color, 2f);
            g.DrawLine(pen, p0, p1);
            using var brush = new SolidBrush(color);
            g.DrawString(label, new Font("Segoe UI", 8f, FontStyle.Bold), brush, p1.X + 3, p1.Y - 6);
        }

        // Confidence fades a primitive in: low = faint/tentative, high = solid.
        static (Color Fill, Color Line) Shades(Color baseColor, float confidence)
        {
            int fillA = (int)Math.Clamp(40 + confidence * 150, 30, 200);
            int lineA = (int)Math.Clamp(120 + confidence * 135, 110, 255);
            return (Color.FromArgb(fillA, baseColor), Color.FromArgb(lineA, baseColor));
        }

        // Axis-aligned box: square footprint of side w centred on pos.XY, rising from pos.Z to pos.Z+h.
        void DrawBox(Graphics g, OrbitCamera3D.Projector proj, Vec3 pos, double w, double h, Color baseColor, float conf, bool wire)
        {
            double r = w / 2;
            double z0 = pos.Z, z1 = pos.Z + h;
            var c = new Vec3[8];
            c[0] = new Vec3(pos.X - r, pos.Y - r, z0); c[1] = new Vec3(pos.X + r, pos.Y - r, z0);
            c[2] = new Vec3(pos.X + r, pos.Y + r, z0); c[3] = new Vec3(pos.X - r, pos.Y + r, z0);
            c[4] = new Vec3(pos.X - r, pos.Y - r, z1); c[5] = new Vec3(pos.X + r, pos.Y - r, z1);
            c[6] = new Vec3(pos.X + r, pos.Y + r, z1); c[7] = new Vec3(pos.X - r, pos.Y + r, z1);
            int[][] faces =
            {
                new[] { 0, 1, 2, 3 }, new[] { 4, 5, 6, 7 },   // bottom, top
                new[] { 0, 1, 5, 4 }, new[] { 1, 2, 6, 5 },   // sides
                new[] { 2, 3, 7, 6 }, new[] { 3, 0, 4, 7 },
            };
            DrawFaces(g, proj, c, faces, baseColor, conf, wire);
        }

        // Trunk = an 8-gon prism; canopy = a screen-space filled circle billboard at the top. Rudimentary
        // "tree" stand-in; a canopy sphere at this fidelity reads fine as a flat disc facing the camera.
        void DrawCylinderSphere(Graphics g, OrbitCamera3D.Projector proj, Vec3 pos, double w, double h, Color baseColor, float conf, bool wire)
        {
            var (fill, line) = Shades(baseColor, conf);
            double trunkR = Math.Max(0.05, w * 0.12), trunkH = h * 0.55;
            const int N = 8;
            var lo = new Vec3[N]; var hi = new Vec3[N];
            for (int i = 0; i < N; i++)
            {
                double a = i * 2 * Math.PI / N;
                double dx = Math.Cos(a) * trunkR, dy = Math.Sin(a) * trunkR;
                lo[i] = new Vec3(pos.X + dx, pos.Y + dy, pos.Z);
                hi[i] = new Vec3(pos.X + dx, pos.Y + dy, pos.Z + trunkH);
            }
            var trunkColor = Color.FromArgb(line.A, 110, 80, 55);
            using (var tp = new Pen(trunkColor, 1.4f))
                for (int i = 0; i < N; i++)
                {
                    int j = (i + 1) % N;
                    if (!wire)
                    {
                        using var tb = new SolidBrush(Color.FromArgb(fill.A, 120, 90, 62));
                        g.FillPolygon(tb, new[] { proj.Project(lo[i]).Screen, proj.Project(lo[j]).Screen, proj.Project(hi[j]).Screen, proj.Project(hi[i]).Screen });
                    }
                    g.DrawLine(tp, proj.Project(lo[i]).Screen, proj.Project(hi[i]).Screen);
                }

            // Canopy disc, sized in pixels straight off the orthographic scale.
            double canopyR = w * 0.5;
            var canopyCenter = new Vec3(pos.X, pos.Y, pos.Z + h * 0.72);
            var cc = proj.Project(canopyCenter).Screen;
            float rpx = (float)(canopyR * proj.PixelsPerMetre);
            if (!wire) { using var cb = new SolidBrush(fill); g.FillEllipse(cb, cc.X - rpx, cc.Y - rpx, rpx * 2, rpx * 2); }
            using var cl = new Pen(line, 1.5f);
            g.DrawEllipse(cl, cc.X - rpx, cc.Y - rpx, rpx * 2, rpx * 2);
        }

        // Capsule stand-in for people/animals: a screen-space vertical pill (ellipse) at the object's
        // centre height. Enough fidelity to say "something upright is here" without over-building it.
        void DrawCapsule(Graphics g, OrbitCamera3D.Projector proj, Vec3 pos, double w, double h, Color baseColor, float conf, bool wire)
        {
            var (fill, line) = Shades(baseColor, conf);
            var center = proj.Project(new Vec3(pos.X, pos.Y, pos.Z + h / 2)).Screen;
            float halfW = (float)(w / 2 * proj.PixelsPerMetre);
            float halfH = (float)(h / 2 * proj.PixelsPerMetre);
            var rect = new RectangleF(center.X - halfW, center.Y - halfH, halfW * 2, halfH * 2);
            if (!wire) { using var b = new SolidBrush(fill); g.FillEllipse(b, rect); }
            using var p = new Pen(line, 1.6f);
            g.DrawEllipse(p, rect);
        }

        // Shared face drawing for the box: fill each face translucent (depth-sorted within the object so
        // the near faces sit on top) + outline; wireframe mode draws edges only.
        void DrawFaces(Graphics g, OrbitCamera3D.Projector proj, Vec3[] c, int[][] faces, Color baseColor, float conf, bool wire)
        {
            var (fill, line) = Shades(baseColor, conf);
            using var fillBrush = new SolidBrush(fill);
            using var linePen = new Pen(line, 1.6f);
            var ordered = faces
                .Select(f => (f, Depth: f.Average(i => proj.Project(c[i]).Depth)))
                .OrderByDescending(t => t.Depth);
            foreach (var (f, _) in ordered)
            {
                var pts = f.Select(i => proj.Project(c[i]).Screen).ToArray();
                if (!wire) g.FillPolygon(fillBrush, pts);
                g.DrawPolygon(linePen, pts);
            }
        }
    }
}
