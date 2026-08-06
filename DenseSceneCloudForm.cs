namespace HS175D
{
    /// <summary>Lightweight orbit viewer for the RGB-D scene cloud. The semantic points and lifted
    /// lines remain visible as small overlays, but the coloured dense reconstruction is the primary
    /// layer.</summary>
    public sealed partial class DenseSceneCloudForm : UserControl
    {
        readonly DenseSceneCloud _scene;
        readonly PointCloudModel _semantic;
        readonly LineCloud3D _lines;
        readonly AirSimReconstructionSession? _session;
        double _yawDeg = 45, _pitchDeg = 28, _scale = 8;
        (double X, double Y, double Z) _target;
        bool _rotating, _panning;
        Point _drag;
        double _yawStart, _pitchStart;
        (double X, double Y, double Z) _targetStart;

        readonly record struct ViewCamera((double X, double Y, double Z) Pos, (double X, double Y, double Z) Right,
            (double X, double Y, double Z) Up, (double X, double Y, double Z) Forward);

        public DenseSceneCloudForm(DenseSceneCloud scene, PointCloudModel semantic, LineCloud3D lines,
            AirSimReconstructionSession? session = null)
        {
            _scene = scene; _semantic = semantic; _lines = lines; _session = session;
            InitializeComponent();
            Theme.Apply(this);
        }

        static (double X, double Y, double Z) Norm((double X, double Y, double Z) value)
        {
            double length = Math.Sqrt(value.X * value.X + value.Y * value.Y + value.Z * value.Z);
            return length < 1e-9 ? value : (value.X / length, value.Y / length, value.Z / length);
        }
        static (double X, double Y, double Z) Cross((double X, double Y, double Z) a, (double X, double Y, double Z) b) =>
            (a.Y * b.Z - a.Z * b.Y, a.Z * b.X - a.X * b.Z, a.X * b.Y - a.Y * b.X);
        static double Dot((double X, double Y, double Z) a, (double X, double Y, double Z) b) => a.X * b.X + a.Y * b.Y + a.Z * b.Z;

        ViewCamera Camera()
        {
            double yaw = _yawDeg * Math.PI / 180, pitch = Math.Clamp(_pitchDeg, -89, 89) * Math.PI / 180;
            var fromTarget = (X: Math.Cos(pitch) * Math.Cos(yaw), Y: Math.Cos(pitch) * Math.Sin(yaw), Z: Math.Sin(pitch));
            var forward = Norm((-fromTarget.X, -fromTarget.Y, -fromTarget.Z));
            var right = Norm(Cross(forward, (0.0, 0.0, 1.0)));
            if (right is { X: 0, Y: 0, Z: 0 }) right = (1, 0, 0);
            return new ViewCamera((_target.X + fromTarget.X * 400, _target.Y + fromTarget.Y * 400, _target.Z + fromTarget.Z * 400), right, Cross(right, forward), forward);
        }

        (PointF Screen, double Depth) Project(ViewCamera camera, (double X, double Y, double Z) point)
        {
            var rel = (X: point.X - camera.Pos.X, Y: point.Y - camera.Pos.Y, Z: point.Z - camera.Pos.Z);
            return (new PointF((float)(canvas.Width / 2.0 + Dot(rel, camera.Right) * _scale),
                (float)(canvas.Height / 2.0 - Dot(rel, camera.Up) * _scale)), Dot(rel, camera.Forward));
        }

        void Fit()
        {
            var points = _scene.GetSnapshot().Points;
            if (points.Count == 0) { _target = (0, 0, 0); _scale = 8; return; }
            double minX = points.Min(p => p.X), maxX = points.Max(p => p.X), minY = points.Min(p => p.Y), maxY = points.Max(p => p.Y), minZ = points.Min(p => p.Z), maxZ = points.Max(p => p.Z);
            _target = ((minX + maxX) / 2, (minY + maxY) / 2, (minZ + maxZ) / 2);
            double span = Math.Max(5, Math.Max(maxX - minX, Math.Max(maxY - minY, maxZ - minZ)));
            _scale = Math.Min(canvas.Width, canvas.Height) * 0.35 / span;
            canvas.Invalidate();
        }

        void Export()
        {
            var snapshot = _scene.GetSnapshot();
            if (snapshot.Points.Count == 0) { lblStatus.Text = "No RGB-D points to export."; return; }
            using var dialog = new SaveFileDialog { Filter = "Point cloud (*.ply)|*.ply", FileName = $"scene_{DateTime.Now:yyyyMMdd_HHmm}.ply" };
            if (dialog.ShowDialog(this) != DialogResult.OK) return;
            try { DenseSceneExporter.ExportPly(dialog.FileName, snapshot); lblStatus.Text = $"Exported {snapshot.Points.Count:N0} RGB-D points."; }
            catch (Exception ex) { lblStatus.Text = "Export failed: " + ex.Message; }
        }

        void btnFit_Click(object? sender, EventArgs e) => Fit();
        void btnExport_Click(object? sender, EventArgs e) => Export();
        void btnClear_Click(object? sender, EventArgs e)
        {
            _scene.Clear(); _semantic.Clear(); _lines.Clear(); canvas.Invalidate();
        }
        void redrawTimer_Tick(object? sender, EventArgs e) => canvas.Invalidate();

        void canvas_MouseWheel(object? sender, MouseEventArgs e)
        {
            _scale = Math.Clamp(_scale * (e.Delta > 0 ? 1.15 : 1 / 1.15), 0.2, 500);
            canvas.Invalidate();
        }

        void canvas_MouseDown(object? sender, MouseEventArgs e)
        {
            _drag = e.Location; _yawStart = _yawDeg; _pitchStart = _pitchDeg; _targetStart = _target;
            _rotating = e.Button == MouseButtons.Left; _panning = e.Button == MouseButtons.Right;
        }

        void canvas_MouseUp(object? sender, MouseEventArgs e) => _rotating = _panning = false;

        void canvas_MouseMove(object? sender, MouseEventArgs e)
        {
            if (_rotating) { _yawDeg = _yawStart + (e.X - _drag.X) * 0.4; _pitchDeg = Math.Clamp(_pitchStart - (e.Y - _drag.Y) * 0.4, -89, 89); canvas.Invalidate(); }
            if (_panning)
            {
                var camera = Camera(); double dx = (e.X - _drag.X) / _scale, dy = (e.Y - _drag.Y) / _scale;
                _target = (_targetStart.X - dx * camera.Right.X + dy * camera.Up.X, _targetStart.Y - dx * camera.Right.Y + dy * camera.Up.Y, _targetStart.Z - dx * camera.Right.Z + dy * camera.Up.Z);
                canvas.Invalidate();
            }
        }

        void canvas_Paint(object? sender, PaintEventArgs e)
        {
            var scene = _scene.GetSnapshot(); var camera = Camera();
            int stride = Math.Max(1, scene.Points.Count / 75_000);
            for (int i = 0; i < scene.Points.Count; i += stride)
            {
                var point = scene.Points[i]; var (screen, _) = Project(camera, (point.X, point.Y, point.Z));
                if (screen.X < 0 || screen.Y < 0 || screen.X >= canvas.Width || screen.Y >= canvas.Height) continue;
                using var brush = new SolidBrush(Color.FromArgb(point.R, point.G, point.B));
                e.Graphics.FillRectangle(brush, screen.X, screen.Y, 2, 2);
            }
            using var linePen = new Pen(Color.FromArgb(190, 255, 150, 0), 1.5f);
            foreach (var (a, b) in _lines.GetSnapshot()) e.Graphics.DrawLine(linePen, Project(camera, (a.X, a.Y, a.Z)).Screen, Project(camera, (b.X, b.Y, b.Z)).Screen);
            foreach (var point in _semantic.GetSnapshot().Points)
            {
                var (screen, _) = Project(camera, (point.X, point.Y, point.Z));
                using var brush = new SolidBrush(Color.FromArgb(200, 220, 40, 160));
                e.Graphics.FillEllipse(brush, screen.X - 2, screen.Y - 2, 4, 4);
            }
            string diag = _session is { CaptureFailures: > 0 } s ? $"  |  {s.CaptureFailures} capture failures - last: {s.LastCaptureFailure}" : "";
            lblStatus.Text = $"{scene.Points.Count:N0} RGB-D voxels  |  {scene.CameraPath.Count} camera positions  |  {stride}:1 display sampling{diag}";
        }
    }
}
