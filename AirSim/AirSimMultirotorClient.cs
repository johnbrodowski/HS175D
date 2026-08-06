using MessagePack;

namespace HS175D.AirSim
{
    /// <summary>Decoded subset of AirSim's MultirotorState/KinematicsState (see
    /// MultirotorRpcLibAdaptors.hpp) - position in the sim's local NED frame (metres), attitude in
    /// degrees from the orientation quaternion, landed state from the LandedState enum (0=Landed,
    /// 1=Flying). VxMps/VyMps/VzMps are linear_velocity straight from kinematics_estimated, same
    /// NED convention as X/Y/Z (+z down, so climbing is negative VzMps).</summary>
    /// <summary>Lat/Lon/GpsAltM come from getMultirotorState's gps_location (a GeoPoint), which is the
    /// sim's own geodetic position derived from the OriginGeopoint in settings.json. They're 0 when the
    /// telemetry came from GetGroundTruthKinematics, which carries no GPS at all.</summary>
    public readonly record struct AirSimTelemetry(
        double X, double Y, double Z,
        double RollDeg, double PitchDeg, double YawDeg,
        int LandedState,
        double VxMps, double VyMps, double VzMps,
        double Lat = 0, double Lon = 0, double GpsAltM = 0);

    /// <summary>Camera pose returned by AirSim alongside an image. It is already a world-space NED
    /// pose for the exact rendered frame, so reconstruction must prefer it to a later vehicle-state
    /// query or locally cached telemetry.</summary>
    public readonly record struct AirSimCameraPose(
        double X, double Y, double Z,
        double W, double Qx, double Qy, double Qz,
        long TimestampNs);

    /// <summary>One synchronized colour/depth capture from <c>simGetImages</c>. SceneBgr is BGR24 and
    /// DepthPlanarM holds one metre value per pixel. Both images and the camera pose are from the same
    /// server-side capture batch.</summary>
    public sealed record AirSimRgbdFrame(
        byte[] SceneBgr,
        float[] DepthPlanarM,
        int Width,
        int Height,
        AirSimCameraPose CameraPose,
        double HorizontalFovDeg);

    /// <summary>
    /// Everything this app needs from AirSim's multirotor RPC API, built directly against the
    /// method names/param shapes in AirSim's own C++ source (MultirotorRpcLibClient.cpp,
    /// RpcLibClientBase.cpp) since no official C# client exists. Default AirSim RPC port is 41451;
    /// vehicle_name="" addresses the default/only vehicle (confirmed via RpcLibClientBase.hpp's own
    /// default parameters).
    /// </summary>
    public sealed class AirSimMultirotorClient : IDisposable
    {
        readonly MsgpackRpcClient _rpc = new();
        const string VehicleName = "";

        public bool Connected => _rpc.Connected;

        public void Connect(string host, int port = 41451) => _rpc.Connect(host, port);
        public void Disconnect() => _rpc.Disconnect();

        public bool Ping() => (bool)_rpc.Call("ping", (ref MessagePackWriter w) => w.WriteArrayHeader(0))!;

        public void EnableApiControl(bool enabled) => _rpc.Call("enableApiControl", (ref MessagePackWriter w) =>
        {
            w.WriteArrayHeader(2);
            w.Write(enabled);
            w.Write(VehicleName);
        });

        public bool ArmDisarm(bool arm) => (bool)_rpc.Call("armDisarm", (ref MessagePackWriter w) =>
        {
            w.WriteArrayHeader(2);
            w.Write(arm);
            w.Write(VehicleName);
        })!;

        public void Reset() => _rpc.Call("reset", (ref MessagePackWriter w) => w.WriteArrayHeader(0));

        // takeoff/land/hover legitimately block server-side for up to timeoutSec (land especially -
        // a real controlled descent from hover altitude routinely takes longer than the client's
        // default 5s read timeout, which cuts the RPC off client-side while AirSim is still mid-
        // descent and doing nothing wrong). Give the socket at least as long as we told AirSim it
        // could take, plus a margin for message/round-trip overhead.
        public void Takeoff(float timeoutSec = 20f) => _rpc.Call("takeoff", (ref MessagePackWriter w) =>
        {
            w.WriteArrayHeader(2);
            w.Write(timeoutSec);
            w.Write(VehicleName);
        }, timeoutMs: (int)(timeoutSec * 1000) + 5000);

