namespace HS175D
{
    /// <summary>
    /// Accumulates ground-cast 3D line segments (LineGraph edges lifted through CameraModel +
    /// RayGeometry3D.IntersectGround) across a flight - the wireframe analog of PointCloudModel's point
    /// accumulation, feeding Cloud View's new line layer. Stored Z-up (altitude), same convention
    /// PointCloudModel.AddGroundObservation flips NED into, for Survey3D-style rendering.
    ///
    /// v1 - deliberately simple: no cross-frame deduplication/fusion, so re-observing the same real
    /// edge just adds another near-duplicate segment rather than refining one. Getting the whole
    /// pose-capture -> ground-cast -> accumulate -> render pipeline working end-to-end came first;
    /// real fusion (matching a new segment against nearby existing ones) is a planned follow-up once
    /// this is visible against real footage. Also: every vertex is ground-cast (Z=0), which is correct
    /// for curbs/roads/building-base lines but wrong-height for rooflines/elevated edges until a real
    /// height model exists - a known, visible placeholder, not a bug to chase yet.
    /// </summary>
    public sealed class LineCloud3D
    {
        // Bounds growth from a long hover re-observing the same structure - oldest dropped first.
        public int MaxSegments = 20000;

        readonly object _gate = new();
        readonly List<(Vec3 A, Vec3 B)> _segments = new();

        /// <summary>Adds edges given in NED (Z=down, matching RayGeometry3D/CameraModel's own frame) -
        /// flipped to Z-up on the way in, same as PointCloudModel.AddGroundObservation.</summary>
        public void AddEdges(IEnumerable<(Vec3 A, Vec3 B)> nedEdges)
        {
            lock (_gate)
            {
                foreach (var (a, b) in nedEdges)
                    _segments.Add((new Vec3(a.X, a.Y, -a.Z), new Vec3(b.X, b.Y, -b.Z)));
                int excess = _segments.Count - MaxSegments;
                if (excess > 0) _segments.RemoveRange(0, excess);
            }
        }

        public void Clear() { lock (_gate) _segments.Clear(); }
        public int Count { get { lock (_gate) return _segments.Count; } }
        public IReadOnlyList<(Vec3 A, Vec3 B)> GetSnapshot() { lock (_gate) return _segments.ToList(); }
    }
}
