using System.Linq;

namespace HS175D
{
    /// <summary>A 2D world-frame bearing line: an origin point and a compass-style heading in
    /// degrees (0 = +X/"north", 90 = +Y/"east" - this matches AirSim's own NED yaw convention
    /// exactly, so a raw vehicle YawDeg IS a bearing in this frame with zero conversion needed).</summary>
    public readonly record struct Ray2D(double OriginX, double OriginY, double BearingDeg)
    {
        public (double Dx, double Dy) Direction()
        {
            double rad = BearingDeg * Math.PI / 180.0;
            return (Math.Cos(rad), Math.Sin(rad));
        }
    }

    /// <summary>Pure geometry, no UI/threading. Both fusion problems this app has - clustering
    /// same-class YOLO sightings, and fixing a manually-named survey group - reduce to "best point
    /// given N 2D bearing lines", so this is the one piece of math both paths share.</summary>
    public static class RayGeometry
    {
        // Below this eigenvalue ratio, the normal-equations matrix is treated as too poorly
        // conditioned to trust (see Fuse) even though its determinant is technically nonzero.
        const double MinConditionRatio = 0.02;

        /// <summary>Pairwise intersection of two lines. Null if they're parallel (within tolerance) -
        /// that's a question with no answer, not a zero/garbage point.</summary>
        public static (double X, double Y)? Intersect(Ray2D a, Ray2D b)
        {
            var (dxA, dyA) = a.Direction();
            var (dxB, dyB) = b.Direction();
            double denom = dxA * dyB - dyA * dxB;
            if (Math.Abs(denom) < 1e-6) return null;
            double t = ((b.OriginX - a.OriginX) * dyB - (b.OriginY - a.OriginY) * dxB) / denom;
            return (a.OriginX + dxA * t, a.OriginY + dyA * t);
        }

        /// <summary>Least-squares closest point to N&gt;=2 rays - minimizes total squared perpendicular
        /// distance to all of them. Each ray contributes its perpendicular projector (I - d*d^T) to a
        /// 2x2 normal-equations solve, so more viewing angles genuinely tighten the fix rather than
        /// just averaging pairwise guesses.</summary>
        public static (double X, double Y)? Fuse(IReadOnlyList<Ray2D> rays)
        {
            if (rays.Count < 2) return null;
            double m00 = 0, m01 = 0, m11 = 0, b0 = 0, b1 = 0;
            foreach (var r in rays)
            {
                var (dx, dy) = r.Direction();
                double pxx = 1 - dx * dx, pxy = -dx * dy, pyy = 1 - dy * dy;
                m00 += pxx; m01 += pxy; m11 += pyy;
                b0 += pxx * r.OriginX + pxy * r.OriginY;
                b1 += pxy * r.OriginX + pyy * r.OriginY;
            }
            double det = m00 * m11 - m01 * m01;
            if (Math.Abs(det) < 1e-6) return null;   // all rays (near-)parallel - no fix possible
            // Reject near-degenerate bundles too: rays that are almost-but-not-quite parallel pass
            // the determinant check above yet the solve is unstable along the poorly-constrained
            // direction - this is what let a near-collinear flight path (flying mostly straight at
            // an object instead of around it) produce a confidently wrong fix hundreds of metres out
            // along that direction. The eigenvalue ratio of the symmetric matrix is the real
            // conditioning signal: near 1 for a well-spread bundle of bearings, near 0 when one
            // direction is barely constrained by any of the rays.
            double tr = m00 + m11;
            double disc = Math.Sqrt(Math.Max(0, tr * tr - 4 * det));
            double loEig = (tr - disc) / 2, hiEig = (tr + disc) / 2;
            if (hiEig < 1e-9 || loEig / hiEig < MinConditionRatio) return null;
            return ((b0 * m11 - b1 * m01) / det, (m00 * b1 - m01 * b0) / det);
        }

        public static double Distance(double x1, double y1, double x2, double y2)
        {
            double dx = x2 - x1, dy = y2 - y1;
            return Math.Sqrt(dx * dx + dy * dy);
        }
    }

