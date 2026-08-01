using System.Drawing.Drawing2D;

namespace HS175D
{
    /// <summary>
    /// Streamlined "pick a target, set orbit/camera settings, Go" front end over AirSimPanel's existing
    /// Orbit Scan / Solidify / export machinery (RunAutoScan) - see AirSimPanel.cs's own doc comment on
    /// RunAutoScan for the actual sequencing. This form owns no orbit/camera state itself: the Radius/
    /// Altitude/Speed/Zoom fields read-through and write-through to AirSimPanel's existing sliders via
    /// the get/set delegates passed into the constructor, so the main panel and this wizard can never
    /// drift out of sync with each other. Modeless singleton, opened from AirSimPanel like SceneManagerForm.
    /// </summary>
    public partial class OrbitWizardForm : Form
    {
        /// <summary>A candidate orbit target, sourced either from Scene Manager's "Use as target" (a
        /// scene actor's SimGetObjectPose - CenterZ set, exact base/pivot convention unknown) or from
        /// AirSimPanel's own current vision lock (CenterZ null; AirSimPanel already tracks its own BaseZ
        /// internally for that case).</summary>
        public readonly record struct TargetInfo(string Name, double X, double Y, double? CenterZ);

        /// <summary>Which formats RunAutoScan writes once a scan completes cleanly.</summary>
        public readonly record struct ExportOptions(bool Ply, bool Kml, bool Csv, bool MapKml);

        readonly Func<int> _getRadius; readonly Action<int> _setRadius;
        readonly Func<int> _getHeight; readonly Action<int> _setHeight;
        readonly Func<int> _getSpeedTenths; readonly Action<int> _setSpeedTenths;
        readonly Func<int> _getZoom; readonly Action<int> _setZoom;
        readonly Func<TargetInfo?> _getCurrentLock;
        readonly Action<TargetInfo, ExportOptions, Action<string>> _go;
        readonly Action _cancel;

        TargetInfo? _target;

        public OrbitWizardForm(
            Func<int> getRadius, Action<int> setRadius,
            Func<int> getHeight, Action<int> setHeight,
            Func<int> getSpeedTenths, Action<int> setSpeedTenths,
            Func<int> getZoom, Action<int> setZoom,
            Func<TargetInfo?> getCurrentLock,
            Action<TargetInfo, ExportOptions, Action<string>> go,
            Action cancel)
        {
            _getRadius = getRadius; _setRadius = setRadius;
            _getHeight = getHeight; _setHeight = setHeight;
            _getSpeedTenths = getSpeedTenths; _setSpeedTenths = setSpeedTenths;
            _getZoom = getZoom; _setZoom = setZoom;
            _getCurrentLock = getCurrentLock;
            _go = go; _cancel = cancel;

            InitializeComponent();
            Theme.Apply(this);

            numRadius.Value = ClampToRange(numRadius, _getRadius());
            numHeight.Value = ClampToRange(numHeight, _getHeight());
            numSpeed.Value = ClampToRange(numSpeed, _getSpeedTenths() / 10m);
            numZoom.Value = ClampToRange(numZoom, _getZoom());
            UpdateTiltPreview();
        }

        static decimal ClampToRange(NumericUpDown n, decimal v) => Math.Clamp(v, n.Minimum, n.Maximum);

        /// <summary>Called by AirSimPanel when a target is picked (Scene Manager's "Use as target", or
        /// this form's own "Use current lock"). Shows/focuses the wizard pre-filled.</summary>
        public void SetTarget(TargetInfo target)
        {
            _target = target;
            lblTargetInfo.Text = $"{target.Name}  ({target.X:F1}, {target.Y:F1})";
            Show();
            BringToFront();
            Focus();
        }

        void btnUseLock_Click(object? sender, EventArgs e)
        {
            if (_getCurrentLock() is not { } target)
            {
                lblStatus.Text = "Nothing locked yet - aim + Space in the main panel, then try again.";
                return;
            }
            SetTarget(target);
        }

        void numRadius_ValueChanged(object? sender, EventArgs e) { _setRadius((int)numRadius.Value); UpdateTiltPreview(); }
        void numHeight_ValueChanged(object? sender, EventArgs e) { _setHeight((int)numHeight.Value); UpdateTiltPreview(); }
        void numSpeed_ValueChanged(object? sender, EventArgs e) => _setSpeedTenths((int)Math.Round(numSpeed.Value * 10m));
        void numZoom_ValueChanged(object? sender, EventArgs e) => _setZoom((int)numZoom.Value);

        // Same formula StartOrbitScan itself uses (AirSimPanel.ComputeOrbitTiltDeg) - kept computed, not
        // hardcoded, per the operator's own call; this is purely a preview, no side effect.
        void UpdateTiltPreview()
        {
            int tilt = AirSimPanel.ComputeOrbitTiltDeg((float)numHeight.Value, (float)numRadius.Value);
            lblTilt.Text = $"Camera tilt: {tilt}° (auto)";
            previewBox.Invalidate();
        }

        // Small top-down schematic: target dot at centre, dashed orbit ring at the set radius (scaled to
        // fit the box), drone start marker on the ring nose-in - matches DriveOrbit's yaw-slaved-to-
        // target behaviour, so this is what "where it is and what it's looking at" actually looks like
        // before committing.
        void previewBox_Paint(object? sender, PaintEventArgs e)
        {
            var g = e.Graphics;
            g.SmoothingMode = SmoothingMode.AntiAlias;
            var rect = previewBox.ClientRectangle;
            float cx = rect.Width / 2f, cy = rect.Height / 2f;
            float maxR = Math.Min(rect.Width, rect.Height) / 2f - 18f;
            float radiusM = (float)numRadius.Value;
            float scale = maxR / Math.Max(radiusM, 1f);
            float r = radiusM * scale;

            using (var dash = new Pen(Theme.Accent, 2) { DashStyle = DashStyle.Dash })
                g.DrawEllipse(dash, cx - r, cy - r, r * 2, r * 2);

            using (var targetBrush = new SolidBrush(Color.OrangeRed))
                g.FillEllipse(targetBrush, cx - 5, cy - 5, 10, 10);

            // Drone start position on the ring, nose pointed at the centre.
            float dx = cx, dy = cy - r;
            var nose = new PointF(dx, dy - 8);
            var left = new PointF(dx - 6, dy + 6);
            var right = new PointF(dx + 6, dy + 6);
            using (var droneBrush = new SolidBrush(Theme.Text))
                g.FillPolygon(droneBrush, new[] { nose, left, right });
        }

        void btnGo_Click(object? sender, EventArgs e)
        {
            if (_target is not { } target)
            {
                lblStatus.Text = "Pick a target first (Scene Manager's 'Use as target', or 'Use current lock').";
                return;
            }
            var opts = new ExportOptions(chkPly.Checked, chkKml.Checked, chkCsv.Checked, chkMapKml.Checked);
            lblStatus.Text = "Starting...";
            _go(target, opts, s => lblStatus.Text = s);
        }

        void btnStop_Click(object? sender, EventArgs e) => _cancel();
    }
}
