namespace HS175D
{
    /// <summary>
    /// Rotatable 3D view of the manual survey points (ObjectTriangulation.cs) - separate window from
    /// the flat 2D map, since "flat plan + altitude labels" and "orbit around a point cloud" are
    /// different enough jobs that combining them into one view would compromise both.
    ///
    /// Hand-rolled orthographic orbit camera (no 3D engine/library): world is X=north, Y=east,
    /// Z=up (survey altitude, already stored "up positive"). Orthographic rather than perspective on
    /// purpose - no near-plane clipping or divide-by-depth edge cases to get wrong, "we can still use
    /// dots" was the explicit brief, and at this scale (a few dozen metres) perspective foreshortening
    /// wouldn't add much readability anyway. Camera "distance" only exists to give the depth-sort
    /// (draw far points first) something to measure from - it does NOT affect rendered size, because
    /// orthographic projection doesn't scale with distance; zoom is instead a direct pixels-per-metre
    /// factor (Scale), same mental model as the 2D map's wheel-zoom.
    /// </summary>
    public partial class Survey3DForm : UserControl
    {
        readonly TriangulationStore _store;

        double _yawDeg = 45, _pitchDeg = 28;
        double _scale = 20;   // pixels per metre
        (double X, double Y, double Z) _target;
        const double CamDistanceM = 200;   // arbitrary - only feeds the depth sort, not the projection

        bool _rotating, _panning;
        Point _dragAnchor;
        double _anchorYaw, _anchorPitch;
        (double X, double Y, double Z) _panAnchorTarget;

        public Survey3DForm(TriangulationStore store)
        {
            _store = store;
            InitializeComponent();
            Theme.Apply(this);
            canvas.BackColor = Color.White;
            lblStatus.ForeColor = Theme.Muted;
            canvas.MouseWheel += canvas_MouseWheel;
        }

        // ---- camera basis from yaw/pitch (orbit, no roll - "up" stays vertical on screen) ----
        static (double X, double Y, double Z) Norm((double X, double Y, double Z) v)
        {
            double len = Math.Sqrt(v.X * v.X + v.Y * v.Y + v.Z * v.Z);
            return len < 1e-9 ? v : (v.X / len, v.Y / len, v.Z / len);
        }
        static (double X, double Y, double Z) Cross((double X, double Y, double Z) a, (double X, double Y, double Z) b) =>
            (a.Y * b.Z - a.Z * b.Y, a.Z * b.X - a.X * b.Z, a.X * b.Y - a.Y * b.X);
        static double Dot((double X, double Y, double Z) a, (double X, double Y, double Z) b) => a.X * b.X + a.Y * b.Y + a.Z * b.Z;
        static (double X, double Y, double Z) Sub((double X, double Y, double Z) a, (double X, double Y, double Z) b) => (a.X - b.X, a.Y - b.Y, a.Z - b.Z);

        readonly record struct Camera((double X, double Y, double Z) Pos, (double X, double Y, double Z) Right,
            (double X, double Y, double Z) Up, (double X, double Y, double Z) Forward);

        Camera BuildCamera()
        {
            double yawRad = _yawDeg * Math.PI / 180, pitchRad = Math.Clamp(_pitchDeg, -89.0, 89.0) * Math.PI / 180;
            double cy = Math.Cos(yawRad), sy = Math.Sin(yawRad), cp = Math.Cos(pitchRad), sp = Math.Sin(pitchRad);
            var dirFromTarget = (X: cp * cy, Y: cp * sy, Z: sp);   // unit vector: target -> camera
            var pos = (X: _target.X + dirFromTarget.X * CamDistanceM, Y: _target.Y + dirFromTarget.Y * CamDistanceM, Z: _target.Z + dirFromTarget.Z * CamDistanceM);
            var forward = Norm((-dirFromTarget.X, -dirFromTarget.Y, -dirFromTarget.Z));
            var worldUp = (X: 0.0, Y: 0.0, Z: 1.0);
            var right = Norm(Cross(forward, worldUp));
            if (right is { X: 0, Y: 0, Z: 0 }) right = (1, 0, 0);   // looking straight up/down - arbitrary fallback right
            var up = Cross(right, forward);
            return new Camera(pos, right, up, forward);
        }

        (PointF Screen, double Depth) Project(Camera cam, (double X, double Y, double Z) world)
        {
            var rel = Sub(world, cam.Pos);
            double sx = Dot(rel, cam.Right), sy = Dot(rel, cam.Up), depth = Dot(rel, cam.Forward);
            var screen = new PointF((float)(canvas.Width / 2.0 + sx * _scale), (float)(canvas.Height / 2.0 - sy * _scale));
            return (screen, depth);
        }