    /// <summary>One believed real-world object, built from same-label bearing lines that agree with
    /// each other. Starts "unconfirmed" (one ray - just a line, nowhere to put a marker) and gets an
    /// Estimate the moment a second ray's line crosses near the first, matching "more than one
    /// detection at that location registers it".</summary>
    public sealed class DetectionTrack
    {
        public string Label = "";
        public readonly List<Ray2D> Rays = new();
        public (double X, double Y)? Estimate;

        public void Refit() => Estimate = RayGeometry.Fuse(Rays);

        public DetectionTrack Clone()
        {
            var c = new DetectionTrack { Label = Label, Estimate = Estimate };
            c.Rays.AddRange(Rays);
            return c;
        }
    }

    /// <summary>One "Mark Point" trigger. Forward-camera captures only know a bearing (Ray) - the
    /// target could be anywhere along that line, so a group needs a second angle to fix it. A
    /// bottom-camera capture instead stores the ground point directly (PointX/Y): pointed straight
    /// down, the crosshair (frame centre) is by definition the point directly below the drone, so
    /// one shot is already an exact fix - the drone's own X/Y - with no line/triangulation involved.</summary>
    public readonly record struct SurveyCapture(Ray2D? Ray, double? PointX, double? PointY, double AltitudeM, DateTime When);

    /// <summary>A manually-named survey group (e.g. "CornerEast"): every "Mark Point" trigger given
    /// the same name adds another capture here. Unlike auto-detection there's no association
    /// ambiguity - the operator names the group directly - so all its captures are always fused together.</summary>
    public sealed class SurveyGroup
    {
        public string Name = "";
        public int Number;   // 1-based, in first-capture order - the group identity used for Connections
        public readonly List<SurveyCapture> Captures = new();
        public (double X, double Y)? Estimate;

        public double AverageAltitudeM => Captures.Count == 0 ? 0 : Captures.Average(c => c.AltitudeM);

        // Direct points (bottom camera - the crosshair IS the nadir, so a single shot already fixes
        // ground X/Y exactly, no second angle needed) take priority over bearing-only captures: they're
        // an exact fix rather than something that needs fusing, so if any exist the estimate is just
        // their average and any angled rays in the same group are left as context lines on the map,
        // not blended into a position they can only approximate.
        public void Refit()
        {
            var direct = Captures.Where(c => c.PointX.HasValue).Select(c => (c.PointX!.Value, c.PointY!.Value)).ToList();
            if (direct.Count > 0) { Estimate = (direct.Average(p => p.Item1), direct.Average(p => p.Item2)); return; }
            var rays = Captures.Where(c => c.Ray.HasValue).Select(c => c.Ray!.Value).ToList();
            Estimate = rays.Count >= 2 ? RayGeometry.Fuse(rays) : null;
        }

        public SurveyGroup Clone()
        {
            var c = new SurveyGroup { Name = Name, Number = Number, Estimate = Estimate };
            c.Captures.AddRange(Captures);
            return c;
        }
    }

    /// <summary>Shared state behind the triangulation map. AirSimPanel's background loops
    /// (DetectionLoop, TelemetryLoop, the Mark Point button) feed sightings in from whatever thread
    /// they run on; TriangulationMapForm reads a point-in-time GetSnapshot() from the UI thread.
    /// All mutation and snapshotting goes through one lock.</summary>
    public sealed class TriangulationStore
    {
        // How close a new ray's crossing must land to an existing track's fix to count as the same
        // object, and how far a first two-ray fix is allowed to land from either ray's origin before
        // it's dismissed as two near-parallel lines crossing somewhere meaningless. Widened from the
        // original 4.0 - a wide orbit around one object was fragmenting into several separate tracks
        // more than it should (each capturing only part of the sightings), tightening the eventual fit
        // less than expected. 6.0 still keeps genuinely distinct nearby objects apart in practice.
        public double MatchThresholdM = 6.0;
        public double MaxRangeM = 120.0;

