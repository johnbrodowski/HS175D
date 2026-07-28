using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Globalization;
using System.IO;
using System.Linq;
using System.Net;
using System.Net.Http;
using System.Text.RegularExpressions;
using System.Threading;
using System.Threading.Tasks;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Media.Media3D;
using GMap.NET;

namespace Demo.StreetView
{
    /// <summary>
    ///     Interaction logic for Window1.xaml
    /// </summary>
    public partial class Window1 : Window
    {
        BackgroundWorker loader = new BackgroundWorker();
        StackPanel buff = new StackPanel();

        string _currentPanoId;
        List<PanoLink> _currentLinks = new List<PanoLink>();
        int _currentZoom = 4;
        int _currentCols = 13;
        int _currentRows = 6;
        double _currentLat;
        double _currentLng;
        double _currentHeading;
        double _stepDistanceMeters = 50;

        // raw texture-space facing angle, captured on the UI thread right before each load starts
        // (Viewer.RotationX/Y/Z can't be read from loader_DoWork's background thread) - used only
        // to prioritize which tiles download first, not for navigation, so it doesn't need the
        // heading correction MoveInFacingDirection applies
        double _priorityAngleDeg;
        AccessMode _accessMode = AccessMode.ServerAndCache;

        static readonly (double Lat, double Lng) DefaultLocation = (42.597413, -86.068129);
        const string LastLocationFile = "last_location.txt";

        // one shared, long-lived HttpClient (creating one per request exhausts sockets under load) -
        // fully async, so waiting on network I/O never occupies a thread pool thread the way the
        // old HttpWebRequest + nested Task.Run/Wait combination did
        static readonly HttpClient SharedHttpClient = CreateHttpClient();

        static HttpClient CreateHttpClient()
        {
            HttpClient client = new HttpClient();
            client.DefaultRequestHeaders.UserAgent.ParseAdd("Opera/9.62 (Windows NT 5.1; U; en) Presto/2.1.1");
            client.DefaultRequestHeaders.Referrer =
                new Uri(string.Format("http://maps.{0}/", GMap.NET.MapProviders.GoogleMapProvider.Instance.Server));
            return client;
        }

        public Window1()
        {
            InitializeComponent();
            Viewer.MouseLeftButtonDown += Viewer_MouseLeftButtonDown;
            Viewer.MouseMove += Viewer_MouseMove;

            buff.Orientation = Orientation.Vertical;

            // removes white lines between tiles!
            SetValue(RenderOptions.EdgeModeProperty, EdgeMode.Aliased);

            loader.DoWork += loader_DoWork;
            loader.ProgressChanged += loader_ProgressChanged;
            loader.RunWorkerCompleted += loader_RunWorkerCompleted;
            loader.WorkerReportsProgress = true;

            comboBoxAccessMode.ItemsSource = Enum.GetValues(typeof(AccessMode));
            comboBoxAccessMode.SelectedItem = _accessMode;
        }

        void loader_RunWorkerCompleted(object sender, RunWorkerCompletedEventArgs e)
        {
            if (e.Error != null)
            {
                // accessing e.Result after an unhandled exception in DoWork rethrows it -
                // so this has to be checked first, or a single flaky tile takes down the whole app
                Title = "Demo.StreetView, load failed: " + e.Error.Message;
                return;
            }

            if (e.Result is string error)
            {
                Title = "Demo.StreetView, " + error;
                return;
            }

            RenderPanoramaTexture();

            Title = "Demo.StreetView, enjoy! ;}";

            // remember exactly where we ended up (the snapped pano position, not the raw input)
            // so the app resumes here next time instead of always starting from the hardcoded default
            textBoxLat.Text = _currentLat.ToString(CultureInfo.InvariantCulture);
            textBoxLng.Text = _currentLng.ToString(CultureInfo.InvariantCulture);
            SaveStartLocation(_currentLat, _currentLng);
        }

        // flattens the tile grid (buff) into the bitmap the 3D viewer actually displays. Pulled out
        // so it can be called repeatedly while tiles are still arriving, not just once at the very
        // end - re-rendering every ~200ms as tiles land (see loader_ProgressChanged) is what makes
        // loading feel progressive instead of "nothing, then everything at once".
        Canvas _renderCanvas;