        // Every raw survey capture with a fixed point (bottom-cam direct captures), tagged with its
        // group so lines/labels can group them - same underlying data feature #1 added to the 2D map.
        List<((double X, double Y, double Z) P, SurveyGroup Group, int Index)> CollectPoints(TriangulationStore.Snapshot snap)
        {
            var pts = new List<((double X, double Y, double Z) P, SurveyGroup Group, int Index)>();
            foreach (var g in snap.Groups)
            {
                int i = 0;
                foreach (var c in g.Captures)
                    if (c.PointX.HasValue) pts.Add(((c.PointX!.Value, c.PointY!.Value, c.AltitudeM), g, ++i));
            }
            return pts;
        }

        void btnFit_Click(object? sender, EventArgs e)
        {
            var pts = CollectPoints(_store.GetSnapshot());
            if (pts.Count == 0) { _target = (0, 0, 0); _scale = 20; canvas.Invalidate(); return; }
            double minX = pts.Min(p => p.P.X), maxX = pts.Max(p => p.P.X);
            double minY = pts.Min(p => p.P.Y), maxY = pts.Max(p => p.P.Y);
            double minZ = pts.Min(p => p.P.Z), maxZ = pts.Max(p => p.P.Z);
            _target = ((minX + maxX) / 2, (minY + maxY) / 2, (minZ + maxZ) / 2);
            double span = Math.Max(Math.Max(maxX - minX, maxY - minY), Math.Max(maxZ - minZ, 5));
            _scale = Math.Min(canvas.Width, canvas.Height) * 0.35 / span;
            _yawDeg = 45; _pitchDeg = 28;
            canvas.Invalidate();
        }

        void redrawTimer_Tick(object? sender, EventArgs e) => canvas.Invalidate();

        void canvas_MouseWheel(object? sender, MouseEventArgs e)
        {
            _scale = Math.Clamp(_scale * (e.Delta > 0 ? 1.15 : 1 / 1.15), 0.5, 500);
            canvas.Invalidate();
        }

        void canvas_MouseDown(object? sender, MouseEventArgs e)
        {
            _dragAnchor = e.Location;
            if (e.Button == MouseButtons.Left) { _rotating = true; _anchorYaw = _yawDeg; _anchorPitch = _pitchDeg; }
            else if (e.Button == MouseButtons.Right) { _panning = true; _panAnchorTarget = _target; }
        }

        void canvas_MouseMove(object? sender, MouseEventArgs e)
        {
            if (_rotating)
            {
                _yawDeg = _anchorYaw + (e.X - _dragAnchor.X) * 0.4;
                _pitchDeg = Math.Clamp(_anchorPitch - (e.Y - _dragAnchor.Y) * 0.4, -89.0, 89.0);
                canvas.Invalidate();
            }
            else if (_panning)
            {
                var cam = BuildCamera();
                double dx = (e.X - _dragAnchor.X) / _scale, dy = (e.Y - _dragAnchor.Y) / _scale;
                // Drag the target opposite the cursor movement along the camera's own right/up plane -
                // "grab and drag the scene" feel, matching the 2D map's pan.
                _target = (
                    _panAnchorTarget.X - dx * cam.Right.X + dy * cam.Up.X,
                    _panAnchorTarget.Y - dx * cam.Right.Y + dy * cam.Up.Y,
                    _panAnchorTarget.Z - dx * cam.Right.Z + dy * cam.Up.Z);
                canvas.Invalidate();
            }
        }

        void canvas_MouseUp(object? sender, MouseEventArgs e)
        {
            _rotating = false; _panning = false;
        }