        readonly object _gate = new();
        readonly List<DetectionTrack> _tracks = new();
        readonly List<SurveyGroup> _groups = new();
        readonly List<(int A, int B)> _connections = new();
        readonly Dictionary<string, Ray2D> _lastAutoRay = new();   // per-label duplicate-ray throttle
        (double X, double Y) _droneNow;
        readonly List<(double X, double Y)> _dronePath = new();
        // Always the MOST RECENT (local X/Y, lat/lon) pair from telemetry - a flat-earth reference for
        // converting any other local point to lat/lon on export (KmlExporter). Kept live rather than a
        // one-time "first sample" so it can't go stale if the sim gets reset.
        (double Lat, double Lon, double X, double Y)? _gpsAnchor;

        public void UpdateDronePosition(double x, double y, double lat = double.NaN, double lon = double.NaN)
        {
            lock (_gate)
            {
                _droneNow = (x, y);
                if (_dronePath.Count == 0 || RayGeometry.Distance(x, y, _dronePath[^1].X, _dronePath[^1].Y) > 0.5)
                    _dronePath.Add((x, y));
                if (!double.IsNaN(lat) && !double.IsNaN(lon)) _gpsAnchor = (lat, lon, x, y);
            }
        }

        public bool HasGpsFix { get { lock (_gate) return _gpsAnchor != null; } }

        /// <summary>Local X/Y (metres, X=north/Y=east) -> lat/lon, via a flat-earth offset from the
        /// live GPS anchor. Fine at this scale - AirSim's own local frame is the same approximation
        /// around its OriginGeopoint. Null if no telemetry with a GPS fix has arrived yet.</summary>
        public (double Lat, double Lon)? ToLatLon(double x, double y)
        {
            lock (_gate)
            {
                if (_gpsAnchor is not { } a) return null;
                double dLat = (x - a.X) / 111320.0;
                double dLon = (y - a.Y) / (111320.0 * Math.Cos(a.Lat * Math.PI / 180.0));
                return (a.Lat + dLat, a.Lon + dLon);
            }
        }

        /// <summary>Feeds one YOLO detection in. Near-duplicate rays (drone barely moved since the
        /// last one for this label) are dropped so a static object being detected every ~30ms doesn't
        /// flood a track with thousands of near-identical lines. Returns the matched track's current
        /// best fix (null if still unconfirmed, i.e. fewer than 2 rays) - the vision point-cloud feed
        /// (AirSimPanel.ProjectDetectionToCloud) uses this as a depth anchor far more stable than a
        /// single-frame ground-cast, since it's a multi-viewpoint bearing intersection.</summary>
        public (double X, double Y)? AddAutoDetection(string label, double originX, double originY, double bearingDeg)
        {
            var ray = new Ray2D(originX, originY, bearingDeg);
            lock (_gate)
            {
                bool throttled = _lastAutoRay.TryGetValue(label, out var last) &&
                    RayGeometry.Distance(last.OriginX, last.OriginY, originX, originY) < 1.0 &&
                    Math.Abs(NormalizeDeg(bearingDeg - last.BearingDeg)) < 2.0;

                DetectionTrack? best = null; double bestScore = double.MaxValue;
                foreach (var t in _tracks)
                {
                    if (t.Label != label) continue;
                    if (t.Estimate is { } est)
                    {
                        var (dx, dy) = ray.Direction();
                        double vx = est.X - ray.OriginX, vy = est.Y - ray.OriginY;
                        double perp = Math.Abs(vx * dy - vy * dx);
                        if (perp < MatchThresholdM && perp < bestScore) { best = t; bestScore = perp; }
                    }
                    else
                    {
                        // No fix yet - either exactly 1 ray, OR >=2 rays that were too near-parallel to
                        // fuse (Refit() left Estimate null). That second case used to be a dead end: a
                        // track stuck there could never be matched again (this branch used to require
                        // Rays.Count==1), so every later sighting of the SAME real object spawned a
                        // brand-new track instead of reviving it - fragmenting one object circled from
                        // many angles into several small, weakly-supported pieces. Matching against the
                        // MOST RECENT ray (not just a lone first ray) lets a wider-angle sighting rescue
                        // a stuck track the moment one arrives.
                        var cross = RayGeometry.Intersect(t.Rays[^1], ray);
                        if (cross is { } c &&
                            RayGeometry.Distance(c.X, c.Y, t.Rays[^1].OriginX, t.Rays[^1].OriginY) < MaxRangeM &&
                            RayGeometry.Distance(c.X, c.Y, originX, originY) < MaxRangeM)
                        {
                            double d = RayGeometry.Distance(c.X, c.Y, originX, originY);
                            if (d < bestScore) { best = t; bestScore = d; }
                        }
                    }
                }

                // Throttled: the sighting itself is dropped (nothing new to add), but a caller wanting
                // the current best fix (rather than a fresh ray) still gets one.
                if (throttled) return best?.Estimate;

                _lastAutoRay[label] = ray;
                if (best == null) { best = new DetectionTrack { Label = label }; _tracks.Add(best); }
                best.Rays.Add(ray);
                if (best.Rays.Count >= 2) best.Refit();
                return best.Estimate;
            }
        }

