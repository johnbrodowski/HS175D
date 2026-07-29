using System.Diagnostics;
using System.Globalization;
using System.Net.Http;
using System.Text.RegularExpressions;
using System.Windows.Media;
using System.Windows.Media.Imaging;

namespace HS175D.StreetView
{
    /// <summary>How much a fetch is allowed to touch the network vs. the on-disk tile/metadata cache.</summary>
    public enum StreetViewAccessMode { ServerAndCache, ServerOnly, CacheOnly }

    /// <summary>
    /// Minimal step-by-step tracing for StreetViewClient/StreetViewPanel - the metadata/tile fetch
    /// path has several silent "catch { return null; }" fallbacks by design (a bad tile or a flaky
    /// request shouldn't kill the whole load), which also means nothing was ever visible about
    /// *why* a load stalled or came back empty. Writes to a plain text file (readable without
    /// attaching a debugger) plus Debug.WriteLine (visible under VS).
    /// </summary>
    public static class StreetViewLog
    {
        static readonly object Gate = new();
        public static string LogFile => Path.Combine(StreetViewClient.CacheRoot, "log.txt");

        public static void Log(string message)
        {
            string line = $"{DateTime.Now:HH:mm:ss.fff} {message}";
            Debug.WriteLine("[StreetView] " + line);
            try
            {
                lock (Gate)
                {
                    Directory.CreateDirectory(StreetViewClient.CacheRoot);
                    File.AppendAllText(LogFile, line + Environment.NewLine);
                }
            }
            catch { /* best effort - logging must never be why a load fails */ }
        }
    }

    public sealed class PanoLink
    {
        public string PanoId = "";
        public double Lat, Lng;
        public double Bearing;     // true compass bearing from the current pano to this one
        public double Distance;    // meters
        public string Description = "";
    }

    public sealed class PanoMetadata
    {
        public string PanoId = "";
        public double Lat, Lng;

        // compass heading this panorama's own raw texture column 0 points toward - every panorama
        // has its own, set by whichever way the capture rig was facing. Assuming 0 (north) here is
        // what makes facing-direction navigation drift off course at any junction.
        public double Heading;

        public List<PanoLink> Links = new();

        // tile grid at the chosen zoom level - varies per panorama (community photospheres in
        // particular are often much smaller than official Google-vehicle captures).
        public int Zoom = 4, Cols = 13, Rows = 6;
    }

    /// <summary>
    /// Fetches and caches Google Street View panorama metadata + tiles via the same undocumented,
    /// no-API-key endpoints Google Maps' own web frontend uses (GeoPhotoService.SingleImageSearch for
    /// metadata/links, the cbk tile endpoint for imagery) - ported from
    /// GMap.NET_Newest/Testing/Demo.StreetView/Window1.xaml.cs, which already proved this approach
    /// works, just wasn't wired into an app. Pure fetch/cache/math here; StreetViewPanel.cs owns the
    /// tile-grid-to-texture compositing and all WinForms/WPF hosting.
    /// </summary>
    public static class StreetViewClient
    {
        // Same UA/referer convention GMap.NET's own tile providers use - these undocumented endpoints
        // are the same ones maps.google.com's web UI calls, so presenting as a normal browser hit is
        // what keeps them working without an API key.
        static readonly HttpClient Http = CreateHttpClient();

        static HttpClient CreateHttpClient()
        {
            var client = new HttpClient();
            client.DefaultRequestHeaders.UserAgent.ParseAdd("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36");
            client.DefaultRequestHeaders.Referrer = new Uri("https://maps.google.com/");
            return client;
        }

        public static readonly string CacheRoot = Path.Combine(AppContext.BaseDirectory, "StreetViewCache");
        const int TileSizePx = 512;

        public static Task<ImageSource?> DownloadTileAsync(string panoId, int zoom, int x, int y, StreetViewAccessMode mode, CancellationToken ct) =>
            DownloadTileCoreAsync(panoId, zoom, x, y, mode, ct);

