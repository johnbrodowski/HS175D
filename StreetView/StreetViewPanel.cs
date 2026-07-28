using System.Globalization;
using System.Windows.Forms.Integration;
using WpfControls = System.Windows.Controls;
using WpfMedia = System.Windows.Media;
using WpfImaging = System.Windows.Media.Imaging;
using Wpf3D = System.Windows.Media.Media3D;
using WpfInput = System.Windows.Input;

namespace HS175D.StreetView
{
    /// <summary>
    /// Basic Street View mode: forward/backward along the road (jumps to whichever linked panorama
    /// best continues the direction the camera is currently facing) plus full look-around by dragging
    /// - there is deliberately no up/down control, since Street View panoramas don't have altitude at
    /// all, only lateral movement between capture points. Meant as a swappable alternative to the
    /// AirSim tab, not a replacement - same "pick a mode, fly/drive it" idea, different backend.
    ///
    /// Hosts StreetView/PanoramaViewer.cs (a WPF Viewport3D) via ElementHost since WPF's real 3D
    /// pipeline is a far better fit for the cylindrical panorama projection than reimplementing that
    /// perspective math by hand in GDI+. All networking/caching/navigation math lives in
    /// StreetViewClient.cs - this class owns the tile-grid-to-texture compositing (mirrors
    /// GMap.NET_Newest/Testing/Demo.StreetView/Window1.xaml.cs's RenderPanoramaTexture) and the
    /// WinForms toolbar + WPF mouse-drag wiring.
    /// </summary>
    public class StreetViewPanel : UserControl
    {
        readonly ElementHost _host = new() { Dock = DockStyle.Fill };
        readonly PanoramaViewer _viewer = new();

        readonly FlowLayoutPanel _toolbar = new()
        {
            Dock = DockStyle.Top, AutoSize = true, AutoSizeMode = AutoSizeMode.GrowAndShrink,
            WrapContents = true, FlowDirection = FlowDirection.LeftToRight,
            BackColor = Theme.Bg1, Padding = new Padding(8, 6, 8, 6)
        };
        readonly TextBox _txtLat = new() { Width = 90, Text = "42.597413" };
        readonly TextBox _txtLng = new() { Width = 90, Text = "-86.068129" };
        readonly Button _btnGo = Theme.Btn("Go", 0, 0, 70);
        readonly Button _btnBack = Theme.Btn("◀ Back", 0, 0, 90);
        readonly Button _btnForward = Theme.Btn("Forward ▶", 0, 0, 100);
        readonly Label _status = Theme.Lbl("Ready.", 0, 0, Theme.Muted);

        // mirrors Window1.xaml.cs's buff/RenderPanoramaTexture - a grid of WPF Images assembled into
        // one bitmap via RenderTargetBitmap, which becomes the PanoramaViewer's cylinder texture.
        readonly WpfControls.StackPanel _tileGrid = new() { Orientation = WpfControls.Orientation.Vertical };
        WpfControls.Canvas? _renderCanvas;

        string? _currentPanoId;
        List<PanoLink> _currentLinks = new();
        int _currentCols = 13, _currentRows = 6, _currentZoom = 4;
        double _currentLat, _currentLng, _currentHeading;
        const double StepDistanceMeters = 30;
        const int TileSizePx = 512;

        bool _loading;
        CancellationTokenSource? _loadCts;

        System.Windows.Point _dragStart;
        double _dragStartRotX, _dragStartRotY;

        public StreetViewPanel()
        {
            Dock = DockStyle.Fill;

            var lblLat = Theme.Lbl("Lat:", 0, 0);
            var lblLng = Theme.Lbl("Lng:", 0, 0);
            _toolbar.Controls.AddRange(new Control[] { lblLat, _txtLat, lblLng, _txtLng, _btnGo, _btnBack, _btnForward, _status });

            _host.Child = _viewer;

            Controls.Add(_host);
            Controls.Add(_toolbar);

            _btnGo.Click += (s, e) =>
            {
                if (double.TryParse(_txtLat.Text, NumberStyles.Float, CultureInfo.InvariantCulture, out double lat) &&
                    double.TryParse(_txtLng.Text, NumberStyles.Float, CultureInfo.InvariantCulture, out double lng))
                {
                    _ = LoadAsync(lat, lng, null);
                }
            };
            _btnForward.Click += (s, e) => MoveInFacingDirection(reverse: false);
            _btnBack.Click += (s, e) => MoveInFacingDirection(reverse: true);

            WireLookAround();
            Theme.Apply(this);

            Load += (s, e) =>
            {
                if (double.TryParse(_txtLat.Text, NumberStyles.Float, CultureInfo.InvariantCulture, out double lat) &&
                    double.TryParse(_txtLng.Text, NumberStyles.Float, CultureInfo.InvariantCulture, out double lng))
                {
                    _ = LoadAsync(lat, lng, null);
                }
            };
        }

