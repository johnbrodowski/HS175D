using System.Diagnostics;
using System.Drawing.Drawing2D;
using System.Drawing.Imaging;
using System.Runtime.InteropServices;
using System.Text.Json.Nodes;
using HS175D.AirSim;

namespace HS175D
{
    /// <summary>
    /// Bench-test surface for driving an AirSim multirotor (AirSimNH etc.) instead of the real
    /// drone, so autonomy logic can be exercised against the sim's physics/telemetry before it ever
    /// touches hardware. Talks AirSim's RPC API via AirSim/MsgpackRpcClient.cs +
    /// AirSim/AirSimMultirotorClient.cs (hand-rolled - no official C# client exists). Deliberately
    /// separate from the real-drone control panels (Monitor/Inject/Replay/Telemetry) - nothing here
    /// touches Form1's UDP sockets or the WiFi protocol.
    ///
    /// Layout mirrors HS175D_MAUI's DronePage: full-bleed video with two self-centering joysticks
    /// (JoystickState.cs, same 0-255/128-centre convention as the MAUI Joystick) floating over the
    /// bottom corners, Mode-2 mapped exactly like DronePage.xaml.cs (left stick = yaw+throttle,
    /// right stick = roll+pitch), plus a HUD box in the corner instead of DronePage's status bars.
    /// The sticks are drawn directly onto the video bitmap (RecomposeVideo), not as separate
    /// overlapping Controls - see JoystickState.cs's doc comment for why the more obvious
    /// "transparent Control over a sibling PictureBox" approach doesn't actually work in WinForms.
    /// </summary>
    public sealed class AirSimPanel : UserControl
    {
        // Body-frame velocity stick scaling (m/s / deg-per-s at full deflection). Switched from
        // raw tilt-angle + open-loop-thrust control (moveByRollPitchYawrateThrottle) to velocity
        // control (moveByVelocityBodyFrame) specifically because the angle/thrust approach had no
        // velocity feedback: centring the stick zeroed ACCELERATION only, so the vehicle kept
        // coasting on whatever speed it had already built up instead of stopping - backwards from
        // how the real drone behaves (release stick -> it actively brakes and holds). Velocity
        // control fixes this: 0 commanded velocity on any axis makes SimpleFlight's own controller
        // brake to a stop and hold there, matching the real drone's feel on all axes including
        // throttle/altitude - and it also means no more hover-thrust calibration is needed (an
        // earlier version of this file hardcoded an empirically-measured HoverThrottle=0.594 for
        // the old open-loop throttle; that's gone, hover is just "commanded vertical velocity = 0"
        // now, handled by the same controller as everything else).
        // Bumped ~2.5x from the original 3.0/3.0/2.0/90 - operator feedback was that felt like the
        // real drone's "beginner" speed mode, and the real "normal" mode runs 2-3x faster.
        // Now operator-adjustable from the Flight panel rather than compile-time constants - a real
        // aircraft has selectable speed modes (beginner/normal/sport), and matching the airframe this
        // rig is rehearsing for matters more than any single hardcoded figure. Horizontal drives both
        // pitch and roll, exactly as the two equal constants it replaced did.
        volatile float _maxHorizSpeed = 7.5f;    // m/s, pitch/roll stick full deflection
        volatile float _maxVerticalSpeed = 5.0f; // m/s, throttle stick full deflection
        volatile float _maxYawRateDeg = 225f;    // deg/s, yaw stick full deflection

        // Low-pass filter (exponential smoothing, time-constant based) on the COMMANDED velocity -
        // NOT a fixed max-accel rate limiter, which was tried first and didn't work: a fixed m/s^2
        // cap lets SMALL stick nudges through almost instantly (e.g. a 0.5 m/s change ramps in
        // ~60ms at 8 m/s^2), so AirSim's own velocity controller still sees essentially a step input
        // and produces the same oscillatory pitch kick regardless (measured ~3 deg peak either way -
        // confirmed via a headless probe holding steady flight then applying small step vs. rate-
        // limited-ramp changes and sampling pitch at 20ms resolution). A time-constant filter instead
        // spreads EVERY change - small or large - over roughly the same duration, which measured
        // real improvement (~3.1deg unsmoothed -> ~1.9-2.1deg peak pitch at tau=0.8s, the most
        // reliably-better value tested against some run-to-run variance - tau=0.5s scored WORSE in
        // one run, plausibly a resonance-adjacent tau rather than measurement noise, hence not
        // splitting the difference). This mitigates AirSim's own underdamped step response, it
        // doesn't fully eliminate it - some residual tilt on a stick change is inherent to
        // SimpleFlight's controller tuning, not something achievable to fully erase from the client
        // side without the stick feeling sluggish. The max-speed bump above still lands at full
        // speed the same as before; this only changes how gradually a CHANGE in stick position is
        // felt, not the ceiling.
        const float VelocitySmoothingTau = 0.8f;   // seconds

        // Exponential smoothing approaches its target asymptotically and NEVER actually arrives. At
        // tau=0.8s a released stick still leaves ~5% of the old command 2.4s later, and it keeps
        // decaying without ever reaching zero - so the drone carried on slowly rotating and creeping
        // long after the sticks were centred, instead of stopping and holding like the real one.
        // Snapping the last sliver is what closes it out: the command reaches EXACTLY zero, and an
        // exact zero is what makes SimpleFlight actively brake and position-hold (see MoveByStick's
        // doc) rather than merely stop accelerating. Also applies at non-zero targets, so a held
        // stick settles on its speed instead of creeping up on it forever.
        const float VelocitySnap = 0.15f;   // m/s - hands over to position hold sooner; 15cm/s is a barely-visible crawl
        const float YawRateSnap = 2.0f;     // deg/s - imperceptible (one turn per ~3 min), crisper stop

        // Speeding up and slowing down are deliberately NOT symmetric. Moving away from zero uses
        // alphaUp (the operator-adjustable, possibly very gentle rate); moving back toward zero always
        // uses alphaDown, the responsive one. See _tiltAggressiveness for why.
        static float Approach(float cur, float target, float alphaUp, float alphaDown, float snap)
        {
            float alpha = MathF.Abs(target) < MathF.Abs(cur) ? alphaDown : alphaUp;
            cur += (target - cur) * alpha;
            return MathF.Abs(target - cur) < snap ? target : cur;
        }

        // Expo stick curve, applied to the raw -1..1 stick BEFORE it's scaled to a speed. The mapping
        // was linear, so a given nudge asked for the same velocity change near centre as it did near
        // full deflection - which is why a slight increase while already moving commanded a jump big
        // enough to visibly pitch the airframe. Cubic blending leaves full deflection at full speed
        // (the ceiling is unchanged) while flattening the response around centre, so the same nudge
        // now asks for a proportionally smaller change - a smaller velocity error for SimpleFlight to
        // chase, hence less tilt. Note this SHRINKS the step itself, which is why it isn't the
        // max-accel rate limiter rejected above: that only spread a step over time without ever
        // making it smaller, which is exactly why it measured no better.
        volatile float _stickExpo = 0.6f;   // 0 = fully linear, 1 = fully cubic; Flight panel slider

        float Expo(float v) => _stickExpo * v * v * v + (1f - _stickExpo) * v;   // v^3 keeps the sign

        // A TrackBar has no built-in value readout, so each slider's own caption doubles as one.
        // Wired here rather than at each call site so no slider can be added later without one.
        static void BindValueLabel(Label label, TrackBar slider, string caption, string suffix)
        {
            void Update() => label.Text = $"{caption}   {slider.Value}{suffix}";
            slider.ValueChanged += (s, e) => Update();
            Update();
        }

        // Single-slider colour control: hue only, held at a moderate saturation so every position on
        // the slider lands somewhere readable over video rather than on a screaming primary. Standard
        // HSV->RGB; hue wraps at 360 so the slider's two ends meet.
        static Color FromHue(int hueDeg)
        {
            const float sat = 0.65f, val = 1f;
            float h = (hueDeg % 360) / 60f;
            float c = val * sat, x = c * (1f - MathF.Abs(h % 2f - 1f)), m = val - c;
            (float r, float g, float b) = (int)h switch
            {
                0 => (c, x, 0f),
                1 => (x, c, 0f),
                2 => (0f, c, x),
                3 => (0f, x, c),
                4 => (x, 0f, c),
                _ => (c, 0f, x),
            };
            return Color.FromArgb((int)((r + m) * 255), (int)((g + m) * 255), (int)((b + m) * 255));
        }

        // Operator-facing "tilt aggressiveness" (0-1, driven by the Flight panel's 0-100% slider).
        // A multirotor can only accelerate horizontally BY tilting - that's not a tuning choice, it's
        // how the airframe works - so 0% can't mean literally zero tilt. What it does mean is easing
        // each speed INCREASE in slowly enough that the controller never builds enough velocity error
        // to produce a visible angle: the drone still gets to the commanded speed, it just takes its
        // time and stays visually level doing it. At 0% the stick feels deliberate rather than
        // immediate, which is the whole trade.
        //
        // Applies to acceleration ONLY - Approach always decelerates at the responsive rate. Scaling
        // both was wrong: turning the slider down also turned releasing the sticks into a long drift,
        // when the behaviour being modelled is a real drone that simply stops and holds the moment you
        // let go. Braking does tilt, but that's a tilt the operator asked for by centring the stick,
        // and it's over quickly - unlike acceleration tilt, which is the part that was unwanted.
        const float GentleSmoothingTau = 5.0f;   // seconds, the 0% end
        volatile float _tiltAggressiveness = 0.2f;   // 20%, matching _sldTiltAggression's default

        // Blends on 1/tau rather than on tau directly. Residual velocity error - and so the tilt
        // actually seen - goes roughly as 1/tau, so interpolating the reciprocal makes the slider
        // close to linear in tilt. Lerping tau itself would bunch nearly all of the visible change
        // into the top few percent of the slider's travel.
        float SmoothingTau()
        {
            float agg = _tiltAggressiveness;
            return 1f / ((1f - agg) / GentleSmoothingTau + agg / VelocitySmoothingTau);
        }

        // Yaw gets its OWN, far faster time constant than the translation axes. The shared one above
        // exists solely to keep the airframe from pitching/rolling into speed changes - but changing
        // yaw RATE doesn't tilt the drone at all (differential prop torque, not a body angle), so on
        // this axis the smoothing was protecting against nothing and only added coast. Sharing tau=0.8s
        // meant a full-rate 225 deg/s yaw needed ~4.3s to decay under YawRateSnap, which is exactly why
        // centring the stick left it slowly turning for seconds. A real drone stops turning when the
        // stick centres; this now does too, while keeping just enough filtering to avoid a hard jolt.
        const float YawSmoothingTau = 0.12f;        // seconds, the 100% (snappiest) end
        const float YawGentleSmoothingTau = 1.2f;   // seconds, the 0% end
        volatile float _yawAggressiveness = 1f;

        float YawTau()
        {
            float agg = _yawAggressiveness;
            return 1f / ((1f - agg) / YawGentleSmoothingTau + agg / YawSmoothingTau);
        }

        readonly AirSimMultirotorClient _client = new();
        // Separate connection dedicated to video: simGetImage measured ~400ms/call (near AirSim's
        // own capture+encode ceiling), and MsgpackRpcClient serializes every call on a connection
        // through one lock - sharing _client would mean each video frame completely freezes stick
        // responsiveness for that whole 400ms, which is a much bigger "pulsing" cause than the
        // control-call duration parameter was. Flight control and video now can't block each other.
        readonly AirSimMultirotorClient _videoClient = new();
        readonly CancellationTokenSource _lifetimeCts = new();
        readonly System.Windows.Forms.Timer _settingsFlush = new() { Interval = 400 };
        volatile bool _apiControlEnabled;
        volatile bool _armed;
        volatile bool _sticksLive;   // gate on MoveByStick, mirrors DroneControl.cs's "_armed gates ControlLoop" pattern
        // normalized -1..1; scaled to m/s (or deg/s for yaw) only at the MoveByStick call site.
        // All four correctly default to 0 (C#'s raw float default) under velocity control - unlike
        // the old open-loop-throttle version, 0 vertical velocity IS "hold altitude", not "free
        // fall", so there's no special-cased non-zero default needed here anymore.
        volatile float _roll, _pitch, _yaw, _throttle;
        // ControlLoop-only state (single writer/reader, no cross-thread contention): the actual
        // last-commanded velocity, eased toward the expo-shaped stick target by VelocitySmoothingTau
        // each tick (then snapped once within VelocitySnap/YawRateSnap) rather than jumping to it.
        float _curVx, _curVy, _curVz, _curYawRate;
        readonly Stopwatch _controlSw = Stopwatch.StartNew();
        double _lastControlTick;
        volatile bool _cameraPosed;   // gates the one-time initial SimSetCameraPose call on connect
        // Camera offset (behind/above the vehicle) stays fixed; tilt/FOV are user-adjustable and
        // re-sent live whenever their sliders move, independent of _cameraPosed/VideoLoop's cadence.
        // True FPV pose, not a chase pose. AirSim is NED relative to the vehicle: +X forward, +Z DOWN
        // (so the old -4/-1.5 meant 4m behind and 1.5m above - a third-person view with the airframe
        // squarely in shot). Sitting the camera slightly FORWARD of centre at body height puts it
        // ahead of the prop disc, so the drone is behind the lens and simply never rendered - the
        // nose-cam view a real FPV rig gives, without having to hide the mesh.
        const float CameraOffsetX = 0.5f, CameraOffsetZ = 0f;
        volatile float _cameraTiltRad = 0f;     // straight ahead, matching _sldCameraTilt's default
        volatile float _cameraFovDeg = 120f;    // fully zoomed out, matching _sldCameraZoom's default

        // The two vehicle-mounted cameras the sliders have to drive to cover every capture method:
        // "0" is what the RPC methods render (simGetImage/simGetImages take a camera name), "fpv" is
        // the one ViewMode="Fpv" puts on the actual screen, which is what window capture grabs.
        // Setting both means tilt/zoom behave identically whichever method is selected, instead of
        // the previous state where they only moved the RPC path. Both are BODY-MOUNTED cameras that
        // ship with the multirotor pawn, so unlike the world "ExternalCamera" actor (external=true,
        // which hard-crashes this build) they're guaranteed to exist.
        static readonly string[] ViewCameras = { "0", "fpv" };

        // Guarded per camera rather than around the whole loop: if this build happens not to expose
        // one of the names, that one no-ops instead of silently skipping the other.
        void ApplyCameraTilt(float tiltRad)
        {
            foreach (var cam in ViewCameras)
                try { _videoClient.SimSetCameraPose(cam, CameraOffsetX, 0f, CameraOffsetZ, tiltRad, 0f, 0f, external: false); } catch { }
        }

        void ApplyCameraFov(float fovDeg)
        {
            foreach (var cam in ViewCameras)
                try { _videoClient.SimSetCameraFov(cam, fovDeg, external: false); } catch { }
        }

        // _windSpeedMps/_windFromDeg are the EFFECTIVE wind right now - what the drone actually feels.
        // WindLoop computes them each tick from the base settings below plus the gust/veer cycles, so
        // everything downstream (ApplyWind, WindInBodyFrame) just reads the current value and never has
        // to know whether gusting is on.
        static string CaptureFolder(Environment.SpecialFolder root, string leaf)
        {
            string dir = Path.Combine(Environment.GetFolderPath(root), leaf);
            Directory.CreateDirectory(dir);
            return dir;
        }

        /// <summary>Called from VideoLoop with the full-resolution capture, before it's scaled for
        /// display or disposed. Both paths are best-effort: a failed write updates the status line and
        /// is otherwise swallowed, because losing a frame must never take the video loop down.</summary>
        void CaptureIfRequested(Bitmap frame)
        {
            bool recording;
            lock (_recordGate) recording = _recorder != null;
            if (!_photoRequested && !recording) return;

            // Detection boxes are burned in only when asked for, and onto a COPY - the frame passed in
            // is still going on to be scaled for display, and drawing on it would put a second, stale
            // set of boxes under the live ones the UI composites itself.
            Bitmap output = frame;
            Bitmap? annotated = null;
            if (_burnBoxes)
            {
                // Snapshot the reference: the UI thread REPLACES this list rather than mutating it, so
                // grabbing it once gives a stable set to iterate without a lock.
                var dets = _detections;
                var src = _detectionSourceSize;
                if (dets.Count > 0 && src.Width > 0 && src.Height > 0)
                {
                    annotated = (Bitmap)frame.Clone();
                    using var g = Graphics.FromImage(annotated);
                    g.SmoothingMode = SmoothingMode.AntiAlias;
                    DrawDetectionsAt(g, dets, src, annotated.Size);
                    output = annotated;
                }
            }

            try
            {
                if (_photoRequested)
                {
                    _photoRequested = false;
                    try
                    {
                        string path = Path.Combine(CaptureFolder(Environment.SpecialFolder.MyPictures, "HS175D Sim"),
                                                   $"shot_{DateTime.Now:yyyyMMdd_HHmmss_fff}.png");
                        output.Save(path, System.Drawing.Imaging.ImageFormat.Png);
                        SetCaptureStatus($"Saved {Path.GetFileName(path)}");
                    }
                    catch (Exception ex) { SetCaptureStatus($"Photo failed: {ex.Message}"); }
                }

                lock (_recordGate)
                {
                    if (_recorder == null) return;
                    try
                    {
                        _recorder.AddFrame(output);
                        SetCaptureStatus($"● REC  {_recorder.Elapsed:mm\\:ss}  ({_recorder.FrameCount} frames)");
                    }
                    catch (Exception ex) { SetCaptureStatus($"Recording error: {ex.Message}"); }
                }
            }
            finally { annotated?.Dispose(); }
        }

        /// <summary>Draws detections onto a target of arbitrary size, letterbox-fitting from the size
        /// they were computed against - the same mapping DrawDetections uses for the on-screen
        /// composite, but expressed against an explicit target so it can also be used for the
        /// full-resolution burn-in, where the scale is normally 1:1.</summary>
        static void DrawDetectionsAt(Graphics g, List<(string Label, Rectangle Box, float Confidence)> dets, Size src, Size dst)
        {
            float srcAspect = (float)src.Width / src.Height;
            float dstAspect = (float)dst.Width / dst.Height;
            float scale; float padX = 0, padY = 0;
            if (srcAspect > dstAspect) { scale = dst.Width / (float)src.Width; padY = (dst.Height - src.Height * scale) / 2f; }
            else { scale = dst.Height / (float)src.Height; padX = (dst.Width - src.Width * scale) / 2f; }

            // Line and text scale with the image so boxes stay legible on a 1280x720 recording rather
            // than turning into hairlines the way a fixed 2px pen would.
            float k = Math.Max(1f, dst.Height / 480f);
            using var pen = new Pen(Color.Lime, 2f * k);
            using var font = new Font("Consolas", 10f * k, FontStyle.Bold);
            using var textBrush = new SolidBrush(Color.Lime);
            using var shadowBrush = new SolidBrush(Color.Black);
            foreach (var (label, box, confidence) in dets)
            {
                var rect = new RectangleF(padX + box.Left * scale, padY + box.Top * scale, box.Width * scale, box.Height * scale);
                g.DrawRectangle(pen, rect.X, rect.Y, rect.Width, rect.Height);
                string text = $"{label} {confidence * 100:F0}%";
                float ty = rect.Y - 18f * k;
                g.DrawString(text, font, shadowBrush, rect.X + 1, ty + 1);
                g.DrawString(text, font, textBrush, rect.X, ty);
            }
        }

