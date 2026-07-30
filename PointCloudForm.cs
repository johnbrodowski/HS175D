using System.Linq;

namespace HS175D
{
    /// <summary>
    /// Orbitable 3D view of the growing vision point cloud (<see cref="PointCloudModel"/>) - the
    /// LiDAR-like semantic cloud the AirSim tab builds from segmentation masks + drone pose. Separate
    /// window from the sparse manual-survey <see cref="Survey3DForm"/>: this one carries thousands of
    /// auto-generated, class-coloured points with density/confidence/class controls, so mixing it into
    /// the survey view would compromise both.
    ///
    /// Reuses Survey3DForm's hand-rolled orthographic orbit camera verbatim (world X=north, Y=east,
    /// Z=altitude-up) - no 3D engine, "dots" is the brief, and orthographic sidesteps near-plane /
    /// divide-by-depth edge cases at this scale.
    /// </summary>
    public partial class PointCloudForm : UserControl
    {
        readonly PointCloudModel _cloud;
        readonly LineCloud3D _lineCloud;

        double _yawDeg = 45, _pitchDeg = 28;
        double _scale = 8;    // pixels per metre (a cloud spans further than a survey, so start wider)
        (double X, double Y, double Z) _target;
        const double CamDistanceM = 400;

        bool _rotating, _panning, _suppressItemCheck;
        Point _dragAnchor;
        double _anchorYaw, _anchorPitch;
        (double X, double Y, double Z) _panAnchorTarget;

        public PointCloudForm(PointCloudModel cloud, LineCloud3D lineCloud)
        {
            _cloud = cloud;
            _lineCloud = lineCloud;
            InitializeComponent();
            Theme.Apply(this);
            canvas.BackColor = Color.White;
            lblStatus.ForeColor = Theme.Muted;
            cmbColorMode.Items.AddRange(new object[] { "By class", "By confidence" });
            cmbColorMode.SelectedIndex = 0;
            cmbColorMode.SelectedIndexChanged += (s, e) => canvas.Invalidate();
            chkLift.Checked = _cloud.EnableElevatedLift;    // reflect the model's actual default, not WinForms' unchecked default
            chkContactOnly.Checked = _cloud.ContactOnly;
            trkDetail.Value = Math.Clamp((int)Math.Round(_cloud.VoxelSizeM * 10), trkDetail.Minimum, trkDetail.Maximum);
            canvas.MouseWheel += canvas_MouseWheel;
        }

        // ---- camera basis from yaw/pitch (orbit, no roll), identical to Survey3DForm ----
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
            var dirFromTarget = (X: cp * cy, Y: cp * sy, Z: sp);
            var pos = (X: _target.X + dirFromTarget.X * CamDistanceM, Y: _target.Y + dirFromTarget.Y * CamDistanceM, Z: _target.Z + dirFromTarget.Z * CamDistanceM);
            var forward = Norm((-dirFromTarget.X, -dirFromTarget.Y, -dirFromTarget.Z));
            var worldUp = (X: 0.0, Y: 0.0, Z: 1.0);
            var right = Norm(Cross(forward, worldUp));
            if (right is { X: 0, Y: 0, Z: 0 }) right = (1, 0, 0);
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

        // ---- point selection: apply the confidence-threshold and class-filter controls ----
        float MinConfidence => trkConfidence.Value / 100f;

        HashSet<string>? AllowedLabels()
        {
            if (clbClasses.Items.Count == 0) return null;   // nothing catalogued yet -> show everything
            var set = new HashSet<string>();
            foreach (var o in clbClasses.CheckedItems) set.Add((string)o);
            return set;
        }

        List<CloudPointView> Filtered(PointCloudModel.Snapshot snap)
        {
            float minC = MinConfidence;
            var allowed = AllowedLabels();
            var outp = new List<CloudPointView>(snap.Points.Count);
            foreach (var p in snap.Points)
            {
                if (p.Confidence < minC) continue;
                if (allowed != null && !allowed.Contains(p.Label)) continue;
                outp.Add(p);
            }
            return outp;
        }

