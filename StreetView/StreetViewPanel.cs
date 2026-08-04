using System.Diagnostics;
using System.Drawing.Imaging;
using System.Globalization;
using System.Text.Json;
using System.Windows.Forms.Integration;
using WpfControls = System.Windows.Controls;
using WpfMedia = System.Windows.Media;
using WpfImaging = System.Windows.Media.Imaging;
using Wpf3D = System.Windows.Media.Media3D;
using WpfInput = System.Windows.Input;
using WpfThreading = System.Windows.Threading;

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
    /// <summary>A recorded stop along a manually-driven route - lat/lng plus the camera heading at
    /// the moment it was added, so stepping back through the route later reproduces the same view,
    /// not just the same position. PanoId is cached opportunistically so revisiting a stop can skip
    /// straight to the known pano instead of re-searching by lat/lng.</summary>
    public sealed class RouteStop
    {
        public double Lat, Lng, Heading;
        public string? PanoId;
        public string? Name;   // optional, user-editable via the waypoint list's Name column
    }

    public class StreetViewPanel : UserControl
    {
        readonly ElementHost _host = new() { Dock = DockStyle.Fill };
        readonly PanoramaViewer _viewer = new();
        readonly StreetHud _hud = new();

        // two FIXED rows, same convention as AirSimPanel.cs's own toolbar/toolbar2 - each control has
        // a permanently assigned row (nothing jumps between rows based on window width, which is what
        // read as buttons "moving around"). List-management buttons live in the waypoint side panel
        // instead of here, which keeps each row short enough that it fits without wrapping in normal
        // use; WrapContents stays on (matching AirSim) purely as a narrow-window safety net, not a
        // scrollbar - there is none.
        static FlowLayoutPanel ToolbarRow() => new()
        {
            Dock = DockStyle.Top, AutoSize = true, AutoSizeMode = AutoSizeMode.GrowAndShrink,
            WrapContents = true, FlowDirection = FlowDirection.LeftToRight,
            BackColor = Theme.Bg1, Padding = new Padding(8, 6, 8, 6)
        };
        readonly FlowLayoutPanel _navToolbar = ToolbarRow();
        readonly FlowLayoutPanel _routeToolbar = ToolbarRow();

        static Button AutoSizeBtn(string text)
        {
            Button b = Theme.Btn(text, 0, 0);
            b.AutoSize = true;
            b.AutoSizeMode = AutoSizeMode.GrowAndShrink;
            b.Padding = new Padding(8, 2, 8, 2);
            return b;
        }

        readonly TextBox _txtLat = new() { Width = 90, Text = "42.597413" };
        readonly TextBox _txtLng = new() { Width = 90, Text = "-86.068129" };
        readonly Button _btnGo = AutoSizeBtn("Go");
        readonly Button _btnBack = AutoSizeBtn("◀ Back");
        readonly Button _btnForward = AutoSizeBtn("Forward ▶");
        readonly ComboBox _cmbAccessMode = new() { Width = 130, DropDownStyle = ComboBoxStyle.DropDownList };
        readonly NumericUpDown _numManualStep = new() { Minimum = 1, Maximum = 500, Value = 5, Width = 60 };
        readonly Label _status = Theme.Lbl("Ready.", 0, 0, Theme.Muted);

        readonly Button _btnAddWaypoint = AutoSizeBtn("+ Waypoint");
        readonly Button _btnInsertWaypoint = AutoSizeBtn("Insert Here");
        readonly Button _btnDeleteWaypoint = AutoSizeBtn("Delete");
        readonly Button _btnMoveUp = AutoSizeBtn("▲ Up");
        readonly Button _btnMoveDown = AutoSizeBtn("▼ Down");
        readonly Button _btnClearRoute = AutoSizeBtn("Clear Route");
        readonly Button _btnSaveRoute = AutoSizeBtn("Save Route");
        readonly Button _btnLoadRoute = AutoSizeBtn("Load Route");
        readonly Button _btnCacheRoute = AutoSizeBtn("Cache Route ▶");
        readonly Button _btnPrevWaypoint = AutoSizeBtn("⏮ Prev WP");
        readonly Button _btnNextWaypoint = AutoSizeBtn("Next WP ⏭");
        readonly Button _btnAutoTour = AutoSizeBtn("Auto Tour ▶");
        readonly NumericUpDown _numRouteStep = new() { Minimum = 1, Maximum = 500, Value = 5, Width = 60 };
        readonly NumericUpDown _numDwellSeconds = new() { Minimum = 0, Maximum = 60, Value = 2, Width = 55 };
        readonly Label _lblRoute = Theme.Lbl("Route: 0 waypoint(s)", 0, 0, Theme.Muted);
        readonly CheckBox _chkDebug = new() { Text = "Debug info", AutoSize = true, Checked = true };

        readonly Label _lblDebug = new()
        {
            Dock = DockStyle.Top, AutoSize = false, Height = 22, TextAlign = ContentAlignment.MiddleLeft,
            Padding = new Padding(8, 0, 8, 0), BackColor = Theme.Bg2, Font = new Font("Consolas", 8.5f)
        };

        // ordered list of waypoints, click-to-go-to, reorderable via Move Up/Down, deletable, and
        // insertable at a specific position - drag-and-drop reordering was the other option raised,
        // but Move Up/Down + Delete/Insert covers the same need with far less WinForms plumbing (drag
        // sources, drop-index-from-mouse-Y math) for a list that's realistically a handful of entries.
        readonly Panel _routePanel = new() { Dock = DockStyle.Right, Width = 300 };
        readonly Label _lblWaypointsHeader = new()
        {
            Dock = DockStyle.Top, Height = 24, Text = "Waypoints", TextAlign = ContentAlignment.MiddleLeft,
            Padding = new Padding(8, 0, 0, 0), BackColor = Theme.Bg2
        };

        // Details view for a Name column (rename via the built-in LabelEdit "click an already-
        // selected row" gesture - distinct from the DoubleClick-to-navigate gesture below, since
        // Windows' own double-click timing keeps the two from colliding) plus read-only
        // Position/Heading columns and a dedicated Go column (single-click to navigate immediately).
        readonly ListView _lvWaypoints = new()
        {
            Dock = DockStyle.Fill, View = View.Details, FullRowSelect = true, HideSelection = false,
            MultiSelect = false, LabelEdit = true, GridLines = true
        };
        const int WaypointColName = 0, WaypointColPos = 1, WaypointColHeading = 2, WaypointColGo = 3;

        // list-management buttons live here, next to the list they operate on, rather than in the
        // route toolbar row - keeps that row down to the frequently-used travel/tour actions.
        readonly FlowLayoutPanel _routeListButtons = new()
        {
            Dock = DockStyle.Bottom, AutoSize = true, AutoSizeMode = AutoSizeMode.GrowAndShrink,
            WrapContents = true, FlowDirection = FlowDirection.LeftToRight,
            BackColor = Theme.Bg1, Padding = new Padding(4, 4, 4, 4)
        };

        // mirrors Window1.xaml.cs's buff/RenderPanoramaTexture - a grid of WPF Images assembled into
        // one bitmap via RenderTargetBitmap, which becomes the PanoramaViewer's cylinder texture.
        readonly WpfControls.StackPanel _tileGrid = new() { Orientation = WpfControls.Orientation.Vertical };
        WpfControls.Canvas? _renderCanvas;

        string? _currentPanoId;
        List<PanoLink> _currentLinks = new();
        int _currentCols = 13, _currentRows = 6, _currentZoom = 4;
        double _currentLat, _currentLng, _currentHeading;

        StreetViewAccessMode _accessMode = StreetViewAccessMode.ServerAndCache;

        readonly List<RouteStop> _route = new();
        int _routeViewIndex = -1;
        bool _cachingRoute;
        CancellationTokenSource? _routeCacheCts;
        bool _touring;
        CancellationTokenSource? _tourCts;

        // smallest step PickLinkInDirection will target - real panoramas are only ever as close
        // together as Google actually captured them, so this just means "prefer the nearest aligned
        // neighbor" rather than skipping ahead. Two independent settings, both UI-editable (5m
        // default, matching Demo.StreetView's own lower clamp of Math.Clamp(meters, 5.0, 200.0)):
        // manual Forward/Back gets its own, Cache Route and Auto Tour share the other.
        double _manualStepMeters = 5;
        double _routeStepMeters = 5;
        double _dwellSeconds = 2;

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
            var lblManualStep = Theme.Lbl("Step (m):", 0, 0);
            var lblRouteStep = Theme.Lbl("Route step (m):", 0, 0);
            var lblDwell = Theme.Lbl("Stop (s):", 0, 0);
            _cmbAccessMode.Items.AddRange(new object[]
                { StreetViewAccessMode.ServerAndCache, StreetViewAccessMode.ServerOnly, StreetViewAccessMode.CacheOnly });
            _cmbAccessMode.SelectedItem = _accessMode;
            _numManualStep.Value = (decimal)_manualStepMeters;
            _numRouteStep.Value = (decimal)_routeStepMeters;
            _numDwellSeconds.Value = (decimal)_dwellSeconds;

            _navToolbar.Controls.AddRange(new Control[]
            {
                lblLat, _txtLat, lblLng, _txtLng, _btnGo, _btnBack, _btnForward, lblManualStep, _numManualStep,
                _cmbAccessMode, _status
            });
            _routeToolbar.Controls.AddRange(new Control[]
            {
                _btnAddWaypoint, _btnPrevWaypoint, _btnNextWaypoint, _btnClearRoute, _btnSaveRoute, _btnLoadRoute,
                _btnCacheRoute, _btnAutoTour, lblRouteStep, _numRouteStep, lblDwell, _numDwellSeconds, _lblRoute,
                _chkDebug
            });
            _routeListButtons.Controls.AddRange(new Control[]
                { _btnInsertWaypoint, _btnDeleteWaypoint, _btnMoveUp, _btnMoveDown });

            _lvWaypoints.Columns.Add("Name", 110);
            _lvWaypoints.Columns.Add("Position", 130);
            _lvWaypoints.Columns.Add("Heading", 55);
            _lvWaypoints.Columns.Add("Go", 40);

            _routePanel.Controls.Add(_lvWaypoints);
            _routePanel.Controls.Add(_routeListButtons);
            _routePanel.Controls.Add(_lblWaypointsHeader);

            // _hud sits on top of _viewer in the SAME WPF Grid (not a separate WinForms control) -
            // WPF's own compositor blends the two correctly, unlike a transparent WinForms Control
            // over a sibling (see StreetHud.cs's doc comment / JoystickState.cs's own for why that
            // doesn't work here).
            var root = new WpfControls.Grid();
            root.Children.Add(_viewer);
            root.Children.Add(_hud);
            _host.Child = root;

            Controls.Add(_host);
            Controls.Add(_routePanel);
            Controls.Add(_lblDebug);
            Controls.Add(_routeToolbar);
            Controls.Add(_navToolbar);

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
            _cmbAccessMode.SelectedIndexChanged += (s, e) =>
            {
                if (_cmbAccessMode.SelectedItem is StreetViewAccessMode mode) _accessMode = mode;
            };
            _numManualStep.ValueChanged += (s, e) => _manualStepMeters = (double)_numManualStep.Value;
            _numRouteStep.ValueChanged += (s, e) => _routeStepMeters = (double)_numRouteStep.Value;
            _numDwellSeconds.ValueChanged += (s, e) => _dwellSeconds = (double)_numDwellSeconds.Value;

            _btnAddWaypoint.Click += (s, e) => AddWaypoint(insertAtSelection: false);
            _btnInsertWaypoint.Click += (s, e) => AddWaypoint(insertAtSelection: true);
            _btnDeleteWaypoint.Click += (s, e) =>
            {
                int i = SelectedWaypointIndex();
                if (i < 0) return;
                _route.RemoveAt(i);
                _routeViewIndex = Math.Min(i, _route.Count - 1);
                UpdateRouteLabel();
                StreetViewLog.Log($"Route: deleted waypoint at index {i}");
            };
            _btnMoveUp.Click += (s, e) =>
            {
                int i = SelectedWaypointIndex();
                if (i <= 0) return;
                (_route[i - 1], _route[i]) = (_route[i], _route[i - 1]);
                _routeViewIndex = i - 1;
                UpdateRouteLabel();
            };
            _btnMoveDown.Click += (s, e) =>
            {
                int i = SelectedWaypointIndex();
                if (i < 0 || i >= _route.Count - 1) return;
                (_route[i + 1], _route[i]) = (_route[i], _route[i + 1]);
                _routeViewIndex = i + 1;
                UpdateRouteLabel();
            };

            // single click just selects (so Move Up/Down/Delete/Insert Here can target a row without
            // firing a network load every time you click through the list); double-click anywhere on
            // a row, or a single click specifically on the Go column, both navigate there. Renaming
            // uses ListView's own LabelEdit gesture (click an already-selected row's Name cell) which
            // Windows' double-click timing keeps from colliding with the DoubleClick-to-navigate below.
            _lvWaypoints.DoubleClick += (s, e) =>
            {
                int i = SelectedWaypointIndex();
                if (i >= 0) GoToWaypoint(i);
            };
            _lvWaypoints.MouseClick += (s, e) =>
            {
                ListViewHitTestInfo hit = _lvWaypoints.HitTest(e.Location);
                if (hit.Item == null || hit.SubItem == null) return;
                int col = hit.Item.SubItems.IndexOf(hit.SubItem);
                if (col == WaypointColGo) GoToWaypoint(hit.Item.Index);
            };
            _lvWaypoints.AfterLabelEdit += (s, e) =>
            {
                // we redraw the row's display text ourselves (with the "Waypoint N" fallback) via
                // UpdateRouteLabel, rather than letting WinForms apply the raw (possibly blank) label
                e.CancelEdit = true;
                if (e.Item < 0 || e.Item >= _route.Count) return;

                string? name = e.Label?.Trim();
                _route[e.Item].Name = string.IsNullOrEmpty(name) ? null : name;
                StreetViewLog.Log($"Route: renamed waypoint {e.Item + 1} to \"{_route[e.Item].Name ?? "(unnamed)"}\"");
                UpdateRouteLabel();
            };
            _btnClearRoute.Click += (s, e) =>
            {
                _route.Clear();
                _routeViewIndex = -1;
                UpdateRouteLabel();
                StreetViewLog.Log("Route: cleared");
            };
            _btnSaveRoute.Click += (s, e) => SaveRoute();
            _btnLoadRoute.Click += (s, e) => LoadRoute();
            _btnPrevWaypoint.Click += (s, e) => GoToWaypoint(_routeViewIndex - 1);
            _btnNextWaypoint.Click += (s, e) => GoToWaypoint(_routeViewIndex + 1);
            _btnCacheRoute.Click += (s, e) =>
            {
                if (_cachingRoute) { _routeCacheCts?.Cancel(); return; }
                if (_route.Count < 2) { SetStatus("Add at least two waypoints first."); return; }
                _ = CacheRouteAsync();
            };
            _btnAutoTour.Click += (s, e) =>
            {
                if (_touring) { _tourCts?.Cancel(); return; }
                if (_route.Count < 2) { SetStatus("Add at least two waypoints first."); return; }
                _ = AutoTourAsync();
            };

            _chkDebug.CheckedChanged += (s, e) => _lblDebug.Visible = _chkDebug.Checked;

            WireLookAround();
            Theme.Apply(this);
            UpdateRouteLabel();

            Load += (s, e) =>
            {
                if (double.TryParse(_txtLat.Text, NumberStyles.Float, CultureInfo.InvariantCulture, out double lat) &&
                    double.TryParse(_txtLng.Text, NumberStyles.Float, CultureInfo.InvariantCulture, out double lng))
                {
                    _ = LoadAsync(lat, lng, null);
                }
            };
        }

        // ---- Host-facing surface for AirSimStreetForm's embedded use ----
        // Lets a WinForms host (AirSimStreetForm) drive look-around/forward-back and read the HUD's
        // own stick state, showing this panel's live WPF surface DIRECTLY (Visible-toggled against the
        // host's normal video control, not captured into a bitmap) - full display quality, since
        // there's no capture/re-render step at all, at the cost of needing the host to swap Visible
        // rather than composite.
        [System.ComponentModel.Browsable(false)]
        [System.ComponentModel.DesignerSerializationVisibility(System.ComponentModel.DesignerSerializationVisibility.Hidden)]
        public double RotationX { get => _viewer.RotationX; set => _viewer.RotationX = value; }
        [System.ComponentModel.Browsable(false)]
        [System.ComponentModel.DesignerSerializationVisibility(System.ComponentModel.DesignerSerializationVisibility.Hidden)]
        public double RotationY { get => _viewer.RotationY; set => _viewer.RotationY = value; }
        [System.ComponentModel.Browsable(false)]
        [System.ComponentModel.DesignerSerializationVisibility(System.ComponentModel.DesignerSerializationVisibility.Hidden)]
        public double FieldOfViewDeg { get => _viewer.FieldOfView; set => _viewer.FieldOfView = value; }
        public double CurrentLat => _currentLat;
        public double CurrentLng => _currentLng;
        public double TrueHeadingDeg => GetTrueFacingHeading();

        // WPF-native stick/Detect/Lines overlay, composited by WPF directly on top of the live
        // panorama - see StreetHud.cs's own doc comment for why this exists instead of a WinForms
        // overlay control.
        public StreetHud Hud => _hud;

        public void StepForward() => MoveInFacingDirection(reverse: false);
        public void StepBack() => MoveInFacingDirection(reverse: true);

        // Renders the CURRENT 3D view into a plain GDI+ Bitmap via WPF's RenderTargetBitmap - used
        // ONLY to feed Detect/Lines' image analysis (YOLO/OpenCV need actual pixel data, not a live WPF
        // visual), NEVER for display. RenderTargetBitmap's capture of textured 3D content is visibly
        // softer than the live on-screen view (see StreetHud.cs's doc comment for why the DISPLAY path
        // avoids it entirely and shows this panel directly instead) - that doesn't matter here since
        // this bitmap is never shown to the user, only analyzed.
        public Bitmap? CaptureAnalysisFrame(Size target)
        {
            if (target.Width <= 0 || target.Height <= 0) return null;

            var wpfSize = new System.Windows.Size(target.Width, target.Height);
            _viewer.Measure(wpfSize);
            _viewer.Arrange(new System.Windows.Rect(wpfSize));
            _viewer.UpdateLayout();

            var rtb = new WpfImaging.RenderTargetBitmap(target.Width, target.Height, 96, 96, WpfMedia.PixelFormats.Pbgra32);
            rtb.Render(_viewer);

            var bmp = new Bitmap(target.Width, target.Height, PixelFormat.Format32bppRgb);
            BitmapData data = bmp.LockBits(new Rectangle(Point.Empty, target), ImageLockMode.WriteOnly, PixelFormat.Format32bppRgb);
            try { rtb.CopyPixels(System.Windows.Int32Rect.Empty, data.Scan0, data.Stride * target.Height, data.Stride); }
            finally { bmp.UnlockBits(data); }
            return bmp;
        }

        // Hides this panel's own nav/route toolbars, waypoint list and debug label - for a host
        // (AirSimStreetForm) that embeds just the panorama view inside its own toolbar/video area and
        // drives navigation via StepForward/StepBack/RotationX/Y/Hud instead. ReWorkbench's own Street
        // View tab never calls this, so its standalone nav/route UI is untouched.
        public void SetChromeVisible(bool visible)
        {
            _navToolbar.Visible = visible;
            _routeToolbar.Visible = visible;
            _routePanel.Visible = visible;
            _lblDebug.Visible = visible && _chkDebug.Checked;
        }

        // camera heading at click time (must be captured synchronously, on this thread, same
        // WPF-dispatcher-affinity reason LoadAsync captures priorityAngle before its own await).
        // insertAtSelection: false appends to the end ("+ Waypoint"); true inserts before whichever
        // row is selected in the list ("Insert Here"), or appends if nothing is selected.
        void AddWaypoint(bool insertAtSelection)
        {
            if (_currentPanoId == null)
            {
                SetStatus("Nothing loaded yet - Go somewhere first.");
                return;
            }

            var stop = new RouteStop
            {
                Lat = _currentLat, Lng = _currentLng, Heading = GetTrueFacingHeading(), PanoId = _currentPanoId
            };

            int selected = SelectedWaypointIndex();
            int insertAt = insertAtSelection && selected >= 0 ? selected : _route.Count;
            _route.Insert(insertAt, stop);
            _routeViewIndex = insertAt;
            UpdateRouteLabel();
            StreetViewLog.Log($"Route: {(insertAtSelection ? "inserted" : "added")} waypoint at index {insertAt} " +
                $"({stop.Lat},{stop.Lng} heading={stop.Heading:0}° pano={stop.PanoId})");
        }

        int SelectedWaypointIndex() => _lvWaypoints.SelectedIndices.Count > 0 ? _lvWaypoints.SelectedIndices[0] : -1;

        void GoToWaypoint(int index)
        {
            if (index < 0 || index >= _route.Count) return;
            _routeViewIndex = index;
            RouteStop stop = _route[index];
            UpdateRouteLabel();
            SetStatus($"Loading waypoint {index + 1}/{_route.Count}...");
            _ = LoadAsync(stop.Lat, stop.Lng, stop.PanoId, stop.Heading);
        }

        void UpdateRouteLabel()
        {
            void Apply()
            {
                _lblRoute.Text = _route.Count == 0
                    ? "Route: 0 waypoint(s)"
                    : $"Route: waypoint {_routeViewIndex + 1}/{_route.Count}";
                _btnPrevWaypoint.Enabled = _routeViewIndex > 0;
                _btnNextWaypoint.Enabled = _route.Count > 0 && _routeViewIndex + 1 < _route.Count;

                _lvWaypoints.BeginUpdate();
                _lvWaypoints.Items.Clear();
                for (int i = 0; i < _route.Count; i++)
                {
                    RouteStop s = _route[i];
                    var item = new ListViewItem(s.Name ?? $"Waypoint {i + 1}");
                    item.SubItems.Add($"{s.Lat:0.00000}, {s.Lng:0.00000}");
                    item.SubItems.Add($"{s.Heading:0}°");
                    item.SubItems.Add("▶");
                    item.Selected = i == _routeViewIndex;
                    _lvWaypoints.Items.Add(item);
                }
                _lvWaypoints.EndUpdate();
                if (_routeViewIndex >= 0 && _routeViewIndex < _route.Count) _lvWaypoints.EnsureVisible(_routeViewIndex);
            }

            if (InvokeRequired) BeginInvoke(Apply);
            else Apply();
        }

        // RouteStop uses plain public fields (not properties), so serialization needs IncludeFields -
        // JSON arrays preserve element order both ways, so saving _route (already order-preserving -
        // that's what the Move Up/Down buttons operate on) and loading it straight back into a fresh
        // List<RouteStop> reproduces the exact original add/reorder order, no extra bookkeeping needed.
        static readonly JsonSerializerOptions RouteJsonOptions = new() { IncludeFields = true, WriteIndented = true };

        void SaveRoute()
        {
            if (_route.Count == 0) { SetStatus("No waypoints to save."); return; }

            using var dlg = new SaveFileDialog { Filter = "Street View route (*.json)|*.json", FileName = "route.json" };
            if (dlg.ShowDialog(this) != DialogResult.OK) return;

            try
            {
                File.WriteAllText(dlg.FileName, JsonSerializer.Serialize(_route, RouteJsonOptions));
                SetStatus($"Saved {_route.Count} waypoint(s) to {Path.GetFileName(dlg.FileName)}.");
                StreetViewLog.Log($"Route: saved {_route.Count} waypoint(s) to {dlg.FileName}");
            }
            catch (Exception ex)
            {
                SetStatus($"Save failed: {ex.Message}");
                StreetViewLog.Log($"Route: save FAILED - {ex.GetType().Name}: {ex.Message}");
            }
        }

        void LoadRoute()
        {
            using var dlg = new OpenFileDialog { Filter = "Street View route (*.json)|*.json" };
            if (dlg.ShowDialog(this) != DialogResult.OK) return;

            try
            {
                List<RouteStop>? loaded = JsonSerializer.Deserialize<List<RouteStop>>(File.ReadAllText(dlg.FileName), RouteJsonOptions);
                if (loaded == null || loaded.Count == 0)
                {
                    SetStatus("File contained no waypoints.");
                    return;
                }

                _route.Clear();
                _route.AddRange(loaded);
                _routeViewIndex = 0;
                UpdateRouteLabel();
                SetStatus($"Loaded {_route.Count} waypoint(s) from {Path.GetFileName(dlg.FileName)}.");
                StreetViewLog.Log($"Route: loaded {_route.Count} waypoint(s) from {dlg.FileName}");
            }
            catch (Exception ex)
            {
                SetStatus($"Load failed: {ex.Message}");
                StreetViewLog.Log($"Route: load FAILED - {ex.GetType().Name}: {ex.Message}");
            }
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
                _viewer.RotationY = _dragStartRotY - dx;   // reversed per user preference
                _viewer.RotationX = _dragStartRotX - dy;
            };
        }

        void SetStatus(string text)
        {
            if (InvokeRequired) { BeginInvoke(() => _status.Text = text); return; }
            _status.Text = text;
        }

        async Task LoadAsync(double lat, double lng, string? knownPanoId, double? targetHeading = null)
        {
            if (_loading)
            {
                StreetViewLog.Log("LoadAsync: already loading, ignoring request");
                return;
            }
            _loading = true;
            _loadCts?.Cancel();
            var cts = new CancellationTokenSource();
            _loadCts = cts;
            CancellationToken ct = cts.Token;

            StreetViewLog.Log($"LoadAsync: start lat={lat}, lng={lng}, knownPanoId={knownPanoId ?? "(none)"}, mode={_accessMode}");
            SetStatus("Loading metadata...");
            var stopwatch = Stopwatch.StartNew();

            // everything below (including the GetFacingBearing() call right below) must stay inside
            // this try - it used to sit BEFORE the try/finally, so when it threw (see below) the
            // exception skipped `finally { _loading = false; }` entirely and left _loading stuck true
            // forever: every future Go/Forward/Back/AutoTour call would silently no-op with
            // "already loading, ignoring request" until the app was restarted.
            try
            {
                // must be read on the WPF-owning thread (LoadAsync is still running synchronously here,
                // pre-await) - _viewer.RotationX is a WPF DependencyProperty and reading it off that
                // thread throws "the calling thread cannot access this object because a different
                // thread owns it". This is exactly what was happening from AutoTourAsync: its own
                // awaits used ConfigureAwait(false), so by the 2nd+ hop AutoTourAsync itself had
                // drifted onto a thread-pool thread, and called LoadAsync (and this line) from there.
                // Demo.StreetView's Window1.xaml.cs avoided the single-call version of this by
                // capturing the facing angle before handing off to the background load.
                double priorityAngle = GetFacingBearing();

                PanoMetadata? meta = await StreetViewClient.FetchMetadataAsync(
                    lat, lng, Math.Max(_manualStepMeters, 30), _accessMode, knownPanoId, ct)
                    .ConfigureAwait(false);

                if (ct.IsCancellationRequested)
                {
                    StreetViewLog.Log("LoadAsync: cancelled after metadata fetch");
                    return;
                }

                if (meta == null)
                {
                    StreetViewLog.Log("LoadAsync: no metadata found - see log above for why");
                    SetStatus("No panorama found near that location.");
                    return;
                }

                StreetViewLog.Log($"LoadAsync: got pano {meta.PanoId}, {meta.Cols}x{meta.Rows} tile grid, {meta.Links.Count} link(s)");

                _currentPanoId = meta.PanoId;
                _currentLinks = meta.Links;
                _currentZoom = meta.Zoom;
                _currentCols = meta.Cols;
                _currentRows = meta.Rows;
                _currentLat = meta.Lat;
                _currentLng = meta.Lng;
                _currentHeading = meta.Heading;

                // jumping to a stored waypoint (Next/Prev WP) - reproduce its recorded camera heading
                // on the new pano rather than carrying over whatever direction was last being looked.
                double? targetRotY = targetHeading.HasValue
                    ? SolveRotationYForHeading(targetHeading.Value, meta.Heading)
                    : null;

                BeginInvoke(() =>
                {
                    _txtLat.Text = meta.Lat.ToString(CultureInfo.InvariantCulture);
                    _txtLng.Text = meta.Lng.ToString(CultureInfo.InvariantCulture);
                    BuildTileGridPlaceholders(meta.Cols, meta.Rows);
                    if (targetRotY.HasValue)
                    {
                        _viewer.RotationX = 0;
                        _viewer.RotationY = targetRotY.Value;
                    }
                });

                List<(int X, int Y)> order = StreetViewClient.BuildPriorityOrderedTileList(meta.Cols, meta.Rows, priorityAngle);

                int total = order.Count;
                int failed = 0;

                StreetViewLog.Log($"LoadAsync: downloading {total} tiles for {meta.PanoId}, all in parallel");
                SetStatus($"Downloading {total} tiles...");

                // decoded tiles are collected here instead of being assigned to _tileGrid's WPF
                // Image controls (and re-rendered) as each one lands. That per-tile "assign + re-
                // composite the whole 8000x4000px texture via RenderTargetBitmap" was the actual cost
                // - up to 4 full WPF layout+render passes per load (one per progress milestone) plus
                // ~128 BeginInvoke marshals, none of which matters once tiles are already on disk and
                // arrive in a handful of milliseconds. One assign-everything-then-render-once pass at
                // the end does the same visual result for a fraction of the WPF/UI-thread cost -
                // this is the difference between "loads quick" and "loads almost instant" for cached
                // panoramas.
                var results = new WpfMedia.ImageSource?[total];

                // one task per tile, launched all at once rather than throttled through a small
                // worker pool - SocketsHttpHandler has no per-host connection cap by default and
                // Google's tile endpoint has no trouble with this, so a fixed worker count was only
                // making loads slower for no reason.
                var workers = new Task[total];
                for (int i = 0; i < total; i++)
                {
                    (int tx, int ty) = order[i];
                    int idx = i;
                    workers[i] = Task.Run(async () =>
                    {
                        if (ct.IsCancellationRequested) return;

                        WpfMedia.ImageSource? src;
                        try
                        {
                            src = await StreetViewClient
                                .DownloadTileAsync(meta.PanoId, meta.Zoom, tx, ty, _accessMode, ct)
                                .ConfigureAwait(false);
                        }
                        catch (Exception ex) when (ex is not OperationCanceledException)
                        {
                            StreetViewLog.Log($"LoadAsync: tile {tx},{ty} threw {ex.GetType().Name}: {ex.Message}");
                            src = null;
                        }

                        if (ct.IsCancellationRequested) return;

                        if (src == null) { Interlocked.Increment(ref failed); return; }
                        results[idx] = src;   // frozen (DecodeImage calls Freeze()) - safe to hand off cross-thread
                    }, ct);
                }

                try { await Task.WhenAll(workers).ConfigureAwait(false); }
                catch (OperationCanceledException) { StreetViewLog.Log("LoadAsync: tile download cancelled"); }

                int completed = 0;
                for (int i = 0; i < total; i++) if (results[i] != null) completed++;
                StreetViewLog.Log($"LoadAsync: tile download done - {completed}/{total} ok, {failed} failed");

                stopwatch.Stop();
                long cachedBytes = SumCachedTileBytes(meta.PanoId, meta.Zoom);
                UpdateDebugInfo($"Load: {stopwatch.ElapsedMilliseconds}ms | Tiles: {completed} ok, {failed} failed of {total} | " +
                    $"Size: {FormatBytes(cachedBytes)} | Pano: {meta.PanoId} | Grid: {meta.Cols}x{meta.Rows} @ zoom {meta.Zoom} | Mode: {_accessMode}");

                if (!ct.IsCancellationRequested)
                {
                    BeginInvoke(() =>
                    {
                        for (int i = 0; i < total; i++)
                        {
                            WpfMedia.ImageSource? src = results[i];
                            if (src != null) SetTile(order[i].X, order[i].Y, src);
                        }
                        // Composited on a throwaway background thread instead of via RenderTexture()
                        // (still used by SetTile's placeholder grid above, and left untouched) - the
                        // composite is real, synchronous WPF render work (up to 8192x4096px for a 16x8
                        // grid), and deferring WHEN it runs on the main thread (an earlier fix) only
                        // controls scheduling order, not how long it blocks once it starts: WPF's
                        // Dispatcher can't preempt a Render() call mid-execution. Building a SEPARATE,
                        // disposable tile grid on its OWN STA thread (never touching _tileGrid, which the
                        // main thread also uses) means this can't race a later hop's own composite the
                        // way rendering the SHARED _tileGrid across multiple deferred turns did - each
                        // load gets its own private copy of `results`/`order` (already local to this
                        // LoadAsync call) and its own thread, nothing shared to corrupt. The finished
                        // bitmap is Frozen before crossing back, which is what makes it safe to read from
                        // the main thread at all.
                        int generation = ++_renderGeneration;
                        ComposeTextureOnBackgroundThread(meta.Cols, meta.Rows, results, order, bmp =>
                        {
                            BeginInvoke(() => { if (generation == _renderGeneration) _viewer.PanoramaImage = bmp; });
                        });
                        SetStatus(failed == 0
                            ? $"{meta.Links.Count} link(s) nearby."
                            : $"{meta.Links.Count} link(s) nearby ({failed} tile(s) failed - see StreetViewCache/log.txt).");
                    });
                }
            }
            catch (Exception ex)
            {
                StreetViewLog.Log($"LoadAsync FAILED: {ex.GetType().Name}: {ex.Message}{Environment.NewLine}{ex.StackTrace}");
                SetStatus($"Error: {ex.Message} (see StreetViewCache/log.txt)");
            }
            finally
            {
                _loading = false;
            }
        }

        // total on-disk size of a pano's cached tiles - read straight off disk rather than tracked
        // in-memory during download, since CacheOnly/already-cached tiles never go through the
        // "just downloaded N bytes" path at all and would otherwise be missed.
        static long SumCachedTileBytes(string panoId, int zoom)
        {
            string dir = Path.Combine(StreetViewClient.CacheRoot, "Tiles", zoom.ToString(CultureInfo.InvariantCulture), panoId);
            if (!Directory.Exists(dir)) return 0;

            long total = 0;
            foreach (string f in Directory.EnumerateFiles(dir, "*.jpg")) total += new FileInfo(f).Length;
            return total;
        }

        static string FormatBytes(long bytes) => bytes < 1024 * 1024
            ? $"{bytes / 1024.0:0.0} KB"
            : $"{bytes / 1024.0 / 1024.0:0.00} MB";

        void UpdateDebugInfo(string text)
        {
            if (InvokeRequired) { BeginInvoke(() => _lblDebug.Text = text); return; }
            _lblDebug.Text = text;
        }

        // inverse of GetTrueFacingHeading(): given a target compass heading and the newly-loaded
        // pano's own capture heading, solves for the RotationY that reproduces it. Derived from
        // GetFacingBearing() with RotationX=0 (pitch reset - waypoints don't carry pitch, only
        // heading): that reduces to rawBearing = (90 + RotationY) mod 360, and
        // trueHeading = (rawBearing + panoHeading + 180) mod 360, so
        // RotationY = (trueHeading - panoHeading - 270) mod 360.
        static double SolveRotationYForHeading(double targetHeadingDeg, double panoHeadingDeg)
        {
            double y = (targetHeadingDeg - panoHeadingDeg - 270.0) % 360.0;
            if (y < 0) y += 360.0;
            return y;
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

        // Bumped each time a new composite is kicked off (see ComposeTextureOnBackgroundThread's
        // caller) - guards against a slower-finishing OLDER hop's background composite overwriting a
        // newer one that happened to finish first, purely an ordering race (unlike the shared-state
        // corruption a previous, since-reverted attempt hit): both composites are independently correct,
        // this just makes sure the freshest one wins.
        int _renderGeneration;

        // Builds and renders a completely SEPARATE, throwaway tile-grid visual tree on its own STA
        // thread, rather than touching _tileGrid (which the main thread also owns and displays via
        // ReWorkbench's Street View tab). `results`/`order` are already local to the calling LoadAsync
        // invocation, so two overlapping loads each get their own private copies and their own thread -
        // nothing shared between them to race or corrupt. WPF elements are safe to construct and render
        // entirely within one background thread's own execution as long as nothing crosses back to
        // another thread while still mutable; Freeze() on the finished bitmap is what makes handing it
        // back to the UI thread (via onComplete) safe.
        static void ComposeTextureOnBackgroundThread(int cols, int rows, WpfMedia.ImageSource?[] results,
            List<(int X, int Y)> order, Action<WpfImaging.BitmapSource> onComplete)
        {
            var thread = new System.Threading.Thread(() =>
            {
                var tileGrid = new WpfControls.StackPanel { Orientation = WpfControls.Orientation.Vertical };
                for (int y = 0; y < rows; y++)
                {
                    var row = new WpfControls.StackPanel { Orientation = WpfControls.Orientation.Horizontal };
                    for (int x = 0; x < cols; x++) row.Children.Add(new WpfControls.Image());
                    tileGrid.Children.Add(row);
                }
                for (int i = 0; i < order.Count && i < results.Length; i++)
                {
                    WpfMedia.ImageSource? src = results[i];
                    if (src == null) continue;
                    (int x, int y) = order[i];
                    if (y >= tileGrid.Children.Count) continue;
                    var row = (WpfControls.StackPanel)tileGrid.Children[y];
                    if (x >= row.Children.Count) continue;
                    ((WpfControls.Image)row.Children[x]).Source = src;
                }

                int w = cols * TileSizePx, h = rows * TileSizePx;
                var canvas = new WpfControls.Canvas { Width = w, Height = h };
                canvas.Children.Add(tileGrid);
                canvas.Measure(new System.Windows.Size(w, h));
                canvas.Arrange(new System.Windows.Rect(new System.Windows.Size(w, h)));
                tileGrid.UpdateLayout();

                var bmp = new WpfImaging.RenderTargetBitmap(w, h, 96, 96, WpfMedia.PixelFormats.Pbgra32);
                bmp.Render(tileGrid);
                bmp.Freeze();
                onComplete(bmp);
            });
            thread.SetApartmentState(System.Threading.ApartmentState.STA);
            thread.IsBackground = true;
            thread.Start();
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

            PanoLink? best = StreetViewClient.PickLinkInDirection(_currentLinks, heading, _manualStepMeters);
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

        // walks every segment of the recorded route (waypoint[i] -> waypoint[i+1]), one real
        // street-view hop at a time via WalkAndCacheSegmentAsync, warming the disk cache for the
        // whole path - deliberately does NOT render into the viewer (that's what the earlier
        // prefetch-while-viewing attempt did, and it was too slow competing with the live pano's own
        // download); this is a pure background cache warm, so it can run full-tilt.
        async Task CacheRouteAsync()
        {
            _cachingRoute = true;
            _routeCacheCts = new CancellationTokenSource();
            CancellationToken ct = _routeCacheCts.Token;
            BeginInvoke(() => _btnCacheRoute.Text = "■ Stop Caching");

            var stopwatch = Stopwatch.StartNew();
            int totalPanos = 0, totalTiles = 0, totalFailed = 0;
            List<RouteStop> route = new(_route);   // snapshot - Clear Route mid-run shouldn't corrupt this pass

            try
            {
                for (int seg = 0; seg < route.Count - 1 && !ct.IsCancellationRequested; seg++)
                {
                    RouteStop from = route[seg];
                    RouteStop to = route[seg + 1];
                    SetStatus($"Caching route: segment {seg + 1}/{route.Count - 1}...");
                    StreetViewLog.Log($"CacheRoute: segment {seg + 1}/{route.Count - 1}, {from.Lat},{from.Lng} -> {to.Lat},{to.Lng}");

                    (int panos, int tiles, int failed) = await WalkAndCacheSegmentAsync(from, to, ct).ConfigureAwait(false);
                    totalPanos += panos;
                    totalTiles += tiles;
                    totalFailed += failed;
                }
            }
            catch (Exception ex) when (ex is not OperationCanceledException)
            {
                StreetViewLog.Log($"CacheRoute FAILED: {ex.GetType().Name}: {ex.Message}");
            }
            finally
            {
                stopwatch.Stop();
                string verb = ct.IsCancellationRequested ? "stopped" : "done";
                string summary = $"Route caching {verb} - {totalPanos} pano(s), {totalTiles} tile(s) cached " +
                    $"({totalFailed} failed) in {stopwatch.Elapsed.TotalSeconds:0.0}s.";
                StreetViewLog.Log("CacheRoute: " + summary);
                SetStatus(summary);
                UpdateDebugInfo($"Route cache: {stopwatch.ElapsedMilliseconds}ms | Panos: {totalPanos} | " +
                    $"Tiles: {totalTiles} ok, {totalFailed} failed | Mode: {_accessMode}");
                _cachingRoute = false;
                BeginInvoke(() => _btnCacheRoute.Text = "Cache Route ▶");
            }
        }

        // hops from waypoint `from` toward waypoint `to` one real linked panorama at a time (never
        // jumping the raw distance between them, however far apart the two points are), caching
        // every pano's full tile set along the way, until it's within arrival tolerance of `to` or
        // runs out of aligned links to follow.
        async Task<(int Panos, int Tiles, int Failed)> WalkAndCacheSegmentAsync(RouteStop from, RouteStop to, CancellationToken ct)
        {
            const int MaxHopsPerSegment = 200;       // safety cap against an unlinked/disconnected route
            const double ArrivalToleranceMeters = 8; // "close enough" to call the segment done

            int panos = 0, tiles = 0, failed = 0;
            double lat = from.Lat, lng = from.Lng;
            string? knownPanoId = from.PanoId;

            for (int hop = 0; hop < MaxHopsPerSegment && !ct.IsCancellationRequested; hop++)
            {
                PanoMetadata? meta = await StreetViewClient.FetchMetadataAsync(
                    lat, lng, Math.Max(_routeStepMeters, 30), _accessMode, knownPanoId, ct).ConfigureAwait(false);
                if (meta == null)
                {
                    StreetViewLog.Log($"CacheRoute: segment stalled - no pano near {lat},{lng}");
                    break;
                }

                var tileList = new List<(int X, int Y)>();
                for (int y = 0; y < meta.Rows; y++)
                    for (int x = 0; x < meta.Cols; x++)
                        tileList.Add((x, y));

                WpfMedia.ImageSource?[] results = await Task.WhenAll(tileList.Select(t => StreetViewClient
                    .DownloadTileAsync(meta.PanoId, meta.Zoom, t.X, t.Y, _accessMode, ct))).ConfigureAwait(false);

                panos++;
                tiles += results.Count(r => r != null);
                failed += results.Count(r => r == null);

                double distanceToTarget = StreetViewClient.DistanceMeters(meta.Lat, meta.Lng, to.Lat, to.Lng);
                StreetViewLog.Log($"CacheRoute: hop {hop} pano={meta.PanoId} dist-to-target={distanceToTarget:0}m");

                if (distanceToTarget <= ArrivalToleranceMeters || meta.PanoId == to.PanoId) break;

                double bearingToTarget = StreetViewClient.BearingDegrees(meta.Lat, meta.Lng, to.Lat, to.Lng);
                PanoLink? next = StreetViewClient.PickLinkInDirection(meta.Links, bearingToTarget, _routeStepMeters);
                if (next == null)
                {
                    StreetViewLog.Log("CacheRoute: segment stalled - no linked pano to continue toward target");
                    break;
                }

                lat = next.Lat;
                lng = next.Lng;
                knownPanoId = next.PanoId;
            }

            return (panos, tiles, failed);
        }

        // same hop-by-hop walk as WalkAndCacheSegmentAsync, but calls the real LoadAsync for every
        // hop instead of downloading silently - so each intermediate pano actually renders, giving a
        // "driving down the street" view, then pauses for _numDwellSeconds once it arrives at each
        // recorded waypoint (not at every intermediate hop - those just play through at whatever
        // pace loading them naturally takes).
        async Task AutoTourAsync()
        {
            _touring = true;
            _tourCts = new CancellationTokenSource();
            CancellationToken ct = _tourCts.Token;
            BeginInvoke(() => _btnAutoTour.Text = "■ Stop Tour");

            List<RouteStop> route = new(_route);   // snapshot - Clear Route mid-tour shouldn't corrupt this pass
            const int MaxHopsPerSegment = 200;
            const double ArrivalToleranceMeters = 8;

            // NOTE: every await in this method deliberately does NOT use ConfigureAwait(false) - this
            // method is invoked directly from a Button.Click handler on the UI thread, and each
            // LoadAsync call below starts with a synchronous read of _viewer.RotationX/Y (a WPF
            // DependencyProperty, thread-affine). Without capturing the UI thread's
            // SynchronizationContext via a plain `await`, the 2nd+ iteration of the hop loop would
            // resume on a thread-pool thread and crash calling LoadAsync from there - which is
            // exactly what was happening: it threw before LoadAsync's own try/finally, so _loading
            // never reset, and every subsequent Go/Forward/Back/Auto Tour call silently no-op'd with
            // "already loading, ignoring request" for the rest of the session.
            try
            {
                SetStatus("Auto Tour: starting...");
                await LoadAsync(route[0].Lat, route[0].Lng, route[0].PanoId, route[0].Heading);
                await DwellAsync(ct);

                for (int seg = 0; seg < route.Count - 1 && !ct.IsCancellationRequested; seg++)
                {
                    RouteStop to = route[seg + 1];
                    SetStatus($"Auto Tour: segment {seg + 1}/{route.Count - 1}...");

                    double startDist = StreetViewClient.DistanceMeters(_currentLat, _currentLng, to.Lat, to.Lng);
                    StreetViewLog.Log($"AutoTour: segment {seg + 1}/{route.Count - 1} start - " +
                        $"from ({_currentLat},{_currentLng}) pano={_currentPanoId} to ({to.Lat},{to.Lng}) pano={to.PanoId}, " +
                        $"distance={startDist:0}m, {_currentLinks.Count} link(s) available, arrival tolerance={ArrivalToleranceMeters}m");

                    int hopsTaken = 0;
                    for (int hop = 0; hop < MaxHopsPerSegment && !ct.IsCancellationRequested; hop++)
                    {
                        double distanceToTarget = StreetViewClient.DistanceMeters(_currentLat, _currentLng, to.Lat, to.Lng);
                        if (distanceToTarget <= ArrivalToleranceMeters)
                        {
                            StreetViewLog.Log($"AutoTour: hop {hop} - within arrival tolerance ({distanceToTarget:0}m), segment done");
                            break;
                        }
                        if (_currentPanoId == to.PanoId)
                        {
                            StreetViewLog.Log($"AutoTour: hop {hop} - already at target pano {to.PanoId}, segment done");
                            break;
                        }

                        double bearingToTarget = StreetViewClient.BearingDegrees(_currentLat, _currentLng, to.Lat, to.Lng);
                        PanoLink? next = StreetViewClient.PickLinkInDirection(_currentLinks, bearingToTarget, _routeStepMeters);
                        if (next == null)
                        {
                            StreetViewLog.Log($"AutoTour: hop {hop} - segment stalled, no linked pano toward target " +
                                $"(bearing={bearingToTarget:0}°, {_currentLinks.Count} link(s) available, distance={distanceToTarget:0}m)");
                            break;
                        }

                        StreetViewLog.Log($"AutoTour: hop {hop} - moving toward bearing {bearingToTarget:0}° " +
                            $"(distance={distanceToTarget:0}m) via link {next.PanoId} ({next.Description})");
                        await LoadAsync(next.Lat, next.Lng, next.PanoId);
                        hopsTaken++;
                    }

                    StreetViewLog.Log($"AutoTour: segment {seg + 1}/{route.Count - 1} - {hopsTaken} hop(s) taken");

                    if (ct.IsCancellationRequested) break;

                    // snap to the waypoint's own recorded heading and pause there, whether or not the
                    // hop-walk above landed exactly on it (ArrivalTolerance means it might be close but not exact)
                    await LoadAsync(to.Lat, to.Lng, to.PanoId, to.Heading);
                    SetStatus($"Auto Tour: at waypoint {seg + 2}/{route.Count}, pausing...");
                    await DwellAsync(ct);
                }
            }
            catch (Exception ex) when (ex is not OperationCanceledException)
            {
                StreetViewLog.Log($"AutoTour FAILED: {ex.GetType().Name}: {ex.Message}");
            }
            finally
            {
                _touring = false;
                SetStatus(ct.IsCancellationRequested ? "Auto Tour stopped." : "Auto Tour complete.");
                BeginInvoke(() => _btnAutoTour.Text = "Auto Tour ▶");
            }
        }

        async Task DwellAsync(CancellationToken ct)
        {
            try { await Task.Delay(TimeSpan.FromSeconds(_dwellSeconds), ct).ConfigureAwait(false); }
            catch (OperationCanceledException) { }
        }
    }
}