        void RenderPanoramaTexture()
        {
            // buff is reused across every load, not recreated - reparenting it into a fresh Canvas
            // and doing a full Measure/Arrange pass on every single progressive render was pure
            // waste once it's already correctly parented. Only redo that setup when it's actually
            // needed: the very first render, or when a new panorama's grid size differs.
            bool needsSetup = _renderCanvas == null || !ReferenceEquals(buff.Parent, _renderCanvas) ||
                               (int)_renderCanvas.Width != 512 * _currentCols ||
                               (int)_renderCanvas.Height != 512 * _currentRows;

            if (needsSetup)
            {
                if (buff.Parent is Panel oldParent)
                {
                    oldParent.Children.Remove(buff);
                }

                _renderCanvas = new Canvas();
                _renderCanvas.Children.Add(buff);
                _renderCanvas.Width = 512 * _currentCols;
                _renderCanvas.Height = 512 * _currentRows;

                _renderCanvas.Measure(new Size((int)_renderCanvas.Width, (int)_renderCanvas.Height));
                _renderCanvas.Arrange(new Rect(new Size((int)_renderCanvas.Width, (int)_renderCanvas.Height)));
            }

            buff.UpdateLayout();

            int height = (int)_renderCanvas.ActualHeight;
            int width = (int)_renderCanvas.ActualWidth;

            RenderTargetBitmap renderTargetBitmap =
                new RenderTargetBitmap(width, height, 96, 96, PixelFormats.Pbgra32);
            renderTargetBitmap.Render(buff);

            Viewer.PanoramaImage = renderTargetBitmap;

            // _currentHeading changes with every new panorama, so the compass needs refreshing
            // here too, not just while actively dragging the view
            UpdateCompass();
        }

        static (double Lat, double Lng) LoadStartLocation()
        {
            try
            {
                if (File.Exists(LastLocationFile))
                {
                    string[] parts = File.ReadAllText(LastLocationFile).Split(',');
                    if (parts.Length == 2 &&
                        double.TryParse(parts[0], NumberStyles.Float, CultureInfo.InvariantCulture, out double lat) &&
                        double.TryParse(parts[1], NumberStyles.Float, CultureInfo.InvariantCulture, out double lng))
                    {
                        return (lat, lng);
                    }
                }
            }
            catch
            {
                // fall through to the default below
            }

            return DefaultLocation;
        }

        static void SaveStartLocation(double lat, double lng)
        {
            try
            {
                File.WriteAllText(LastLocationFile,
                    lat.ToString(CultureInfo.InvariantCulture) + "," + lng.ToString(CultureInfo.InvariantCulture));
            }
            catch
            {
                // best effort - failing to persist shouldn't break navigation
            }
        }

        void ButtonGo_Click(object sender, RoutedEventArgs e)
        {
            if (loader.IsBusy)
            {
                return;
            }

            if (double.TryParse(textBoxLat.Text, NumberStyles.Float, CultureInfo.InvariantCulture, out double lat) &&
                double.TryParse(textBoxLng.Text, NumberStyles.Float, CultureInfo.InvariantCulture, out double lng))
            {
                Title = "Demo.StreetView, please wait, loading new location...";
                buff.Children.Clear();
                _priorityAngleDeg = GetFacingBearing();
                loader.RunWorkerAsync((lat, lng, (string)null));
            }
        }

        void TextBoxStepDistance_TextChanged(object sender, TextChangedEventArgs e)
        {
            if (double.TryParse(textBoxStepDistance.Text, NumberStyles.Float, CultureInfo.InvariantCulture,
                    out double meters))
            {
                _stepDistanceMeters = Math.Clamp(meters, 5.0, 200.0);
            }
        }

        void ComboBoxAccessMode_SelectionChanged(object sender, SelectionChangedEventArgs e)
        {
            if (comboBoxAccessMode.SelectedItem is AccessMode mode)
            {
                _accessMode = mode;
            }
        }

        void ButtonForward_Click(object sender, RoutedEventArgs e)
        {
            MoveInFacingDirection();
        }

        void ButtonBack_Click(object sender, RoutedEventArgs e)
        {
            MoveInFacingDirection(reverse: true);
        }

        // north-up compass: the ring stays fixed, the needle rotates to the current true heading.
        // RotateTransform's Angle is clockwise in WPF, which already matches compass convention
        // (0=N, 90=E, 180=S, 270=W), so the heading value can be used directly with no conversion.
        void UpdateCompass()
        {
            double heading = GetTrueFacingHeading();
            CompassNeedleRotation.Angle = heading;
            textBlockHeading.Text = heading.ToString("0") + "°";
        }

        Vector RotationVector;
        Point DownPoint;

        void Viewer_MouseMove(object sender, MouseEventArgs e)
        {
            if (e.LeftButton == MouseButtonState.Released)
                return;
            Vector Offset = Point.Subtract(e.GetPosition(Viewer), DownPoint) * 0.25;

            Viewer.RotationY = RotationVector.Y + Offset.X;
            Viewer.RotationX = RotationVector.X - Offset.Y;

            UpdateCompass();
        }

        void Viewer_MouseLeftButtonDown(object sender, MouseButtonEventArgs e)
        {
            if (e.ClickCount == 2)
            {
                MoveInFacingDirection();
                return;
            }

            DownPoint = e.GetPosition(Viewer);
            RotationVector.X = Viewer.RotationX;
            RotationVector.Y = Viewer.RotationY;
            Cursor = Cursors.SizeAll;
        }

        // how far off "straight ahead" a candidate pano is allowed to be and still count as
        // "continuing the road" - wide enough to follow a curve, narrow enough to not cut across
        // to an unrelated branch (e.g. a park entrance) just because it happens to align better
        const double FacingBearingTolerance = 70.0;