        // Keep the class checklist in sync with whatever classes exist in the cloud. New classes come in
        // checked; a class the user has unchecked stays unchecked. Runtime *items* only (allowed) - no
        // controls are created at runtime.
        void RefreshClassList(PointCloudModel.Snapshot snap)
        {
            var labels = snap.Points.Select(p => p.Label).Distinct().OrderBy(s => s, StringComparer.OrdinalIgnoreCase).ToList();
            var current = clbClasses.Items.Cast<string>().ToList();
            if (labels.SequenceEqual(current)) return;
            var checkedSet = clbClasses.CheckedItems.Cast<string>().ToHashSet();
            _suppressItemCheck = true;
            clbClasses.BeginUpdate();
            clbClasses.Items.Clear();
            foreach (var l in labels)
            {
                bool chk = current.Contains(l) ? checkedSet.Contains(l) : true;   // new class defaults to visible
                clbClasses.Items.Add(l, chk);
            }
            clbClasses.EndUpdate();
            _suppressItemCheck = false;
        }

        Color ColorFor(CloudPointView p, bool byConfidence)
        {
            if (byConfidence)
                return FromHsv(120.0 * Math.Clamp(p.Confidence, 0f, 1f), 0.72f, 0.85f);   // red(low)->green(high)
            return TriangulationMapForm.ColorForLabel(p.Label);
        }

        static Color FromHsv(double hueDeg, double s, double v)
        {
            double c = v * s, x = c * (1 - Math.Abs((hueDeg / 60.0) % 2 - 1)), m = v - c;
            double r, g, b;
            if (hueDeg < 60) { r = c; g = x; b = 0; }
            else if (hueDeg < 120) { r = x; g = c; b = 0; }
            else if (hueDeg < 180) { r = 0; g = c; b = x; }
            else if (hueDeg < 240) { r = 0; g = x; b = c; }
            else if (hueDeg < 300) { r = x; g = 0; b = c; }
            else { r = c; g = 0; b = x; }
            return Color.FromArgb((int)((r + m) * 255), (int)((g + m) * 255), (int)((b + m) * 255));
        }

        // ---- toolbar / control handlers ----
        void btnFit_Click(object? sender, EventArgs e)
        {
            var pts = Filtered(_cloud.GetSnapshot());
            if (pts.Count == 0) { _target = (0, 0, 0); _scale = 8; canvas.Invalidate(); return; }
            double minX = pts.Min(p => p.X), maxX = pts.Max(p => p.X);
            double minY = pts.Min(p => p.Y), maxY = pts.Max(p => p.Y);
            double minZ = pts.Min(p => p.Z), maxZ = pts.Max(p => p.Z);
            _target = ((minX + maxX) / 2, (minY + maxY) / 2, (minZ + maxZ) / 2);
            double span = Math.Max(Math.Max(maxX - minX, maxY - minY), Math.Max(maxZ - minZ, 5));
            _scale = Math.Min(canvas.Width, canvas.Height) * 0.35 / span;
            _yawDeg = 45; _pitchDeg = 28;
            canvas.Invalidate();
        }

        void trkConfidence_Scroll(object? sender, EventArgs e) => canvas.Invalidate();

        // Voxel size IS the merge tolerance (see PointCloudModel's own doc comment) - this was already
        // a live-adjustable field, just never wired to a control. Smaller voxels stop nearby-but-
        // distinct mask samples from one capture (e.g. a leg vs. the body a few tens of cm away) from
        // collapsing into the same handful of merged points, which is why a "dozens of boundary points"
        // mask was only ever showing up as a few points per capture. MergeDistanceM tracks it at the
        // same 1.2x ratio the previous fixed defaults (1.0m / 1.2m) used.
        void trkDetail_Scroll(object? sender, EventArgs e)
        {
            double voxelM = trkDetail.Value / 10.0;
            _cloud.VoxelSizeM = voxelM;
            _cloud.MergeDistanceM = voxelM * 1.2;
            canvas.Invalidate();
        }