        static double NormalizeDeg(double deg)
        {
            deg %= 360.0;
            if (deg > 180.0) deg -= 360.0;
            if (deg < -180.0) deg += 360.0;
            return deg;
        }

        /// <summary>Forward-camera capture - a bearing only, needs a second one (same name) to fix a point.</summary>
        public SurveyGroup AddSurveyCapture(string name, double originX, double originY, double bearingDeg, double altitudeM) =>
            AddCaptureCore(name, new SurveyCapture(new Ray2D(originX, originY, bearingDeg), null, null, altitudeM, DateTime.Now));

        /// <summary>Bottom-camera capture - crosshair centred means "looking straight down", so the
        /// target IS the drone's current X/Y. One shot is already an exact fix.</summary>
        public SurveyGroup AddSurveyDirectPoint(string name, double x, double y, double altitudeM) =>
            AddCaptureCore(name, new SurveyCapture(null, x, y, altitudeM, DateTime.Now));

        SurveyGroup AddCaptureCore(string name, SurveyCapture capture)
        {
            name = name.Trim();
            lock (_gate)
            {
                var group = _groups.FirstOrDefault(g => string.Equals(g.Name, name, StringComparison.OrdinalIgnoreCase));
                if (group == null)
                {
                    group = new SurveyGroup { Name = name, Number = _groups.Count + 1 };
                    _groups.Add(group);
                }
                group.Captures.Add(capture);
                group.Refit();
                return group;
            }
        }

        public IReadOnlyList<string> GroupNames() { lock (_gate) return _groups.Select(g => g.Name).ToList(); }

        /// <summary>Distinct auto-detection labels seen so far - drives the map's filter checklist.</summary>
        public IReadOnlyList<string> Labels() { lock (_gate) return _tracks.Select(t => t.Label).Distinct().ToList(); }

        public void ToggleConnection(int groupNumberA, int groupNumberB)
        {
            if (groupNumberA == groupNumberB) return;
            var key = groupNumberA < groupNumberB ? (groupNumberA, groupNumberB) : (groupNumberB, groupNumberA);
            lock (_gate)
            {
                if (!_connections.Remove(key)) _connections.Add(key);
            }
        }

        public void Clear()
        {
            lock (_gate)
            {
                _tracks.Clear(); _groups.Clear(); _connections.Clear(); _lastAutoRay.Clear(); _dronePath.Clear();
            }
        }

        public sealed class Snapshot
        {
            public (double X, double Y) Drone;
            public readonly List<(double X, double Y)> DronePath = new();
            public readonly List<DetectionTrack> Tracks = new();
            public readonly List<SurveyGroup> Groups = new();
            public readonly List<(int A, int B)> Connections = new();
        }

        public Snapshot GetSnapshot()
        {
            lock (_gate)
            {
                var s = new Snapshot { Drone = _droneNow };
                s.DronePath.AddRange(_dronePath);
                s.Tracks.AddRange(_tracks.Select(t => t.Clone()));
                s.Groups.AddRange(_groups.Select(g => g.Clone()));
                s.Connections.AddRange(_connections);
                return s;
            }
        }
    }
}