        static async Task<ImageSource?> DownloadTileCoreAsync(string panoId, int zoom, int x, int y, StreetViewAccessMode mode, CancellationToken ct)
        {
            string dir = Path.Combine(CacheRoot, "Tiles", zoom.ToString(CultureInfo.InvariantCulture), panoId);
            string file = Path.Combine(dir, $"img_{x}_{y}.jpg");

            bool allowCacheRead = mode != StreetViewAccessMode.ServerOnly;
            bool allowServer = mode != StreetViewAccessMode.CacheOnly;

            if (allowCacheRead && File.Exists(file))
            {
                ImageSource? cached = null;
                try
                {
                    using (Stream s = File.OpenRead(file)) cached = DecodeImage(s);
                }
                catch (Exception ex)
                {
                    StreetViewLog.Log($"Tile {x},{y}: cache read failed ({ex.GetType().Name}: {ex.Message})");
                }

                if (cached != null) return cached;
                TryDeleteFile(file);   // truncated/corrupt cache entry from an interrupted write
                StreetViewLog.Log($"Tile {x},{y}: discarded corrupt cache entry");
            }

            if (!allowServer)
            {
                StreetViewLog.Log($"Tile {x},{y}: not cached and server access disallowed (CacheOnly mode)");
                return null;
            }

            string url = $"https://cbk{(x + 2 * y) % 3}.google.com/cbk?output=tile&panoid={panoId}&zoom={zoom}&x={x}&y={y}&cb_client=maps_sv";

            ImageSource? src = await GetImageAsync(url, ct).ConfigureAwait(false);
            if (src == null)
            {
                StreetViewLog.Log($"Tile {x},{y}: first attempt failed, retrying");
                src = await GetImageAsync(url, ct).ConfigureAwait(false);   // one retry, occasional flaky tile
            }

            if (src != null)
            {
                try
                {
                    Directory.CreateDirectory(dir);
                    SaveJpeg(src, file);
                }
                catch (Exception ex)
                {
                    // failing to persist to disk shouldn't lose a tile we already have in memory
                    StreetViewLog.Log($"Tile {x},{y}: downloaded ok but cache write failed ({ex.GetType().Name}: {ex.Message})");
                }
            }
            else
            {
                StreetViewLog.Log($"Tile {x},{y}: download FAILED after retry ({url})");
            }

            return src;
        }