        // Snap the existing orbit camera to a canonical orthographic angle instead of a true split
        // multi-pane view - much smaller change, and flipping between them is enough to check that a
        // shape lines up the same way from the front, side, and top.
        void btnViewTop_Click(object? sender, EventArgs e) { _yawDeg = 0; _pitchDeg = 89; canvas.Invalidate(); }
        void btnViewFront_Click(object? sender, EventArgs e) { _yawDeg = 0; _pitchDeg = 0; canvas.Invalidate(); }
        void btnViewSide_Click(object? sender, EventArgs e) { _yawDeg = 90; _pitchDeg = 0; canvas.Invalidate(); }
        void clbClasses_ItemCheck(object? sender, ItemCheckEventArgs e) { if (!_suppressItemCheck) canvas.Invalidate(); }
        void btnClear_Click(object? sender, EventArgs e) { _cloud.Clear(); _lineCloud.Clear(); canvas.Invalidate(); }
        void chkLift_CheckedChanged(object? sender, EventArgs e) => _cloud.EnableElevatedLift = chkLift.Checked;
        void chkContactOnly_CheckedChanged(object? sender, EventArgs e) => _cloud.ContactOnly = chkContactOnly.Checked;

        void btnPrune_Click(object? sender, EventArgs e)
        {
            // Drop points that never earned trust (below the current confidence slider) and haven't been
            // re-seen in a while - clears one-off phantom crossings without touching solid geometry.
            int removed = _cloud.Prune(Math.Max(MinConfidence, 0.2f), TimeSpan.FromSeconds(10));
            lblStatus.Text = $"Pruned {removed} weak point(s)";
            canvas.Invalidate();
        }

        void btnExport_Click(object? sender, EventArgs e)
        {
            var snap = _cloud.GetSnapshot();
            if (snap.Points.Count == 0) { lblStatus.Text = "Nothing to export yet"; return; }
            using var dlg = new SaveFileDialog
            {
                Filter = "Point cloud (*.ply)|*.ply|Google Earth (*.kml)|*.kml|Google Earth zipped (*.kmz)|*.kmz",
                FileName = $"cloud_{DateTime.Now:yyyyMMdd_HHmm}.ply"
            };
            if (dlg.ShowDialog(this) != DialogResult.OK) return;
            bool geo = !dlg.FileName.EndsWith(".ply", StringComparison.OrdinalIgnoreCase);
            if (geo && !snap.HasGps) { lblStatus.Text = "KML needs a GPS fix - export PLY instead"; return; }
            try { PointCloudExporter.Export(dlg.FileName, _cloud, snap); lblStatus.Text = $"Exported {snap.Points.Count} points"; }
            catch (Exception ex) { lblStatus.Text = "Export failed: " + ex.Message; }
        }
        void redrawTimer_Tick(object? sender, EventArgs e) { RefreshClassList(_cloud.GetSnapshot()); canvas.Invalidate(); }

        void canvas_MouseWheel(object? sender, MouseEventArgs e)
        {
            _scale = Math.Clamp(_scale * (e.Delta > 0 ? 1.15 : 1 / 1.15), 0.2, 500);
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
                _target = (
                    _panAnchorTarget.X - dx * cam.Right.X + dy * cam.Up.X,
                    _panAnchorTarget.Y - dx * cam.Right.Y + dy * cam.Up.Y,
                    _panAnchorTarget.Z - dx * cam.Right.Z + dy * cam.Up.Z);
                canvas.Invalidate();
            }
        }

        void canvas_MouseUp(object? sender, MouseEventArgs e) { _rotating = false; _panning = false; }