        void SetCaptureStatus(string text) => UiInvoke(() => _lblCapture.Text = text);

        /// <summary>Toggles recording. The file's frame size is fixed at whatever the first frame is,
        /// so this needs a frame in hand before it can start - hence starting from _latestFullFrame's
        /// size rather than guessing.</summary>
        void ToggleRecording()
        {
            lock (_recordGate)
            {
                if (_recorder != null)
                {
                    string aviPath = _recorder.FilePath;
                    int frames = _recorder.FrameCount;
                    var recordedSize = _recorderSize;
                    _recorder.Dispose();   // closes the file, so the converter can open it
                    _recorder = null;
                    _btnRecord.Text = "⏺ Record";
                    SetActive(_btnRecord, false);
                    if (_convertMp4 && frames > 0) StartMp4Conversion(aviPath, recordedSize);
                    else SetCaptureStatus($"Saved {Path.GetFileName(aviPath)} ({frames} frames)");
                    return;
                }

                Size size;
                lock (_fullFrameLock) size = _latestFullFrame?.Size ?? Size.Empty;
                if (size.IsEmpty) size = _lastCaptureSize;
                if (size.Width <= 0 || size.Height <= 0)
                {
                    SetCaptureStatus("Can't record - no video yet");
                    return;
                }
                try
                {
                    string path = Path.Combine(CaptureFolder(Environment.SpecialFolder.MyVideos, "HS175D Sim"),
                                               $"flight_{DateTime.Now:yyyyMMdd_HHmmss}.avi");
                    _recorder = new MjpegAviWriter(path, size.Width, size.Height);
                    _recorderSize = size;   // remembered for the MP4 pass, which needs it after Dispose
                    _btnRecord.Text = "⏹ Stop";
                    SetActive(_btnRecord, true);
                    SetCaptureStatus($"● REC  {Path.GetFileName(path)}");
                }
                catch (Exception ex) { SetCaptureStatus($"Can't record: {ex.Message}"); }
            }
        }

        Size _lastCaptureSize;   // fallback frame size for ToggleRecording when detection is off
        Size _recorderSize;      // frame size of the recording in progress

        /// <summary>Runs the MJPEG -> MP4 pass off the UI thread. The .avi is deleted only after
        /// ConvertAsync has confirmed the result actually parses back as playable media - an earlier
        /// version gated on "the file is non-empty", which a structurally broken MP4 passed, and the
        /// source was thrown away behind it. Every failure path keeps the .avi.</summary>
        void StartMp4Conversion(string aviPath, Size size)
        {
            SetCaptureStatus("Converting to MP4...");
            _ = Task.Run(async () =>
            {
                try
                {
                    var (mp4Path, duration) = await Mp4Converter.ConvertAsync(aviPath, size.Width, size.Height);
                    var info = new FileInfo(mp4Path);
                    try { File.Delete(aviPath); } catch { /* a stray .avi beats failing after a good convert */ }
                    SetCaptureStatus($"Saved {info.Name}  ({duration:mm\\:ss}, {info.Length / 1048576.0:F1} MB)");
                }
                catch (Exception ex)
                {
                    SetCaptureStatus($"MP4 failed ({ex.Message}) - kept the .avi");
                }
            });
        }

        volatile float _windSpeedMps;
        volatile float _windFromDeg = 270f;
        volatile float _windBaseMps;        // Flight panel "Wind speed" - the calm-end of a gust cycle
        volatile float _windBaseDeg = 270f; // Flight panel "Wind from" - the bearing gusts veer around
        volatile float _windGustToMps = 6f;
        volatile float _windGustPeriodS = 12f;
        volatile float _windWanderDeg;
        volatile bool _windGusting;
        volatile float _yawDeg;   // latest heading from TelemetryLoop, for the world->body wind rotation
        // Cached the same way _yawDeg is - TelemetryLoop writes, other loops/threads read without an
        // RPC round-trip. X/Y feed the triangulation map's bearing-line origins; roll/pitch feed the
        // crosshair's level-lock HUD.
        volatile float _droneX, _droneY, _droneAltM, _rollDeg, _pitchDeg;
        // Object/survey-point bearing triangulation (ObjectTriangulation.cs) - fed by DetectionLoop
        // (YOLO) and the Mark Point button, read live by TriangulationMapForm.
        readonly TriangulationStore _triangulation = new();
        TriangulationMapForm? _mapForm;
        Survey3DForm? _survey3DForm;
        const float LevelLockDeg = 2f;   // roll/pitch tolerance for the crosshair's "locked" ring

        // Bottom-camera ring-align autopilot + waypoint list (Waypoint.cs) - right-click a ground
        // point in bottom-cam mode, the drone creeps to sit directly above it. All primitive fields
        // (not a nullable tuple) so they stay `volatile`-legal for the AlignLoop/UI-thread handoff.
        readonly WaypointList _waypoints = new();
        WaypointListForm? _waypointForm;
        volatile bool _aligning;
        volatile float _alignTargetX, _alignTargetY;
        volatile int _alignWaypointNumber;
        const float AlignArriveRadiusM = 0.3f;   // "close enough" - stop and hold
        const float AlignRampRadiusM = 2.5f;     // full creep speed reached beyond this; inside, ramps down smoothly
        const float AlignCreepSpeedFrac = 0.15f; // fraction of _maxHorizSpeed - "slowly", per spec

        // Direction veers on a much longer cycle than gusts - wind shifts over minutes, not seconds, and
        // tying it to the gust period would make the two pump together in an obviously artificial way.
        const float WindWanderPeriodS = 90f;