        public void Land(float timeoutSec = 20f) => _rpc.Call("land", (ref MessagePackWriter w) =>
        {
            w.WriteArrayHeader(2);
            w.Write(timeoutSec);
            w.Write(VehicleName);
        }, timeoutMs: (int)(timeoutSec * 1000) + 5000);

        public void Hover() => _rpc.Call("hover", (ref MessagePackWriter w) =>
        {
            w.WriteArrayHeader(1);
            w.Write(VehicleName);
        });

        /// <summary>Streams one manual-control tick while API control is enabled, body-frame
        /// velocity based (vx=forward, vy=right, vz=down, all m/s; yawRateDeg=deg/s) - this is what
        /// makes releasing the stick actually STOP the vehicle and hold position, matching the real
        /// drone's feel. moveByRC (below) is deliberately NOT used: AirSim's simple_flight firmware
        /// only ever copies RC input into the flight goal when has_api_control_ is FALSE (see
        /// OffboardApi::update() in AirLib/include/.../simple_flight/firmware/OffboardApi.hpp) - once
        /// EnableApiControl(true) is called, moveByRC is a silent no-op. An earlier version of this
        /// used moveByRollPitchYawrateThrottle (raw tilt-angle + open-loop thrust) instead - that has
        /// no velocity feedback at all, so centering the stick only zeroed ACCELERATION, not
        /// velocity: any speed already built up just kept coasting instead of stopping, which is
        /// exactly backwards from how the real drone behaves. moveByVelocityBodyFrame drives the
        /// goal through SimpleFlight's actual velocity-hold controller (setGoalAndMode again, so it
        /// still respects API control same as takeoff/land/hover) - commanding 0 velocity makes it
        /// actively brake and hold, not just stop accelerating. DrivetrainType.MaxDegreeOfFreedom
        /// (0) is used so yaw can be steered independently of travel direction, matching a normal
        /// stick-flown quad.
        /// Call at least every 60ms while airborne - Params.hpp's api_goal_timeout is only 60ms, past
        /// that simple_flight force-holds position for safety and ignores further goal updates until
        /// api_goal_timeout is met again.
        ///
        /// durationSec is NOT a hint - MultirotorApiBase::moveByVelocityBodyFrame blocks server-side
        /// for the FULL duration via waitForFunction() before responding (confirmed in
        /// AirLib/src/vehicles/multirotor/api/MultirotorApiBase.cpp, same pattern as the angle-based
        /// call this replaced), so this call's round-trip latency is effectively >= durationSec.
        /// 0.02s measured as the practical floor (going smaller didn't help further) - keep it small.</summary>
        public void MoveByStick(float vx, float vy, float vz, float yawRateDeg, float durationSec = 0.02f) =>
            _rpc.Call("moveByVelocityBodyFrame", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(7);   // vx, vy, vz, duration, drivetrain, yaw_mode, vehicle_name
                w.Write(vx);
                w.Write(vy);
                w.Write(vz);
                w.Write(durationSec);
                w.Write(0);   // DrivetrainType.MaxDegreeOfFreedom
                w.WriteMapHeader(2);
                w.Write("is_rate"); w.Write(true);
                w.Write("yaw_or_rate"); w.Write(yawRateDeg);
                w.Write(VehicleName);
            });

        /// <summary>RC pass-through - only affects flight while API control is OFF (see MoveByStick's
        /// doc above); kept for completeness/HITL-style testing, not used by AirSimPanel's sticks.</summary>
        public void MoveByRC(float roll, float pitch, float throttle, float yaw) => _rpc.Call("moveByRC", (ref MessagePackWriter w) =>
        {
            w.WriteArrayHeader(2);
            w.WriteMapHeader(11);
            w.Write("timestamp"); w.Write(0L);
            w.Write("pitch"); w.Write(pitch);
            w.Write("roll"); w.Write(roll);
            w.Write("throttle"); w.Write(throttle);
            w.Write("yaw"); w.Write(yaw);
            w.Write("left_z"); w.Write(0f);
            w.Write("right_z"); w.Write(0f);
            w.Write("switches"); w.Write(0);
            w.Write("vendor_id"); w.Write("");
            w.Write("is_initialized"); w.Write(true);
            w.Write("is_valid"); w.Write(true);
            w.Write(VehicleName);
        });