        void canvas_Paint(object? sender, PaintEventArgs e)
        {
            var g = e.Graphics;
            g.SmoothingMode = System.Drawing.Drawing2D.SmoothingMode.AntiAlias;
            var snap = _cloud.GetSnapshot();
            var pts = Filtered(snap);
            var cam = BuildCamera();
            bool byConf = cmbColorMode.SelectedIndex == 1;

            // ground ref + axis gizmo (same cue as Survey3DForm so orbiting stays legible)
            DrawGroundAndAxes(g, cam);

            // Lifted line-graph wireframe (LineCloud3D) - ground-cast edges from the AirSim tab's
            // Lines overlay, accumulated across the flight the same way the point cloud accumulates
            // points. Drawn under the points/path so denser point clusters still read on top.
            using (var linePen = new Pen(Color.FromArgb(200, 255, 165, 0), 1.5f))
            {
                foreach (var (a, b) in _lineCloud.GetSnapshot())
                {
                    var (sa, _) = Project(cam, (a.X, a.Y, a.Z));
                    var (sb, _) = Project(cam, (b.X, b.Y, b.Z));
                    g.DrawLine(linePen, sa, sb);
                }
            }

            // drone path, faint
            if (snap.DronePath.Count > 1)
            {
                using var pathPen = new Pen(Color.FromArgb(90, 120, 160, 210), 1.5f);
                PointF? prev = null;
                foreach (var d in snap.DronePath)
                {
                    var (s, _) = Project(cam, d);
                    if (prev is { } pv) g.DrawLine(pathPen, pv, s);
                    prev = s;
                }
            }

            // points, far-first so nearer ones paint on top
            foreach (var (p, screen) in pts
                .Select(p => (p, proj: Project(cam, (p.X, p.Y, p.Z))))
                .OrderByDescending(t => t.proj.Depth)
                .Select(t => (t.p, t.proj.Screen)))
            {
                if (screen.X < -20 || screen.Y < -20 || screen.X > canvas.Width + 20 || screen.Y > canvas.Height + 20) continue;
                // Bigger than the original 2.4/3.2 - at the default whole-scene zoom (which has to fit
                // in everything including any far outliers), a real, locally-dense cluster a few metres
                // across was shrinking to a handful of barely-touching pixels and reading as sparse even
                // when the underlying data (checked via the exported .ply) was a genuine filled patch.
                float r = p.Elevated ? 6.0f : 4.5f;
                using var b = new SolidBrush(ColorFor(p, byConf));
                g.FillEllipse(b, screen.X - r, screen.Y - r, r * 2, r * 2);
            }

            int lineCount = _lineCloud.Count;
            string lineSuffix = lineCount > 0 ? $"   +{lineCount} lifted line(s)" : "";
            lblStatus.Text = (snap.HasGps
                ? $"{pts.Count} shown / {snap.Points.Count} total   (drag=rotate, right-drag=pan, wheel=zoom)"
                : $"{pts.Count} shown / {snap.Points.Count} total   (no GPS fix yet - export disabled)") + lineSuffix;
        }

        // Metres between grid lines, snapped to a 1-2-5 sequence so cells stay ~55 px wide at any zoom.
        static double GridSpacingForScale(double scale)
        {
            double target = 55.0 / Math.Max(scale, 0.01);
            foreach (var s in new[] { 0.5, 1, 2, 5, 10, 20, 50, 100, 200, 500, 1000 }) if (s >= target) return s;
            return 2000;
        }

        void DrawGroundAndAxes(Graphics g, Camera cam)
        {
            // A real ground grid at z=0 (not just a ring) so the horizontal plane reads clearly and you
            // can gauge scale/orientation while orbiting. The centre lines through the target are brighter.
            double spacing = GridSpacingForScale(_scale);
            const int half = 8;
            double ext = half * spacing;
            double gx0 = Math.Round(_target.X / spacing) * spacing;
            double gy0 = Math.Round(_target.Y / spacing) * spacing;
            using var gridPen = new Pen(Color.FromArgb(40, 150, 170, 190), 1f);
            using var midPen = new Pen(Color.FromArgb(95, 150, 170, 190), 1.3f);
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
            using (var f = new Font("Segoe UI", 7.5f))
            using (var lb = new SolidBrush(Color.FromArgb(120, 190, 200, 210)))
            {
                var (lp, _) = Project(cam, (gx0 + spacing, gy0, 0));
                g.DrawString($"{spacing:0.#} m", f, lb, lp);
            }
            var (o, _) = Project(cam, (_target.X, _target.Y, _target.Z));
            void Axis((double X, double Y, double Z) w, Color c, string label)
            {
                var (s, _) = Project(cam, (_target.X + w.X, _target.Y + w.Y, _target.Z + w.Z));
                using var pen = new Pen(c, 2f);
                g.DrawLine(pen, o, s);
                using var br = new SolidBrush(c);
                using var f = new Font("Segoe UI", 8f);
                g.DrawString(label, f, br, s);
            }
            double al = 6 / Math.Max(_scale, 0.01) * 8;
            Axis((al, 0, 0), Color.FromArgb(200, 200, 60, 60), "N");
            Axis((0, al, 0), Color.FromArgb(200, 60, 160, 60), "E");
            Axis((0, 0, al), Color.FromArgb(200, 60, 60, 200), "Up");
        }
    }
}