        /// <summary>Drives the gust and veer cycles. Separate from ControlLoop because that runs at
        /// ~200Hz for stick latency and wind has no business being recomputed that often, and separate
        /// from TelemetryLoop so a stalled telemetry RPC can't freeze the weather.</summary>
        async Task WindLoop(CancellationToken ct)
        {
            var sw = Stopwatch.StartNew();
            float lastSpeed = float.NaN, lastDir = float.NaN;
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    float t = (float)sw.Elapsed.TotalSeconds;

                    float speed = _windBaseMps;
                    if (_windGusting && _windGustPeriodS >= 1f)
                    {
                        // Raised cosine: starts and ends each half-cycle at zero slope, so the wind eases
                        // in and back out rather than reversing abruptly at the peak the way a triangle
                        // or a raw sine's zero-crossing would.
                        float phase = 0.5f * (1f - MathF.Cos(2f * MathF.PI * t / _windGustPeriodS));
                        speed = _windBaseMps + (_windGustToMps - _windBaseMps) * phase;
                    }

                    float dir = _windBaseDeg;
                    if (_windWanderDeg > 0f)
                        dir += _windWanderDeg * MathF.Sin(2f * MathF.PI * t / WindWanderPeriodS);

                    _windSpeedMps = MathF.Max(0f, speed);
                    _windFromDeg = dir;

                    // Only push an RPC when something actually moved - with gusting off and no wander,
                    // this loop would otherwise send an identical simSetWind four times a second forever.
                    if (float.IsNaN(lastSpeed) || MathF.Abs(speed - lastSpeed) > 0.01f || MathF.Abs(dir - lastDir) > 0.1f)
                    {
                        lastSpeed = speed; lastDir = dir;
                        ApplyWind();
                    }
                    await Task.Delay(250, ct);
                }
            }
            catch (OperationCanceledException) { }
        }

        // Fraction of the wind's speed the airframe actually gets carried at, once it stops being
        // rejected. This exists because simSetWind ALONE is barely felt: we command velocity through
        // moveByVelocityBodyFrame, and SimpleFlight's velocity controller treats wind as a disturbance
        // and cancels it - which is exactly what a closed-loop controller is supposed to do. Pushing
        // the m/s higher just fights that controller. Adding the wind to the SETPOINT instead means the
        // drone is genuinely asked to travel downwind, so it drifts and has to be flown against, the
        // way the real aircraft behaves. simSetWind is still sent as well, so the airframe keeps
        // tilting into it and the physics stays honest - this only supplies the part the controller
        // was eating. 0.6 => a 6 m/s wind carries the drone at ~3.6 m/s if it isn't corrected, which
        // against MaxForwardSpeed=7.5 is a shove you have to actively hold against.
        const float WindDriftFactor = 0.6f;

        // World NED (+X north, +Y east) rotated into the body frame MoveByStick expects. Wind direction
        // is the bearing it blows FROM, hence both components negated.
        (float Bx, float By) WindInBodyFrame()
        {
            float speed = _windSpeedMps * WindDriftFactor;
            if (speed <= 0f) return (0f, 0f);
            float fromRad = _windFromDeg * MathF.PI / 180f;
            float wx = -speed * MathF.Cos(fromRad);
            float wy = -speed * MathF.Sin(fromRad);
            float yawRad = _yawDeg * MathF.PI / 180f;
            float c = MathF.Cos(yawRad), s = MathF.Sin(yawRad);
            return (wx * c + wy * s, -wx * s + wy * c);
        }

        // Meteorological convention: the slider is the bearing the wind blows FROM, so the velocity
        // vector points the opposite way - hence both components negated. World-frame NED, +X north
        // and +Y east, and no vertical component (a steady horizontal wind is what's wanted here).
        void ApplyWind()
        {
            if (!_videoClient.Connected) return;
            float rad = _windFromDeg * MathF.PI / 180f;
            float vx = -_windSpeedMps * MathF.Cos(rad);
            float vy = -_windSpeedMps * MathF.Sin(rad);
            Task.Run(() => { try { _videoClient.SimSetWind(vx, vy, 0f); } catch { } });
        }

        // WindowCapture.cs support - AirSimProcessWatchLoop finds+repositions the window, VideoLoop
        // reads pixels off it via _airSimHwnd when _captureMethod is WindowCapture. Not volatile -
        // IntPtr isn't a legal volatile field type in C# - but pointer-sized reads/writes are
        // naturally atomic, and this only needs eventual consistency between the two loops anyway.
        IntPtr _airSimHwnd = IntPtr.Zero;
        // PrintWindow/SetWindowPos target a FOREIGN process's window and have no built-in timeout -
        // if AirSim's own thread is ever slow to service them (a hitch, a level load, or was
        // throttling because the window had zero on-screen overlap - see HideBehindOtherWindows'
        // doc comment for why that changed), the call can block the calling thread indefinitely.
        // These guards bound that to a fixed timeout and refuse to start an overlapping attempt
        // while a previous one is still stuck, so a hung AirSim can only ever stall these
        // background loops briefly instead of tying up threads (and, transitively, GDI+'s
        // process-wide lock - System.Drawing isn't thread-safe - the next time the UI thread paints).
        volatile bool _windowCaptureBusy;
        volatile bool _windowRepositionBusy;
        // Live capture-health diagnostic (shown in _airSimStatus) - so a stuck PrintWindow call
        // shows up as a visibly climbing "stuck Ns" duration instead of a silent, indistinguishable
        // freeze. DateTime.MinValue means "no attempt yet this connection".
        DateTime _captureAttemptStartedUtc = DateTime.MinValue;
        int _captureOkCount, _captureStuckCount;

        readonly TextBox _host = new() { Text = "127.0.0.1" };
        readonly TextBox _port = new() { Text = "41451" };
        readonly Button _btnConnect = Theme.AccentBtn("Connect", 0, 0, 96);
        readonly Label _status = Theme.Lbl("Disconnected", 0, 0, Theme.Danger);

        // Launches AirSimNH.exe itself (separate from Connect, which only opens the RPC socket to
        // an already-running instance) - windowed (not -RenderOffscreen, see WindowCapture.cs and
        // ToggleAirSimProcess) with the same lowered-quality scalability console commands used
        // throughout this project's development to reduce rendering cost.
        readonly TextBox _airSimPath = new() { Text = @"C:\Users\johnb\source\repos\AirSimNH\WindowsNoEditor\AirSimNH.exe" };
        readonly Button _btnLaunchAirSim = Theme.Btn("Launch AirSim", 0, 0, 130);
        readonly Label _airSimStatus = Theme.Lbl("AirSim: unknown", 0, 0, Theme.Muted);

        readonly Label _dotConnected = Theme.Lbl("● Connected", 0, 0, Theme.Danger);
        readonly Label _dotArmed = Theme.Lbl("● Armed", 0, 0, Theme.Danger);
        readonly Label _dotSticks = Theme.Lbl("● Sticks", 0, 0, Theme.Danger);
        readonly Label _dotGamepad = Theme.Lbl("● Gamepad", 0, 0, Theme.Danger);

        readonly Button _btnApiControl = Theme.Btn("Enable API Control", 0, 0, 150);
        readonly Button _btnArm = Theme.Btn("Arm", 0, 0, 96);
        readonly Button _btnTakeoff = Theme.Btn("Takeoff", 0, 0, 96);
        readonly Button _btnLand = Theme.Btn("Land", 0, 0, 96);
        readonly Button _btnHover = Theme.Btn("Hover", 0, 0, 96);
        readonly Button _btnSticksLive = Theme.Btn("Sticks: OFF", 0, 0, 130);

        // Zoom mode's built-in stretch is low quality (visibly blocky scaling a 854x480 capture up
        // to fill a much bigger panel) - VideoLoop does its own high-quality letterboxed resize
        // instead and assigns the already-correctly-sized result, so this stays Normal (draw as-is).
        readonly TouchPictureBox _video = new() { Dock = DockStyle.Fill, BackColor = Color.Black, SizeMode = PictureBoxSizeMode.Normal };
        // Latest video frame BEFORE the sticks are drawn onto it - kept separate from _video.Image
        // (which is always the final composited result) so RecomposeVideo can redraw the sticks at
        // their current position on top of it without needing a fresh capture from AirSim every
        // time (mouse drag events fire far more often than video frames arrive).
        Bitmap? _baseFrame;
        readonly JoystickState _stickLeft = new();    // yaw (x) + throttle (y)
        readonly JoystickState _stickRight = new();   // roll (x) + pitch (y)
        const float FineDragSensitivity = 0.25f;   // right-mouse-button drag speed, vs left's normal 1:1
        float _leftDragSens = 1f, _rightDragSens = 1f;   // set per-drag in MouseDown from which button started it
        readonly Dictionary<int, JoystickState> _activeTouches = new();   // live touch pointer ID -> the stick that finger grabbed

        // Local YOLOv5s detection (YoloOnnxDetector.cs), same model family the real drone runs on
        // its NPU, run here directly against sim frames instead. _latestFullFrame is the raw
        // captured frame BEFORE VideoLoop's display-size scaling, so detection accuracy doesn't
        // degrade when the "Video display size" slider is turned down; DetectionLoop runs on its
        // own cadence (inference takes real time) rather than every VideoLoop tick.
        readonly Button _btnDetect = Theme.Btn("🎯 Detect: OFF", 0, 0, 130);
        bool _detectEnabled;
        // Triangulation map + manual survey trigger (ObjectTriangulation.cs / TriangulationMapForm.cs).
        readonly Button _btnMap = Theme.Btn("🗺 Map", 0, 0, 90);
        readonly Button _btn3D = Theme.Btn("🧊 3D View", 0, 0, 100);
        readonly Button _btnWaypoints = Theme.Btn("📌 Waypoints", 0, 0, 120);
        readonly Button _btnMarkPoint = Theme.Btn("📍 Mark Point", 0, 0, 130);
        readonly Label _lblSurvey = Theme.Lbl("", 0, 0, Theme.Muted);
        YoloOnnxDetector? _yolo;
        readonly object _fullFrameLock = new();
        Bitmap? _latestFullFrame;
        List<(string Label, Rectangle Box, float Confidence)> _detections = new();
        Size _detectionSourceSize;   // pixel size _detections was computed against - for mapping onto _baseFrame's (possibly smaller) size
        // Plain-text status line so "no boxes visible" is distinguishable from "model isn't
        // running/loading/erroring" vs "running but seeing nothing above threshold" - all four look
        // identical on screen otherwise.
        readonly Label _detectLog = Theme.Lbl("YOLO: off", 0, 0, Theme.Muted);
        readonly Label _telemetry = Theme.Lbl("no telemetry yet", 0, 0);
        readonly Button _btnToggleControls = Theme.Btn("▲ Hide Controls", 0, 0, 130);

        // Stick position/spacing/opacity, tablet-adjustable (mirrors DronePage.xaml.cs's
        // SldStickSpacing/SldStickHeight on the MAUI app, plus an opacity slider that app doesn't
        // have since its sticks use fixed RingOpacity/KnobOpacity). _stickBottomMargin = distance
        // from the bottom edge; _stickSideMargin = inset from the left/right edges - bigger inset
        // pulls the two sticks closer together, same "spacing = inset" convention the MAUI slider
        // already uses. Panel is tall enough for 3 stacked slider rows (56px each) - an earlier
        // version was too short for even 2 rows, clipping the bottom one.
        int _stickBottomMargin = 24;
        int _stickSideMargin = 24;
        // Stills + video recording of the drone's own feed. Exists because screen-recording software
        // contends with the simulator over the graphics path; capturing from inside the app sidesteps
        // that entirely, and records the clean camera image rather than a picture of a window.
        // A field rather than a constructor local: handlers wired earlier in the constructor call
        // RepositionOverlay, which reads this, and C# definite-assignment rejects a local used that way.
        readonly FlatScrollHost _sideBar = new() { Dock = DockStyle.Right, Width = 212 };
        readonly Button _btnPhoto = Theme.Btn("📷 Photo", 0, 0, 194);
        readonly Button _btnRecord = Theme.Btn("⏺ Record", 0, 0, 194);
        readonly Label _lblCapture = Theme.Lbl("Ready", 8, 0, Theme.Muted);
        readonly CheckBox _chkBurnBoxes = new() { Text = "Include detection boxes", AutoSize = true, ForeColor = Theme.Text, BackColor = Theme.Bg1, Checked = false };
        volatile bool _burnBoxes;
        readonly CheckBox _chkMp4 = new() { Text = "Convert to MP4 on stop", AutoSize = true, ForeColor = Theme.Text, BackColor = Theme.Bg1, Checked = true };
        volatile bool _convertMp4 = true;
        readonly object _recordGate = new();
        MjpegAviWriter? _recorder;
        volatile bool _photoRequested;

        // Settings persistence + per-panel "reset to defaults". Each panel registers its controls under
        // a group name; the button below it restores just that group.
        readonly SettingsStore _settings = new("airsim_panel.json");
        readonly Button _btnResetFlight = Theme.Btn("Reset to defaults", 0, 0, 150);
        readonly Button _btnResetSticks = Theme.Btn("Reset to defaults", 0, 0, 150);
        readonly Button _btnResetPerf = Theme.Btn("Reset to defaults", 0, 0, 150);
        readonly Button _btnResetAirSim = Theme.Btn("Reset to defaults", 0, 0, 150);
        readonly Button _btnResetCamera = Theme.Btn("Reset to defaults", 0, 0, 160);
        readonly TrackBar _sldStickSize = new() { Minimum = 30, Maximum = 120, Value = 55, TickFrequency = 10, AutoSize = false };
        // Two columns rather than one tall stack - eight sliders in a single column would run off the
        // bottom of the video area. Every TrackBar here is AutoSize=false so its explicit 25px height
        // is honoured; left at the default the control sizes itself taller than its SetBounds height
        // and consecutive rows overlap each other.
        readonly Panel _stickSettingsPanel = new() { BackColor = Theme.Bg1, Visible = false, Size = new Size(460, 264) };
        readonly CheckBox _chkShowSticks = new() { Text = "Show on-screen sticks", AutoSize = true, ForeColor = Theme.Text, BackColor = Theme.Bg1, Checked = true };
        readonly TrackBar _sldStickHeight = new() { Minimum = 0, Maximum = 300, Value = 24, TickFrequency = 25, AutoSize = false };
        readonly TrackBar _sldStickSpacing = new() { Minimum = 0, Maximum = 450, Value = 24, TickFrequency = 45, AutoSize = false };
        // Minimum 1 (not 0) so "nearly invisible" stays reachable without the sticks vanishing entirely
        // - that's what the Show checkbox is for, and a 0% slider would be an easy way to think they'd
        // broken rather than hidden them.
        readonly TrackBar _sldRingOpacity = new() { Minimum = 1, Maximum = 100, Value = 100, TickFrequency = 10, AutoSize = false };
        readonly TrackBar _sldKnobOpacity = new() { Minimum = 1, Maximum = 100, Value = 100, TickFrequency = 10, AutoSize = false };
        readonly TrackBar _sldRingHue = new() { Minimum = 0, Maximum = 360, Value = 210, TickFrequency = 30, AutoSize = false };
        readonly TrackBar _sldKnobHue = new() { Minimum = 0, Maximum = 360, Value = 195, TickFrequency = 30, AutoSize = false };
        // Trim, as a percentage of full stick travel, added AFTER the expo curve so a given trim step
        // is the same size wherever the stick is - run through expo instead, the cubic would squash
        // small trims to almost nothing near centre, which is exactly where trim has to work.
        // Two bidirectional sliders cover all four directions, the way a real transmitter's trims do.
        readonly TrackBar _sldPitchTrim = new() { Minimum = -25, Maximum = 25, Value = 0, TickFrequency = 5, AutoSize = false };
        readonly TrackBar _sldRollTrim = new() { Minimum = -25, Maximum = 25, Value = 0, TickFrequency = 5, AutoSize = false };
        volatile float _pitchTrim, _rollTrim;
        // Trims ride on the HUD next to the right stick - that's the stick they act on (roll/pitch), and
        // it mirrors where a real transmitter puts its trim tabs: on the stick they correct.
        readonly Panel _trimHud = new() { BackColor = Theme.Bg1, Size = new Size(164, 82) };
        readonly Label _lblTrim = Theme.Lbl("Trim", 8, 4);

        // Chase-cam tilt/zoom, live-adjustable, side by side (an earlier stacked layout let the
        // zoom slider get clipped by too-short a panel). Tilt range +-60deg around the initial
        // 0.3rad (~17deg) down-tilt; zoom is real FOV (narrower = more zoomed in), range picked to
        // stay sane (a very wide FOV distorts, a very narrow one is hard to frame the vehicle in).
        readonly Panel _flightSettingsPanel = new() { BackColor = Theme.Bg1, Visible = false, Size = new Size(584, 220) };
        readonly TrackBar _sldTiltAggression = new() { Minimum = 0, Maximum = 100, Value = 20, TickFrequency = 25, AutoSize = false };
        readonly TrackBar _sldYawAggression = new() { Minimum = 0, Maximum = 100, Value = 100, TickFrequency = 25, AutoSize = false };
        // Wind, in tenths of a m/s so the slider can resolve a genuinely light breeze - Beaufort 2 is
        // only 1.6-3.3 m/s, which would be three whole steps on a 0-10 integer slider. Direction is the
        // compass bearing the wind blows FROM, the way wind is normally quoted.
        //
        // Ceiling raised 10 -> 50 m/s to make the wind hit harder. Deliberately done by widening the
        // range rather than by quietly multiplying the commanded vector: any given slider POSITION now
        // yields 5x the wind it did before (20% of travel was 2 m/s, it's now 10 m/s), which is the
        // requested 5x force, while the number on the label stays a truthful m/s figure that matches
        // what AirSim is actually being told. A hidden multiplier would have made the readout a lie.
        readonly TrackBar _sldWindSpeed = new() { Minimum = 0, Maximum = 500, Value = 0, TickFrequency = 50, AutoSize = false };
        readonly TrackBar _sldWindDir = new() { Minimum = 0, Maximum = 359, Value = 270, TickFrequency = 45, AutoSize = false };
        // Gusting: wind eases between the base speed and "gust to" on a raised-cosine cycle, so it ramps
        // up and back down smoothly instead of stepping. Direction wander swings either side of the base
        // bearing over a much longer cycle - real wind veers slowly, it doesn't switch.
        readonly CheckBox _chkWindGusts = new() { Text = "Gusting", AutoSize = true, ForeColor = Theme.Text, BackColor = Theme.Bg1, Checked = false };
        readonly TrackBar _sldGustTo = new() { Minimum = 0, Maximum = 500, Value = 60, TickFrequency = 50, AutoSize = false };
        readonly TrackBar _sldGustPeriod = new() { Minimum = 2, Maximum = 120, Value = 12, TickFrequency = 10, AutoSize = false };
        readonly TrackBar _sldWindWander = new() { Minimum = 0, Maximum = 180, Value = 0, TickFrequency = 30, AutoSize = false };
        // Flight-model limits + stick feel, all live-adjustable now.
        readonly TrackBar _sldMaxSpeed = new() { Minimum = 1, Maximum = 300, Value = 75, TickFrequency = 25, AutoSize = false };
        readonly TrackBar _sldMaxClimb = new() { Minimum = 1, Maximum = 150, Value = 50, TickFrequency = 25, AutoSize = false };
        readonly TrackBar _sldMaxYawRate = new() { Minimum = 10, Maximum = 500, Value = 225, TickFrequency = 50, AutoSize = false };
        readonly TrackBar _sldStickExpo = new() { Minimum = 0, Maximum = 100, Value = 60, TickFrequency = 25, AutoSize = false };
        // Camera controls live on the HUD itself (always visible, pinned to the right edge) rather than
        // behind a toggle button the way the tuning panels do - these are in-flight controls, the same
        // as the gimbal buttons on the real app's bar, so hiding them behind a click is wrong.
        readonly Panel _cameraHud = new() { BackColor = Theme.Bg1, Size = new Size(176, 172) };
        // -90 = straight down (the "bottom camera"), 0 = straight ahead. No sign flip converting to
        // radians - confirmed empirically (2026-07-24) that THIS AirSim build's camera pitch is
        // POSITIVE = look UP, negative = look down, i.e. the slider's own sign already matches
        // radians directly. (An earlier version of this comment claimed the opposite and negated the
        // conversion - that was backwards and made the tilt slider/bottom-cam button pitch the
        // camera up instead of down.)
        readonly TrackBar _sldCameraTilt = new() { Minimum = -90, Maximum = 0, Value = 0, TickFrequency = 15, AutoSize = false };
        readonly TrackBar _sldCameraZoom = new() { Minimum = 20, Maximum = 120, Value = 120, TickFrequency = 20, AutoSize = false };
        // Stands in for the real drone's camera switch: there's only one camera, so "bottom" just pins
        // tilt to -90 and locks the slider until it's switched back.
        readonly Button _btnBottomCam = Theme.Btn("Cam: Forward", 0, 0, 160);
        bool _bottomCam;
        int _tiltBeforeBottomCam;

        // AirSim options: window capture shows the WHOLE window, unlike simGetImage's clean
        // camera-only render, so AirSim's own on-screen log/debug text is now visible too unless
        // explicitly hidden (simRunConsoleCommand "DisableAllScreenMessages") - defaults ON since
        // that clutter is never wanted. Telemetry-overlay visibility is local-only (no RPC).
        bool _hideAirSimMessages = true;
        readonly Panel _airSimOptionsPanel = new() { BackColor = Theme.Bg1, Visible = false, Size = new Size(240, 96) };
        readonly CheckBox _chkHideMessages = new() { Text = "Hide AirSim on-screen messages", AutoSize = true, ForeColor = Theme.Text, BackColor = Theme.Bg1, Checked = true };
        readonly CheckBox _chkShowTelemetry = new() { Text = "Show telemetry overlay", AutoSize = true, ForeColor = Theme.Text, BackColor = Theme.Bg1, Checked = true };

        // Performance knobs. Video size/capture method/poll delay are live (VideoLoop picks them up
        // next tick); resolution and render quality only take effect on the NEXT AirSim launch (a
        // running Unreal process can't change its own capture resolution or scalability level
        // on the fly via this app) - their tooltips say so explicitly. Priority is the one live
        // knob that still targets the AirSim process itself rather than our own video pipeline.
        enum CaptureMethod { WindowCapture, RpcPng, RpcRaw }
        int _videoSizePercent = 100;
        CaptureMethod _captureMethod = CaptureMethod.WindowCapture;
        int _videoPollDelayMs = 10;
        // True while a VideoLoop frame is queued for the UI thread but hasn't been drawn yet. See
        // the coalescing block in VideoLoop for why this is required rather than merely nice.
        volatile bool _videoRedrawPending;
        int _renderQuality;   // 0-3, maps to Unreal's sg.*Quality scalability levels
        ProcessPriorityClass _airSimPriority = ProcessPriorityClass.Normal;
        readonly Panel _perfSettingsPanel = new() { BackColor = Theme.Bg1, Visible = false, Size = new Size(260, 360) };
        readonly ComboBox _cmbResolution = new() { DropDownStyle = ComboBoxStyle.DropDownList, FlatStyle = FlatStyle.Flat, BackColor = Theme.Bg2, ForeColor = Theme.Text };
        readonly ComboBox _cmbPriority = new() { DropDownStyle = ComboBoxStyle.DropDownList, FlatStyle = FlatStyle.Flat, BackColor = Theme.Bg2, ForeColor = Theme.Text };
        readonly ComboBox _cmbCaptureMethod = new() { DropDownStyle = ComboBoxStyle.DropDownList, FlatStyle = FlatStyle.Flat, BackColor = Theme.Bg2, ForeColor = Theme.Text };
        readonly TrackBar _sldVideoSize = new() { Minimum = 30, Maximum = 100, Value = 100, TickFrequency = 10, AutoSize = false };
        readonly TrackBar _sldPollDelay = new() { Minimum = 0, Maximum = 100, Value = 10, TickFrequency = 10, AutoSize = false };
        readonly TrackBar _sldRenderQuality = new() { Minimum = 0, Maximum = 3, Value = 0, TickFrequency = 1, AutoSize = false };

        readonly ToolTip _tip = new() { AutoPopDelay = 30000, InitialDelay = 350, ReshowDelay = 80, ShowAlways = true };

        public AirSimPanel()
        {
            Dock = DockStyle.Fill;
            BackColor = Theme.Bg1;

            var airSimBar = new Panel { Dock = DockStyle.Top, Height = 36, BackColor = Theme.Bg1 };
            var lblAirSimPath = Theme.Lbl("AirSim exe", 8, 10);
            _airSimPath.SetBounds(80, 7, 420, 23);
            _btnLaunchAirSim.Location = new Point(508, 6);
            _airSimStatus.Location = new Point(646, 11);
            _tip.SetToolTip(_airSimPath, "Path to AirSimNH.exe (or any AirSim binary) - only used by Launch/Kill below, unrelated to the Connect fields.");
            _tip.SetToolTip(_btnLaunchAirSim, "Starts AirSimNH.exe windowed (moved off-screen automatically once it appears, so it won't clutter your desktop) with shadows/post-process/effects/view-distance/AA/foliage quality turned down. Click again once running to kill it.");
            airSimBar.Controls.AddRange(new Control[] { lblAirSimPath, _airSimPath, _btnLaunchAirSim, _airSimStatus });

            var top = new Panel { Dock = DockStyle.Top, Height = 40, BackColor = Theme.Bg1 };
            var lblHost = Theme.Lbl("Host", 8, 12);
            _host.SetBounds(46, 9, 110, 23);
            var lblPort = Theme.Lbl("Port", 164, 12);
            _port.SetBounds(198, 9, 60, 23);
            _btnConnect.Location = new Point(266, 8);
            _status.Location = new Point(370, 13);
            _dotConnected.Location = new Point(560, 13);
            _dotArmed.Location = new Point(680, 13);
            _dotSticks.Location = new Point(770, 13);
            _dotGamepad.Location = new Point(860, 13);
            _tip.SetToolTip(_host, "AirSim RPC host - 127.0.0.1 since AirSimNH runs on this PC.");
            _tip.SetToolTip(_port, "AirSim RPC port - 41451 is the default (settings.json didn't override it).");
            _tip.SetToolTip(_dotGamepad, "Lights up when an XInput controller (Xbox/compatible) is detected - left stick drives yaw/climb, right stick drives roll/pitch, same mapping as the on-screen sticks. Still gated by Arm + Sticks like everything else.");
            top.Controls.AddRange(new Control[]
            {
                lblHost, _host, lblPort, _port, _btnConnect, _status, _dotConnected, _dotArmed, _dotSticks, _dotGamepad
            });

            var toolbar = new Panel { Dock = DockStyle.Top, Height = 40, BackColor = Theme.Bg1 };
            _btnApiControl.Location = new Point(8, 6);
            _btnArm.Location = new Point(166, 6);
            _btnTakeoff.Location = new Point(270, 6);
            _btnLand.Location = new Point(374, 6);
            _btnHover.Location = new Point(478, 6);
            _btnSticksLive.Location = new Point(590, 6);
            _btnDetect.Location = new Point(726, 6);
            _btnMap.Location = new Point(866, 6);
            _btn3D.Location = new Point(964, 6);
            _btnMarkPoint.Location = new Point(1072, 6);
            _btnWaypoints.Location = new Point(1210, 6);
            _lblSurvey.Location = new Point(1340, 12);
            _tip.SetToolTip(_btnApiControl, "enableApiControl(true) - required before armDisarm/MoveByStick will do anything.");
            _tip.SetToolTip(_btnArm, "armDisarm - AirSim has no stick arm-gesture like the real drone, this is the only arm lever.");
            _tip.SetToolTip(_btnTakeoff, "takeoff RPC - climbs to a default hover altitude and waits for it to finish.");
            _tip.SetToolTip(_btnHover, "hover RPC - cancels whatever's in progress and holds position.");
            _tip.SetToolTip(_btnSticksLive, "Gates the ~33Hz moveByRollPitchYawrateThrottle loop, same safety-gate idea as Form1's \"Enable flight commands\".");
            _tip.SetToolTip(_btnDetect, "Runs YOLOv5s locally (models/yolov5s.onnx) against each captured frame and draws bounding boxes - same model family the real drone runs on its NPU, run directly here instead. First click loads the model (a moment's pause).");
            _tip.SetToolTip(_btnMap, "Opens the top-down triangulation map: YOLO detection bearing lines plus manual survey points, both fused from multiple viewing angles.");
            _tip.SetToolTip(_btn3D, "Opens a rotatable 3D view of the manual survey points (drag to orbit, scroll to zoom) - good for checking the actual shape of a curve you walked (e.g. a rounded corner) rather than just its averaged fix.");
            _tip.SetToolTip(_btnMarkPoint, "Records a survey point. Forward camera: records a bearing line - mark the same name from 2+ angles to fix a point you can't fly to (e.g. a roof corner). Bottom camera (the Cam: Forward/Bottom button on the video's camera HUD): one shot already fixes the exact ground point below the drone. Either way, wait for the video crosshair's ring to go green (drone level, camera at the right reference tilt) before triggering.");
            _tip.SetToolTip(_btnWaypoints, "Opens the waypoint list - reorder or remove points you've marked, or re-fly to one. Add a point by right-clicking outside the sticks while the bottom camera is selected; the drone creeps toward it until the magenta ring settles inside the crosshair.");
            toolbar.Controls.AddRange(new Control[] { _btnApiControl, _btnArm, _btnTakeoff, _btnLand, _btnHover, _btnSticksLive, _btnDetect, _btnMap, _btn3D, _btnMarkPoint, _btnWaypoints, _lblSurvey });
            _btnDetect.Click += (s, e) =>
            {
                _detectEnabled = !_detectEnabled;
                _btnDetect.Text = _detectEnabled ? "🎯 Detect: ON" : "🎯 Detect: OFF";
                SetActive(_btnDetect, _detectEnabled);
                _detectLog.Text = _detectEnabled ? "YOLO: starting..." : "YOLO: off";
                if (!_detectEnabled) { _detections = new(); RecomposeVideo(); }
            };
            _btnMap.Click += (s, e) =>
            {
                if (_mapForm == null || _mapForm.IsDisposed) { _mapForm = new TriangulationMapForm(_triangulation); _mapForm.Show(); }
                else { _mapForm.Focus(); }
            };
            _btn3D.Click += (s, e) =>
            {
                if (_survey3DForm == null || _survey3DForm.IsDisposed) { _survey3DForm = new Survey3DForm(_triangulation); _survey3DForm.Show(); }
                else { _survey3DForm.Focus(); }
            };
            _btnMarkPoint.Click += (s, e) =>
            {
                if (!_client.Connected) { _lblSurvey.Text = "Mark Point: no telemetry yet"; return; }
                using var dlg = new NamePromptForm(_triangulation.GroupNames());
                if (dlg.ShowDialog(this) != DialogResult.OK || string.IsNullOrWhiteSpace(dlg.EnteredName)) return;
                // Bottom camera pointed straight down means the crosshair (frame centre) is by
                // definition directly below the drone - that single shot already IS the ground X/Y,
                // no second angle needed. Forward camera only gives a bearing, same as before.
                var grp = _bottomCam
                    ? _triangulation.AddSurveyDirectPoint(dlg.EnteredName, _droneX, _droneY, _droneAltM)
                    : _triangulation.AddSurveyCapture(dlg.EnteredName, _droneX, _droneY, _yawDeg, _droneAltM);
                _lblSurvey.Text = $"Marked '{grp.Name}' - group {grp.Number} ({grp.Captures.Count} pts)";
            };
            _btnWaypoints.Click += (s, e) =>
            {
                if (_waypointForm == null || _waypointForm.IsDisposed)
                {
                    _waypointForm = new WaypointListForm(_waypoints, w => StartAlign(w.X, w.Y, w.Number));
                    _waypointForm.Show();
                }
                else { _waypointForm.Focus(); }
            };

            // Video fills the whole remaining area; joysticks/HUD float on top of it at fixed
            // margins from the corners, repositioned on every resize rather than relying on Anchor
            // math against a size guessed at construction time.
            var videoArea = new Panel { Dock = DockStyle.Fill, BackColor = Color.Black };

            _telemetry.AutoSize = true;
            _telemetry.BackColor = Theme.Bg1;
            _telemetry.Padding = new Padding(8);

            _detectLog.BackColor = Theme.Bg1;
            _detectLog.Padding = new Padding(6, 3, 6, 3);

            // Per-stick tooltips aren't possible any more (they're not Controls - see JoystickState's
            // doc comment) - one combined tooltip on _video itself covers both.
            _tip.SetToolTip(_video, "Left stick (Mode 2): yaw rate / climb rate. Right stick: lateral / forward-back speed. Their full-deflection limits are set in the Flight panel. Centre on either = stop and hold - SimpleFlight's own velocity controller actively brakes, same as the real drone (in wind, it holds against the wind rather than stopping dead). Drag with the RIGHT mouse button for fine control (25% speed) - useful for lining up a survey Mark Point shot. In bottom-cam mode, right-click OUTSIDE the sticks to mark a ground point and creep toward it (magenta ring slides into the crosshair); left-click outside the sticks to cancel.");
            _stickLeft.ValueChanged += (x, y) => { _yaw = (x - 128) / 127f; _throttle = (y - 128) / 127f; };
            _stickRight.ValueChanged += (x, y) => { _roll = (x - 128) / 127f; _pitch = (y - 128) / 127f; };

            // Sticks aren't Controls, so _video itself owns hit-testing/dragging for both - Capture
            // keeps Move/Up events coming even if the drag goes outside _video's bounds, same as the
            // old JoystickControl's per-control Capture did. IsSyntheticTouchMessage skips the
            // primary finger's promoted mouse events on a touchscreen - that contact is already
            // handled below via TouchDown/Move/Up (TouchPictureBox), so processing it here too would
            // drive the same stick twice off two different coordinate streams.
            _video.MouseDown += (s, e) =>
            {
                if (TouchPictureBox.IsSyntheticTouchMessage()) return;
                // Right mouse button = fine-control drag (e.g. lining up a survey Mark Point shot):
                // same relative-drag behaviour, just scaled down so a full mouse-length drag only
                // covers FineDragSensitivity of the stick's travel. Left button stays 1:1 as before.
                float sens = e.Button == MouseButtons.Right ? FineDragSensitivity : 1f;
                if (_stickLeft.HitTest(e.Location)) { _video.Capture = true; _leftDragSens = sens; _stickLeft.MouseDown(e.Location); RecomposeVideo(); }
                else if (_stickRight.HitTest(e.Location)) { _video.Capture = true; _rightDragSens = sens; _stickRight.MouseDown(e.Location); RecomposeVideo(); }
                // Outside both sticks: right-click in bottom-cam mode marks/retargets a ground point
                // (waypoint) for the align autopilot; left-click cancels an align already in progress
                // (a quick "abort" gesture alongside grabbing a stick, which also cancels it).
                else if (e.Button == MouseButtons.Right) HandleAlignClick(e.Location);
                else if (e.Button == MouseButtons.Left && _aligning) CancelAlign("Align cancelled");
            };
            _video.MouseMove += (s, e) =>
            {
                if (TouchPictureBox.IsSyntheticTouchMessage()) return;
                if (!_stickLeft.Dragging && !_stickRight.Dragging) return;
                if (_stickLeft.Dragging) _stickLeft.MouseMove(e.Location, _leftDragSens);
                if (_stickRight.Dragging) _stickRight.MouseMove(e.Location, _rightDragSens);
                RecomposeVideo();
            };
            _video.MouseUp += (s, e) =>
            {
                if (TouchPictureBox.IsSyntheticTouchMessage()) return;
                if (!_stickLeft.Dragging && !_stickRight.Dragging) return;
                _video.Capture = false;
                if (_stickLeft.Dragging) _stickLeft.MouseUp();
                if (_stickRight.Dragging) _stickRight.MouseUp();
                RecomposeVideo();
            };

            // Real multi-touch: each finger carries its own pointer ID (see TouchPictureBox), so two
            // sticks can be dragged at once - _activeTouches just remembers which stick each live
            // finger claimed at TouchDown, so TouchMove/Up route to the right one without re-hit-testing.
            _video.TouchDown += (id, p) =>
            {
                var stick = _stickLeft.HitTest(p) ? _stickLeft : _stickRight.HitTest(p) ? _stickRight : null;
                if (stick == null || _activeTouches.ContainsValue(stick)) return;
                _activeTouches[id] = stick;
                stick.MouseDown(p);
                RecomposeVideo();
            };
            _video.TouchMove += (id, p) =>
            {
                if (_activeTouches.TryGetValue(id, out var stick)) { stick.MouseMove(p); RecomposeVideo(); }
            };
            _video.TouchUp += id =>
            {
                if (_activeTouches.Remove(id, out var stick)) { stick.MouseUp(); RecomposeVideo(); }
            };

            // Lets the video area be made bigger/smaller on demand: collapsing the top/toolbar bars
            // frees their 80px to the Dock=Fill video below (WinForms excludes hidden Docked
            // controls from layout automatically), and this button itself lives on videoArea so it
            // stays visible either way - the flight sticks are already on the video, not in the
            // bars, so hiding them doesn't take away any in-flight control.
            _tip.SetToolTip(_btnToggleControls, "Collapse the top bars to make the video area bigger, or show them again.");
            _btnToggleControls.Click += (s, e) =>
            {
                bool showing = !top.Visible;
                top.Visible = showing; toolbar.Visible = showing; airSimBar.Visible = showing;
                _btnToggleControls.Text = showing ? "▲ Hide Controls" : "▼ Show Controls";
            };

            // Tablet-adjustable stick position/spacing/opacity (mirrors DronePage.xaml.cs's own
            // Height/Spacing sliders, plus Opacity since these sticks are now genuinely see-through
            // over the video - JoystickState.cs - rather than the MAUI app's fixed translucency).
            // Every settings group is laid out as one 194px column by these helpers off a shared running
            // cursor, then sized to fit. That's what keeps the groups aligned with each other: there are
            // no per-control coordinates left to get out of step, and adding a row can't shift anything
            // below it out of position. 50px row pitch = 18px label + 25px control + 7px gap.
            const int secW = 194;
            int secY = 0;
            void SecBegin() => secY = 0;
            void SecEnd(Panel p) => p.Size = new Size(secW, secY);
            Label SecRow(string caption, Control c, int h = 25)
            {
                var l = Theme.Lbl(caption, 0, secY); secY += 18;
                c.SetBounds(0, secY, secW, h); secY += h + 7;
                return l;
            }
            void SecControl(Control c, int h) { c.SetBounds(0, secY, secW, h); secY += h + 6; }

            SecBegin();
            var lblStickHeight = SecRow("Height", _sldStickHeight);
            var lblStickSpacing = SecRow("Spacing", _sldStickSpacing);
            var lblRingOpacity = SecRow("Outer ring opacity", _sldRingOpacity);
            var lblKnobOpacity = SecRow("Inner circle opacity", _sldKnobOpacity);
            var lblRingHue = SecRow("Outer ring colour", _sldRingHue);
            var lblKnobHue = SecRow("Inner circle colour", _sldKnobHue);
            var lblStickSize = SecRow("Stick size", _sldStickSize);
            SecControl(_chkShowSticks, 22);
            SecControl(_btnResetSticks, 26);
            SecEnd(_stickSettingsPanel);

            BindValueLabel(lblStickHeight, _sldStickHeight, "Height", "px");
            BindValueLabel(lblStickSpacing, _sldStickSpacing, "Spacing", "px");
            BindValueLabel(lblRingOpacity, _sldRingOpacity, "Outer ring opacity", "%");
            BindValueLabel(lblKnobOpacity, _sldKnobOpacity, "Inner circle opacity", "%");
            BindValueLabel(lblRingHue, _sldRingHue, "Outer ring colour", "°");
            BindValueLabel(lblKnobHue, _sldKnobHue, "Inner circle colour", "°");
            BindValueLabel(lblStickSize, _sldStickSize, "Stick size", "px");
            _tip.SetToolTip(_sldStickSize, "Radius of the on-screen sticks. The inner circle scales with the ring, so the stick stays proportioned - larger is easier to fly with thumbs on a touchscreen.");
            _tip.SetToolTip(_btnResetSticks, "Restores every setting in this panel to its built-in default.");

            _tip.SetToolTip(_chkShowSticks, "Hides the on-screen sticks completely - useful when flying on a gamepad. While hidden they also stop accepting mouse/touch drags, so there's nothing invisible to catch a click.");
            _tip.SetToolTip(_sldStickHeight, "How far up from the bottom edge the sticks sit.");
            _tip.SetToolTip(_sldStickSpacing, "How far the sticks are inset from the side edges - higher = closer together, for easier reach on a tablet.");
            _tip.SetToolTip(_sldRingOpacity, "How see-through the big outer ring is, from nearly invisible to solid.");
            _tip.SetToolTip(_sldKnobOpacity, "How see-through the inner circle (the part that follows the stick) is, from nearly invisible to solid.");
            _tip.SetToolTip(_sldRingHue, "Colour of both outer rings.");
            _tip.SetToolTip(_sldKnobHue, "Colour of both inner circles.");
            _stickSettingsPanel.Controls.AddRange(new Control[]
            {
                lblStickHeight, _sldStickHeight, lblStickSpacing, _sldStickSpacing,
                lblRingOpacity, _sldRingOpacity, lblKnobOpacity, _sldKnobOpacity,
                lblRingHue, _sldRingHue, lblKnobHue, _sldKnobHue,
                lblStickSize, _sldStickSize,
                _chkShowSticks, _btnResetSticks
            });

            // Trim HUD - sits with the right stick (the one it corrects) rather than in the settings
            // panel, so it can be nudged mid-flight the way a transmitter's trim tabs are.
            SecBegin();
            SecControl(_lblTrim, 18);
            SecControl(_sldRollTrim, 25);
            SecControl(_sldPitchTrim, 25);
            SecEnd(_trimHud);
            void UpdateTrimLabel() => _lblTrim.Text = $"Trim  L/R {_sldRollTrim.Value:+0;-0;0}%   F/B {_sldPitchTrim.Value:+0;-0;0}%";
            UpdateTrimLabel();
            _tip.SetToolTip(_sldRollTrim, "Left/right trim, as a percentage of full stick travel. Positive drifts right, negative left. Leave at 0 unless correcting a steady drift - anything non-zero means the drone keeps moving with the sticks centred, by design.");
            _tip.SetToolTip(_sldPitchTrim, "Forward/back trim, as a percentage of full stick travel. Positive drifts forward, negative back. Same caveat as the left/right trim.");
            _trimHud.Controls.AddRange(new Control[] { _lblTrim, _sldRollTrim, _sldPitchTrim });
            _sldPitchTrim.ValueChanged += (s, e) => { _pitchTrim = _sldPitchTrim.Value / 100f; UpdateTrimLabel(); };
            _sldRollTrim.ValueChanged += (s, e) => { _rollTrim = _sldRollTrim.Value / 100f; UpdateTrimLabel(); };
            _sldStickHeight.ValueChanged += (s, e) => { _stickBottomMargin = _sldStickHeight.Value; RepositionOverlay(); };
            _sldStickSpacing.ValueChanged += (s, e) => { _stickSideMargin = _sldStickSpacing.Value; RepositionOverlay(); };
            _sldRingOpacity.ValueChanged += (s, e) => { _stickLeft.RingOpacity = _stickRight.RingOpacity = _sldRingOpacity.Value / 100f; RecomposeVideo(); };
            _sldKnobOpacity.ValueChanged += (s, e) => { _stickLeft.KnobOpacity = _stickRight.KnobOpacity = _sldKnobOpacity.Value / 100f; RecomposeVideo(); };
            _sldRingHue.ValueChanged += (s, e) => { _stickLeft.RingColor = _stickRight.RingColor = FromHue(_sldRingHue.Value); RecomposeVideo(); };
            _sldKnobHue.ValueChanged += (s, e) => { _stickLeft.KnobColor = _stickRight.KnobColor = FromHue(_sldKnobHue.Value); RecomposeVideo(); };
            _chkShowSticks.CheckedChanged += (s, e) => { _stickLeft.Visible = _stickRight.Visible = _chkShowSticks.Checked; RecomposeVideo(); };
            // Size changes the ring diameter, so the sticks have to be re-centred, not just redrawn.
            _sldStickSize.ValueChanged += (s, e) => { _stickLeft.Radius = _stickRight.Radius = _sldStickSize.Value; RepositionOverlay(); };
            // Seed the colours from the sliders' defaults so what's drawn matches where they sit.
            _stickLeft.RingColor = _stickRight.RingColor = FromHue(_sldRingHue.Value);
            _stickLeft.KnobColor = _stickRight.KnobColor = FromHue(_sldKnobHue.Value);

            // Chase-cam tilt/zoom, side by side rather than stacked - applied live via a background
            // call (not on the UI thread, same reasoning as every other RPC call in this file)
            // whenever their sliders move, using whatever connection is up (_videoClient); harmless
            // no-op if not connected yet.
            SecBegin();
            SecControl(_btnBottomCam, 26);
            var lblCameraTilt = SecRow("Tilt", _sldCameraTilt);
            var lblCameraZoom = SecRow("Zoom (FOV)", _sldCameraZoom);
            BindValueLabel(lblCameraTilt, _sldCameraTilt, "Tilt", "°");
            BindValueLabel(lblCameraZoom, _sldCameraZoom, "Zoom (FOV)", "°");
            _tip.SetToolTip(_sldCameraTilt, "Camera pitch: 0 = straight ahead, -90 = straight down. Locked while the bottom camera is selected.");
            _tip.SetToolTip(_sldCameraZoom, "Camera field of view in degrees - lower = more zoomed in, higher = wider angle.");
            _tip.SetToolTip(_btnBottomCam, "Switches between the forward and downward views. There's only one camera on this airframe, so 'bottom' pins the tilt to -90 and locks the slider; switching back restores the tilt you had.");
            SecControl(_btnResetCamera, 26);
            SecEnd(_cameraHud);
            _tip.SetToolTip(_btnResetCamera, "Restores the camera tilt and zoom to their built-in defaults.");
            _cameraHud.Controls.AddRange(new Control[] { _btnBottomCam, lblCameraTilt, _sldCameraTilt, lblCameraZoom, _sldCameraZoom, _btnResetCamera });
            // Driving the slider (rather than _cameraTiltRad directly) keeps its label, its position and
            // the committed angle in agreement; the explicit assignment afterwards covers the case where
            // the value didn't actually change, which fires no ValueChanged.
            _btnBottomCam.Click += (s, e) =>
            {
                _bottomCam = !_bottomCam;
                _btnBottomCam.Text = _bottomCam ? "Cam: Bottom" : "Cam: Forward";
                SetActive(_btnBottomCam, _bottomCam);
                if (_bottomCam)
                {
                    _tiltBeforeBottomCam = _sldCameraTilt.Value;
                    _sldCameraTilt.Value = _sldCameraTilt.Minimum;   // -90 = straight down
                    _sldCameraTilt.Enabled = false;
                }
                else
                {
                    _sldCameraTilt.Enabled = true;
                    _sldCameraTilt.Value = _tiltBeforeBottomCam;
                }
                _cameraTiltRad = _sldCameraTilt.Value * MathF.PI / 180f;
                if (_videoClient.Connected)
                {
                    float tilt = _cameraTiltRad;
                    Task.Run(() => ApplyCameraTilt(tilt));
                }
            };
            _sldCameraTilt.ValueChanged += (s, e) =>
            {
                // No sign flip - the slider reads -90 for "looking down" (matching how the real
                // aircraft's gimbal angle is described), and that's directly usable as radians: this
                // AirSim build's camera pitch is negative = down, same sign as the slider itself.
                _cameraTiltRad = _sldCameraTilt.Value * MathF.PI / 180f;
                // Always external=false - see the _cameraPosed block's comment for why external=true
                // is off the table entirely (crashes this AirSimNH build).
                if (_videoClient.Connected)
                {
                    float tilt = _cameraTiltRad;
                    Task.Run(() => ApplyCameraTilt(tilt));
                }
            };
            _sldCameraZoom.ValueChanged += (s, e) =>
            {
                _cameraFovDeg = _sldCameraZoom.Value;
                if (_videoClient.Connected)
                {
                    float fov = _cameraFovDeg;
                    Task.Run(() => ApplyCameraFov(fov));
                }
            };

            // Flight-feel settings. Purely client-side - this only shapes what velocity we ask for,
            // so it takes effect on the very next control tick with nothing to reconnect or relaunch.
            // Three columns: response/feel, flight-model limits, weather. 192px pitch, same 50px row
            // pitch as everywhere else.
            SecBegin();
            var lblTiltAggression = SecRow("Tilt aggressiveness", _sldTiltAggression);
            var lblYawAggression = SecRow("Rotation stop", _sldYawAggression);
            var lblStickExpo = SecRow("Stick expo", _sldStickExpo);
            var lblMaxSpeed = SecRow("Max speed", _sldMaxSpeed);
            var lblMaxClimb = SecRow("Max climb rate", _sldMaxClimb);
            var lblMaxYawRate = SecRow("Max yaw rate", _sldMaxYawRate);
            var lblWindSpeed = SecRow("Wind speed", _sldWindSpeed);
            var lblWindDir = SecRow("Wind from", _sldWindDir);
            var lblGustTo = SecRow("Gust to", _sldGustTo);
            var lblGustPeriod = SecRow("Gust period", _sldGustPeriod);
            var lblWindWander = SecRow("Direction wander", _sldWindWander);
            SecControl(_chkWindGusts, 22);
            SecControl(_btnResetFlight, 26);
            SecEnd(_flightSettingsPanel);

            BindValueLabel(lblTiltAggression, _sldTiltAggression, "Tilt aggressiveness", "%");
            BindValueLabel(lblYawAggression, _sldYawAggression, "Rotation stop", "%");
            BindValueLabel(lblStickExpo, _sldStickExpo, "Stick expo", "%");
            BindValueLabel(lblMaxYawRate, _sldMaxYawRate, "Max yaw rate", " deg/s");
            BindValueLabel(lblWindDir, _sldWindDir, "Wind from", "°");
            BindValueLabel(lblGustPeriod, _sldGustPeriod, "Gust period", " s");
            BindValueLabel(lblWindWander, _sldWindWander, "Direction wander", "°");
            // These four are stored in tenths, so they need a divide rather than BindValueLabel's
            // straight int readout.
            void UpdateTenthsLabels()
            {
                lblMaxSpeed.Text = $"Max speed   {_sldMaxSpeed.Value / 10f:F1} m/s";
                lblMaxClimb.Text = $"Max climb rate   {_sldMaxClimb.Value / 10f:F1} m/s";
                lblWindSpeed.Text = $"Wind speed   {_sldWindSpeed.Value / 10f:F1} m/s";
                lblGustTo.Text = $"Gust to   {_sldGustTo.Value / 10f:F1} m/s";
            }
            UpdateTenthsLabels();

            _tip.SetToolTip(_sldTiltAggression, "How hard the drone is allowed to tilt when SPEEDING UP. 100% = the responsive default. Lower values ease each speed increase in more gradually, so the airframe stays visually level instead of pitching into it - it still reaches the same top speed, it just takes longer to get there. Slowing down is unaffected at every setting: centring the sticks always stops the drone promptly and holds position.");
            _tip.SetToolTip(_sldYawAggression, "How sharply rotation starts and stops. 100% = centring the stick stops the turn almost immediately, like the real drone. Lower values let it coast round to a stop instead. Independent of tilt - changing yaw rate doesn't tilt the airframe, so there's no reason a snappy stop should cost you anything.");
            _tip.SetToolTip(_sldStickExpo, "Stick curve. 0% = fully linear, higher = softer around centre while full deflection still reaches full speed. Raise it for finer control when filming or holding a target, lower it for direct 1:1 response.");
            _tip.SetToolTip(_sldMaxSpeed, "Horizontal speed at full pitch/roll deflection - the equivalent of the real aircraft's beginner/normal/sport speed modes. Applies to forward/back and left/right alike.");
            _tip.SetToolTip(_sldMaxClimb, "Climb and descent rate at full throttle deflection.");
            _tip.SetToolTip(_sldMaxYawRate, "Rotation rate at full yaw deflection.");
            _tip.SetToolTip(_sldWindSpeed, "Steady wind speed in m/s, up to 50 - and the CALM end of the cycle when gusting is on. A light breeze is roughly 1.6-3.3 m/s; a stiff wind you'd struggle to fly a small quad in is around 10-15.");
            _tip.SetToolTip(_sldWindDir, "Compass bearing the wind blows FROM, the way wind is normally quoted - 270 means a westerly, pushing the drone east. With wander on, this is the bearing it veers either side of.");
            _tip.SetToolTip(_chkWindGusts, "Cycles the wind between 'Wind speed' and 'Gust to' instead of holding it steady, easing up and back down rather than switching.");
            _tip.SetToolTip(_sldGustTo, "Peak wind speed at the top of each gust. Set below 'Wind speed' to make the cycle a series of lulls instead of gusts.");
            _tip.SetToolTip(_sldGustPeriod, "Seconds for one full gust cycle, calm peak back to calm.");
            _tip.SetToolTip(_sldWindWander, "How far either side of the base bearing the wind slowly veers, over a 90-second cycle. 0 holds the direction fixed.");
            _tip.SetToolTip(_btnResetFlight, "Restores every setting in this panel to its built-in default.");

            _flightSettingsPanel.Controls.AddRange(new Control[]
            {
                lblTiltAggression, _sldTiltAggression, lblYawAggression, _sldYawAggression, lblStickExpo, _sldStickExpo,
                lblMaxSpeed, _sldMaxSpeed, lblMaxClimb, _sldMaxClimb, lblMaxYawRate, _sldMaxYawRate, lblWindWander, _sldWindWander,
                lblWindSpeed, _sldWindSpeed, lblWindDir, _sldWindDir, lblGustTo, _sldGustTo, lblGustPeriod, _sldGustPeriod,
                _chkWindGusts, _btnResetFlight
            });
            _sldTiltAggression.ValueChanged += (s, e) => _tiltAggressiveness = _sldTiltAggression.Value / 100f;
            _sldYawAggression.ValueChanged += (s, e) => _yawAggressiveness = _sldYawAggression.Value / 100f;
            _sldStickExpo.ValueChanged += (s, e) => _stickExpo = _sldStickExpo.Value / 100f;
            _sldMaxSpeed.ValueChanged += (s, e) => { _maxHorizSpeed = _sldMaxSpeed.Value / 10f; UpdateTenthsLabels(); };
            _sldMaxClimb.ValueChanged += (s, e) => { _maxVerticalSpeed = _sldMaxClimb.Value / 10f; UpdateTenthsLabels(); };
            _sldMaxYawRate.ValueChanged += (s, e) => _maxYawRateDeg = _sldMaxYawRate.Value;
            // Wind sliders feed the BASE values only - WindLoop turns those into the effective wind and
            // owns the RPC push, so nothing here calls ApplyWind directly any more.
            _sldWindSpeed.ValueChanged += (s, e) => { _windBaseMps = _sldWindSpeed.Value / 10f; UpdateTenthsLabels(); };
            _sldWindDir.ValueChanged += (s, e) => _windBaseDeg = _sldWindDir.Value;
            _sldGustTo.ValueChanged += (s, e) => { _windGustToMps = _sldGustTo.Value / 10f; UpdateTenthsLabels(); };
            _sldGustPeriod.ValueChanged += (s, e) => _windGustPeriodS = _sldGustPeriod.Value;
            _sldWindWander.ValueChanged += (s, e) => _windWanderDeg = _sldWindWander.Value;
            _chkWindGusts.CheckedChanged += (s, e) => _windGusting = _chkWindGusts.Checked;

            SecBegin();
            SecControl(_chkHideMessages, 20);
            SecControl(_chkShowTelemetry, 20);
            _tip.SetToolTip(_chkHideMessages, "Sends DisableAllScreenMessages to AirSim so its own on-screen log/debug text doesn't show up in the captured video - only relevant for Window capture (the RPC capture methods only ever grab a clean camera image, never the window's on-screen text).");
            _tip.SetToolTip(_chkShowTelemetry, "Shows/hides the altitude/heading/pitch/roll/speed readout in the corner of the video.");
            SecControl(_btnResetAirSim, 26);
            SecEnd(_airSimOptionsPanel);
            _tip.SetToolTip(_btnResetAirSim, "Restores every setting in this panel to its built-in default.");
            _airSimOptionsPanel.Controls.AddRange(new Control[] { _chkHideMessages, _chkShowTelemetry, _btnResetAirSim });
            _chkHideMessages.CheckedChanged += (s, e) =>
            {
                _hideAirSimMessages = _chkHideMessages.Checked;
                if (_videoClient.Connected)
                {
                    string cmd = _hideAirSimMessages ? "DisableAllScreenMessages" : "EnableAllScreenMessages";
                    Task.Run(() => { try { _videoClient.SimRunConsoleCommand(cmd); } catch { } });
                }
            };
            _chkShowTelemetry.CheckedChanged += (s, e) => _telemetry.Visible = _chkShowTelemetry.Checked;

            // Performance panel: resolution/render-quality only apply on the next AirSim launch
            // (Unreal can't re-scale its own render target or reload scalability groups live from
            // an external RPC call), so those two controls are deliberately NOT wired to fire
            // anything immediately - they just update the fields ToggleAirSimProcess/settings.json
            // read at launch time. Everything else below them (size/raw/poll/priority) is live.
            SecBegin();
            var lblResolution = SecRow("Resolution (next launch)", _cmbResolution, 24);
            _cmbResolution.Items.AddRange(new object[] { "640x360 (fastest)", "854x480 (default)", "1280x720 (sharpest)" });
            _cmbResolution.SelectedIndex = 1;
            var lblPriority = SecRow("AirSim process priority", _cmbPriority, 24);
            _cmbPriority.Items.AddRange(new object[] { "Normal", "Below Normal", "High" });
            _cmbPriority.SelectedIndex = 0;
            var lblCaptureMethod = SecRow("Capture method", _cmbCaptureMethod, 24);
            _cmbCaptureMethod.Items.AddRange(new object[] { "Window capture (best quality)", "RPC - PNG", "RPC - Raw (uncompressed)" });
            _cmbCaptureMethod.SelectedIndex = 0;
            var lblVideoSize = SecRow("Video display size", _sldVideoSize);
            var lblPollDelay = SecRow("Capture poll delay", _sldPollDelay);
            var lblRenderQuality = SecRow("Render quality (next launch)", _sldRenderQuality);
            BindValueLabel(lblVideoSize, _sldVideoSize, "Video display size", "%");
            BindValueLabel(lblPollDelay, _sldPollDelay, "Capture poll delay", "ms");
            BindValueLabel(lblRenderQuality, _sldRenderQuality, "Render quality (next launch)", "");
            SecControl(_btnResetPerf, 26);
            SecEnd(_perfSettingsPanel);
            _tip.SetToolTip(_btnResetPerf, "Restores every setting in this panel to its built-in default.");
            _tip.SetToolTip(_cmbResolution, "AirSim capture resolution - only used by the RPC capture methods (written to settings.json, next-launch only). Window capture ignores this - it grabs the window at its own native size instead.");
            _tip.SetToolTip(_cmbPriority, "Windows process priority for the AirSim process itself - applied immediately if it's already running, and on every future launch.");
            _tip.SetToolTip(_cmbCaptureMethod, "Window capture grabs pixels straight off AirSim's own rendered window (native quality, no RPC/PNG round-trip) - requires AirSim running windowed (not headless), which is now the default from this panel's Launch button. RPC modes fall back to asking AirSim's API for a screenshot instead.");
            _tip.SetToolTip(_sldVideoSize, "Shrinks the video image within this panel - doesn't change what AirSim captures, just how big it's drawn here.");
            _tip.SetToolTip(_sldPollDelay, "Wait between capture requests - 0 polls as fast as the connection allows (more CPU, less lag); higher values trade smoothness for lower CPU use.");
            _tip.SetToolTip(_sldRenderQuality, "Unreal's shadow/post-process/effects/view-distance/anti-aliasing/foliage scalability level (0=lowest/fastest) - only takes effect the next time AirSim is launched from this panel.");
            _perfSettingsPanel.Controls.AddRange(new Control[]
            {
                lblResolution, _cmbResolution, lblPriority, _cmbPriority, lblCaptureMethod, _cmbCaptureMethod,
                lblVideoSize, _sldVideoSize, lblPollDelay, _sldPollDelay, lblRenderQuality, _sldRenderQuality,
                _btnResetPerf
            });
            _cmbResolution.SelectedIndexChanged += (s, e) =>
            {
                var (w, h) = _cmbResolution.SelectedIndex switch { 0 => (640, 360), 2 => (1280, 720), _ => (854, 480) };
                WriteCaptureResolution(w, h);
            };
            _cmbPriority.SelectedIndexChanged += (s, e) =>
            {
                _airSimPriority = _cmbPriority.SelectedIndex switch { 1 => ProcessPriorityClass.BelowNormal, 2 => ProcessPriorityClass.High, _ => ProcessPriorityClass.Normal };
                foreach (var p in Process.GetProcessesByName("AirSimNH"))
                {
                    try { p.PriorityClass = _airSimPriority; } catch { }
                    p.Dispose();
                }
            };
            _cmbCaptureMethod.SelectedIndexChanged += (s, e) =>
                _captureMethod = _cmbCaptureMethod.SelectedIndex switch { 1 => CaptureMethod.RpcPng, 2 => CaptureMethod.RpcRaw, _ => CaptureMethod.WindowCapture };
            _sldVideoSize.ValueChanged += (s, e) => _videoSizePercent = _sldVideoSize.Value;
            _sldPollDelay.ValueChanged += (s, e) => _videoPollDelayMs = _sldPollDelay.Value;
            _sldRenderQuality.ValueChanged += (s, e) => _renderQuality = _sldRenderQuality.Value;

            // The sticks are NOT added here - they're not Controls any more, they're drawn directly
            // onto _video's own bitmap (RecomposeVideo). Only the HUD/buttons/settings panels are
            // real overlapping Controls now.
            // Only genuinely heads-up things stay ON the video now: the telemetry readout, the detection
            // line, and the sticks - and the sticks are painted onto the frame itself (JoystickState),
            // so they're the only ones that can actually be translucent. Every persistent control moved
            // off to the sidebar, because a WinForms control cannot alpha-blend over a sibling
            // PictureBox, and a scattered row of opaque buttons sitting on the picture is precisely
            // what made this look thrown together.
            videoArea.Controls.Add(_video);
            videoArea.Controls.Add(_telemetry);
            videoArea.Controls.Add(_detectLog);
            // WinForms z-order is the opposite of what Add-order suggests: Controls[0] is the
            // FRONT-most (topmost) control, and later Adds land further back - so _video, added
            // first, was actually painting IN FRONT of the overlay the whole time, hiding it
            // completely even though the video itself rendered fine. SendToBack fixes that.
            _video.SendToBack();

            // Right-hand control column. One x, one width, one running y cursor for everything, so the
            // alignment can't drift the way hand-placed per-control coordinates did.
            // Everything lives in this one scrolling column now - no popups. Each group is a Panel
            // already laid out to secW by the Sec* helpers, so all this does is stack them under their
            // headings. x is 9 and the groups are 194 wide, which inside a 212 host minus the 8px bar
            // leaves a margin either side and, crucially, no child ever exceeds the viewport width -
            // that is what guarantees no horizontal scrollbar can appear.
            const int sbX = 9;
            int sbY = 10;
            var sideControls = new List<Control>();
            void SideSection(string text)
            {
                sbY += sideControls.Count == 0 ? 0 : 10;
                var heading = Theme.Lbl(text, sbX, sbY, Theme.Muted);
                // Labels treat '&' as an access-key prefix by default, which ate it out of
                // "FLIGHT & WEATHER" and underlined the W instead.
                heading.UseMnemonic = false;
                sideControls.Add(heading);
                sbY += 21;
            }
            void SideItem(Control c, int h)
            {
                c.SetBounds(sbX, sbY, c is Panel p ? p.Width : 194, h);
                sideControls.Add(c);
                sbY += h + 6;
            }

            SideSection("CAMERA");
            SideItem(_cameraHud, _cameraHud.Height);
            SideSection("TRIM");
            SideItem(_trimHud, _trimHud.Height);
            SideSection("CAPTURE");
            SideItem(_btnPhoto, 28);
            SideItem(_btnRecord, 28);
            SideItem(_chkBurnBoxes, 22);
            SideItem(_chkMp4, 22);
            SideItem(_lblCapture, 18);
            SideSection("VIEW");
            SideItem(_btnToggleControls, 28);
            SideSection("FLIGHT & WEATHER");
            SideItem(_flightSettingsPanel, _flightSettingsPanel.Height);
            SideSection("STICKS");
            SideItem(_stickSettingsPanel, _stickSettingsPanel.Height);
            SideSection("PERFORMANCE");
            SideItem(_perfSettingsPanel, _perfSettingsPanel.Height);
            SideSection("AIRSIM OPTIONS");
            SideItem(_airSimOptionsPanel, _airSimOptionsPanel.Height);

            // The groups were built hidden as popups; they're permanent content now.
            foreach (var p in new[] { _flightSettingsPanel, _stickSettingsPanel, _perfSettingsPanel, _airSimOptionsPanel })
                p.Visible = true;

            _sideBar.Content.Controls.AddRange(sideControls.ToArray());
            _sideBar.Content.Height = sbY + 12;
            _sideBar.ContentChanged();

            _tip.SetToolTip(_btnPhoto, "Saves a still of the drone's camera to Pictures\\HS175D Sim. Captures the full-resolution feed before any display scaling, sticks or detection boxes are drawn on - it's the camera image, not a screenshot of this window.");
            _tip.SetToolTip(_btnRecord, "Records the drone's camera feed to Videos\\HS175D Sim as a Motion-JPEG .avi. Recorded from inside the app, so it doesn't contend with the simulator over the graphics path the way screen-capture software does.");
            _tip.SetToolTip(_chkBurnBoxes, "Burns the YOLO detection boxes and labels into saved photos and recordings. Off = the clean camera image. Requires Detect to be ON - this only draws what the detector is already finding, it doesn't run detection by itself.");
            _btnPhoto.Click += (s, e) => { _photoRequested = true; SetCaptureStatus("Capturing..."); };
            _btnRecord.Click += (s, e) => ToggleRecording();
            _chkBurnBoxes.CheckedChanged += (s, e) => _burnBoxes = _chkBurnBoxes.Checked;
            _tip.SetToolTip(_chkMp4, "After you press Stop, re-encodes the recording to H.264 .mp4 with Windows' own encoder - typically 20-40x smaller, since MJPEG stores every frame whole. The .avi is deleted only once the .mp4 is confirmed written; if the conversion fails for any reason the .avi is kept untouched.");
            _chkMp4.CheckedChanged += (s, e) => _convertMp4 = _chkMp4.Checked;

            void RepositionOverlay()
            {
                int half = _stickLeft.Diameter / 2;   // instance now - the size slider drives it
                _stickLeft.Center = new Point(_stickSideMargin + half, videoArea.ClientSize.Height - _stickBottomMargin - half);
                _stickRight.Center = new Point(videoArea.ClientSize.Width - _stickSideMargin - half, videoArea.ClientSize.Height - _stickBottomMargin - half);
                _telemetry.Location = new Point(12, 12);
                _detectLog.Location = new Point(12, videoArea.ClientSize.Height - _detectLog.Height - 10);
                RecomposeVideo();
            }

            videoArea.Resize += (s, e) => RepositionOverlay();
            RepositionOverlay();

            // Settings are flushed on a timer rather than only at shutdown, so a crash or a kill doesn't
            // cost the session's settings. Skipping while a mouse button is held debounces a slider drag
            // down to a single write when the drag ends, instead of one write per tick.
            _settingsFlush.Tick += (s, e) => { if (MouseButtons == MouseButtons.None) _settings.SaveIfDirty(); };
            _settingsFlush.Start();

            // Persisted settings. Registration captures each control's current value as its default, so
            // it has to happen after everything above has configured them and before Load() applies the
            // stored values. Load() drives the controls' own setters, which fires their ValueChanged and
            // so propagates into the volatile mirror fields and any live RPC push - a restored setting
            // takes exactly the same path a hand-dragged one does, with no separate apply step.
            _settings.Register("flight", "tiltAggression", _sldTiltAggression);
            _settings.Register("flight", "yawAggression", _sldYawAggression);
            _settings.Register("flight", "stickExpo", _sldStickExpo);
            _settings.Register("flight", "maxSpeed", _sldMaxSpeed);
            _settings.Register("flight", "maxClimb", _sldMaxClimb);
            _settings.Register("flight", "maxYawRate", _sldMaxYawRate);
            _settings.Register("flight", "windSpeed", _sldWindSpeed);
            _settings.Register("flight", "windDir", _sldWindDir);
            _settings.Register("flight", "windGusts", _chkWindGusts);
            _settings.Register("flight", "gustTo", _sldGustTo);
            _settings.Register("flight", "gustPeriod", _sldGustPeriod);
            _settings.Register("flight", "windWander", _sldWindWander);

            _settings.Register("sticks", "stickHeight", _sldStickHeight);
            _settings.Register("sticks", "stickSpacing", _sldStickSpacing);
            _settings.Register("sticks", "stickSize", _sldStickSize);
            _settings.Register("sticks", "ringOpacity", _sldRingOpacity);
            _settings.Register("sticks", "knobOpacity", _sldKnobOpacity);
            _settings.Register("sticks", "ringHue", _sldRingHue);
            _settings.Register("sticks", "knobHue", _sldKnobHue);
            _settings.Register("sticks", "showSticks", _chkShowSticks);
            _settings.Register("sticks", "pitchTrim", _sldPitchTrim);
            _settings.Register("sticks", "rollTrim", _sldRollTrim);

            _settings.Register("camera", "cameraTilt", _sldCameraTilt);
            _settings.Register("camera", "cameraZoom", _sldCameraZoom);

            _settings.Register("perf", "resolution", _cmbResolution);
            _settings.Register("perf", "priority", _cmbPriority);
            _settings.Register("perf", "captureMethod", _cmbCaptureMethod);
            _settings.Register("perf", "videoSize", _sldVideoSize);
            _settings.Register("perf", "pollDelay", _sldPollDelay);
            _settings.Register("perf", "renderQuality", _sldRenderQuality);

            _settings.Register("capture", "burnBoxes", _chkBurnBoxes);
            _settings.Register("capture", "convertMp4", _chkMp4);
            _settings.Register("airsim", "hideMessages", _chkHideMessages);
            _settings.Register("airsim", "showTelemetry", _chkShowTelemetry);

            _settings.Load();

            _btnResetFlight.Click += (s, e) => _settings.ResetGroup("flight");
            _btnResetSticks.Click += (s, e) => _settings.ResetGroup("sticks");
            // Switch back to the forward camera first if it's selected - otherwise the reset would drive
            // the tilt slider while it's locked, leaving the button reading "Bottom" over a forward view.
            _btnResetCamera.Click += (s, e) =>
            {
                if (_bottomCam) _btnBottomCam.PerformClick();
                _settings.ResetGroup("camera");
            };
            _btnResetPerf.Click += (s, e) => _settings.ResetGroup("perf");
            _btnResetAirSim.Click += (s, e) => _settings.ResetGroup("airsim");

            // Dock order is resolved from the LAST child backwards, so the Fill goes in first and the
            // bars added after it claim their edges before it gets the remainder: the three top bars
            // span the full width, then the sidebar takes the right of what's left, then videoArea
            // fills the rest.
            Controls.Add(videoArea);
            Controls.Add(_sideBar);
            Controls.Add(toolbar);
            Controls.Add(top);
            Controls.Add(airSimBar);   // added last -> frontmost in z-order -> docks above "top"

            _btnLaunchAirSim.Click += (s, e) => ToggleAirSimProcess();
            _btnConnect.Click += (s, e) => Toggle();
            _btnApiControl.Click += (s, e) =>
            {
                bool target = !_apiControlEnabled;
                Safe(() => { _client.EnableApiControl(target); _apiControlEnabled = target; }, "enableApiControl", onSuccess: () =>
                {
                    _btnApiControl.Text = _apiControlEnabled ? "API Control: ON" : "Enable API Control";
                    SetActive(_btnApiControl, _apiControlEnabled);
                });
            };
            _btnArm.Click += (s, e) =>
            {
                bool target = !_armed;
                Safe(() => { _client.ArmDisarm(target); _armed = target; }, "armDisarm", onSuccess: () =>
                {
                    _btnArm.Text = _armed ? "Disarm" : "Arm";
                    SetDot(_dotArmed, _armed);
                    SetActive(_btnArm, _armed);
                });
            };
            _btnTakeoff.Click += (s, e) => Safe(() => _client.Takeoff(), "takeoff");
            _btnLand.Click += (s, e) => Safe(() => _client.Land(), "land");
            _btnHover.Click += (s, e) => Safe(() => _client.Hover(), "hover");
            _btnSticksLive.Click += (s, e) =>
            {
                _sticksLive = !_sticksLive;
                _btnSticksLive.Text = _sticksLive ? "Sticks: ON" : "Sticks: OFF";
                SetDot(_dotSticks, _sticksLive);
                SetActive(_btnSticksLive, _sticksLive);
            };

            SetFlightButtonsEnabled(false);
            // Task.Run, not a bare call: these are started from the constructor, which runs on the
            // UI thread. WinForms installs a SynchronizationContext, so a bare `_ = ControlLoop(...)`
            // would capture it at the first await and marshal every loop iteration's continuation
            // back onto the UI thread - meaning the blocking synchronous RPC calls inside these
            // loops (MoveByStick/GetMultirotorState/SimGetImage) would run ON the UI thread, not in
            // the background. That's what caused the lag/double-click/stuck-colors symptoms: the UI
            // thread was spending most of its time blocked in socket reads instead of pumping
            // messages. Task.Run puts the whole async state machine on a threadpool thread with no
            // captured context, so its awaits never marshal back.
            _ = Task.Run(() => ControlLoop(_lifetimeCts.Token));
            _ = Task.Run(() => TelemetryLoop(_lifetimeCts.Token));
            _ = Task.Run(() => VideoLoop(_lifetimeCts.Token));
            _ = Task.Run(() => AirSimProcessWatchLoop(_lifetimeCts.Token));
            _ = Task.Run(() => GamepadLoop(_lifetimeCts.Token));
            _ = Task.Run(() => DetectionLoop(_lifetimeCts.Token));
            _ = Task.Run(() => WindLoop(_lifetimeCts.Token));
            _ = Task.Run(() => AlignLoop(_lifetimeCts.Token));
            Disposed += (s, e) =>
            {
                _settingsFlush.Stop(); _settingsFlush.Dispose();
                _settings.Save();
                lock (_recordGate) { _recorder?.Dispose(); _recorder = null; }
                _lifetimeCts.Cancel(); _client.Dispose(); _videoClient.Dispose();
                _video.Image?.Dispose(); _baseFrame?.Dispose();
                lock (_fullFrameLock) { _latestFullFrame?.Dispose(); }
                _yolo?.Dispose();
            };
        }

        // Redraws _video.Image from scratch: the latest video frame (_baseFrame, or plain black if
        // none has arrived yet) with both sticks drawn on top at their current position/opacity.
        // Called after EVERY change that should be visible immediately - a new video frame, a stick
        // being dragged, opacity/position slider changes, or a resize - not just on a timer, so
        // dragging feels as responsive as the old separate-Control sticks did (mouse events fire far
        // more often than video frames arrive, so this can't just be tied to VideoLoop's cadence).
        // Must run on the UI thread - callers from background threads (VideoLoop) go through UiInvoke.
        void RecomposeVideo()
        {
            if (!IsHandleCreated || IsDisposed) return;
            var target = _video.ClientSize;
            if (target.Width <= 0 || target.Height <= 0) return;

            // Shares a lock with WindowCapture.Capture's own GDI+ work (see GdiLock's comment) -
            // TryEnter with a short timeout rather than a plain lock, so if the capture thread is
            // mid-PrintWindow when this runs (this is called from the UI thread, directly on mouse
            // events AND via UiInvoke from every background loop that redraws - VideoLoop,
            // GamepadLoop, DetectionLoop), this just skips the redraw instead of blocking the UI
            // thread for however long that foreign-window call takes. The next call (there's always
            // another along within milliseconds) picks it back up.
            if (!Monitor.TryEnter(WindowCapture.GdiLock, 50)) return;
            try
            {
                var composite = new Bitmap(target.Width, target.Height);
                using (var g = Graphics.FromImage(composite))
                {
                    g.SmoothingMode = SmoothingMode.AntiAlias;
                    g.Clear(Color.Black);
                    if (_baseFrame != null)
                    {
                        // Drawn at its own size, centred - not stretched to fill target. _baseFrame
                        // is only as big as _videoSizePercent of _video's area (see VideoLoop), so a
                        // size below 100% must show as a smaller image with black margin around it,
                        // not get blown back up to full size here.
                        int x = (target.Width - _baseFrame.Width) / 2;
                        int y = (target.Height - _baseFrame.Height) / 2;
                        g.DrawImage(_baseFrame, x, y, _baseFrame.Width, _baseFrame.Height);

                        // Detections were computed against the FULL-resolution capture (see
                        // VideoLoop's _latestFullFrame), which may be a different size than the
                        // current (possibly shrunk) _baseFrame - map each box through the same
                        // letterbox fit math ScaleToFit used to place _baseFrame, then offset by
                        // that same (x,y).
                        if (_detections.Count > 0 && _detectionSourceSize.Width > 0)
                            DrawDetections(g, x, y);

                        // Manual-survey aiming reference (underwater-drone-laser idea, adapted to a
                        // camera): always-on crosshair at frame centre; the inner ring only lights up
                        // when the drone's body is level AND the camera is at the exact reference tilt
                        // for whichever mode is active - 0deg (forward) for a horizontal bearing, or
                        // -90deg (bottom cam, locked there while _bottomCam is on) for a true nadir
                        // shot. Either way "locked" means Mark Point right now gives Cross geometry the
                        // math actually assumes, not an off-angle guess.
                        int tiltTarget = _bottomCam ? _sldCameraTilt.Minimum : 0;
                        bool locked = MathF.Abs(_rollDeg) < LevelLockDeg && MathF.Abs(_pitchDeg) < LevelLockDeg && _sldCameraTilt.Value == tiltTarget;
                        DrawCrosshair(g, x + _baseFrame.Width / 2f, y + _baseFrame.Height / 2f, locked);

                        // Align target ring - reprojected from live telemetry every frame (not frozen
                        // at the click position), so it visibly slides toward the crosshair as the
                        // drone actually gets there. Only meaningful in bottom-cam mode, where the
                        // reprojection math applies.
                        if (_aligning && _bottomCam && WorldToBottomCamPixel(_alignTargetX, _alignTargetY) is { } ringPx)
                            DrawAlignRing(g, x + ringPx.X, y + ringPx.Y, _alignWaypointNumber);
                    }

                    _stickLeft.Draw(g);
                    _stickRight.Draw(g);
                }

                var old = _video.Image;
                _video.Image = composite;
                old?.Dispose();
            }
            finally { Monitor.Exit(WindowCapture.GdiLock); }
        }

        // Same aspect-fit math as ScaleToFit's internal `dest` rectangle, but returning the mapping
        // instead of drawing - lets a box computed against the full-res source frame be placed
        // correctly onto _baseFrame's (independently sized) letterboxed canvas.
        void DrawDetections(Graphics g, int baseFrameOffsetX, int baseFrameOffsetY)
        {
            var src = _detectionSourceSize;
            var dst = _baseFrame!.Size;
            float srcAspect = (float)src.Width / src.Height;
            float dstAspect = (float)dst.Width / dst.Height;
            float scale; float padX = 0, padY = 0;
            if (srcAspect > dstAspect) { scale = dst.Width / (float)src.Width; padY = (dst.Height - src.Height * scale) / 2f; }
            else { scale = dst.Height / (float)src.Height; padX = (dst.Width - src.Width * scale) / 2f; }

            using var pen = new Pen(Color.Lime, 2);
            using var font = new Font("Consolas", 10f, FontStyle.Bold);
            using var textBrush = new SolidBrush(Color.Lime);
            using var shadowBrush = new SolidBrush(Color.Black);
            foreach (var (label, box, confidence) in _detections)
            {
                var rect = new RectangleF(
                    baseFrameOffsetX + padX + box.Left * scale, baseFrameOffsetY + padY + box.Top * scale,
                    box.Width * scale, box.Height * scale);
                g.DrawRectangle(pen, rect.X, rect.Y, rect.Width, rect.Height);
                string text = $"{label} {confidence * 100:F0}%";
                g.DrawString(text, font, shadowBrush, rect.X + 1, rect.Y - 17);
                g.DrawString(text, font, textBrush, rect.X, rect.Y - 18);
            }
        }

        // Static cross + outer ring always visible; a bright inner ring only appears when "locked"
        // (see the call site) - the closest a plain 2D camera gets to the underwater-ROV twin-laser
        // trick of visually confirming exactly what you're lined up on before you commit a reading.
        static void DrawCrosshair(Graphics g, float cx, float cy, bool locked)
        {
            using var armPen = new Pen(Color.FromArgb(200, Color.White), 1.5f);
            const float armLen = 12f, gap = 5f, outerR = 20f;
            g.DrawLine(armPen, cx - armLen - gap, cy, cx - gap, cy);
            g.DrawLine(armPen, cx + gap, cy, cx + armLen + gap, cy);
            g.DrawLine(armPen, cx, cy - armLen - gap, cx, cy - gap);
            g.DrawLine(armPen, cx, cy + gap, cx, cy + armLen + gap);
            using var outerPen = new Pen(Color.FromArgb(160, Color.White), 1.2f);
            g.DrawEllipse(outerPen, cx - outerR, cy - outerR, outerR * 2, outerR * 2);
            if (locked)
            {
                const float innerR = 13f;
                using var lockPen = new Pen(Color.Lime, 2.5f);
                g.DrawEllipse(lockPen, cx - innerR, cy - innerR, innerR * 2, innerR * 2);
            }
        }

        // Slightly smaller than the crosshair's outer ring (20px) so it visually nests inside it as
        // it converges, rather than the two rings ever being the same size.
        static void DrawAlignRing(Graphics g, float cx, float cy, int number)
        {
            const float r = 15f;
            using var pen = new Pen(Color.Magenta, 2.5f);
            g.DrawEllipse(pen, cx - r, cy - r, r * 2, r * 2);
            using var font = new Font("Consolas", 9f, FontStyle.Bold);
            using var brush = new SolidBrush(Color.Magenta);
            g.DrawString($"#{number}", font, brush, cx + r + 3, cy - r);
        }

        // Bottom-camera pixel <-> world-ground-offset math (nadir shot). Empirically-derived like the
        // tilt sign was (see _sldCameraTilt's comment) - physical reasoning is that pitching a
        // FORWARD camera down to straight-down, without any roll, leaves its "image right" axis
        // unchanged (= vehicle right) throughout, while its "image down" axis sweeps from "below the
        // horizon" at level all the way to "vehicle forward" at straight-down. If a click sends the
        // drone the WRONG way (e.g. backward instead of toward the clicked spot), these two methods -
        // and only these two - are where to flip a sign; they're intentionally exact inverses of each
        // other so a fix to one should mirror in the other.
        (double X, double Y) BottomCamPixelToWorld(float px, float py)
        {
            float halfW = _baseFrame!.Width / 2f, halfH = _baseFrame.Height / 2f;
            float offsetFracX = (px - halfW) / halfW, offsetFracY = (py - halfH) / halfH;
            float hFov = _cameraFovDeg;
            float vFov = 2f * MathF.Atan(MathF.Tan(hFov * MathF.PI / 360f) * (_baseFrame.Height / (float)_baseFrame.Width)) * 180f / MathF.PI;
            float dRight = _droneAltM * MathF.Tan(offsetFracX * (hFov / 2f) * MathF.PI / 180f);
            float dForward = _droneAltM * MathF.Tan(offsetFracY * (vFov / 2f) * MathF.PI / 180f);
            float yawRad = _yawDeg * MathF.PI / 180f;
            double dX = dForward * MathF.Cos(yawRad) - dRight * MathF.Sin(yawRad);
            double dY = dForward * MathF.Sin(yawRad) + dRight * MathF.Cos(yawRad);
            return (_droneX + dX, _droneY + dY);
        }

        /// <summary>Inverse of BottomCamPixelToWorld - where a world point currently projects in the
        /// frame, so the align ring can be redrawn each tick from live telemetry (not a frozen click
        /// position) and visibly slide toward the crosshair as the drone actually gets there.</summary>
        PointF? WorldToBottomCamPixel(double worldX, double worldY)
        {
            if (_baseFrame == null || _droneAltM <= 0.1f) return null;
            double dX = worldX - _droneX, dY = worldY - _droneY;
            float yawRad = _yawDeg * MathF.PI / 180f;
            double dForward = dX * Math.Cos(yawRad) + dY * Math.Sin(yawRad);
            double dRight = -dX * Math.Sin(yawRad) + dY * Math.Cos(yawRad);
            double angleXRad = Math.Atan(dRight / _droneAltM), angleYRad = Math.Atan(dForward / _droneAltM);
            float hFov = _cameraFovDeg;
            float vFov = 2f * MathF.Atan(MathF.Tan(hFov * MathF.PI / 360f) * (_baseFrame.Height / (float)_baseFrame.Width)) * 180f / MathF.PI;
            double offsetFracX = angleXRad / (hFov / 2f * MathF.PI / 180f);
            double offsetFracY = angleYRad / (vFov / 2f * MathF.PI / 180f);
            return new PointF((float)(_baseFrame.Width / 2.0 + offsetFracX * _baseFrame.Width / 2.0),
                               (float)(_baseFrame.Height / 2.0 + offsetFracY * _baseFrame.Height / 2.0));
        }

        /// <summary>Sets the active align target and kicks AlignLoop off toward it. Shared by the
        /// video right-click handler (new point) and WaypointListForm's "Fly to" (re-visit a saved
        /// one) - both just need a world X/Y and a number to show.</summary>
        void StartAlign(double x, double y, int number)
        {
            _alignTargetX = (float)x; _alignTargetY = (float)y; _alignWaypointNumber = number;
            _aligning = true;
            _lblSurvey.Text = $"Aligning to waypoint #{number}...";
        }

        // UiInvoke rather than a direct Label set - AlignLoop calls this from a background thread
        // (the mouse-click cancel path is already on the UI thread, but BeginInvoke is harmless there too).
        void CancelAlign(string reason)
        {
            if (!_aligning) return;
            _aligning = false;
            UiInvoke(() => _lblSurvey.Text = reason);
        }

        /// <summary>Video right-click outside the sticks, in bottom-cam mode: converts the clicked
        /// pixel to a ground point (BottomCamPixelToWorld), records it as a new waypoint, and starts
        /// the align autopilot toward it.</summary>
        void HandleAlignClick(Point videoCoords)
        {
            if (!_bottomCam) { _lblSurvey.Text = "Align: switch to the bottom camera first"; return; }
            if (!_client.Connected) { _lblSurvey.Text = "Align: no telemetry yet"; return; }
            if (_baseFrame == null) { _lblSurvey.Text = "Align: no video frame yet"; return; }
            if (_droneAltM <= 0.5f) { _lblSurvey.Text = "Align: need some altitude to target a ground point"; return; }

            // Map from _video's client coords to _baseFrame-local pixel coords - same letterbox
            // offset RecomposeVideo uses to place _baseFrame and the crosshair.
            var clientSize = _video.ClientSize;
            int bx = (clientSize.Width - _baseFrame.Width) / 2, by = (clientSize.Height - _baseFrame.Height) / 2;
            float px = videoCoords.X - bx, py = videoCoords.Y - by;
            if (px < 0 || py < 0 || px > _baseFrame.Width || py > _baseFrame.Height) return;   // clicked the letterbox margin, not the frame

            var (wx, wy) = BottomCamPixelToWorld(px, py);
            var wp = _waypoints.Add(wx, wy);
            StartAlign(wx, wy, wp.Number);
        }

        // PictureBox's own Zoom-mode stretch is low quality - a 854x480 capture blown up to fill a
        // much bigger panel looked visibly blocky. This does the same letterboxed aspect-fit by
        // hand with high-quality bicubic interpolation, so _video (SizeMode=Normal) just draws an
        // already-correctly-sized, cleanly-scaled result. Capture resolution itself is set via
        // AirSim's own settings.json (CameraDefaults.CaptureSettings, bumped from the 256x144
        // default to 854x480) - that's the bigger lever on clarity than interpolation quality
        // alone, since you can't sharpen detail that was never captured in the first place.
        static Bitmap ScaleToFit(Bitmap source, Size target)
        {
            if (target.Width <= 0 || target.Height <= 0) target = new Size(1, 1);
            var scaled = new Bitmap(target.Width, target.Height);
            using var g = Graphics.FromImage(scaled);
            g.InterpolationMode = InterpolationMode.HighQualityBicubic;
            g.PixelOffsetMode = PixelOffsetMode.HighQuality;
            g.SmoothingMode = SmoothingMode.HighQuality;
            g.Clear(Color.Black);

            float srcAspect = (float)source.Width / source.Height;
            float dstAspect = (float)target.Width / target.Height;
            Rectangle dest;
            if (srcAspect > dstAspect)
            {
                int h = Math.Max(1, (int)(target.Width / srcAspect));
                dest = new Rectangle(0, (target.Height - h) / 2, target.Width, h);
            }
            else
            {
                int w = Math.Max(1, (int)(target.Height * srcAspect));
                dest = new Rectangle((target.Width - w) / 2, 0, w, target.Height);
            }
            g.DrawImage(source, dest);
            return scaled;
        }

        void SetFlightButtonsEnabled(bool enabled) =>
            _btnApiControl.Enabled = _btnArm.Enabled = _btnTakeoff.Enabled = _btnLand.Enabled = _btnHover.Enabled = _btnSticksLive.Enabled = enabled;

        // Launches/kills the AirSimNH.exe process itself - separate from Connect (which only opens
        // the RPC socket to whatever's already running). Kills by process NAME rather than tracking
        // the one Process object Start() returns: Unreal packaged games show up as two processes
        // under the same name (a small launcher stub + the real ~2GB engine process, observed
        // throughout this project's development), and killing only the stub would leave the real
        // one running orphaned - GetProcessesByName + kill each one matches the reliable approach
        // used manually via `tasklist | grep AirSimNH` throughout this project's development.
        // Process.Start/Kill are fast local OS calls (unlike the network RPC calls elsewhere in this
        // file), so these run directly on the UI thread without the Task.Run wrapping those need.
        void ToggleAirSimProcess()
        {
            var running = Process.GetProcessesByName("AirSimNH");
            if (running.Length > 0)
            {
                foreach (var p in running) { try { p.Kill(); } catch { } finally { p.Dispose(); } }
                _airSimStatus.Text = "AirSim: stopped"; _airSimStatus.ForeColor = Theme.Danger;
                _btnLaunchAirSim.Text = "Launch AirSim";
                SetActive(_btnLaunchAirSim, false);
                return;
            }

            string exePath = _airSimPath.Text.Trim();
            if (!File.Exists(exePath))
            {
                _airSimStatus.Text = "AirSim: exe not found at that path"; _airSimStatus.ForeColor = Theme.Danger;
                return;
            }

            try
            {
                // NOT -RenderOffscreen any more: WindowCapture.cs grabs pixels straight off the
                // real rendered window (native resolution, no PNG round-trip) instead of asking
                // AirSim's RPC for a screenshot, which needs an actual presented/composited frame
                // to exist - -RenderOffscreen specifically skips creating one. AirSimProcessWatchLoop
                // moves the window off-screen once it appears, so this doesn't clutter the desktop;
                // DWM keeps compositing off-screen windows normally (unlike minimized ones), which
                // is what makes capture keep working even though nothing is visibly on screen.
                // The scalability console commands still help rendering cost regardless.
                // NOT setting ViewMode=Manual any more - that pointed the window at AirSim's world
                // "ExternalCamera" actor, which crashes this build the moment anything (our RPC calls)
                // actually touches it. Leaving ViewMode unset falls back to AirSim's own default
                // (FlyWithMe for multirotor) - Unreal's own always-safe built-in chase camera, not
                // controllable via our tilt/zoom sliders, but at least it doesn't crash the simulator.
                WriteLaunchSettings(("ViewMode", "Fpv"), ("RecordUIVisible", false));
                Process.Start(new ProcessStartInfo
                {
                    FileName = exePath,
                    Arguments = $"-windowed -ExecCmds=\"sg.ShadowQuality {_renderQuality}, sg.PostProcessQuality {_renderQuality}, sg.EffectsQuality {_renderQuality}, sg.ViewDistanceQuality {_renderQuality}, sg.AntiAliasingQuality {_renderQuality}, sg.FoliageQuality {_renderQuality}\"",
                    WorkingDirectory = Path.GetDirectoryName(exePath) ?? "",
                    UseShellExecute = true
                })?.Dispose();
                _airSimStatus.Text = "AirSim: starting... (~10s until Connect will work)"; _airSimStatus.ForeColor = Theme.Text;
                _btnLaunchAirSim.Text = "Kill AirSim";
                SetActive(_btnLaunchAirSim, true);
            }
            catch (Exception ex)
            {
                _airSimStatus.Text = "AirSim launch failed: " + ex.Message; _airSimStatus.ForeColor = Theme.Danger;
            }
        }

        // Rewrites AirSim's own settings.json CameraDefaults.CaptureSettings (the actual capture
        // resolution lever - see ScaleToFit's comment) rather than adding a second config file;
        // only takes effect the next time AirSim is launched, same as the ExecCmds scalability
        // flags above. Best-effort: a missing/malformed settings.json just leaves it untouched
        // rather than crashing the panel over a launch-time convenience feature.
        static void WriteCaptureResolution(int width, int height)
        {
            try
            {
                string path = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.MyDocuments), "AirSim", "settings.json");
                if (!File.Exists(path)) return;
                var root = JsonNode.Parse(File.ReadAllText(path)) as JsonObject;
                if (root == null) return;
                var captureSettings = root["CameraDefaults"]?["CaptureSettings"]?[0] as JsonObject;
                if (captureSettings == null) return;
                captureSettings["Width"] = width;
                captureSettings["Height"] = height;
                File.WriteAllText(path, root.ToJsonString(new System.Text.Json.JsonSerializerOptions { WriteIndented = true }));
            }
            catch { /* best-effort - see comment above */ }
        }

        // Window capture shows whatever AirSim's own CameraDirector has as its active view - which
        // by default (ViewMode unset -> "FlyWithMe" for multirotor, confirmed in AirSim's own
        // AirSimSettings.hpp) is Unreal's OWN internal chase camera, completely separate from the
        // RPC-controllable vehicle cameras our tilt/zoom sliders (SimSetCameraPose/SimSetCameraFov)
        // actually move. That's why they stopped visibly doing anything once we switched from
        // simGetImage (which always rendered camera "0" directly, ignoring ViewMode entirely) to
        // window capture (which just shows whatever the window shows).
        //
        // We set "Fpv", NOT "Manual". Both would put a slider-controllable camera on screen, but
        // Manual's is the world ExternalCamera actor, which hard-crashes this packaged build the
        // instant it's touched (that actor isn't initialized here and AirSim's RPC layer doesn't
        // null-check it). Fpv instead calls fpv_camera_->showToScreen() (CameraDirector.cpp,
        // inputEventFpvView) - a camera that ships attached to the multirotor pawn and therefore
        // always exists. Since it's body-mounted, our usual negative-X pose offset still places it
        // behind the vehicle, so the view stays roughly the chase view it was, but now genuinely
        // moves when the sliders do.
        //
        // RecordUIVisible=false is the other setting written here: it's what removes AirSim's red REC
        // indicator from the lower-right of the viewport. That widget is composited into the window by
        // Unreal itself, so window capture picks it up as part of the image - and being a bright red
        // circle sitting in frame, it's exactly the sort of thing YOLO will keep finding. Removing it
        // at the source beats masking a corner of the frame: nothing has to be excluded from detection,
        // and the captured image is genuinely clean. Note it only affects window capture in the first
        // place - the RPC methods render the camera alone and never include any UI.
        //
        // Both are written just before launch because AirSim only reads settings.json at startup.
        static void WriteLaunchSettings(params (string Key, JsonNode? Value)[] entries)
        {
            try
            {
                string path = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.MyDocuments), "AirSim", "settings.json");
                if (!File.Exists(path)) return;
                var root = JsonNode.Parse(File.ReadAllText(path)) as JsonObject;
                if (root == null) return;
                foreach (var (key, value) in entries) root[key] = value;
                File.WriteAllText(path, root.ToJsonString(new System.Text.Json.JsonSerializerOptions { WriteIndented = true }));
            }
            catch { /* best-effort - see WriteCaptureResolution's comment */ }
        }

        static void SetDot(Label dot, bool on) => dot.ForeColor = on ? Theme.Good : Theme.Danger;

        // Visible ON/OFF state directly on the toggle buttons themselves (Enable API Control, Arm,
        // Sticks) - not just the separate status dots - so it's obvious at a glance whether a click
        // already registered, and pressing again to flip it back is always safe/expected.
        static void SetActive(Button b, bool active)
        {
            b.BackColor = active ? Theme.AccentDim : Theme.Bg2;
            b.ForeColor = active ? Color.White : Theme.Text;
            b.FlatAppearance.BorderColor = active ? Theme.Accent : Theme.Border;
        }

        // All of Connect/Ping/EnableApiControl/ArmDisarm/etc. are blocking socket calls
        // (MsgpackRpcClient.Call does a synchronous Read()) - they must never run directly on a
        // button-click handler, or a delayed/missing response freezes the whole window until
        // something forces the socket closed (e.g. AirSim exiting). Toggle/Safe below always hop
        // to a background thread for the actual RPC work and marshal only the UI update back.
        void Toggle()
        {
            if (_client.Connected)
            {
                _apiControlEnabled = false; _armed = false; _sticksLive = false; _cameraPosed = false;
                _client.Disconnect();
                _videoClient.Disconnect();
                _status.Text = "Disconnected"; _status.ForeColor = Theme.Danger;
                _btnConnect.Text = "Connect";
                _btnApiControl.Text = "Enable API Control"; _btnArm.Text = "Arm"; _btnSticksLive.Text = "Sticks: OFF";
                SetDot(_dotConnected, false); SetDot(_dotArmed, false); SetDot(_dotSticks, false);
                SetActive(_btnApiControl, false); SetActive(_btnArm, false); SetActive(_btnSticksLive, false);
                SetFlightButtonsEnabled(false);
                return;
            }

            if (!int.TryParse(_port.Text.Trim(), out int port))
            {
                _status.Text = "bad port"; _status.ForeColor = Theme.Danger;
                return;
            }

            string host = _host.Text.Trim();
            _btnConnect.Enabled = false;
            _status.Text = "Connecting..."; _status.ForeColor = Theme.Text;

            Task.Run(() =>
            {
                try
                {
                    _client.Connect(host, port);
                    _client.Ping();   // confirms the connection actually answers, not just that the TCP handshake succeeded
                    _videoClient.Connect(host, port);
                    _videoClient.Ping();
                    UiInvoke(() =>
                    {
                        _status.Text = $"Connected to {host}:{port}"; _status.ForeColor = Theme.Good;
                        _btnConnect.Text = "Disconnect";
                        _btnConnect.Enabled = true;
                        SetDot(_dotConnected, true);
                        SetFlightButtonsEnabled(true);
                    });
                }
                catch (Exception ex)
                {
                    _client.Disconnect();
                    _videoClient.Disconnect();
                    UiInvoke(() =>
                    {
                        _status.Text = "Connect failed: " + ex.Message; _status.ForeColor = Theme.Danger;
                        _btnConnect.Enabled = true;
                    });
                }
            });
        }

        void Safe(Action action, string what, Action? onSuccess = null) => Task.Run(() =>
        {
            try
            {
                action();
                UiInvoke(() => { _status.Text = $"{what} ok"; _status.ForeColor = Theme.Good; onSuccess?.Invoke(); });
            }
            catch (Exception ex)
            {
                UiInvoke(() => { _status.Text = $"{what} failed: {ex.Message}"; _status.ForeColor = Theme.Danger; });
            }
        });

        // Returns whether the callback was actually queued. Callers that gate on a "redraw already
        // pending" flag must know this: if the post never happened, nothing will ever run to clear
        // their flag, and they'd stop redrawing forever. Callers that don't care can ignore it.
        bool UiInvoke(Action a)
        {
            if (!IsHandleCreated || IsDisposed) return false;
            try { BeginInvoke(a); return true; } catch { return false; }
        }

        // Continuous moveByRollPitchYawrateThrottle while armed + sticks-live, matching
        // DroneControl.cs's ControlLoop shape (own background loop, not a UI Timer, so a slow/blocked
        // RPC round trip never stalls the message pump). AirSimMultirotorClient.MoveByStick's
        // durationSec (0.02s default) directly bounds each call's round trip - measured ~22ms/call,
        // a hard floor (going smaller doesn't help further), so this loop's own delay is kept
        // minimal rather than stacking more wait on top; real achieved rate is ~35-40Hz, still
        // comfortably under Params.hpp's api_goal_timeout=60ms.
        async Task ControlLoop(CancellationToken ct)
        {
            _lastControlTick = _controlSw.Elapsed.TotalSeconds;
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    if (_client.Connected && _armed && _sticksLive)
                    {
                        double now = _controlSw.Elapsed.TotalSeconds;
                        // Clamp dt: if this loop was gated off for a while (sticks were OFF), the
                        // next tick's elapsed time would otherwise be huge, letting the ramp jump
                        // just as abruptly as it was supposed to prevent.
                        float dt = (float)Math.Min(now - _lastControlTick, 0.1);
                        _lastControlTick = now;

                        // NED: climbing is negative vz, hence the negation on throttle (positive = stick pushed up = climb).
                        // Trim is added AFTER the expo curve on purpose - see _sldPitchTrim. Clamped so
                        // trim can't push the commanded speed past full deflection.
                        float targetVx = Math.Clamp(Expo(_pitch) + _pitchTrim, -1f, 1f) * _maxHorizSpeed;
                        float targetVy = Math.Clamp(Expo(_roll) + _rollTrim, -1f, 1f) * _maxHorizSpeed;
                        float targetVz = -Expo(_throttle) * _maxVerticalSpeed;
                        float targetYawRate = Expo(_yaw) * _maxYawRateDeg;

                        // Added to the setpoint, deliberately OUTSIDE the stick clamp above - wind can
                        // legitimately carry the aircraft faster than its own commanded top speed, and
                        // it must survive the sticks being centred. Note this means centring the sticks
                        // no longer stops the drone dead once wind is dialled in: it drifts downwind
                        // until corrected, which is the entire point.
                        var (windBx, windBy) = WindInBodyFrame();
                        targetVx += windBx;
                        targetVy += windBy;

                        // alphaUp is what the Tilt slider scales; alphaDown is pinned to the measured
                        // tuning so letting go always stops the drone promptly and hands over to
                        // position hold, no matter how gentle the operator has made acceleration.
                        float alphaUp = 1f - MathF.Exp(-dt / SmoothingTau());
                        float alphaDown = 1f - MathF.Exp(-dt / VelocitySmoothingTau);
                        float yawAlpha = 1f - MathF.Exp(-dt / YawTau());
                        _curVx = Approach(_curVx, targetVx, alphaUp, alphaDown, VelocitySnap);
                        _curVy = Approach(_curVy, targetVy, alphaUp, alphaDown, VelocitySnap);
                        _curVz = Approach(_curVz, targetVz, alphaUp, alphaDown, VelocitySnap);
                        _curYawRate = Approach(_curYawRate, targetYawRate, yawAlpha, yawAlpha, YawRateSnap);

                        try { _client.MoveByStick(_curVx, _curVy, _curVz, _curYawRate); }
                        catch { /* transient RPC hiccup - next tick retries */ }
                    }
                    else
                    {
                        // Sticks are off/disarmed/disconnected - reset so re-engaging doesn't ramp
                        // FROM whatever stale velocity was last commanded, and so dt doesn't include
                        // this idle gap next time the branch above runs.
                        _curVx = _curVy = _curVz = _curYawRate = 0;
                        _lastControlTick = _controlSw.Elapsed.TotalSeconds;
                    }
                    await Task.Delay(5, ct);
                }
            }
            catch (OperationCanceledException) { }
        }

        // Drives the align-to-waypoint autopilot by writing _pitch/_roll - the SAME fields the on-
        // screen sticks write, so it rides ControlLoop's existing expo/smoothing/wind-compensation
        // pipeline for free instead of duplicating a second RPC path. That also makes cancellation
        // trivial: the instant a stick is actually grabbed, its own ValueChanged handler overwrites
        // whatever this loop just set, and this loop notices the drag and gives up the target
        // outright rather than silently resuming once the stick is released.
        async Task AlignLoop(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    if (_aligning && _client.Connected && _armed && _sticksLive)
                    {
                        if (_stickLeft.Dragging || _stickRight.Dragging)
                        {
                            CancelAlign("Align cancelled (manual stick input)");
                        }
                        else
                        {
                            double dX = _alignTargetX - _droneX, dY = _alignTargetY - _droneY;
                            float yawRad = _yawDeg * MathF.PI / 180f;
                            double dForward = dX * Math.Cos(yawRad) + dY * Math.Sin(yawRad);
                            double dRight = -dX * Math.Sin(yawRad) + dY * Math.Cos(yawRad);
                            double dist = Math.Sqrt(dForward * dForward + dRight * dRight);
                            if (dist < AlignArriveRadiusM)
                            {
                                int wp = _alignWaypointNumber;
                                _aligning = false;
                                _pitch = 0f; _roll = 0f;
                                UiInvoke(() => _lblSurvey.Text = $"Arrived at waypoint #{wp}");
                            }
                            else
                            {
                                float speedFrac = (float)Math.Clamp(dist / AlignRampRadiusM, 0.0, 1.0) * AlignCreepSpeedFrac;
                                _pitch = (float)(dForward / dist) * speedFrac;
                                _roll = (float)(dRight / dist) * speedFrac;
                            }
                        }
                    }
                    await Task.Delay(50, ct);
                }
            }
            catch (OperationCanceledException) { }
        }

        async Task TelemetryLoop(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    if (_client.Connected)
                    {
                        try
                        {
                            var t = _client.GetMultirotorState();
                            _yawDeg = (float)t.YawDeg;   // ControlLoop needs it to rotate world-frame wind into body frame
                            _droneX = (float)t.X; _droneY = (float)t.Y; _droneAltM = (float)-t.Z;
                            _rollDeg = (float)t.RollDeg; _pitchDeg = (float)t.PitchDeg;
                            _triangulation.UpdateDronePosition(t.X, t.Y, t.Lat, t.Lon);
                            string landed = t.LandedState == 0 ? "Landed" : "Flying";
                            // NED: +z is down, so altitude/climb-rate are the negation of Z/VzMps.
                            double heading = t.YawDeg < 0 ? t.YawDeg + 360 : t.YawDeg;
                            double groundSpeed = Math.Sqrt(t.VxMps * t.VxMps + t.VyMps * t.VyMps);
                            // 6dp is ~0.1m of latitude - any more is noise, any less loses real position.
                            string text = $"Altitude: {-t.Z:F1} m\r\n" +
                                          $"Heading: {heading:F0} deg\r\n" +
                                          $"Pitch: {t.PitchDeg:F1} deg   Roll: {t.RollDeg:F1} deg\r\n" +
                                          $"Speed: {groundSpeed:F1} m/s   Climb: {-t.VzMps:F1} m/s\r\n" +
                                          $"GPS: {t.Lat:F6}, {t.Lon:F6}   ({t.GpsAltM:F1} m MSL)\r\n" +
                                          $"pos (x,y,z): {t.X:F2}, {t.Y:F2}, {t.Z:F2} m\r\n" +
                                          $"state: {landed}";
                            UiInvoke(() => _telemetry.Text = text);
                        }
                        catch { /* transient RPC hiccup - next tick retries */ }
                    }
                    await Task.Delay(200, ct);
                }
            }
            catch (OperationCanceledException) { }
        }

        // Three frame sources, picked by the Performance panel's Capture method combo:
        // WindowCapture (default) grabs pixels straight off AirSim's own rendered window
        // (WindowCapture.cs/PrintWindow) - native resolution/quality, no RPC or PNG round-trip at
        // all. The two RPC fallbacks ask AirSim's API for a one-shot screenshot instead (simGetImage
        // for PNG, simGetImages compress=false for raw) - AirSim has no real video-streaming
        // protocol, so those are a polling slideshow, not true video (PNG measured ~400ms/call,
        // near AirSim's own capture+encode ceiling). The poll delay below defaults near-zero so a
        // new capture is issued as soon as the last one lands, but is Performance-panel adjustable
        // to trade smoothness for CPU. Runs on _videoClient, a separate connection from _client, so
        // the RPC-mode calls (slow) can never block stick responsiveness.
        async Task VideoLoop(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    if (_videoClient.Connected)
                    {
                        if (!_cameraPosed)
                        {
                            // ALWAYS external=false (the vehicle-mounted camera) - external=true (the
                            // world "ExternalCamera" actor) crashes this AirSimNH build outright the
                            // moment it's touched, most likely because that actor isn't actually
                            // initialized in this particular packaged level/blueprint and AirSim's RPC
                            // layer doesn't null-check it before use (unlike CameraDirector's OWN
                            // internal activation code, which does guard it). Tilt/zoom therefore only
                            // affect what's visible under the RPC capture methods, not window capture -
                            // a real, currently-unsolved limitation, not something to keep chasing
                            // live against a simulator that crashes when it's wrong.
                            try
                            {
                                ApplyCameraTilt(_cameraTiltRad);
                                ApplyCameraFov(_cameraFovDeg);
                                ApplyWind();   // wind is sim-side state, so it needs re-sending per connection
                                // Applies the AirSim Options panel's current checkbox state (defaults
                                // checked) - the checkbox's own CheckedChanged only fires on a click,
                                // so this is what makes the DEFAULT take effect on a fresh connection.
                                if (_hideAirSimMessages) _videoClient.SimRunConsoleCommand("DisableAllScreenMessages");
                                _cameraPosed = true;
                            }
                            catch { /* retry next tick */ }
                        }
                        try
                        {
                            Bitmap? frame = _captureMethod switch
                            {
                                CaptureMethod.WindowCapture => CaptureWindowFrameSafe(),
                                CaptureMethod.RpcRaw => CaptureRawFrame(),
                                _ => CapturePngFrame()
                            };
                            if (frame != null)
                            {
                                // Stills and recording take the FULL-resolution capture, before any
                                // display scaling and before the sticks/boxes are composited on - what
                                // gets saved is the drone's camera image, not a picture of this UI.
                                // Done synchronously here so it can't race the UI callback that owns
                                // disposing this bitmap.
                                _lastCaptureSize = frame.Size;
                                CaptureIfRequested(frame);
                                // Full-resolution clone for DetectionLoop, taken BEFORE any display
                                // scaling below - so turning the "Video display size" slider down
                                // doesn't also degrade what YOLO sees. Only bother cloning when
                                // detection is actually on (skips a copy every tick otherwise).
                                if (_detectEnabled)
                                {
                                    lock (_fullFrameLock)
                                    {
                                        _latestFullFrame?.Dispose();
                                        _latestFullFrame = (Bitmap)frame.Clone();
                                    }
                                }
                                // Read once per tick (not inside the UI-thread lambda) since these
                                // are plain fields/property reads, same as the pre-existing
                                // _video.ClientSize read this replaced - safe from a background
                                // thread, no marshaling needed for a value read.
                                int pct = _videoSizePercent;
                                var videoSize = _video.ClientSize;
                                var capTarget = new Size(Math.Max(1, videoSize.Width * pct / 100), Math.Max(1, videoSize.Height * pct / 100));
                                // Coalesced exactly like GamepadLoop's redraw, and for a more severe
                                // reason: this loop retries every _videoPollDelayMs (10ms default)
                                // but the callback below costs far more than that (ScaleToFit plus
                                // RecomposeVideo's full composite), so uncoalesced it posts frames
                                // faster than the UI thread can retire them. That backlog is what
                                // freezes the app - and it starves INPUT specifically, because
                                // GetMessage serves posted messages (which is what BeginInvoke
                                // queues) ahead of mouse and keyboard, so a queue that never drains
                                // empty means clicks are never reached even though the app keeps
                                // running and painting. Dropping a frame here is invisible; letting
                                // the queue grow is fatal.
                                if (_videoRedrawPending)
                                {
                                    frame.Dispose();   // skipped frame still owns a bitmap
                                }
                                else
                                {
                                    _videoRedrawPending = true;
                                    bool queued = UiInvoke(() =>
                                    {
                                        try
                                        {
                                            var scaled = ScaleToFit(frame, capTarget);
                                            frame.Dispose();
                                            _baseFrame?.Dispose();
                                            _baseFrame = scaled;
                                            RecomposeVideo();
                                        }
                                        // Cleared last, so the gap between this callback finishing and
                                        // the loop posting the next one is a real window with nothing
                                        // pending - that is when input finally gets serviced.
                                        finally { _videoRedrawPending = false; }
                                    });
                                    if (!queued) { _videoRedrawPending = false; frame.Dispose(); }
                                }
                            }
                        }
                        catch { /* transient RPC hiccup - next tick retries */ }
                    }
                    await Task.Delay(_videoPollDelayMs, ct);
                }
            }
            catch (OperationCanceledException) { }
        }

        // Bounded PrintWindow call - see the _windowCaptureBusy field comment for why this exists.
        // Gives up waiting after 800ms (this tick just shows no new frame) rather than ever blocking
        // VideoLoop indefinitely; the abandoned attempt, if it eventually finishes on its own, is
        // what clears the busy flag so the NEXT tick can try again instead of piling up further
        // blocked attempts on top of an already-stuck one.
        Bitmap? CaptureWindowFrameSafe()
        {
            if (_windowCaptureBusy || _airSimHwnd == IntPtr.Zero) return null;
            _windowCaptureBusy = true;
            _captureAttemptStartedUtc = DateTime.UtcNow;
            var task = Task.Run(() => WindowCapture.Capture(_airSimHwnd));
            if (task.Wait(800))
            {
                _windowCaptureBusy = false;
                _captureAttemptStartedUtc = DateTime.MinValue;
                _captureOkCount++;
                return task.Result;
            }
            _captureStuckCount++;
            _ = task.ContinueWith(_ => { _windowCaptureBusy = false; _captureAttemptStartedUtc = DateTime.MinValue; });
            return null;
        }

        Bitmap? CapturePngFrame()
        {
            byte[] png = _videoClient.SimGetImage();
            if (png.Length == 0) return null;
            using var ms = new MemoryStream(png);
            using var tmp = new Bitmap(ms);
            return new Bitmap(tmp);   // real pixel copy - safe to use after ms/tmp are disposed
        }

        // simGetImages with compress=false returns raw B,G,R bytes (no alpha, no PNG codec on
        // either end) - confirmed against AirSim's own capture source (RenderRequest.cpp writes
        // item.B/G/R directly when !compress), which is exactly System.Drawing's own
        // Format24bppRgb byte order, so the pinned buffer can be wrapped directly with no channel
        // reordering or per-pixel copy.
        Bitmap? CaptureRawFrame()
        {
            var (pixels, width, height) = _videoClient.SimGetImageRaw();
            if (pixels.Length == 0 || width <= 0 || height <= 0) return null;
            var handle = GCHandle.Alloc(pixels, GCHandleType.Pinned);
            try
            {
                using var tmp = new Bitmap(width, height, width * 3, PixelFormat.Format24bppRgb, handle.AddrOfPinnedObject());
                return new Bitmap(tmp);   // real pixel copy - safe to use after the pinned buffer is freed
            }
            finally { handle.Free(); }
        }

        // Runs on its own cadence rather than every VideoLoop tick - a single YOLOv5s inference
        // takes real time (tens to hundreds of ms even on a GPU), so this always waits for the
        // previous pass to finish before starting the next rather than piling up overlapping runs.
        // Model load happens lazily on first enable (off the UI thread) so toggling Detect doesn't
        // freeze the panel for however long DirectML takes to spin up a session.
        async Task DetectionLoop(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    if (_detectEnabled)
                    {
                        if (_yolo == null)
                        {
                            try { _yolo = new YoloOnnxDetector(Path.Combine(AppContext.BaseDirectory, "models", "yolov5s.onnx")); }
                            catch (Exception ex)
                            {
                                _detectEnabled = false;
                                UiInvoke(() =>
                                {
                                    _btnDetect.Text = "🎯 Detect: OFF"; SetActive(_btnDetect, false);
                                    _detectLog.Text = $"YOLO: model load failed - {ex.Message}";
                                });
                            }
                        }

                        if (_yolo != null)
                        {
                            Bitmap? snapshot;
                            lock (_fullFrameLock) snapshot = _latestFullFrame != null ? (Bitmap)_latestFullFrame.Clone() : null;
                            if (snapshot != null)
                            {
                                var size = snapshot.Size;
                                var dets = _yolo.Detect(snapshot);
                                snapshot.Dispose();

                                // Feed the triangulation map: each box's horizontal position within the
                                // frame becomes an angle off the camera boresight (half-FOV at the edges),
                                // added to the drone's current heading to get a world-frame bearing line.
                                // Flattened to 2D on purpose (no camera-tilt/elevation term) - the map is a
                                // top-down plan, not a 3D scene.
                                if (dets.Count > 0)
                                {
                                    float ox = _droneX, oy = _droneY, yaw = _yawDeg, hFov = _cameraFovDeg;
                                    foreach (var (label, box, _) in dets)
                                    {
                                        float cx = box.Left + box.Width / 2f;
                                        float offsetFrac = size.Width > 0 ? (cx - size.Width / 2f) / (size.Width / 2f) : 0f;
                                        float bearingDeg = yaw + offsetFrac * (hFov / 2f);
                                        _triangulation.AddAutoDetection(label, ox, oy, bearingDeg);
                                    }
                                }
                                // Reported regardless of whether anything is actually drawn, so a
                                // model that's running but seeing nothing (or erroring, or never
                                // getting a frame) is visible instead of indistinguishable from
                                // "boxes just aren't rendering".
                                string status = _yolo.LastError != null
                                    ? $"YOLO: inference error - {_yolo.LastError}"
                                    : $"YOLO: {_yolo.LastKeptCount} shown / {_yolo.LastCandidateCount} above threshold  ({_yolo.LastInferenceMs}ms, best conf seen {_yolo.LastMaxConfidence * 100:F0}%)";
                                // Detection can be switched off between this inference starting and
                                // its result landing on the UI thread. Without this check the stale
                                // result reinstates _detections right after the button handler
                                // cleared it, so the last boxes stay on screen permanently - nothing
                                // ever draws again to remove them.
                                UiInvoke(() =>
                                {
                                    if (!_detectEnabled) return;
                                    _detections = dets; _detectionSourceSize = size; _detectLog.Text = status; RecomposeVideo();
                                });
                            }
                            else
                            {
                                UiInvoke(() => { if (_detectEnabled) _detectLog.Text = "YOLO: waiting for a video frame..."; });
                            }
                        }
                    }
                    await Task.Delay(30, ct);
                }
            }
            catch (OperationCanceledException) { }
        }

        // Keeps the Launch/Kill button and status label truthful regardless of how AirSim's process
        // state actually changed - launched from this button, started manually beforehand, or closed/
        // crashed on its own - rather than only reflecting the last action taken through this panel.
        async Task AirSimProcessWatchLoop(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    var procs = Process.GetProcessesByName("AirSimNH");
                    bool running = procs.Length > 0;
                    foreach (var p in procs)
                    {
                        // AirSimNH launches as a stub that spawns the real engine process, so the
                        // handle Process.Start returned at launch time isn't necessarily the one
                        // doing the actual rendering work - re-applying priority here on every
                        // matching process (stub and engine both), on every poll tick, catches
                        // whichever one(s) exist regardless of when they appeared.
                        try { if (p.PriorityClass != _airSimPriority) p.PriorityClass = _airSimPriority; } catch { }
                        p.Dispose();
                    }

                    // Window capture support: find the real game window once it appears (can take a
                    // few seconds after the process starts) and move it off-screen exactly ONCE,
                    // right when found - confirmed by manually dragging the window off-screen while
                    // running (capture kept working fine) that the position itself was never the
                    // problem; the freeze traced back to this loop calling FindMainWindow/
                    // SetWindowPos EVERY 1.5s indefinitely (see MoveOffscreen's doc comment). Only
                    // running this once per launch (guarded by _airSimHwnd already being set) removes
                    // that repeated foreign-window-call exposure entirely. Still timeout-guarded for
                    // the one time it does run.
                    if (running)
                    {
                        if (_airSimHwnd == IntPtr.Zero && !_windowRepositionBusy)
                        {
                            _windowRepositionBusy = true;
                            var task = Task.Run(() =>
                            {
                                var hwnd = WindowCapture.FindMainWindow("AirSimNH");
                                if (hwnd != IntPtr.Zero)
                                {
                                    WindowCapture.MoveOffscreen(hwnd);
                                    _airSimHwnd = hwnd;
                                }
                            });
                            if (task.Wait(800)) _windowRepositionBusy = false;
                            else _ = task.ContinueWith(_ => _windowRepositionBusy = false);
                        }
                    }
                    else _airSimHwnd = IntPtr.Zero;

                    // Diagnostic suffix, window-capture mode only: a climbing "STUCK Ns" is the
                    // smoking gun for "PrintWindow itself never returns" - only updates every 1.5s
                    // (this loop's own cadence), so it's a coarse readout, not a live stopwatch, but
                    // enough to tell a genuine hang apart from normal operation.
                    string captureInfo = "";
                    if (running && _captureMethod == CaptureMethod.WindowCapture)
                    {
                        captureInfo = _captureAttemptStartedUtc == DateTime.MinValue
                            ? $"  |  capture: {_captureOkCount} ok / {_captureStuckCount} stuck"
                            : $"  |  capture: STUCK {(DateTime.UtcNow - _captureAttemptStartedUtc).TotalSeconds:F1}s";
                    }
                    UiInvoke(() =>
                    {
                        if (running)
                        {
                            _airSimStatus.Text = "AirSim: running" + captureInfo; _airSimStatus.ForeColor = Theme.Good;
                            _btnLaunchAirSim.Text = "Kill AirSim";
                            SetActive(_btnLaunchAirSim, true);
                        }
                        else
                        {
                            _airSimStatus.Text = "AirSim: not running"; _airSimStatus.ForeColor = Theme.Danger;
                            _btnLaunchAirSim.Text = "Launch AirSim";
                            SetActive(_btnLaunchAirSim, false);
                        }
                    });
                    await Task.Delay(1500, ct);
                }
            }
            catch (OperationCanceledException) { }
        }

        // Xbox/XInput-compatible controller support (XInputGamepad.cs). Polled continuously
        // regardless of connection/arm state - harmless, since these fields only actually reach
        // AirSim once ControlLoop's own _armed && _sticksLive gate lets them through, same safety
        // gate the mouse-dragged on-screen sticks are already subject to. Left stick = yaw/climb,
        // right stick = roll/pitch - identical mapping to the on-screen sticks (left = yaw+throttle,
        // right = roll+pitch), and the on-screen sticks visually mirror the controller's position
        // (JoystickState.SetVisualPosition) so both stay in sync rather than looking stale.
        // Set true when a gamepad UI redraw has been queued via BeginInvoke, cleared when that
        // callback actually runs on the UI thread. Single-writer each direction (loop sets true, UI
        // callback sets false) so a plain volatile bool is safe. Coalesces the 60Hz gamepad poll so
        // at most ONE redraw is ever pending: without this, UiInvoke (BeginInvoke, no backpressure)
        // queues a fresh RecomposeVideo every 16ms, and the moment one callback exceeds 16ms the
        // queue grows without bound -> progressive input lag -> total freeze while the window stays
        // OS-responsive (a flooded message pump, not a deadlock).
        volatile bool _gamepadRedrawPending;

        async Task GamepadLoop(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    bool connected = XInputGamepad.TryGetState(0, out var gp);
                    if (connected)
                    {
                        _yaw = gp.LeftX;
                        _throttle = gp.LeftY;
                        _roll = gp.RightX;
                        _pitch = gp.RightY;
                    }
                    // Drop this frame's redraw if the previous one hasn't been processed yet - the
                    // control-input fields above are already updated every loop regardless; only the
                    // visual catch-up is skipped, and the next drained callback shows the latest gp.
                    if (!_gamepadRedrawPending)
                    {
                        _gamepadRedrawPending = true;
                        UiInvoke(() =>
                        {
                            _gamepadRedrawPending = false;
                            SetDot(_dotGamepad, connected);
                            if (connected)
                            {
                                _stickLeft.SetVisualPosition(gp.LeftX, gp.LeftY);
                                _stickRight.SetVisualPosition(gp.RightX, gp.RightY);
                                RecomposeVideo();
                            }
                        });
                    }
                    await Task.Delay(16, ct);   // ~60Hz, typical game-controller poll rate
                }
            }
            catch (OperationCanceledException) { }
        }
    }
}