        // GetFacingBearing() returns an angle in this panorama's own raw texture space, where 0
        // means "column 0" - not compass north. Each panorama's column 0 actually points toward
        // its own capture heading (_currentHeading), so that has to be added back in to get a true
        // compass bearing that's comparable to link.Bearing (which is already a real compass
        // bearing, computed from lat/lng independent of any texture orientation).
        //
        // The +180 corrects a fixed (rotation-independent) reversal: double-clicking whatever was
        // dead ahead on screen was consistently moving to whatever was directly behind instead, for
        // every facing direction - the signature of a constant offset rather than a sign error in
        // the rotation math itself (which would vary depending on which way you were facing, not
        // stay a clean reversal every time). This is also the value the compass needle displays.
        double GetTrueFacingHeading()
        {
            double heading = (GetFacingBearing() + _currentHeading + 180.0) % 360.0;
            if (heading < 0)
            {
                heading += 360.0;
            }

            return heading;
        }

        // moves to whichever nearby panorama best continues in the direction the camera is
        // currently facing (or the opposite direction, for the Back button/reverse), instead of
        // requiring a specific link to be clicked. Picking purely by closest bearing match
        // (ignoring distance) tends to cut across curves onto whichever branch happens to point
        // straighter - e.g. jumping straight out a park's entrance instead of following the loop
        // road around it. Preferring whichever roughly-aligned candidate is closest to the
        // requested step distance keeps it following the road you're actually on.
        void MoveInFacingDirection(bool reverse = false)
        {
            if (loader.IsBusy || _currentLinks.Count == 0)
            {
                return;
            }

            double heading = GetTrueFacingHeading();
            if (reverse)
            {
                heading = (heading + 180.0) % 360.0;
            }

            List<PanoLink> aligned = _currentLinks
                .Where(l => AngularDifference(heading, l.Bearing) <= FacingBearingTolerance)
                .ToList();

            PanoLink best = aligned.Count > 0
                ? aligned.OrderBy(l => Math.Abs(l.Distance - _stepDistanceMeters)).First()
                : _currentLinks.OrderBy(l => AngularDifference(heading, l.Bearing)).First();

            Title = reverse
                ? "Demo.StreetView, please wait, moving back down the street..."
                : "Demo.StreetView, please wait, moving down the street...";
            buff.Children.Clear();
            _priorityAngleDeg = GetFacingBearing();
            loader.RunWorkerAsync((best.Lat, best.Lng, best.PanoId));
        }

        // the panorama sphere (not the camera) is what actually rotates as you drag - so to find
        // the compass heading currently centered on screen, we take the camera's fixed look
        // direction and rotate it by the inverse of the sphere's current rotation, landing back
        // in the sphere's own texture space where GetTextureCoordinate's u=0 is due north
        double GetFacingBearing()
        {
            Quaternion q = new Quaternion(new Vector3D(1, 0, 0), Viewer.RotationX) *
                           new Quaternion(new Vector3D(0, 1, 0), Viewer.RotationY) *
                           new Quaternion(new Vector3D(0, 0, 1), Viewer.RotationZ);
            q.Invert();

            Matrix3D m = Matrix3D.Identity;
            m.Rotate(q);
            Vector3D facing = m.Transform(new Vector3D(0, 0, 1));

            double t = Math.Atan2(facing.Z, facing.X);
            if (t < 0)
            {
                t += 2 * Math.PI;
            }

            return t / (2 * Math.PI) * 360.0;
        }

        static double AngularDifference(double a, double b)
        {
            double diff = Math.Abs(a - b) % 360.0;
            return diff > 180.0 ? 360.0 - diff : diff;
        }

        private void Viewer_MouseLeftButtonUp(object sender, MouseButtonEventArgs e)
        {
            Cursor = Cursors.Arrow;
        }

        int _tilesCompletedThisLoad;
        DateTime _lastProgressiveRender;

        // a full re-render is a real cost - rasterizing the whole panorama texture (up to several
        // thousand pixels wide) is not cheap, and a time-based throttle can still fire dozens of
        // times over a slow/large load and grind the UI thread to a halt (this is what made the
        // previous version unusable). Capping the total number of progressive renders per load,
        // regardless of tile count or how long it takes, bounds that cost to a small constant.
        const int MaxProgressiveRenders = 3;

        // when everything's already cached, tiles can all complete within a handful of
        // milliseconds of each other - the milestone checks below would still fire, but doing 3
        // expensive intermediate re-renders back to back, each superseded before it could even be
        // seen, is pure waste. This minimum gap means a fully-cached load naturally collapses down
        // to just the one final render, which is the fastest possible path, while a real network
        // load (where tiles are naturally spaced out) still gets its progressive updates.
        static readonly TimeSpan MinRenderGap = TimeSpan.FromMilliseconds(350);

