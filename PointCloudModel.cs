namespace HS175D
{
    /// <summary>An immutable render/export view of one accumulated cloud point. Position is in the
    /// Survey3DForm world frame: X=north, Y=east, Z=altitude (up positive), metres.</summary>
    public readonly record struct CloudPointView(
        double X, double Y, double Z,
        int ClassId, string Label,
        int Observations, float Confidence, float DetConfAvg, double ErrorM,
        DateTime FirstSeen, DateTime LastSeen, bool Elevated);

    /// <summary>
    /// The persistent semantic world model behind the vision point cloud (see the AirSim tab). Each
    /// physical spot the drone has repeatedly seen becomes one <see cref="CloudPoint"/> whose position
    /// is a running mean over every observation (Welford), so more sightings from more viewpoints
    /// genuinely tighten it - the LiDAR-like "gets better with each pass" behaviour.
    ///
    /// Spatial index = a hash grid (Dictionary keyed by a quantised voxel + class id). The voxel size
    /// IS the merge tolerance: two sightings landing in the same voxel of the same class are the same
    /// point, giving O(1) lookup/merge without a KD-tree/octree. Class is part of the key so a tree
    /// overhanging a road stays two points, not an averaged mush - a genuinely semantic cloud.
    ///
    /// Threading mirrors <see cref="TriangulationStore"/>: one lock guards all mutation and the
    /// snapshot the UI reads. Geo-referencing reuses the same flat-earth anchor trick so the cloud can
    /// be exported to lat/lon.
    /// </summary>
    public sealed class PointCloudModel
    {
        // ---- tunables (safe to change live from the viewer) ----
        public double VoxelSizeM = 1.0;         // hash-grid cell edge = merge tolerance
        public double MergeDistanceM = 1.2;     // a new obs within this of an existing same-class point merges into it
        public double GroundZ = 0.0;            // ground plane (NED Z); AirSim takeoff ground = 0
        public double MaxGroundRangeM = 150.0;  // reject ground casts further than this (near-horizon noise)

        // When true, the AirSim feed (AirSimPanel.ProjectDetectionToCloud) only folds in each
        // detection's single ground-contact/footprint point and skips the billboard fill - a sparse
        // "LiDAR return" look showing just where objects touch the ground, vs the default solid-shape
        // fill. Read by the feed loop, not enforced here (this model just stores whatever it's given).
        public bool ContactOnly = false;

        // Billboard depth sanity (AirSimPanel.ProjectDetectionToCloud). A single-frame billboard is a
        // flat mask silhouette pasted at one depth, so its physical size = angular mask size x depth;
        // an over-far depth anchor inflates a small object into a giant sheet (a 2 m deer -> a 15 m
        // blob in a real export). If the object's mask would project WIDER than this at the chosen
        // depth, that frame's depth is untrusted: only the bounded ground-contact point is kept and
        // the fill is skipped. Generous by default (covers vehicles); true 3D shape comes from carving.
        public double MaxObjectSpanM = 6.0;

        // ---- multi-view ray fusion (M4): the real fix for single-view depth noise. A single ray's
        // ground-cast is only as good as its own pixel/attitude reading, which gets acutely sensitive
        // at shallow viewing angles or long range - but that's a single-ray problem, not a geometry
        // problem: given enough DIFFERENT viewpoints on the same object, their bearings converge to a
        // point regardless of how shallow any individual ray was (ordinary triangulation/photogrammetry
        // - no steep-angle requirement). So this fuses rays across viewpoints for ANY point, not just
        // "elevated" ones, and is trusted whenever enough well-separated views actually agree (residual
        // gate) - convergence quality is the trust signal, not height above ground.
        public bool EnableElevatedLift = true;  // on by default - this is the primary depth refinement now
        public double LiftCellM = 3.0;          // ray bucket size (rays whose anchor lands in the same cell)
        public int MinLiftRays = 4;             // need this many converging views before trusting a fused point
        public double MinBaselineM = 3.0;       // and the viewpoints must be at least this far apart
        public double MaxLiftResidualM = 1.0;   // reject fits where the rays don't actually agree
        const int LiftBucketCap = 40;

        readonly object _gate = new();
        readonly Dictionary<VoxelKey, CloudPoint> _points = new();
        readonly Dictionary<int, string> _labels = new();       // classId -> display label (first seen)
        readonly Dictionary<(int Cls, int Cx, int Cy), List<(Ray3D Ray, DateTime When)>> _rayBuckets = new();

        (double X, double Y) _droneNow;
        readonly List<(double X, double Y, double Z)> _dronePath = new();
        (double Lat, double Lon, double X, double Y)? _gpsAnchor;

        readonly record struct VoxelKey(int X, int Y, int Z, int Cls);

        sealed class CloudPoint
        {
            public VoxelKey Key;
            public int ClassId;
            public string Label = "";
            public int Observations;
            public double SumConf;
            public DateTime FirstSeen, LastSeen;
            public double MeanX, MeanY, MeanZ;                  // Survey3D frame (Z up = altitude)
            public double M2X, M2Y, M2Z;                        // Welford sum-of-squared-deviations
            public bool Elevated;                               // lifted by multi-view fuse vs ground-cast
            public float Confidence;

            public float DetConfAvg => Observations > 0 ? (float)(SumConf / Observations) : 0f;
            // Pooled positional spread (metres). Doubles as the reported "estimated positional error".
            public double ErrorM => Observations > 1 ? Math.Sqrt((M2X + M2Y + M2Z) / (Observations - 1)) : double.NaN;
        }

        VoxelKey KeyOf(double x, double y, double z, int cls) => new(
            (int)Math.Floor(x / VoxelSizeM), (int)Math.Floor(y / VoxelSizeM), (int)Math.Floor(z / VoxelSizeM), cls);

        // ---- telemetry feed (same shape/semantics as TriangulationStore) ----
        public void UpdateDronePosition(double x, double y, double altM, double lat = double.NaN, double lon = double.NaN)
        {
            lock (_gate)
            {
                _droneNow = (x, y);
                if (_dronePath.Count == 0 ||
                    RayGeometry.Distance(x, y, _dronePath[^1].X, _dronePath[^1].Y) > 0.5)
                    _dronePath.Add((x, y, altM));
                if (!double.IsNaN(lat) && !double.IsNaN(lon)) _gpsAnchor = (lat, lon, x, y);
            }
        }

        public bool HasGpsFix { get { lock (_gate) return _gpsAnchor != null; } }

        /// <summary>Local X/Y (north/east metres) -> lat/lon via flat-earth offset from the live GPS
        /// anchor. Null until telemetry with a fix has arrived. Same approximation as the 2D map.</summary>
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

        /// <summary>Fold one ground-plane observation into the cloud. <paramref name="ned"/> is the
        /// ray/ground hit in AirSim NED (Z down); stored internally as altitude-up. Finds the nearest
        /// same-class point within <see cref="MergeDistanceM"/> (its own voxel + 26 neighbours) and
        /// refines it, or starts a new point.</summary>
        public void AddGroundObservation(Vec3 ned, int classId, string label, float detConf, DateTime when)
            => AddObservation(ned.X, ned.Y, -ned.Z, classId, label, detConf, when, elevated: false);

        /// <summary>Register one line-of-sight ray for multi-view fusion. No-op unless
        /// <see cref="EnableElevatedLift"/>. <paramref name="anchorXY"/> - when the caller has one (the
        /// 2D bearing-triangulated fix for this same detection, from TriangulationStore) - is what the
        /// ray gets bucketed by, NOT its own single-view ground-cast: bucketing by a ray's own noisy
        /// ground intersection is circular (the very instability this exists to fix would scatter the
        /// SAME real object's rays into different buckets before convergence gets a chance to run).
        /// Falls back to the ray's own ground-cast only for a first, not-yet-triangulated sighting.
        /// Once enough well-separated viewpoints in a bucket agree (residual gate), that fused point is
        /// folded in - for any point, not just tall ones; convergence quality is the trust signal.
        /// Returns the fused NED point when this call caused a converged fuse to land (so a caller like
        /// the orbit-scan lock can re-anchor itself on it instead of a single noisy ground-cast), else
        /// null.</summary>
        public Vec3? AddRayObservation(Ray3D ray, int classId, string label, float detConf, DateTime when, (double X, double Y)? anchorXY = null)
        {
            if (!EnableElevatedLift) return null;
            (double X, double Y)? bucketXY = anchorXY ?? ToXY(RayGeometry3D.IntersectGround(ray, GroundZ, MaxGroundRangeM));
            if (bucketXY is not { } xy) return null;   // no stable anchor and the ray doesn't reach the ground either
            lock (_gate)
            {
                if (!_labels.ContainsKey(classId)) _labels[classId] = label;
                var key = (classId, (int)Math.Floor(xy.X / LiftCellM), (int)Math.Floor(xy.Y / LiftCellM));
                if (!_rayBuckets.TryGetValue(key, out var bucket)) _rayBuckets[key] = bucket = new();
                bucket.Add((ray, when));
                if (bucket.Count > LiftBucketCap) bucket.RemoveRange(0, bucket.Count - LiftBucketCap);
                return TryLift(bucket, classId, label, detConf, when);
            }
        }

        static (double X, double Y)? ToXY(Vec3? v) => v is { } p ? (p.X, p.Y) : null;

        // Fuse a bucket's rays; if they converge tightly from a real baseline, fold the result in as a
        // refined observation (regardless of its height - see the tunables' comment above). Returns the
        // fused point when one was folded in, else null.
        Vec3? TryLift(List<(Ray3D Ray, DateTime When)> bucket, int classId, string label, float detConf, DateTime when)
        {
            if (bucket.Count < MinLiftRays) return null;
            var rays = bucket.Select(b => b.Ray).ToList();
            // Require real baseline: max pairwise origin separation.
            double maxBase = 0;
            for (int i = 0; i < rays.Count; i++)
                for (int j = i + 1; j < rays.Count; j++)
                    maxBase = Math.Max(maxBase, (rays[i].Origin - rays[j].Origin).Length);
            if (maxBase < MinBaselineM) return null;

            var fused = RayGeometry3D.FuseRays3D(rays);
            if (fused is not { } p) return null;
            // A near-degenerate bundle (rays close to parallel, even if MinBaselineM technically passes)
            // can fuse to an implausibly distant point while still reporting a deceptively LOW residual -
            // nearly-parallel lines stay close together over long distances, so the residual check alone
            // doesn't catch it. Same failure mode already fixed for the ground-anchor path (a real
            // export showed one object's fused fix land 100+ metres off); cap it here too rather than
            // inject a stray point into the cloud.
            double distFromRays = rays.Average(r => (p - r.Origin).Length);
            if (distFromRays > MaxGroundRangeM) return null;
            double resid = rays.Average(r => PointRayDistance(p, r));
            if (resid > MaxLiftResidualM) return null;            // rays don't actually agree - don't trust it
            AddObservation(p.X, p.Y, -p.Z, classId, label, detConf, when, elevated: true);
            return p;
        }

        static double PointRayDistance(Vec3 p, Ray3D r)
        {
            var w = p - r.Origin;
            var along = r.Dir * w.Dot(r.Dir);
            return (w - along).Length;
        }

        void AddObservation(double x, double y, double z, int classId, string label, float detConf, DateTime when, bool elevated)
        {
            lock (_gate)
            {
                if (!_labels.ContainsKey(classId)) _labels[classId] = label;
                var p = FindNear(x, y, z, classId) ?? NewPoint(x, y, z, classId, when);
                Fold(p, x, y, z, detConf, when, elevated);
                ReindexOrMerge(p);
            }
        }

        CloudPoint NewPoint(double x, double y, double z, int classId, DateTime when)
        {
            var key = KeyOf(x, y, z, classId);
            var p = new CloudPoint { Key = key, ClassId = classId, Label = _labels[classId], FirstSeen = when, MeanX = x, MeanY = y, MeanZ = z };
            _points[key] = p;
            return p;
        }

        // Own voxel first, then the 26 neighbours, for the nearest same-class point within tolerance.
        CloudPoint? FindNear(double x, double y, double z, int classId)
        {
            int cx = (int)Math.Floor(x / VoxelSizeM), cy = (int)Math.Floor(y / VoxelSizeM), cz = (int)Math.Floor(z / VoxelSizeM);
            CloudPoint? best = null; double bestD = MergeDistanceM;
            for (int dx = -1; dx <= 1; dx++)
                for (int dy = -1; dy <= 1; dy++)
                    for (int dz = -1; dz <= 1; dz++)
                    {
                        if (!_points.TryGetValue(new VoxelKey(cx + dx, cy + dy, cz + dz, classId), out var q)) continue;
                        double d = Math.Sqrt((q.MeanX - x) * (q.MeanX - x) + (q.MeanY - y) * (q.MeanY - y) + (q.MeanZ - z) * (q.MeanZ - z));
                        if (d <= bestD) { bestD = d; best = q; }
                    }
            return best;
        }

        static void Fold(CloudPoint p, double x, double y, double z, float detConf, DateTime when, bool elevated)
        {
            p.Observations++;
            double dx = x - p.MeanX; p.MeanX += dx / p.Observations; p.M2X += dx * (x - p.MeanX);
            double dy = y - p.MeanY; p.MeanY += dy / p.Observations; p.M2Y += dy * (y - p.MeanY);
            double dz = z - p.MeanZ; p.MeanZ += dz / p.Observations; p.M2Z += dz * (z - p.MeanZ);
            p.SumConf += detConf;
            p.LastSeen = when;
            if (elevated) p.Elevated = true;
            p.Confidence = ComputeConfidence(p);
        }

        // The running mean can move across a grid boundary. Keep the spatial index with it so later
        // observations still find the point instead of creating a parallel fragment.
        void ReindexOrMerge(CloudPoint p)
        {
            var newKey = KeyOf(p.MeanX, p.MeanY, p.MeanZ, p.ClassId);
            if (newKey == p.Key) return;
            if (_points.TryGetValue(newKey, out var existing) && !ReferenceEquals(existing, p))
            {
                MergeInto(existing, p);
                _points.Remove(p.Key);
                return;
            }
            _points.Remove(p.Key);
            p.Key = newKey;
            _points[newKey] = p;
        }

        static void MergeInto(CloudPoint target, CloudPoint source)
        {
            if (source.Observations == 0) return;
            if (target.Observations == 0)
            {
                target.Observations = source.Observations; target.SumConf = source.SumConf;
                target.FirstSeen = source.FirstSeen; target.LastSeen = source.LastSeen;
                target.MeanX = source.MeanX; target.MeanY = source.MeanY; target.MeanZ = source.MeanZ;
                target.M2X = source.M2X; target.M2Y = source.M2Y; target.M2Z = source.M2Z;
                target.Elevated = source.Elevated; target.Confidence = source.Confidence;
                return;
            }
            int n1 = target.Observations, n2 = source.Observations, n = n1 + n2;
            void Combine(ref double mean, ref double m2, double otherMean, double otherM2)
            {
                double delta = otherMean - mean;
                mean += delta * n2 / n;
                m2 += otherM2 + delta * delta * n1 * n2 / n;
            }
            Combine(ref target.MeanX, ref target.M2X, source.MeanX, source.M2X);
            Combine(ref target.MeanY, ref target.M2Y, source.MeanY, source.M2Y);
            Combine(ref target.MeanZ, ref target.M2Z, source.MeanZ, source.M2Z);
            target.Observations = n;
            target.SumConf += source.SumConf;
            target.FirstSeen = target.FirstSeen <= source.FirstSeen ? target.FirstSeen : source.FirstSeen;
            target.LastSeen = target.LastSeen >= source.LastSeen ? target.LastSeen : source.LastSeen;
            target.Elevated |= source.Elevated;
            target.Confidence = ComputeConfidence(target);
        }

        // Confidence blends: how many times we've seen it (saturating), the detector's own confidence,
        // and how tightly the observations agree (low spread = high trust). All in [0,1].
        static float ComputeConfidence(CloudPoint p)
        {
            double obsFactor = 1.0 - Math.Exp(-p.Observations / 4.0);      // ~0.22@1, ~0.63@4, ~0.92@10
            double err = p.ErrorM;
            double agree = double.IsNaN(err) ? 0.5 : 1.0 / (1.0 + err);    // 1 m spread -> 0.5
            double c = 0.5 * obsFactor + 0.3 * p.DetConfAvg + 0.2 * agree;
            return (float)Math.Clamp(c, 0.0, 1.0);
        }

        /// <summary>Drop points that never earned trust: below <paramref name="minConfidence"/> AND not
        /// seen again within <paramref name="maxUnseenAge"/> of now. Keeps one-off phantom crossings
        /// from accumulating while never touching well-supported geometry.</summary>
        public int Prune(float minConfidence, TimeSpan maxUnseenAge)
        {
            lock (_gate)
            {
                var now = DateTime.UtcNow;
                var dead = new List<VoxelKey>();
                foreach (var (k, p) in _points)
                    if (p.Confidence < minConfidence && (now - p.LastSeen) > maxUnseenAge) dead.Add(k);
                foreach (var k in dead) _points.Remove(k);
                return dead.Count;
            }
        }

        /// <summary>Drops every point currently stored under <paramref name="label"/>. Used by
        /// AirSimPanel.RunCarve right before injecting a fresh Solidify shell: without this, the
        /// pre-existing "billboard fill" points folded in for that object while it was only being
        /// passively watched (before it got locked, or a bad early single-view ground-cast) stay in the
        /// cloud right alongside the new carved shell - a correct, tightly-shaped deer sitting inside/
        /// next to a stale, coarse blob of the same label. The carve is meant to REPLACE the billboard
        /// guess for that object, not sit next to it, and repeated live re-carves (MaybeLiveCarve) would
        /// otherwise also keep piling up a fresh shell on top of the previous cycle's shell every pass.</summary>
        public int RemoveLabel(string label)
        {
            lock (_gate)
            {
                var dead = new List<VoxelKey>();
                foreach (var (k, p) in _points)
                    if (string.Equals(p.Label, label, StringComparison.OrdinalIgnoreCase)) dead.Add(k);
                foreach (var k in dead) _points.Remove(k);
                return dead.Count;
            }
        }

        /// <summary>Atomically replaces one locked target's local region with a carved shell. Matching
        /// the label alone is unsafe because a scene may contain many instances of the same class.</summary>
        public int ReplaceRegionWithShell(string label, int classId, double centerX, double centerY, double radiusM,
            IReadOnlyList<Vec3> shellPoints, float detConf, DateTime when)
        {
            lock (_gate)
            {
                if (!_labels.ContainsKey(classId)) _labels[classId] = label;
                double limit = Math.Max(0.1, radiusM) * 1.25;
                var dead = new List<VoxelKey>();
                foreach (var (key, point) in _points)
                {
                    if (point.ClassId != classId || !string.Equals(point.Label, label, StringComparison.OrdinalIgnoreCase)) continue;
                    if (RayGeometry.Distance(point.MeanX, point.MeanY, centerX, centerY) <= limit) dead.Add(key);
                }
                foreach (var key in dead) _points.Remove(key);

                // Use the carve grid as fixed keys while inserting. This is private to this locked
                // operation, so no live capture observes a temporary global merge setting.
                double carveVoxel = Math.Max(0.01, radiusM / Math.Max(1, Math.Ceiling(radiusM / VoxelSizeM)));
                foreach (var ned in shellPoints)
                {
                    double x = ned.X, y = ned.Y, z = -ned.Z;
                    var key = new VoxelKey((int)Math.Floor(x / carveVoxel), (int)Math.Floor(y / carveVoxel), (int)Math.Floor(z / carveVoxel), classId);
                    if (!_points.TryGetValue(key, out var point))
                    {
                        point = new CloudPoint { Key = key, ClassId = classId, Label = label, FirstSeen = when, MeanX = x, MeanY = y, MeanZ = z };
                        _points[key] = point;
                    }
                    Fold(point, x, y, z, detConf, when, elevated: true);
                }
                return dead.Count;
            }
        }

        public void Clear() { lock (_gate) { _points.Clear(); _labels.Clear(); _dronePath.Clear(); _rayBuckets.Clear(); } }

        public int Count { get { lock (_gate) return _points.Count; } }

        /// <summary>Immutable snapshot for rendering/export - the only read path, taken under lock.</summary>
        public Snapshot GetSnapshot()
        {
            lock (_gate)
            {
                var pts = new List<CloudPointView>(_points.Count);
                foreach (var p in _points.Values)
                    pts.Add(new CloudPointView(p.MeanX, p.MeanY, p.MeanZ, p.ClassId, p.Label,
                        p.Observations, p.Confidence, p.DetConfAvg, p.ErrorM, p.FirstSeen, p.LastSeen, p.Elevated));
                var drone = new List<(double X, double Y, double Z)>(_dronePath);
                return new Snapshot(pts, drone, _droneNow, _gpsAnchor != null);
            }
        }

        public sealed record Snapshot(
            IReadOnlyList<CloudPointView> Points,
            IReadOnlyList<(double X, double Y, double Z)> DronePath,
            (double X, double Y) Drone,
            bool HasGps);
    }
}
