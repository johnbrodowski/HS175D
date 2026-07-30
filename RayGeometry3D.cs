namespace HS175D
{
    /// <summary>Minimal double-precision 3-vector. Deliberately not System.Numerics.Vector3 (float):
    /// the rest of this project's geometry (ObjectTriangulation, Survey3DForm) works in doubles, and
    /// at metre scale over ~150 m ranges the float rounding on repeated ray/normal-equation math is
    /// worth avoiding. Frame is whatever the caller uses; the point-cloud pipeline builds these in
    /// AirSim NED (X=north, Y=east, Z=down).</summary>
    public readonly record struct Vec3(double X, double Y, double Z)
    {
        public static Vec3 operator +(Vec3 a, Vec3 b) => new(a.X + b.X, a.Y + b.Y, a.Z + b.Z);
        public static Vec3 operator -(Vec3 a, Vec3 b) => new(a.X - b.X, a.Y - b.Y, a.Z - b.Z);
        public static Vec3 operator *(Vec3 a, double s) => new(a.X * s, a.Y * s, a.Z * s);
        public double Dot(Vec3 o) => X * o.X + Y * o.Y + Z * o.Z;
        public double Length => Math.Sqrt(X * X + Y * Y + Z * Z);
        public Vec3 Normalized() { double l = Length; return l < 1e-12 ? this : this * (1.0 / l); }
    }

    /// <summary>A 3D ray: an origin and a UNIT direction. The 3D analog of <see cref="Ray2D"/> - where
    /// the 2D triangulator collapses everything to a compass bearing, this keeps the full line-of-sight
    /// so a pixel can be projected to the ground plane or crossed against other views in 3D.</summary>
    public readonly record struct Ray3D(Vec3 Origin, Vec3 Dir);

    /// <summary>Pure 3D geometry, no UI/threading. The two depth mechanisms the point cloud uses both
    /// live here: casting one ray onto a known ground plane (the dense, correspondence-free backbone),
    /// and least-squares fusing N rays to a single 3D point (lifting elevated features off the plane).</summary>
    public static class RayGeometry3D
    {
        // Same conditioning threshold as RayGeometry.Fuse (2D) - see FuseRays3D for why a
        // nonzero determinant alone isn't enough to trust the solve.
        const double MinConditionRatio = 0.02;

        /// <summary>Where a ray meets the horizontal plane Z = <paramref name="groundZ"/> (AirSim NED, so
        /// the takeoff ground is Z=0 and a camera above it sits at negative Z). Null if the ray is not
        /// pointing down toward the plane, if the hit is behind the origin, or if it lands further than
        /// <paramref name="maxRangeM"/> away - a near-horizontal ray otherwise projects kilometres out,
        /// which is noise, not a measurement.</summary>
        public static Vec3? IntersectGround(Ray3D ray, double groundZ = 0.0, double maxRangeM = 150.0)
        {
            double dz = ray.Dir.Z;                 // +Z is down in NED; a downward ray has dz > 0
            if (dz <= 1e-6) return null;
            double t = (groundZ - ray.Origin.Z) / dz;
            if (t <= 0) return null;               // plane is behind the camera
            if (t > maxRangeM) return null;        // too oblique - reject rather than fabricate a far point
            return ray.Origin + ray.Dir * t;
        }

        /// <summary>Where a ray comes horizontally CLOSEST to the vertical line passing through
        /// (baseX, baseY) at any Z - the single-view-metrology "known vertical = ruler" trick: a wall's
        /// corner edge is vertical in the real world (constant X,Y, varying Z), so once one point on it
        /// has a trusted (X,Y) - typically from ground-casting its base - a ray through any OTHER pixel
        /// along that same edge tells you its height. Least-squares closest approach rather than an
        /// exact intersection, since a real ray and a real "vertical" edge almost never meet the ruler
        /// line exactly (pixel noise, lens distortion, imperfect edge extraction) - same spirit as
        /// FuseRays3D's least-squares ray bundle, just against a fixed line instead of other rays.
        /// Null if the ray is itself near-vertical (its XY direction is ~0), which leaves the horizontal
        /// closest-point undefined, or if the closest approach falls behind the camera.</summary>
        public static Vec3? IntersectVerticalLine(Ray3D ray, double baseX, double baseY)
        {
            double dx = ray.Dir.X, dy = ray.Dir.Y;
            double denom = dx * dx + dy * dy;
            if (denom < 1e-9) return null;
            double t = (dx * (baseX - ray.Origin.X) + dy * (baseY - ray.Origin.Y)) / denom;
            if (t <= 0) return null;
            return ray.Origin + ray.Dir * t;
        }

        /// <summary>Least-squares closest point to N&gt;=2 rays - the point minimizing total squared
        /// perpendicular distance to every line of sight. Each ray contributes its perpendicular
        /// projector (I - d·dᵀ) to a symmetric 3x3 normal-equations system, solved by cofactor inverse.
        /// The 3D sibling of <see cref="RayGeometry.Fuse"/>: more wide-baseline views genuinely tighten
        /// the fix instead of just averaging. Null if all rays are near-parallel (singular system).</summary>
        public static Vec3? FuseRays3D(IReadOnlyList<Ray3D> rays)
        {
            if (rays.Count < 2) return null;
            double m00 = 0, m01 = 0, m02 = 0, m11 = 0, m12 = 0, m22 = 0;
            double b0 = 0, b1 = 0, b2 = 0;
            foreach (var r in rays)
            {
                var d = r.Dir; var o = r.Origin;
                double pxx = 1 - d.X * d.X, pxy = -d.X * d.Y, pxz = -d.X * d.Z;
                double pyy = 1 - d.Y * d.Y, pyz = -d.Y * d.Z, pzz = 1 - d.Z * d.Z;
                m00 += pxx; m01 += pxy; m02 += pxz; m11 += pyy; m12 += pyz; m22 += pzz;
                b0 += pxx * o.X + pxy * o.Y + pxz * o.Z;
                b1 += pxy * o.X + pyy * o.Y + pyz * o.Z;
                b2 += pxz * o.X + pyz * o.Y + pzz * o.Z;
            }
            // Inverse of the symmetric 3x3 via cofactors.
            double c00 = m11 * m22 - m12 * m12;
            double c01 = m02 * m12 - m01 * m22;
            double c02 = m01 * m12 - m02 * m11;
            double det = m00 * c00 + m01 * c01 + m02 * c02;
            if (Math.Abs(det) < 1e-9) return null;
            // Reject near-degenerate bundles the same way RayGeometry.Fuse (2D) does - a nonzero
            // determinant alone doesn't mean the solve is trustworthy along every direction. Rather
            // than a full 3x3 eigen-decomposition, compare det against the Hadamard bound (product
            // of the diagonal): that ratio collapses toward 0 exactly when off-diagonal correlation
            // (rays converging from too narrow a spread of viewing angles) is eating the matrix's
            // rank, even while det stays technically nonzero - the same failure mode that fused one
            // real object 100+ metres off from a near-parallel ray bundle.
            double diagProd = m00 * m11 * m22;
            if (diagProd < 1e-9 || det / diagProd < MinConditionRatio) return null;
            double c11 = m00 * m22 - m02 * m02;
            double c12 = m02 * m01 - m00 * m12;
            double c22 = m00 * m11 - m01 * m01;
            double inv = 1.0 / det;
            double x = (c00 * b0 + c01 * b1 + c02 * b2) * inv;
            double y = (c01 * b0 + c11 * b1 + c12 * b2) * inv;
            double z = (c02 * b0 + c12 * b1 + c22 * b2) * inv;
            return new Vec3(x, y, z);
        }
    }
}