        void loader_ProgressChanged(object sender, ProgressChangedEventArgs e)
        {
            if (e.ProgressPercentage == 100)
            {
                Pass p = e.UserState as Pass;

                Title = "Demo.StreetView, please wait on first time loading: " + p.X + "|" + p.Y +
                        " of " + _currentCols;

                // rows are pre-built in order before any tile downloads land, so row y is always at index y
                StackPanel row = (StackPanel)buff.Children[p.Y];
                ((Image)row.Children[p.X]).Source = p.src;

                _tilesCompletedThisLoad++;
                int total = _currentCols * _currentRows;
                int milestone = Math.Max(1, total / (MaxProgressiveRenders + 1));

                DateTime now = DateTime.UtcNow;
                if (_tilesCompletedThisLoad % milestone == 0 && now - _lastProgressiveRender >= MinRenderGap)
                {
                    _lastProgressiveRender = now;
                    RenderPanoramaTexture();
                }
            }
            else if (e.ProgressPercentage == 0)
            {
                Title = "Demo.StreetView, please wait on first time loading: zooming...";

                StackPanel ph = new StackPanel();
                ph.Orientation = Orientation.Horizontal;

                // placeholders so out-of-order (parallel) tile completions can be dropped straight into the right slot
                for (int x = 0; x < _currentCols; x++)
                {
                    ph.Children.Add(new Image());
                }

                buff.Children.Add(ph);
            }
        }

