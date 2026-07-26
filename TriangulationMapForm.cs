using System.Drawing.Drawing2D;

namespace HS175D
{
    /// <summary>
    /// Plain top-down bearing-triangulation map for AirSimPanel's YOLO detections and manual survey
    /// captures (see ObjectTriangulation.cs for the underlying math/state). Deliberately NOT an
    /// overlay on the video - a separate flat plot, north-up, using AirSim's own world X/Y (which
    /// already matches a compass frame: X=north, Y=east, and vehicle YawDeg IS a bearing in it).
    ///
    /// Non-modal - stays open and redraws on a timer while AirSimPanel keeps flying/feeding it.
    /// </summary>
    public partial class TriangulationMapForm : UserControl
    {
        readonly TriangulationStore _store;
        bool _connectMode;
        int? _pendingGroupNumber;

        // Null = auto-fit-to-content (the original, always-follow behaviour). Set the moment the
        // operator zooms or pans, and from then on the view stays exactly where they left it instead
        // of jumping around as new data arrives - same expectation as any map app. "Fit" clears it.
        Transform? _manualView;
        (double X, double Y)? _panAnchorWorld;
        Point _panAnchorScreen;

        public TriangulationMapForm(TriangulationStore store)
        {
            _store = store;
            InitializeComponent();
            Theme.Apply(this);
            canvas.BackColor = Color.White;   // "all white" per spec - overrides the dark theme just for the plot
            lstFilter.BackColor = Color.White; lstFilter.ForeColor = Color.Black;   // owner-drawn rows assume a light background
            lblStatus.ForeColor = Theme.Muted;
            canvas.MouseWheel += canvas_MouseWheel;
        }

        // Grows the filter list as new object classes show up (default-checked = visible); never
        // removes an entry, so unchecking one to hide it during a session sticks even if that class
        // stops being detected for a while.
        void SyncFilterList(TriangulationStore.Snapshot snap)
        {
            foreach (var label in snap.Tracks.Select(t => t.Label).Distinct())
            {
                if (lstFilter.Items.Contains(label)) continue;
                int idx = lstFilter.Items.Add(label);
                lstFilter.SetItemChecked(idx, true);
            }
        }

        void lstFilter_DrawItem(object? sender, DrawItemEventArgs e)
        {
            if (e.Index < 0) return;
            e.DrawBackground();
            string label = lstFilter.Items[e.Index]?.ToString() ?? "";
            var state = lstFilter.GetItemChecked(e.Index)
                ? System.Windows.Forms.VisualStyles.CheckBoxState.CheckedNormal
                : System.Windows.Forms.VisualStyles.CheckBoxState.UncheckedNormal;
            CheckBoxRenderer.DrawCheckBox(e.Graphics, new Point(e.Bounds.Left + 2, e.Bounds.Top + 3), state);
            var (color, shape) = StyleFor(label);
            var swatch = new RectangleF(e.Bounds.Left + 22, e.Bounds.Top + 4, 13, 13);
            DrawMarker(e.Graphics, new PointF(swatch.X + swatch.Width / 2, swatch.Y + swatch.Height / 2), color, shape, 13f);
            TextRenderer.DrawText(e.Graphics, label, e.Font ?? lstFilter.Font,
                new Point(e.Bounds.Left + 42, e.Bounds.Top + 2), Color.Black);
            e.DrawFocusRectangle();
        }

        void btnConnectMode_Click(object? sender, EventArgs e)
        {
            _connectMode = !_connectMode;
            _pendingGroupNumber = null;
            btnConnectMode.Text = _connectMode ? "\U0001F517 Connect: ON" : "\U0001F517 Connect: OFF";
            btnConnectMode.BackColor = _connectMode ? Theme.AccentDim : Theme.Bg2;
            canvas.Invalidate();
        }

        void btnClear_Click(object? sender, EventArgs e)
        {
            _store.Clear();
            _pendingGroupNumber = null;
            canvas.Invalidate();
        }

