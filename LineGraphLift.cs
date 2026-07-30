namespace HS175D
{
    /// <summary>
    /// Lifts a 2D LineGraph's vertices to 3D world positions (NED) via a two-pass single-view
    /// metrology approach - the concrete "approach 1" from the airsim-world-model-goal Tier-2 roadmap
    /// (associate a roofline with the vertical wall edge below it instead of tackling full vanishing-
    /// point math up front):
    ///
    ///   Pass 1 (ground-cast): every vertex is projected onto the ground plane (Z=groundZ) via
    ///     CameraModel.GroundPoint. Reliable for edges actually touching the ground (curbs,
    ///     foundations); numerically unstable for near-horizon rays (rooflines, anything elevated) -
    ///     see RayGeometry3D.IntersectGround's own doc comment. A vertex only counts as ground-trusted
    ///     if at least one of its incident edges' ground-cast length stays under maxLiftLenM - the same
    ///     signal DetectionLoop already used to reject the "starburst" noise, just applied per-vertex.
    ///
    ///   Pass 2 (vertical-wall lift): an untrusted vertex connected by a near-vertical 2D edge to a
    ///     TRUSTED neighbour borrows that neighbour's (X,Y) as a known point on a real-world vertical
    ///     line (a building's wall corner is vertical - constant X,Y, varying Z) and casts its own
    ///     camera ray against that line via RayGeometry3D.IntersectVerticalLine. This is what turns a
    ///     roofline vertex - pinned to ground height by pass 1 alone - into something with a real,
    ///     approximate altitude, PROVIDED this frame's graph actually connected it to the building's
    ///     vertical edge. A roofline with no visible connecting wall edge stays undetermined (null)
    ///     rather than guessing.
    ///
    ///   The recovered altitude is sanity-gated (0 &lt; altitude &lt;= maxHeightM) before being accepted -
    ///     a "vertical" 2D edge that isn't really a building's wall corner (noise, a shadow, an
    ///     unrelated near-vertical LSD segment) produces an arbitrary result through this same math,
    ///     including physically impossible NEGATIVE altitudes (below the ground-trusted anchor it was
    ///     borrowed from) - real walls only go up from their base. Rejected results just try the
    ///     vertex's other trusted neighbours instead of accepting garbage.
    /// </summary>
    public static class LineGraphLift
    {
        public readonly record struct Result(Vec3?[] Positions, bool[] GroundTrusted);

        public static Result Lift(LineGraph graph, CameraModel cam, double groundZ, double maxGroundRangeM,
            double maxLiftLenM, double verticalToleranceDeg = 25.0, double maxHeightM = 30.0)
        {
            int n = graph.Vertices.Count;
            var pos = new Vec3?[n];
            var trusted = new bool[n];

            var groundCast = new Vec3?[n];
            for (int i = 0; i < n; i++)
            {
                var v = graph.Vertices[i];
                groundCast[i] = cam.GroundPoint(v.X, v.Y, groundZ, maxGroundRangeM);
            }

            foreach (var (a, b) in graph.Edges)
            {
                if (groundCast[a] is { } ga && groundCast[b] is { } gb && (ga - gb).Length <= maxLiftLenM)
                {
                    trusted[a] = true; trusted[b] = true;
                }
            }
            for (int i = 0; i < n; i++) if (trusted[i]) pos[i] = groundCast[i];

            var adj = new List<int>[n];
            for (int i = 0; i < n; i++) adj[i] = new();
            foreach (var (a, b) in graph.Edges) { adj[a].Add(b); adj[b].Add(a); }

            for (int i = 0; i < n; i++)
            {
                if (trusted[i]) continue;   // already has a real, ground-trusted position
                var vi = graph.Vertices[i];
                foreach (int j in adj[i])
                {
                    if (!trusted[j]) continue;   // the anchor itself must be a real, trusted point
                    var vj = graph.Vertices[j];
                    float dx = vi.X - vj.X, dy = vi.Y - vj.Y;
                    float angleFromVerticalDeg = MathF.Atan2(MathF.Abs(dx), MathF.Abs(dy)) * 180f / MathF.PI;
                    if (angleFromVerticalDeg > verticalToleranceDeg) continue;   // not wall-like enough

                    var basePt = pos[j]!.Value;
                    var ray = cam.Ray(vi.X, vi.Y);
                    if (RayGeometry3D.IntersectVerticalLine(ray, basePt.X, basePt.Y) is { } lifted)
                    {
                        double altitudeM = -lifted.Z;   // NED: Z is down, altitude is -Z
                        if (altitudeM <= 0 || altitudeM > maxHeightM) continue;   // not a real wall - try another neighbour
                        pos[i] = lifted;
                        break;   // one good vertical anchor is enough
                    }
                }
            }

            return new Result(pos, trusted);
        }
    }
}