        // drag anywhere on the panorama to look around - the sphere itself rotates, not the camera,
        // so there's no way to "fall over" or leave the surface; only left/right and up/down look.
        void WireLookAround()
        {
            _viewer.MouseLeftButtonDown += (s, e) =>
            {
                _dragStart = e.GetPosition(_viewer);
                _dragStartRotX = _viewer.RotationX;
                _dragStartRotY = _viewer.RotationY;
            };
            _viewer.MouseMove += (s, e) =>
            {
                if (e.LeftButton != WpfInput.MouseButtonState.Pressed) return;
                System.Windows.Point pos = e.GetPosition(_viewer);
                double dx = (pos.X - _dragStart.X) * 0.25;
                double dy = (pos.Y - _dragStart.Y) * 0.25;
                _viewer.RotationY = _dragStartRotY + dx;
                _viewer.RotationX = _dragStartRotX - dy;
            };
        }

        void SetStatus(string text)
        {
            if (InvokeRequired) { BeginInvoke(() => _status.Text = text); return; }
            _status.Text = text;
        }

        async Task LoadAsync(double lat, double lng, string? knownPanoId)
        {
            if (_loading) return;
            _loading = true;
            _loadCts?.Cancel();
            var cts = new CancellationTokenSource();
            _loadCts = cts;
            CancellationToken ct = cts.Token;

            SetStatus("Loading...");

            PanoMetadata? meta = await StreetViewClient.FetchMetadataAsync(
                lat, lng, Math.Max(StepDistanceMeters, 30), StreetViewAccessMode.ServerAndCache, knownPanoId, ct)
                .ConfigureAwait(false);

            if (ct.IsCancellationRequested) return;

            if (meta == null)
            {
                SetStatus("No panorama found near that location.");
                _loading = false;
                return;
            }

            _currentPanoId = meta.PanoId;
            _currentLinks = meta.Links;
            _currentZoom = meta.Zoom;
            _currentCols = meta.Cols;
            _currentRows = meta.Rows;
            _currentLat = meta.Lat;
            _currentLng = meta.Lng;
            _currentHeading = meta.Heading;

            BeginInvoke(() =>
            {
                _txtLat.Text = meta.Lat.ToString(CultureInfo.InvariantCulture);
                _txtLng.Text = meta.Lng.ToString(CultureInfo.InvariantCulture);
                BuildTileGridPlaceholders(meta.Cols, meta.Rows);
            });

            double priorityAngle = GetFacingBearing();
            List<(int X, int Y)> order = StreetViewClient.BuildPriorityOrderedTileList(meta.Cols, meta.Rows, priorityAngle);

            int total = order.Count;
            int milestone = Math.Max(1, total / 4);
            int completed = 0;

            const int WorkerCount = 8;
            int nextIndex = -1;
            var workers = new Task[Math.Min(WorkerCount, order.Count)];
            for (int w = 0; w < workers.Length; w++)
            {
                workers[w] = Task.Run(async () =>
                {
                    int i;
                    while ((i = Interlocked.Increment(ref nextIndex)) < order.Count)
                    {
                        if (ct.IsCancellationRequested) return;
                        (int tx, int ty) = order[i];
                        WpfMedia.ImageSource? src = await StreetViewClient
                            .DownloadTileAsync(meta.PanoId, meta.Zoom, tx, ty, StreetViewAccessMode.ServerAndCache, ct)
                            .ConfigureAwait(false);
                        if (src == null || ct.IsCancellationRequested) continue;

                        int done = Interlocked.Increment(ref completed);
                        BeginInvoke(() =>
                        {
                            SetTile(tx, ty, src);
                            if (done % milestone == 0) RenderTexture();
                        });
                    }
                }, ct);
            }

            try { await Task.WhenAll(workers).ConfigureAwait(false); }
            catch (OperationCanceledException) { }

            if (!ct.IsCancellationRequested)
            {
                BeginInvoke(() =>
                {
                    RenderTexture();
                    SetStatus($"{meta.Links.Count} link(s) nearby.");
                });
            }

            _loading = false;
        }

