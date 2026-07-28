namespace HS175D
{
    /// <summary>
    /// Minimal orthographic yaw/pitch orbit camera for the live world-model view (WorldMapForm). A
    /// fresh, self-contained extraction of the same hand-rolled orbit-camera math Survey3DForm and
    /// PointCloudForm each carry their own copy of - deliberately NOT shared with those two (they keep
    /// working as-is, untouched) so this can't regress them, while still not adding a third inline copy
    /// buried in a form.
    ///
    /// World frame matches the rest of the point-cloud pipeline: X=north, Y=east, Z=up (metres).
    /// Orthographic on purpose - no perspective divide / near-plane clipping to get wrong, and at this
    /// scale it reads fine; "distance" only feeds the painter's-algorithm depth sort, it does not scale
    /// rendered size. Zoom is a direct pixels-per-metre <see cref="Scale"/>, same mental model as the
    /// other views' wheel-zoom.
    /// </summary>
    public sealed class OrbitCamera3D
    {
        public double YawDeg = 45;
        public double PitchDeg = 28;
        public double Scale = 20;                 // pixels per metre
        public Vec3 Target;
        const double CamDistanceM = 200;          // arbitrary - only feeds the depth sort, not the projection

        /// <summary>An immutable projector for one paint pass: bakes the camera basis + the current
        /// canvas size so every vertex in a frame projects consistently. Take one per Paint, then call
        /// <see cref="Project"/> for each world point.</summary>
        public readonly struct Projector
        {
            readonly Vec3 _pos, _right, _up, _forward;
            readonly double _scale, _halfW, _halfH;

            internal Projector(Vec3 pos, Vec3 right, Vec3 up, Vec3 forward, double scale, double halfW, double halfH)
            {
                _pos = pos; _right = right; _up = up; _forward = forward;
                _scale = scale; _halfW = halfW; _halfH = halfH;
            }

            /// <summary>World point -> (screen pixel, depth). Depth is distance along the view forward -
            /// larger = farther - used only to sort draws back-to-front, not for sizing.</summary>
            public (System.Drawing.PointF Screen, double Depth) Project(Vec3 world)
            {
                var rel = world - _pos;
                double sx = rel.Dot(_right), sy = rel.Dot(_up), depth = rel.Dot(_forward);
                var screen = new System.Drawing.PointF(
                    (float)(_halfW + sx * _scale),
                    (float)(_halfH - sy * _scale));
                return (screen, depth);
            }

            /// <summary>Right axis in world space - lets the caller convert a screen-plane drag into a
            /// world-space target shift for panning without rebuilding the basis.</summary>
            public Vec3 Right => _right;
            public Vec3 Up => _up;

            /// <summary>Pixels per metre. Orthographic, so a world length in the view plane maps to
            /// exactly length*Scale pixels regardless of direction - used to size screen-space billboards
            /// (tree canopies, capsules) without projecting extra points.</summary>
            public double PixelsPerMetre => _scale;
        }

        public Projector BuildProjector(int canvasWidth, int canvasHeight)
        {
            double yawRad = YawDeg * System.Math.PI / 180;
            double pitchRad = System.Math.Clamp(PitchDeg, -89.0, 89.0) * System.Math.PI / 180;
            double cy = System.Math.Cos(yawRad), sy = System.Math.Sin(yawRad);
            double cp = System.Math.Cos(pitchRad), sp = System.Math.Sin(pitchRad);
            var dirFromTarget = new Vec3(cp * cy, cp * sy, sp);   // unit vector: target -> camera
            var pos = Target + dirFromTarget * CamDistanceM;
            var forward = (dirFromTarget * -1.0).Normalized();
            var worldUp = new Vec3(0, 0, 1);
            var right = Cross(forward, worldUp).Normalized();
            if (right.Length < 1e-9) right = new Vec3(1, 0, 0);   // looking straight up/down - arbitrary fallback
            var up = Cross(right, forward);
            return new Projector(pos, right, up, forward, Scale, canvasWidth / 2.0, canvasHeight / 2.0);
        }

        static Vec3 Cross(Vec3 a, Vec3 b) =>
            new(a.Y * b.Z - a.Z * b.Y, a.Z * b.X - a.X * b.Z, a.X * b.Y - a.Y * b.X);
    }
}