        void btnExport_Click(object? sender, EventArgs e)
        {
            if (!_store.HasGpsFix)
            {
                MessageBox.Show(this, "No GPS telemetry received yet - connect to AirSim and fly briefly before exporting.", "Export", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                return;
            }
            using var dlg = new SaveFileDialog
            {
                Filter = "KML file (*.kml)|*.kml|KMZ file (*.kmz)|*.kmz",
                FileName = $"HS175D_Map_{DateTime.Now:yyyyMMdd_HHmmss}.kml",
                AddExtension = true,
            };
            if (dlg.ShowDialog(this) != DialogResult.OK) return;
            try
            {
                KmlExporter.Export(dlg.FileName, _store, _store.GetSnapshot());
                lblStatus.Text = $"Exported {Path.GetFileName(dlg.FileName)}";
            }
            catch (Exception ex)
            {
                MessageBox.Show(this, $"Export failed: {ex.Message}", "Export", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
        }

        void redrawTimer_Tick(object? sender, EventArgs e) => canvas.Invalidate();

        // ---- world <-> screen transform ----
        // North-up plan: world +X (north) maps to screen "up", world +Y (east) maps to screen
        // "right" - the same NED frame telemetry already reports, just drawn the way a map reads.
        readonly record struct Transform(double Scale, double CenterWorldX, double CenterWorldY, double CenterScreenX, double CenterScreenY)
        {
            public PointF ToScreen(double wx, double wy) =>
                new((float)(CenterScreenX + (wy - CenterWorldY) * Scale),
                    (float)(CenterScreenY - (wx - CenterWorldX) * Scale));

            // Inverse of ToScreen - the world point currently under a given screen pixel. Used by wheel
            // zoom (what's under the cursor right now) and pan (what world point should stay under the
            // cursor as it drags).
            public (double X, double Y) ToWorld(double sx, double sy) =>
                (CenterWorldX - (sy - CenterScreenY) / Scale, CenterWorldY + (sx - CenterScreenX) / Scale);
        }

        const double MinSpanM = 20.0;   // floor so a near-empty map doesn't zoom in absurdly
        const double MinZoomScale = 0.3, MaxZoomScale = 800.0;   // px/metre clamp for manual zoom

        // Auto-fit view unless the operator has zoomed/panned (_manualView), in which case that's
        // authoritative and content is free to drift off-screen - exactly like every other map app.
        Transform GetActiveTransform(TriangulationStore.Snapshot snap)
        {
            var auto = BuildTransform(snap, canvas.Size);
            if (_manualView is not { } mv) return auto;
            return mv with { CenterScreenX = canvas.Width / 2.0, CenterScreenY = canvas.Height / 2.0 };
        }

        static Transform BuildTransform(TriangulationStore.Snapshot snap, Size canvasSize)
        {
            double minX = double.MaxValue, maxX = double.MinValue, minY = double.MaxValue, maxY = double.MinValue;
            void Consider(double x, double y) { minX = Math.Min(minX, x); maxX = Math.Max(maxX, x); minY = Math.Min(minY, y); maxY = Math.Max(maxY, y); }

            Consider(snap.Drone.X, snap.Drone.Y);
            foreach (var p in snap.DronePath) Consider(p.X, p.Y);
            foreach (var t in snap.Tracks)
            {
                foreach (var r in t.Rays) Consider(r.OriginX, r.OriginY);
                if (t.Estimate is { } est) Consider(est.X, est.Y);
            }
            foreach (var g in snap.Groups)
            {
                foreach (var c in g.Captures)
                {
                    if (c.Ray is { } r) Consider(r.OriginX, r.OriginY);
                    else if (c.PointX.HasValue) Consider(c.PointX.Value, c.PointY!.Value);
                }
                if (g.Estimate is { } est) Consider(est.X, est.Y);
            }

            if (minX > maxX) { minX = -MinSpanM / 2; maxX = MinSpanM / 2; minY = -MinSpanM / 2; maxY = MinSpanM / 2; }

            double spanX = Math.Max(maxX - minX, MinSpanM);
            double spanY = Math.Max(maxY - minY, MinSpanM);
            double cx = (minX + maxX) / 2, cy = (minY + maxY) / 2;

            int w = Math.Max(canvasSize.Width, 1), h = Math.Max(canvasSize.Height, 1);
            double scale = Math.Min(w / spanY, h / spanX) * 0.8;   // 0.8 = padding margin

            return new Transform(scale, cx, cy, w / 2.0, h / 2.0);
        }

        // Bounded-length line draw: extending a world-space ray by a fixed metre count breaks down
        // as soon as the current view is zoomed in tighter than that (line stops short of the edge)
        // or zoomed out further (huge, GDI+-hostile pixel coordinates). Working in screen space and
        // capping at a few canvas-diagonals fixes both - always reaches the edge, never overflows.
        static void DrawRay(Graphics g, Pen pen, Transform tf, Ray2D ray, Size canvasSize)
        {
            var origin = tf.ToScreen(ray.OriginX, ray.OriginY);
            var (dx, dy) = ray.Direction();
            double sdx = dy * tf.Scale, sdy = -dx * tf.Scale;
            double len = Math.Sqrt(sdx * sdx + sdy * sdy);
            if (len < 1e-6) return;
            double maxPixels = Math.Sqrt((double)canvasSize.Width * canvasSize.Width + (double)canvasSize.Height * canvasSize.Height) * 2.5;
            var end = new PointF((float)(origin.X + sdx / len * maxPixels), (float)(origin.Y + sdy / len * maxPixels));
            g.DrawLine(pen, origin, end);
        }

        enum MarkerShape { Circle, Square, Diamond }

        // Person/vehicle keep an intuitive shape hint; every OTHER label still gets its own shape by
        // cycling through the remaining ones off the same hash used for color, so two arbitrary
        // classes (say "dog" and "kite") don't both end up as look-alike diamonds.
        static (Color Color, MarkerShape Shape) StyleFor(string label)
        {
            string l = label.ToLowerInvariant();
            MarkerShape shape = l switch
            {
                "person" => MarkerShape.Circle,
                "car" or "truck" or "bus" or "motorcycle" or "bicycle" or "train" => MarkerShape.Square,
                _ => (MarkerShape)(Math.Abs(LabelHash(label)) % 3),
            };
            return (ColorForLabel(label), shape);
        }

        static int LabelHash(string label)
        {
            int hash = 17;
            foreach (char ch in label) hash = hash * 31 + ch;
            return hash;
        }

        // Deterministic per-label hue, so the same class always gets the same color across a session
        // (and across restarts) and every distinct label seen is visually unique rather than lumped
        // into a handful of buckets. Marker = fairly saturated; the matching sighting LINE for that
        // same label (LineColorForLabel) is a paler, lower-saturation shade of the identical hue -
        // "a couple shades off" - so a class's lines and its marker read as obviously related.
        // internal, not private - KmlExporter reuses this so exported placemark icons match the map's
        // own colors instead of maintaining a second copy of the same hash.
        internal static Color ColorForLabel(string label) => FromHsv(Math.Abs(LabelHash(label)) % 360, 0.62f, 0.82f);
        static Color LineColorForLabel(string label) => FromHsv(Math.Abs(LabelHash(label)) % 360, 0.30f, 0.75f);

        static Color FromHsv(int hueDeg, float sat, float val)
        {
            float h = (hueDeg % 360) / 60f;
            float c = val * sat, x = c * (1f - MathF.Abs(h % 2f - 1f)), m = val - c;
            (float r, float gg, float b) = (int)h switch
            {
                0 => (c, x, 0f), 1 => (x, c, 0f), 2 => (0f, c, x),
                3 => (0f, x, c), 4 => (x, 0f, c), _ => (c, 0f, x),
            };
            return Color.FromArgb((int)((r + m) * 255), (int)((gg + m) * 255), (int)((b + m) * 255));
        }

        static void DrawMarker(Graphics g, PointF p, Color color, MarkerShape shape, float size)
        {
            using var brush = new SolidBrush(color);
            using var pen = new Pen(Color.Black, 1f);
            var rect = new RectangleF(p.X - size / 2, p.Y - size / 2, size, size);
            switch (shape)
            {
                case MarkerShape.Circle:
                    g.FillEllipse(brush, rect); g.DrawEllipse(pen, rect);
                    break;
                case MarkerShape.Square:
                    g.FillRectangle(brush, rect); g.DrawRectangle(pen, rect.X, rect.Y, rect.Width, rect.Height);
                    break;
                case MarkerShape.Diamond:
                    PointF[] pts = { new(p.X, p.Y - size / 2), new(p.X + size / 2, p.Y), new(p.X, p.Y + size / 2), new(p.X - size / 2, p.Y) };
                    g.FillPolygon(brush, pts); g.DrawPolygon(pen, pts);
                    break;
            }
        }

        static readonly Color DroneColor = Color.RoyalBlue;
        static readonly Color SurveyColor = Color.Black;
        static readonly Color ConnectionColor = Color.DarkOrange;

        void canvas_Paint(object? sender, PaintEventArgs e)
        {
            var g = e.Graphics;
            g.SmoothingMode = SmoothingMode.AntiAlias;
            g.TextRenderingHint = System.Drawing.Text.TextRenderingHint.ClearTypeGridFit;

            var snap = _store.GetSnapshot();
            SyncFilterList(snap);
            var tf = GetActiveTransform(snap);

            using var font = new Font("Segoe UI", 8.5f);
            using var textBrush = new SolidBrush(Color.Black);
            var visibleLabels = new HashSet<string>(lstFilter.CheckedItems.Cast<string>());

            // Sighting lines - drawn first so markers/drone sit on top of them. Each class's lines
            // use a paler shade of that class's own marker color (see LineColorForLabel), so a
            // glance tells you which lines belong to which kind of object instead of one
            // undifferentiated tangle.
            foreach (var t in snap.Tracks)
            {
                if (!visibleLabels.Contains(t.Label)) continue;
                using var linePen = new Pen(LineColorForLabel(t.Label), 1.3f);
                foreach (var r in t.Rays) DrawRay(g, linePen, tf, r, canvas.Size);
            }
            using (var surveyLinePen = new Pen(Color.FromArgb(140, Color.Gray), 1.2f) { DashStyle = DashStyle.Dot })
                foreach (var grp in snap.Groups)
                    foreach (var c in grp.Captures)
                        if (c.Ray is { } ray) DrawRay(g, surveyLinePen, tf, ray, canvas.Size);

            // Confirmed auto-detection markers.
            foreach (var t in snap.Tracks)
            {
                if (!visibleLabels.Contains(t.Label) || t.Estimate is not { } est) continue;
                var (color, shape) = StyleFor(t.Label);
                var p = tf.ToScreen(est.X, est.Y);
                DrawMarker(g, p, color, shape, 14f);
                g.DrawString(t.Label, font, textBrush, p.X + 9, p.Y - 8);
            }

            // Survey points + labels.
            var byNumber = new Dictionary<int, SurveyGroup>();
            foreach (var grp in snap.Groups)
            {
                byNumber[grp.Number] = grp;

                // Individual raw captures (bottom-cam direct points only - each IS an exact ground
                // fix, unlike a lone bearing ray which has no point of its own yet). Drawn as small
                // numbered dots and connected in capture order, so shooting several points around a
                // curve (e.g. a rounded pool corner) actually shows the curve traced out, instead of
                // collapsing straight to one averaged blob.
                var rawPts = grp.Captures.Where(c => c.PointX.HasValue)
                    .Select(c => tf.ToScreen(c.PointX!.Value, c.PointY!.Value)).ToList();
                if (rawPts.Count > 1)
                {
                    using var curvePen = new Pen(Color.FromArgb(200, SurveyColor), 1.3f);
                    g.DrawLines(curvePen, rawPts.ToArray());
                }
                for (int i = 0; i < rawPts.Count; i++)
                {
                    DrawMarker(g, rawPts[i], Color.White, MarkerShape.Circle, 9f);
                    g.DrawString((i + 1).ToString(), font, textBrush, rawPts[i].X - 3, rawPts[i].Y - 7);
                }

                if (grp.Estimate is not { } est) continue;
                var p = tf.ToScreen(est.X, est.Y);
                bool pending = _pendingGroupNumber == grp.Number;
                DrawMarker(g, p, pending ? Color.Yellow : SurveyColor, MarkerShape.Diamond, pending ? 18f : 13f);
                string label = $"#{grp.Number} {grp.Name} · {grp.AverageAltitudeM:F1}m (avg of {grp.Captures.Count})";
                g.DrawString(label, font, textBrush, p.X + 9, p.Y + 4);
            }

            // Connections between survey points, labeled with true 3D distance (accounts for altitude).
            using (var connPen = new Pen(ConnectionColor, 2.2f))
                foreach (var (a, b) in snap.Connections)
                {
                    if (!byNumber.TryGetValue(a, out var ga) || !byNumber.TryGetValue(b, out var gb)) continue;
                    if (ga.Estimate is not { } ea || gb.Estimate is not { } eb) continue;
                    var pa = tf.ToScreen(ea.X, ea.Y);
                    var pb = tf.ToScreen(eb.X, eb.Y);
                    g.DrawLine(connPen, pa, pb);
                    double flatDist = RayGeometry.Distance(ea.X, ea.Y, eb.X, eb.Y);
                    double altDelta = gb.AverageAltitudeM - ga.AverageAltitudeM;
                    double dist3d = Math.Sqrt(flatDist * flatDist + altDelta * altDelta);
                    var mid = new PointF((pa.X + pb.X) / 2, (pa.Y + pb.Y) / 2);
                    string distText = $"{dist3d:F1}m";
                    var sz = g.MeasureString(distText, font);
                    using var bg = new SolidBrush(Color.FromArgb(220, Color.White));
                    g.FillRectangle(bg, mid.X - sz.Width / 2 - 2, mid.Y - sz.Height / 2 - 1, sz.Width + 4, sz.Height + 2);
                    g.DrawString(distText, font, new SolidBrush(ConnectionColor), mid.X - sz.Width / 2, mid.Y - sz.Height / 2);
                }

            // Drone: faint path, then the marker on top of everything.
            if (snap.DronePath.Count > 1)
            {
                using var pathPen = new Pen(Color.FromArgb(90, DroneColor), 1.5f) { DashStyle = DashStyle.Dash };
                var pts = snap.DronePath.Select(p => tf.ToScreen(p.X, p.Y)).ToArray();
                g.DrawLines(pathPen, pts);
            }
            DrawMarker(g, tf.ToScreen(snap.Drone.X, snap.Drone.Y), DroneColor, MarkerShape.Circle, 16f);

            DrawLegend(g, snap, font);

            string viewHint = _manualView == null ? "auto-fit" : "manual view (Fit to reset)";
            lblStatus.Text = _connectMode
                ? (_pendingGroupNumber is { } pend ? $"Connect mode: click a second point to link #{pend}" : "Connect mode: click a survey point")
                : $"Scroll=zoom, right-drag=pan ({viewHint})  ·  Tracks: {snap.Tracks.Count(t => t.Estimate != null)} confirmed / {snap.Tracks.Count(t => t.Estimate == null)} pending  ·  Survey: {snap.Groups.Count}  ·  Links: {snap.Connections.Count}";
        }

        // Fixed categories only - per-label object color/shape now lives in the filter checklist
        // (each row is drawn with its own swatch there), so this stays a small, constant-size box
        // instead of growing every time a new object class shows up.
        void DrawLegend(Graphics g, TriangulationStore.Snapshot snap, Font font)
        {
            var lines = new List<(string Text, Action<Graphics, PointF> Draw)>
            {
                ("Drone", (gg, p) => DrawMarker(gg, p, DroneColor, MarkerShape.Circle, 12f)),
                ("Sighting line (see list ->)", (gg, p) => gg.DrawLine(new Pen(Color.Gray, 1.6f), p.X - 8, p.Y, p.X + 8, p.Y)),
            };
            if (snap.Groups.Count > 0)
                lines.Add(("Survey point", (gg, p) => DrawMarker(gg, p, SurveyColor, MarkerShape.Diamond, 11f)));
            if (snap.Connections.Count > 0)
                lines.Add(("Connection (3D dist)", (gg, p) => gg.DrawLine(new Pen(ConnectionColor, 2.2f), p.X - 8, p.Y, p.X + 8, p.Y)));

            const int pad = 8, rowH = 18, swatchW = 24;
            float textW = lines.Count == 0 ? 0 : lines.Max(l => g.MeasureString(l.Text, font).Width);
            int boxW = (int)(pad * 2 + swatchW + textW + 4);
            int boxH = pad * 2 + rowH * lines.Count;
            var boxRect = new Rectangle(canvas.Width - boxW - 10, 10, boxW, boxH);

            using (var bg = new SolidBrush(Color.FromArgb(235, Color.White)))
                g.FillRectangle(bg, boxRect);
            using (var border = new Pen(Color.Gray))
                g.DrawRectangle(border, boxRect);

            using var textBrush = new SolidBrush(Color.Black);
            for (int i = 0; i < lines.Count; i++)
            {
                float y = boxRect.Y + pad + i * rowH + rowH / 2f;
                lines[i].Draw(g, new PointF(boxRect.X + pad + swatchW / 2f, y));
                g.DrawString(lines[i].Text, font, textBrush, boxRect.X + pad + swatchW, y - font.Height / 2f);
            }
        }

        void canvas_MouseClick(object? sender, MouseEventArgs e)
        {
            if (!_connectMode) return;
            var snap = _store.GetSnapshot();
            var tf = GetActiveTransform(snap);

            SurveyGroup? hit = null; double bestDist = double.MaxValue;
            foreach (var grp in snap.Groups)
            {
                if (grp.Estimate is not { } est) continue;
                var p = tf.ToScreen(est.X, est.Y);
                double d = RayGeometry.Distance(p.X, p.Y, e.X, e.Y);
                if (d < 12 && d < bestDist) { hit = grp; bestDist = d; }
            }

            if (hit == null) { _pendingGroupNumber = null; canvas.Invalidate(); return; }

            if (_pendingGroupNumber == null) _pendingGroupNumber = hit.Number;
            else if (_pendingGroupNumber == hit.Number) _pendingGroupNumber = null;   // clicked same point twice - cancel
            else
            {
                _store.ToggleConnection(_pendingGroupNumber.Value, hit.Number);
                _pendingGroupNumber = null;
            }
            canvas.Invalidate();
        }

        void canvas_MouseWheel(object? sender, MouseEventArgs e)
        {
            var tf = GetActiveTransform(_store.GetSnapshot());
            var (wx, wy) = tf.ToWorld(e.X, e.Y);
            double newScale = Math.Clamp(tf.Scale * (e.Delta > 0 ? 1.15 : 1 / 1.15), MinZoomScale, MaxZoomScale);
            // Re-centre so the same world point (wx,wy) that was under the cursor stays under it -
            // "zoom toward the mouse", not toward the middle of the window.
            double newCx = wx + (e.Y - tf.CenterScreenY) / newScale;
            double newCy = wy - (e.X - tf.CenterScreenX) / newScale;
            _manualView = new Transform(newScale, newCx, newCy, tf.CenterScreenX, tf.CenterScreenY);
            canvas.Invalidate();
        }

        void canvas_MouseDown(object? sender, MouseEventArgs e)
        {
            if (e.Button != MouseButtons.Right) return;
            var tf = GetActiveTransform(_store.GetSnapshot());
            _manualView ??= tf;   // first pan of the session grabs the current auto-fit view as a start point
            _panAnchorWorld = tf.ToWorld(e.X, e.Y);
            _panAnchorScreen = e.Location;
        }

        void canvas_MouseMove(object? sender, MouseEventArgs e)
        {
            if (_panAnchorWorld is not { } anchor || _manualView is not { } mv) return;
            // Re-derive from the FIXED anchor world point every move (not incrementally from the last
            // move) so there's no drift/rounding creep over a long drag.
            double newCx = anchor.X + (e.Y - mv.CenterScreenY) / mv.Scale;
            double newCy = anchor.Y - (e.X - mv.CenterScreenX) / mv.Scale;
            _manualView = mv with { CenterWorldX = newCx, CenterWorldY = newCy };
            canvas.Invalidate();
        }

        void canvas_MouseUp(object? sender, MouseEventArgs e)
        {
            if (e.Button == MouseButtons.Right) _panAnchorWorld = null;
        }

        void btnFit_Click(object? sender, EventArgs e)
        {
            _manualView = null;
            canvas.Invalidate();
        }
    }
}