        static void SaveJpeg(ImageSource src, string file)
        {
            string tempFile = file + ".tmp";
            try
            {
                using (Stream s = File.Create(tempFile))
                {
                    var encoder = new JpegBitmapEncoder();
                    encoder.Frames.Add(BitmapFrame.Create((BitmapSource)src));
                    encoder.Save(s);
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
            try { File.Delete(path); }
            catch { /* best effort */ }
        }

        static async Task<ImageSource?> GetImageAsync(string url, CancellationToken ct)
        {
            try
            {
                using var cts = CancellationTokenSource.CreateLinkedTokenSource(ct);
                cts.CancelAfter(TimeSpan.FromSeconds(12));
                using HttpResponseMessage response = await Http.GetAsync(url, HttpCompletionOption.ResponseHeadersRead, cts.Token).ConfigureAwait(false);
                if (!response.IsSuccessStatusCode)
                {
                    StreetViewLog.Log($"GET {url}: HTTP {(int)response.StatusCode} {response.ReasonPhrase}");
                    return null;
                }

                byte[] bytes = await response.Content.ReadAsByteArrayAsync(ct).ConfigureAwait(false);
                using var ms = new MemoryStream(bytes);
                ImageSource? decoded = DecodeImage(ms);
                if (decoded == null) StreetViewLog.Log($"GET {url}: {bytes.Length} bytes received but failed to decode as JPEG/PNG");
                return decoded;
            }
            catch (Exception ex)
            {
                StreetViewLog.Log($"GET {url}: {ex.GetType().Name}: {ex.Message}");
                return null;
            }
        }

        static ImageSource? DecodeImage(Stream stream)
        {
            ImageSource? ret = null;
            try
            {
                ret = new JpegBitmapDecoder(stream, BitmapCreateOptions.PreservePixelFormat, BitmapCacheOption.OnLoad).Frames[0];
            }
            catch
            {
                try
                {
                    stream.Seek(0, SeekOrigin.Begin);
                    ret = new PngBitmapDecoder(stream, BitmapCreateOptions.PreservePixelFormat, BitmapCacheOption.OnLoad).Frames[0];
                }
                catch { ret = null; }
            }

            // OnLoad forces an immediate decode but doesn't make the result safe to hand to another
            // thread on its own - Freeze does, which is what lets this cross from the download task
            // back to the UI thread.
            if (ret != null && ret.CanFreeze) ret.Freeze();
            return ret;
        }

        // orders tiles by distance from whichever column is roughly under the camera right now, so
        // whatever's in front of you downloads/renders first instead of the grid filling in row by row.
        public static List<(int X, int Y)> BuildPriorityOrderedTileList(int cols, int rows, double facingAngleDeg)
        {
            int centerCol = ((int)(facingAngleDeg / 360.0 * cols) % cols + cols) % cols;
            int centerRow = rows / 2;

            var tiles = new List<(int X, int Y)>(cols * rows);
            for (int y = 0; y < rows; y++)
                for (int x = 0; x < cols; x++)
                    tiles.Add((x, y));

            return tiles
                .OrderBy(t => CircularColumnDistance(t.X, centerCol, cols) * 2 + Math.Abs(t.Y - centerRow))
                .ToList();
        }

        static int CircularColumnDistance(int x, int centerCol, int cols)
        {
            int d = Math.Abs(x - centerCol);
            return Math.Min(d, cols - d);
        }

        // how far off "straight ahead" a candidate pano may be and still count as "continuing the
        // road" - wide enough to follow a curve, narrow enough not to cut across to an unrelated
        // branch (e.g. a park entrance) just because it happens to align better.
        const double FacingBearingTolerance = 70.0;

        /// <summary>Picks whichever linked panorama best continues in the given facing direction,
        /// preferring the one closest to the requested step distance among roughly-aligned candidates
        /// (falls back to closest bearing match if nothing is within tolerance).</summary>
        public static PanoLink? PickLinkInDirection(List<PanoLink> links, double headingDeg, double stepDistanceMeters)
        {
            if (links.Count == 0) return null;

            List<PanoLink> aligned = links.Where(l => AngularDifference(headingDeg, l.Bearing) <= FacingBearingTolerance).ToList();
            return aligned.Count > 0
                ? aligned.OrderBy(l => Math.Abs(l.Distance - stepDistanceMeters)).First()
                : links.OrderBy(l => AngularDifference(headingDeg, l.Bearing)).First();
        }

        public static double AngularDifference(double a, double b)
        {
            double diff = Math.Abs(a - b) % 360.0;
            return diff > 180.0 ? 360.0 - diff : diff;
        }

        public static double DistanceMeters(double lat1, double lng1, double lat2, double lng2)
        {
            double dLat = (lat2 - lat1) * 111320.0;
            double dLng = (lng2 - lng1) * 111320.0 * Math.Cos(lat1 * Math.PI / 180.0);
            return Math.Sqrt(dLat * dLat + dLng * dLng);
        }

        static readonly string[] CompassDirections = { "N", "NE", "E", "SE", "S", "SW", "W", "NW" };

        public static double BearingDegrees(double lat1, double lng1, double lat2, double lng2)
        {
            double phi1 = lat1 * Math.PI / 180.0;
            double phi2 = lat2 * Math.PI / 180.0;
            double dLng = (lng2 - lng1) * Math.PI / 180.0;

            double y = Math.Sin(dLng) * Math.Cos(phi2);
            double x = Math.Cos(phi1) * Math.Sin(phi2) - Math.Sin(phi1) * Math.Cos(phi2) * Math.Cos(dLng);
            return (Math.Atan2(y, x) * 180.0 / Math.PI + 360.0) % 360.0;
        }

        static string BearingLabel(double bearing) => CompassDirections[(int)Math.Round(bearing / 45.0) % 8];

        // ---- metadata: cache + the undocumented Google endpoint ----

        static string MetadataCacheFile(string panoId) => Path.Combine(CacheRoot, "Meta", panoId + ".txt");

        public static async Task<PanoMetadata?> FetchMetadataAsync(double lat, double lng, double radiusMeters,
            StreetViewAccessMode mode, string? knownPanoId, CancellationToken ct)
        {
            PanoMetadata? meta = null;

            // moving via a link (forward/back) already tells us exactly which pano we're headed to -
            // a cache hit here skips the network round trip entirely, not just for tiles but for the
            // "where do I go next" lookup too.
            if (knownPanoId != null && mode != StreetViewAccessMode.ServerOnly)
            {
                meta = TryLoadMetadataCache(knownPanoId);
                StreetViewLog.Log(meta != null
                    ? $"Metadata cache HIT for {knownPanoId}"
                    : $"Metadata cache MISS for {knownPanoId}");
            }

            if (meta == null && mode != StreetViewAccessMode.CacheOnly)
            {
                meta = await FetchMetadataFromServerAsync(lat, lng, radiusMeters, ct).ConfigureAwait(false);
                if (meta != null) SaveMetadataCache(meta);
            }
            else if (meta == null)
            {
                StreetViewLog.Log("Metadata fetch: CacheOnly mode and no cache entry - giving up");
            }

            return meta;
        }

        static readonly Regex PanoEntryRegex = new(
            "\\[2,\"(?<id>[a-zA-Z0-9_-]{20,30})\"\\],null,\\[\\[null,null,(?<lat>-?\\d+\\.\\d+),(?<lng>-?\\d+\\.\\d+)",
            RegexOptions.Compiled);

        // the self-panorama's own [heading,pitch,roll] triplet - anchors on the "[[1]," prefix that
        // only appears once, at the very start of the response, for the pano actually being loaded.
        static readonly Regex SelfHeadingRegex = new(
            "\\[\\[1\\],\\[\\[null,null,-?\\d+\\.\\d+,-?\\d+\\.\\d+\\],\\[-?\\d+\\.\\d+,null,-?\\d+\\.\\d+\\]," +
            "\\[(?<heading>-?\\d+\\.\\d+),-?\\d+\\.\\d+,-?\\d+\\.\\d+\\]",
            RegexOptions.Compiled);

        static async Task<PanoMetadata?> FetchMetadataFromServerAsync(double lat, double lng, double radiusMeters, CancellationToken ct)
        {
            try
            {
                string url = string.Format(CultureInfo.InvariantCulture,
                    "https://maps.googleapis.com/maps/api/js/GeoPhotoService.SingleImageSearch?pb=!1m5!1sapiv3!5sUS!11m2!1m1!1b0!2m4!1m2!3d{0}!4d{1}!2d{2}!3m10!2m2!1sen!2sUS!9m1!1e2!11m4!1m3!1e2!2b1!3e2!4m10!1e1!1e2!1e3!1e4!1e8!1e6!5m1!1e2!6m1!1e2&callback=_xdc_",
                    lat, lng, radiusMeters);

                StreetViewLog.Log($"Metadata request: lat={lat}, lng={lng}, radius={radiusMeters}");

                using var cts = CancellationTokenSource.CreateLinkedTokenSource(ct);
                cts.CancelAfter(TimeSpan.FromSeconds(10));
                string body = await Http.GetStringAsync(url, cts.Token).ConfigureAwait(false);
                StreetViewLog.Log($"Metadata response: {body.Length} chars");

                MatchCollection matches = PanoEntryRegex.Matches(body);
                if (matches.Count == 0)
                {
                    StreetViewLog.Log("Metadata response: no pano entries matched - response head: " +
                        body.Substring(0, Math.Min(200, body.Length)));
                    return null;
                }

                static double ParseCoord(Match m, string name) => double.Parse(m.Groups[name].Value, CultureInfo.InvariantCulture);

                var meta = new PanoMetadata
                {
                    PanoId = matches[0].Groups["id"].Value,
                    Lat = ParseCoord(matches[0], "lat"),
                    Lng = ParseCoord(matches[0], "lng")
                };

                Match headingMatch = SelfHeadingRegex.Match(body);
                if (headingMatch.Success)
                    meta.Heading = double.Parse(headingMatch.Groups["heading"].Value, CultureInfo.InvariantCulture);

                var seen = new HashSet<string> { meta.PanoId };
                for (int i = 1; i < matches.Count; i++)
                {
                    string id = matches[i].Groups["id"].Value;
                    if (!seen.Add(id)) continue;

                    meta.Links.Add(new PanoLink { PanoId = id, Lat = ParseCoord(matches[i], "lat"), Lng = ParseCoord(matches[i], "lng") });
                }

                foreach (PanoLink link in meta.Links)
                {
                    link.Bearing = BearingDegrees(meta.Lat, meta.Lng, link.Lat, link.Lng);
                    link.Distance = DistanceMeters(meta.Lat, meta.Lng, link.Lat, link.Lng);
                    link.Description = $"{BearingLabel(link.Bearing)} · {link.Distance:0}m";
                }

                // nearest first - kept generous so a direction-matched search has real breadth to
                // pick from, not just the handful with the closest raw bearing.
                meta.Links = meta.Links.OrderBy(l => l.Distance).Take(60).ToList();

                if (TryGetTileGrid(body, preferredZoom: 4, out int zoom, out int cols, out int rows))
                {
                    meta.Zoom = zoom;
                    meta.Cols = cols;
                    meta.Rows = rows;
                }
                else
                {
                    StreetViewLog.Log("Metadata response: tile pyramid not found, falling back to default 13x6 grid");
                }

                StreetViewLog.Log($"Metadata parsed: panoId={meta.PanoId}, {meta.Links.Count} link(s), " +
                    $"grid={meta.Cols}x{meta.Rows} @ zoom {meta.Zoom}, heading={meta.Heading}");

                return meta;
            }
            catch (Exception ex)
            {
                StreetViewLog.Log($"Metadata request FAILED: {ex.GetType().Name}: {ex.Message}");
                return null;
            }
        }

        static readonly Regex PyramidAnchorRegex = new(@"\[2,2,\[\d+,\d+\],", RegexOptions.Compiled);
        static readonly Regex ZoomLevelRegex = new(@"\[\[(?<h>\d+),(?<w>\d+)\]\]", RegexOptions.Compiled);

        // parses the per-panorama image pyramid (list of [height,width] pairs, one per zoom level) out
        // of the metadata response, and computes the real column/row count for a given zoom level.
        static bool TryGetTileGrid(string body, int preferredZoom, out int zoom, out int cols, out int rows)
        {
            zoom = preferredZoom; cols = 0; rows = 0;

            Match anchor = PyramidAnchorRegex.Match(body);
            if (!anchor.Success) return false;

            int start = anchor.Index + anchor.Length;
            string window = body.Substring(start, Math.Min(500, body.Length - start));

            var levels = new List<(int Height, int Width)>();
            foreach (Match m in ZoomLevelRegex.Matches(window))
            {
                levels.Add((int.Parse(m.Groups["h"].Value, CultureInfo.InvariantCulture),
                            int.Parse(m.Groups["w"].Value, CultureInfo.InvariantCulture)));
                if (levels.Count >= 8) break;   // the pyramid block only ever has a handful of levels
            }

            if (levels.Count == 0) return false;

            int idx = Math.Min(preferredZoom, levels.Count - 1);
            zoom = idx;
            rows = (int)Math.Ceiling(levels[idx].Height / (double)TileSizePx);
            cols = (int)Math.Ceiling(levels[idx].Width / (double)TileSizePx);
            return true;
        }

        static void SaveMetadataCache(PanoMetadata meta)
        {
            try
            {
                string dir = Path.Combine(CacheRoot, "Meta");
                Directory.CreateDirectory(dir);

                var lines = new List<string>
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
                    lines.Add(link.Description);
                }

                string finalFile = MetadataCacheFile(meta.PanoId);
                string tempFile = finalFile + ".tmp";
                File.WriteAllLines(tempFile, lines);
                File.Move(tempFile, finalFile, true);
            }
            catch { /* best effort - failing to persist shouldn't break navigation */ }
        }

        static PanoMetadata? TryLoadMetadataCache(string panoId)
        {
            try
            {
                string file = MetadataCacheFile(panoId);
                if (!File.Exists(file)) return null;

                string[] lines = File.ReadAllLines(file);
                int i = 0;

                var meta = new PanoMetadata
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
            catch (Exception ex)
            {
                // corrupt/truncated cache file - treat like a cache miss
                StreetViewLog.Log($"Metadata cache read FAILED for {panoId}: {ex.GetType().Name}: {ex.Message}");
                return null;
            }
        }
    }
}
