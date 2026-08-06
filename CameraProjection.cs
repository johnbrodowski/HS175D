namespace HS175D
{
    /// <summary>
    /// Pinhole camera + drone-attitude model that turns an image pixel into a world-space line of
    /// sight - the geometric heart of the vision point cloud. Everything is computed in AirSim's own
    /// NED frame (X=north, Y=east, Z=DOWN) so the drone's Euler angles from telemetry drop straight in
    /// with no re-derivation, matching the yaw convention the 2D triangulator already uses (yaw 0 =
    /// +X/north, 90 = +Y/east).
    ///
    /// Build() folds the whole per-frame transform (body attitude · camera tilt, plus the forward
    /// camera offset) into one 3x3 + origin so a frame with thousands of sampled pixels only pays for
    /// a matrix-vector multiply each, not a full re-composition. Ray() is then a pure function of the
    /// pixel.
    ///
    /// Sanity anchors (worth keeping in mind if a result looks wrong): centre pixel, level attitude,
    /// tilt 0 -> ray points along the current yaw heading, horizontal. Tilt -pi/2 (camera pitched
    /// fully down) -> ray points straight down (+Z), so it hits the ground directly below the drone.
    /// </summary>
    public readonly struct CameraModel
    {
        readonly Vec3 _origin;                                  // camera position, NED metres
        readonly double _m00, _m01, _m02,
                        _m10, _m11, _m12,
                        _m20, _m21, _m22;                       // camera-axes -> NED rotation (tilt folded in)
        readonly double _tanH, _tanV, _halfW, _halfH;

        CameraModel(Vec3 origin,
            double m00, double m01, double m02,
            double m10, double m11, double m12,
            double m20, double m21, double m22,
            double tanH, double tanV, double halfW, double halfH)
        {
            _origin = origin;
            _m00 = m00; _m01 = m01; _m02 = m02;
            _m10 = m10; _m11 = m11; _m12 = m12;
            _m20 = m20; _m21 = m21; _m22 = m22;
            _tanH = tanH; _tanV = tanV; _halfW = halfW; _halfH = halfH;
        }

        public Vec3 Origin => _origin;

        /// <summary>Unit boresight direction in NED - the camera-frame forward axis (1,0,0) rotated into
        /// the world, i.e. exactly Ray(imageCenter) without the extra work of building a pixel ray.</summary>
        public Vec3 Forward => new(_m00, _m10, _m20);

        /// <param name="droneAltM">Altitude above the ground plane (metres, positive up) - i.e. -Z_ned.</param>
        /// <param name="cameraOffsetForwardM">Camera mount offset ahead of the body origin (+X body).</param>
        /// <param name="cameraOffsetDownM">Camera mount offset below the body origin (+Z body / down).</param>
        public static CameraModel Build(
            double droneX, double droneY, double droneAltM,
            double yawDeg, double pitchDeg, double rollDeg, double cameraTiltRad,
            double cameraOffsetForwardM, double cameraOffsetDownM,
            double hFovDeg, int imageW, int imageH)
        {
            double psi = yawDeg * Math.PI / 180.0;
            double theta = pitchDeg * Math.PI / 180.0;
            double phi = rollDeg * Math.PI / 180.0;
            double cps = Math.Cos(psi), sps = Math.Sin(psi);
            double cth = Math.Cos(theta), sth = Math.Sin(theta);
            double cph = Math.Cos(phi), sph = Math.Sin(phi);

            // Body(forward,right,down) -> NED(north,east,down) DCM, standard aerospace 3-2-1 (yaw,pitch,roll).
            double r00 = cth * cps, r01 = sph * sth * cps - cph * sps, r02 = cph * sth * cps + sph * sps;
            double r10 = cth * sps, r11 = sph * sth * sps + cph * cps, r12 = cph * sth * sps - sph * cps;
            double r20 = -sth,      r21 = sph * cth,                   r22 = cph * cth;

            // Camera tilt = an extra pitch about the body right-axis (Y). +tilt raises the boresight,
            // -tilt lowers it toward the ground. Ry(tilt) maps camera axes -> body axes.
            double ct = Math.Cos(cameraTiltRad), st = Math.Sin(cameraTiltRad);
            // t = Ry(tilt): [ ct 0 st ; 0 1 0 ; -st 0 ct ]

            // M = R_bn * Ry(tilt)  (camera axes -> NED)
            double m00 = r00 * ct + r02 * (-st), m01 = r01, m02 = r00 * st + r02 * ct;
            double m10 = r10 * ct + r12 * (-st), m11 = r11, m12 = r10 * st + r12 * ct;
            double m20 = r20 * ct + r22 * (-st), m21 = r21, m22 = r20 * st + r22 * ct;

            // Camera position: drone NED origin + the mount offset rotated into NED.
            var droneNed = new Vec3(droneX, droneY, -droneAltM);
            var offBody = new Vec3(cameraOffsetForwardM, 0.0, cameraOffsetDownM);
            var offNed = new Vec3(
                r00 * offBody.X + r01 * offBody.Y + r02 * offBody.Z,
                r10 * offBody.X + r11 * offBody.Y + r12 * offBody.Z,
                r20 * offBody.X + r21 * offBody.Y + r22 * offBody.Z);
            var origin = droneNed + offNed;

            double tanH = Math.Tan(hFovDeg * Math.PI / 180.0 / 2.0);
            double aspect = imageW > 0 ? (double)imageH / imageW : 1.0;
            double tanV = tanH * aspect;                 // square pixels: vertical FOV follows the aspect ratio

            return new CameraModel(origin,
                m00, m01, m02, m10, m11, m12, m20, m21, m22,
                tanH, tanV, imageW / 2.0, imageH / 2.0);
        }

        /// <summary>Builds directly from the camera world pose embedded in an AirSim image response.
        /// Unlike <see cref="Build"/>, this does not infer the camera from vehicle telemetry, mount
        /// offsets, or commanded tilt.</summary>
        public static CameraModel BuildFromAirSimPose(AirSim.AirSimCameraPose pose, double hFovDeg, int imageW, int imageH)
        {
            double w = pose.W, x = pose.Qx, y = pose.Qy, z = pose.Qz;
            double norm = Math.Sqrt(w * w + x * x + y * y + z * z);
            if (norm < 1e-9) throw new ArgumentException("AirSim camera orientation is invalid.", nameof(pose));
            w /= norm; x /= norm; y /= norm; z /= norm;
            double m00 = 1 - 2 * (y * y + z * z), m01 = 2 * (x * y - w * z), m02 = 2 * (x * z + w * y);
            double m10 = 2 * (x * y + w * z), m11 = 1 - 2 * (x * x + z * z), m12 = 2 * (y * z - w * x);
            double m20 = 2 * (x * z - w * y), m21 = 2 * (y * z + w * x), m22 = 1 - 2 * (x * x + y * y);
            double tanH = Math.Tan(hFovDeg * Math.PI / 360.0);
            double tanV = tanH * (imageW > 0 ? (double)imageH / imageW : 1.0);
            return new CameraModel(new Vec3(pose.X, pose.Y, pose.Z),
                m00, m01, m02, m10, m11, m12, m20, m21, m22,
                tanH, tanV, imageW / 2.0, imageH / 2.0);
        }

        /// <summary>Line of sight through image pixel (u,v) - u right, v down, origin at the top-left,
        /// same pixel convention YOLO boxes/masks use. Direction is a unit vector in NED.</summary>
        public Ray3D Ray(double u, double v)
        {
            double xn = (u - _halfW) / _halfW;           // -1 (left) .. +1 (right)
            double yn = (v - _halfH) / _halfH;           // -1 (top)  .. +1 (bottom)
            // Camera-frame ray (forward, right, down) before rotation into the world.
            double cx = 1.0, cy = xn * _tanH, cz = yn * _tanV;
            var dir = new Vec3(
                _m00 * cx + _m01 * cy + _m02 * cz,
                _m10 * cx + _m11 * cy + _m12 * cz,
                _m20 * cx + _m21 * cy + _m22 * cz).Normalized();
            return new Ray3D(_origin, dir);
        }

        /// <summary>True compass bearing of the ray through pixel (u,v), projected onto the horizontal
        /// plane - same convention as <see cref="Ray2D"/>.BearingDeg (0 = north/+X, 90 = east/+Y), so
        /// the result drops straight into the 2D bearing triangulator. This replaces the old
        /// yaw + (pixel-offset-fraction * halfFOV) approximation used at every AddAutoDetection call
        /// site: that formula implicitly assumes a level, untilted camera - it has no tilt/pitch/roll
        /// term at all, so a pixel's true azimuth silently drifts from the approximation as soon as the
        /// camera points anywhere other than level, and the drift gets worse toward the frame edges on
        /// a wide FOV. This is exact at any attitude/tilt: it's just the already-correct 3D ray's
        /// horizontal direction (the same Ray() used for ground-casting), so bearing-only triangulation
        /// stays accurate with the camera angled down, not just at 0 deg.</summary>
        public double AzimuthDeg(double u, double v)
        {
            var dir = Ray(u, v).Dir;
            return Math.Atan2(dir.Y, dir.X) * 180.0 / Math.PI;
        }

        /// <summary>Convenience: pixel -> ground-plane hit in NED, or null if the ray misses the plane
        /// (points up / too oblique). <paramref name="maxRangeM"/> rejects near-horizon fabrications.</summary>
        public Vec3? GroundPoint(double u, double v, double groundZ = 0.0, double maxRangeM = 150.0)
            => RayGeometry3D.IntersectGround(Ray(u, v), groundZ, maxRangeM);

        /// <summary>Places a ray at a fixed depth along the camera boresight rather than intersecting a
        /// plane - the "billboard" alternative to <see cref="GroundPoint"/>. Once one pixel of an object
        /// (its ground-contact point) has established how far away the object actually is, every other
        /// pixel of that SAME object is placed at that same depth instead of being ground-cast on its
        /// own - ground-casting every mask pixel independently is what smeared tall objects into long
        /// streaks (a pixel near the top of a person or building travels much further before its ray
        /// would reach the ground than a pixel at their feet). This keeps the object's footprint
        /// accurate while giving it real vertical extent.</summary>
        public Vec3 ProjectAtDepth(Ray3D ray, double depthAlongBoresight)
        {
            double denom = ray.Dir.Dot(Forward);
            if (Math.Abs(denom) < 1e-6) denom = denom < 0 ? -1e-6 : 1e-6;
            double t = depthAlongBoresight / denom;
            return ray.Origin + ray.Dir * t;
        }

        /// <summary>Deprojects AirSim DepthPlanar: the value is forward camera-axis depth, not radial
        /// ray length. This keeps off-centre pixels metrically correct.</summary>
        public Vec3 ProjectPlanarDepth(double u, double v, double depthForwardM)
        {
            double xn = (u - _halfW) / _halfW;
            double yn = (v - _halfH) / _halfH;
            double cf = depthForwardM, cr = xn * _tanH * depthForwardM, cd = yn * _tanV * depthForwardM;
            return new Vec3(
                _origin.X + _m00 * cf + _m01 * cr + _m02 * cd,
                _origin.Y + _m10 * cf + _m11 * cr + _m12 * cd,
                _origin.Z + _m20 * cf + _m21 * cr + _m22 * cd);
        }

        /// <summary>Rough real-world width and height of a detection box, in metres, at a known depth
        /// along the boresight. Casts rays through the box's left/right edges (width) and top/bottom
        /// edges (height) and projects each to <paramref name="depthAlongBoresight"/> - the same
        /// angular-size × depth trick <see cref="ProjectAtDepth"/> uses - then measures the two spans.
        /// Rough because it assumes the whole box sits at one depth (a flat billboard), which is exactly
        /// the fidelity the world-model view wants: enough to size a placeholder box/cylinder, not a
        /// precise measurement. Left/Right and Top/Bottom are pixel coordinates in the same convention
        /// as <see cref="Ray"/> (u right, v down, origin top-left).</summary>
        public (double WidthM, double HeightM) EstimateSpanM(int left, int top, int right, int bottom, double depthAlongBoresight)
        {
            double midU = (left + right) / 2.0, midV = (top + bottom) / 2.0;
            var wL = ProjectAtDepth(Ray(left, midV), depthAlongBoresight);
            var wR = ProjectAtDepth(Ray(right, midV), depthAlongBoresight);
            var hT = ProjectAtDepth(Ray(midU, top), depthAlongBoresight);
            var hB = ProjectAtDepth(Ray(midU, bottom), depthAlongBoresight);
            return ((wR - wL).Length, (hB - hT).Length);
        }

        /// <summary>The inverse of <see cref="Ray"/>: a world-space NED point -> the image pixel (u,v) it
        /// projects to, or null if it sits behind the camera. Rotates the point into camera axes with
        /// Mᵀ (M is orthonormal so its transpose is its inverse), then does the perspective divide.
        /// Used to draw world-anchored overlays (the forward ground reticle, the boresight look-line) onto
        /// the live video. Result may fall outside the frame - the caller clips.</summary>
        public PointF? Project(Vec3 worldPoint)
        {
            double vx = worldPoint.X - _origin.X, vy = worldPoint.Y - _origin.Y, vz = worldPoint.Z - _origin.Z;
            // Camera-frame components = Mᵀ · v  (forward, right, down).
            double cf = _m00 * vx + _m10 * vy + _m20 * vz;
            if (cf <= 1e-6) return null;                       // behind the image plane
            double cr = _m01 * vx + _m11 * vy + _m21 * vz;
            double cd = _m02 * vx + _m12 * vy + _m22 * vz;
            double xn = (cr / cf) / _tanH;                     // -1 (left) .. +1 (right)
            double yn = (cd / cf) / _tanV;                     // -1 (top)  .. +1 (bottom)
            return new PointF((float)(_halfW * (1 + xn)), (float)(_halfH * (1 + yn)));
        }

        /// <summary>The camera-frame forward component (Project's own "cf") for a world point - positive
        /// means in front of the image plane, non-positive means behind. Exposed so a caller drawing a
        /// LINE (not just a point) can clip it to the visible half at the exact near-plane crossing
        /// instead of just dropping the whole segment when one endpoint fails Project - depth is linear
        /// in world position, so the crossing point is a simple linear interpolation between two
        /// ForwardDepth values.</summary>
        public double ForwardDepth(Vec3 worldPoint) =>
            _m00 * (worldPoint.X - _origin.X) + _m10 * (worldPoint.Y - _origin.Y) + _m20 * (worldPoint.Z - _origin.Z);
    }
}