        void BuildTileGridPlaceholders(int cols, int rows)
        {
            _tileGrid.Children.Clear();
            for (int y = 0; y < rows; y++)
            {
                var row = new WpfControls.StackPanel { Orientation = WpfControls.Orientation.Horizontal };
                for (int x = 0; x < cols; x++) row.Children.Add(new WpfControls.Image());
                _tileGrid.Children.Add(row);
            }
        }

        void SetTile(int x, int y, WpfMedia.ImageSource src)
        {
            if (y >= _tileGrid.Children.Count) return;
            var row = (WpfControls.StackPanel)_tileGrid.Children[y];
            if (x >= row.Children.Count) return;
            ((WpfControls.Image)row.Children[x]).Source = src;
        }

        void RenderTexture()
        {
            int w = _currentCols * TileSizePx, h = _currentRows * TileSizePx;

            if (_renderCanvas == null || (int)_renderCanvas.Width != w || (int)_renderCanvas.Height != h)
            {
                if (_tileGrid.Parent is WpfControls.Panel oldParent) oldParent.Children.Remove(_tileGrid);

                _renderCanvas = new WpfControls.Canvas { Width = w, Height = h };
                _renderCanvas.Children.Add(_tileGrid);
                _renderCanvas.Measure(new System.Windows.Size(w, h));
                _renderCanvas.Arrange(new System.Windows.Rect(new System.Windows.Size(w, h)));
            }

            _tileGrid.UpdateLayout();

            var bmp = new WpfImaging.RenderTargetBitmap(w, h, 96, 96, WpfMedia.PixelFormats.Pbgra32);
            bmp.Render(_tileGrid);
            _viewer.PanoramaImage = bmp;
        }

        void MoveInFacingDirection(bool reverse)
        {
            if (_loading || _currentLinks.Count == 0) return;

            double heading = GetTrueFacingHeading();
            if (reverse) heading = (heading + 180.0) % 360.0;

            PanoLink? best = StreetViewClient.PickLinkInDirection(_currentLinks, heading, StepDistanceMeters);
            if (best == null) return;

            SetStatus(reverse ? "Moving back down the street..." : "Moving down the street...");
            _ = LoadAsync(best.Lat, best.Lng, best.PanoId);
        }

        // raw texture-space facing angle (0 = column 0), NOT compass north - see GetTrueFacingHeading.
        double GetFacingBearing()
        {
            var q = new Wpf3D.Quaternion(new Wpf3D.Vector3D(1, 0, 0), _viewer.RotationX) *
                    new Wpf3D.Quaternion(new Wpf3D.Vector3D(0, 1, 0), _viewer.RotationY) *
                    new Wpf3D.Quaternion(new Wpf3D.Vector3D(0, 0, 1), _viewer.RotationZ);
            q.Invert();

            Wpf3D.Matrix3D m = Wpf3D.Matrix3D.Identity;
            m.Rotate(q);
            Wpf3D.Vector3D facing = m.Transform(new Wpf3D.Vector3D(0, 0, 1));

            double t = Math.Atan2(facing.Z, facing.X);
            if (t < 0) t += 2 * Math.PI;
            return t / (2 * Math.PI) * 360.0;
        }

        // each panorama's own texture column 0 points at its own capture heading, not north - this
        // adds that back in (plus a fixed +180 - the raw facing angle is a clean reversal of the true
        // heading, the signature of a constant offset rather than a sign error) to get a real compass
        // bearing comparable to PanoLink.Bearing.
        double GetTrueFacingHeading()
        {
            double heading = (GetFacingBearing() + _currentHeading + 180.0) % 360.0;
            if (heading < 0) heading += 360.0;
            return heading;
        }
    }
}