        /// <summary>simGetGroundTruthKinematics - exact sim state, no estimator noise, cheapest of
        /// the telemetry calls (just position/orientation/velocity, unlike getMultirotorState which
        /// also carries collision/gps/rc_data).</summary>
        public AirSimTelemetry GetGroundTruthKinematics()
        {
            var result = _rpc.Call("simGetGroundTruthKinematics", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(1);
                w.Write(VehicleName);
            });
            var map = AsMap(result);
            var pos = AsMap(map["position"]);
            var ori = AsMap(map["orientation"]);
            var vel = AsMap(map["linear_velocity"]);
            var (roll, pitch, yaw) = QuatToEulerDeg(
                ToDouble(ori["w_val"]), ToDouble(ori["x_val"]), ToDouble(ori["y_val"]), ToDouble(ori["z_val"]));
            return new AirSimTelemetry(
                ToDouble(pos["x_val"]), ToDouble(pos["y_val"]), ToDouble(pos["z_val"]),
                roll, pitch, yaw, 0,
                ToDouble(vel["x_val"]), ToDouble(vel["y_val"]), ToDouble(vel["z_val"]));
        }

        /// <summary>getMultirotorState - adds landed_state (armed/flying/landed feedback) over
        /// GetGroundTruthKinematics, at the cost of a slightly larger response.</summary>
        public AirSimTelemetry GetMultirotorState()
        {
            var result = _rpc.Call("getMultirotorState", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(1);
                w.Write(VehicleName);
            });
            var map = AsMap(result);
            var kin = AsMap(map["kinematics_estimated"]);
            var pos = AsMap(kin["position"]);
            var ori = AsMap(kin["orientation"]);
            var vel = AsMap(kin["linear_velocity"]);
            var (roll, pitch, yaw) = QuatToEulerDeg(
                ToDouble(ori["w_val"]), ToDouble(ori["x_val"]), ToDouble(ori["y_val"]), ToDouble(ori["z_val"]));
            int landed = map.TryGetValue("landed_state", out var ls) ? Convert.ToInt32(ls) : 0;
            // gps_location is a GeoPoint on the MultirotorState - no extra RPC needed, it's already in
            // this response. Guarded because it's absent from the ground-truth-kinematics shape and
            // there's no reason to make telemetry fail over a missing optional field.
            double lat = 0, lon = 0, gpsAlt = 0;
            if (map.TryGetValue("gps_location", out var geo) && geo != null)
            {
                var g = AsMap(geo);
                if (g.TryGetValue("latitude", out var la)) lat = ToDouble(la);
                if (g.TryGetValue("longitude", out var lo)) lon = ToDouble(lo);
                if (g.TryGetValue("altitude", out var al)) gpsAlt = ToDouble(al);
            }
            return new AirSimTelemetry(
                ToDouble(pos["x_val"]), ToDouble(pos["y_val"]), ToDouble(pos["z_val"]),
                roll, pitch, yaw, landed,
                ToDouble(vel["x_val"]), ToDouble(vel["y_val"]), ToDouble(vel["z_val"]),
                lat, lon, gpsAlt);
        }

        /// <summary>simSetWind - a single world-frame NED Vector3r in m/s, applied to every vehicle.
        /// Persists until set again, so it's re-sent on connect rather than assumed to survive.</summary>
        public void SimSetWind(float vx, float vy, float vz) =>
            _rpc.Call("simSetWind", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(1);
                w.WriteMapHeader(3);
                w.Write("x_val"); w.Write(vx);
                w.Write("y_val"); w.Write(vy);
                w.Write("z_val"); w.Write(vz);
            });

        /// <summary>Repositions a camera - external=false targets camera "0", the vehicle's own
        /// onboard camera (APIPCamera::setCameraPose's own parameter is literally named
        /// relative_pose in AirSim's C++ source, so the pose is relative to the vehicle body, no
        /// per-frame repose needed since it just rides along automatically). external=true instead
        /// targets AirSim's world "ExternalCamera" actor (the one ViewMode="Manual" points the
        /// visible window at - see WriteViewMode's comment) - confirmed via PIPCamera.cpp that BOTH
        /// paths call the identical SetActorRelativeLocation, but ExternalCamera isn't attached to
        /// the vehicle at all (it's a standalone level actor), so for it "relative" means relative to
        /// nothing, i.e. world-absolute - the pose must be recomputed and resent every tick to
        /// actually track the vehicle (see AirSimPanel's camera-tracking loop). xyz in metres (NED:
        /// +x forward, +z down), angles in radians.</summary>
        public void SimSetCameraPose(string cameraName, float x, float y, float z, float pitchRad, float rollRad, float yawRad, bool external = false) =>
            _rpc.Call("simSetCameraPose", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(4);
                w.Write(cameraName);
                WritePose(ref w, x, y, z, pitchRad, rollRad, yawRad);
                w.Write(VehicleName);
                w.Write(external);
            });

        /// <summary>simGetCameraInfo - reads back AirSim's own idea of the camera's pose (position +
        /// orientation, relative to the vehicle body for a non-external camera, same "relative_pose"
        /// convention SimSetCameraPose's own doc comment already notes) and its current FOV. Used to
        /// check the CameraOffsetX/CameraOffsetZ constants CameraModel.Build assumes against what
        /// AirSim is actually applying, rather than trusting a guessed mount offset blind - a real
        /// mismatch here (or between this and what SimSetCameraPose was told to set) is direct
        /// evidence the "camera pivot vs vehicle origin" assumption is off, not just a display quirk.</summary>
        public (Vec3 PositionBody, double RollDeg, double PitchDeg, double YawDeg, double FovDeg) SimGetCameraInfo(string cameraName = "0", bool external = false)
        {
            var result = _rpc.Call("simGetCameraInfo", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(3);
                w.Write(cameraName);
                w.Write(VehicleName);
                w.Write(external);
            });
            var map = AsMap(result);
            var pose = AsMap(map["pose"]);
            var pos = AsMap(pose["position"]);
            var ori = AsMap(pose["orientation"]);
            var (roll, pitch, yaw) = QuatToEulerDeg(
                ToDouble(ori["w_val"]), ToDouble(ori["x_val"]), ToDouble(ori["y_val"]), ToDouble(ori["z_val"]));
            double fov = map.TryGetValue("fov", out var fv) ? ToDouble(fv) : 0;
            return (new Vec3(ToDouble(pos["x_val"]), ToDouble(pos["y_val"]), ToDouble(pos["z_val"])), roll, pitch, yaw, fov);
        }

        /// <summary>True optical zoom (narrower FOV = more zoomed in), not a physical dolly move -
        /// AirSim's own simSetCameraFov RPC, confirmed 4-arg shape (camera_name, fov_degrees,
        /// vehicle_name, external) via RpcLibClientBase.hpp. AirSim's own CameraDefaults default is
        /// 90 degrees.</summary>
        public void SimSetCameraFov(string cameraName, float fovDegrees, bool external = false) =>
            _rpc.Call("simSetCameraFov", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(4);
                w.Write(cameraName);
                w.Write(fovDegrees);
                w.Write(VehicleName);
                w.Write(external);
            });

        /// <summary>One PNG-compressed frame from the given camera (ImageType.Scene=0). This is a
        /// one-shot RPC capture, not a real video stream - AirSim's client API has no dedicated
        /// streaming protocol for external/chase views, so polling this in a loop is the only
        /// option and will look more like a slideshow than smooth video (expect single-digit to
        /// low-teens FPS depending on round-trip + encode/decode overhead).</summary>
        public byte[] SimGetImage(string cameraName = "0", bool external = false)
        {
            var result = _rpc.Call("simGetImage", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(4);
                w.Write(cameraName);
                w.Write(0);   // ImageType.Scene
                w.Write(VehicleName);
                w.Write(external);
            }, timeoutMs: 3000);
            return result switch
            {
                byte[] b => b,
                object[] arr => Array.ConvertAll(arr, o => Convert.ToByte(o)),
                null => Array.Empty<byte>(),
                _ => throw new AirSimRpcException($"unexpected simGetImage result type {result.GetType().Name}")
            };
        }

        /// <summary>Runs an arbitrary Unreal console command server-side (e.g. "DisableAllScreenMessages"
        /// to hide AirSim's own on-screen log/debug text - relevant now that window capture shows the
        /// whole window, warts and all, unlike simGetImage which only ever rendered a clean camera
        /// image). Confirmed against AirSim's own RpcLibServerBase.cpp - simRunConsoleCommand(command)
        /// forwards straight to Unreal's console, so anything you could type into it works here too.</summary>
        public bool SimRunConsoleCommand(string command)
        {
            var result = _rpc.Call("simRunConsoleCommand", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(1);
                w.Write(command);
            });
            return result is bool b && b;
        }

        /// <summary>Names of every actor in the level whose name matches <paramref name="nameRegex"/>
        /// (server-side std::regex, so ".*" lists all, "[Dd]eer.*" just the deer). AirSim's
        /// simListSceneObjects - the discovery step for destroy/spawn: you can't cull what you can't
        /// name. Empty on any failure (AirSim not running, method unsupported).</summary>
        public string[] SimListSceneObjects(string nameRegex = ".*")
        {
            var result = _rpc.Call("simListSceneObjects", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(1);
                w.Write(nameRegex);
            }, timeoutMs: 5000);
            return result is object[] arr ? Array.ConvertAll(arr, o => o?.ToString() ?? "") : Array.Empty<string>();
        }

        /// <summary>Names of the mesh/blueprint assets cooked into the running build that
        /// simSpawnObject can instantiate. Colosseum/newer-AirSim only; older servers don't implement
        /// it and this returns empty - in which case spawning is limited to asset names you already
        /// know exist in the environment.</summary>
        public string[] SimListAssets()
        {
            var result = _rpc.Call("simListAssets", (ref MessagePackWriter w) => w.WriteArrayHeader(0), timeoutMs: 5000);
            return result is object[] arr ? Array.ConvertAll(arr, o => o?.ToString() ?? "") : Array.Empty<string>();
        }

        /// <summary>Removes a level actor by exact name (from SimListSceneObjects). Returns true if the
        /// server found and destroyed it. Note some environment actors are engine-managed and may
        /// respawn or refuse destruction - the return value and a follow-up list are the ground truth.</summary>
        public bool SimDestroyObject(string objectName)
        {
            var result = _rpc.Call("simDestroyObject", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(1);
                w.Write(objectName);
            });
            return result is bool b && b;
        }

        /// <summary>Spawns <paramref name="assetName"/> as a new actor named <paramref name="objectName"/>
        /// at NED position (x,y,z), uniform <paramref name="scale"/>. Returns the actual name the server
        /// assigned (it may append a suffix to keep names unique), or "" on failure. Only assets present
        /// in the build spawn (see SimListAssets); physics off by default so it sits where placed.</summary>
        public string SimSpawnObject(string objectName, string assetName, float x, float y, float z,
            float scale = 1f, bool physicsEnabled = false, bool isBlueprint = false)
        {
            var result = _rpc.Call("simSpawnObject", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(6);
                w.Write(objectName);
                w.Write(assetName);
                WritePose(ref w, x, y, z, 0f, 0f, 0f);
                w.WriteMapHeader(3);                       // Vector3r scale
                w.Write("x_val"); w.Write(scale);
                w.Write("y_val"); w.Write(scale);
                w.Write("z_val"); w.Write(scale);
                w.Write(physicsEnabled);
                w.Write(isBlueprint);
            }, timeoutMs: 5000);
            return result?.ToString() ?? "";
        }

        /// <summary>Teleports the vehicle to an NED position + yaw (simSetVehiclePose). Instant, not a
        /// flight - used to jump to a saved spot. ignoreCollision keeps it from being rejected if the
        /// destination overlaps geometry. Angles in radians; z is NED (negative = above ground).</summary>
        public void SimSetVehiclePose(float x, float y, float z, float yawRad, bool ignoreCollision = true) =>
            _rpc.Call("simSetVehiclePose", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(3);
                WritePose(ref w, x, y, z, 0f, 0f, yawRad);
                w.Write(ignoreCollision);
                w.Write(VehicleName);
            });

        /// <summary>Ground-truth NED position of a named level actor (simGetObjectPose). AirSim returns a
        /// pose full of NaNs when the object doesn't exist, so a NaN position -> null. Used to score the
        /// vision cloud against reality: where did we THINK the object was vs where it actually is.</summary>
        public (double X, double Y, double Z)? SimGetObjectPose(string objectName)
        {
            var result = _rpc.Call("simGetObjectPose", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(1);
                w.Write(objectName);
            });
            if (result is not IDictionary<object, object> pose ||
                !pose.TryGetValue("position", out var pv) || pv is not IDictionary<object, object> pos)
                return null;
            double gx = pos.TryGetValue("x_val", out var xv) ? Convert.ToDouble(xv) : double.NaN;
            double gy = pos.TryGetValue("y_val", out var yv) ? Convert.ToDouble(yv) : double.NaN;
            double gz = pos.TryGetValue("z_val", out var zv) ? Convert.ToDouble(zv) : double.NaN;
            return double.IsNaN(gx) || double.IsNaN(gy) ? null : (gx, gy, gz);
        }

        /// <summary>Raw (uncompressed) BGR24 pixels via simGetImages (plural) with compress=false -
        /// skips PNG encode server-side and decode client-side entirely, unlike SimGetImage above,
        /// at the cost of a bigger transfer (irrelevant on localhost). ImageRequest/ImageResponse
        /// use MSGPACK_DEFINE_MAP in AirSim's C++ (RpcLibAdaptorsBase.hpp), hence the map-of-fields
        /// writes below instead of positional array elements like every other call in this file.
        /// Returns (pixels, width, height); pixels is empty on any failure.</summary>
        public (byte[] Pixels, int Width, int Height) SimGetImageRaw(string cameraName = "0", bool external = false)
        {
            var result = _rpc.Call("simGetImages", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(3);
                w.WriteArrayHeader(1);          // vector<ImageRequest>, one request
                w.WriteMapHeader(4);
                w.Write("camera_name"); w.Write(cameraName);
                w.Write("image_type"); w.Write(0);   // ImageType.Scene
                w.Write("pixels_as_float"); w.Write(false);
                w.Write("compress"); w.Write(false);
                w.Write(VehicleName);
                w.Write(external);
            }, timeoutMs: 3000);

            if (result is not object[] responses || responses.Length == 0) return (Array.Empty<byte>(), 0, 0);
            if (responses[0] is not IDictionary<object, object> map) return (Array.Empty<byte>(), 0, 0);

            byte[] pixels = map.TryGetValue("image_data_uint8", out var pv) && pv is byte[] b ? b : Array.Empty<byte>();
            int width = map.TryGetValue("width", out var wv) ? Convert.ToInt32(wv) : 0;
            int height = map.TryGetValue("height", out var hv) ? Convert.ToInt32(hv) : 0;
            return (pixels, width, height);
        }

        /// <summary>Captures aligned RGB and metric planar depth in one AirSim RPC. Returning null is a
        /// deliberate signal that this simulator/camera cannot provide a safe dense reconstruction
        /// frame; callers must not fall back to guessed depth or stale telemetry.</summary>
        public AirSimRgbdFrame? SimGetRgbdFrame(double horizontalFovDeg, out string? failureReason, string cameraName = "0", bool external = false)
        {
            failureReason = null;
            var result = _rpc.Call("simGetImages", (ref MessagePackWriter w) =>
            {
                w.WriteArrayHeader(3);
                w.WriteArrayHeader(2);
                WriteImageRequest(ref w, cameraName, imageType: 0, pixelsAsFloat: false); // Scene
                WriteImageRequest(ref w, cameraName, imageType: 1, pixelsAsFloat: true);  // DepthPlanar
                w.Write(VehicleName);
                w.Write(external);
            }, timeoutMs: 5000);

            if (result is not object[] responses || responses.Length < 2 ||
                responses[0] is not IDictionary<object, object> scene ||
                responses[1] is not IDictionary<object, object> depth)
            {
                failureReason = $"unexpected simGetImages response shape ({result?.GetType().Name ?? "null"})";
                return null;
            }

            byte[] bgr = scene.TryGetValue("image_data_uint8", out var bgrValue) && bgrValue is byte[] bytes
                ? bytes : Array.Empty<byte>();
            float[] depths = depth.TryGetValue("image_data_float", out var depthValue)
                ? ToFloatArray(depthValue) : Array.Empty<float>();
            int width = scene.TryGetValue("width", out var widthValue) ? Convert.ToInt32(widthValue) : 0;
            int height = scene.TryGetValue("height", out var heightValue) ? Convert.ToInt32(heightValue) : 0;
            int depthWidth = depth.TryGetValue("width", out var depthWidthValue) ? Convert.ToInt32(depthWidthValue) : 0;
            int depthHeight = depth.TryGetValue("height", out var depthHeightValue) ? Convert.ToInt32(depthHeightValue) : 0;
            if (width <= 0 || height <= 0)
            {
                failureReason = $"invalid scene dimensions {width}x{height}";
                return null;
            }
            if (depthWidth <= 0 || depthHeight <= 0)
            {
                failureReason = $"invalid depth dimensions {depthWidth}x{depthHeight}";
                return null;
            }
            if (bgr.Length != width * height * 3)
            {
                failureReason = $"scene byte length {bgr.Length} != expected {width * height * 3} (image_data_uint8 present: {bgrValue != null})";
                return null;
            }
            if (depths.Length != depthWidth * depthHeight)
            {
                failureReason = $"depth float length {depths.Length} != expected {depthWidth * depthHeight} (image_data_float present: {depthValue != null}, raw type: {depthValue?.GetType().Name ?? "null"})";
                return null;
            }
            // AirSim's settings.json lets Scene and DepthPlanar be configured at different capture
            // resolutions per camera - a genuine mismatch, not an error. Resample depth (nearest -
            // it's already coarser than colour in practice, so this is an upscale) onto the scene's
            // pixel grid so the rest of the pipeline can keep indexing both arrays by the same (u,v).
            if (depthWidth != width || depthHeight != height)
                depths = ResampleNearest(depths, depthWidth, depthHeight, width, height);

            if (!TryReadCameraPose(scene, out var scenePose))
            {
                failureReason = "scene response missing/invalid camera_position or camera_orientation";
                return null;
            }
            if (!TryReadCameraPose(depth, out var depthPose))
            {
                failureReason = "depth response missing/invalid camera_position or camera_orientation";
                return null;
            }
            if (!SameCapture(scenePose, depthPose))
            {
                failureReason = string.Create(System.Globalization.CultureInfo.InvariantCulture,
                    $"scene/depth pose mismatch - scene ts={scenePose.TimestampNs} pos=({scenePose.X:F4},{scenePose.Y:F4},{scenePose.Z:F4}) vs depth ts={depthPose.TimestampNs} pos=({depthPose.X:F4},{depthPose.Y:F4},{depthPose.Z:F4})");
                return null;
            }

            return new AirSimRgbdFrame(bgr, depths, width, height, scenePose, horizontalFovDeg);
        }

        static void WriteImageRequest(ref MessagePackWriter w, string cameraName, int imageType, bool pixelsAsFloat)
        {
            w.WriteMapHeader(4);
            w.Write("camera_name"); w.Write(cameraName);
            w.Write("image_type"); w.Write(imageType);
            w.Write("pixels_as_float"); w.Write(pixelsAsFloat);
            w.Write("compress"); w.Write(false);
        }

        static bool TryReadCameraPose(IDictionary<object, object> map, out AirSimCameraPose pose)
        {
            pose = default;
            if (!map.TryGetValue("camera_position", out var positionValue) ||
                !map.TryGetValue("camera_orientation", out var orientationValue))
                return false;
            try
            {
                var position = AsMap(positionValue);
                var orientation = AsMap(orientationValue);
                long timestamp = map.TryGetValue("time_stamp", out var timestampValue) ? Convert.ToInt64(timestampValue) : 0;
                pose = new AirSimCameraPose(
                    ToDouble(position["x_val"]), ToDouble(position["y_val"]), ToDouble(position["z_val"]),
                    ToDouble(orientation["w_val"]), ToDouble(orientation["x_val"]),
                    ToDouble(orientation["y_val"]), ToDouble(orientation["z_val"]), timestamp);
                return double.IsFinite(pose.X) && double.IsFinite(pose.Y) && double.IsFinite(pose.Z) &&
                       double.IsFinite(pose.W) && double.IsFinite(pose.Qx) && double.IsFinite(pose.Qy) && double.IsFinite(pose.Qz);
            }
            catch { return false; }
        }

        // AirSim doesn't guarantee bit-identical position/orientation between the Scene and DepthPlanar
        // sub-captures inside one simGetImages batch - the sim clock can advance a tick between them
        // while the vehicle is moving, so an exact-equality check (the original eps=1e-4/timestamp==
        // version) rejected essentially every in-flight frame. Reject a real desync instead of bit-exact
        // equality: same real-world tolerance (position distance + quaternion angle) the reconstruction
        // session's own ShouldAccept already uses to decide "meaningfully different pose".
        static bool SameCapture(AirSimCameraPose a, AirSimCameraPose b)
        {
            const double maxPositionDriftM = 0.05, maxAngleDriftDeg = 1.0;
            double dx = a.X - b.X, dy = a.Y - b.Y, dz = a.Z - b.Z;
            if (Math.Sqrt(dx * dx + dy * dy + dz * dz) > maxPositionDriftM) return false;
            double dot = Math.Clamp(Math.Abs(a.W * b.W + a.Qx * b.Qx + a.Qy * b.Qy + a.Qz * b.Qz), -1.0, 1.0);
            return 2.0 * Math.Acos(dot) * 180.0 / Math.PI <= maxAngleDriftDeg;
        }

        static float[] ResampleNearest(float[] src, int srcW, int srcH, int dstW, int dstH)
        {
            var dst = new float[dstW * dstH];
            for (int y = 0; y < dstH; y++)
            {
                int sy = Math.Min(srcH - 1, y * srcH / dstH);
                int rowSrc = sy * srcW, rowDst = y * dstW;
                for (int x = 0; x < dstW; x++)
                    dst[rowDst + x] = src[rowSrc + Math.Min(srcW - 1, x * srcW / dstW)];
            }
            return dst;
        }

        static float[] ToFloatArray(object? value)
        {
            if (value is float[] floats) return floats;
            if (value is not Array values) return Array.Empty<float>();
            var result = new float[values.Length];
            for (int i = 0; i < values.Length; i++)
            {
                try { result[i] = Convert.ToSingle(values.GetValue(i)); }
                catch { return Array.Empty<float>(); }
            }
            return result;
        }

        static void WritePose(ref MessagePackWriter w, float x, float y, float z, float pitchRad, float rollRad, float yawRad)
        {
            var (qw, qx, qy, qz) = EulerToQuat(rollRad, pitchRad, yawRad);
            w.WriteMapHeader(2);
            w.Write("position");
            w.WriteMapHeader(3);
            w.Write("x_val"); w.Write(x);
            w.Write("y_val"); w.Write(y);
            w.Write("z_val"); w.Write(z);
            w.Write("orientation");
            w.WriteMapHeader(4);
            w.Write("w_val"); w.Write(qw);
            w.Write("x_val"); w.Write(qx);
            w.Write("y_val"); w.Write(qy);
            w.Write("z_val"); w.Write(qz);
        }

        static (float w, float x, float y, float z) EulerToQuat(float roll, float pitch, float yaw)
        {
            float cy = MathF.Cos(yaw * 0.5f), sy = MathF.Sin(yaw * 0.5f);
            float cp = MathF.Cos(pitch * 0.5f), sp = MathF.Sin(pitch * 0.5f);
            float cr = MathF.Cos(roll * 0.5f), sr = MathF.Sin(roll * 0.5f);
            return (
                cr * cp * cy + sr * sp * sy,
                sr * cp * cy - cr * sp * sy,
                cr * sp * cy + sr * cp * sy,
                cr * cp * sy - sr * sp * cy);
        }

        static IDictionary<object, object> AsMap(object? o) =>
            o as IDictionary<object, object> ?? throw new AirSimRpcException($"expected a map, got {o?.GetType().Name ?? "null"}");

        static double ToDouble(object o) => Convert.ToDouble(o);

        static (double rollDeg, double pitchDeg, double yawDeg) QuatToEulerDeg(double w, double x, double y, double z)
        {
            double sinr_cosp = 2 * (w * x + y * z);
            double cosr_cosp = 1 - 2 * (x * x + y * y);
            double roll = Math.Atan2(sinr_cosp, cosr_cosp);

            double sinp = 2 * (w * y - z * x);
            double pitch = Math.Abs(sinp) >= 1 ? Math.CopySign(Math.PI / 2, sinp) : Math.Asin(sinp);

            double siny_cosp = 2 * (w * z + x * y);
            double cosy_cosp = 1 - 2 * (y * y + z * z);
            double yaw = Math.Atan2(siny_cosp, cosy_cosp);

            const double toDeg = 180.0 / Math.PI;
            return (roll * toDeg, pitch * toDeg, yaw * toDeg);
        }

        public void Dispose() => _rpc.Dispose();
    }
}