        void canvas_Paint(object? sender, PaintEventArgs e)
        {
            var g = e.Graphics;
            g.SmoothingMode = System.Drawing.Drawing2D.SmoothingMode.AntiAlias;
            var snap = _store.GetSnapshot();
            var pts = CollectPoints(snap);
            var cam = BuildCamera();

            using var font = new Font("Segoe UI", 8f);
            using var textBrush = new SolidBrush(Color.Black);

            // Ground grid at z=0 plus an axis gizmo, so rotating doesn't disorient - without SOME floor
            // cue an orbiting point cloud is very hard to read. Spacing snaps to a 1-2-5 sequence so cells
            // stay ~55 px at any zoom; the centre lines through the target are brighter.
            {
                double gridTarget = 55.0 / Math.Max(_scale, 0.01);
                double spacing = 2000;
                foreach (var s in new[] { 0.5, 1.0, 2, 5, 10, 20, 50, 100, 200, 500, 1000 }) if (s >= gridTarget) { spacing = s; break; }
                const int half = 8; double ext = half * spacing;
                double gx0 = Math.Round(_target.X / spacing) * spacing, gy0 = Math.Round(_target.Y / spacing) * spacing;
                using var gridPen = new Pen(Color.FromArgb(50, 200, 200, 200), 1f);
                using var midPen = new Pen(Color.FromArgb(110, 200, 200, 200), 1.3f);
                for (int i = -half; i <= half; i++)
                {
                    var pen = i == 0 ? midPen : gridPen;
                    double gx = gx0 + i * spacing, gy = gy0 + i * spacing;
                    var (a1, _) = Project(cam, (gx, gy0 - ext, 0));
                    var (a2, _) = Project(cam, (gx, gy0 + ext, 0));
                    g.DrawLine(pen, a1, a2);
                    var (b1, _) = Project(cam, (gx0 - ext, gy, 0));
                    var (b2, _) = Project(cam, (gx0 + ext, gy, 0));
                    g.DrawLine(pen, b1, b2);
                }
            }
            DrawAxis(g, cam, _target, (1, 0, 0), Color.Firebrick, "N");
            DrawAxis(g, cam, _target, (0, 1, 0), Color.ForestGreen, "E");
            DrawAxis(g, cam, _target, (0, 0, 1), Color.RoyalBlue, "Up");

            // Points, depth-sorted so nearer ones draw on top of farther ones where they overlap.
            var projected = pts.Select(p => (p.Group, p.Index, Proj: Project(cam, p.P))).OrderByDescending(p => p.Proj.Depth).ToList();
            var byGroup = pts.GroupBy(p => p.Group);
            foreach (var grp in byGroup)
            {
                var groupPts = projected.Where(p => p.Group == grp.Key).OrderBy(p => p.Index).Select(p => p.Proj.Screen).ToArray();
                if (groupPts.Length > 1)
                {
                    using var linePen = new Pen(Color.FromArgb(180, Color.Black), 1.3f);
                    g.DrawLines(linePen, groupPts);
                }
            }
            foreach (var p in projected)
            {
                g.FillEllipse(Brushes.White, p.Proj.Screen.X - 5, p.Proj.Screen.Y - 5, 10, 10);
                g.DrawEllipse(Pens.Black, p.Proj.Screen.X - 5, p.Proj.Screen.Y - 5, 10, 10);
                g.DrawString(p.Index.ToString(), font, textBrush, p.Proj.Screen.X - 3, p.Proj.Screen.Y - 6);
            }
            foreach (var grp in byGroup)
            {
                if (grp.Key.Estimate is not { } est) continue;
                var (scr, _) = Project(cam, (est.X, est.Y, grp.Key.AverageAltitudeM));
                using var brush = new SolidBrush(Color.Orange);
                PointF[] diamond = { new(scr.X, scr.Y - 8), new(scr.X + 8, scr.Y), new(scr.X, scr.Y + 8), new(scr.X - 8, scr.Y) };
                g.FillPolygon(brush, diamond);
                g.DrawPolygon(Pens.Black, diamond);
                g.DrawString($"#{grp.Key.Number} {grp.Key.Name}", font, textBrush, scr.X + 10, scr.Y - 6);
            }

            // Connections between groups, in 3D.
            var byNumber = snap.Groups.ToDictionary(gg => gg.Number);
            using (var connPen = new Pen(Color.DarkOrange, 2.2f))
                foreach (var (a, b) in snap.Connections)
                {
                    if (!byNumber.TryGetValue(a, out var ga) || !byNumber.TryGetValue(b, out var gb)) continue;
                    if (ga.Estimate is not { } ea || gb.Estimate is not { } eb) continue;
                    var (sa, _) = Project(cam, (ea.X, ea.Y, ga.AverageAltitudeM));
                    var (sb, _) = Project(cam, (eb.X, eb.Y, gb.AverageAltitudeM));
                    g.DrawLine(connPen, sa, sb);
                }

            lblStatus.Text = $"Left-drag = rotate, right-drag = pan, scroll = zoom   ·   {snap.Groups.Count} survey groups, {pts.Count} raw points";
        }

        void DrawAxis(Graphics g, Camera cam, (double X, double Y, double Z) origin, (double X, double Y, double Z) dir, Color color, string label)
        {
            double len = Math.Max(2.0, Math.Min(canvas.Width, canvas.Height) / (2.0 * _scale) * 0.15);
            var (p0, _) = Project(cam, origin);
            var (p1, _) = Project(cam, (origin.X + dir.X * len, origin.Y + dir.Y * len, origin.Z + dir.Z * len));
            using var pen = new Pen(color, 2f);
            g.DrawLine(pen, p0, p1);
            using var brush = new SolidBrush(color);
            g.DrawString(label, new Font("Segoe UI", 8f, FontStyle.Bold), brush, p1.X + 3, p1.Y - 6);
        }
    }
}