        void loader_DoWork(object sender, DoWorkEventArgs e)
        {
            var (lat, lng, knownPanoId) = ((double, double, string))e.Argument;

            AccessMode mode = _accessMode;
            PanoMetadata meta = null;

            // moving via a link (double-click, forward/back) already tells us exactly which pano
            // we're headed to - so a cache hit here skips the network round trip entirely, not just
            // for tiles but for the "where do I go next" lookup too
            if (knownPanoId != null && mode != AccessMode.ServerOnly)
            {
                meta = TryLoadMetadataCache(knownPanoId);
            }

            if (meta == null && mode != AccessMode.CacheOnly)
            {
                // the search radius passed to Google needs to be at least as big as the step
                // distance, or a farther-away pano (e.g. a park entrance) can never enter the list
                meta = FetchPanoMetadata(lat, lng, Math.Max(_stepDistanceMeters, 30));
                if (meta != null)
                {
                    // save even in ServerOnly - same "force refresh but keep the cache up to date"
                    // behavior tile downloads already use
                    SaveMetadataCache(meta);
                }
            }

            if (meta == null)
            {
                e.Result = mode == AccessMode.CacheOnly
                    ? "Not cached yet - switch to Server or Both to visit this location first."
                    : "No panorama found near that location.";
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
            _tilesCompletedThisLoad = 0;
            _lastProgressiveRender = DateTime.MinValue;

            string panoId = meta.PanoId;
            int zoom = meta.Zoom;
            int rows = meta.Rows;
            int cols = meta.Cols;

            string dir = "Tiles\\" + zoom + "\\" + panoId;
            if (!Directory.Exists(dir))
            {
                Directory.CreateDirectory(dir);
            }

            // build every row up-front, in order, so tiles finishing out of order (parallel downloads)
            // still land in the right place - loader_ProgressChanged relies on row y being at index y
            for (int y = 0; y < rows; y++)
            {
                loader.ReportProgress(0);
            }

            // load whatever's roughly in front of the camera first, so the progressive re-render in
            // loader_ProgressChanged fills in the visible area before the tiles behind/beside you
            List<(int X, int Y)> orderedTiles = BuildPriorityOrderedTileList(cols, rows, _priorityAngleDeg);

            const int WorkerCount = 8;
            int nextIndex = -1;

            // a small pool of workers pulling from a pre-sorted list, rather than firing off all
            // 128 downloads at once behind a semaphore - a semaphore only bounds *how many* run
            // concurrently, not *which* ones get in first, so it can't guarantee priority order.
            // Workers always pull whatever's next in the sorted list, so priority order is exact
            // regardless of how fast any individual download happens to complete.
            Task[] workers = new Task[Math.Min(WorkerCount, orderedTiles.Count)];
            for (int w = 0; w < workers.Length; w++)
            {
                workers[w] = Task.Run(async () =>
                {
                    int i;
                    while ((i = Interlocked.Increment(ref nextIndex)) < orderedTiles.Count)
                    {
                        (int tx, int ty) = orderedTiles[i];
                        await DownloadTileAsync(panoId, zoom, tx, ty).ConfigureAwait(false);
                    }
                });
            }

            // this blocks only loader_DoWork's own dedicated background thread, not a pool
            // thread - every individual download below is truly async (no thread occupied while
            // waiting on network I/O), so there's no thread-pool starvation risk here. This is
            // still a belt-and-braces cap so the load - and therefore loader.IsBusy - can never
            // hang forever no matter what goes wrong.
            if (!Task.WhenAll(workers).Wait(TimeSpan.FromMinutes(5)))
            {
                e.Result = "Timed out waiting for tiles - Google may be throttling requests, try again shortly.";
            }

            // deliberately no GC.Collect() here - forcing a blocking full collection after every
            // single load is expensive and, once this is embedded in a larger app, would stall
            // unrelated work too. Let the GC decide when it actually needs to run.
        }

        // orders tiles by distance from whichever column is roughly under the camera right now
        // (horizontally weighted more heavily than vertically, since "in front of you" is mostly
        // about which way you're turned rather than up/down)
        static List<(int X, int Y)> BuildPriorityOrderedTileList(int cols, int rows, double facingAngleDeg)
        {
            int centerCol = ((int)(facingAngleDeg / 360.0 * cols) % cols + cols) % cols;
            int centerRow = rows / 2;

            List<(int X, int Y)> tiles = new List<(int X, int Y)>(cols * rows);
            for (int y = 0; y < rows; y++)
            {
                for (int x = 0; x < cols; x++)
                {
                    tiles.Add((x, y));
                }
            }

            return tiles
                .OrderBy(t => CircularColumnDistance(t.X, centerCol, cols) * 2 + Math.Abs(t.Y - centerRow))
                .ToList();
        }

        static int CircularColumnDistance(int x, int centerCol, int cols)
        {
            int d = Math.Abs(x - centerCol);
            return Math.Min(d, cols - d);
        }

        async Task DownloadTileAsync(string panoId, int zoom, int x, int y)
        {
            Pass p = new Pass { X = x, Y = y };

            string fl = "Tiles\\" + zoom + "\\" + panoId + "\\img_" + x + "_" + y + ".jpg";

            AccessMode mode = _accessMode;
            bool allowCacheRead = mode != AccessMode.ServerOnly;
            bool allowServer = mode != AccessMode.CacheOnly;

            if (allowCacheRead && File.Exists(fl))
            {
                using (Stream s = File.OpenRead(fl))
                {
                    p.src = FromStream(s);
                }

                if (p.src == null)
                {
                    // the cached file exists but won't decode - almost certainly left behind by
                    // an interrupted write (process killed, disk full, etc). File.Exists alone
                    // isn't enough to trust a cache entry; without this it stays permanently
                    // stuck blank until someone finds and deletes the cache folder by hand.
                    TryDeleteFile(fl);
                }
            }

            if (p.src == null && allowServer)
            {
                string url = string.Format(
                    "https://cbk{0}.{5}/cbk?output=tile&panoid={1}&zoom={2}&x={3}&y={4}&cb_client=maps_sv",
                    (x + 2 * y) % 3,
                    panoId,
                    zoom,
                    x,
                    y,
                    GMap.NET.MapProviders.GoogleMapProvider.Instance.Server);

                // a handful of tiles occasionally fail under concurrent load - one retry clears
                // most of them up, and if it still fails we just leave that tile blank instead
                // of taking down the whole load (SaveImg would throw on a null source)
                ImageSource src = await GetAsync(url).ConfigureAwait(false);
                if (src == null)
                {
                    src = await GetAsync(url).ConfigureAwait(false);
                }

                if (src != null)
                {
                    p.src = src;

                    try
                    {
                        SaveImg(src, fl);
                    }
                    catch
                    {
                        // failing to persist to disk shouldn't lose a tile we already have in
                        // memory and are about to display - just skip caching it this time
                    }
                }
            }

            loader.ReportProgress(100, p);
        }

        // writes to a temp file and only moves it into place once the encode fully succeeds, so an
        // interrupted write (exception mid-encode, process killed, disk full) can never leave a
        // truncated/corrupt file sitting at the real cache path - that's what was silently
        // poisoning individual tiles permanently until the whole cache folder got deleted by hand
        void SaveImg(ImageSource src, string file)
        {
            string tempFile = file + ".tmp";
            try
            {
                using (Stream s = File.Create(tempFile))
                {
                    JpegBitmapEncoder e = new JpegBitmapEncoder();
                    e.Frames.Add(BitmapFrame.Create(src as BitmapSource));
                    e.Save(s);
                }

                File.Move(tempFile, file, true);
            }
            catch
            {
                TryDeleteFile(tempFile);
                throw;
            }
        }

        static void TryDeleteFile(string path)
        {
            try
            {
                File.Delete(path);
            }
            catch
            {
                // best effort - a leftover bad file will just get retried/overwritten next time
            }
        }

        private void Window_Loaded(object sender, RoutedEventArgs e)
        {
            (double lat, double lng) = LoadStartLocation();
            textBoxLat.Text = lat.ToString(CultureInfo.InvariantCulture);
            textBoxLng.Text = lng.ToString(CultureInfo.InvariantCulture);

            buff.Children.Clear();
            _priorityAngleDeg = GetFacingBearing();
            loader.RunWorkerAsync((lat, lng, (string)null));
        }

        ImageSource FromStream(Stream stream)
        {
            ImageSource ret = null;
            if (stream != null)
            {
                {
                    // try png decoder
                    try
                    {
                        JpegBitmapDecoder bitmapDecoder = new JpegBitmapDecoder(stream,
                            BitmapCreateOptions.PreservePixelFormat,
                            BitmapCacheOption.OnLoad);
                        ImageSource m = bitmapDecoder.Frames[0];

                        if (m != null)
                        {
                            ret = m;
                        }
                    }
                    catch
                    {
                        ret = null;
                    }

                    // try jpeg decoder
                    if (ret == null)
                    {
                        try
                        {
                            stream.Seek(0, SeekOrigin.Begin);

                            PngBitmapDecoder bitmapDecoder = new PngBitmapDecoder(stream,
                                BitmapCreateOptions.PreservePixelFormat,
                                BitmapCacheOption.OnLoad);
                            ImageSource m = bitmapDecoder.Frames[0];

                            if (m != null)
                            {
                                ret = m;
                            }
                        }
                        catch
                        {
                            ret = null;
                        }
                    }
                }
            }

            // BitmapCacheOption.OnLoad forces the decode to happen immediately, but does NOT make
            // the result safe to hand to another thread on its own - it must be explicitly frozen
            // for that (this is what makes it safe to decode here and use it from the UI thread,
            // and now to cross from GetAsync's I/O completion thread to whatever thread await
            // resumes on)
            if (ret != null && ret.CanFreeze)
            {
                ret.Freeze();
            }

            return ret;
        }

        // fully async fetch with a per-request cancellation timeout - deliberately not a blocking
        // wrapper around a synchronous call. A prior version wrapped HttpWebRequest in a nested
        // Task.Run + Task.Wait to bound its runtime, which starved the thread pool once enough
        // tiles were downloading concurrently (each blocked wait held a pool thread hostage while
        // needing another pool thread to make progress) - tiles were silently "timing out" even
        // though the network was fine the whole time. Awaiting real async I/O never occupies a
        // thread while the request is in flight, so that failure mode can't happen here.
        async Task<ImageSource> GetAsync(string url)
        {
            try
            {
                using (CancellationTokenSource cts = new CancellationTokenSource(TimeSpan.FromSeconds(12)))
                using (HttpResponseMessage response = await SharedHttpClient
                           .GetAsync(url, HttpCompletionOption.ResponseHeadersRead, cts.Token)
                           .ConfigureAwait(false))
                {
                    if (!response.IsSuccessStatusCode)
                    {
                        return null;
                    }

                    byte[] bytes = await response.Content.ReadAsByteArrayAsync().ConfigureAwait(false);
                    using (MemoryStream ms = new MemoryStream(bytes))
                    {
                        return FromStream(ms);
                    }
                }
            }
            catch
            {
                return null;
            }
        }

        static readonly Regex PanoEntryRegex = new Regex(
            "\\[2,\"(?<id>[a-zA-Z0-9_-]{20,30})\"\\],null,\\[\\[null,null,(?<lat>-?\\d+\\.\\d+),(?<lng>-?\\d+\\.\\d+)",
            RegexOptions.Compiled);

        // the self-panorama's own [heading,pitch,roll] triplet - distinct block from PanoEntryRegex,
        // which only ever matches link entries (this one anchors on the "[[1]," prefix that only
        // appears once, at the very start of the response, for the panorama actually being loaded)
        static readonly Regex SelfHeadingRegex = new Regex(
            "\\[\\[1\\],\\[\\[null,null,-?\\d+\\.\\d+,-?\\d+\\.\\d+\\],\\[-?\\d+\\.\\d+,null,-?\\d+\\.\\d+\\]," +
            "\\[(?<heading>-?\\d+\\.\\d+),-?\\d+\\.\\d+,-?\\d+\\.\\d+\\]",
            RegexOptions.Compiled);

        // metadata (links, heading, tile grid) is cached on disk per pano ID, separate from tile
        // images - without this, CacheOnly mode still had to hit the network on every single move
        // just to figure out where to go next, even though the tiles themselves were fully cached.
        // That round trip was likely the biggest single cost left once tiles stopped being the
        // bottleneck.
        static string MetadataCacheFile(string panoId) => "Tiles\\meta\\" + panoId + ".txt";

        static void SaveMetadataCache(PanoMetadata meta)
        {
            try
            {
                string dir = "Tiles\\meta";
                if (!Directory.Exists(dir))
                {
                    Directory.CreateDirectory(dir);
                }

                List<string> lines = new List<string>
                {
                    meta.PanoId,
                    meta.Lat.ToString(CultureInfo.InvariantCulture),
                    meta.Lng.ToString(CultureInfo.InvariantCulture),
                    meta.Heading.ToString(CultureInfo.InvariantCulture),
                    meta.Zoom.ToString(CultureInfo.InvariantCulture),
                    meta.Cols.ToString(CultureInfo.InvariantCulture),
                    meta.Rows.ToString(CultureInfo.InvariantCulture),
                    meta.Links.Count.ToString(CultureInfo.InvariantCulture)
                };

                foreach (PanoLink link in meta.Links)
                {
                    lines.Add(link.PanoId);
                    lines.Add(link.Lat.ToString(CultureInfo.InvariantCulture));
                    lines.Add(link.Lng.ToString(CultureInfo.InvariantCulture));
                    lines.Add(link.Bearing.ToString(CultureInfo.InvariantCulture));
                    lines.Add(link.Distance.ToString(CultureInfo.InvariantCulture));
                    lines.Add(link.Description ?? "");
                }

                // same atomic-write pattern as tile caching - an interrupted write here would
                // otherwise permanently poison this pano's metadata cache the same way it did tiles
                string finalFile = MetadataCacheFile(meta.PanoId);
                string tempFile = finalFile + ".tmp";
                File.WriteAllLines(tempFile, lines);
                File.Move(tempFile, finalFile, true);
            }
            catch
            {
                // best effort - failing to persist shouldn't break navigation
            }
        }

        static PanoMetadata TryLoadMetadataCache(string panoId)
        {
            try
            {
                string file = MetadataCacheFile(panoId);
                if (!File.Exists(file))
                {
                    return null;
                }

                string[] lines = File.ReadAllLines(file);
                int i = 0;

                PanoMetadata meta = new PanoMetadata
                {
                    PanoId = lines[i++],
                    Lat = double.Parse(lines[i++], CultureInfo.InvariantCulture),
                    Lng = double.Parse(lines[i++], CultureInfo.InvariantCulture),
                    Heading = double.Parse(lines[i++], CultureInfo.InvariantCulture),
                    Zoom = int.Parse(lines[i++], CultureInfo.InvariantCulture),
                    Cols = int.Parse(lines[i++], CultureInfo.InvariantCulture),
                    Rows = int.Parse(lines[i++], CultureInfo.InvariantCulture)
                };

                int linkCount = int.Parse(lines[i++], CultureInfo.InvariantCulture);
                for (int n = 0; n < linkCount; n++)
                {
                    meta.Links.Add(new PanoLink
                    {
                        PanoId = lines[i++],
                        Lat = double.Parse(lines[i++], CultureInfo.InvariantCulture),
                        Lng = double.Parse(lines[i++], CultureInfo.InvariantCulture),
                        Bearing = double.Parse(lines[i++], CultureInfo.InvariantCulture),
                        Distance = double.Parse(lines[i++], CultureInfo.InvariantCulture),
                        Description = lines[i++]
                    });
                }

                return meta;
            }
            catch
            {
                // corrupt/truncated/unrecognized cache file - treat exactly like a cache miss
                return null;
            }
        }

        // finds the nearest panorama to (lat,lng), plus nearby panoramas to move to,
        // using Google's undocumented street view photo-search endpoint (same one the tile loader relies on)
        PanoMetadata FetchPanoMetadata(double lat, double lng, double radiusMeters)
        {
            try
            {
                string url = string.Format(CultureInfo.InvariantCulture,
                    "https://maps.googleapis.com/maps/api/js/GeoPhotoService.SingleImageSearch?pb=!1m5!1sapiv3!5sUS!11m2!1m1!1b0!2m4!1m2!3d{0}!4d{1}!2d{2}!3m10!2m2!1sen!2sUS!9m1!1e2!11m4!1m3!1e2!2b1!3e2!4m10!1e1!1e2!1e3!1e4!1e8!1e6!5m1!1e2!6m1!1e2&callback=_xdc_",
                    lat, lng, radiusMeters);

                HttpWebRequest request = (HttpWebRequest)WebRequest.Create(url);
                request.UserAgent = "Opera/9.62 (Windows NT 5.1; U; en) Presto/2.1.1";
                request.Timeout = 10 * 1000;

                string body;
                using (HttpWebResponse response = (HttpWebResponse)request.GetResponse())
                using (StreamReader reader = new StreamReader(response.GetResponseStream()))
                {
                    body = reader.ReadToEnd();
                }

                MatchCollection matches = PanoEntryRegex.Matches(body);
                if (matches.Count == 0)
                {
                    return null;
                }

                double ParseCoord(Match m, string name) =>
                    double.Parse(m.Groups[name].Value, CultureInfo.InvariantCulture);

                PanoMetadata meta = new PanoMetadata
                {
                    PanoId = matches[0].Groups["id"].Value,
                    Lat = ParseCoord(matches[0], "lat"),
                    Lng = ParseCoord(matches[0], "lng")
                };

                Match headingMatch = SelfHeadingRegex.Match(body);
                if (headingMatch.Success)
                {
                    meta.Heading = double.Parse(headingMatch.Groups["heading"].Value, CultureInfo.InvariantCulture);
                }

                HashSet<string> seen = new HashSet<string> { meta.PanoId };

                for (int i = 1; i < matches.Count; i++)
                {
                    string id = matches[i].Groups["id"].Value;
                    if (!seen.Add(id))
                    {
                        continue;
                    }

                    meta.Links.Add(new PanoLink
                    {
                        PanoId = id,
                        Lat = ParseCoord(matches[i], "lat"),
                        Lng = ParseCoord(matches[i], "lng")
                    });
                }

                foreach (PanoLink link in meta.Links)
                {
                    link.Bearing = BearingDegrees(meta.Lat, meta.Lng, link.Lat, link.Lng);
                    link.Distance = DistanceMeters(meta.Lat, meta.Lng, link.Lat, link.Lng);
                    link.Description = string.Format(CultureInfo.InvariantCulture, "{0} · {1:0}m",
                        BearingLabel(link.Bearing), link.Distance);
                }

                // nearest first - kept generous (not just a handful) since MoveInFacingDirection
                // needs real breadth to pick the pano that actually continues the road, not just
                // whichever happens to have the closest raw bearing match
                meta.Links = meta.Links
                    .OrderBy(l => l.Distance)
                    .Take(60)
                    .ToList();

                // this panorama's own tile grid at our preferred zoom level - not the same for every
                // panorama, so read it from the metadata instead of assuming the historical 13x6
                if (TryGetTileGrid(body, preferredZoom: 4, out int zoom, out int cols, out int rows))
                {
                    meta.Zoom = zoom;
                    meta.Cols = cols;
                    meta.Rows = rows;
                }

                return meta;
            }
            catch
            {
                return null;
            }
        }

        static readonly Regex PyramidAnchorRegex = new Regex(@"\[2,2,\[\d+,\d+\],", RegexOptions.Compiled);
        static readonly Regex ZoomLevelRegex = new Regex(@"\[\[(?<h>\d+),(?<w>\d+)\]\]", RegexOptions.Compiled);
        const int TileSizePx = 512;

        // parses the per-panorama image pyramid (list of [height,width] pairs, one per zoom level)
        // out of the metadata response, and computes the real column/row count for a given zoom level
        static bool TryGetTileGrid(string body, int preferredZoom, out int zoom, out int cols, out int rows)
        {
            zoom = preferredZoom;
            cols = 0;
            rows = 0;

            Match anchor = PyramidAnchorRegex.Match(body);
            if (!anchor.Success)
            {
                return false;
            }

            int start = anchor.Index + anchor.Length;
            int length = Math.Min(500, body.Length - start);
            string window = body.Substring(start, length);

            List<(int Height, int Width)> levels = new List<(int, int)>();
            foreach (Match m in ZoomLevelRegex.Matches(window))
            {
                levels.Add((int.Parse(m.Groups["h"].Value, CultureInfo.InvariantCulture),
                            int.Parse(m.Groups["w"].Value, CultureInfo.InvariantCulture)));

                // the pyramid block only ever has a handful of levels - bail out once we clearly
                // have them all, so we don't risk scooping up unrelated [[n,n]] text later in the response
                if (levels.Count >= 8)
                {
                    break;
                }
            }

            if (levels.Count == 0)
            {
                return false;
            }

            int idx = Math.Min(preferredZoom, levels.Count - 1);
            zoom = idx;
            rows = (int)Math.Ceiling(levels[idx].Height / (double)TileSizePx);
            cols = (int)Math.Ceiling(levels[idx].Width / (double)TileSizePx);
            return true;
        }

        static double DistanceMeters(double lat1, double lng1, double lat2, double lng2)
        {
            double dLat = (lat2 - lat1) * 111320.0;
            double dLng = (lng2 - lng1) * 111320.0 * Math.Cos(lat1 * Math.PI / 180.0);
            return Math.Sqrt(dLat * dLat + dLng * dLng);
        }

        static readonly string[] CompassDirections =
        {
            "N", "NE", "E", "SE", "S", "SW", "W", "NW"
        };

        static double BearingDegrees(double lat1, double lng1, double lat2, double lng2)
        {
            double phi1 = lat1 * Math.PI / 180.0;
            double phi2 = lat2 * Math.PI / 180.0;
            double dLng = (lng2 - lng1) * Math.PI / 180.0;

            double y = Math.Sin(dLng) * Math.Cos(phi2);
            double x = Math.Cos(phi1) * Math.Sin(phi2) - Math.Sin(phi1) * Math.Cos(phi2) * Math.Cos(dLng);
            return (Math.Atan2(y, x) * 180.0 / Math.PI + 360.0) % 360.0;
        }

        static string BearingLabel(double bearing)
        {
            int idx = (int)Math.Round(bearing / 45.0) % 8;
            return CompassDirections[idx];
        }
    }

    class PanoMetadata
    {
        public string PanoId;
        public double Lat;
        public double Lng;

        // compass heading (degrees, clockwise from North) that this panorama's raw texture
        // column 0 actually points toward - every panorama has its own, set by whatever
        // direction the capture rig was facing when it was recorded. Assuming this is always 0
        // ("column 0 = north") is what made facing-direction navigation drift off course at
        // any junction where the correct next pano was captured at a different heading.
        public double Heading;

        public List<PanoLink> Links = new List<PanoLink>();

        // tile grid at the chosen zoom level - varies per panorama (community photospheres in
        // particular are often much smaller than official Google-vehicle captures), so this must
        // come from each panorama's own metadata rather than being assumed fixed
        public int Zoom = 4;
        public int Cols = 13;
        public int Rows = 6;
    }

    class PanoLink
    {
        public string PanoId;
        public double Lat;
        public double Lng;
        public double Bearing;
        public double Distance;
        public string Description;
    }

    class Pass
    {
        public ImageSource src;
        public int Y;
        public int X;
    }
}
