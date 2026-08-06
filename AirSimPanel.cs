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

        // Deceleration's own gentle end is deliberately far short of GentleSmoothingTau's 5s (that
        // combination was tried and rejected before, for acceleration AND deceleration together) -
        // this is only meant to take the edge off an underdamped release, not turn a stop into a coast.
        const float DecelGentleSmoothingTau = 2.0f;   // seconds, the 0% end
        volatile float _decelAggressiveness = 1f;     // 100%, matching _sldDecelAggression's default

        float DecelTau()
        {
            float agg = _decelAggressiveness;
            return 1f / ((1f - agg) / DecelGentleSmoothingTau + agg / VelocitySmoothingTau);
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
        // Camera offset (behind/above the vehicle) - these are the values CameraModel.Build uses for
        // EVERY ground-cast/lift/grid/crosshair calculation, so they matter a lot. Zero: the camera
        // sits exactly at the body/GPS origin. A prior 0.5m forward "nose cam" offset (to keep the
        // airframe out of frame) turned out to silently break every ground-truth comparison in this
        // file - the World Grid's "0,0" is anchored to _droneX/_droneY (the vehicle's own telemetry
        // position), while the crosshair/aimHit ray starts at the CAMERA origin, so any nonzero offset
        // makes "under the camera" and "under the drone" two different ground points even when the
        // boresight math is perfectly correct - exactly the mismatch the user's diagram showed at
        // tilt -90. Zero keeps both readouts anchored to the same point.
        // NOTE: we also tried auto-calibrating this from simGetCameraInfo's reported PositionBody (see
        // /c/airsim.camerainfo) but that reported ~1.55m of extra height that made things worse -
        // simGetCameraInfo's pose isn't in the frame we assumed (likely not body-origin-relative), so
        // it's not safe to feed straight into CameraModel.
        const float CameraOffsetX = 0f, CameraOffsetZ = 0f;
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
        volatile float _droneVzMps;   // measured climb rate (+ = climbing) - see AltHoldSettleVzMps's own doc comment
        volatile float _droneHorizSpeedMps;      // sqrt(Vx^2+Vy^2) - real measured ground speed, for the horizontal idle-hold's settle gate
        volatile float _droneYawRateDegPerSec;   // approximated by differencing consecutive _yawDeg readings (TelemetryLoop has no raw angular-velocity field) - a settle-gate THRESHOLD input only, not a control feedback signal
        float _lastYawSampleDeg; double _lastYawSampleSec = double.NaN;
        // Object/survey-point bearing triangulation (ObjectTriangulation.cs) - fed by DetectionLoop
        // (YOLO) and the Mark Point button, read live by TriangulationMapForm.
        readonly TriangulationStore _triangulation = new();
        // Map/3D Survey/Point Cloud/Waypoints used to be four separate floating Forms; they now share
        // one AnalysisWorkspaceForm (tiled 2x2, any pane maximizable) - ShowWorkspace opens/focuses it
        // and jumps straight to the pane the user clicked, so each toolbar button still feels like
        // "open that view" even though it's the same shared window underneath.
        AnalysisWorkspaceForm? _workspace;
        const float LevelLockDeg = 2f;   // roll/pitch tolerance for the crosshair's "locked" ring

        // Bottom-camera ring-align autopilot + waypoint list (Waypoint.cs) - right-click a ground
        // point in bottom-cam mode, the drone creeps to sit directly above it. All primitive fields
        // (not a nullable tuple) so they stay `volatile`-legal for the AlignLoop/UI-thread handoff.
        readonly WaypointList _waypoints = new();
        volatile bool _aligning;
        volatile float _alignTargetX, _alignTargetY;
        volatile int _alignWaypointNumber;
        const float AlignArriveRadiusM = 0.3f;   // "close enough" - stop and hold
        const float AlignRampRadiusM = 2.5f;     // full creep speed reached beyond this; inside, ramps down smoothly
        const float AlignCreepSpeedFrac = 0.15f; // fraction of _maxHorizSpeed - "slowly", per spec

        // Orbit scan: fly a constant-velocity circle around a locked target, nose (and a downward-tilted
        // forward camera) always pointed at it, so RunSegFrame's scan-target lock captures it from every
        // angle. Constant velocity + an eased-in speed = almost no accel/decel rocking. Like AlignLoop it
        // writes _pitch/_roll/_yaw/_throttle and rides ControlLoop's smoothing; grabbing a stick aborts.
        volatile bool _orbiting;
        volatile float _orbitCenterX, _orbitCenterY;
        int _tiltBeforeOrbit;   // _sldCameraTilt.Value saved by StartOrbitScan, restored by StopOrbit
        // One-shot: set by a caller (e.g. the orbit wizard) right before StartOrbitScan, invoked-and-
        // cleared by StopOrbit with its own "why" string so the caller knows exactly when an orbit ends
        // and whether it was a clean completion or an abort, without polling _orbiting.
        Action<string>? _onOrbitDone;
        volatile float _orbitRadiusM = 8f;       // distance from the object (live-tunable)
        volatile float _orbitAltM = 6f;          // altitude to hold, metres AGL
        volatile float _orbitSpeedMps = 2.5f;    // tangential speed (m/s), live from the Orbit speed slider
        volatile int _orbitDir = 1;              // +1 = CCW, -1 = CW
        // While an autopilot loop (orbit) owns the sticks, ControlLoop skips the expo curve so the small
        // velocity fractions it commands aren't crushed to a crawl - expo is for human fingers, not a
        // velocity setpoint. This is why the orbit "hardly moved" before.
        volatile bool _autopilotDirect;
        bool _orbitReachedRadius;                // false until the drone first reaches the ring - see DriveOrbit
        double _orbitSwept, _orbitLastAngle = double.NaN, _orbitStartSec;
        const float OrbitRadialGain = 0.4f;      // how hard it pulls back onto the radius
        const float OrbitYawKp = 2.5f;           // heading-error(deg) -> yaw rate(deg/s); big enough to actually track
        const float OrbitAltGain = 0.5f;         // altitude-error -> climb fraction; also the PID's starting Kp until tuned
        const float OrbitRampSec = 2.5f;         // ease speed in over this long (no startup lurch)
        const float OrbitTurns = 1.0f;           // full revolutions before it stops

        // Shared altitude-hold outer-loop PID - the single choke point DriveOrbit, DriveLinePass, and
        // AltitudeTuneLoop all go through (see AltitudeHoldThrottle below), so tuning one gain set via
        // Auto-Tune improves altitude hold everywhere at once instead of leaving separate hand-tuned
        // copies to drift apart. Starts at the old bare-P behaviour (Kp=OrbitAltGain, Ki=Kd=0) so nothing
        // changes in feel until a tune run computes and applies better gains.
        readonly PidController _altitudePid = new(OrbitAltGain, 0.0, 0.0);
        double _lastAltPidTick;

        // Converts a target altitude into a -1..1 throttle fraction via _altitudePid. Error is
        // normalised by _maxVerticalSpeed BEFORE reaching the PID (matching the old bare-gain formula's
        // units exactly), so Kp=OrbitAltGain/Ki=Kd=0 reproduces today's behaviour bit-for-bit pre-tune.
        float AltitudeHoldThrottle(double targetAltM)
        {
            double now = _controlSw.Elapsed.TotalSeconds;
            double dt = _lastAltPidTick > 0 ? Math.Min(now - _lastAltPidTick, 0.2) : 0.05;
            _lastAltPidTick = now;
            double normErr = (targetAltM - _droneAltM) / Math.Max(0.5f, _maxVerticalSpeed);
            float output = (float)_altitudePid.Update(normErr, _droneAltM, dt);
            _lastAltCorrection = output;
            _lastAltCorrectionSec = now;
            return output;
        }

        // Shared horizontal-position-hold outer-loop PIDs - two instances (each needs its own
        // independent integral/derivative state) but always kept at the SAME Kp/Ki/Kd, since pitch and
        // roll are already treated as fully symmetric everywhere else in this file (one shared
        // _maxHorizSpeed, one shared _tiltAggressiveness/_decelAggressiveness pair for both axes).
        readonly PidController _xPid = new(0.3, 0.0, 0.0);
        readonly PidController _yPid = new(0.3, 0.0, 0.0);
        double _lastPosPidTick;
        float _lastHorizCorrection; double _lastHorizCorrectionSec;

        // Converts a target world-frame (X,Y) into a body-frame (pitch, roll) -1..1 stick pair. Error is
        // computed in world frame (matching how _droneX/_droneY are already stored) and normalised by
        // _maxHorizSpeed exactly like AltitudeHoldThrottle normalises altitude error, then the resulting
        // world-frame corrective velocity is rotated into body frame by the current yaw - the SAME
        // rotation DriveOrbit/DriveLinePass already use to turn a world-frame intent into pitch/roll.
        (float Pitch, float Roll) HorizontalHoldStick(double targetX, double targetY)
        {
            double now = _controlSw.Elapsed.TotalSeconds;
            double dt = _lastPosPidTick > 0 ? Math.Min(now - _lastPosPidTick, 0.2) : 0.05;
            _lastPosPidTick = now;

            double normErrX = (targetX - _droneX) / Math.Max(0.5f, _maxHorizSpeed);
            double normErrY = (targetY - _droneY) / Math.Max(0.5f, _maxHorizSpeed);
            double vWorldX = _xPid.Update(normErrX, _droneX, dt);
            double vWorldY = _yPid.Update(normErrY, _droneY, dt);

            double yawRad = _yawDeg * Math.PI / 180.0;
            double fwd = vWorldX * Math.Cos(yawRad) + vWorldY * Math.Sin(yawRad);
            double right = -vWorldX * Math.Sin(yawRad) + vWorldY * Math.Cos(yawRad);
            float pitch = (float)Math.Clamp(fwd, -1.0, 1.0);
            float roll = (float)Math.Clamp(right, -1.0, 1.0);
            _lastHorizCorrection = Math.Max(Math.Abs(pitch), Math.Abs(roll));
            _lastHorizCorrectionSec = now;
            return (pitch, roll);
        }

        // Shared yaw/heading-hold outer-loop PID.
        readonly PidController _yawPid = new(2.0, 0.0, 0.0);
        double _lastYawPidTick;
        float _lastYawCorrection; double _lastYawCorrectionSec;

        // Converts a target heading into a -1..1 yaw-rate stick fraction via _yawPid, using the same
        // wraparound-aware heading error DriveOrbit's own yaw-to-centre tracking already uses
        // (NormalizeDeg). Deliberately passes the normalised ERROR, not raw _yawDeg, as the PID's
        // derivative "measurement" - heading wraps at +/-180, which would otherwise produce a huge
        // spurious derivative spike crossing the wrap boundary for what's physically a tiny rotation;
        // the normalised error is already wraparound-safe and, with the hold's target fixed while
        // engaged, carries the same rate-of-change information.
        float YawHoldRate(double targetHeadingDeg)
        {
            double now = _controlSw.Elapsed.TotalSeconds;
            double dt = _lastYawPidTick > 0 ? Math.Min(now - _lastYawPidTick, 0.2) : 0.05;
            _lastYawPidTick = now;
            double normErr = NormalizeDeg(targetHeadingDeg - _yawDeg) / Math.Max(1f, _maxYawRateDeg);
            float output = (float)_yawPid.Update(normErr, normErr, dt);
            _lastYawCorrection = output;
            _lastYawCorrectionSec = now;
            return output;
        }

        // Idle-hold: once the throttle stick is released during ORDINARY manual flight (not an
        // autopilot loop - those already drive AltitudeHoldThrottle themselves with their own target)
        // AND the drone has actually stopped ascending/descending - not just the stick reaching centre,
        // which only means WE stopped commanding motion; the airframe still coasts for a bit on its own
        // momentum/SimpleFlight's own deceleration lag - ControlLoop hands vertical control to the tuned
        // _altitudePid instead of just asking AirSim for a flat vz=0 and hoping it holds. Waiting for the
        // real settle means the captured hold altitude is wherever it actually came to rest, not a point
        // it's still coasting through, which would otherwise have the PID fighting that leftover
        // momentum the instant it engages. Re-centring after moving the stick (and re-settling) recaptures
        // wherever the drone is THEN as the new hold point, not the old one.
        const float AltHoldStickDeadzone = 0.05f;
        const float AltHoldSettleVzMps = 0.15f;   // real climb/descent rate under this = "actually stopped"
        bool _altHoldActive;
        float _altHoldTargetM;

        // Same idle-hold pattern as altitude, for horizontal position and yaw/heading - see
        // ControlLoop's own comment at each engagement site for why every one of these gates on the
        // REAL measured rate settling, not just the stick reaching centre.
        const float PosHoldSettleSpeedMps = 0.15f;
        const float YawHoldSettleDegPerSec = 3f;
        bool _posHoldActive;
        float _posHoldTargetX, _posHoldTargetY;
        bool _yawHoldActive;
        float _yawHoldTargetDeg;

        // --- Reproducible straight-line test pass (🏁 Line Pass) -----------------------------------
        // Same shape as Orbit Scan (DriveOrbit) - constant-speed autopilot writing _pitch/_roll/_yaw/
        // _throttle, ridden by ControlLoop's smoothing, aborted by grabbing a stick - just a straight
        // line instead of a circle. The point is exact repeatability for comparing changes: StartLinePass
        // teleports to the saved Save Loc spot FIRST (not just "wherever you happen to be"), so every run
        // starts from the identical position/heading/altitude, then flies the same set distance/heading/
        // speed. Camera tilt is deliberately left untouched (unlike Orbit, which auto-computes a look-at
        // angle) - whatever _sldCameraTilt is set to when you hit Go is what holds for the whole pass,
        // e.g. pinned at 25 deg for a controlled comparison.
        volatile bool _linePassing;
        volatile float _lineDistanceM = 20f;     // metres to travel (live-tunable)
        volatile float _lineHeadingDeg;          // compass heading to fly (0 = north/+X, 90 = east/+Y)
        volatile float _lineSpeedMps = 2.5f;     // m/s, live from the Line speed slider
        float _lineStartX, _lineStartY, _lineStartAltM;   // captured at StartLinePass, after the teleport
        float _lineDirX, _lineDirY;              // unit heading vector, computed once at start
        double _linePassStartSec;                // for the same speed-ramp treatment as OrbitRampSec
        Action<string>? _onLinePassDone;         // one-shot, same contract as _onOrbitDone

        // --- Flight recording / playback (🔴 Record flight / ▶ Play flight) ------------------------
        // Record a real manual (stick-flown) pass once, save it, and replay it exactly - as many times
        // as needed - for repeatable testing (e.g. the Lines settings sweep, see RunLinesSweep). Unlike
        // Orbit Scan/Line Pass (which write VELOCITY fractions directly and skip expo via
        // _autopilotDirect, i.e. they re-interpret the flight as a setpoint), playback replays the RAW
        // recorded stick values through ControlLoop's ordinary expo/smoothing/idle-hold pipeline with
        // _autopilotDirect left false - reproducing what the original manual flight actually did/felt
        // like, not an autopilot's approximation of it.
        FlightRecording? _flightRecording;              // currently loaded (recorded or opened from disk)
        volatile bool _recordingFlight;
        double _flightRecordStartSec;
        double _lastFlightRecordSampleSec;
        const double FlightRecordSampleIntervalSec = 0.05;   // 20 Hz - dense enough to reproduce stick feel, small enough to keep the file modest

        volatile bool _flightPlaying;
        double _flightPlaybackStartSec;
        int _flightPlaybackIdx;
        Action<string>? _onFlightPlaybackDone;   // one-shot, same contract as _onLinePassDone/_onOrbitDone
        string? _flightRecordingPath;             // last saved/loaded path, shown in the status line

        // Shared by the Lines sweep with Line Pass: default folder for flight recordings, alongside the
        // photo/video capture folders this project already uses (see CaptureFolder's own doc comment).
        static string FlightRecordingsFolder => CaptureFolder(Environment.SpecialFolder.MyDocuments, Path.Combine("HS175D Sim", "Flights"));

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

        readonly Button _btnApiControl = Theme.IconBtn("plug", 0, 0);
        readonly Button _btnArm = Theme.IconBtn("bolt", 0, 0);
        readonly Button _btnTakeoff = Theme.IconBtn("takeoff", 0, 0);
        readonly Button _btnLand = Theme.IconBtn("land", 0, 0);
        readonly Button _btnHover = Theme.IconBtn("hover", 0, 0);
        readonly Button _btnSticksLive = Theme.IconBtn("joystick", 0, 0);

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
        readonly IconButton _btnDetect = Theme.IconBtn("crosshair", "Detect: OFF", IconCaptionPosition.Right, 0, 0, 112, 26, iconSize: 16);
        bool _detectEnabled;
        // Triangulation map + manual survey trigger (ObjectTriangulation.cs / TriangulationMapForm.cs).
        readonly Button _btnMap = Theme.IconBtn("map", "Map", IconCaptionPosition.Right, 0, 0, 76, 26, iconSize: 16);
        readonly Button _btn3D = Theme.IconBtn("axes3d", "3D View", IconCaptionPosition.Right, 0, 0, 92, 26, iconSize: 16);
        readonly Button _btnWaypoints = Theme.IconBtn("route", "Waypoints", IconCaptionPosition.Right, 0, 0, 104, 26, iconSize: 16);
        readonly Button _btnMarkPoint = Theme.IconBtn("pin", "Mark Point", IconCaptionPosition.Right, 0, 0, 112, 26, iconSize: 16);
        readonly Label _lblSurvey = Theme.Lbl("", 0, 0, Theme.Muted);
        // Vision point cloud (PointCloudModel.cs / PointCloudForm.cs): _btnCloud toggles generation,
        // _btnCloudView opens the orbit viewer. Fed by DetectionLoop below.
        readonly Button _btnCloud = Theme.IconBtn("cloud", 0, 0);
        readonly Button _btnCloudView = Theme.IconBtn("orbit", 0, 0);
        readonly Button _btnScene = Theme.IconBtn("tree", 0, 0);
        readonly Button _btnScan = Theme.IconBtn("dish", 0, 0);
        readonly Button _btnSaveLoc = Theme.IconBtn("pin", 0, 0);
        readonly Button _btnGoLoc = Theme.IconBtn("rocket", 0, 0);
        readonly Button _btnLinePass = Theme.IconBtn("flag", 0, 0);
        readonly Button _btnOrbitWizard = Theme.IconBtn("wand", 0, 0);
        readonly Button _btnWorldMap = Theme.IconBtn("world", 0, 0);
        readonly Button _btnAutoTune = Theme.IconBtn("target", 0, 0);
        // Experimental: classical line-segment detection (CvLineDetector.cs, OpenCvSharp LSD) - the
        // Tier-2 building-wireframe roadmap step. Independent of Detect/Cloud - can run alongside either.
        readonly Button _btnLines = Theme.IconBtn("wireframe", 0, 0);
        bool _linesEnabled;
        LineGraph _lineGraph = new();
        Size _lineSourceSize;
        // LSD is real per-frame CPU work (Bitmap clone + native OpenCV call), unlike a cheap toggle -
        // structural edges don't change tick to tick anyway, so this runs at ~4Hz instead of riding
        // DetectionLoop's full 30ms cadence alongside YOLO/segmentation.
        DateTime _lastLineRunUtc = DateTime.MinValue;
        // Skip-if-unchanged bookkeeping (see DetectionLoop's Lines branch) - the pose/settings that
        // produced the CURRENTLY-shown result, so a stationary drone with untouched sliders doesn't
        // pay for a fresh LSD/graph/lift pass every ~250ms tick just to reproduce the same thing.
        FramePose? _lastLineProcessedPose;
        (int, int, int, int, int, int, int, int, int, int)? _lastLineSliderSnapshot;
        string _lastLineStatus = "";
        // Live tunables for LineGraph.Build (see its own doc comment for what each one does) - read
        // directly off these sliders every DetectionLoop pass, so the effect of a change shows up on
        // the very next ~4Hz tick instead of needing a reconnect/restart.
        readonly TrackBar _sldLineMergeRadius = new() { Minimum = 1, Maximum = 30, Value = 10, TickFrequency = 5, AutoSize = false };       // px
        readonly TrackBar _sldLineMinLength = new() { Minimum = 1, Maximum = 60, Value = 15, TickFrequency = 5, AutoSize = false };         // px
        readonly TrackBar _sldLineCollinearTol = new() { Minimum = 1, Maximum = 45, Value = 15, TickFrequency = 5, AutoSize = false };      // deg
        readonly TrackBar _sldLineParallelAngleTol = new() { Minimum = 1, Maximum = 30, Value = 8, TickFrequency = 5, AutoSize = false };   // deg
        readonly TrackBar _sldLineParallelOffsetTol = new() { Minimum = 1, Maximum = 60, Value = 12, TickFrequency = 5, AutoSize = false }; // px
        readonly TrackBar _sldLineParallelMaxGap = new() { Minimum = 1, Maximum = 300, Value = 40, TickFrequency = 20, AutoSize = false };  // px
        // Ground-cast is numerically unstable for near-horizontal rays (rooflines, anything above the
        // horizon) - a tiny angle difference swings the ground hit by tens of metres, fanning elevated
        // edges out into a starburst instead of a coherent shape. A real ground-level edge (a curb, a
        // foundation line) a few pixels long in frame lifts to a few metres in 3D; a near-horizon
        // roofline pixel-pair lifts to tens/hundreds of metres for the same tiny pixel distance - reject
        // the lift outright past this cap rather than accumulate noise while there's no real height model.
        readonly TrackBar _sldLineMaxLiftLenM = new() { Minimum = 1, Maximum = 100, Value = 20, TickFrequency = 10, AutoSize = false };     // m
        // The complementary floor: a real house/street/walkway edge is multiple metres long once
        // lifted; shingle rows, texture fragments, and other small clutter are typically well under a
        // metre even after 2D pixel-length/merge filtering, since 2D pixel length alone doesn't know
        // real-world scale (a short pixel run can be a big, distant wall OR a small, close twig).
        // Reject anything under this regardless of ground-trusted vs vertical-derived - "too small to
        // be a structure" applies either way.
        readonly TrackBar _sldLineMinLiftLenM = new() { Minimum = 0, Maximum = 20, Value = 2, TickFrequency = 1, AutoSize = false };        // m
        // LineGraphLift's pass-2 "vertical wall" lift - how close to dead-vertical (in 2D image space)
        // an edge must be to count as a wall corner an elevated vertex can borrow height from.
        readonly TrackBar _sldLineVerticalTol = new() { Minimum = 1, Maximum = 45, Value = 25, TickFrequency = 5, AutoSize = false };       // deg
        // Sanity ceiling on a vertical-wall-lifted altitude - a "vertical" edge that isn't really a
        // building's wall corner (noise, a shadow) produces an arbitrary height through the same math,
        // including physically impossible negative altitudes; anything outside (0, this] is rejected.
        readonly TrackBar _sldLineMaxWallHeightM = new() { Minimum = 1, Maximum = 100, Value = 30, TickFrequency = 10, AutoSize = false };  // m
        // Capture-cadence spacing, independent of the cleanup/lift tunables above - these decide WHEN a
        // new LSD/lift pass is even attempted, not how it's processed. An automated orbit/path pass can
        // otherwise fire a capture every ~250ms regardless of how far the drone actually moved, flooding
        // LineCloud3D (no cross-frame dedup) with many near-duplicate detections of the SAME real edge
        // from barely-different viewpoints - each one independently lifted with its own slightly
        // different anchor/angle, which is exactly what turns one real wall edge into a fan of spikes in
        // Cloud View. Requiring real motion between captures (not just elapsed time) is a direct lever
        // on that. All three are ANDed together; 0 disables that particular requirement (always satisfied).
        readonly TrackBar _sldLineCaptureMinTimeMs = new() { Minimum = 0, Maximum = 3000, Value = 250, TickFrequency = 250, AutoSize = false };  // ms
        readonly TrackBar _sldLineCaptureMinDistCm = new() { Minimum = 0, Maximum = 500, Value = 0, TickFrequency = 25, AutoSize = false };      // cm
        readonly TrackBar _sldLineCaptureMinRotDeg = new() { Minimum = 0, Maximum = 45, Value = 0, TickFrequency = 5, AutoSize = false };        // deg
        DateTime _lastLineCaptureAcceptedUtc = DateTime.MinValue;
        // In-app Lines settings sweep (RunLinesSweep) - drives a grid of the cleanup/lift sliders
        // above through a reproducible Line Pass each, in-process, no external script/DebugBus round
        // trip required. Toggle button: click to start, click again (or grab a stick, same abort
        // contract as every other autopilot routine) to stop early.
        readonly Button _btnLinesSweep = Theme.Btn("Run settings sweep", 0, 0, 176);
        volatile bool _linesSweepRunning;
        CancellationTokenSource? _linesSweepCts;
        readonly Panel _linesHud = new() { BackColor = Theme.Bg1, Size = new Size(194, 100) };
        // 3D-lifted line graph (LineCloud3D.cs) - ground-cast over LineGraph.Build's 2D edges, accumulated
        // across the flight like _pointCloud, rendered as a wireframe layer in Cloud View.
        readonly LineCloud3D _lineCloud3D = new();

        // Flight recording / playback UI (FlightRecording.cs) - record a real manual pass once, save
        // it, and replay it exactly as many times as needed. When a recording is loaded, the Lines
        // sweep (RunLinesSweep) uses it INSTEAD OF Line Pass for every combo's flight - see
        // RunOneSweepFlightAsync.
        readonly Button _btnRecordFlight = Theme.Btn("⏺ Record flight", 0, 0, 194);
        readonly Button _btnPlayFlight = Theme.Btn("▶ Play flight", 0, 0, 194);
        readonly Button _btnSaveFlight = Theme.Btn("💾 Save recording...", 0, 0, 194);
        readonly Button _btnLoadFlight = Theme.Btn("📂 Load recording...", 0, 0, 194);
        readonly Label _lblFlightRecStatus = Theme.Lbl("No recording loaded.", 0, 0, Theme.Muted);
        readonly Panel _flightRecHud = new() { BackColor = Theme.Bg1, Size = new Size(194, 100) };

        // World-space AR floor grid (DrawWorldGrid) - a ground-plane (Z=groundZ) lattice projected onto
        // the LIVE video every frame via CameraModel.Project, recomputed from the current pose so it
        // stays "pinned" to the world as the drone moves - the same world->pixel inverse the look-vector
        // overlays already use. Doubles as a calibration sanity check: if the grid visually tracks the
        // real ground as you fly, the pose/camera math is trustworthy; if it swims or drifts, that's
        // direct visual proof something in the projection is off, independent of anything Lines does.
        readonly Button _btnWorldGrid = Theme.IconBtn("grid", 0, 0);
        bool _worldGridEnabled;
        readonly TrackBar _sldWorldGridSpacingM = new() { Minimum = 1, Maximum = 10, Value = 2, TickFrequency = 1, AutoSize = false };   // m
        // A CAP, not a fixed size - DrawWorldGrid sizes itself to the actual visible ground footprint
        // every frame; this only bounds how far a corner ray is allowed to extend when it points above
        // the horizon (shallow tilt), so the grid never walks into the same near-horizon numerical
        // instability the Lines starburst fix exists for.
        readonly TrackBar _sldWorldGridRadiusM = new() { Minimum = 5, Maximum = 100, Value = 30, TickFrequency = 5, AutoSize = false };   // m
        readonly Panel _worldGridHud = new() { BackColor = Theme.Bg1, Size = new Size(194, 100) };

        SceneManagerForm? _sceneManager;   // modeless singleton - reused across opens
        OrbitWizardForm? _orbitWizard;     // modeless singleton - reused across opens
        AutoTuneForm? _autoTuneForm;       // modeless singleton - reused across opens
        readonly ComboBox _cboSegModel = new()
        {
            Width = 160, DropDownStyle = ComboBoxStyle.DropDownList, FlatStyle = FlatStyle.Flat,
            BackColor = Theme.Bg2, ForeColor = Theme.Text, Font = new Font("Segoe UI", 9F)
        };
        bool _cloudEnabled;
        readonly PointCloudModel _pointCloud = new();
        readonly DenseSceneCloud _denseSceneCloud = new();
        // Live rough "world model" (WorldObjectRegistry.cs / WorldMapForm.cs): one primitive per detected
        // real object, fed passively from the same ProjectDetectionToCloud path the point cloud uses.
        readonly WorldObjectRegistry _worldObjects = new();
        WorldMapForm? _worldMapForm;   // modeless singleton, reused across opens
        // Segmentation detector for the cloud (version-agnostic). Loaded lazily from the model the
        // _cboSegModel picker selects among models/*seg*.onnx; _segTriedLoad stops a missing/failed
        // model from being retried every frame. _segBoundaryPts = latest mask outline for the overlay.
        YoloSegDetector? _seg;
        bool _segTriedLoad;
        string? _selectedSegModelPath;
        readonly List<string> _segModelPaths = new();
        List<PointF> _segBoundaryPts = new();
        // Interior fill OFF (0 = disabled, see SamplePixels): a dense interior grid vastly outnumbers
        // the boundary trace for any real mask, so accumulating both made every capture read as a solid
        // blob with the actual outline shape buried underneath it - "it draws the outline... yet looks
        // like a blob" was exactly this. Boundary-only gives a real, recognisable silhouette that builds
        // up cleanly across multiple viewing angles instead of one indiscriminate mass.
        const int CloudBoundaryStride = 1, CloudInteriorStride = 0;

        // --- Animal class-flicker handling (generalizes the old hardcoded "statue read as horse"
        // diagnostic - see ClassifyDetection) -------------------------------------------------------
        // On an ambiguous real object (the deer statue / "monument"), the detector flickers between
        // several animal classes frame to frame - cow, sheep, pig, cat, dog, bird, elk, etc - instead of
        // settling on one. Two independent, session-only toggles (deliberately NOT persisted via
        // _settings.Register - off again every launch, opt in per test): _chkUnifyAnimals folds every
        // Categories["Animals"] class into one shared "animal" identity so the flicker can't fragment one
        // physical object into separate per-class ghosts; _chkAnimalsOnly drops every non-animal
        // detection outright so an unrelated misdetection can't sneak into the cloud/triangulation while
        // hunting animals specifically. Independent of each other - either, both, or neither can be on.
        readonly CheckBox _chkUnifyAnimals = new() { Text = "Unify animal classes", AutoSize = true, ForeColor = Theme.Text, BackColor = Theme.Bg1, Checked = false };
        readonly CheckBox _chkAnimalsOnly = new() { Text = "Animals only", AutoSize = true, ForeColor = Theme.Text, BackColor = Theme.Bg1, Checked = false };
        // Extra, user-adjustable floor on TOP of YoloSegDetector's own fixed internal ConfThreshold
        // (0.35) - raises the bar further so flickery low-confidence guesses get dropped before they
        // ever reach triangulation/the cloud. Percent (0-95); separate from PointCloudForm's own
        // confidence slider, which filters already-accumulated CloudPoints post-hoc rather than raw
        // detections pre-hoc - both stay available, doing different jobs.
        readonly TrackBar _sldMinDetectConf = new() { Minimum = 0, Maximum = 95, Value = 35, TickFrequency = 10, AutoSize = false };
        float MinDetectConf => _sldMinDetectConf.Value / 100f;
        readonly Panel _detectHud = new() { BackColor = Theme.Bg1, Size = new Size(194, 100) };

        YoloOnnxDetector? _yolo;
        readonly object _fullFrameLock = new();
        Bitmap? _latestFullFrame;
        // Drone pose captured at the instant _latestFullFrame was cloned - see the frame-clone site in
        // VideoLoop. Read together with the frame so the cloud's ray projection is time-consistent.
        FramePose _latestFramePose;
        readonly record struct FramePose(float X, float Y, float AltM, float YawDeg, float PitchDeg,
            float RollDeg, float TiltRad, float FovDeg, DateTime When);

        // "Effectively the same pose" for the Lines skip-if-unchanged check - deliberately excludes
        // When (always different) and uses tolerances loose enough to absorb GPS/attitude jitter while
        // truly hovering, tight enough that any real movement/rotation/zoom falls through to reprocess.
        static bool PoseRoughlyEqual(FramePose a, FramePose b) =>
            MathF.Abs(a.X - b.X) < 0.05f && MathF.Abs(a.Y - b.Y) < 0.05f && MathF.Abs(a.AltM - b.AltM) < 0.05f &&
            MathF.Abs(a.YawDeg - b.YawDeg) < 0.5f && MathF.Abs(a.PitchDeg - b.PitchDeg) < 0.5f && MathF.Abs(a.RollDeg - b.RollDeg) < 0.5f &&
            MathF.Abs(a.TiltRad - b.TiltRad) < 0.01f && MathF.Abs(a.FovDeg - b.FovDeg) < 0.5f;

        List<(string Label, Rectangle Box, float Confidence)> _detections = new();
        Size _detectionSourceSize;   // pixel size _detections was computed against - for mapping onto _baseFrame's (possibly smaller) size

        // Focused capture (Space hotkey): the latest detection set + frame geometry, stashed by
        // whichever detection path just ran, so a keypress can fold ONLY the object under the crosshair
        // into the cloud - a deliberate single-object capture instead of the passive every-frame
        // firehose that scattered one object across frames. Written on the detection thread, read on
        // the UI thread in ProcessCmdKey, so it carries its own lock.
        readonly object _captureStashLock = new();
        (List<(string Label, Rectangle Box, int ClassId, float Conf)> Dets, Size FrameSize, FramePose Pose)? _captureStash;

        // Scan-target lock (Space sets it on the crosshair object, Esc clears). When set, RunSegFrame
        // folds ONLY the centred target into the cloud, force-labelled with this class, and ignores every
        // other object - the fix for one label-flickering object splitting into co-located per-class
        // ghosts (the statue's "two groups"), and the capture gate the orbit scan drives.
        // BaseZ is the target's own measured ground-contact NED Z from multi-view ray fusion (set once
        // RunSegFrame's locked branch gets a converged AddRayObservation fix) - used directly as
        // RunCarve's carve-box ground - this is the production, vision-only path (works on real
        // hardware, no simulator required). CenterZ is a coarser, SIM-ONLY alternative from an external
        // ground-truth pose (Scene Manager's "Use as target", via SimGetObjectPose - see
        // OnUseAsOrbitTarget's own comment for why this can never be a real-world capability) where the
        // actor's pivot convention (base vs. centre) isn't knowable generically, so RunCarve centres the
        // fixed carve box on it instead of treating it as the exact ground. Both null falls back to the
        // global _pointCloud.GroundZ. Carrying a per-target Z is what lets the carve box actually
        // straddle the object when its real elevation differs from the takeoff pad, instead of assuming
        // every target
        // sits on the same flat plane.
        readonly record struct ScanTarget(double X, double Y, int ClassId, string Label, double? BaseZ, double? CenterZ);
        ScanTarget? _scanTarget;

        // --- Voxel-carve capture (locked-target multi-view solidify) --------------------------------
        // Buffered while _scanTarget is locked - each locked+centred RunSegFrame call's camera pose plus
        // that frame's own decoded SegDetection (Box+Mask), capped so an indefinitely long orbit/hover
        // can't grow this without bound. VoxelCarver.Carve turns the buffer into a shell point set on
        // demand (Solidify button). Locking a target now means "capture this for Solidify" - see the
        // locked branch of RunSegFrame, which buffers INSTEAD OF billboard-filling while locked, so a
        // fresh pile of the old blobby fill can't accumulate underneath the shell during the same orbit.
        const int CarveBufferCap = 300;
        const int MinCarveFrames = 12;                 // too few viewpoints under-constrain the hull - guard, not science
        // Box size + voxel resolution, now adjustable (were fixed consts). For a small object the fixed
        // 3m box used to waste almost the whole voxel budget on empty space around it, so even a
        // pixel-perfect per-frame mask still carved out as a blocky result once rasterised into 10cm
        // cells - individual antler tines/thin legs are at or below that cell size and get lost. Shrink
        // the box to just bound the object AND shrink the voxel size and the SAME compute budget resolves
        // much finer detail. Voxel count is a CUBE of RadiusM/VoxelM (nx=ny~=2*Radius/Voxel, nz~=Height/
        // Voxel), tested against every buffered frame, so pushing VoxelM down or Radius/Height up gets
        // expensive fast - see the tooltip on _sldCarveVoxel for the actual math.
        readonly TrackBar _sldCarveRadius = new() { Minimum = 50, Maximum = 500, Value = 300, TickFrequency = 50, AutoSize = false };   // cm
        readonly TrackBar _sldCarveHeight = new() { Minimum = 50, Maximum = 500, Value = 300, TickFrequency = 50, AutoSize = false };   // cm
        readonly TrackBar _sldCarveVoxel = new() { Minimum = 2, Maximum = 30, Value = 10, TickFrequency = 2, AutoSize = false };        // cm
        double CarveRadiusM => _sldCarveRadius.Value / 100.0;
        double CarveHeightM => _sldCarveHeight.Value / 100.0;
        double CarveVoxelM => _sldCarveVoxel.Value / 100.0;
        readonly Panel _carveHud = new() { BackColor = Theme.Bg1, Size = new Size(194, 100) };
        readonly object _carveBufferLock = new();
        readonly List<VoxelCarver.CarveFrame> _carveBuffer = new();
        // Live incremental re-carve while an orbit is actively locked onto a target - re-runs the same
        // carve the Solidify button does, so Cloud View's shape visibly firms up DURING the pass as new
        // segments arrive instead of only after one manual click at the end. Shares _solidifying with the
        // button so the two can't run concurrently. See MaybeLiveCarve.
        //
        // Each cycle is a FULL recompute over every buffered frame so far, not an incremental add - space
        // carving isn't additive like a LiDAR sweep, it's "which voxels survive against every view we
        // have"; RunCarve replaces the previous injection (RemoveLabel) rather than piling a new shell on
        // top of the old one, on purpose - keeping both around was the bug that made an old wrong guess
        // sit right next to the correct shape. That means the shell SHOULD look different between cycles
        // early on (few, noisy views) and settle down as more accumulate. Gating purely on elapsed time
        // re-ran the carve on a barely-changed buffer, which read as "randomly reshuffling" instead of
        // "refining" - LiveCarveMinNewFrames requires a real amount of new evidence (not just time) between
        // cycles so each update is an actual step forward.
        const double LiveCarveIntervalSec = 2.5;
        const int LiveCarveMinNewFrames = 15;
        DateTime _lastLiveCarve = DateTime.MinValue;
        int _lastLiveCarveFrameCount;
        readonly Button _btnSolidify = Theme.IconBtn("cube", 0, 0);
        volatile bool _solidifying;

        volatile bool _shuttingDown;            // set first in Disposed so late redraws bail before touching disposed frames
        volatile bool _showLookOverlays;        // L toggles the red-ahead reticle + green boresight laser
        const float GroundReticleDistM = 10f;   // how far ahead of the nose the red ground reticle sits
        // Distance-readout units, cycled by U. All resolve to ~1 cm, finer than the old 0.1 m.
        enum DistUnit { MetersCm, Centimetres, Inches, FeetInches }
        volatile DistUnit _distUnit = DistUnit.MetersCm;

        static string DistUnitName(DistUnit u) => u switch
        {
            DistUnit.Centimetres => "centimetres",
            DistUnit.Inches => "inches",
            DistUnit.FeetInches => "feet + inches",
            _ => "metres + cm",
        };

        // Formats a metre distance for the on-screen readouts in the unit the U key last selected.
        string FmtDist(double meters)
        {
            switch (_distUnit)
            {
                case DistUnit.Centimetres:
                    return $"{meters * 100:F0} cm";
                case DistUnit.Inches:
                    return $"{meters * 39.3701:F0} in";
                case DistUnit.FeetInches:
                {
                    double inch = meters * 39.3701;
                    int ft = (int)(inch / 12);
                    return $"{ft} ft {inch - ft * 12:F0} in";
                }
                default:   // MetersCm - e.g. "3 m 5 cm"
                {
                    int m = (int)meters;
                    int cm = (int)Math.Round((meters - m) * 100);
                    if (cm == 100) { m++; cm = 0; }
                    return $"{m} m {cm} cm";
                }
            }
        }
        // Plain-text status line so "no boxes visible" is distinguishable from "model isn't
        // running/loading/erroring" vs "running but seeing nothing above threshold" - all four look
        // identical on screen otherwise.
        readonly Label _detectLog = Theme.Lbl("YOLO: off", 0, 0, Theme.Muted);
        readonly Label _telemetry = Theme.Lbl("no telemetry yet", 0, 0);
        // Lights up whenever the altitude-hold PID (idle-hold, Orbit Scan, Line Pass, or Auto-Tune - see
        // AltitudeHoldThrottle, the one choke point all of them call through) is actively pushing a
        // real correction - green while it's adding climb, orange while it's adding descent, dim grey
        // the rest of the time. Colour is set from TelemetryLoop's existing 200ms refresh, not every
        // ControlLoop tick, so this doesn't add UI-thread pressure at 5ms/200Hz.
        readonly Panel _altCorrectionLight = new() { Size = new Size(14, 14), BackColor = Color.DimGray, BorderStyle = BorderStyle.FixedSingle };
        float _lastAltCorrection;       // most recent AltitudeHoldThrottle output, signed (+ = climb correction)
        double _lastAltCorrectionSec;   // _controlSw timestamp of that reading, so a stale value fades back to grey
        // Same convention, one per remaining axis - see HorizontalHoldStick/YawHoldRate's own doc
        // comments for what feeds _lastHorizCorrection/_lastYawCorrection.
        readonly Panel _horizCorrectionLight = new() { Size = new Size(14, 14), BackColor = Color.DimGray, BorderStyle = BorderStyle.FixedSingle };
        readonly Panel _yawCorrectionLight = new() { Size = new Size(14, 14), BackColor = Color.DimGray, BorderStyle = BorderStyle.FixedSingle };

        // Stacked to the right of the telemetry block rather than inside its top-right corner - the
        // block's width varies a lot (theme font/size, GPS digit count, longer state text, etc.), so
        // a fixed offset from its Left edge used to land the lights on top of the text itself once the
        // font was big enough. Right/Top track the label's real AutoSize bounds instead, so this can't
        // overlap any of its lines regardless of content or font.
        void RepositionCorrectionLights()
        {
            _altCorrectionLight.Location = new Point(_telemetry.Right + 8, _telemetry.Top + 2);
            _horizCorrectionLight.Location = new Point(_telemetry.Right + 8, _telemetry.Top + 20);
            _yawCorrectionLight.Location = new Point(_telemetry.Right + 8, _telemetry.Top + 38);
        }

        readonly Button _btnToggleControls = Theme.Btn("▲ Hide Controls", 0, 0, 130);

        // Top-down mini-map overlay (DrawMiniMap) - north-up, current position + heading arrow + a
        // faint recent-flight trail, drawn in the video's top-right corner (top-left is _telemetry,
        // bottom corners are the joysticks - this is the one open corner). Trail is a dedicated buffer
        // rather than reusing TriangulationStore's private _dronePath - kept simple/independent so this
        // overlay never depends on the (separate, older) triangulation subsystem being in any particular
        // state.
        readonly CheckBox _chkShowMiniMap = new() { Text = "Show mini-map", AutoSize = true, ForeColor = Theme.Text, BackColor = Theme.Bg1, Checked = true };
        readonly List<(float X, float Y)> _miniMapTrail = new();
        const int MiniMapTrailCap = 3000;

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

        // Collapsible sidebar sections (2026-07-30) - "CONNECTION"/"CAMERA"/"LINE GRAPH"/etc, each a
        // clickable header + the controls under it. Built once in the constructor (see SideSection/
        // SideItem below), re-laid-out by RelayoutSidebar whenever a header is clicked. A section
        // starts expanded so first-run behaviour is unchanged from before this existed.
        sealed class SidebarSection
        {
            public Button Header = null!;
            public string Title = "";
            public readonly List<(Control C, int H)> Items = new();
            public bool Expanded = true;
        }
        readonly List<SidebarSection> _sidebarSections = new();
        const int SidebarX = 9;

        // Recomputes every section header's and (if expanded) every item's Y position from scratch,
        // top to bottom - the whole sidebar is a single running cursor, same convention the original
        // fixed-layout version used, just re-run on demand instead of once. Collapsed sections just
        // skip their items (hidden, no space reserved) rather than shrinking them to zero height -
        // simpler than trying to animate/preserve a collapsed item's slot.
        void RelayoutSidebar()
        {
            int y = 10;
            _status.Location = new Point(SidebarX, y);
            y += 18 + 4;
            _dotConnected.Location = new Point(SidebarX, y);
            _dotArmed.Location = new Point(SidebarX + 100, y);
            y += 18 + 4;
            _dotSticks.Location = new Point(SidebarX, y);
            _dotGamepad.Location = new Point(SidebarX + 100, y);
            y += 18 + 10;
            foreach (var sec in _sidebarSections)
            {
                sec.Header.SetBounds(SidebarX, y, 194, 22);
                y += 22;
                foreach (var (c, h) in sec.Items)
                {
                    if (!sec.Expanded) { c.Visible = false; continue; }
                    c.SetBounds(SidebarX, y, c is Panel p ? p.Width : 194, h);
                    c.Visible = true;
                    y += h + 6;
                }
                y += 10;
            }
            _sideBar.Content.Height = y + 12;
            _sideBar.ContentChanged();
        }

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
        // Deliberately independent of _sldTiltAggression (acceleration-only, see its comment) and
        // defaulted to 100% = today's exact fixed behaviour, so adding this changes nothing until it's
        // moved. Deceleration was previously ALWAYS pinned to the responsive rate on purpose (slowing
        // it down was tried once and rejected for turning a stick release into "a long drift"), but a
        // multi-cycle overshoot/ringing on release (springs past level, oscillates, sometimes even
        // pulls the heading off) is a different, more clearly broken symptom than a slow drift - this
        // gives a live dial to find a middle ground instead of guessing a fixed constant again.
        readonly TrackBar _sldDecelAggression = new() { Minimum = 0, Maximum = 100, Value = 100, TickFrequency = 25, AutoSize = false };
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
        readonly TrackBar _sldOrbitRadius = new() { Minimum = 3, Maximum = 40, Value = 8, TickFrequency = 5, AutoSize = false };   // metres
        readonly TrackBar _sldOrbitHeight = new() { Minimum = 2, Maximum = 50, Value = 6, TickFrequency = 5, AutoSize = false };   // metres
        readonly TrackBar _sldOrbitSpeed = new() { Minimum = 5, Maximum = 80, Value = 25, TickFrequency = 5, AutoSize = false };   // tenths of m/s
        readonly TrackBar _sldLineDistance = new() { Minimum = 2, Maximum = 200, Value = 20, TickFrequency = 20, AutoSize = false };   // metres
        readonly TrackBar _sldLineHeading = new() { Minimum = 0, Maximum = 359, Value = 0, TickFrequency = 45, AutoSize = false };     // degrees
        readonly TrackBar _sldLineSpeed = new() { Minimum = 5, Maximum = 80, Value = 25, TickFrequency = 5, AutoSize = false };        // tenths of m/s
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
        // AirSim exe path/Launch-Kill + Host/Port/Connect - moved off the main video panel into the
        // sidebar (as its own CONNECTION section, above CAMERA) so only the status readout stays put.
        readonly Panel _connectionPanel = new() { BackColor = Theme.Bg1, Visible = false };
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
            // Auto-name every Control-typed field from its own C# field name (e.g. _btnLines gets
            // Name="_btnLines") - this file is hand-built, not Designer-generated, so none of these
            // ever got a .Name the way a Designer.cs's InitializeComponent normally assigns one.
            // DebugBus's generic ui.get/ui.set/ui.click (see DebugBus.cs's FindControl) look controls
            // up BY Name - confirmed via a live probe (2026-07-30, ui.get on _btnLines/_video both
            // returned "control not found" despite both existing) that every AirSimPanel control was
            // therefore unreachable through the generic UI-automation path this whole session, even
            // though the named DebugBus commands (airsim.camerainfo, lines.metrics, etc, which call
            // methods directly and never go through a control-name lookup) worked fine throughout.
            // Reflection, once, here: field initializers have already run by the time a constructor
            // body starts, so every readonly Control field is already non-null and ready to name.
            foreach (var f in GetType().GetFields(System.Reflection.BindingFlags.Instance | System.Reflection.BindingFlags.NonPublic | System.Reflection.BindingFlags.Public))
            {
                if (!typeof(Control).IsAssignableFrom(f.FieldType)) continue;
                if (f.GetValue(this) is Control c && string.IsNullOrEmpty(c.Name)) c.Name = f.Name;
            }

            Dock = DockStyle.Fill;
            BackColor = Theme.Bg1;

            // AirSim exe path/Launch-Kill and Host/Port/Connect moved into the sidebar's CONNECTION
            // section (built further down, alongside the other Sec*-based settings groups). The
            // status readout moved into the sidebar too, fixed just above CONNECTION (see the Side*
            // calls further down) - it used to float in the flight-controls row below, but that row
            // wraps/reflows as the window is resized, which bounced the labels around; the sidebar has
            // a fixed width so they can't move.
            _tip.SetToolTip(_host, "AirSim RPC host - 127.0.0.1 since AirSimNH runs on this PC.");
            _tip.SetToolTip(_port, "AirSim RPC port - 41451 is the default (settings.json didn't override it).");
            _tip.SetToolTip(_dotGamepad, "Lights up when an XInput controller (Xbox/compatible) is detected - left stick drives yaw/climb, right stick drives roll/pitch, same mapping as the on-screen sticks. Still gated by Arm + Sticks like everything else. Only one input source drives the sticks at a time: connecting takes over from on-screen, grabbing an on-screen stick hands it back, moving the gamepad's own sticks claims it again - whichever is inactive is hidden.");

            // Plain wrapping row, no collapsible header - these are core flight controls, always on screen.
            var toolbar = new FlowLayoutPanel
            {
                Dock = DockStyle.Top, AutoSize = true, AutoSizeMode = AutoSizeMode.GrowAndShrink,
                WrapContents = true, FlowDirection = FlowDirection.LeftToRight,
                BackColor = Theme.Bg1, Padding = new Padding(8, 6, 8, 6)
            };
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
            _tip.SetToolTip(_btnApiControl, "Enable API Control - enableApiControl(true), required before armDisarm/MoveByStick will do anything.");
            _tip.SetToolTip(_btnArm, "Arm - armDisarm, AirSim has no stick arm-gesture like the real drone, this is the only arm lever.");
            _tip.SetToolTip(_btnTakeoff, "Takeoff - takeoff RPC, climbs to a default hover altitude and waits for it to finish.");
            _tip.SetToolTip(_btnLand, "Land - land RPC.");
            _tip.SetToolTip(_btnHover, "Hover - hover RPC, cancels whatever's in progress and holds position.");
            _tip.SetToolTip(_btnSticksLive, "Sticks: OFF - gates the ~33Hz moveByRollPitchYawrateThrottle loop, same safety-gate idea as Form1's \"Enable flight commands\".");
            _tip.SetToolTip(_btnDetect, "Runs YOLOv5s locally (models/yolov5s.onnx) against each captured frame and draws bounding boxes - same model family the real drone runs on its NPU, run directly here instead. First click loads the model (a moment's pause).");
            _tip.SetToolTip(_btnMap, "Opens the top-down triangulation map: YOLO detection bearing lines plus manual survey points, both fused from multiple viewing angles.");
            _tip.SetToolTip(_btn3D, "Opens a rotatable 3D view of the manual survey points (drag to orbit, scroll to zoom) - good for checking the actual shape of a curve you walked (e.g. a rounded corner) rather than just its averaged fix.");
            _tip.SetToolTip(_btnMarkPoint, "Records a survey point. Forward camera: records a bearing line - mark the same name from 2+ angles to fix a point you can't fly to (e.g. a roof corner). Bottom camera (the Cam: Forward/Bottom button on the video's camera HUD): one shot already fixes the exact ground point below the drone. Either way, wait for the video crosshair's ring to go green (drone level, camera at the right reference tilt) before triggering.");
            _tip.SetToolTip(_btnWaypoints, "Opens the waypoint list - reorder or remove points you've marked, or re-fly to one. Add a point by right-clicking outside the sticks while the bottom camera is selected; the drone creeps toward it until the magenta ring settles inside the crosshair.");
            toolbar.Controls.AddRange(new Control[] { _btnApiControl, _btnArm, _btnTakeoff, _btnLand, _btnHover, _btnSticksLive, _btnDetect, _btnMap, _btn3D, _btnMarkPoint, _btnWaypoints, _lblSurvey });

            // Second toolbar row - plain wrapping row like the flight-controls row above, no
            // collapsible header: these mapping/scene tools stay visible at all times as square
            // icon-only buttons instead of being hidden behind a "Mapping & Scene Tools" bar.
            var toolbar2 = new FlowLayoutPanel
            {
                Dock = DockStyle.Top, AutoSize = true, AutoSizeMode = AutoSizeMode.GrowAndShrink,
                WrapContents = true, FlowDirection = FlowDirection.LeftToRight,
                BackColor = Theme.Bg1, Padding = new Padding(8, 6, 8, 6)
            };
            var toolsBody = toolbar2;
            var lblSegModel = Theme.Lbl("Seg model", 0, 0);
            _tip.SetToolTip(_btnCloud, "Cloud: OFF - toggles vision point-cloud generation. Segments each frame (a *-seg.onnx model from models/), projects the mask outlines through the camera onto the ground, and accumulates a growing semantic 3D cloud. Falls back to box-edge sampling if no seg model is present.");
            _tip.SetToolTip(_btnCloudView, "Cloud View - opens the orbitable point-cloud viewer (drag=rotate, right-drag=pan, wheel=zoom). Colour by class or confidence, filter by class, prune weak points, export PLY/KML.");
            _tip.SetToolTip(_cboSegModel, "Which YOLO-segmentation model feeds the cloud. Any *-seg.onnx in the models/ folder is listed here - drop in v5/v8/v11/v12 exports and switch between them live to compare.");
            DiscoverSegModels();
            _cboSegModel.SelectedIndexChanged += (s, e) =>
            {
                int i = _cboSegModel.SelectedIndex;
                _selectedSegModelPath = i >= 0 && i < _segModelPaths.Count ? _segModelPaths[i] : null;
                _seg?.Dispose(); _seg = null; _segTriedLoad = false;   // reload the newly-picked model on next frame
            };
            _tip.SetToolTip(_btnScene, "Scene - opens the AirSim Scene Manager: list the running level's actors, destroy the deer/cars/people that wander into your captures, or spawn a controlled set. Needs AirSim running.");
            _btnScene.Click += (s, e) =>
            {
                if (_sceneManager == null || _sceneManager.IsDisposed)
                    _sceneManager = new SceneManagerForm(_client, () => (_droneX, _droneY, -_droneAltM), OnUseAsOrbitTarget);
                _sceneManager.Show();
                _sceneManager.BringToFront();
            };
            _tip.SetToolTip(_btnScan, "Orbit Scan - automated single-object scan. Lock a target first (aim + Space, or fly over it with the bottom camera), then this ascends, backs off to a set radius, and flies one slow circle facing the object while the cloud captures ONLY it from every angle. Needs Armed + Sticks: ON + some altitude. Grab a stick to abort. Click again to stop.");
            _btnScan.Click += (s, e) => StartOrbitScan();
            _tip.SetToolTip(_btnSaveLoc, "Save Loc - saves the drone's current position + heading to disk, so you can jump back to this exact spot now or in a future session (Go Loc).");
            _btnSaveLoc.Click += (s, e) => SaveCurrentLocation();
            _tip.SetToolTip(_btnGoLoc, "Go Loc - teleports the drone to the saved location (position + heading). Instant jump, not a flight. Persists across sessions.");
            _btnGoLoc.Click += (s, e) => GoToSavedLocation();
            _tip.SetToolTip(_btnSolidify, "Solidify - runs Shape-from-Silhouette voxel carving over every frame captured while a target was locked (Space), replacing the flat 'billboard' guess with a real carved 3D shell. Lock (Space), orbit the object (Orbit Scan works well), then click this.");
            _btnSolidify.Click += (s, e) => Solidify();
            _tip.SetToolTip(_btnOrbitWizard, "Auto Scan - opens the Orbit Scan wizard: pick a target (from Scene Manager's 'Use as target', or your current Space lock), set radius/altitude/speed/zoom, hit Go - it locks, orbits, solidifies, and exports on its own.");
            _btnOrbitWizard.Click += (s, e) => { var w = EnsureOrbitWizard(); w.Show(); w.BringToFront(); };
            _tip.SetToolTip(_btnWorldMap, "World Map - opens the live World Model view: a rough 3D map that drops a simple primitive (box/tree/capsule) for each object detected while flying, built passively as you go. Turn Detect or Cloud on and just fly - no locking or orbiting needed.");
            _btnWorldMap.Click += (s, e) => { var w = EnsureWorldMapForm(); w.Show(); w.BringToFront(); };
            _tip.SetToolTip(_btnLinePass, "Line Pass - flies a reproducible straight-line test pass: teleports to the Save Loc spot first, then flies the set Distance/Heading/Line speed, holding whatever camera tilt is currently set. Same result every run, for comparing changes fairly. Grab a stick to abort.");
            _btnLinePass.Click += (s, e) => StartLinePass();
            _tip.SetToolTip(_btnAutoTune, "Auto-Tune - opens Auto-Tune: measures altitude-hold and tilt-response gains from a real controlled flight test instead of hand-guessing them. Single-pass characterization - reviews results before applying, never auto-applies.");
            _btnAutoTune.Click += (s, e) => { var w = EnsureAutoTuneForm(); w.Show(); w.BringToFront(); };
            _tip.SetToolTip(_btnLines, "Lines: OFF - experimental. Runs OpenCV's classical line-segment detector (LSD) against the live frame and overlays straight edges (rooflines, wall corners) - the first step toward Tier-2 building wireframes. Independent of Detect/Cloud.");
            _btnLines.Click += (s, e) =>
            {
                _linesEnabled = !_linesEnabled;
                _tip.SetToolTip(_btnLines, _linesEnabled
                    ? "Lines: ON - LSD running against the live frame. Click to stop."
                    : "Lines: OFF - experimental. Runs OpenCV's classical line-segment detector (LSD) against the live frame and overlays straight edges (rooflines, wall corners) - the first step toward Tier-2 building wireframes. Independent of Detect/Cloud.");
                SetActive(_btnLines, _linesEnabled);
                // Force a real pass on the next tick regardless of the skip-if-unchanged check - without
                // this, re-enabling with an unchanged pose would show a stale "idle" status over the
                // now-empty graph instead of actually reprocessing.
                _lastLineProcessedPose = null;
                _lastLineSliderSnapshot = null;
                if (!_linesEnabled) { _lineGraph = new(); RecomposeVideo(); }
            };
            _tip.SetToolTip(_btnWorldGrid, "World Grid: OFF - draws a ground-plane grid onto the live video, projected fresh every frame from the current pose so it stays pinned to the world as you fly. Also a calibration check: if the grid tracks the real ground, the pose/camera math is trustworthy - if it drifts, something's off.");
            _btnWorldGrid.Click += (s, e) =>
            {
                _worldGridEnabled = !_worldGridEnabled;
                _tip.SetToolTip(_btnWorldGrid, _worldGridEnabled
                    ? "World Grid: ON - ground-plane grid tracking the live pose. Click to stop."
                    : "World Grid: OFF - draws a ground-plane grid onto the live video, projected fresh every frame from the current pose so it stays pinned to the world as you fly. Also a calibration check: if the grid tracks the real ground, the pose/camera math is trustworthy - if it drifts, something's off.");
                SetActive(_btnWorldGrid, _worldGridEnabled);
                RecomposeVideo();
            };
            toolsBody.Controls.AddRange(new Control[] { _btnCloud, _btnCloudView, lblSegModel, _cboSegModel, _btnScene, _btnScan, _btnSaveLoc, _btnGoLoc, _btnSolidify, _btnOrbitWizard, _btnWorldMap, _btnLinePass, _btnAutoTune, _btnLines, _btnWorldGrid });
            _btnDetect.Click += (s, e) =>
            {
                _detectEnabled = !_detectEnabled;
                _btnDetect.Caption = _detectEnabled ? "Detect: ON" : "Detect: OFF";
                SetActive(_btnDetect, _detectEnabled);
                _detectLog.Text = _detectEnabled ? "YOLO: starting..." : "YOLO: off";
                if (!_detectEnabled) { _detections = new(); RecomposeVideo(); }
            };
            _btnMap.Click += (s, e) => ShowWorkspace(0);
            _btn3D.Click += (s, e) => ShowWorkspace(1);
            _btnCloud.Click += (s, e) =>
            {
                _cloudEnabled = !_cloudEnabled;
                _tip.SetToolTip(_btnCloud, _cloudEnabled
                    ? "Cloud: ON - segmenting frames into the point cloud. Click to stop."
                    : "Cloud: OFF - toggles vision point-cloud generation. Segments each frame (a *-seg.onnx model from models/), projects the mask outlines through the camera onto the ground, and accumulates a growing semantic 3D cloud. Falls back to box-edge sampling if no seg model is present.");
                SetActive(_btnCloud, _cloudEnabled);
                if (_cloudEnabled)
                    _detectLog.Text = _selectedSegModelPath != null
                        ? $"Cloud: on - segmenting with {Path.GetFileName(_selectedSegModelPath)}"
                        : "Cloud: no *-seg.onnx in models/ - falling back to box edges (turn Detect ON too).";
                else
                {
                    _segBoundaryPts = new();
                    if (!_detectEnabled) _detections = new();
                    RecomposeVideo();
                }
            };
            _btnCloudView.Click += (s, e) => ShowWorkspace(2);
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
            _btnWaypoints.Click += (s, e) => ShowWorkspace(3);

            // Video fills the whole remaining area; joysticks/HUD float on top of it at fixed
            // margins from the corners, repositioned on every resize rather than relying on Anchor
            // math against a size guessed at construction time.
            var videoArea = new Panel { Dock = DockStyle.Fill, BackColor = Color.Black };

            _telemetry.AutoSize = true;
            _telemetry.BackColor = Theme.Bg1;
            _telemetry.Padding = new Padding(8);

            _detectLog.BackColor = Theme.Bg1;
            _detectLog.Padding = new Padding(0, 3, 6, 0);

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
                if (_stickLeft.HitTest(e.Location)) { _gamepadActive = false; _video.Capture = true; _leftDragSens = sens; _stickLeft.MouseDown(e.Location); RecomposeVideo(); }
                else if (_stickRight.HitTest(e.Location)) { _gamepadActive = false; _video.Capture = true; _rightDragSens = sens; _stickRight.MouseDown(e.Location); RecomposeVideo(); }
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
                _gamepadActive = false;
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

            // Lets the video area be made bigger/smaller on demand: collapsing the toolbar row frees
            // its height to the Dock=Fill video below (WinForms excludes hidden Docked controls from
            // layout automatically), and this button itself lives on videoArea so it stays visible
            // either way - the flight sticks are already on the video, not in the bar, so hiding it
            // doesn't take away any in-flight control.
            _tip.SetToolTip(_btnToggleControls, "Collapse the top bar to make the video area bigger, or show it again.");
            _btnToggleControls.Click += (s, e) =>
            {
                bool showing = !toolbar.Visible;
                toolbar.Visible = showing;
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

            // Connection: AirSim exe path/Launch-Kill, then Host/Port/Connect - previously two bars
            // above the video; now one sidebar section instead so the video/toolbars can shift up.
            SecBegin();
            var lblAirSimPath = SecRow("AirSim exe path", _airSimPath);
            SecControl(_btnLaunchAirSim, 26);
            SecControl(_airSimStatus, 18);
            var lblHost = SecRow("Host", _host);
            var lblPort = SecRow("Port", _port);
            SecControl(_btnConnect, 26);
            SecEnd(_connectionPanel);
            _tip.SetToolTip(_airSimPath, "Path to AirSimNH.exe (or any AirSim binary) - only used by Launch/Kill below, unrelated to the Connect fields.");
            _tip.SetToolTip(_btnLaunchAirSim, "Starts AirSimNH.exe windowed (moved off-screen automatically once it appears, so it won't clutter your desktop) with shadows/post-process/effects/view-distance/AA/foliage quality turned down. Click again once running to kill it.");
            _connectionPanel.Controls.AddRange(new Control[] { lblAirSimPath, _airSimPath, _btnLaunchAirSim, _airSimStatus, lblHost, _host, lblPort, _port, _btnConnect });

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

            // Animal class-flicker handling - see the fields' own doc comment for why these exist.
            SecBegin();
            SecControl(_chkUnifyAnimals, 22);
            SecControl(_chkAnimalsOnly, 22);
            var lblMinDetectConf = SecRow("Min detect confidence", _sldMinDetectConf);
            BindValueLabel(lblMinDetectConf, _sldMinDetectConf, "Min detect confidence", "%");
            SecEnd(_detectHud);
            _detectHud.Controls.AddRange(new Control[] { _chkUnifyAnimals, _chkAnimalsOnly, lblMinDetectConf, _sldMinDetectConf });
            _tip.SetToolTip(_chkUnifyAnimals, "Folds every detected animal class (deer/cow/sheep/pig/cat/dog/bird/elk/...) into one shared identity, so a flickering guess on the same real object doesn't fragment it into separate per-class ghosts in the cloud. Session-only, resets off on restart.");
            _tip.SetToolTip(_chkAnimalsOnly, "Drops every non-animal detection outright, so hunting a specific animal isn't polluted by unrelated misdetections. Session-only, resets off on restart.");
            _tip.SetToolTip(_sldMinDetectConf, "Extra floor on top of the detector's own built-in minimum (35%) - raise it to reject lower-confidence, flickery guesses. Separate from Cloud View's own confidence slider, which filters already-accumulated points rather than raw detections.");

            // Solidify/carve box size + resolution - see the fields' own doc comment above for why
            // shrinking BOTH the box and the voxel size together gets finer detail for a small object
            // within the same compute budget.
            SecBegin();
            var lblCarveRadius = SecRow("Carve box radius", _sldCarveRadius);
            var lblCarveHeight = SecRow("Carve box height", _sldCarveHeight);
            var lblCarveVoxel = SecRow("Carve resolution", _sldCarveVoxel);
            BindValueLabel(lblCarveRadius, _sldCarveRadius, "Carve box radius", " cm");
            BindValueLabel(lblCarveHeight, _sldCarveHeight, "Carve box height", " cm");
            BindValueLabel(lblCarveVoxel, _sldCarveVoxel, "Carve resolution", " cm");
            SecEnd(_carveHud);
            _carveHud.Controls.AddRange(new Control[] { lblCarveRadius, _sldCarveRadius, lblCarveHeight, _sldCarveHeight, lblCarveVoxel, _sldCarveVoxel });
            _tip.SetToolTip(_sldCarveRadius, "Half-width of the box Solidify carves, centred on the locked target. Shrink this to roughly the object's real size (e.g. ~75cm for a ~1.2m/4ft statue) instead of the default 3m, which wastes most of the voxel budget on empty space around a small object.");
            _tip.SetToolTip(_sldCarveHeight, "Total height of the carve box. Shrink toward the object's real height for the same reason as the radius.");
            _tip.SetToolTip(_sldCarveVoxel, "Voxel cell size - the actual resolution limit on carved detail (a leg/antler thinner than this gets lost or blobs together), independent of how precise the per-frame mask outline is. Smaller = finer but MUCH slower: voxel count scales as (2*radius/this)^2 * (height/this), tested against every buffered frame, so going from 10cm to 5cm is roughly an 8x cost increase. Shrink the box above first, then this.");

            // Line-graph cleanup tunables (LineGraph.cs) - live, take effect on the Lines overlay's
            // next ~4Hz pass. See that class's own doc comment for the full reasoning behind each one.
            SecBegin();
            var lblLineMergeRadius = SecRow("Endpoint merge radius", _sldLineMergeRadius);
            var lblLineMinLength = SecRow("Min edge length", _sldLineMinLength);
            var lblLineCollinearTol = SecRow("Collinear tolerance", _sldLineCollinearTol);
            var lblLineParallelAngleTol = SecRow("Parallel angle tolerance", _sldLineParallelAngleTol);
            var lblLineParallelOffsetTol = SecRow("Parallel offset tolerance", _sldLineParallelOffsetTol);
            var lblLineParallelMaxGap = SecRow("Parallel max gap", _sldLineParallelMaxGap);
            var lblLineMaxLiftLen = SecRow("Max 3D lift length", _sldLineMaxLiftLenM);
            var lblLineMinLiftLen = SecRow("Min 3D lift length", _sldLineMinLiftLenM);
            var lblLineVerticalTol = SecRow("Vertical wall tolerance", _sldLineVerticalTol);
            var lblLineMaxWallHeight = SecRow("Max wall height", _sldLineMaxWallHeightM);
            var lblLineCaptureMinTime = SecRow("Min time between captures", _sldLineCaptureMinTimeMs);
            var lblLineCaptureMinDist = SecRow("Min distance between captures", _sldLineCaptureMinDistCm);
            var lblLineCaptureMinRot = SecRow("Min rotation between captures", _sldLineCaptureMinRotDeg);
            BindValueLabel(lblLineMergeRadius, _sldLineMergeRadius, "Endpoint merge radius", " px");
            BindValueLabel(lblLineMinLength, _sldLineMinLength, "Min edge length", " px");
            BindValueLabel(lblLineCollinearTol, _sldLineCollinearTol, "Collinear tolerance", "°");
            BindValueLabel(lblLineParallelAngleTol, _sldLineParallelAngleTol, "Parallel angle tolerance", "°");
            BindValueLabel(lblLineParallelOffsetTol, _sldLineParallelOffsetTol, "Parallel offset tolerance", " px");
            BindValueLabel(lblLineParallelMaxGap, _sldLineParallelMaxGap, "Parallel max gap", " px");
            BindValueLabel(lblLineMaxLiftLen, _sldLineMaxLiftLenM, "Max 3D lift length", " m");
            BindValueLabel(lblLineMinLiftLen, _sldLineMinLiftLenM, "Min 3D lift length", " m");
            BindValueLabel(lblLineVerticalTol, _sldLineVerticalTol, "Vertical wall tolerance", "°");
            BindValueLabel(lblLineMaxWallHeight, _sldLineMaxWallHeightM, "Max wall height", " m");
            BindValueLabel(lblLineCaptureMinTime, _sldLineCaptureMinTimeMs, "Min time between captures", " ms");
            BindValueLabel(lblLineCaptureMinDist, _sldLineCaptureMinDistCm, "Min distance between captures", " cm");
            BindValueLabel(lblLineCaptureMinRot, _sldLineCaptureMinRotDeg, "Min rotation between captures", "°");
            SecControl(_btnLinesSweep, 26);
            SecEnd(_linesHud);
            _linesHud.Controls.AddRange(new Control[]
            {
                lblLineMergeRadius, _sldLineMergeRadius, lblLineMinLength, _sldLineMinLength,
                lblLineCollinearTol, _sldLineCollinearTol, lblLineParallelAngleTol, _sldLineParallelAngleTol,
                lblLineParallelOffsetTol, _sldLineParallelOffsetTol, lblLineParallelMaxGap, _sldLineParallelMaxGap,
                lblLineMaxLiftLen, _sldLineMaxLiftLenM, lblLineMinLiftLen, _sldLineMinLiftLenM,
                lblLineVerticalTol, _sldLineVerticalTol, lblLineMaxWallHeight, _sldLineMaxWallHeightM,
                lblLineCaptureMinTime, _sldLineCaptureMinTimeMs, lblLineCaptureMinDist, _sldLineCaptureMinDistCm,
                lblLineCaptureMinRot, _sldLineCaptureMinRotDeg, _btnLinesSweep
            });
            _tip.SetToolTip(_sldLineMergeRadius, "How close two LSD segment endpoints need to be (in pixels) to count as the same real point. Too small and nothing joins up into a graph; too large and distinct nearby corners collapse into one.");
            _tip.SetToolTip(_sldLineMinLength, "Edges shorter than this (after endpoint merging) are dropped as noise - grass/texture fragments, not structural edges.");
            _tip.SetToolTip(_sldLineCollinearTol, "A straight run LSD broke into several short pieces gets fused back into one edge when the joint between them is within this many degrees of dead straight. A real corner (e.g. 90°) is always left alone regardless of this setting.");
            _tip.SetToolTip(_sldLineParallelAngleTol, "How close two edges' orientation needs to be (in degrees) to be considered 'the same line' for the parallel-merge pass - catches roof-shingle texture rows and double-stroke duplicates.");
            _tip.SetToolTip(_sldLineParallelOffsetTol, "How close two same-orientation edges' perpendicular distance apart needs to be (in pixels) to merge - the 'how wide a band of parallel lines counts as one' knob.");
            _tip.SetToolTip(_sldLineParallelMaxGap, "Guards against bridging unrelated edges that coincidentally share a slope/intercept (e.g. two different rooflines) - even a perfect angle+offset match won't merge unless the two edges are within this many pixels of each other ALONG the line. Raise this if genuinely-connected texture (like a long shingled roof) is still showing as separate pieces; lower it if distant unrelated edges are bridging into long fake lines.");
            _tip.SetToolTip(_sldLineMaxWallHeightM, "Sanity ceiling on a vertical-wall-lifted altitude - a 'vertical' edge that isn't really a building's wall corner (noise, a shadow) can produce an arbitrary height through the same math, including physically impossible negative altitudes. Anything outside (0, this] is rejected outright rather than accumulated as a stray floating/underground line. Raise it if real tall structures are getting rejected; lower it if implausible spikes are still getting through.");
            _tip.SetToolTip(_sldLineMaxLiftLenM, "Cloud View's 3D lift rejects a GROUND-level edge outright if ground-casting its two endpoints puts them further apart than this, in metres. Ground-casting elevated edges (rooflines, anything above the horizon) is numerically unstable - a tiny angle difference swings the ground hit by tens of metres - so an implausibly long lifted edge is a reliable sign it's noise, not a real ground-level line. Doesn't apply to roofline edges lifted via the vertical-wall trick below. Lower this if the 3D view still shows a 'starburst' of long lines; raise it if real ground-level lines (a long driveway, a road) are being rejected.");
            _tip.SetToolTip(_sldLineMinLiftLenM, "Rejects a lifted 3D edge outright if it's shorter than this, in metres - regardless of whether it's ground-cast or vertical-wall-lifted. The point is scale: a real house wall, roofline, curb, or street is multiple metres long once lifted; shingle rows, texture fragments, and other small clutter are typically well under a metre even after the 2D pixel-length filter (which can't tell a big distant thing from a small close one). Raise this to keep only bigger structures (houses/streets/walkways); lower it if real small features are being dropped.");
            _tip.SetToolTip(_sldLineVerticalTol, "How close to dead-vertical (in the 2D image, degrees from straight up/down) an edge must be to count as a building's wall corner. A roofline vertex connected to a trusted wall-base vertex by an edge within this tolerance borrows that wall's height instead of being pinned to the ground. Loosen if real roof corners aren't getting lifted; tighten if it's borrowing height off edges that aren't really vertical walls.");
            _tip.SetToolTip(_sldLineCaptureMinTimeMs, "Minimum wall-clock time since the last accepted capture, in milliseconds - 0 disables this requirement. ANDed with the distance/rotation requirements below: a new LSD/lift pass only runs once ALL enabled requirements are met, not just whichever comes first.");
            _tip.SetToolTip(_sldLineCaptureMinDistCm, "Minimum horizontal distance moved since the last accepted capture, in centimetres, before a new pass is allowed - 0 disables this requirement. Raise this during an automated orbit/path run to stop near-identical consecutive viewpoints from each independently lifting the same real edge into a slightly different 3D position (the main source of the 'fan of spikes' look in Cloud View).");
            _tip.SetToolTip(_sldLineCaptureMinRotDeg, "Minimum heading (yaw) change since the last accepted capture, in degrees, before a new pass is allowed - 0 disables this requirement. Useful for an orbit scan specifically, where position alone barely changes tick to tick but heading sweeps steadily.");
            _tip.SetToolTip(_btnLinesSweep, "Flies a grid of Line Pass test flights (teleporting to Save Loc before each one), trying a range of merge/parallel/lift-length combinations from the sliders above and recording edge count, % above ground, and object count for each - writes a CSV to Documents/HS175D Sim when done. Requires: connected, armed, Sticks ON, Lines ON, and a Save Loc set. Click again (or grab a stick) to stop early.");
            _btnLinesSweep.Click += (s, e) => ToggleLinesSweep();

            // Restore any previously-saved LINE GRAPH values (AppSettings persists these across
            // sessions, same convention as the saved AirSim location) - null means "never saved, keep
            // the slider's own built-in default". Persist back on every change so the next launch
            // picks up wherever this one left off, instead of resetting every time.
            if (AppSettings.LineMergeRadiusPx is { } v1) _sldLineMergeRadius.Value = Math.Clamp(v1, _sldLineMergeRadius.Minimum, _sldLineMergeRadius.Maximum);
            if (AppSettings.LineMinLengthPx is { } v2) _sldLineMinLength.Value = Math.Clamp(v2, _sldLineMinLength.Minimum, _sldLineMinLength.Maximum);
            if (AppSettings.LineCollinearTolDeg is { } v3) _sldLineCollinearTol.Value = Math.Clamp(v3, _sldLineCollinearTol.Minimum, _sldLineCollinearTol.Maximum);
            if (AppSettings.LineParallelAngleTolDeg is { } v4) _sldLineParallelAngleTol.Value = Math.Clamp(v4, _sldLineParallelAngleTol.Minimum, _sldLineParallelAngleTol.Maximum);
            if (AppSettings.LineParallelOffsetTolPx is { } v5) _sldLineParallelOffsetTol.Value = Math.Clamp(v5, _sldLineParallelOffsetTol.Minimum, _sldLineParallelOffsetTol.Maximum);
            if (AppSettings.LineParallelMaxGapPx is { } v6) _sldLineParallelMaxGap.Value = Math.Clamp(v6, _sldLineParallelMaxGap.Minimum, _sldLineParallelMaxGap.Maximum);
            if (AppSettings.LineMaxLiftLenM is { } v7) _sldLineMaxLiftLenM.Value = Math.Clamp(v7, _sldLineMaxLiftLenM.Minimum, _sldLineMaxLiftLenM.Maximum);
            if (AppSettings.LineMinLiftLenM is { } v7b) _sldLineMinLiftLenM.Value = Math.Clamp(v7b, _sldLineMinLiftLenM.Minimum, _sldLineMinLiftLenM.Maximum);
            if (AppSettings.LineVerticalTolDeg is { } v8) _sldLineVerticalTol.Value = Math.Clamp(v8, _sldLineVerticalTol.Minimum, _sldLineVerticalTol.Maximum);
            if (AppSettings.LineMaxWallHeightM is { } v9) _sldLineMaxWallHeightM.Value = Math.Clamp(v9, _sldLineMaxWallHeightM.Minimum, _sldLineMaxWallHeightM.Maximum);
            if (AppSettings.LineCaptureMinTimeMs is { } v10) _sldLineCaptureMinTimeMs.Value = Math.Clamp(v10, _sldLineCaptureMinTimeMs.Minimum, _sldLineCaptureMinTimeMs.Maximum);
            if (AppSettings.LineCaptureMinDistCm is { } v11) _sldLineCaptureMinDistCm.Value = Math.Clamp(v11, _sldLineCaptureMinDistCm.Minimum, _sldLineCaptureMinDistCm.Maximum);
            if (AppSettings.LineCaptureMinRotDeg is { } v12) _sldLineCaptureMinRotDeg.Value = Math.Clamp(v12, _sldLineCaptureMinRotDeg.Minimum, _sldLineCaptureMinRotDeg.Maximum);
            _sldLineMergeRadius.ValueChanged += (s, e) => { AppSettings.LineMergeRadiusPx = _sldLineMergeRadius.Value; AppSettings.Save(); };
            _sldLineMinLength.ValueChanged += (s, e) => { AppSettings.LineMinLengthPx = _sldLineMinLength.Value; AppSettings.Save(); };
            _sldLineCollinearTol.ValueChanged += (s, e) => { AppSettings.LineCollinearTolDeg = _sldLineCollinearTol.Value; AppSettings.Save(); };
            _sldLineParallelAngleTol.ValueChanged += (s, e) => { AppSettings.LineParallelAngleTolDeg = _sldLineParallelAngleTol.Value; AppSettings.Save(); };
            _sldLineParallelOffsetTol.ValueChanged += (s, e) => { AppSettings.LineParallelOffsetTolPx = _sldLineParallelOffsetTol.Value; AppSettings.Save(); };
            _sldLineParallelMaxGap.ValueChanged += (s, e) => { AppSettings.LineParallelMaxGapPx = _sldLineParallelMaxGap.Value; AppSettings.Save(); };
            _sldLineMaxLiftLenM.ValueChanged += (s, e) => { AppSettings.LineMaxLiftLenM = _sldLineMaxLiftLenM.Value; AppSettings.Save(); };
            _sldLineMinLiftLenM.ValueChanged += (s, e) => { AppSettings.LineMinLiftLenM = _sldLineMinLiftLenM.Value; AppSettings.Save(); };
            _sldLineVerticalTol.ValueChanged += (s, e) => { AppSettings.LineVerticalTolDeg = _sldLineVerticalTol.Value; AppSettings.Save(); };
            _sldLineMaxWallHeightM.ValueChanged += (s, e) => { AppSettings.LineMaxWallHeightM = _sldLineMaxWallHeightM.Value; AppSettings.Save(); };
            _sldLineCaptureMinTimeMs.ValueChanged += (s, e) => { AppSettings.LineCaptureMinTimeMs = _sldLineCaptureMinTimeMs.Value; AppSettings.Save(); };
            _sldLineCaptureMinDistCm.ValueChanged += (s, e) => { AppSettings.LineCaptureMinDistCm = _sldLineCaptureMinDistCm.Value; AppSettings.Save(); };
            _sldLineCaptureMinRotDeg.ValueChanged += (s, e) => { AppSettings.LineCaptureMinRotDeg = _sldLineCaptureMinRotDeg.Value; AppSettings.Save(); };

            // Flight recording / playback (FlightRecording.cs) - record a manual pass once, save it,
            // replay it exactly. See RunOneSweepFlightAsync for how the Lines sweep prefers a loaded
            // recording over Line Pass.
            SecBegin();
            SecControl(_btnRecordFlight, 28);
            SecControl(_btnPlayFlight, 28);
            SecControl(_btnSaveFlight, 26);
            SecControl(_btnLoadFlight, 26);
            SecControl(_lblFlightRecStatus, 34);
            SecEnd(_flightRecHud);
            _flightRecHud.Controls.AddRange(new Control[] { _btnRecordFlight, _btnPlayFlight, _btnSaveFlight, _btnLoadFlight, _lblFlightRecStatus });
            _lblFlightRecStatus.MaximumSize = new Size(186, 0);
            _tip.SetToolTip(_btnRecordFlight, "Records the RAW stick values you fly with (pitch/roll/yaw/throttle, ~20/s) starting from wherever the drone is right now. Stop, then Save to keep it. Requires armed + Sticks: ON.");
            _tip.SetToolTip(_btnPlayFlight, "Replays the loaded recording: teleports back to its exact start position/heading, then feeds the recorded stick values through the same expo/smoothing pipeline manual flying uses (NOT the Orbit/Line Pass autopilot path) - reproduces the original flight, not an approximation of it. Grab a stick to abort. Requires armed + Sticks: ON.");
            _tip.SetToolTip(_btnSaveFlight, "Saves the currently recorded/loaded flight to a .csv file (Documents\\HS175D Sim\\Flights by default) so it can be reused across sessions.");
            _tip.SetToolTip(_btnLoadFlight, "Loads a previously saved flight recording, ready to Play or hand to the Lines sweep.");
            _btnRecordFlight.Click += (s, e) => { if (_recordingFlight) StopRecordingFlight(); else StartRecordingFlight(); };
            _btnPlayFlight.Click += (s, e) => { if (_flightPlaying) StopFlightPlayback("Playback stopped by operator"); else StartFlightPlayback(); };
            _btnSaveFlight.Click += (s, e) => SaveFlightRecording();
            _btnLoadFlight.Click += (s, e) => LoadFlightRecording();

            // World Grid overlay settings (DrawWorldGrid) - live, redraws on the next video frame.
            SecBegin();
            var lblWorldGridSpacing = SecRow("Grid spacing", _sldWorldGridSpacingM);
            var lblWorldGridRadius = SecRow("Grid max distance", _sldWorldGridRadiusM);
            BindValueLabel(lblWorldGridSpacing, _sldWorldGridSpacingM, "Grid spacing", " m");
            BindValueLabel(lblWorldGridRadius, _sldWorldGridRadiusM, "Grid max distance", " m");
            SecEnd(_worldGridHud);
            _worldGridHud.Controls.AddRange(new Control[] { lblWorldGridSpacing, _sldWorldGridSpacingM, lblWorldGridRadius, _sldWorldGridRadiusM });
            _tip.SetToolTip(_sldWorldGridSpacingM, "Distance between grid lines, in metres - use this for a visual sense of scale (e.g. set to a known building's typical wall length) or to check calibration at a specific distance.");
            _tip.SetToolTip(_sldWorldGridRadiusM, "The grid now sizes itself to whatever ground is actually visible each frame (not a fixed square) - this only caps how far that can extend when the camera's shallow enough that part of the view points above the horizon. Raise it to see further at shallow tilts; lower it if far corners look unstable/jittery (that's the same near-horizon math the Lines starburst fix guards against).");
            if (AppSettings.WorldGridSpacingM is { } wg1) _sldWorldGridSpacingM.Value = Math.Clamp(wg1, _sldWorldGridSpacingM.Minimum, _sldWorldGridSpacingM.Maximum);
            if (AppSettings.WorldGridRadiusM is { } wg2) _sldWorldGridRadiusM.Value = Math.Clamp(wg2, _sldWorldGridRadiusM.Minimum, _sldWorldGridRadiusM.Maximum);
            _sldWorldGridSpacingM.ValueChanged += (s, e) => { AppSettings.WorldGridSpacingM = _sldWorldGridSpacingM.Value; AppSettings.Save(); RecomposeVideo(); };
            _sldWorldGridRadiusM.ValueChanged += (s, e) => { AppSettings.WorldGridRadiusM = _sldWorldGridRadiusM.Value; AppSettings.Save(); RecomposeVideo(); };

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
            var lblDecelAggression = SecRow("Stop smoothness", _sldDecelAggression);
            var lblYawAggression = SecRow("Rotation stop", _sldYawAggression);
            var lblStickExpo = SecRow("Stick expo", _sldStickExpo);
            var lblMaxSpeed = SecRow("Max speed", _sldMaxSpeed);
            var lblMaxClimb = SecRow("Max climb rate", _sldMaxClimb);
            var lblMaxYawRate = SecRow("Max yaw rate", _sldMaxYawRate);
            var lblOrbitRadius = SecRow("Orbit radius", _sldOrbitRadius);
            var lblOrbitHeight = SecRow("Orbit height", _sldOrbitHeight);
            var lblOrbitSpeed = SecRow("Orbit speed", _sldOrbitSpeed);
            var lblLineDistance = SecRow("Line pass distance", _sldLineDistance);
            var lblLineHeading = SecRow("Line pass heading", _sldLineHeading);
            var lblLineSpeed = SecRow("Line pass speed", _sldLineSpeed);
            var lblWindSpeed = SecRow("Wind speed", _sldWindSpeed);
            var lblWindDir = SecRow("Wind from", _sldWindDir);
            var lblGustTo = SecRow("Gust to", _sldGustTo);
            var lblGustPeriod = SecRow("Gust period", _sldGustPeriod);
            var lblWindWander = SecRow("Direction wander", _sldWindWander);
            SecControl(_chkWindGusts, 22);
            SecControl(_btnResetFlight, 26);
            SecEnd(_flightSettingsPanel);

            BindValueLabel(lblTiltAggression, _sldTiltAggression, "Tilt aggressiveness", "%");
            BindValueLabel(lblDecelAggression, _sldDecelAggression, "Stop smoothness", "%");
            BindValueLabel(lblYawAggression, _sldYawAggression, "Rotation stop", "%");
            BindValueLabel(lblStickExpo, _sldStickExpo, "Stick expo", "%");
            BindValueLabel(lblMaxYawRate, _sldMaxYawRate, "Max yaw rate", " deg/s");
            BindValueLabel(lblOrbitRadius, _sldOrbitRadius, "Orbit radius", " m");
            BindValueLabel(lblOrbitHeight, _sldOrbitHeight, "Orbit height", " m");
            BindValueLabel(lblLineDistance, _sldLineDistance, "Line pass distance", " m");
            BindValueLabel(lblLineHeading, _sldLineHeading, "Line pass heading", "°");
            BindValueLabel(lblWindDir, _sldWindDir, "Wind from", "°");
            BindValueLabel(lblGustPeriod, _sldGustPeriod, "Gust period", " s");
            BindValueLabel(lblWindWander, _sldWindWander, "Direction wander", "°");
            // These four are stored in tenths, so they need a divide rather than BindValueLabel's
            // straight int readout.
            void UpdateTenthsLabels()
            {
                lblMaxSpeed.Text = $"Max speed   {_sldMaxSpeed.Value / 10f:F1} m/s";
                lblMaxClimb.Text = $"Max climb rate   {_sldMaxClimb.Value / 10f:F1} m/s";
                lblOrbitSpeed.Text = $"Orbit speed   {_sldOrbitSpeed.Value / 10f:F1} m/s";
                lblLineSpeed.Text = $"Line pass speed   {_sldLineSpeed.Value / 10f:F1} m/s";
                lblWindSpeed.Text = $"Wind speed   {_sldWindSpeed.Value / 10f:F1} m/s";
                lblGustTo.Text = $"Gust to   {_sldGustTo.Value / 10f:F1} m/s";
            }
            UpdateTenthsLabels();

            _tip.SetToolTip(_sldTiltAggression, "How hard the drone is allowed to tilt when SPEEDING UP. 100% = the responsive default. Lower values ease each speed increase in more gradually, so the airframe stays visually level instead of pitching into it - it still reaches the same top speed, it just takes longer to get there. See 'Stop smoothness' for slowing down.");
            _tip.SetToolTip(_sldDecelAggression, "How sharply the drone is allowed to level out when SLOWING DOWN or centring the sticks. 100% = the responsive default (matches the real drone's prompt stop). Lower values ease the stop out more gradually, which can tame an overshoot/oscillation on release at the cost of taking a little longer to fully settle.");
            _tip.SetToolTip(_sldYawAggression, "How sharply rotation starts and stops. 100% = centring the stick stops the turn almost immediately, like the real drone. Lower values let it coast round to a stop instead. Independent of tilt - changing yaw rate doesn't tilt the airframe, so there's no reason a snappy stop should cost you anything.");
            _tip.SetToolTip(_sldStickExpo, "Stick curve. 0% = fully linear, higher = softer around centre while full deflection still reaches full speed. Raise it for finer control when filming or holding a target, lower it for direct 1:1 response.");
            _tip.SetToolTip(_sldMaxSpeed, "Horizontal speed at full pitch/roll deflection - the equivalent of the real aircraft's beginner/normal/sport speed modes. Applies to forward/back and left/right alike.");
            _tip.SetToolTip(_sldMaxClimb, "Climb and descent rate at full throttle deflection.");
            _tip.SetToolTip(_sldMaxYawRate, "Rotation rate at full yaw deflection.");
            _tip.SetToolTip(_sldOrbitRadius, "Orbit Scan: how far from the object the drone circles, in metres.");
            _tip.SetToolTip(_sldOrbitHeight, "Orbit Scan: altitude the drone holds while circling, in metres.");
            _tip.SetToolTip(_sldOrbitSpeed, "Orbit Scan: how fast it flies around the circle. Higher = a faster lap, more angles per second.");
            _tip.SetToolTip(_sldLineDistance, "Line Pass: how far to fly in a straight line before auto-stopping, in metres.");
            _tip.SetToolTip(_sldLineHeading, "Line Pass: compass heading to fly (0 = north, 90 = east), independent of whatever heading was saved with Save Loc.");
            _tip.SetToolTip(_sldLineSpeed, "Line Pass: constant travel speed for the straight-line pass.");
            _tip.SetToolTip(_sldWindSpeed, "Steady wind speed in m/s, up to 50 - and the CALM end of the cycle when gusting is on. A light breeze is roughly 1.6-3.3 m/s; a stiff wind you'd struggle to fly a small quad in is around 10-15.");
            _tip.SetToolTip(_sldWindDir, "Compass bearing the wind blows FROM, the way wind is normally quoted - 270 means a westerly, pushing the drone east. With wander on, this is the bearing it veers either side of.");
            _tip.SetToolTip(_chkWindGusts, "Cycles the wind between 'Wind speed' and 'Gust to' instead of holding it steady, easing up and back down rather than switching.");
            _tip.SetToolTip(_sldGustTo, "Peak wind speed at the top of each gust. Set below 'Wind speed' to make the cycle a series of lulls instead of gusts.");
            _tip.SetToolTip(_sldGustPeriod, "Seconds for one full gust cycle, calm peak back to calm.");
            _tip.SetToolTip(_sldWindWander, "How far either side of the base bearing the wind slowly veers, over a 90-second cycle. 0 holds the direction fixed.");
            _tip.SetToolTip(_btnResetFlight, "Restores every setting in this panel to its built-in default.");

            _flightSettingsPanel.Controls.AddRange(new Control[]
            {
                lblTiltAggression, _sldTiltAggression, lblDecelAggression, _sldDecelAggression, lblYawAggression, _sldYawAggression, lblStickExpo, _sldStickExpo,
                lblMaxSpeed, _sldMaxSpeed, lblMaxClimb, _sldMaxClimb, lblMaxYawRate, _sldMaxYawRate,
                lblOrbitRadius, _sldOrbitRadius, lblOrbitHeight, _sldOrbitHeight, lblOrbitSpeed, _sldOrbitSpeed,
                lblLineDistance, _sldLineDistance, lblLineHeading, _sldLineHeading, lblLineSpeed, _sldLineSpeed,
                lblWindWander, _sldWindWander,
                lblWindSpeed, _sldWindSpeed, lblWindDir, _sldWindDir, lblGustTo, _sldGustTo, lblGustPeriod, _sldGustPeriod,
                _chkWindGusts, _btnResetFlight
            });
            _sldTiltAggression.ValueChanged += (s, e) => _tiltAggressiveness = _sldTiltAggression.Value / 100f;
            _sldDecelAggression.ValueChanged += (s, e) => _decelAggressiveness = _sldDecelAggression.Value / 100f;
            _sldYawAggression.ValueChanged += (s, e) => _yawAggressiveness = _sldYawAggression.Value / 100f;
            _sldStickExpo.ValueChanged += (s, e) => _stickExpo = _sldStickExpo.Value / 100f;
            _sldMaxSpeed.ValueChanged += (s, e) => { _maxHorizSpeed = _sldMaxSpeed.Value / 10f; UpdateTenthsLabels(); };
            _sldMaxClimb.ValueChanged += (s, e) => { _maxVerticalSpeed = _sldMaxClimb.Value / 10f; UpdateTenthsLabels(); };
            _sldMaxYawRate.ValueChanged += (s, e) => _maxYawRateDeg = _sldMaxYawRate.Value;
            _sldOrbitRadius.ValueChanged += (s, e) => _orbitRadiusM = _sldOrbitRadius.Value;
            _sldOrbitHeight.ValueChanged += (s, e) => _orbitAltM = _sldOrbitHeight.Value;
            _sldOrbitSpeed.ValueChanged += (s, e) => { _orbitSpeedMps = _sldOrbitSpeed.Value / 10f; UpdateTenthsLabels(); };
            _sldLineDistance.ValueChanged += (s, e) => _lineDistanceM = _sldLineDistance.Value;
            _sldLineHeading.ValueChanged += (s, e) => _lineHeadingDeg = _sldLineHeading.Value;
            _sldLineSpeed.ValueChanged += (s, e) => { _lineSpeedMps = _sldLineSpeed.Value / 10f; UpdateTenthsLabels(); };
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
            videoArea.Controls.Add(_altCorrectionLight);
            videoArea.Controls.Add(_horizCorrectionLight);
            videoArea.Controls.Add(_yawCorrectionLight);
            videoArea.Controls.Add(_detectLog);
            _tip.SetToolTip(_altCorrectionLight, "Lights up while the altitude-hold PID is actively correcting: green = adding climb, orange = adding descent, grey = no correction needed right now.");
            _tip.SetToolTip(_horizCorrectionLight, "Lights up while the horizontal-position hold is actively correcting drift. Grey = no correction needed right now.");
            _tip.SetToolTip(_yawCorrectionLight, "Lights up while the heading hold is actively correcting drift. Grey = no correction needed right now.");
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
            var sideControls = new List<Control>();
            SidebarSection? curSection = null;
            void SideSection(string text)
            {
                // Whole header is clickable (not just a chevron glyph) - flat, borderless, left-aligned
                // text so it still reads like the old plain muted heading label until you hover it.
                var header = new Button
                {
                    Text = "▾ " + text, TextAlign = ContentAlignment.MiddleLeft, FlatStyle = FlatStyle.Flat,
                    Font = new Font(Theme.FontName, Theme.FontSize, FontStyle.Bold), TabStop = false,
                    ForeColor = Theme.Muted, BackColor = Theme.Bg1, Margin = Padding.Empty
                };
                header.FlatAppearance.BorderSize = 0;
                header.FlatAppearance.MouseOverBackColor = Theme.Bg2;
                var section = new SidebarSection { Header = header, Title = text };
                _sidebarSections.Add(section);
                curSection = section;
                sideControls.Add(header);
                header.Click += (s, e) =>
                {
                    section.Expanded = !section.Expanded;
                    header.Text = (section.Expanded ? "▾ " : "▸ ") + section.Title;
                    RelayoutSidebar();
                };
            }
            void SideItem(Control c, int h)
            {
                curSection!.Items.Add((c, h));
                sideControls.Add(c);
            }

            // Status readout, fixed at the very top of the sidebar (no heading, to match the reference
            // layout) so it can't move around as the window is resized - it used to float in the
            // flight-controls row, which wraps/reflows and bounced these labels around. Not part of any
            // collapsible section (RelayoutSidebar reserves its space unconditionally) - always-relevant
            // connection status shouldn't be hideable.
            sideControls.Add(_status);
            sideControls.Add(_dotConnected);
            sideControls.Add(_dotArmed);
            sideControls.Add(_dotSticks);
            sideControls.Add(_dotGamepad);

            SideSection("CONNECTION");
            SideItem(_connectionPanel, _connectionPanel.Height);
            SideSection("CAMERA");
            SideItem(_cameraHud, _cameraHud.Height);
            SideSection("DETECTION");
            SideItem(_detectHud, _detectHud.Height);
            SideSection("CARVE");
            SideItem(_carveHud, _carveHud.Height);
            SideSection("LINE GRAPH");
            SideItem(_linesHud, _linesHud.Height);
            SideSection("FLIGHT RECORDING");
            SideItem(_flightRecHud, _flightRecHud.Height);
            SideSection("WORLD GRID");
            SideItem(_worldGridHud, _worldGridHud.Height);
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
            SideItem(_chkShowMiniMap, 22);
            SideSection("FLIGHT & WEATHER");
            SideItem(_flightSettingsPanel, _flightSettingsPanel.Height);
            SideSection("STICKS");
            SideItem(_stickSettingsPanel, _stickSettingsPanel.Height);
            SideSection("PERFORMANCE");
            SideItem(_perfSettingsPanel, _perfSettingsPanel.Height);
            SideSection("AIRSIM OPTIONS");
            SideItem(_airSimOptionsPanel, _airSimOptionsPanel.Height);

            // The groups were built hidden as popups; they're permanent content now.
            foreach (var p in new[] { _flightSettingsPanel, _stickSettingsPanel, _perfSettingsPanel, _airSimOptionsPanel, _connectionPanel })
                p.Visible = true;

            _sideBar.Content.Controls.AddRange(sideControls.ToArray());
            RelayoutSidebar();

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
                RepositionCorrectionLights();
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
            _settings.Register("flight", "decelAggression", _sldDecelAggression);
            _settings.Register("flight", "yawAggression", _sldYawAggression);
            _settings.Register("flight", "stickExpo", _sldStickExpo);
            _settings.Register("flight", "maxSpeed", _sldMaxSpeed);
            _settings.Register("flight", "maxClimb", _sldMaxClimb);
            _settings.Register("flight", "maxYawRate", _sldMaxYawRate);
            _settings.Register("flight", "lineDistance", _sldLineDistance);
            _settings.Register("flight", "lineHeading", _sldLineHeading);
            _settings.Register("flight", "lineSpeed", _sldLineSpeed);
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
            // bars added after it claim their edges before it gets the remainder: the toolbar rows span
            // the full width, then the sidebar takes the right of what's left, then videoArea fills
            // the rest. toolbar2 is added before toolbar so it lands BELOW it (closer to the video).
            Controls.Add(videoArea);
            Controls.Add(_sideBar);
            Controls.Add(toolbar2);
            Controls.Add(toolbar);

            _btnLaunchAirSim.Click += (s, e) => ToggleAirSimProcess();
            _btnConnect.Click += (s, e) => Toggle();
            _btnApiControl.Click += (s, e) =>
            {
                bool target = !_apiControlEnabled;
                Safe(() => { _client.EnableApiControl(target); _apiControlEnabled = target; }, "enableApiControl", onSuccess: () =>
                {
                    _tip.SetToolTip(_btnApiControl, _apiControlEnabled
                        ? "API Control: ON - click to disable."
                        : "Enable API Control - enableApiControl(true), required before armDisarm/MoveByStick will do anything.");
                    SetActive(_btnApiControl, _apiControlEnabled);
                });
            };
            _btnArm.Click += (s, e) =>
            {
                bool target = !_armed;
                Safe(() => { _client.ArmDisarm(target); _armed = target; }, "armDisarm", onSuccess: () =>
                {
                    _tip.SetToolTip(_btnArm, _armed
                        ? "Armed - click to disarm."
                        : "Arm - armDisarm, AirSim has no stick arm-gesture like the real drone, this is the only arm lever.");
                    SetDot(_dotArmed, _armed);
                    SetActive(_btnArm, _armed);
                    // Takeoff/Sticks shouldn't be reachable before the drone is actually armed - and
                    // disarming again should re-lock them, not leave them clickable on a dead vehicle.
                    _btnTakeoff.Enabled = _armed;
                    _btnSticksLive.Enabled = _armed;
                });
            };
            _btnTakeoff.Click += (s, e) => Safe(() => _client.Takeoff(), "takeoff");
            _btnLand.Click += (s, e) => Safe(() => _client.Land(), "land");
            _btnHover.Click += (s, e) => Safe(() => _client.Hover(), "hover");
            _btnSticksLive.Click += (s, e) =>
            {
                _sticksLive = !_sticksLive;
                _tip.SetToolTip(_btnSticksLive, _sticksLive
                    ? "Sticks: ON - gating the ~33Hz moveByRollPitchYawrateThrottle loop. Click to stop."
                    : "Sticks: OFF - gates the ~33Hz moveByRollPitchYawrateThrottle loop, same safety-gate idea as Form1's \"Enable flight commands\".");
                SetDot(_dotSticks, _sticksLive);
                SetActive(_btnSticksLive, _sticksLive);
            };

            // Diagnostic for the "camera pivot vs what's considered the drone's centre" question -
            // we've only ever WRITTEN CameraOffsetX/CameraOffsetZ/tilt to AirSim via SimSetCameraPose,
            // never read back what it's actually applying. Compares AirSim's own simGetCameraInfo
            // against our assumed constants so a real mismatch (wrong offset, sign flip, unit mix-up)
            // shows up directly instead of being chased through more grid/crosshair tuning.
            DebugBus.Register("airsim.camerainfo",
                "compare AirSim's actual camera pose/FOV against our assumed CameraOffsetX/CameraOffsetZ/tilt/FOV",
                this, _ =>
                {
                    if (!_videoClient.Connected) return new { error = "not connected" };
                    var info = _videoClient.SimGetCameraInfo("0", external: false);
                    double assumedTiltDeg = _cameraTiltRad * 180.0 / Math.PI;
                    return new
                    {
                        airsimReports = new
                        {
                            positionBody = new { x = info.PositionBody.X, y = info.PositionBody.Y, z = info.PositionBody.Z },
                            rollDeg = info.RollDeg,
                            pitchDeg = info.PitchDeg,
                            yawDeg = info.YawDeg,
                            fovDeg = info.FovDeg
                        },
                        ourAssumptions = new { forwardOffsetM = CameraOffsetX, downOffsetM = CameraOffsetZ, tiltDeg = assumedTiltDeg, fovDeg = _cameraFovDeg },
                        deltas = new
                        {
                            forwardOffsetM = info.PositionBody.X - CameraOffsetX,
                            downOffsetM = info.PositionBody.Z - CameraOffsetZ,
                            lateralOffsetM_shouldBeZero = info.PositionBody.Y,
                            tiltDeg = info.PitchDeg - assumedTiltDeg,
                            fovDeg = info.FovDeg - _cameraFovDeg
                        }
                    };
                });

            // Objective scoring for the Lines/wireframe pipeline (see LineGraphLift.cs, LineCloud3D.cs) -
            // built so a slider-combination sweep (drive via ui.set, run the automated orbit/path pass,
            // read this, lines.clear, repeat) can compare results by number instead of eyeballing Cloud
            // View. "objectCount" is a ROUGH proxy only: it clusters edges into connected components via
            // a spatial hash (any two endpoints within snapM count as the same point, since LineCloud3D
            // stores independent segments with no shared vertex index) and counts components with at
            // least minComponentEdges edges - real distinct structures tend to have many connected edges,
            // stray noise tends to be small isolated components. aboveGroundPct is the more load-bearing
            // number for the "is 3D lift actually doing anything" question the user raised.
            DebugBus.Register("lines.clear",
                "clears the accumulated LineCloud3D wireframe - call before each run in a settings sweep",
                this, _ => { _lineCloud3D.Clear(); RecomposeVideo(); return new { ok = true, count = _lineCloud3D.Count }; });

            DebugBus.Register("lines.metrics",
                "quantifies the current LineCloud3D wireframe: edge/length totals, % of total length above ground level, and a rough connected-components 'distinct object' count. Args (all optional): groundThresholdM (default 0.5), snapM (default 1.0), minComponentEdges (default 3)",
                this, a =>
                {
                    double groundThresholdM = double.TryParse(DebugBus.Str(a, "groundThresholdM"), out var gt) ? gt : 0.5;
                    double snapM = double.TryParse(DebugBus.Str(a, "snapM"), out var sm) && sm > 0 ? sm : 1.0;
                    int minComponentEdges = DebugBus.Int(a, "minComponentEdges") ?? 3;
                    var m = ComputeLineMetrics(groundThresholdM, snapM, minComponentEdges);
                    return new
                    {
                        edgeCount = m.EdgeCount,
                        totalLengthM = m.TotalLengthM,
                        aboveGroundLengthM = m.AboveGroundLengthM,
                        aboveGroundPct = m.AboveGroundPct,
                        groundThresholdM,
                        snapM,
                        minComponentEdges,
                        objectCount = m.ObjectCount,
                        largestObjectEdgeCounts = m.LargestObjectEdgeCounts
                    };
                });

            // Closes the loop for an external Lines-settings sweep: a script can now drive an entire
            // "set sliders via ui.set -> lines.clear -> fly a reproducible pass -> lines.metrics ->
            // repeat" cycle without any human clicking. StartLinePass (not Orbit) is the flight
            // primitive on purpose - it teleports to Save Loc first, so every combo in a sweep starts
            // from the exact same position/heading/altitude, which a fresh/re-centred orbit doesn't
            // guarantee. Requires Save Loc set + armed + Sticks:ON + Lines:ON, same as clicking the
            // buttons by hand - this only automates the flight/comparison loop, not the safety gates.
            DebugBus.Register("linepass.start",
                "starts the reproducible Line Pass test flight (teleports to Save Loc, flies the current lineDistance/lineHeading/lineSpeed sliders at the current camera tilt). Toggles OFF (aborts) if a pass is already running, same as clicking the button twice. For use with a Lines-settings sweep script alongside lines.clear/lines.metrics.",
                this, _ => { StartLinePass(); return new { linePassing = _linePassing, status = _lblSurvey.Text }; });

            DebugBus.Register("linepass.status",
                "polls whether the Line Pass test flight is still running. running=false once StopLinePass has fired, whether from a clean completion (status contains 'complete') or an abort - check the status text to tell those apart.",
                this, _ => new { running = _linePassing, status = _lblSurvey.Text });

            // --- Remote-inspection channel (2026-07-30) - so an external agent (or a script) can check
            // state and grab a look at the app WITHOUT the operator taking/pasting screenshots, and
            // without the huge token cost of a full-resolution image. All three save small files under
            // AppContext.BaseDirectory rather than returning base64 in the JSON body - a file path is
            // cheap to pass around and the caller decides whether/when to actually open it.
            DebugBus.Register("airsim.telemetry",
                "current drone/camera/pipeline state as JSON - position, altitude, heading, camera tilt/FOV, connection/arm state, and Lines/Cloud pipeline counts. Cheaper than a screenshot for 'what's it doing right now'.",
                this, _ => new
                {
                    connected = _client.Connected,
                    armed = _armed,
                    sticksLive = _sticksLive,
                    x = _droneX,
                    y = _droneY,
                    altM = _droneAltM,
                    yawDeg = _yawDeg,
                    pitchDeg = _pitchDeg,
                    rollDeg = _rollDeg,
                    cameraTiltDeg = _cameraTiltRad * 180.0 / Math.PI,
                    cameraFovDeg = _cameraFovDeg,
                    linesEnabled = _linesEnabled,
                    lineGraphEdges = _lineGraph.Edges.Count,
                    lineGraphVertices = _lineGraph.Vertices.Count,
                    lineCloudSegments = _lineCloud3D.Count,
                    cloudEnabled = _cloudEnabled,
                    pointCloudCount = _pointCloud.Count,
                    worldObjectCount = _worldObjects.Count,
                    linePassing = _linePassing,
                    orbiting = _orbiting,
                    flightPlaying = _flightPlaying,
                    recordingFlight = _recordingFlight,
                    linesSweepRunning = _linesSweepRunning
                });

            DebugBus.Register("video.snapshot",
                "saves the current composited video frame (whatever overlays are on - Lines/World Grid/crosshair/mini-map) as a small PNG for visual inspection, cheaper than a full screenshot. Args: width (default 480, clamped 80-960). Returns the saved path + actual dimensions.",
                this, a =>
                {
                    if (_baseFrame == null) return new { error = "no video frame yet" };
                    int w = Math.Clamp(DebugBus.Int(a, "width") ?? 480, 80, 960);
                    int h = Math.Max(1, (int)(_baseFrame.Height * (w / (double)_baseFrame.Width)));
                    using var scaled = new Bitmap(w, h);
                    using (var g = Graphics.FromImage(scaled))
                    {
                        g.InterpolationMode = InterpolationMode.HighQualityBicubic;
                        g.DrawImage(_baseFrame, 0, 0, w, h);
                    }
                    string path = Path.Combine(AppContext.BaseDirectory, "claude_video_snapshot.png");
                    scaled.Save(path, System.Drawing.Imaging.ImageFormat.Png);
                    return new { path, width = w, height = h };
                });

            DebugBus.Register("lines.snapshot",
                "renders the accumulated LineCloud3D wireframe from top-down AND isometric angles into one small PNG, colour-coded by connected component (same connectivity test lines.metrics uses) so 'is this one connected frame or a scatter of disconnected fragments' is visible at a glance - built specifically so an AI agent can inspect 3D connectivity without opening Cloud View. Args: panelWidth (default 320, clamped 120-640). Returns the saved path + edge count.",
                this, a =>
                {
                    int panelWidth = Math.Clamp(DebugBus.Int(a, "panelWidth") ?? 320, 120, 640);
                    string path = Path.Combine(AppContext.BaseDirectory, "claude_lines_snapshot.png");
                    int edgeCount = RenderLineCloudSnapshot(path, panelWidth);
                    return new { path, panelWidth, edgeCount };
                });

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
            _ = Task.Run(() => OrbitLoop(_lifetimeCts.Token));
            _ = Task.Run(() => LinePassLoop(_lifetimeCts.Token));
            _ = Task.Run(() => FlightPlaybackLoop(_lifetimeCts.Token));
            _ = Task.Run(() => AltitudeTuneLoop(_lifetimeCts.Token));
            _ = Task.Run(() => HorizontalTuneLoop(_lifetimeCts.Token));
            _ = Task.Run(() => YawTuneLoop(_lifetimeCts.Token));
            _ = Task.Run(() => TiltTuneLoop(_lifetimeCts.Token));
            Disposed += (s, e) =>
            {
                _shuttingDown = true;   // stop any queued RecomposeVideo from touching frames we're about to dispose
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
            if (_shuttingDown || !IsHandleCreated || IsDisposed) return;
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
                    var frame = _baseFrame;   // snapshot: don't re-read the field mid-method (it can be swapped/disposed on teardown)
                    if (frame != null)
                    {
                        // Drawn at its own size, centred - not stretched to fill target. frame
                        // is only as big as _videoSizePercent of _video's area (see VideoLoop), so a
                        // size below 100% must show as a smaller image with black margin around it,
                        // not get blown back up to full size here.
                        int x = (target.Width - frame.Width) / 2;
                        int y = (target.Height - frame.Height) / 2;
                        g.DrawImage(frame, x, y, frame.Width, frame.Height);

                        // World-space AR grid - drawn first so everything else (detections, crosshair,
                        // lines) layers on top of it, not the other way round.
                        if (_worldGridEnabled)
                        {
                            var gridCam = CameraModel.Build(_droneX, _droneY, _droneAltM, _yawDeg, _pitchDeg, _rollDeg,
                                _cameraTiltRad, CameraOffsetX, CameraOffsetZ, _cameraFovDeg, frame.Width, frame.Height);
                            DrawWorldGrid(g, gridCam, x, y, frame.Width, frame.Height, _sldWorldGridSpacingM.Value, _sldWorldGridRadiusM.Value);
                        }

                        // Detections were computed against the FULL-resolution capture (see
                        // VideoLoop's _latestFullFrame), which may be a different size than the
                        // current (possibly shrunk) _baseFrame - map each box through the same
                        // letterbox fit math ScaleToFit used to place _baseFrame, then offset by
                        // that same (x,y).
                        if (_detections.Count > 0 && _detectionSourceSize.Width > 0)
                            DrawDetections(g, x, y);

                        // Experimental line-segment overlay (CvLineDetector) - independent of detect/cloud.
                        if (_linesEnabled && _lineGraph.Edges.Count > 0 && _lineSourceSize.Width > 0)
                            DrawLines(g, x, y);

                        // Manual-survey aiming reference (underwater-drone-laser idea, adapted to a
                        // camera): always-on crosshair at frame centre; the inner ring only lights up
                        // when the drone's body is level AND the camera is at the exact reference tilt
                        // for whichever mode is active - 0deg (forward) for a horizontal bearing, or
                        // -90deg (bottom cam, locked there while _bottomCam is on) for a true nadir
                        // shot. Either way "locked" means Mark Point right now gives Cross geometry the
                        // math actually assumes, not an off-angle guess.
                        int tiltTarget = _bottomCam ? _sldCameraTilt.Minimum : 0;
                        bool locked = MathF.Abs(_rollDeg) < LevelLockDeg && MathF.Abs(_pitchDeg) < LevelLockDeg && _sldCameraTilt.Value == tiltTarget;
                        // Always-on laser-rangefinder readout: how far the centre boresight is from where it
                        // meets the ground, at ANY downward tilt (null when pointed at/above the horizon).
                        var crossCam = CameraModel.Build(_droneX, _droneY, _droneAltM, _yawDeg, _pitchDeg, _rollDeg,
                            _cameraTiltRad, CameraOffsetX, CameraOffsetZ, _cameraFovDeg, frame.Width, frame.Height);
                        var aimHit = RayGeometry3D.IntersectGround(new Ray3D(crossCam.Origin, crossCam.Forward), _pointCloud.GroundZ, _pointCloud.MaxGroundRangeM);
                        double? aimRange = aimHit is { } ah ? (ah - crossCam.Origin).Length : null;
                        // Horizontal-only companion to the slant range above - the number that's directly
                        // comparable to World Grid's own labels (which are pure ground-plane distances,
                        // no altitude component), so the two can be checked against each other at a
                        // glance instead of doing slant/horizontal trig by hand.
                        double? aimHorizRange = aimHit is { } ah2
                            ? Math.Sqrt(Math.Pow(ah2.X - crossCam.Origin.X, 2) + Math.Pow(ah2.Y - crossCam.Origin.Y, 2)) : null;
                        DrawCrosshair(g, x + frame.Width / 2f, y + frame.Height / 2f, locked,
                            aimRange is { } ar ? FmtDist(ar) : null,
                            aimHorizRange is { } ahr ? FmtDist(ahr) : null);
                        // Vertical stake rising from the ground at the boresight's ground point, so you can
                        // see WHERE on the ground the crosshair lands even when it's sitting on an object.
                        if (aimHit is { } gpt) DrawGroundStake(g, crossCam, gpt, x, y);

                        // Align target ring - reprojected from live telemetry every frame (not frozen
                        // at the click position), so it visibly slides toward the crosshair as the
                        // drone actually gets there. Only meaningful in bottom-cam mode, where the
                        // reprojection math applies.
                        if (_aligning && _bottomCam && WorldToBottomCamPixel(_alignTargetX, _alignTargetY) is { } ringPx)
                            DrawAlignRing(g, x + ringPx.X, y + ringPx.Y, _alignWaypointNumber);

                        // Look-vector overlays: red ground reticle a fixed distance ahead + the boresight
                        // "laser" line to where the camera meets the ground. Toggle with the L key.
                        if (_showLookOverlays) DrawLookOverlays(g, x, y);

                        // Top-down mini-map, drawn last so it sits on top of everything else in its corner.
                        if (_chkShowMiniMap.Checked) DrawMiniMap(g, x, y, frame.Width, frame.Height);
                    }

                    // Hidden while the gamepad is the active input source - see _gamepadActive's comment.
                    if (!_gamepadActive)
                    {
                        _stickLeft.Draw(g);
                        _stickRight.Draw(g);
                    }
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

            // Segmentation mask outline (when the cloud's seg feed is active) - the boundary pixels the
            // cloud actually projects, so what you see burned on the video is exactly what's being cast.
            if (_segBoundaryPts.Count > 0)
            {
                using var mb = new SolidBrush(Color.FromArgb(190, 255, 70, 200));
                foreach (var p in _segBoundaryPts)
                {
                    float sx = baseFrameOffsetX + padX + p.X * scale, sy = baseFrameOffsetY + padY + p.Y * scale;
                    g.FillEllipse(mb, sx - 1.2f, sy - 1.2f, 2.4f, 2.4f);
                }
            }
        }

        // Experimental line-graph overlay (CvLineDetector -> LineGraph) - same source-size-to-baseFrame
        // scale/pad mapping DrawDetections uses, since _lineSourceSize is the same full-res capture
        // _detectionSourceSize is. Draws the CLEANED graph (post endpoint-merge/prune), not raw LSD
        // output - vertex dots make it visually obvious when nearby segment ends actually joined up.
        void DrawLines(Graphics g, int baseFrameOffsetX, int baseFrameOffsetY)
        {
            var src = _lineSourceSize;
            var dst = _baseFrame!.Size;
            float srcAspect = (float)src.Width / src.Height;
            float dstAspect = (float)dst.Width / dst.Height;
            float scale; float padX = 0, padY = 0;
            if (srcAspect > dstAspect) { scale = dst.Width / (float)src.Width; padY = (dst.Height - src.Height * scale) / 2f; }
            else { scale = dst.Height / (float)src.Height; padX = (dst.Width - src.Width * scale) / 2f; }

            PointF ToScreen(PointF p) => new(baseFrameOffsetX + padX + p.X * scale, baseFrameOffsetY + padY + p.Y * scale);

            using var pen = new Pen(Color.Orange, 2f);
            foreach (var (a, b) in _lineGraph.Edges)
            {
                var p1 = ToScreen(_lineGraph.Vertices[a]);
                var p2 = ToScreen(_lineGraph.Vertices[b]);
                g.DrawLine(pen, p1, p2);
            }
            using var vertexBrush = new SolidBrush(Color.Cyan);
            foreach (var v in _lineGraph.Vertices)
            {
                var sp = ToScreen(v);
                g.FillEllipse(vertexBrush, sp.X - 3f, sp.Y - 3f, 6f, 6f);
            }
        }

        readonly record struct LineMetrics(int EdgeCount, double TotalLengthM, double AboveGroundLengthM,
            double AboveGroundPct, int ObjectCount, IReadOnlyList<int> LargestObjectEdgeCounts);

        // Quantifies the current LineCloud3D wireframe - shared by the lines.metrics DebugBus command
        // and the in-app settings sweep (RunLinesSweep) so both read exactly the same numbers off the
        // same definitions. objectCount clusters edges into connected components via a spatial hash
        // (any two endpoints within snapM count as the same point, since LineCloud3D stores independent
        // segments with no shared vertex index) and counts components with at least minComponentEdges
        // edges - a ROUGH proxy for "distinct structures" (real ones tend to have many connected edges,
        // stray noise tends to be small isolated components), not ground truth. aboveGroundPct is the
        // more load-bearing number for "is the 3D lift actually doing anything."
        LineMetrics ComputeLineMetrics(double groundThresholdM = 0.5, double snapM = 1.0, int minComponentEdges = 3)
        {
            var segs = _lineCloud3D.GetSnapshot();
            if (segs.Count == 0) return new LineMetrics(0, 0, 0, 0, 0, Array.Empty<int>());

            double totalLenM = 0, aboveLenM = 0;
            foreach (var (sa, sb) in segs)
            {
                double len = (sa - sb).Length;
                totalLenM += len;
                if ((sa.Z + sb.Z) / 2.0 > groundThresholdM) aboveLenM += len;   // stored Z-up
            }

            var points = new List<Vec3>(segs.Count * 2);
            var edgeIdx = new List<(int A, int B)>(segs.Count);
            var cellOf = new Dictionary<(long, long, long), List<int>>();
            (long, long, long) CellKey(Vec3 p) => ((long)Math.Floor(p.X / snapM), (long)Math.Floor(p.Y / snapM), (long)Math.Floor(p.Z / snapM));
            int AddPoint(Vec3 p)
            {
                int idx = points.Count;
                points.Add(p);
                var key = CellKey(p);
                if (!cellOf.TryGetValue(key, out var list)) cellOf[key] = list = new List<int>();
                list.Add(idx);
                return idx;
            }
            foreach (var (sa, sb) in segs) edgeIdx.Add((AddPoint(sa), AddPoint(sb)));

            var parent = new int[points.Count];
            for (int i = 0; i < parent.Length; i++) parent[i] = i;
            int Find(int x) { while (parent[x] != x) { parent[x] = parent[parent[x]]; x = parent[x]; } return x; }
            void Union(int x, int y) { int rx = Find(x), ry = Find(y); if (rx != ry) parent[rx] = ry; }

            foreach (var (ea, eb) in edgeIdx) Union(ea, eb);
            for (int i = 0; i < points.Count; i++)
            {
                var (cx, cy, cz) = CellKey(points[i]);
                for (long dx = -1; dx <= 1; dx++)
                    for (long dy = -1; dy <= 1; dy++)
                        for (long dz = -1; dz <= 1; dz++)
                        {
                            if (!cellOf.TryGetValue((cx + dx, cy + dy, cz + dz), out var list)) continue;
                            foreach (int j in list)
                            {
                                if (j <= i) continue;
                                if ((points[i] - points[j]).Length <= snapM) Union(i, j);
                            }
                        }
            }

            var edgesPerRoot = new Dictionary<int, int>();
            foreach (var (ea, _) in edgeIdx)
            {
                int r = Find(ea);
                edgesPerRoot[r] = edgesPerRoot.GetValueOrDefault(r) + 1;
            }
            var objectSizes = edgesPerRoot.Values.Where(c => c >= minComponentEdges).OrderByDescending(c => c).ToList();

            return new LineMetrics(segs.Count, Math.Round(totalLenM, 2), Math.Round(aboveLenM, 2),
                Math.Round(totalLenM > 0 ? aboveLenM / totalLenM * 100.0 : 0.0, 1), objectSizes.Count, objectSizes.Take(10).ToList());
        }

        // Renders LineCloud3D from two fixed angles (top-down, isometric) side by side, colour-coded by
        // connected component - the SAME snapM=1.0 connectivity test ComputeLineMetrics uses for its
        // objectCount, just made visible instead of just counted. This is the actual diagnostic for "is
        // the wireframe forming one connected frame or a scatter of disconnected fragments": same-
        // coloured segments are (by this test) the same structure; a building that SHOULD read as one
        // shape but renders as many different colours is the wireframe pipeline failing to connect
        // things that are really the same edge/corner, not a rendering problem. Reuses OrbitCamera3D's
        // projector (see PointCloudForm/WorldMapForm) rather than writing new projection math - built to
        // be readable off a small PNG (an AI agent's "look at it" channel, not an operator UI).
        int RenderLineCloudSnapshot(string path, int panelWidth)
        {
            var segs = _lineCloud3D.GetSnapshot();
            int h = panelWidth;
            using var bmp = new Bitmap(panelWidth * 2 + 8, h + 16);
            using (var g = Graphics.FromImage(bmp))
            {
                g.SmoothingMode = SmoothingMode.AntiAlias;
                g.Clear(Color.White);
                using var labelFont = new Font("Consolas", 8f);
                g.DrawString($"top-down ({segs.Count} edges)", labelFont, Brushes.Gray, 4, h);
                g.DrawString("isometric", labelFont, Brushes.Gray, panelWidth + 12, h);

                if (segs.Count == 0)
                {
                    using var f = new Font("Segoe UI", 10f);
                    g.DrawString("No lines captured yet.", f, Brushes.Gray, 10, 10);
                    bmp.Save(path, System.Drawing.Imaging.ImageFormat.Png);
                    return 0;
                }

                // Connected components - identical approach to ComputeLineMetrics (spatial-hash union-
                // find, snapM=1.0), kept as its own copy rather than sharing code: that method returns
                // aggregate counts, this one needs the per-EDGE component id to colour by, a different
                // shape of result not worth threading through a shared signature for one caller each.
                const double snapM = 1.0;
                var points = new List<Vec3>(segs.Count * 2);
                var edgeIdx = new List<(int A, int B)>(segs.Count);
                var cellOf = new Dictionary<(long, long, long), List<int>>();
                (long, long, long) CellKey(Vec3 p) => ((long)Math.Floor(p.X / snapM), (long)Math.Floor(p.Y / snapM), (long)Math.Floor(p.Z / snapM));
                int AddPoint(Vec3 p)
                {
                    int idx = points.Count;
                    points.Add(p);
                    var key = CellKey(p);
                    if (!cellOf.TryGetValue(key, out var list)) cellOf[key] = list = new List<int>();
                    list.Add(idx);
                    return idx;
                }
                foreach (var (a, b) in segs) edgeIdx.Add((AddPoint(a), AddPoint(b)));
                var parent = new int[points.Count];
                for (int i = 0; i < parent.Length; i++) parent[i] = i;
                int Find(int x) { while (parent[x] != x) { parent[x] = parent[parent[x]]; x = parent[x]; } return x; }
                void Union(int x, int y) { int rx = Find(x), ry = Find(y); if (rx != ry) parent[rx] = ry; }
                foreach (var (ea, eb) in edgeIdx) Union(ea, eb);
                for (int i = 0; i < points.Count; i++)
                {
                    var (cx, cy, cz) = CellKey(points[i]);
                    for (long dx = -1; dx <= 1; dx++)
                        for (long dy = -1; dy <= 1; dy++)
                            for (long dz = -1; dz <= 1; dz++)
                            {
                                if (!cellOf.TryGetValue((cx + dx, cy + dy, cz + dz), out var list)) continue;
                                foreach (int j in list)
                                {
                                    if (j <= i) continue;
                                    if ((points[i] - points[j]).Length <= snapM) Union(i, j);
                                }
                            }
                }
                Color ColorForRoot(int root)
                {
                    int hue = (int)((uint)(root * 2654435761) % 360);   // Knuth multiplicative hash -> hue
                    return HsvToColor(hue, 0.68, 0.82);
                }

                double minX = segs.Min(s => Math.Min(s.A.X, s.B.X)), maxX = segs.Max(s => Math.Max(s.A.X, s.B.X));
                double minY = segs.Min(s => Math.Min(s.A.Y, s.B.Y)), maxY = segs.Max(s => Math.Max(s.A.Y, s.B.Y));
                double minZ = segs.Min(s => Math.Min(s.A.Z, s.B.Z)), maxZ = segs.Max(s => Math.Max(s.A.Z, s.B.Z));
                var target = new Vec3((minX + maxX) / 2, (minY + maxY) / 2, (minZ + maxZ) / 2);
                double span = Math.Max(Math.Max(maxX - minX, maxY - minY), Math.Max(maxZ - minZ, 5));

                void DrawPanel(int ox, double yaw, double pitch)
                {
                    var cam = new OrbitCamera3D { YawDeg = yaw, PitchDeg = pitch, Target = target, Scale = h * 0.35 / span };
                    var proj = cam.BuildProjector(panelWidth, h);
                    using var border = new Pen(Color.LightGray);
                    g.DrawRectangle(border, ox, 0, panelWidth - 1, h - 1);
                    for (int ei = 0; ei < segs.Count; ei++)
                    {
                        var (a, b) = segs[ei];
                        var color = ColorForRoot(Find(edgeIdx[ei].A));
                        using var pen = new Pen(color, 1.6f);
                        var pa = proj.Project(a).Screen;
                        var pb = proj.Project(b).Screen;
                        g.DrawLine(pen, ox + pa.X, pa.Y, ox + pb.X, pb.Y);
                    }
                }
                DrawPanel(0, 0, 89);                    // top-down (near-vertical look-down)
                DrawPanel(panelWidth + 8, 45, 28);       // isometric, same default angle PointCloudForm/WorldMapForm open on
            }
            bmp.Save(path, System.Drawing.Imaging.ImageFormat.Png);
            return segs.Count;
        }

        static Color HsvToColor(double hueDeg, double sat, double val)
        {
            double c = val * sat, x = c * (1 - Math.Abs(hueDeg / 60.0 % 2 - 1)), m = val - c;
            (double r, double gg, double b) = ((int)(hueDeg / 60) % 6) switch
            {
                0 => (c, x, 0.0), 1 => (x, c, 0.0), 2 => (0.0, c, x),
                3 => (0.0, x, c), 4 => (x, 0.0, c), _ => (c, 0.0, x),
            };
            return Color.FromArgb((int)((r + m) * 255), (int)((gg + m) * 255), (int)((b + m) * 255));
        }

        // World-space AR floor grid - draws the ACTUAL visible ground footprint this frame, not a
        // fixed-size square around the drone. A fixed square (the original design) runs out of
        // coverage once tilt gets shallow enough that the camera looks well beyond it, and because
        // heading is rarely perfectly aligned with the grid's N/S axis, one side runs out a hair
        // before the other - the "left vanishes at -64, the other at -63" bug. Growing the square to
        // match what's visible doesn't work either: it walks straight into the SAME near-horizon
        // numerical instability the Lines starburst fix exists for.
        //
        // The actual fix: cast a ray through each of the frame's four CORNERS, ground-cast it (or, if
        // it points above the horizon - the horizon sits inside the frame at shallow tilts - project
        // it out to maxDistM along its own azimuth instead), and take the bounding box of those four
        // points. That box is bounded by construction (nothing ever exceeds maxDistM) and always
        // matches what's actually in frame, whatever the tilt/altitude/FOV combination. Grid lines sit
        // at fixed, absolute NED multiples of spacingM - a grid painted on the ground doesn't move
        // when the camera does; only which part of it is visible changes.
        //
        // Two colours, red + a vivid blue (NOT green - green all but disappears against grass) so the
        // two orientations read apart from each other and from typical outdoor scenery. Each line is
        // labeled with its actual distance from the drone via the same FmtDist the crosshair
        // rangefinder uses, so the overlay doubles as a measurable check against real scene features.
        void DrawWorldGrid(Graphics g, CameraModel cam, int ox, int oy, int frameW, int frameH, double spacingM, double maxDistM)
        {
            double groundZ = _pointCloud.GroundZ;

            Vec3 Corner(double u, double v)
            {
                if (cam.GroundPoint(u, v, groundZ, maxDistM) is { } hit) return hit;
                var ray = cam.Ray(u, v);
                double horizLen = Math.Sqrt(ray.Dir.X * ray.Dir.X + ray.Dir.Y * ray.Dir.Y);
                if (horizLen < 1e-6) return new Vec3(ray.Origin.X, ray.Origin.Y, groundZ);
                double scale = maxDistM / horizLen;
                return new Vec3(ray.Origin.X + ray.Dir.X * scale, ray.Origin.Y + ray.Dir.Y * scale, groundZ);
            }

            var c00 = Corner(0, 0); var c10 = Corner(frameW, 0);
            var c01 = Corner(0, frameH); var c11 = Corner(frameW, frameH);
            double minX = Math.Min(Math.Min(c00.X, c10.X), Math.Min(c01.X, c11.X));
            double maxX = Math.Max(Math.Max(c00.X, c10.X), Math.Max(c01.X, c11.X));
            double minY = Math.Min(Math.Min(c00.Y, c10.Y), Math.Min(c01.Y, c11.Y));
            double maxY = Math.Max(Math.Max(c00.Y, c10.Y), Math.Max(c01.Y, c11.Y));
            minX = Math.Min(minX, _droneX); maxX = Math.Max(maxX, _droneX);
            minY = Math.Min(minY, _droneY); maxY = Math.Max(maxY, _droneY);

            using var northPen = new Pen(Color.FromArgb(235, 235, 60, 60), 1.4f);    // lines of constant east, running north/south
            using var eastPen = new Pen(Color.FromArgb(235, 40, 120, 255), 1.4f);    // lines of constant north, running east/west - vivid blue, not green
            using var originPen = new Pen(Color.FromArgb(245, 255, 210, 70), 2.2f);  // same yellow as the crosshair readout, so "this is 0,0" is obvious
            using var font = new Font("Consolas", 8f, FontStyle.Bold);
            using var northTextBrush = new SolidBrush(Color.FromArgb(240, 255, 150, 150));
            using var eastTextBrush = new SolidBrush(Color.FromArgb(240, 150, 195, 255));
            using var textBg = new SolidBrush(Color.FromArgb(150, 0, 0, 0));

            // Phase-lock the lattice to the drone's OWN current position rather than absolute NED
            // (0,0) - guarantees one line always passes exactly through the drone's X and one through
            // its Y, drawn in the crosshair's own yellow, so lining the nadir crosshair up on that
            // yellow intersection is a direct, at-a-glance camera-offset/pose sanity check.
            double gx0 = _droneX + Math.Ceiling((minX - _droneX) / spacingM) * spacingM;
            double gy0 = _droneY + Math.Ceiling((minY - _droneY) / spacingM) * spacingM;

            for (double gx = gx0; gx <= maxX; gx += spacingM)
            {
                bool isOrigin = Math.Abs(gx - _droneX) < spacingM * 1e-6;
                DrawGridLine(g, cam, isOrigin ? originPen : eastPen, ox, oy, new Vec3(gx, minY, groundZ), new Vec3(gx, maxY, groundZ));
                DrawGridLabel(g, cam, font, eastTextBrush, textBg, ox, oy, new Vec3(gx, _droneY, groundZ), FmtDist(Math.Abs(gx - _droneX)));
            }
            for (double gy = gy0; gy <= maxY; gy += spacingM)
            {
                bool isOrigin = Math.Abs(gy - _droneY) < spacingM * 1e-6;
                DrawGridLine(g, cam, isOrigin ? originPen : northPen, ox, oy, new Vec3(minX, gy, groundZ), new Vec3(maxX, gy, groundZ));
                DrawGridLabel(g, cam, font, northTextBrush, textBg, ox, oy, new Vec3(_droneX, gy, groundZ), FmtDist(Math.Abs(gy - _droneY)));
            }
        }

        // Clips (a,b) to the visible (in-front-of-camera) portion before projecting, instead of
        // rejecting the whole segment when only one end is behind - ForwardDepth is linear in world
        // position, so the near-plane crossing is a plain linear interpolation between the two depths.
        static void DrawGridLine(Graphics g, CameraModel cam, Pen pen, int ox, int oy, Vec3 a, Vec3 b)
        {
            const double nearEps = 0.05;   // a little past Project's own 1e-6 cf cutoff, for numerical headroom
            double depthA = cam.ForwardDepth(a), depthB = cam.ForwardDepth(b);
            if (depthA <= nearEps && depthB <= nearEps) return;   // whole segment behind the camera
            if (depthA <= nearEps) a = a + (b - a) * ((nearEps - depthA) / (depthB - depthA));
            else if (depthB <= nearEps) b = a + (b - a) * ((nearEps - depthA) / (depthB - depthA));

            if (cam.Project(a) is not { } pa || cam.Project(b) is not { } pb) return;
            // Defensive clamp - an extreme projected coordinate (a line nearly edge-on to the camera)
            // can occasionally produce values GDI+ doesn't handle gracefully.
            if (MathF.Abs(pa.X) > 20000 || MathF.Abs(pa.Y) > 20000 || MathF.Abs(pb.X) > 20000 || MathF.Abs(pb.Y) > 20000) return;
            g.DrawLine(pen, ox + pa.X, oy + pa.Y, ox + pb.X, oy + pb.Y);
        }

        // Labels one grid line at the point closest to the drone's own position (i.e. straight out to
        // the side/ahead, not off at the far end of the line) with its real, unsnapped distance.
        static void DrawGridLabel(Graphics g, CameraModel cam, Font font, Brush textBrush, Brush bg, int ox, int oy, Vec3 worldPt, string text)
        {
            if (cam.ForwardDepth(worldPt) <= 0.5) return;   // behind or right at the camera
            if (cam.Project(worldPt) is not { } p) return;
            if (MathF.Abs(p.X) > 20000 || MathF.Abs(p.Y) > 20000) return;
            float sx = ox + p.X, sy = oy + p.Y;
            var sz = g.MeasureString(text, font);
            g.FillRectangle(bg, sx - sz.Width / 2f - 2, sy - sz.Height / 2f - 1, sz.Width + 4, sz.Height + 2);
            g.DrawString(text, font, textBrush, sx - sz.Width / 2f, sy - sz.Height / 2f);
        }

        // Static cross + outer ring always visible; a bright inner ring only appears when "locked"
        // (see the call site) - the closest a plain 2D camera gets to the underwater-ROV twin-laser
        // trick of visually confirming exactly what you're lined up on before you commit a reading.
        static void DrawCrosshair(Graphics g, float cx, float cy, bool locked, string? rangeLabel = null, string? horizLabel = null)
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
            // Laser-rangefinder distance to the ground hit, just below the reticle. Only present when the
            // boresight actually reaches the ground (angled down) - at/above the horizon there's no hit.
            // horizLabel (when given) is the horizontal-only companion - the number that's directly
            // comparable to World Grid's own labels, which carry no altitude component.
            if (rangeLabel is { } s)
            {
                using var f = new Font("Consolas", 9f, FontStyle.Bold);
                string? line2 = horizLabel is { } h ? $"{h} horiz" : null;
                var sz1 = g.MeasureString(s, f);
                var sz2 = line2 != null ? g.MeasureString(line2, f) : SizeF.Empty;
                float boxW = MathF.Max(sz1.Width, sz2.Width) + 6;
                float boxH = sz1.Height + (line2 != null ? sz2.Height : 0) + 2;
                using var bg = new SolidBrush(Color.FromArgb(150, 0, 0, 0));
                g.FillRectangle(bg, cx - boxW / 2f, cy + outerR + 4, boxW, boxH);
                using var fb = new SolidBrush(Color.FromArgb(255, 210, 70));
                g.DrawString(s, f, fb, cx - sz1.Width / 2f, cy + outerR + 5);
                if (line2 != null)
                {
                    using var fb2 = new SolidBrush(Color.FromArgb(230, 190, 220, 255));
                    g.DrawString(line2, f, fb2, cx - sz2.Width / 2f, cy + outerR + 5 + sz1.Height);
                }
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

        // Draws two world-anchored references onto the live frame (offset (ox,oy) = where _baseFrame sits):
        //   * a RED ground crosshair a fixed distance straight ahead of the nose - a rangefinder mark that
        //     slides with the drone and shows how far "GroundReticleDistM metres ahead" actually is;
        //   * a GREEN "laser" line from the drone's nadir to where the camera boresight meets the ground,
        //     with the aim point dotted and its slant range labelled - literally where the camera is looking.
        // Both are projected through a CameraModel built from the current pose at _baseFrame's resolution.
        // A short vertical "stake" standing on the ground at groundPt (NED, z=0), projected through cam.
        // Up is -Z in NED. Makes the crosshair's ground position readable even when it sits behind/on an
        // object (the boresight is flat-ground-projected, so with an elevated object the stake stands
        // where the beam WOULD reach the ground).
        void DrawGroundStake(Graphics g, CameraModel cam, Vec3 groundPt, int ox, int oy)
        {
            const double stakeH = 2.0;   // metres tall
            if (cam.Project(groundPt) is not { } b || cam.Project(new Vec3(groundPt.X, groundPt.Y, groundPt.Z - stakeH)) is not { } t) return;
            using var pen = new Pen(Color.FromArgb(235, 255, 210, 40), 2f);
            g.DrawLine(pen, ox + b.X, oy + b.Y, ox + t.X, oy + t.Y);
            using var cap = new SolidBrush(Color.FromArgb(235, 255, 210, 40));
            g.FillEllipse(cap, ox + b.X - 3, oy + b.Y - 3, 6, 6);   // base dot = the actual ground point
        }

        void DrawLookOverlays(Graphics g, int ox, int oy)
        {
            if (_baseFrame == null) return;
            var cam = CameraModel.Build(_droneX, _droneY, _droneAltM, _yawDeg, _pitchDeg, _rollDeg,
                _cameraTiltRad, CameraOffsetX, CameraOffsetZ, _cameraFovDeg, _baseFrame.Width, _baseFrame.Height);
            bool InFrame(PointF p) => p.X >= 0 && p.Y >= 0 && p.X <= _baseFrame.Width && p.Y <= _baseFrame.Height;

            // Boresight "laser": nadir -> ground aim point.
            if (RayGeometry3D.IntersectGround(new Ray3D(cam.Origin, cam.Forward), _pointCloud.GroundZ, _pointCloud.MaxGroundRangeM) is { } aim
                && cam.Project(aim) is { } tp)
            {
                if (cam.Project(new Vec3(_droneX, _droneY, 0)) is { } np)
                {
                    using var laser = new Pen(Color.FromArgb(190, 0, 255, 90), 2f);
                    g.DrawLine(laser, ox + np.X, oy + np.Y, ox + tp.X, oy + tp.Y);
                }
                double range = (aim - cam.Origin).Length;
                using var dot = new SolidBrush(Color.FromArgb(230, 0, 255, 90));
                g.FillEllipse(dot, ox + tp.X - 4, oy + tp.Y - 4, 8, 8);
                using var f = new Font("Consolas", 8.5f, FontStyle.Bold);
                using var fb = new SolidBrush(Color.FromArgb(0, 255, 90));
                g.DrawString(FmtDist(range), f, fb, ox + tp.X + 7, oy + tp.Y - 6);
            }

            // Red reticle a set distance dead ahead on the ground.
            double yawRad = _yawDeg * Math.PI / 180.0;
            var ahead = new Vec3(_droneX + GroundReticleDistM * Math.Cos(yawRad), _droneY + GroundReticleDistM * Math.Sin(yawRad), 0);
            if (cam.Project(ahead) is { } ap && InFrame(ap))
            {
                using var pen = new Pen(Color.FromArgb(230, 255, 40, 40), 2f);
                const float a = 9f, gap = 4f;
                g.DrawLine(pen, ox + ap.X - a - gap, oy + ap.Y, ox + ap.X - gap, oy + ap.Y);
                g.DrawLine(pen, ox + ap.X + gap, oy + ap.Y, ox + ap.X + a + gap, oy + ap.Y);
                g.DrawLine(pen, ox + ap.X, oy + ap.Y - a - gap, ox + ap.X, oy + ap.Y - gap);
                g.DrawLine(pen, ox + ap.X, oy + ap.Y + gap, ox + ap.X, oy + ap.Y + a + gap);
                using var f = new Font("Consolas", 8.5f, FontStyle.Bold);
                using var fb = new SolidBrush(Color.FromArgb(255, 70, 70));
                g.DrawString(FmtDist(GroundReticleDistM), f, fb, ox + ap.X + a + 6, oy + ap.Y - 6);
            }
        }

        // Small north-up top-down map in the video's top-right corner: current position (centre),
        // a faint trail of where it's been (_miniMapTrail), and a heading arrow - "as if it were a
        // real-world compass/radar", not a projection through the camera like every other overlay in
        // this file. Scale auto-fits to whatever the trail currently spans (clamped so a stationary
        // drone doesn't zoom in on nothing and a long cross-country flight doesn't shrink to a dot).
        const int MiniMapSize = 128, MiniMapMargin = 10;
        void DrawMiniMap(Graphics g, int ox, int oy, int frameW, int frameH)
        {
            var rect = new Rectangle(ox + frameW - MiniMapSize - MiniMapMargin, oy + MiniMapMargin, MiniMapSize, MiniMapSize);
            using (var bg = new SolidBrush(Color.FromArgb(175, 20, 24, 28))) g.FillRectangle(bg, rect);
            using (var border = new Pen(Color.FromArgb(150, 255, 255, 255), 1f)) g.DrawRectangle(border, rect);

            double halfSpanM = 8;   // metres from centre to the box edge, before the floor/ceiling clamp
            foreach (var (tx, ty) in _miniMapTrail)
                halfSpanM = Math.Max(halfSpanM, Math.Max(Math.Abs(tx - _droneX), Math.Abs(ty - _droneY)) * 1.15);
            halfSpanM = Math.Clamp(halfSpanM, 5, 200);
            float scale = (MiniMapSize / 2f - 10f) / (float)halfSpanM;   // px per metre
            float cx = rect.X + MiniMapSize / 2f, cy = rect.Y + MiniMapSize / 2f;
            // North-up: +X (north) is screen "up" (so subtract, screen Y grows downward), +Y (east) is
            // screen "right" - same compass convention Ray2D/AzimuthDeg already use everywhere else.
            PointF Proj(double wx, double wy) => new(cx + (float)((wy - _droneY) * scale), cy - (float)((wx - _droneX) * scale));

            if (_miniMapTrail.Count > 1)
            {
                using var trailPen = new Pen(Color.FromArgb(150, 90, 170, 255), 1.4f);
                var pts = _miniMapTrail.Select(p => Proj(p.X, p.Y)).ToArray();
                g.DrawLines(trailPen, pts);
            }

            using (var f = new Font("Consolas", 7.5f, FontStyle.Bold))
            using (var nb = new SolidBrush(Color.FromArgb(200, 255, 120, 120)))
                g.DrawString("N", f, nb, cx - 4, rect.Y + 2);

            // Heading arrow - a filled triangle, angle = yaw directly since the map is already north-up.
            double yawRad = _yawDeg * Math.PI / 180.0;
            const float tipLen = 10f, backLen = 5.5f, backSpreadRad = 2.5f;
            PointF ArrowPt(double angleRad, float len) => new(cx + (float)(Math.Sin(angleRad) * len), cy - (float)(Math.Cos(angleRad) * len));
            var tri = new[] { ArrowPt(yawRad, tipLen), ArrowPt(yawRad + backSpreadRad, backLen), ArrowPt(yawRad - backSpreadRad, backLen) };
            using (var arrowBrush = new SolidBrush(Color.FromArgb(235, 255, 210, 70)))
                g.FillPolygon(arrowBrush, tri);

            using (var f2 = new Font("Consolas", 7f))
            using (var sb2 = new SolidBrush(Color.FromArgb(190, 210, 210, 210)))
                g.DrawString(FmtDist(halfSpanM), f2, sb2, rect.X + 3, rect.Bottom - 13);
        }

        // Scores the vision cloud against reality: finds the level actor nearest the locked target's
        // vision estimate (bounded getpose sweep, backgrounded so it never stalls the UI) and reports how
        // far off we were. Needs a locked target (Space) and AirSim running.
        void QueryGroundTruth()
        {
            if (_scanTarget is not { } tgt) { _lblSurvey.Text = "Ground truth: lock a target first (aim + Space)."; return; }
            _lblSurvey.Text = "Ground truth: scanning actors...";
            Task.Run(() =>
            {
                try
                {
                    var names = _client.SimListSceneObjects(".*");
                    string bestName = ""; double bestD = double.MaxValue; (double X, double Y, double Z) best = default;
                    int probed = 0;
                    foreach (var n in names)
                    {
                        if (probed++ > 1200) break;                 // bound the per-actor getpose sweep
                        if (_client.SimGetObjectPose(n) is not { } gp) continue;
                        double d = Math.Sqrt((gp.X - tgt.X) * (gp.X - tgt.X) + (gp.Y - tgt.Y) * (gp.Y - tgt.Y));
                        if (d < bestD) { bestD = d; bestName = n; best = gp; }
                    }
                    string msg = bestName.Length == 0
                        ? "Ground truth: no actor poses returned."
                        : $"Truth '{bestName}' ({best.X:F1},{best.Y:F1}) vs vision ({tgt.X:F1},{tgt.Y:F1}) = off by {FmtDist(bestD)}";
                    UiInvoke(() => _lblSurvey.Text = msg);
                }
                catch (Exception ex) { UiInvoke(() => _lblSurvey.Text = "Ground truth failed: " + ex.Message); }
            });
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

        // Takeoff/Sticks additionally require _armed - connecting alone shouldn't make them clickable.
        // The Arm click handler re-applies that half of the gate whenever _armed itself changes.
        void SetFlightButtonsEnabled(bool enabled)
        {
            _btnApiControl.Enabled = _btnArm.Enabled = _btnLand.Enabled = _btnHover.Enabled = enabled;
            _btnTakeoff.Enabled = _btnSticksLive.Enabled = enabled && _armed;
        }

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

        // Opens (or focuses) the single shared AnalysisWorkspaceForm and jumps to one pane maximized -
        // Map/3D View/Cloud View/Waypoints all route here now instead of each popping its own window.
        void ShowWorkspace(int paneIndex)
        {
            if (_workspace == null || _workspace.IsDisposed)
                _workspace = new AnalysisWorkspaceForm(_triangulation, _pointCloud, _denseSceneCloud, _lineCloud3D, _waypoints, w => StartAlign(w.X, w.Y, w.Number));
            _workspace.Show();
            _workspace.SetMaximized(paneIndex);
            _workspace.Focus();
        }

        // Deterministic class id from a label so the point cloud can key voxels per-class. Stable within
        // a session and independent of .NET's randomized string hashing. (The seg detector supplies a
        // real COCO class id later; the box feed only has the label string.)
        static int StableClassId(string label)
        {
            int h = 17;
            foreach (char c in label) h = h * 31 + c;
            return h;
        }

        // --- Animal class-flicker canonicalization -------------------------------------------------
        // Generalizes an earlier hardcoded diagnostic (a fixed 3-class allowlist that always force-
        // canonicalized and always dropped everything else) into the two independent, optional toggles
        // declared next to _chkUnifyAnimals above: on an ambiguous real object (a statue, a park bench)
        // the detector flickers between several classes frame to frame, which otherwise fragments one
        // physical object into separate per-class ghost points. Reuses SceneManagerForm's Animals
        // taxonomy as the one source of truth for "what counts as an animal" rather than keeping a
        // second, driftable copy. Returns false to mean "drop this detection" (only possible when
        // Animals-only is checked and this isn't one); true otherwise, with outLabel/outClassId set to
        // either the unified "animal" identity or the label as detected.
        const string UnifiedAnimalLabel = "animal";
        static bool IsAnimalLabel(string label) =>
            SceneManagerForm.Categories["Animals"].Any(k => label.Contains(k, StringComparison.OrdinalIgnoreCase));
        bool ClassifyDetection(string label, out string outLabel, out int outClassId)
        {
            bool isAnimal = IsAnimalLabel(label);
            if (_chkAnimalsOnly.Checked && !isAnimal) { outLabel = label; outClassId = 0; return false; }
            if (_chkUnifyAnimals.Checked && isAnimal) { outLabel = UnifiedAnimalLabel; outClassId = StableClassId(UnifiedAnimalLabel); return true; }
            outLabel = label; outClassId = StableClassId(label);
            return true;
        }

        // Populate the seg-model picker from any *.onnx in models/ whose name contains "seg". Lets the
        // user drop in v5/v8/v11/v12 seg exports and switch between them live.
        void DiscoverSegModels()
        {
            _segModelPaths.Clear();
            _cboSegModel.Items.Clear();
            try
            {
                var dir = Path.Combine(AppContext.BaseDirectory, "models");
                if (Directory.Exists(dir))
                    foreach (var f in Directory.EnumerateFiles(dir, "*.onnx")
                                 .Where(f => Path.GetFileName(f).Contains("seg", StringComparison.OrdinalIgnoreCase))
                                 .OrderBy(f => f, StringComparer.OrdinalIgnoreCase))
                    {
                        _segModelPaths.Add(f);
                        _cboSegModel.Items.Add(Path.GetFileNameWithoutExtension(f));
                    }
            }
            catch { /* discovery is best-effort */ }
            if (_cboSegModel.Items.Count > 0) { _cboSegModel.SelectedIndex = 0; _selectedSegModelPath = _segModelPaths[0]; }
            else _cboSegModel.Items.Add("(no seg model)");
        }

        // Lazily load the picked seg model. Returns whether a usable detector is ready. A missing/failed
        // model is remembered (_segTriedLoad) so it isn't retried every 30 ms until the picker changes.
        bool EnsureSeg()
        {
            if (_seg != null) return true;
            if (_segTriedLoad) return false;
            _segTriedLoad = true;
            if (_selectedSegModelPath == null || !File.Exists(_selectedSegModelPath))
            {
                UiInvoke(() => _detectLog.Text = "Cloud: no *-seg.onnx model in models/ - drop one in, then reopen the tab.");
                return false;
            }
            try { _seg = new YoloSegDetector(_selectedSegModelPath); return true; }
            catch (Exception ex) { UiInvoke(() => _detectLog.Text = $"Seg model load failed - {ex.Message}"); return false; }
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
                _tip.SetToolTip(_btnApiControl, "Enable API Control - enableApiControl(true), required before armDisarm/MoveByStick will do anything.");
                _tip.SetToolTip(_btnArm, "Arm - armDisarm, AirSim has no stick arm-gesture like the real drone, this is the only arm lever.");
                _tip.SetToolTip(_btnSticksLive, "Sticks: OFF - gates the ~33Hz moveByRollPitchYawrateThrottle loop, same safety-gate idea as Form1's \"Enable flight commands\".");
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
                        if (_recordingFlight) SampleFlightRecordingTick(now);

                        // NED: climbing is negative vz, hence the negation on throttle (positive = stick pushed up = climb).
                        // Trim is added AFTER the expo curve on purpose - see _sldPitchTrim. Clamped so
                        // trim can't push the commanded speed past full deflection.
                        // Autopilot loops set velocity fractions directly; only human stick input gets the
                        // expo softening (see _autopilotDirect).
                        bool direct = _autopilotDirect;
                        float pIn = direct ? _pitch : Expo(_pitch);
                        float rIn = direct ? _roll : Expo(_roll);
                        float tIn = direct ? _throttle : Expo(_throttle);
                        float yIn = direct ? _yaw : Expo(_yaw);
                        // Idle horizontal-position hold - same "wait for the real stop, not just the
                        // stick" pattern as the altitude hold below, gated on measured ground speed
                        // (not our own commanded _curVx/_curVy, which eases toward zero on its own
                        // schedule and would say "stopped" well before the airframe actually has).
                        float targetVx, targetVy;
                        if (!direct && Math.Abs(_pitch) < AltHoldStickDeadzone && Math.Abs(_roll) < AltHoldStickDeadzone && _droneHorizSpeedMps < PosHoldSettleSpeedMps)
                        {
                            if (!_posHoldActive) { _posHoldActive = true; _posHoldTargetX = _droneX; _posHoldTargetY = _droneY; }
                            var (holdPitch, holdRoll) = HorizontalHoldStick(_posHoldTargetX, _posHoldTargetY);
                            targetVx = holdPitch * _maxHorizSpeed;
                            targetVy = holdRoll * _maxHorizSpeed;
                        }
                        else
                        {
                            _posHoldActive = false;
                            targetVx = Math.Clamp(pIn + _pitchTrim, -1f, 1f) * _maxHorizSpeed;
                            targetVy = Math.Clamp(rIn + _rollTrim, -1f, 1f) * _maxHorizSpeed;
                        }

                        // Idle yaw/heading hold - same pattern, gated on the differenced (wraparound-
                        // safe) measured yaw rate rather than the stick or our own commanded _curYawRate.
                        float targetYawRate;
                        if (!direct && Math.Abs(_yaw) < AltHoldStickDeadzone && Math.Abs(_droneYawRateDegPerSec) < YawHoldSettleDegPerSec)
                        {
                            if (!_yawHoldActive) { _yawHoldActive = true; _yawHoldTargetDeg = _yawDeg; }
                            targetYawRate = YawHoldRate(_yawHoldTargetDeg) * _maxYawRateDeg;
                        }
                        else
                        {
                            _yawHoldActive = false;
                            targetYawRate = yIn * _maxYawRateDeg;
                        }

                        // Idle altitude hold - see AltHoldStickDeadzone/AltHoldSettleVzMps's own doc
                        // comment. Only during plain manual flight: an autopilot loop (direct=true)
                        // already owns the throttle axis via its own AltitudeHoldThrottle call, and must
                        // not be fought here. Gated on the REAL measured climb rate settling, not just
                        // the stick reaching centre - while it's still coasting from momentum/SimpleFlight's
                        // own deceleration lag, this falls through to the plain manual branch below,
                        // which asks for vz=0 same as always (tIn is already ~0 with the stick centred)
                        // and just lets it coast to an actual stop before the hold captures anything.
                        float targetVz;
                        if (!direct && Math.Abs(_throttle) < AltHoldStickDeadzone && Math.Abs(_droneVzMps) < AltHoldSettleVzMps)
                        {
                            if (!_altHoldActive) { _altHoldActive = true; _altHoldTargetM = _droneAltM; }
                            targetVz = -AltitudeHoldThrottle(_altHoldTargetM) * _maxVerticalSpeed;
                        }
                        else
                        {
                            _altHoldActive = false;
                            targetVz = -tIn * _maxVerticalSpeed;
                        }

                        // Added to the setpoint, deliberately OUTSIDE the stick clamp above - wind can
                        // legitimately carry the aircraft faster than its own commanded top speed, and
                        // it must survive the sticks being centred. Note this means centring the sticks
                        // no longer stops the drone dead once wind is dialled in: it drifts downwind
                        // until corrected, which is the entire point.
                        var (windBx, windBy) = WindInBodyFrame();
                        targetVx += windBx;
                        targetVy += windBy;

                        // alphaUp is what the Tilt slider scales; alphaDown is what the Stop smoothness
                        // slider scales (100% default = today's exact prior behaviour).
                        float alphaUp = 1f - MathF.Exp(-dt / SmoothingTau());
                        float alphaDown = 1f - MathF.Exp(-dt / DecelTau());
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
                        // this idle gap next time the branch above runs. Also drop every idle hold so
                        // re-engaging recaptures wherever the drone actually is then, not a target from
                        // before this gap.
                        _curVx = _curVy = _curVz = _curYawRate = 0;
                        _altHoldActive = false;
                        _posHoldActive = false;
                        _yawHoldActive = false;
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

        // Down-tilt that keeps the camera framed on the orbit centre at the given radius/altitude - the
        // one formula StartOrbitScan and the orbit wizard's live preview both use, so the preview never
        // drifts from what a real orbit will actually set.
        internal static int ComputeOrbitTiltDeg(float altM, float radiusM) =>
            -(int)Math.Round(Math.Atan2(altM, radiusM) * 180.0 / Math.PI);

        // Automated orbit scan. Sets up the target lock + camera framing, then flies a circle around the
        // object while RunSegFrame captures it. Same cancellation contract as AlignLoop: touch a stick and
        // it aborts. Runs on the UI thread (button click) so the PerformClick/slider calls are safe.
        void StartOrbitScan()
        {
            if (!_client.Connected) { _lblSurvey.Text = "Orbit: no telemetry yet"; return; }
            if (!_armed || !_sticksLive) { _lblSurvey.Text = "Orbit: Arm + turn Sticks: ON first"; return; }
            if (_droneAltM < 0.5f) { _lblSurvey.Text = "Orbit: take off first (need some altitude)"; return; }
            if (_orbiting) { StopOrbit("Orbit scan aborted"); return; }

            // Centre = the locked target if we have one, else the point directly below the drone now
            // (fly over the object with the bottom camera, then hit Scan - that nadir IS the object).
            (double X, double Y) centre = _scanTarget is { } t ? (t.X, t.Y) : (_droneX, _droneY);
            if (_scanTarget is null) { _scanTarget = new ScanTarget(centre.X, centre.Y, 900, "target", null, null); ClearCarveBuffer(); }
            _orbitCenterX = (float)centre.X; _orbitCenterY = (float)centre.Y;
            _orbitSwept = 0; _orbitLastAngle = double.NaN; _orbitReachedRadius = false;
            _orbitStartSec = _controlSw.Elapsed.TotalSeconds;

            if (_bottomCam) _btnBottomCam.PerformClick();                 // side-on view, not nadir
            // Remember the tilt as it stood right before the orbit takes it over (StopOrbit puts it
            // back) - captured AFTER the bottom-cam toggle-off above so this is the "normal" tilt, not a
            // bottom-cam one. The auto-computed down-angle below is still calculated, not hardcoded -
            // only the "restore it afterward" step was missing.
            _tiltBeforeOrbit = _sldCameraTilt.Value;
            int tiltDeg = ComputeOrbitTiltDeg(_orbitAltM, _orbitRadiusM);
            _sldCameraTilt.Value = Math.Clamp(tiltDeg, _sldCameraTilt.Minimum, _sldCameraTilt.Maximum);
            if (!_cloudEnabled) _btnCloud.PerformClick();                 // ensure RunSegFrame is capturing
            _aligning = false;                                           // don't let align fight the orbit
            _autopilotDirect = true;                                     // command velocity straight, no expo
            _orbiting = true;
            _lblSurvey.Text = $"Orbit scan: R={_orbitRadiusM:F0}m H={_orbitAltM:F0}m, locked '{_scanTarget?.Label}'. Grab a stick to abort.";
        }

        // Persist the drone's current spot (NED + heading) so it survives restarts, and jump back to it.
        void SaveCurrentLocation()
        {
            if (!_client.Connected) { _lblSurvey.Text = "Save Loc: no telemetry yet."; return; }
            AppSettings.SavedX = _droneX; AppSettings.SavedY = _droneY;
            AppSettings.SavedZ = -_droneAltM; AppSettings.SavedYawDeg = _yawDeg;
            AppSettings.Save();
            _lblSurvey.Text = $"Saved location ({_droneX:F1}, {_droneY:F1}) alt {_droneAltM:F1} m, hdg {_yawDeg:F0}°.";
        }

        void GoToSavedLocation()
        {
            if (!_client.Connected) { _lblSurvey.Text = "Go Loc: no telemetry yet."; return; }
            if (!AppSettings.HasSavedLocation) { _lblSurvey.Text = "Go Loc: nothing saved yet - use Save Loc first."; return; }
            float sx = (float)AppSettings.SavedX!.Value, sy = (float)AppSettings.SavedY!.Value, sz = (float)AppSettings.SavedZ!.Value;
            float yaw = (float)((AppSettings.SavedYawDeg ?? 0) * Math.PI / 180.0);
            try
            {
                _client.SimSetVehiclePose(sx, sy, sz, yaw);
                _lblSurvey.Text = $"Jumped to saved location ({sx:F1}, {sy:F1}) alt {-sz:F1} m.";
            }
            catch (Exception ex) { _lblSurvey.Text = "Go Loc failed: " + ex.Message; }
        }

        void StopOrbit(string why)
        {
            _orbiting = false;
            _autopilotDirect = false;                                    // restore expo for the human sticks
            _pitch = 0f; _roll = 0f; _yaw = 0f; _throttle = 0f;          // hand back to position hold
            UiInvoke(() =>
            {
                _sldCameraTilt.Value = Math.Clamp(_tiltBeforeOrbit, _sldCameraTilt.Minimum, _sldCameraTilt.Maximum);
                _lblSurvey.Text = why;
            });
            var done = _onOrbitDone; _onOrbitDone = null;
            done?.Invoke(why);
        }

        async Task OrbitLoop(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    if (_orbiting && _client.Connected && _armed && _sticksLive)
                    {
                        if (_stickLeft.Dragging || _stickRight.Dragging) StopOrbit("Orbit aborted (manual stick input)");
                        else { DriveOrbit(); MaybeLiveCarve(); }
                    }
                    await Task.Delay(50, ct);
                }
            }
            catch (OperationCanceledException) { }
        }

        // One orbit control tick: constant tangential velocity + a gentle radial pull onto the set radius,
        // yaw slaved to face the centre, altitude held - all expressed as the same -1..1 stick fractions
        // AlignLoop uses, so ControlLoop's velocity smoothing carries it. Speed eases in over OrbitRampSec
        // so there's no lurch when it starts. Completes after OrbitTurns full revolutions.
        void DriveOrbit()
        {
            double cx = _orbitCenterX, cy = _orbitCenterY;
            double rx = _droneX - cx, ry = _droneY - cy;
            double r = Math.Sqrt(rx * rx + ry * ry);
            if (r < 0.5) { rx = 1; ry = 0; r = 1; }                       // avoid the singularity at the centre
            double radx = rx / r, rady = ry / r;                          // outward radial unit
            double tanx = -rady * _orbitDir, tany = radx * _orbitDir;     // tangential unit (travel direction)

            double err = r - _orbitRadiusM;                              // + = too far out
            // Phase 1 (fly to the ring): until the drone first reaches the target radius it moves purely
            // radially - no tangential - so it doesn't whip round the centre spiralling out (which read as
            // "multiple orbits"). Only once it's on the ring do we start circling AND counting the lap.
            if (!_orbitReachedRadius && Math.Abs(err) < 1.0) _orbitReachedRadius = true;

            double now = _controlSw.Elapsed.TotalSeconds;
            float ramp = (float)Math.Clamp((now - _orbitStartSec) / OrbitRampSec, 0.0, 1.0);
            double speed = _orbitReachedRadius ? _orbitSpeedMps * ramp : 0.0;
            double vRad = Math.Clamp(-OrbitRadialGain * err, -_orbitSpeedMps, _orbitSpeedMps);

            double vWorldX = tanx * speed + radx * vRad;
            double vWorldY = tany * speed + rady * vRad;

            double yawRad = _yawDeg * Math.PI / 180.0;
            double fwd = vWorldX * Math.Cos(yawRad) + vWorldY * Math.Sin(yawRad);
            double right = -vWorldX * Math.Sin(yawRad) + vWorldY * Math.Cos(yawRad);
            _pitch = (float)Math.Clamp(fwd / _maxHorizSpeed, -1.0, 1.0);
            _roll = (float)Math.Clamp(right / _maxHorizSpeed, -1.0, 1.0);

            // Yaw slaved to face the centre so the camera keeps the object framed. Feedforward the orbit's
            // own angular rate (the bearing to the centre sweeps at speed/radius) PLUS a strong
            // proportional term on the heading error - the old tiny gain produced ~4 deg/s when it needed
            // ~9 just to keep up, so the nose never turned. hErr is wrapped to +/-180.
            double desHeading = Math.Atan2(cy - _droneY, cx - _droneX) * 180.0 / Math.PI;
            double hErr = NormalizeDeg(desHeading - _yawDeg);
            double ffDeg = _orbitReachedRadius ? _orbitDir * (_orbitSpeedMps / Math.Max(_orbitRadiusM, 0.5)) * 180.0 / Math.PI : 0.0;
            double desiredYawRate = ffDeg + OrbitYawKp * hErr;
            _yaw = (float)Math.Clamp(desiredYawRate / Math.Max(1f, _maxYawRateDeg), -1.0, 1.0);

            // Hold altitude (positive throttle = climb, per ControlLoop's -Expo(_throttle) convention).
            _throttle = AltitudeHoldThrottle(_orbitAltM);

            // Count swept angle only while on the ring, then stop after a full loop. Resetting last-angle
            // to NaN off-ring means the first on-ring tick seeds cleanly with no bogus jump.
            double ang = Math.Atan2(ry, rx);
            if (_orbitReachedRadius && !double.IsNaN(_orbitLastAngle))
                _orbitSwept += NormalizeRad(ang - _orbitLastAngle) * _orbitDir;
            _orbitLastAngle = _orbitReachedRadius ? ang : double.NaN;
            if (_orbitSwept >= 2 * Math.PI * OrbitTurns) StopOrbit("Orbit scan complete - full loop captured.");
        }

        // Reproducible straight-line test pass - see the fields' own doc comment above for why this
        // exists (comparing changes fairly needs every test flight to start from and travel exactly the
        // same place, not "close enough"). Teleports to the saved Save Loc spot FIRST via the existing
        // GoToSavedLocation, so a re-run can't drift from wherever the drone happened to be left.
        void StartLinePass()
        {
            if (!_client.Connected) { _lblSurvey.Text = "Line Pass: no telemetry yet"; return; }
            if (!_armed || !_sticksLive) { _lblSurvey.Text = "Line Pass: Arm + turn Sticks: ON first"; return; }
            if (_linePassing) { StopLinePass("Line pass aborted"); return; }
            if (!AppSettings.HasSavedLocation) { _lblSurvey.Text = "Line Pass: no Save Loc yet - save a start point first."; return; }

            GoToSavedLocation();
            _lineStartX = _droneX; _lineStartY = _droneY; _lineStartAltM = _droneAltM;
            double headingRad = _lineHeadingDeg * Math.PI / 180.0;
            _lineDirX = (float)Math.Cos(headingRad); _lineDirY = (float)Math.Sin(headingRad);
            _linePassStartSec = _controlSw.Elapsed.TotalSeconds;

            if (_bottomCam) _btnBottomCam.PerformClick();   // forward view, not nadir
            // Deliberately NOT touching _sldCameraTilt here (unlike Orbit, which auto-computes a look-at
            // angle) - whatever tilt is currently set (e.g. pinned at 25 deg) holds for the whole pass,
            // which is the point: a fixed, known camera angle for a fair comparison across runs.
            if (!_cloudEnabled) _btnCloud.PerformClick();   // ensure RunSegFrame is capturing
            _aligning = false;
            _autopilotDirect = true;
            _linePassing = true;
            _lblSurvey.Text = $"Line pass: {_lineDistanceM:F0}m @ {_lineHeadingDeg:F0}°, {_lineSpeedMps:F1}m/s. Grab a stick to abort.";
        }

        void StopLinePass(string why)
        {
            _linePassing = false;
            _autopilotDirect = false;
            _pitch = 0f; _roll = 0f; _yaw = 0f; _throttle = 0f;
            UiInvoke(() => _lblSurvey.Text = why);
            var done = _onLinePassDone; _onLinePassDone = null;
            done?.Invoke(why);
        }

        async Task LinePassLoop(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    if (_linePassing && _client.Connected && _armed && _sticksLive)
                    {
                        if (_stickLeft.Dragging || _stickRight.Dragging) StopLinePass("Line pass aborted (manual stick input)");
                        else DriveLinePass();
                    }
                    await Task.Delay(50, ct);
                }
            }
            catch (OperationCanceledException) { }
        }

        // One line-pass control tick - same shape as DriveOrbit (constant eased-in speed along a fixed
        // direction instead of around a fixed centre), reusing the same gain constants since the role is
        // identical: OrbitRadialGain pulls back onto the line the way it pulls back onto the ring,
        // OrbitYawKp tracks the target heading the way it tracks facing the centre, OrbitAltGain holds
        // altitude, OrbitRampSec eases the start.
        void DriveLinePass()
        {
            double dx = _droneX - _lineStartX, dy = _droneY - _lineStartY;
            double progress = dx * _lineDirX + dy * _lineDirY;             // metres travelled along the heading
            double lateral = dx * -_lineDirY + dy * _lineDirX;             // signed perpendicular drift off the line

            double now = _controlSw.Elapsed.TotalSeconds;
            float ramp = (float)Math.Clamp((now - _linePassStartSec) / OrbitRampSec, 0.0, 1.0);
            double speed = _lineSpeedMps * ramp;
            double vLat = Math.Clamp(-OrbitRadialGain * lateral, -_lineSpeedMps, _lineSpeedMps);

            double vWorldX = _lineDirX * speed + -_lineDirY * vLat;
            double vWorldY = _lineDirY * speed + _lineDirX * vLat;

            double yawRad = _yawDeg * Math.PI / 180.0;
            double fwd = vWorldX * Math.Cos(yawRad) + vWorldY * Math.Sin(yawRad);
            double right = -vWorldX * Math.Sin(yawRad) + vWorldY * Math.Cos(yawRad);
            _pitch = (float)Math.Clamp(fwd / _maxHorizSpeed, -1.0, 1.0);
            _roll = (float)Math.Clamp(right / _maxHorizSpeed, -1.0, 1.0);

            // Nose points down the travel heading, same role as orbit's yaw-to-centre.
            double hErr = NormalizeDeg(_lineHeadingDeg - _yawDeg);
            _yaw = (float)Math.Clamp(OrbitYawKp * hErr / Math.Max(1f, _maxYawRateDeg), -1.0, 1.0);

            _throttle = AltitudeHoldThrottle(_lineStartAltM);

            if (progress >= _lineDistanceM) StopLinePass("Line pass complete - distance reached.");
        }

        // --- Flight recording / playback ------------------------------------------------------------
        void StartRecordingFlight()
        {
            if (!_client.Connected) { _lblFlightRecStatus.Text = "Record: no telemetry yet"; return; }
            if (!_armed || !_sticksLive) { _lblFlightRecStatus.Text = "Record: Arm + turn Sticks: ON first"; return; }
            _flightRecording = new FlightRecording { StartX = _droneX, StartY = _droneY, StartZ = -_droneAltM, StartYawDeg = _yawDeg };
            _flightRecordingPath = null;
            _flightRecordStartSec = _controlSw.Elapsed.TotalSeconds;
            _lastFlightRecordSampleSec = double.NegativeInfinity;
            _recordingFlight = true;
            _btnRecordFlight.Text = "⏹ Stop recording";
            SetActive(_btnRecordFlight, true);
            _lblFlightRecStatus.Text = "Recording - fly with the sticks now.";
        }

        void StopRecordingFlight()
        {
            _recordingFlight = false;
            _btnRecordFlight.Text = "⏺ Record flight";
            SetActive(_btnRecordFlight, false);
            int n = _flightRecording?.Samples.Count ?? 0;
            _lblFlightRecStatus.Text = n > 0
                ? $"Recorded {n} sample(s), {_flightRecording!.DurationSec:F1}s - Save to keep it."
                : "Recording stopped - no samples captured (were the sticks actually touched?).";
        }

        // Called from ControlLoop (see its own call site) - same thread, same tick, so this is just an
        // append, no locking needed; _flightRecording.Samples is only ever read back after recording has
        // fully stopped (Save, or handing it to playback/the sweep).
        void SampleFlightRecordingTick(double nowSec)
        {
            if (!_recordingFlight || _flightRecording == null) return;
            double relSec = nowSec - _flightRecordStartSec;
            if (relSec - _lastFlightRecordSampleSec < FlightRecordSampleIntervalSec) return;
            _lastFlightRecordSampleSec = relSec;
            _flightRecording.Samples.Add(new FlightSample(relSec, _pitch, _roll, _yaw, _throttle));
        }

        void StartFlightPlayback()
        {
            if (_flightRecording is not { Samples.Count: > 0 } rec) { _lblFlightRecStatus.Text = "Play: no recording loaded - record or load one first."; return; }
            if (!_client.Connected) { _lblFlightRecStatus.Text = "Play: no telemetry yet"; return; }
            if (!_armed || !_sticksLive) { _lblFlightRecStatus.Text = "Play: Arm + turn Sticks: ON first"; return; }
            try { _client.SimSetVehiclePose((float)rec.StartX, (float)rec.StartY, (float)rec.StartZ, (float)(rec.StartYawDeg * Math.PI / 180.0)); }
            catch (Exception ex) { _lblFlightRecStatus.Text = $"Play: couldn't teleport to start pose - {ex.Message}"; return; }
            _aligning = false;
            _flightPlaybackIdx = 0;
            _flightPlaybackStartSec = _controlSw.Elapsed.TotalSeconds;
            _flightPlaying = true;
            _btnPlayFlight.Text = "⏹ Stop playback";
            SetActive(_btnPlayFlight, true);
            _lblFlightRecStatus.Text = $"Playing back ({rec.Samples.Count} samples, {rec.DurationSec:F1}s)...";
        }

        void StopFlightPlayback(string why)
        {
            _flightPlaying = false;
            _pitch = 0f; _roll = 0f; _yaw = 0f; _throttle = 0f;
            UiInvoke(() =>
            {
                _btnPlayFlight.Text = "▶ Play flight";
                SetActive(_btnPlayFlight, false);
                _lblFlightRecStatus.Text = why;
            });
            var done = _onFlightPlaybackDone; _onFlightPlaybackDone = null;
            done?.Invoke(why);
        }

        async Task FlightPlaybackLoop(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    if (_flightPlaying && _client.Connected && _armed && _sticksLive)
                    {
                        if (_stickLeft.Dragging || _stickRight.Dragging) StopFlightPlayback("Playback aborted (manual stick input)");
                        else DriveFlightPlayback();
                    }
                    await Task.Delay(20, ct);   // finer than the other autopilot loops' 50ms - stick data can change quickly
                }
            }
            catch (OperationCanceledException) { }
        }

        // Deliberately does NOT set _autopilotDirect - see the field block's own doc comment. Writing
        // the recorded RAW stick values straight into _pitch/_roll/_yaw/_throttle and letting
        // ControlLoop's normal expo/smoothing/idle-hold pipeline process them (exactly as it would for
        // a live human stick) is what makes playback reproduce the ORIGINAL flight's behaviour rather
        // than re-interpreting it as an autopilot velocity setpoint.
        void DriveFlightPlayback()
        {
            var rec = _flightRecording;
            if (rec is not { Samples.Count: > 0 })
            {
                StopFlightPlayback("Playback: recording is empty.");
                return;
            }
            double relSec = _controlSw.Elapsed.TotalSeconds - _flightPlaybackStartSec;
            if (relSec >= rec.DurationSec)
            {
                StopFlightPlayback("Playback complete - end of recording reached.");
                return;
            }
            // Forward-only scan from the last index - samples are in recorded order and relSec only
            // increases, so this is O(1) amortised instead of a binary/linear search from the start.
            while (_flightPlaybackIdx < rec.Samples.Count - 1 && rec.Samples[_flightPlaybackIdx + 1].TSec <= relSec)
                _flightPlaybackIdx++;
            var s = rec.Samples[_flightPlaybackIdx];
            _pitch = s.Pitch; _roll = s.Roll; _yaw = s.Yaw; _throttle = s.Throttle;
        }

        void SaveFlightRecording()
        {
            if (_flightRecording is not { Samples.Count: > 0 })
            { _lblFlightRecStatus.Text = "Save: nothing recorded/loaded yet."; return; }
            using var dlg = new SaveFileDialog
            {
                Filter = "Flight recording (*.csv)|*.csv",
                InitialDirectory = FlightRecordingsFolder,
                FileName = $"flight_{DateTime.Now:yyyyMMdd_HHmmss}.csv"
            };
            if (dlg.ShowDialog(this) != DialogResult.OK) return;
            try
            {
                _flightRecording.Save(dlg.FileName);
                _flightRecordingPath = dlg.FileName;
                _lblFlightRecStatus.Text = $"Saved {Path.GetFileName(dlg.FileName)}.";
            }
            catch (Exception ex) { _lblFlightRecStatus.Text = $"Save failed: {ex.Message}"; }
        }

        void LoadFlightRecording()
        {
            using var dlg = new OpenFileDialog { Filter = "Flight recording (*.csv)|*.csv", InitialDirectory = FlightRecordingsFolder };
            if (dlg.ShowDialog(this) != DialogResult.OK) return;
            try
            {
                var rec = FlightRecording.Load(dlg.FileName);
                if (rec.Samples.Count == 0) { _lblFlightRecStatus.Text = $"Load: {Path.GetFileName(dlg.FileName)} has no samples."; return; }
                _flightRecording = rec;
                _flightRecordingPath = dlg.FileName;
                _lblFlightRecStatus.Text = $"Loaded {Path.GetFileName(dlg.FileName)} ({rec.Samples.Count} samples, {rec.DurationSec:F1}s).";
            }
            catch (Exception ex) { _lblFlightRecStatus.Text = $"Load failed: {ex.Message}"; }
        }

        // --- In-app Lines settings sweep (Lines panel's "Run settings sweep" button) ---------------
        // Automates exactly the loop a human would otherwise do by hand: try a slider combination,
        // fly a reproducible pass, read the numbers, repeat - entirely IN-PROCESS via StartLinePass +
        // ComputeLineMetrics. No external script, no DebugBus round trip, nothing to run outside the
        // app - that loop is what the app itself is for. (The lines.clear/lines.metrics/linepass.*
        // DebugBus commands still exist too, for anyone who specifically wants to drive this remotely,
        // but this button is the actual point.)
        // True when a loaded/recorded flight will drive the sweep instead of Line Pass - see
        // RunOneSweepFlightAsync. A recording is preferred whenever one is present: it's a real
        // (usually more interesting) flight path, reproduces manual-flight behaviour exactly (see
        // FlightRecording.cs's own doc comment), and needs no Save Loc since it carries its own start
        // pose.
        bool SweepUsesRecording => _flightRecording is { Samples.Count: > 0 };

        void ToggleLinesSweep()
        {
            if (_linesSweepRunning) { _linesSweepCts?.Cancel(); return; }
            if (!_client.Connected) { _lblSurvey.Text = "Lines sweep: no telemetry yet"; return; }
            if (!_armed || !_sticksLive) { _lblSurvey.Text = "Lines sweep: Arm + turn Sticks: ON first"; return; }
            if (!SweepUsesRecording && !AppSettings.HasSavedLocation)
            { _lblSurvey.Text = "Lines sweep: no flight recording loaded and no Save Loc set - either load a recording or Save Loc first."; return; }
            if (!_linesEnabled) { _lblSurvey.Text = "Lines sweep: turn Lines ON first (flight playback/Line Pass alone won't turn it on)."; return; }
            if (_linePassing) { _lblSurvey.Text = "Lines sweep: a Line Pass is already running - stop it first."; return; }
            if (_flightPlaying) { _lblSurvey.Text = "Lines sweep: a flight playback is already running - stop it first."; return; }

            _linesSweepCts = new CancellationTokenSource();
            _linesSweepRunning = true;
            _btnLinesSweep.Text = "Stop sweep";
            SetActive(_btnLinesSweep, true);
            _ = RunLinesSweep(_linesSweepCts.Token);
        }

        // Flies one sweep combo's pass - a loaded recording if there is one, else Line Pass - and waits
        // for it to finish. Returns the final status string on a clean start; throws
        // OperationCanceledException (same as the bare doneTcs.Task.WaitAsync it wraps) on a timeout or
        // an operator cancel, after cleanly stopping whichever flight mode was running - the caller's
        // own try/catch handles the abort-reason bookkeeping identically either way.
        async Task<string> RunOneSweepFlightAsync(CancellationToken ct, int comboIdx, int total)
        {
            bool useRecording = SweepUsesRecording;
            var doneTcs = new TaskCompletionSource<string>();
            bool started;
            string startStatus;
            if (useRecording)
            {
                _onFlightPlaybackDone = why => doneTcs.TrySetResult(why);
                StartFlightPlayback();
                started = _flightPlaying;
                startStatus = _lblFlightRecStatus.Text;
                if (!started) _onFlightPlaybackDone = null;
            }
            else
            {
                _onLinePassDone = why => doneTcs.TrySetResult(why);
                StartLinePass();
                started = _linePassing;
                startStatus = _lblSurvey.Text;
                if (!started) _onLinePassDone = null;
            }
            if (!started) throw new InvalidOperationException($"combo {comboIdx}/{total} - {startStatus}");

            // Recording playback times out relative to its OWN recorded duration; Line Pass relative to
            // the current distance/speed sliders - either way, scaled from the real flight length rather
            // than a flat guess, so a longer pass doesn't get falsely flagged as stuck.
            int timeoutSec = useRecording
                ? (int)Math.Max(20, _flightRecording!.DurationSec * 1.5 + 15)
                : (int)Math.Max(30, (_lineDistanceM / Math.Max(0.5f, _lineSpeedMps)) * 2 + 20);

            try
            {
                using var timeoutCts = new CancellationTokenSource(TimeSpan.FromSeconds(timeoutSec));
                using var linked = CancellationTokenSource.CreateLinkedTokenSource(ct, timeoutCts.Token);
                // doneTcs is completed from StopFlightPlayback/StopLinePass, which run on their own
                // background loop thread - TrySetResult from another thread is fine, and the await
                // below resumes back on THIS (UI) thread regardless, same as everywhere else here.
                return await doneTcs.Task.WaitAsync(linked.Token);
            }
            catch (OperationCanceledException)
            {
                bool cancelled = ct.IsCancellationRequested;
                string why = cancelled ? "Lines sweep cancelled" : "Lines sweep: combo timed out";
                if (useRecording) { _onFlightPlaybackDone = null; StopFlightPlayback(why); }
                else { _onLinePassDone = null; StopLinePass(why); }
                throw new OperationCanceledException(cancelled ? "cancelled by operator" : $"combo {comboIdx}/{total} timed out ({timeoutSec}s)");
            }
        }

        async Task RunLinesSweep(CancellationToken ct)
        {
            // The four sliders the 2026-07-30 "fan of spikes" debugging session identified as the
            // actual causes (merge/parallel dedup too tight, min-lift-length filter disabled) - see
            // docs/airsim/05-line-wireframe.md. Small enough to finish in a few minutes at the default
            // Line Pass distance/speed; edit here to widen or swap in other sliders.
            int[] mergeRadii = { 6, 10, 14 };
            int[] parallelAngles = { 6, 8, 12 };
            int[] parallelOffsets = { 8, 12, 16 };
            int[] minLiftLens = { 1, 2, 3 };

            var combos = new List<(int Merge, int Angle, int Offset, int MinLift)>();
            foreach (var mr in mergeRadii)
                foreach (var pa in parallelAngles)
                    foreach (var po in parallelOffsets)
                        foreach (var ml in minLiftLens)
                            combos.Add((mr, pa, po, ml));
            int total = combos.Count;

            var rows = new List<(int Merge, int Angle, int Offset, int MinLift, LineMetrics M, bool Completed, string Status)>();
            string? abortReason = null;
            int comboIdx = 0;

            // NOTE on threading: this method is launched directly from _btnLinesSweep's Click handler
            // (ToggleLinesSweep does `_ = RunLinesSweep(...)`, no Task.Run) - so it starts out running
            // ON the UI thread, and every `await` below (including inside RunOneSweepFlightAsync)
            // resumes back on that SAME thread via the captured SynchronizationContext (no
            // ConfigureAwait(false) anywhere). That means every control/field touch here can - and
            // must - happen DIRECTLY, not through UiInvoke: UiInvoke wraps BeginInvoke, which only
            // POSTS a callback for later and returns immediately without running it, even when already
            // on the UI thread. An earlier version of this method called
            // UiInvoke(() => { StartLinePass(); started = _linePassing; }) and then read `started` on
            // the very next line - always still its initial `false` (the real call hadn't executed
            // yet), so the loop always "failed" its own combo-1 start check and bailed out immediately,
            // while the QUEUED StartLinePass call fired for real a moment later once this method
            // actually returned control to the message loop - net effect: exactly one real flight
            // happened, then the sweep quietly gave up. Direct calls fix this outright.
            bool usingRecording = SweepUsesRecording;
            foreach (var c in combos)
            {
                comboIdx++;
                if (ct.IsCancellationRequested) { abortReason = "cancelled by operator"; break; }

                _sldLineMergeRadius.Value = c.Merge;
                _sldLineParallelAngleTol.Value = c.Angle;
                _sldLineParallelOffsetTol.Value = c.Offset;
                _sldLineMinLiftLenM.Value = c.MinLift;
                string flyingWhat = usingRecording ? "replaying recording" : "flying Line Pass";
                _lblSurvey.Text = $"Lines sweep {comboIdx}/{total}: merge={c.Merge} angle={c.Angle} offset={c.Offset} minLift={c.MinLift} - {flyingWhat}...";
                _lineCloud3D.Clear();

                string finalStatus;
                try { finalStatus = await RunOneSweepFlightAsync(ct, comboIdx, total); }
                catch (Exception ex) when (ex is InvalidOperationException or OperationCanceledException)
                {
                    abortReason = ex.Message;
                    break;
                }

                var m = ComputeLineMetrics();
                bool completed = finalStatus.Contains("complete", StringComparison.OrdinalIgnoreCase);
                rows.Add((c.Merge, c.Angle, c.Offset, c.MinLift, m, completed, finalStatus));
                if (!completed) { abortReason = $"combo {comboIdx}/{total} didn't complete cleanly: {finalStatus}"; break; }
            }

            string csvPath = "";
            try
            {
                var sb = new System.Text.StringBuilder();
                sb.AppendLine("MergeRadiusPx,ParallelAngleTol,ParallelOffsetTol,MinLiftLenM,EdgeCount,TotalLengthM,AboveGroundPct,ObjectCount,Completed,FinalStatus");
                foreach (var r in rows)
                    sb.AppendLine($"{r.Merge},{r.Angle},{r.Offset},{r.MinLift},{r.M.EdgeCount},{r.M.TotalLengthM},{r.M.AboveGroundPct},{r.M.ObjectCount},{r.Completed},\"{r.Status.Replace("\"", "\"\"")}\"");
                csvPath = Path.Combine(CaptureFolder(Environment.SpecialFolder.MyDocuments, "HS175D Sim"), $"lines_sweep_{DateTime.Now:yyyyMMdd_HHmmss}.csv");
                File.WriteAllText(csvPath, sb.ToString());
            }
            catch (Exception ex) { abortReason = (abortReason is null ? "" : abortReason + "; ") + $"CSV write failed: {ex.Message}"; }

            string summary = rows.Count == 0
                ? $"Lines sweep: no combo(s) completed - {abortReason}"
                : $"Lines sweep: {rows.Count}/{total} combo(s) done" + (abortReason != null ? $" ({abortReason})" : "") +
                  $". Best by object count: {FormatBestCombo(rows)}. Saved {Path.GetFileName(csvPath)}.";

            UiInvoke(() =>
            {
                _linesSweepRunning = false;
                _btnLinesSweep.Text = "Run settings sweep";
                SetActive(_btnLinesSweep, false);
                _lblSurvey.Text = summary;
            });
        }

        static string FormatBestCombo(List<(int Merge, int Angle, int Offset, int MinLift, LineMetrics M, bool Completed, string Status)> rows)
        {
            var best = rows.OrderByDescending(r => r.M.ObjectCount).First();
            return $"merge={best.Merge} angle={best.Angle} offset={best.Offset} minLift={best.MinLift} ({best.M.ObjectCount} objects, {best.M.AboveGroundPct}% above ground)";
        }

        // --- Altitude-hold auto-tune (🎯 Auto-Tune > Altitude Hold) --------------------------------
        // Iterative characterization: climb to a test altitude, confirm a stable baseline, apply a KNOWN
        // fixed-throttle OPEN-LOOP step (deliberately NOT the live _altitudePid for the FIRST iteration's
        // measurement - computing the seed gains from a closed-loop response the very gains being
        // replaced produced would be circular), derive a starting Kp/Ki/Kd from that measured response,
        // then RECOVER closed-loop and watch how it does. Each iteration after that nudges Kp up (if it
        // recovered slowly with no overshoot - there's room to push harder) or down (if it overshot past
        // the target - too aggressive) and repeats the same displace-and-recover test with the new Kp, up
        // to TuneMaxIterations times or until a candidate settles quickly with no overshoot. Reports the
        // BEST candidate found for review in AutoTuneForm - it never auto-applies mid-search or at the
        // end; the live gains are restored to whatever they were before the search once it's done.
        //
        // SAFETY: every abort path below (corridor breach, divergence, PER-ITERATION timeout, an overall
        // wall-clock cap across the whole search, stick grab, manual Stop) funnels into StopAltitudeTune,
        // which hands control back to normal hover exactly like StopOrbit/StopLinePass. This never cuts
        // power or drops the drone - worst case it just ends the search early with whatever best
        // candidate it had already found.
        enum AltTunePhase { Idle, Climbing, Settling, Stepping, Recovering }
        volatile AltTunePhase _altTunePhase = AltTunePhase.Idle;
        float _tuneTestAltM = 20f;                 // target test altitude - operator-settable; ~50m is fine in sim
        const float TuneStepThrottle = -0.25f;     // fixed open-loop throttle step (negative = a deliberate descent nudge)
        const float TuneStepDurationSec = 3.0f;    // how long the step is held
        const float TuneSettleBandM = 0.5f;        // altitude error under this = "stable enough to trust"
        const float TuneSettleDurationSec = 2.0f;  // dwell time in the settle band before trusting it
        const float TuneCorridorM = 10f;           // abort if altitude strays this far from the test altitude
        const float TuneMaxDurationSec = 60f;      // hard cap PER ITERATION, any phase - reset every loop
        const float TuneMaxTotalDurationSec = 360f;// hard cap across the WHOLE search, all iterations
        const int TuneMaxIterations = 6;
        const float TuneOvershootToleranceM = 0.4f;// overshoot at/under this counts as "didn't overshoot"
        const float TuneSlowSettleSec = 6.0f;      // settling slower than this (with no overshoot) = room to push harder
        double _tunePhaseStartSec, _tuneSettleStartSec = double.NaN, _tuneIterationStartSec, _tuneOverallStartSec;
        float _tuneBaselineAltM;                   // altitude at the instant each iteration's step begins
        readonly List<(double T, float Alt)> _tuneStepSamples = new();
        float _tuneRecoveryPeakErr, _tuneRecoveryPeakOvershoot;
        int _tuneIteration;
        double _tuneDeadTimeSec;                   // measured once, iteration 0 - reused as the L in every later iteration's Ki/Kd
        float _tuneOriginalKp, _tuneOriginalKi, _tuneOriginalKd;   // restored once the search ends, applied only via Apply
        float _tuneBestKp; double _tuneBestSettleSec = double.MaxValue;
        Action<string>? _onAltTuneDone;
        readonly record struct AltTuneResult(double Kp, double Ki, double Kd, double VelocityGain, double DeadTimeSec, string Note);
        AltTuneResult? _altTuneResult;

        void StartAltitudeTune()
        {
            if (!_client.Connected) { _lblSurvey.Text = "Auto-Tune: no telemetry yet"; return; }
            if (!_armed || !_sticksLive) { _lblSurvey.Text = "Auto-Tune: Arm + turn Sticks: ON first"; return; }
            if (_droneAltM < 0.5f) { _lblSurvey.Text = "Auto-Tune: take off first (need some altitude)"; return; }
            if (_altTunePhase != AltTunePhase.Idle) { StopAltitudeTune("Altitude tune aborted"); return; }

            _tuneStepSamples.Clear();
            _altTuneResult = null;
            _tuneSettleStartSec = double.NaN;
            _tuneIteration = 0;
            _tuneBestSettleSec = double.MaxValue;
            _tuneOriginalKp = (float)_altitudePid.Kp; _tuneOriginalKi = (float)_altitudePid.Ki; _tuneOriginalKd = (float)_altitudePid.Kd;
            _tuneOverallStartSec = _tuneIterationStartSec = _controlSw.Elapsed.TotalSeconds;
            _aligning = false;
            _autopilotDirect = true;
            _altTunePhase = AltTunePhase.Climbing;
            _lblSurvey.Text = $"Auto-Tune: climbing to {_tuneTestAltM:F0}m...";
        }

        void StopAltitudeTune(string why)
        {
            _altTunePhase = AltTunePhase.Idle;
            _autopilotDirect = false;
            _pitch = 0f; _roll = 0f; _yaw = 0f; _throttle = 0f;
            UiInvoke(() => _lblSurvey.Text = why);
            var done = _onAltTuneDone; _onAltTuneDone = null;
            done?.Invoke(why);
        }

        async Task AltitudeTuneLoop(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    if (_altTunePhase != AltTunePhase.Idle && _client.Connected && _armed && _sticksLive)
                    {
                        if (_stickLeft.Dragging || _stickRight.Dragging) StopAltitudeTune("Altitude tune aborted (manual stick input)");
                        else DriveAltitudeTune();
                    }
                    await Task.Delay(50, ct);
                }
            }
            catch (OperationCanceledException) { }
        }

        void DriveAltitudeTune()
        {
            double now = _controlSw.Elapsed.TotalSeconds;
            _pitch = 0f; _roll = 0f; _yaw = 0f;   // pure vertical test - no horizontal motion, no turning

            // Safety nets that apply through every phase - see this section's own doc comment for why
            // these only ever hand back to normal hover, never cut power.
            if (now - _tuneIterationStartSec > TuneMaxDurationSec) { StopAltitudeTune($"Auto-Tune: iteration {_tuneIteration + 1} timed out - aborted to hover."); return; }
            if (now - _tuneOverallStartSec > TuneMaxTotalDurationSec) { FinishSearch("Auto-Tune: overall time cap reached"); return; }
            if (Math.Abs(_droneAltM - _tuneTestAltM) > TuneCorridorM) { StopAltitudeTune("Auto-Tune: altitude corridor breached - aborted to hover."); return; }

            switch (_altTunePhase)
            {
                case AltTunePhase.Climbing:
                    _throttle = AltitudeHoldThrottle(_tuneTestAltM);
                    if (Math.Abs(_droneAltM - _tuneTestAltM) < TuneSettleBandM)
                    {
                        _altTunePhase = AltTunePhase.Settling;
                        _tuneSettleStartSec = now;
                    }
                    break;

                case AltTunePhase.Settling:
                    _throttle = AltitudeHoldThrottle(_tuneTestAltM);
                    if (Math.Abs(_droneAltM - _tuneTestAltM) >= TuneSettleBandM)
                    {
                        _tuneSettleStartSec = double.NaN;   // drifted back out - restart the dwell
                        _altTunePhase = AltTunePhase.Climbing;
                    }
                    else if (!double.IsNaN(_tuneSettleStartSec) && now - _tuneSettleStartSec >= TuneSettleDurationSec)
                    {
                        _tuneBaselineAltM = _droneAltM;
                        _tunePhaseStartSec = now;
                        _tuneStepSamples.Clear();
                        _altTunePhase = AltTunePhase.Stepping;
                        UiInvoke(() => _lblSurvey.Text = $"Auto-Tune: iteration {_tuneIteration + 1} - stable, applying step...");
                    }
                    break;

                case AltTunePhase.Stepping:
                    _throttle = TuneStepThrottle;   // OPEN LOOP - a known, fixed input, not the live PID
                    _tuneStepSamples.Add((now - _tunePhaseStartSec, _droneAltM));
                    if (now - _tunePhaseStartSec >= TuneStepDurationSec)
                    {
                        if (_tuneIteration == 0) SeedInitialGains();   // only derive the STARTING Kp/Ki/Kd once
                        _tunePhaseStartSec = now;
                        _tuneRecoveryPeakErr = 0f; _tuneRecoveryPeakOvershoot = 0f;
                        _altTunePhase = AltTunePhase.Recovering;
                        UiInvoke(() => _lblSurvey.Text = $"Auto-Tune: iteration {_tuneIteration + 1} - recovering with Kp={_altitudePid.Kp:F3}...");
                    }
                    break;

                case AltTunePhase.Recovering:
                {
                    _throttle = AltitudeHoldThrottle(_tuneTestAltM);
                    float err = Math.Abs(_droneAltM - _tuneTestAltM);
                    float overshoot = Math.Max(0f, _droneAltM - _tuneTestAltM);   // climbed past target, coming from below
                    if (overshoot > _tuneRecoveryPeakOvershoot) _tuneRecoveryPeakOvershoot = overshoot;

                    // Divergence guard: if error is growing well past the worst point already seen
                    // instead of settling, this candidate Kp is fighting the disturbance badly enough to
                    // abort the whole search rather than let it get worse.
                    if (err > _tuneRecoveryPeakErr) _tuneRecoveryPeakErr = err;
                    else if (err > _tuneRecoveryPeakErr * 1.5f + 0.2f) { StopAltitudeTune($"Auto-Tune: iteration {_tuneIteration + 1} diverged (Kp={_altitudePid.Kp:F3} too aggressive) - aborted to hover."); return; }

                    if (err < TuneSettleBandM && now - _tunePhaseStartSec > TuneSettleDurationSec)
                        FinishIteration(now - _tunePhaseStartSec);
                    break;
                }
            }
        }

        // Extracts dead time L and the achieved climb/descent rate from iteration 0's open-loop step
        // samples, then derives the STARTING Kp/Ki/Kd via PidController.TuneFromIntegratingStepResponse
        // (the correct model here - altitude is the INTEGRAL of a commanded velocity, not a self-
        // regulating process, so the classic first-order reaction-curve formula doesn't apply) and
        // applies them directly to _altitudePid so the first Recovering phase actually flies with them.
        // L itself is reused for every later iteration's Ki/Kd (see SetCandidateKp) since it's a
        // property of the vehicle/sim, not something that needs re-measuring each time Kp changes.
        // Logged to CSV so the raw curve can be sanity-checked by hand (a clean, roughly-linear ramp
        // after L, not noisy/erratic).
        void SeedInitialGains()
        {
            try
            {
                string path = Path.Combine(AppContext.BaseDirectory, $"pid_tune_{DateTime.Now:yyyyMMdd_HHmmss}.csv");
                var sb = new System.Text.StringBuilder("SecondsSinceStep,AltitudeM\n");
                foreach (var (t, alt) in _tuneStepSamples) sb.Append(t.ToString("F2")).Append(',').Append(alt.ToString("F3")).Append('\n');
                File.WriteAllText(path, sb.ToString());
            }
            catch { }

            const float DeadBandM = 0.15f;   // altitude movement below this is noise, not the step taking effect
            double deadTimeSec = TuneStepDurationSec;   // default: never crossed the dead band - a conservative fallback
            foreach (var (t, alt) in _tuneStepSamples)
                if (Math.Abs(alt - _tuneBaselineAltM) >= DeadBandM) { deadTimeSec = t; break; }

            // Fit the achieved rate from the LINEAR portion only (after dead time) using the endpoint
            // slope, not a full regression - the input is a constant step, so the expected response
            // once established is a straight ramp, not a curve worth regressing.
            var linear = _tuneStepSamples.Where(s => s.T >= deadTimeSec).ToList();
            double velocityGain;
            if (linear.Count >= 2)
            {
                var first = linear[0]; var last = linear[^1];
                double dtSec = last.T - first.T;
                double rate = dtSec > 0.1 ? (last.Alt - first.Alt) / dtSec : 0.0;
                velocityGain = TuneStepThrottle != 0 ? rate / TuneStepThrottle : 0.0;
            }
            else velocityGain = 0.1;   // degenerate fallback - conservative, not zero (would blow Kp up)

            _tuneDeadTimeSec = deadTimeSec;
            var (kp, ki, kd) = PidController.TuneFromIntegratingStepResponse(Math.Max(Math.Abs(velocityGain), 0.02), deadTimeSec);
            _altitudePid.Kp = kp; _altitudePid.Ki = ki; _altitudePid.Kd = kd;
            _altitudePid.Reset();
        }

        // Applies a new candidate Kp for the next iteration, deriving Ki/Kd from it using the SAME
        // formula shape as TuneFromIntegratingStepResponse but with the dead time L already measured
        // (iteration 0) rather than re-measuring it - Ti=6L and Kd=Kp*L*0.25 both scale with Kp, so this
        // keeps every candidate's relative Ki/Kd shape consistent as the search moves Kp up or down.
        void SetCandidateKp(double kp)
        {
            double l = Math.Max(_tuneDeadTimeSec, 0.1);
            _altitudePid.Kp = kp;
            _altitudePid.Ki = kp / (6.0 * l);
            _altitudePid.Kd = kp * l * 0.25;
            _altitudePid.Reset();
        }

        // Judges the iteration just completed (overshoot + settle time) and decides whether to try
        // again with an adjusted Kp or stop the search - see this section's own doc comment for the
        // decision rule. Tracks the best acceptable (no-overshoot) candidate seen across the whole
        // search, since the LAST iteration tried isn't necessarily the best one.
        void FinishIteration(double settleSec)
        {
            double now = _controlSw.Elapsed.TotalSeconds;
            float overshoot = _tuneRecoveryPeakOvershoot;
            double currentKp = _altitudePid.Kp;
            bool acceptable = overshoot <= TuneOvershootToleranceM;

            if (acceptable && settleSec < _tuneBestSettleSec)
            {
                _tuneBestSettleSec = settleSec;
                _tuneBestKp = (float)currentKp;
            }

            _tuneIteration++;
            bool searchDone = _tuneIteration >= TuneMaxIterations;
            string verdict;
            if (!acceptable)
            {
                double newKp = currentKp * 0.7;
                verdict = $"Iteration {_tuneIteration}: overshot {overshoot:F2}m - backing off to Kp={newKp:F3}.";
                SetCandidateKp(newKp);
            }
            else if (settleSec > TuneSlowSettleSec)
            {
                double newKp = currentKp * 1.3;
                verdict = $"Iteration {_tuneIteration}: settled in {settleSec:F1}s with no overshoot - trying more aggressive Kp={newKp:F3}.";
                SetCandidateKp(newKp);
            }
            else
            {
                searchDone = true;
                verdict = $"Iteration {_tuneIteration}: settled in {settleSec:F1}s with no overshoot - converged.";
            }

            if (searchDone) { FinishSearch(verdict); return; }

            _tuneIterationStartSec = now;
            _altTunePhase = AltTunePhase.Climbing;
            UiInvoke(() => _lblSurvey.Text = verdict);
        }

        // Ends the search (converged, iteration cap, or overall time cap): restores the LIVE gains to
        // whatever they were before the search started (nothing changes until Apply, same as every other
        // auto-tune result in this app) and reports the best acceptable candidate found.
        void FinishSearch(string reason)
        {
            float bestKp = _tuneBestSettleSec < double.MaxValue ? _tuneBestKp : (float)_altitudePid.Kp;
            double l = Math.Max(_tuneDeadTimeSec, 0.1);
            string note = _tuneBestSettleSec < double.MaxValue
                ? $"Best of {_tuneIteration} iteration(s): settled in {_tuneBestSettleSec:F1}s with no overshoot."
                : "No iteration avoided overshoot within the tolerance - this is the least-aggressive candidate tried, not a confirmed-good one. Consider a lower starting point or a wider tolerance.";
            _altTuneResult = new AltTuneResult(bestKp, bestKp / (6.0 * l), bestKp * l * 0.25, 0, _tuneDeadTimeSec, note);

            _altitudePid.Kp = _tuneOriginalKp; _altitudePid.Ki = _tuneOriginalKi; _altitudePid.Kd = _tuneOriginalKd;
            _altitudePid.Reset();
            StopAltitudeTune($"{reason} - best Kp={bestKp:F3} after {_tuneIteration} iteration(s) (see result panel).");
        }

        // Manual, explicit - never called automatically. Reviewing the numbers before they take effect
        // is the whole safety point of a single-pass-then-report design.
        void ApplyAltTuneResult()
        {
            if (_altTuneResult is not { } r) return;
            _altitudePid.Kp = r.Kp; _altitudePid.Ki = r.Ki; _altitudePid.Kd = r.Kd;
            _altitudePid.Reset();
        }

        // --- Horizontal-position auto-tune (🎯 Auto-Tune > Horizontal Hold) ------------------------
        // Same iterative displace-and-recover shape as the altitude tune - see that section's own doc
        // comment for the full rationale, only differences noted here. No "climb to a test altitude"
        // phase is needed (there's no equivalent "test altitude" input - the recovery TARGET is simply
        // wherever the drone is standing when you hit Go, exactly like a position hold conceptually
        // should be). The open-loop step is a fixed body-forward pitch nudge, captured as a WORLD-frame
        // unit direction once at search start and reused for every iteration (same "measure once, reuse"
        // treatment as the altitude tune's dead time). Altitude is held steady throughout via the
        // already-tuned _altitudePid, so vertical drift can't confound the horizontal measurement.
        enum HorizTunePhase { Idle, Settling, Stepping, Recovering }
        volatile HorizTunePhase _horizTunePhase = HorizTunePhase.Idle;
        const float HorizStepPitch = 0.3f;          // fixed open-loop body-forward pitch step
        const float HorizStepDurationSec = 2.0f;    // short - ~2m at a modest speed, per the approved test range
        const float HorizSettleBandM = 0.4f;        // distance-to-target under this = "stable enough to trust"
        const float HorizSettleDurationSec = 2.0f;
        const float HorizCorridorM = 8f;            // abort radius - the approved test range
        const float HorizMaxDurationSec = 45f;      // per-iteration cap
        const float HorizMaxTotalDurationSec = 300f;// cap across the whole search
        const int HorizMaxIterations = 6;
        const float HorizOvershootToleranceM = 0.5f;
        const float HorizSlowSettleSec = 6.0f;
        double _horizPhaseStartSec, _horizSettleStartSec = double.NaN, _horizIterationStartSec, _horizOverallStartSec;
        float _horizTargetX, _horizTargetY;         // fixed recovery target - captured once at search start
        float _horizDirX, _horizDirY;               // world-frame unit step direction - captured once at search start
        float _horizHoldAltM;                       // altitude held steady throughout, via _altitudePid
        float _horizBaselineX, _horizBaselineY;     // position at the instant each iteration's step begins
        readonly List<(double T, float AlongM)> _horizStepSamples = new();
        float _horizRecoveryPeakErr, _horizRecoveryPeakOvershoot;
        int _horizIteration;
        double _horizDeadTimeSec;
        float _horizOriginalKp, _horizOriginalKi, _horizOriginalKd;
        float _horizBestKp; double _horizBestSettleSec = double.MaxValue;
        Action<string>? _onHorizTuneDone;
        readonly record struct HorizTuneResult(double Kp, double Ki, double Kd, double VelocityGain, double DeadTimeSec, string Note);
        HorizTuneResult? _horizTuneResult;

        void StartHorizontalTune()
        {
            if (!_client.Connected) { _lblSurvey.Text = "Auto-Tune: no telemetry yet"; return; }
            if (!_armed || !_sticksLive) { _lblSurvey.Text = "Auto-Tune: Arm + turn Sticks: ON first"; return; }
            if (_droneAltM < 0.5f) { _lblSurvey.Text = "Auto-Tune: take off first (need some altitude)"; return; }
            if (_horizTunePhase != HorizTunePhase.Idle) { StopHorizontalTune("Horizontal tune aborted"); return; }

            _horizStepSamples.Clear();
            _horizTuneResult = null;
            _horizSettleStartSec = double.NaN;
            _horizIteration = 0;
            _horizBestSettleSec = double.MaxValue;
            _horizTargetX = _droneX; _horizTargetY = _droneY;
            _horizHoldAltM = _droneAltM;
            double yawRad = _yawDeg * Math.PI / 180.0;
            _horizDirX = (float)Math.Cos(yawRad); _horizDirY = (float)Math.Sin(yawRad);
            _horizOriginalKp = (float)_xPid.Kp; _horizOriginalKi = (float)_xPid.Ki; _horizOriginalKd = (float)_xPid.Kd;
            _horizOverallStartSec = _horizIterationStartSec = _controlSw.Elapsed.TotalSeconds;
            _aligning = false;
            _autopilotDirect = true;
            _horizTunePhase = HorizTunePhase.Settling;
            _lblSurvey.Text = "Auto-Tune: confirming horizontal stability...";
        }

        void StopHorizontalTune(string why)
        {
            _horizTunePhase = HorizTunePhase.Idle;
            _autopilotDirect = false;
            _pitch = 0f; _roll = 0f; _yaw = 0f; _throttle = 0f;
            UiInvoke(() => _lblSurvey.Text = why);
            var done = _onHorizTuneDone; _onHorizTuneDone = null;
            done?.Invoke(why);
        }

        async Task HorizontalTuneLoop(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    if (_horizTunePhase != HorizTunePhase.Idle && _client.Connected && _armed && _sticksLive)
                    {
                        if (_stickLeft.Dragging || _stickRight.Dragging) StopHorizontalTune("Horizontal tune aborted (manual stick input)");
                        else DriveHorizontalTune();
                    }
                    await Task.Delay(50, ct);
                }
            }
            catch (OperationCanceledException) { }
        }

        void DriveHorizontalTune()
        {
            double now = _controlSw.Elapsed.TotalSeconds;
            _yaw = 0f;                                    // pure translation test - no turning
            _throttle = AltitudeHoldThrottle(_horizHoldAltM);   // hold altitude steady throughout

            double distFromTarget = Math.Sqrt(Math.Pow(_droneX - _horizTargetX, 2) + Math.Pow(_droneY - _horizTargetY, 2));
            if (now - _horizIterationStartSec > HorizMaxDurationSec) { StopHorizontalTune($"Auto-Tune: iteration {_horizIteration + 1} timed out - aborted to hover."); return; }
            if (now - _horizOverallStartSec > HorizMaxTotalDurationSec) { FinishHorizSearch("Auto-Tune: overall time cap reached"); return; }
            if (distFromTarget > HorizCorridorM) { StopHorizontalTune("Auto-Tune: horizontal corridor breached - aborted to hover."); return; }

            switch (_horizTunePhase)
            {
                case HorizTunePhase.Settling:
                {
                    var (hp, hr) = HorizontalHoldStick(_horizTargetX, _horizTargetY);
                    _pitch = hp; _roll = hr;
                    if (distFromTarget >= HorizSettleBandM) _horizSettleStartSec = double.NaN;
                    else if (double.IsNaN(_horizSettleStartSec)) _horizSettleStartSec = now;
                    else if (now - _horizSettleStartSec >= HorizSettleDurationSec)
                    {
                        _horizBaselineX = _droneX; _horizBaselineY = _droneY;
                        _horizPhaseStartSec = now;
                        _horizStepSamples.Clear();
                        _horizTunePhase = HorizTunePhase.Stepping;
                        UiInvoke(() => _lblSurvey.Text = $"Auto-Tune: iteration {_horizIteration + 1} - stable, applying step...");
                    }
                    break;
                }

                case HorizTunePhase.Stepping:
                {
                    _pitch = HorizStepPitch; _roll = 0f;   // OPEN LOOP body-forward nudge, not the live PID
                    float along = (_droneX - _horizBaselineX) * _horizDirX + (_droneY - _horizBaselineY) * _horizDirY;
                    _horizStepSamples.Add((now - _horizPhaseStartSec, along));
                    if (now - _horizPhaseStartSec >= HorizStepDurationSec)
                    {
                        if (_horizIteration == 0) SeedHorizGains();
                        _horizPhaseStartSec = now;
                        _horizRecoveryPeakErr = 0f; _horizRecoveryPeakOvershoot = 0f;
                        _horizTunePhase = HorizTunePhase.Recovering;
                        UiInvoke(() => _lblSurvey.Text = $"Auto-Tune: iteration {_horizIteration + 1} - recovering with Kp={_xPid.Kp:F3}...");
                    }
                    break;
                }

                case HorizTunePhase.Recovering:
                {
                    var (hp, hr) = HorizontalHoldStick(_horizTargetX, _horizTargetY);
                    _pitch = hp; _roll = hr;
                    float err = (float)distFromTarget;
                    // Overshoot: displacement PAST the target in the direction opposite the original
                    // step - i.e. it flew back through the target and out the other side.
                    float alongFromTarget = (_droneX - _horizTargetX) * _horizDirX + (_droneY - _horizTargetY) * _horizDirY;
                    float overshoot = Math.Max(0f, -alongFromTarget);
                    if (overshoot > _horizRecoveryPeakOvershoot) _horizRecoveryPeakOvershoot = overshoot;

                    if (err > _horizRecoveryPeakErr) _horizRecoveryPeakErr = err;
                    else if (err > _horizRecoveryPeakErr * 1.5f + 0.2f) { StopHorizontalTune($"Auto-Tune: iteration {_horizIteration + 1} diverged (Kp={_xPid.Kp:F3} too aggressive) - aborted to hover."); return; }

                    if (err < HorizSettleBandM && now - _horizPhaseStartSec > HorizSettleDurationSec)
                        FinishHorizIteration(now - _horizPhaseStartSec);
                    break;
                }
            }
        }

        // Same measurement shape as SeedInitialGains, along the captured step direction instead of
        // vertically - see that method's own doc comment for why the integrating-process model applies
        // here too (a commanded velocity, not raw thrust or a self-regulating position).
        void SeedHorizGains()
        {
            try
            {
                string path = Path.Combine(AppContext.BaseDirectory, $"pid_tune_horiz_{DateTime.Now:yyyyMMdd_HHmmss}.csv");
                var sb = new System.Text.StringBuilder("SecondsSinceStep,AlongM\n");
                foreach (var (t, along) in _horizStepSamples) sb.Append(t.ToString("F2")).Append(',').Append(along.ToString("F3")).Append('\n');
                File.WriteAllText(path, sb.ToString());
            }
            catch { }

            const float DeadBandM = 0.15f;
            double deadTimeSec = HorizStepDurationSec;
            foreach (var (t, along) in _horizStepSamples)
                if (Math.Abs(along) >= DeadBandM) { deadTimeSec = t; break; }

            var linear = _horizStepSamples.Where(s => s.T >= deadTimeSec).ToList();
            double velocityGain;
            if (linear.Count >= 2)
            {
                var first = linear[0]; var last = linear[^1];
                double dtSec = last.T - first.T;
                double rate = dtSec > 0.1 ? (last.AlongM - first.AlongM) / dtSec : 0.0;
                velocityGain = HorizStepPitch != 0 ? rate / HorizStepPitch : 0.0;
            }
            else velocityGain = 0.1;

            _horizDeadTimeSec = deadTimeSec;
            var (kp, ki, kd) = PidController.TuneFromIntegratingStepResponse(Math.Max(Math.Abs(velocityGain), 0.02), deadTimeSec);
            _xPid.Kp = kp; _xPid.Ki = ki; _xPid.Kd = kd; _xPid.Reset();
            _yPid.Kp = kp; _yPid.Ki = ki; _yPid.Kd = kd; _yPid.Reset();
        }

        // Applies a new candidate Kp to BOTH _xPid and _yPid together (one combined horizontal PID -
        // see this section's own doc comment), deriving Ki/Kd the same way SetCandidateKp does.
        void SetHorizCandidateKp(double kp)
        {
            double l = Math.Max(_horizDeadTimeSec, 0.1);
            double ki = kp / (6.0 * l), kd = kp * l * 0.25;
            _xPid.Kp = kp; _xPid.Ki = ki; _xPid.Kd = kd; _xPid.Reset();
            _yPid.Kp = kp; _yPid.Ki = ki; _yPid.Kd = kd; _yPid.Reset();
        }

        // Same decision rule as FinishIteration - see its own doc comment.
        void FinishHorizIteration(double settleSec)
        {
            double now = _controlSw.Elapsed.TotalSeconds;
            float overshoot = _horizRecoveryPeakOvershoot;
            double currentKp = _xPid.Kp;
            bool acceptable = overshoot <= HorizOvershootToleranceM;

            if (acceptable && settleSec < _horizBestSettleSec) { _horizBestSettleSec = settleSec; _horizBestKp = (float)currentKp; }

            _horizIteration++;
            bool searchDone = _horizIteration >= HorizMaxIterations;
            string verdict;
            if (!acceptable)
            {
                double newKp = currentKp * 0.7;
                verdict = $"Iteration {_horizIteration}: overshot {overshoot:F2}m - backing off to Kp={newKp:F3}.";
                SetHorizCandidateKp(newKp);
            }
            else if (settleSec > HorizSlowSettleSec)
            {
                double newKp = currentKp * 1.3;
                verdict = $"Iteration {_horizIteration}: settled in {settleSec:F1}s with no overshoot - trying more aggressive Kp={newKp:F3}.";
                SetHorizCandidateKp(newKp);
            }
            else
            {
                searchDone = true;
                verdict = $"Iteration {_horizIteration}: settled in {settleSec:F1}s with no overshoot - converged.";
            }

            if (searchDone) { FinishHorizSearch(verdict); return; }

            _horizIterationStartSec = now;
            _horizSettleStartSec = double.NaN;
            _horizTunePhase = HorizTunePhase.Settling;
            UiInvoke(() => _lblSurvey.Text = verdict);
        }

        // Same restore-and-report shape as FinishSearch.
        void FinishHorizSearch(string reason)
        {
            float bestKp = _horizBestSettleSec < double.MaxValue ? _horizBestKp : (float)_xPid.Kp;
            double l = Math.Max(_horizDeadTimeSec, 0.1);
            string note = _horizBestSettleSec < double.MaxValue
                ? $"Best of {_horizIteration} iteration(s): settled in {_horizBestSettleSec:F1}s with no overshoot."
                : "No iteration avoided overshoot within the tolerance - this is the least-aggressive candidate tried, not a confirmed-good one.";
            _horizTuneResult = new HorizTuneResult(bestKp, bestKp / (6.0 * l), bestKp * l * 0.25, 0, _horizDeadTimeSec, note);

            _xPid.Kp = _horizOriginalKp; _xPid.Ki = _horizOriginalKi; _xPid.Kd = _horizOriginalKd; _xPid.Reset();
            _yPid.Kp = _horizOriginalKp; _yPid.Ki = _horizOriginalKi; _yPid.Kd = _horizOriginalKd; _yPid.Reset();
            StopHorizontalTune($"{reason} - best Kp={bestKp:F3} after {_horizIteration} iteration(s) (see result panel).");
        }

        void ApplyHorizTuneResult()
        {
            if (_horizTuneResult is not { } r) return;
            _xPid.Kp = r.Kp; _xPid.Ki = r.Ki; _xPid.Kd = r.Kd; _xPid.Reset();
            _yPid.Kp = r.Kp; _yPid.Ki = r.Ki; _yPid.Kd = r.Kd; _yPid.Reset();
        }

        // --- Yaw/heading auto-tune (🎯 Auto-Tune > Yaw Hold) ---------------------------------------
        // Same iterative displace-and-recover shape as the altitude/horizontal tunes - see the altitude
        // section's own doc comment for the full rationale. Lowest physical risk of the three axes: the
        // open-loop step is a fixed yaw-rate nudge (rotate a few degrees in place), no translation at
        // all. Altitude is held steady throughout via the already-tuned _altitudePid, same as the
        // horizontal tune does, so vertical drift can't confound the heading measurement.
        enum YawTunePhase { Idle, Settling, Stepping, Recovering }
        volatile YawTunePhase _yawTunePhase = YawTunePhase.Idle;
        const float YawStepRate = 0.3f;              // fixed open-loop yaw-rate step
        const float YawStepDurationSec = 1.5f;       // short - just a few degrees of rotation
        const float YawSettleBandDeg = 3f;           // heading error under this = "stable enough to trust"
        const float YawSettleDurationSec = 2.0f;
        const float YawCorridorDeg = 45f;            // abort if heading strays this far from target
        const float YawMaxDurationSec = 30f;         // per-iteration cap
        const float YawMaxTotalDurationSec = 240f;   // cap across the whole search
        const int YawMaxIterations = 6;
        const float YawOvershootToleranceDeg = 3f;
        const float YawSlowSettleSec = 5.0f;
        double _yawPhaseStartSec, _yawSettleStartSec = double.NaN, _yawIterationStartSec, _yawOverallStartSec;
        float _yawTargetDeg;                         // fixed recovery heading - captured once at search start
        float _yawTestHoldAltM;                      // altitude held steady throughout, via _altitudePid
        float _yawBaselineDeg;                       // heading at the instant each iteration's step begins
        readonly List<(double T, float DeltaDeg)> _yawStepSamples = new();
        float _yawRecoveryPeakErr, _yawRecoveryPeakOvershoot;
        int _yawIteration;
        double _yawDeadTimeSec;
        float _yawOriginalKp, _yawOriginalKi, _yawOriginalKd;
        float _yawBestKp; double _yawBestSettleSec = double.MaxValue;
        Action<string>? _onYawTuneDone;
        readonly record struct YawTuneResult(double Kp, double Ki, double Kd, double VelocityGain, double DeadTimeSec, string Note);
        YawTuneResult? _yawTuneResult;

        void StartYawTune()
        {
            if (!_client.Connected) { _lblSurvey.Text = "Auto-Tune: no telemetry yet"; return; }
            if (!_armed || !_sticksLive) { _lblSurvey.Text = "Auto-Tune: Arm + turn Sticks: ON first"; return; }
            if (_droneAltM < 0.5f) { _lblSurvey.Text = "Auto-Tune: take off first (need some altitude)"; return; }
            if (_yawTunePhase != YawTunePhase.Idle) { StopYawTune("Yaw tune aborted"); return; }

            _yawStepSamples.Clear();
            _yawTuneResult = null;
            _yawSettleStartSec = double.NaN;
            _yawIteration = 0;
            _yawBestSettleSec = double.MaxValue;
            _yawTargetDeg = _yawDeg;
            _yawTestHoldAltM = _droneAltM;
            _yawOriginalKp = (float)_yawPid.Kp; _yawOriginalKi = (float)_yawPid.Ki; _yawOriginalKd = (float)_yawPid.Kd;
            _yawOverallStartSec = _yawIterationStartSec = _controlSw.Elapsed.TotalSeconds;
            _aligning = false;
            _autopilotDirect = true;
            _yawTunePhase = YawTunePhase.Settling;
            _lblSurvey.Text = "Auto-Tune: confirming heading stability...";
        }

        void StopYawTune(string why)
        {
            _yawTunePhase = YawTunePhase.Idle;
            _autopilotDirect = false;
            _pitch = 0f; _roll = 0f; _yaw = 0f; _throttle = 0f;
            UiInvoke(() => _lblSurvey.Text = why);
            var done = _onYawTuneDone; _onYawTuneDone = null;
            done?.Invoke(why);
        }

        async Task YawTuneLoop(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    if (_yawTunePhase != YawTunePhase.Idle && _client.Connected && _armed && _sticksLive)
                    {
                        if (_stickLeft.Dragging || _stickRight.Dragging) StopYawTune("Yaw tune aborted (manual stick input)");
                        else DriveYawTune();
                    }
                    await Task.Delay(50, ct);
                }
            }
            catch (OperationCanceledException) { }
        }

        void DriveYawTune()
        {
            double now = _controlSw.Elapsed.TotalSeconds;
            _pitch = 0f; _roll = 0f;                              // pure rotation test - no translation
            _throttle = AltitudeHoldThrottle(_yawTestHoldAltM);   // hold altitude steady throughout

            float headingErr = (float)Math.Abs(NormalizeDeg(_yawDeg - _yawTargetDeg));
            if (now - _yawIterationStartSec > YawMaxDurationSec) { StopYawTune($"Auto-Tune: iteration {_yawIteration + 1} timed out - aborted to hover."); return; }
            if (now - _yawOverallStartSec > YawMaxTotalDurationSec) { FinishYawSearch("Auto-Tune: overall time cap reached"); return; }
            if (headingErr > YawCorridorDeg) { StopYawTune("Auto-Tune: heading corridor breached - aborted to hover."); return; }

            switch (_yawTunePhase)
            {
                case YawTunePhase.Settling:
                    _yaw = YawHoldRate(_yawTargetDeg);
                    if (headingErr >= YawSettleBandDeg) _yawSettleStartSec = double.NaN;
                    else if (double.IsNaN(_yawSettleStartSec)) _yawSettleStartSec = now;
                    else if (now - _yawSettleStartSec >= YawSettleDurationSec)
                    {
                        _yawBaselineDeg = _yawDeg;
                        _yawPhaseStartSec = now;
                        _yawStepSamples.Clear();
                        _yawTunePhase = YawTunePhase.Stepping;
                        UiInvoke(() => _lblSurvey.Text = $"Auto-Tune: iteration {_yawIteration + 1} - stable, applying step...");
                    }
                    break;

                case YawTunePhase.Stepping:
                {
                    _yaw = YawStepRate;   // OPEN LOOP yaw-rate nudge, not the live PID
                    float delta = (float)NormalizeDeg(_yawDeg - _yawBaselineDeg);
                    _yawStepSamples.Add((now - _yawPhaseStartSec, delta));
                    if (now - _yawPhaseStartSec >= YawStepDurationSec)
                    {
                        if (_yawIteration == 0) SeedYawGains();
                        _yawPhaseStartSec = now;
                        _yawRecoveryPeakErr = 0f; _yawRecoveryPeakOvershoot = 0f;
                        _yawTunePhase = YawTunePhase.Recovering;
                        UiInvoke(() => _lblSurvey.Text = $"Auto-Tune: iteration {_yawIteration + 1} - recovering with Kp={_yawPid.Kp:F3}...");
                    }
                    break;
                }

                case YawTunePhase.Recovering:
                {
                    _yaw = YawHoldRate(_yawTargetDeg);
                    float err = headingErr;
                    // Overshoot: rotated PAST the target in the direction opposite the step - i.e.
                    // swung through the target heading and out the other side.
                    float deltaFromTarget = (float)NormalizeDeg(_yawDeg - _yawTargetDeg);
                    float overshoot = Math.Max(0f, -deltaFromTarget);
                    if (overshoot > _yawRecoveryPeakOvershoot) _yawRecoveryPeakOvershoot = overshoot;

                    if (err > _yawRecoveryPeakErr) _yawRecoveryPeakErr = err;
                    else if (err > _yawRecoveryPeakErr * 1.5f + 1.0f) { StopYawTune($"Auto-Tune: iteration {_yawIteration + 1} diverged (Kp={_yawPid.Kp:F3} too aggressive) - aborted to hover."); return; }

                    if (err < YawSettleBandDeg && now - _yawPhaseStartSec > YawSettleDurationSec)
                        FinishYawIteration(now - _yawPhaseStartSec);
                    break;
                }
            }
        }

        // Same measurement shape as SeedInitialGains/SeedHorizGains, in degrees instead of metres.
        void SeedYawGains()
        {
            try
            {
                string path = Path.Combine(AppContext.BaseDirectory, $"pid_tune_yaw_{DateTime.Now:yyyyMMdd_HHmmss}.csv");
                var sb = new System.Text.StringBuilder("SecondsSinceStep,DeltaDeg\n");
                foreach (var (t, d) in _yawStepSamples) sb.Append(t.ToString("F2")).Append(',').Append(d.ToString("F2")).Append('\n');
                File.WriteAllText(path, sb.ToString());
            }
            catch { }

            const float DeadBandDeg = 0.5f;
            double deadTimeSec = YawStepDurationSec;
            foreach (var (t, d) in _yawStepSamples)
                if (Math.Abs(d) >= DeadBandDeg) { deadTimeSec = t; break; }

            var linear = _yawStepSamples.Where(s => s.T >= deadTimeSec).ToList();
            double velocityGain;
            if (linear.Count >= 2)
            {
                var first = linear[0]; var last = linear[^1];
                double dtSec = last.T - first.T;
                double rate = dtSec > 0.1 ? (last.DeltaDeg - first.DeltaDeg) / dtSec : 0.0;
                velocityGain = YawStepRate != 0 ? rate / YawStepRate : 0.0;
            }
            else velocityGain = 0.1;

            _yawDeadTimeSec = deadTimeSec;
            var (kp, ki, kd) = PidController.TuneFromIntegratingStepResponse(Math.Max(Math.Abs(velocityGain), 0.02), deadTimeSec);
            _yawPid.Kp = kp; _yawPid.Ki = ki; _yawPid.Kd = kd; _yawPid.Reset();
        }

        void SetYawCandidateKp(double kp)
        {
            double l = Math.Max(_yawDeadTimeSec, 0.1);
            _yawPid.Kp = kp; _yawPid.Ki = kp / (6.0 * l); _yawPid.Kd = kp * l * 0.25;
            _yawPid.Reset();
        }

        // Same decision rule as FinishIteration/FinishHorizIteration.
        void FinishYawIteration(double settleSec)
        {
            double now = _controlSw.Elapsed.TotalSeconds;
            float overshoot = _yawRecoveryPeakOvershoot;
            double currentKp = _yawPid.Kp;
            bool acceptable = overshoot <= YawOvershootToleranceDeg;

            if (acceptable && settleSec < _yawBestSettleSec) { _yawBestSettleSec = settleSec; _yawBestKp = (float)currentKp; }

            _yawIteration++;
            bool searchDone = _yawIteration >= YawMaxIterations;
            string verdict;
            if (!acceptable)
            {
                double newKp = currentKp * 0.7;
                verdict = $"Iteration {_yawIteration}: overshot {overshoot:F1}° - backing off to Kp={newKp:F3}.";
                SetYawCandidateKp(newKp);
            }
            else if (settleSec > YawSlowSettleSec)
            {
                double newKp = currentKp * 1.3;
                verdict = $"Iteration {_yawIteration}: settled in {settleSec:F1}s with no overshoot - trying more aggressive Kp={newKp:F3}.";
                SetYawCandidateKp(newKp);
            }
            else
            {
                searchDone = true;
                verdict = $"Iteration {_yawIteration}: settled in {settleSec:F1}s with no overshoot - converged.";
            }

            if (searchDone) { FinishYawSearch(verdict); return; }

            _yawIterationStartSec = now;
            _yawSettleStartSec = double.NaN;
            _yawTunePhase = YawTunePhase.Settling;
            UiInvoke(() => _lblSurvey.Text = verdict);
        }

        void FinishYawSearch(string reason)
        {
            float bestKp = _yawBestSettleSec < double.MaxValue ? _yawBestKp : (float)_yawPid.Kp;
            double l = Math.Max(_yawDeadTimeSec, 0.1);
            string note = _yawBestSettleSec < double.MaxValue
                ? $"Best of {_yawIteration} iteration(s): settled in {_yawBestSettleSec:F1}s with no overshoot."
                : "No iteration avoided overshoot within the tolerance - this is the least-aggressive candidate tried, not a confirmed-good one.";
            _yawTuneResult = new YawTuneResult(bestKp, bestKp / (6.0 * l), bestKp * l * 0.25, 0, _yawDeadTimeSec, note);

            _yawPid.Kp = _yawOriginalKp; _yawPid.Ki = _yawOriginalKi; _yawPid.Kd = _yawOriginalKd; _yawPid.Reset();
            StopYawTune($"{reason} - best Kp={bestKp:F3} after {_yawIteration} iteration(s) (see result panel).");
        }

        void ApplyYawTuneResult()
        {
            if (_yawTuneResult is not { } r) return;
            _yawPid.Kp = r.Kp; _yawPid.Ki = r.Ki; _yawPid.Kd = r.Kd; _yawPid.Reset();
        }

        // --- Tilt-response auto-tune (🎯 Auto-Tune > Tilt Response) --------------------------------
        // Rides the EXISTING Line Pass flight (StartLinePass/DriveLinePass) as-is - no new flight-control
        // math needed. Just samples the ACTUAL measured pitch/roll (not the commanded _pitch/_roll
        // fields) on its own cadence, independent of what's driving the flight, so it captures the whole
        // physical response: the acceleration ramp at the start (t <= OrbitRampSec, the same ramp
        // constant Line Pass itself eases in over) AND the deceleration tail after StopLinePass ends the
        // pass - ControlLoop's own decel smoothing keeps easing the commanded velocity down for a bit
        // after _pitch/_roll snap to 0, and that easing-down is exactly what shows up as tilt here.
        volatile bool _tiltTuneRecording;
        float _tiltTuneMaxAllowedDeg = 8f;          // operator-set target ceiling for peak tilt
        double _tiltTuneStartSec;
        double? _tiltTunePassEndSec;
        const double TiltTuneTailSec = 4.0;         // keep sampling this long after the pass reports done
        readonly List<(double T, float PitchDeg, float RollDeg)> _tiltTuneSamples = new();
        readonly record struct TiltTuneResult(float PeakAccelDeg, float PeakDecelDeg, double SettleSec, float RecommendedAggressiveness, string Note);
        TiltTuneResult? _tiltTuneResult;
        Action<string>? _onTiltTuneDone;   // one-shot, same contract as _onOrbitDone/_onLinePassDone/_onAltTuneDone

        void StartTiltTune()
        {
            _tiltTuneSamples.Clear();
            _tiltTuneResult = null;
            _tiltTunePassEndSec = null;
            _tiltTuneStartSec = _controlSw.Elapsed.TotalSeconds;
            _tiltTuneRecording = true;
            StartLinePass();
        }

        // Manual stop - ends the underlying Line Pass (same abort path as the 🏁 button) and drops the
        // recording immediately rather than waiting out the tail window.
        void StopTiltTune(string why)
        {
            _tiltTuneRecording = false;
            StopLinePass(why);
            var done = _onTiltTuneDone; _onTiltTuneDone = null;
            done?.Invoke(why);
        }

        async Task TiltTuneLoop(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    if (_tiltTuneRecording)
                    {
                        double now = _controlSw.Elapsed.TotalSeconds;
                        _tiltTuneSamples.Add((now - _tiltTuneStartSec, _pitchDeg, _rollDeg));
                        if (!_linePassing)
                        {
                            _tiltTunePassEndSec ??= now;
                            if (now - _tiltTunePassEndSec >= TiltTuneTailSec)
                            {
                                _tiltTuneRecording = false;
                                ComputeTiltTuneResult();
                                string msg = $"Tilt tune complete - peak accel {_tiltTuneResult?.PeakAccelDeg:F1}°, peak decel {_tiltTuneResult?.PeakDecelDeg:F1}° (see result panel).";
                                UiInvoke(() => _lblSurvey.Text = msg);
                                var done = _onTiltTuneDone; _onTiltTuneDone = null;
                                done?.Invoke(msg);
                            }
                        }
                    }
                    await Task.Delay(50, ct);
                }
            }
            catch (OperationCanceledException) { }
        }

        // Splits the recorded pitch/roll-vs-time curve into an acceleration window (t <= OrbitRampSec,
        // the ramp Line Pass itself eases speed in over) and a deceleration/tail window (from when the
        // pass ended onward), takes the peak tilt magnitude in each, and recommends a Tilt aggressiveness
        // scaled down proportionally if the worst peak exceeded the operator's target - a bounded,
        // single-pass-then-report adjustment, not an iterative search, matching the altitude tune's shape.
        void ComputeTiltTuneResult()
        {
            try
            {
                string path = Path.Combine(AppContext.BaseDirectory, $"tilt_tune_{DateTime.Now:yyyyMMdd_HHmmss}.csv");
                var sb = new System.Text.StringBuilder("SecondsSincePassStart,PitchDeg,RollDeg\n");
                foreach (var (t, p, r) in _tiltTuneSamples) sb.Append(t.ToString("F2")).Append(',').Append(p.ToString("F2")).Append(',').Append(r.ToString("F2")).Append('\n');
                File.WriteAllText(path, sb.ToString());
            }
            catch { }

            double decelStartT = (_tiltTunePassEndSec ?? _tiltTuneStartSec) - _tiltTuneStartSec;
            float peakAccel = 0f, peakDecel = 0f;
            foreach (var (t, p, r) in _tiltTuneSamples)
            {
                float mag = Math.Max(Math.Abs(p), Math.Abs(r));
                if (t <= OrbitRampSec) peakAccel = Math.Max(peakAccel, mag);
                if (t >= decelStartT) peakDecel = Math.Max(peakDecel, mag);
            }

            bool foundSettle = false;
            double settleSec = TiltTuneTailSec;
            foreach (var (t, p, r) in _tiltTuneSamples)
            {
                if (t < decelStartT) continue;
                if (Math.Max(Math.Abs(p), Math.Abs(r)) < 1.0f) { settleSec = t - decelStartT; foundSettle = true; break; }
            }
            if (!foundSettle) settleSec = TiltTuneTailSec;

            float peak = Math.Max(peakAccel, peakDecel);
            float recommended = _tiltAggressiveness;
            string note;
            if (peak > _tiltTuneMaxAllowedDeg)
            {
                // Scale down roughly proportionally to how far over target the peak was. Floored at 2%
                // so the stick never goes completely dead.
                recommended = Math.Clamp(_tiltAggressiveness * (_tiltTuneMaxAllowedDeg / peak), 0.02f, 1f);
                note = $"Peak tilt {peak:F1}° exceeded your {_tiltTuneMaxAllowedDeg:F1}° target - recommending a lower Tilt aggressiveness.";
            }
            else note = $"Peak tilt {peak:F1}° was already within your {_tiltTuneMaxAllowedDeg:F1}° target.";

            _tiltTuneResult = new TiltTuneResult(peakAccel, peakDecel, settleSec, recommended, note);
        }

        // Manual, explicit - same reasoning as ApplyAltTuneResult.
        void ApplyTiltTuneResult()
        {
            if (_tiltTuneResult is not { } r) return;
            _tiltAggressiveness = r.RecommendedAggressiveness;
            _sldTiltAggression.Value = (int)Math.Round(_tiltAggressiveness * 100f);
        }

        static double NormalizeDeg(double d) { while (d > 180) d -= 360; while (d < -180) d += 360; return d; }
        static double NormalizeRad(double a) { while (a > Math.PI) a -= 2 * Math.PI; while (a < -Math.PI) a += 2 * Math.PI; return a; }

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
                            // Mini-map trail (DrawMiniMap) - same "only record real movement" dedup
                            // TriangulationStore.UpdateDronePosition already uses, so a long hover
                            // doesn't pad the list with thousands of identical points. Capped so an
                            // all-day session can't grow this unbounded; oldest points drop first.
                            if (_miniMapTrail.Count == 0 || RayGeometry.Distance(_droneX, _droneY, _miniMapTrail[^1].X, _miniMapTrail[^1].Y) > 0.5)
                            {
                                _miniMapTrail.Add((_droneX, _droneY));
                                if (_miniMapTrail.Count > MiniMapTrailCap) _miniMapTrail.RemoveAt(0);
                            }
                            _droneVzMps = (float)-t.VzMps;   // climb-rate convention (+ = climbing), matching _droneAltM's own sign flip - ControlLoop's idle-hold needs the REAL measured rate, not just our own commanded _curVz easing toward zero
                            _droneHorizSpeedMps = (float)Math.Sqrt(t.VxMps * t.VxMps + t.VyMps * t.VyMps);
                            {
                                double nowSec = _controlSw.Elapsed.TotalSeconds;
                                if (!double.IsNaN(_lastYawSampleSec))
                                {
                                    double dtSec = nowSec - _lastYawSampleSec;
                                    if (dtSec > 0.01) _droneYawRateDegPerSec = (float)(NormalizeDeg(_yawDeg - _lastYawSampleDeg) / dtSec);
                                }
                                _lastYawSampleDeg = _yawDeg; _lastYawSampleSec = nowSec;
                            }
                            _triangulation.UpdateDronePosition(t.X, t.Y, t.Lat, t.Lon);
                            _pointCloud.UpdateDronePosition(t.X, t.Y, -t.Z, t.Lat, t.Lon);
                            string landed = t.LandedState == 0 ? "Landed" : "Flying";
                            // NED: +z is down, so altitude/climb-rate are the negation of Z/VzMps.
                            double heading = t.YawDeg < 0 ? t.YawDeg + 360 : t.YawDeg;
                            double groundSpeed = Math.Sqrt(t.VxMps * t.VxMps + t.VyMps * t.VyMps);
                            // 6dp is ~0.1m of latitude - any more is noise, any less loses real position.
                            // 2dp on altitude = centimetre resolution (20.10 m = 20 m 10 cm).
                            string text = $"Altitude: {-t.Z:F2} m\r\n" +
                                          $"Heading: {heading:F0} deg\r\n" +
                                          $"Pitch: {t.PitchDeg:F1} deg   Roll: {t.RollDeg:F1} deg\r\n" +
                                          $"Speed: {groundSpeed:F1} m/s   Climb: {-t.VzMps:F1} m/s\r\n" +
                                          $"GPS: {t.Lat:F6}, {t.Lon:F6}   ({t.GpsAltM:F1} m MSL)\r\n" +
                                          $"pos (x,y,z): {t.X:F2}, {t.Y:F2}, {t.Z:F2} m\r\n" +
                                          $"state: {landed}";

                            // Lit only while a correction is actually fresh (within the last 400ms) and
                            // non-trivial in size - AltitudeHoldThrottle simply isn't called at all once
                            // idle-hold disengages (stick moved) or an autopilot loop isn't running, so a
                            // stale reading here means "nothing's correcting right now", not "correcting
                            // to zero".
                            double lightNowSec = _controlSw.Elapsed.TotalSeconds;
                            bool altCorrecting = (lightNowSec - _lastAltCorrectionSec) < 0.4 && Math.Abs(_lastAltCorrection) > 0.03f;
                            Color altColor = !altCorrecting ? Color.DimGray
                                : _lastAltCorrection > 0 ? Color.LimeGreen : Color.OrangeRed;
                            // Horizontal/yaw corrections don't have a natural "direction" colour the way
                            // climb/descent does (any heading could be "correcting"), so both just light
                            // up a single colour (cyan/yellow) rather than trying to encode a direction.
                            bool horizCorrecting = (lightNowSec - _lastHorizCorrectionSec) < 0.4 && Math.Abs(_lastHorizCorrection) > 0.03f;
                            Color horizColor = horizCorrecting ? Color.Cyan : Color.DimGray;
                            bool yawCorrecting = (lightNowSec - _lastYawCorrectionSec) < 0.4 && Math.Abs(_lastYawCorrection) > 0.03f;
                            Color yawColor = yawCorrecting ? Color.Gold : Color.DimGray;

                            UiInvoke(() =>
                            {
                                _telemetry.Text = text;
                                RepositionCorrectionLights();
                                _altCorrectionLight.BackColor = altColor;
                                _horizCorrectionLight.BackColor = horizColor;
                                _yawCorrectionLight.BackColor = yawColor;
                            });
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
                                if (_detectEnabled || _cloudEnabled || _linesEnabled)
                                {
                                    lock (_fullFrameLock)
                                    {
                                        _latestFullFrame?.Dispose();
                                        _latestFullFrame = (Bitmap)frame.Clone();
                                        // Pin the pose to the frame it was captured with, so the point
                                        // cloud projects rays from where the drone actually was, not
                                        // wherever telemetry has drifted to by the time inference lands.
                                        _latestFramePose = new FramePose(_droneX, _droneY, _droneAltM,
                                            _yawDeg, _pitchDeg, _rollDeg, _cameraTiltRad, _cameraFovDeg, DateTime.UtcNow);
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
                    // Cloud with a segmentation model takes over the frame (real mask outlines feed the
                    // cloud AND the box overlay/2D map). Otherwise the plain box detector runs - which
                    // still feeds the cloud from box edges when Cloud is on but no seg model is present.
                    if (_cloudEnabled && EnsureSeg())
                    {
                        await RunSegFrame();
                    }
                    else if (_detectEnabled)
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
                            Bitmap? snapshot; FramePose pose;
                            lock (_fullFrameLock) { snapshot = _latestFullFrame != null ? (Bitmap)_latestFullFrame.Clone() : null; pose = _latestFramePose; }
                            if (snapshot != null)
                            {
                                var size = snapshot.Size;
                                var dets = _yolo.Detect(snapshot).Where(d => d.Confidence >= MinDetectConf).ToList();
                                snapshot.Dispose();

                                // Stash for the Space hotkey (focused crosshair capture).
                                lock (_captureStashLock)
                                    _captureStash = (dets.Select(d => (d.Label, d.Box, StableClassId(d.Label), d.Confidence)).ToList(), size, pose);

                                // Feed the triangulation map: each box's true azimuth (CameraModel.
                                // AzimuthDeg - exact at any tilt/pitch/roll, see its own doc comment for
                                // why this replaced the old yaw+pixel-offset approximation) becomes a
                                // world-frame bearing line. The RETURNED fix (once >=2 sightings have
                                // converged) doubles as the point cloud's depth anchor below - see
                                // ProjectDetectionToCloud for why that's needed.
                                if (dets.Count > 0)
                                {
                                    var cam = CameraModel.Build(pose.X, pose.Y, pose.AltM, pose.YawDeg, pose.PitchDeg,
                                        pose.RollDeg, pose.TiltRad, CameraOffsetX, CameraOffsetZ, pose.FovDeg, size.Width, size.Height);
                                    float ox = _droneX, oy = _droneY;
                                    foreach (var (label, box, conf) in dets)
                                    {
                                        if (!ClassifyDetection(label, out var canonLabel, out var canonClassId)) continue;
                                        float bx = box.Left + box.Width / 2f, by = box.Top + box.Height / 2f;
                                        double bearingDeg = cam.AzimuthDeg(bx, by);
                                        var fusedXY = _triangulation.AddAutoDetection(canonLabel, ox, oy, bearingDeg);

                                        if (_cloudEnabled)
                                        {
                                            var samples = new (float U, float V, bool Boundary)[]
                                            {
                                                (box.Left, box.Bottom, true), (box.Right, box.Bottom, true),
                                                (bx, by, true)
                                            };
                                            ProjectDetectionToCloud(cam, box, canonClassId, canonLabel, conf, pose.When, samples, fusedXY);
                                        }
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
                                    _detections = dets; _detectionSourceSize = size; _segBoundaryPts = new(); _detectLog.Text = status; RecomposeVideo();
                                });
                            }
                            else
                            {
                                UiInvoke(() => { if (_detectEnabled) _detectLog.Text = "YOLO: waiting for a video frame..."; });
                            }
                        }
                    }

                    // Independent of the Cloud/Detect branch above - lines are their own experimental
                    // overlay, not exclusive with either. Throttled to ~4Hz (see _lastLineRunUtc) so it
                    // doesn't stack a third full-resolution inference pass onto every 30ms tick.
                    if (_linesEnabled && (DateTime.UtcNow - _lastLineRunUtc).TotalMilliseconds >= 250)
                    {
                        _lastLineRunUtc = DateTime.UtcNow;

                        // Cheap check BEFORE touching the frame at all: if the drone hasn't actually
                        // moved and no Lines setting changed since the last pass, re-running LSD/graph/
                        // lift would just reproduce the same result while still costing the same CPU -
                        // and, while stationary, kept re-adding near-duplicate edges into _lineCloud3D's
                        // capped ring buffer, pushing out older real structure faster than necessary
                        // (part of why the wireframe looked like it was "disappearing" while sitting
                        // still). Once actually moving (or a slider changes), this falls through to the
                        // real pipeline below exactly as before.
                        FramePose linePoseCheck;
                        lock (_fullFrameLock) linePoseCheck = _latestFramePose;
                        var sliderSnapshot = (_sldLineMergeRadius.Value, _sldLineMinLength.Value, _sldLineCollinearTol.Value,
                            _sldLineParallelAngleTol.Value, _sldLineParallelOffsetTol.Value, _sldLineParallelMaxGap.Value,
                            _sldLineMaxLiftLenM.Value, _sldLineMinLiftLenM.Value, _sldLineVerticalTol.Value, _sldLineMaxWallHeightM.Value);
                        bool unchanged = _lastLineProcessedPose is { } lp && PoseRoughlyEqual(lp, linePoseCheck)
                            && _lastLineSliderSnapshot == sliderSnapshot;

                        if (unchanged)
                        {
                            string idleStatus = _lastLineStatus.Length > 0 ? _lastLineStatus + "  [idle - no motion]" : "Lines: idle - no motion yet";
                            UiInvoke(() => { if (_linesEnabled) _detectLog.Text = idleStatus; });
                            await Task.Delay(30, ct);
                            continue;
                        }

                        // Capture-cadence spacing (see the sliders' own field comments): the pose DID
                        // change (we're past the unchanged check above), but only actually spend a real
                        // LSD/lift pass once every ENABLED requirement is met - otherwise an automated
                        // orbit/path run fires a capture every ~250ms regardless of real motion, piling
                        // near-duplicate detections of the same edge into LineCloud3D. Only gates when the
                        // slider settings themselves are unchanged - a deliberate slider tweak (live
                        // tuning) should still show its effect immediately, not wait for enough motion.
                        if (_lastLineProcessedPose is { } lastAccepted && _lastLineSliderSnapshot is { } lastSnap && lastSnap.Equals(sliderSnapshot))
                        {
                            double elapsedMs = (DateTime.UtcNow - _lastLineCaptureAcceptedUtc).TotalMilliseconds;
                            double distCm = Math.Sqrt(Math.Pow(linePoseCheck.X - lastAccepted.X, 2) + Math.Pow(linePoseCheck.Y - lastAccepted.Y, 2)) * 100.0;
                            float rawYawDelta = Math.Abs(linePoseCheck.YawDeg - lastAccepted.YawDeg) % 360f;
                            double rotDeg = rawYawDelta > 180f ? 360f - rawYawDelta : rawYawDelta;
                            bool timeOk = _sldLineCaptureMinTimeMs.Value <= 0 || elapsedMs >= _sldLineCaptureMinTimeMs.Value;
                            bool distOk = _sldLineCaptureMinDistCm.Value <= 0 || distCm >= _sldLineCaptureMinDistCm.Value;
                            bool rotOk = _sldLineCaptureMinRotDeg.Value <= 0 || rotDeg >= _sldLineCaptureMinRotDeg.Value;
                            if (!(timeOk && distOk && rotOk))
                            {
                                string waitStatus = (_lastLineStatus.Length > 0 ? _lastLineStatus : "Lines") +
                                    $"  [waiting for {distCm:F0}cm/{rotDeg:F1}°/{elapsedMs:F0}ms]";
                                UiInvoke(() => { if (_linesEnabled) _detectLog.Text = waitStatus; });
                                await Task.Delay(30, ct);
                                continue;
                            }
                        }
                        _lastLineProcessedPose = linePoseCheck;
                        _lastLineSliderSnapshot = sliderSnapshot;
                        _lastLineCaptureAcceptedUtc = DateTime.UtcNow;

                        Bitmap? lineSnapshot; FramePose linePose;
                        lock (_fullFrameLock) { lineSnapshot = _latestFullFrame != null ? (Bitmap)_latestFullFrame.Clone() : null; linePose = _latestFramePose; }
                        if (lineSnapshot != null)
                        {
                            var size = lineSnapshot.Size;
                            var segs = CvLineDetector.Detect(lineSnapshot);
                            lineSnapshot.Dispose();
                            // Cluster before handing to the UI thread - this is real CPU work (O(n^2) over
                            // endpoints) and has no business blocking RecomposeVideo.
                            var graph = CvLineDetector.LastError == null
                                ? LineGraph.Build(segs,
                                    mergeRadiusPx: _sldLineMergeRadius.Value,
                                    minEdgeLengthPx: _sldLineMinLength.Value,
                                    collinearToleranceDeg: _sldLineCollinearTol.Value,
                                    parallelAngleToleranceDeg: _sldLineParallelAngleTol.Value,
                                    parallelOffsetTolerancePx: _sldLineParallelOffsetTol.Value,
                                    parallelMaxGapPx: _sldLineParallelMaxGap.Value)
                                : new LineGraph();

                            // 3D lift (LineGraphLift.cs) - ground-cast (Z=0) trusted vertices through the
                            // pose this exact frame was captured with, then borrow height for elevated
                            // (roofline/wall-top) vertices off a connected, ground-trusted vertical wall
                            // edge. Ground-ground edges still get the starburst-rejecting length cap;
                            // edges touching a vertical-derived vertex don't need it (different failure
                            // mode - see LineGraphLift's own doc comment).
                            if (graph.Edges.Count > 0)
                            {
                                var cam = CameraModel.Build(linePose.X, linePose.Y, linePose.AltM, linePose.YawDeg,
                                    linePose.PitchDeg, linePose.RollDeg, linePose.TiltRad, CameraOffsetX, CameraOffsetZ,
                                    linePose.FovDeg, size.Width, size.Height);
                                double maxLiftLenM = _sldLineMaxLiftLenM.Value;
                                var lift = LineGraphLift.Lift(graph, cam, _pointCloud.GroundZ, _pointCloud.MaxGroundRangeM,
                                    maxLiftLenM, _sldLineVerticalTol.Value, _sldLineMaxWallHeightM.Value);
                                double minLiftLenM = _sldLineMinLiftLenM.Value;
                                var lifted = new List<(Vec3, Vec3)>();
                                foreach (var (a, b) in graph.Edges)
                                {
                                    if (lift.Positions[a] is not { } pa || lift.Positions[b] is not { } pb) continue;
                                    double edgeLenM = (pa - pb).Length;
                                    bool bothGround = lift.GroundTrusted[a] && lift.GroundTrusted[b];
                                    if (bothGround && edgeLenM > maxLiftLenM) continue;
                                    if (edgeLenM < minLiftLenM) continue;   // too small to be a house/street/walkway - texture/clutter
                                    lifted.Add((pa, pb));
                                }
                                if (lifted.Count > 0) _lineCloud3D.AddEdges(lifted);
                            }

                            string status = CvLineDetector.LastError != null
                                ? $"Lines: error - {CvLineDetector.LastError}"
                                : $"Lines: {graph.Edges.Count} edges / {graph.Vertices.Count} vertices (from {segs.Count} raw, {CvLineDetector.LastRunMs}ms)";
                            _lastLineStatus = status;
                            UiInvoke(() =>
                            {
                                if (!_linesEnabled) return;
                                _lineGraph = graph; _lineSourceSize = size; _detectLog.Text = status; RecomposeVideo();
                            });
                        }
                        else
                        {
                            UiInvoke(() => { if (_linesEnabled) _detectLog.Text = "Lines: waiting for a video frame..."; });
                        }
                    }
                    await Task.Delay(30, ct);
                }
            }
            catch (OperationCanceledException) { }
        }

        // Projects one detection into the point cloud. The depth anchor is, in priority order:
        //   1) fusedXY - the object's position from TriangulationStore's multi-viewpoint bearing
        //      intersection (>=2 sightings from DIFFERENT drone positions already converged, via the
        //      same math the 2D map uses). Well-conditioned when the bearings genuinely diverge (a real
        //      orbit); BUT if they're nearly collinear (e.g. flying mostly straight at/past the object
        //      rather than around it), that least-squares solve has no built-in distance limit and can
        //      swing arbitrarily far along the poorly-constrained direction - confirmed from a real
        //      export where one "car" spanned 60m in X but 374m in Y. So fusedXY is sanity-checked
        //      against MaxGroundRangeM before being trusted; if it fails, fall through to (2) instead
        //      of injecting a wild point.
        //   2) a single-frame ground-cast off the box's bottom-centre pixel - a rough placeholder
        //      (replaced by (1) once a well-conditioned multi-view fix lands), and also the bounded
        //      fallback when (1) is rejected.
        // Once the anchor (X,Y) is known, every OTHER sampled pixel is placed at that SAME depth along
        // the camera boresight (CameraModel.ProjectAtDepth) instead of being ground-cast independently,
        // which is what gives the object real vertical extent - a standing, roughly object-shaped
        // cluster instead of a flat fan. If ContactOnly is set, only the anchor point is kept (a sparse
        // "LiDAR return" look) and the billboard fill is skipped entirely.
        void ProjectDetectionToCloud(CameraModel cam, Rectangle box, int classId, string label, float conf,
            DateTime when, IReadOnlyList<(float U, float V, bool Boundary)> samples, (double X, double Y)? fusedXY)
        {
            float bx = box.Left + box.Width / 2f;
            var baseRay = cam.Ray(bx, box.Bottom);

            // Billboard DEPTH anchor. fusedXY (multi-view bearing triangulation) is preferred when it's
            // converged - this was the ORIGINAL documented intent above, but the code here had it
            // backwards (ground-cast checked first, fused only as fallback), which meant fused almost
            // never actually got used: a downward ray hits the ground plane in nearly every real
            // detection, so the ground-cast branch nearly always won first regardless of how good the
            // triangulated fix was. Confirmed from a real diag log (2026-07-27) why that mattered: the
            // single-frame ground-cast depends on the box-bottom pixel's elevation angle, which a
            // level/lightly-tilted camera barely moves during active forward flight (pitch is busy
            // doing locomotion, not tracking the target) - so the "ground point" ends up riding along
            // with the drone's own translation instead of converging (one export showed the drone
            // travel ~17.6m and the supposedly-fixed point move ~21m in lockstep). Azimuth-based
            // triangulation doesn't share that weakness - it's well-conditioned from any lateral motion
            // - and Stage 1's condition-number guard on RayGeometry.Fuse now rejects exactly the
            // collinear-flight case that originally motivated demoting it to a fallback. Ground-cast
            // remains the fallback for an unconverged first sighting, or when fused fails its own
            // MaxGroundRangeM sanity check below.
            var groundCast = RayGeometry3D.IntersectGround(baseRay, _pointCloud.GroundZ, _pointCloud.MaxGroundRangeM);
            (double X, double Y)? fused = fusedXY is { } f &&
                RayGeometry.Distance(f.X, f.Y, cam.Origin.X, cam.Origin.Y) <= _pointCloud.MaxGroundRangeM
                ? f : null;

            Vec3 basePt; bool usedFused;
            if (fused is { } fx) { basePt = new Vec3(fx.X, fx.Y, -_pointCloud.GroundZ); usedFused = true; }
            else if (groundCast is { } gc) { basePt = gc; usedFused = false; }
            else return;

            // Feed the live world-model registry (one primitive per real object), independent of the
            // point-cloud fill below - runs for every passive detection, before any ContactOnly/other
            // early return. Position is the ground-contact point converted to up-positive world Z;
            // width/height are the rough box span at this object's depth (see CameraModel.EstimateSpanM).
            double objDepth = (basePt - cam.Origin).Dot(cam.Forward);
            if (objDepth > 0)
            {
                var (wM, hM) = cam.EstimateSpanM(box.Left, box.Top, box.Right, box.Bottom, objDepth);
                _worldObjects.Observe(label, classId, new Vec3(basePt.X, basePt.Y, -basePt.Z), wM, hM, conf, when);
            }

            _pointCloud.AddGroundObservation(basePt, classId, label, conf, when);
            // For multi-view fusion, bucket by the STABLE triangulated fix (fused), not the billboard
            // depth: bucketing rays by their own single-view ground-cast would be circular (see
            // AddRayObservation's comment). Null falls back to the ray's own cast there.
            _pointCloud.AddRayObservation(baseRay, classId, label, conf, when, fused);
            if (_pointCloud.ContactOnly) return;

            double depth = (basePt - cam.Origin).Dot(cam.Forward);
            if (depth <= 0) return;

            // Depth-inflation guard: only needed when the depth anchor is the single-frame ground-cast
            // fallback (!usedFused) - that's the noisy case where a bad depth reading can splat a small
            // object into a giant flat sheet (this is what turned a 2 m deer into a 15 m blob). Once
            // fusedXY has actually converged, the depth comes from a well-conditioned multi-view fix
            // (Stage 1 guards its own conditioning) rather than one noisy ray, so it's trustworthy
            // regardless of the object's apparent size - skip the guard and always do the full
            // mask-outline fill, instead of collapsing a confidently-triangulated deer/car down to a
            // single point the way an untriangulated one still should be.
            if (!usedFused)
            {
                var (widthM, _) = cam.EstimateSpanM(box.Left, box.Top, box.Right, box.Bottom, depth);
                if (widthM > _pointCloud.MaxObjectSpanM) return;
            }

            foreach (var (u, v, isBoundary) in samples)
            {
                var ray = cam.Ray(u, v);
                var pt = cam.ProjectAtDepth(ray, depth);
                _pointCloud.AddGroundObservation(pt, classId, label, conf, when);
                if (isBoundary) _pointCloud.AddRayObservation(ray, classId, label, conf, when, fused);
            }
        }

        // --- Focused crosshair capture (Space hotkey) ---------------------------------------------
        // The passive loop folds every detection every frame, which is what scattered one object
        // across three clusters. Focused capture is the deliberate alternative: the operator aims -
        // put the object in the crosshair, wait for the level-lock ring (drone level, camera at a
        // known reference tilt), tap Space - and ONLY the detection under the frame centre is folded
        // in: a clean bearing (a centred object sits on the yaw axis, so heading IS the bearing) plus
        // its ground-contact point, and the same ray goes to the multi-view fusion bucket. Capture
        // from a few positions and those bearings cross to pin that one object. Deliberately least-
        // invasive: no billboard fill (that stays for the passive mode and the coming space-carver).
        // Use it with Detect ON but continuous Cloud OFF to capture without the firehose running.
        void CaptureFocusedObject()
        {
            (List<(string Label, Rectangle Box, int ClassId, float Conf)> Dets, Size FrameSize, FramePose Pose)? snap;
            lock (_captureStashLock) snap = _captureStash;
            if (snap is not { } st || st.Dets.Count == 0)
            {
                UiInvoke(() => _lblSurvey.Text = "Capture: no detections yet - turn Detect or Cloud ON and aim.");
                return;
            }

            double ccx = st.FrameSize.Width / 2.0, ccy = st.FrameSize.Height / 2.0;
            // The object under the crosshair: prefer a box that actually contains the centre (smallest
            // such box wins - the most specific), else the nearest box centre within a small margin so a
            // near-miss aim still catches it.
            (string Label, Rectangle Box, int ClassId, float Conf)? best = null;
            double bestScore = double.MaxValue;
            double margin = st.FrameSize.Width * 0.12;
            foreach (var d in st.Dets)
            {
                bool contains = d.Box.Contains((int)ccx, (int)ccy);
                double dcx = d.Box.Left + d.Box.Width / 2.0 - ccx;
                double dcy = d.Box.Top + d.Box.Height / 2.0 - ccy;
                double dist = Math.Sqrt(dcx * dcx + dcy * dcy);
                if (!contains && dist > margin) continue;
                // Containing boxes (score = area) all sort ahead of any non-containing one (score = 1e9+dist).
                double score = contains ? d.Box.Width * (double)d.Box.Height : 1e9 + dist;
                if (score < bestScore) { bestScore = score; best = d; }
            }
            if (best is not { } obj)
            {
                UiInvoke(() => _lblSurvey.Text = "Capture: nothing in the crosshair - centre the object first.");
                return;
            }

            var pose = st.Pose;
            var cam = CameraModel.Build(pose.X, pose.Y, pose.AltM, pose.YawDeg, pose.PitchDeg, pose.RollDeg,
                pose.TiltRad, CameraOffsetX, CameraOffsetZ, pose.FovDeg, st.FrameSize.Width, st.FrameSize.Height);

            float bcx = obj.Box.Left + obj.Box.Width / 2f, bcy = obj.Box.Top + obj.Box.Height / 2f;
            var fusedXY = _triangulation.AddAutoDetection(obj.Label, pose.X, pose.Y, cam.AzimuthDeg(bcx, bcy));

            var baseRay = cam.Ray(bcx, obj.Box.Bottom);
            (double X, double Y)? fused = fusedXY is { } f &&
                RayGeometry.Distance(f.X, f.Y, cam.Origin.X, cam.Origin.Y) <= _pointCloud.MaxGroundRangeM ? f : null;
            var groundCast = RayGeometry3D.IntersectGround(baseRay, _pointCloud.GroundZ, _pointCloud.MaxGroundRangeM);
            // fusedXY preferred first - same reasoning as ProjectDetectionToCloud's anchor priority.
            if (fused is { } fx) _pointCloud.AddGroundObservation(new Vec3(fx.X, fx.Y, -_pointCloud.GroundZ), obj.ClassId, obj.Label, obj.Conf, pose.When);
            else if (groundCast is { } gc) _pointCloud.AddGroundObservation(gc, obj.ClassId, obj.Label, obj.Conf, pose.When);
            _pointCloud.AddRayObservation(baseRay, obj.ClassId, obj.Label, obj.Conf, pose.When, fused);

            // Lock onto this object so the passive cloud now folds in ONLY it, force-labelled, ignoring
            // everything else and immune to YOLO label flicker (Esc to unlock). Prefer the triangulated
            // fix as the lock point; fall back to the single-frame ground-cast.
            if (fused is { } lf) { _scanTarget = new ScanTarget(lf.X, lf.Y, obj.ClassId, obj.Label, null, null); ClearCarveBuffer(); }
            else if (groundCast is { } lg) { _scanTarget = new ScanTarget(lg.X, lg.Y, obj.ClassId, obj.Label, null, null); ClearCarveBuffer(); }

            string fix = fused is { } ff ? $"fix ~({ff.X:F0},{ff.Y:F0})" : "bearing only - capture another angle";
            UiInvoke(() => _lblSurvey.Text = $"Locked on '{obj.Label}' - {fix}, cloud {_pointCloud.Count} pts (Esc to unlock)");
        }

        // Runs VoxelCarver.Carve over whatever's been buffered while the current target was locked (see
        // _carveBuffer's doc comment) and injects the resulting shell into the cloud - the real fix for
        // the billboard fill's blobbiness, not another tuning pass on it. Task.Run + UiInvoke, same shape
        // as Safe(...), but with richer status text than a plain ok/failed string since the carve's own
        // counts (shell size, survived/total voxels, frame count, elapsed time) are the actual evidence
        // of whether it worked.
        void Solidify()
        {
            if (_solidifying) return;
            if (_scanTarget is not { } tgt) { UiInvoke(() => _lblSurvey.Text = "Solidify: lock a target first (aim + Space)."); return; }

            List<VoxelCarver.CarveFrame> frames;
            lock (_carveBufferLock) frames = new List<VoxelCarver.CarveFrame>(_carveBuffer);
            if (frames.Count < MinCarveFrames)
            {
                UiInvoke(() => _lblSurvey.Text = $"Solidify: only {frames.Count} buffered frame(s) - orbit the target more before solidifying.");
                return;
            }

            _solidifying = true;
            UiInvoke(() => { _btnSolidify.Enabled = false; _lblSurvey.Text = $"Solidifying '{tgt.Label}' from {frames.Count} views..."; });
            RunCarve(tgt, frames, () => UiInvoke(() => _btnSolidify.Enabled = true));
        }

        // Shared by the manual Solidify button and MaybeLiveCarve's periodic re-carve during an active
        // orbit. Anchors the carve box on the target's OWN measured ground point (tgt.BaseZ, from the
        // multi-view ray fusion in RunSegFrame's locked branch) when one has converged, falling back to
        // the global _pointCloud.GroundZ only for a target not yet self-corrected - see _scanTarget's own
        // doc comment for why a global constant alone made the carve box silently miss any object not
        // sitting at the takeoff pad's exact elevation (every voxel fails the silhouette test in every
        // frame, producing a 0-point shell that used to read just like a healthy result).
        void RunCarve(ScanTarget tgt, List<VoxelCarver.CarveFrame> frames, Action? onDone = null)
        {
            double groundZ = tgt.BaseZ ?? (tgt.CenterZ is { } cz ? cz + CarveHeightM / 2.0 : _pointCloud.GroundZ);
            var region = new VoxelCarver.CarveRegion(tgt.X, tgt.Y, groundZ, CarveRadiusM, CarveHeightM, CarveVoxelM);
            int classId = tgt.ClassId; string label = tgt.Label;
            float avgConf = frames.Average(f => f.Mask.Confidence);

            Task.Run(() =>
            {
                try
                {
                    var result = VoxelCarver.Carve(region, frames);
                    string msg;
                    if (result.ShellPoints.Count < 5)
                    {
                        // Leave the cloud untouched on a bad carve - injecting a handful of likely-noise
                        // points (or wiping whatever WAS there for this label) on a "probably missed the
                        // object" result would just make things worse, not better.
                        msg = $"Solidify '{label}': only {result.ShellPoints.Count} shell pt(s) ({result.VoxelsSurvived}/{result.VoxelsTotal} survived) - carve box likely missed the object. Re-lock (Space) closer/centred and orbit more before retrying.";
                    }
                    else
                    {
                        // Replace, don't pile onto, whatever this label already had - both the coarse
                        // "billboard fill" folded in while the object was only passively watched (before
                        // it got locked), and any shell this same RunCarve injected on a previous
                        // MaybeLiveCarve cycle. Without this, a correct carved shell just accumulates
                        // next to stale points forever instead of superseding them, which is exactly the
                        // "recognizable shape buried under an unrelated blob" a real export showed.
                        _pointCloud.RemoveLabel(label);

                        // Tighten the point cloud's own merge tolerance to match the carve's grid
                        // resolution while injecting - otherwise the existing nearest-neighbour merge
                        // (still at whatever coarser VoxelSizeM the Detail slider was left at) would
                        // immediately weld the shell's closely-spaced points back into a handful of
                        // points, reintroducing blobbiness through the insertion path even though the
                        // carve itself worked. Restored right after (not left tightened for the rest of
                        // the session, which used to spray near-duplicate points for every ordinary
                        // object scanned afterward).
                        double prevVoxelSize = _pointCloud.VoxelSizeM, prevMergeDist = _pointCloud.MergeDistanceM;
                        _pointCloud.VoxelSizeM = CarveVoxelM;
                        _pointCloud.MergeDistanceM = CarveVoxelM * 1.2;
                        var when = DateTime.UtcNow;
                        foreach (var p in result.ShellPoints)
                            _pointCloud.AddGroundObservation(p, classId, label, avgConf, when);
                        _pointCloud.VoxelSizeM = prevVoxelSize;
                        _pointCloud.MergeDistanceM = prevMergeDist;

                        msg = $"Solidified '{label}': {result.ShellPoints.Count} shell pts ({result.VoxelsSurvived}/{result.VoxelsTotal} survived), " +
                              $"{result.FramesUsed} views, {result.Elapsed.TotalSeconds:F1}s. Open Cloud View to inspect.";
                    }
                    UiInvoke(() => _lblSurvey.Text = msg);
                }
                catch (Exception ex) { UiInvoke(() => _lblSurvey.Text = $"Solidify failed: {ex.Message}"); }
                finally { _solidifying = false; onDone?.Invoke(); }
            });
        }

        // Every lock/re-lock site clears _carveBuffer for a fresh capture window - also reset the live-
        // carve frame-count watermark here, in one place, so it can't be left stale at a high number from
        // a previous target and starve MaybeLiveCarve on the new one (frames.Count would have to climb
        // back past the old target's watermark before the "enough new evidence" gate ever opens again).
        void ClearCarveBuffer()
        {
            lock (_carveBufferLock) _carveBuffer.Clear();
            _lastLiveCarveFrameCount = 0;
        }

        // Called every OrbitLoop tick while orbiting: throttled to LiveCarveIntervalSec, and skipped
        // entirely while a carve (this or the manual button) is already running via _solidifying - see
        // RunCarve's own doc comment for what this actually does.
        void MaybeLiveCarve()
        {
            if (_solidifying || _scanTarget is not { } tgt) return;
            if ((DateTime.UtcNow - _lastLiveCarve).TotalSeconds < LiveCarveIntervalSec) return;
            List<VoxelCarver.CarveFrame> frames;
            lock (_carveBufferLock) frames = new List<VoxelCarver.CarveFrame>(_carveBuffer);
            if (frames.Count < MinCarveFrames) return;
            if (frames.Count - _lastLiveCarveFrameCount < LiveCarveMinNewFrames) return;
            _lastLiveCarve = DateTime.UtcNow;
            _lastLiveCarveFrameCount = frames.Count;
            _solidifying = true;
            RunCarve(tgt, frames);
        }

        // Modeless singleton, same pattern as _sceneManager - created on first use, reused/refocused
        // after that.
        OrbitWizardForm EnsureOrbitWizard()
        {
            if (_orbitWizard == null || _orbitWizard.IsDisposed)
                _orbitWizard = new OrbitWizardForm(
                    () => _sldOrbitRadius.Value, v => _sldOrbitRadius.Value = v,
                    () => _sldOrbitHeight.Value, v => _sldOrbitHeight.Value = v,
                    () => _sldOrbitSpeed.Value, v => _sldOrbitSpeed.Value = v,
                    () => _sldCameraZoom.Value, v => _sldCameraZoom.Value = v,
                    () => _scanTarget is { } t ? new OrbitWizardForm.TargetInfo(t.Label, t.X, t.Y, t.CenterZ) : null,
                    RunAutoScan,
                    CancelAutoScan);
            return _orbitWizard;
        }

        // Modeless singleton, same pattern as the wizard/scene manager - created on first use, reused
        // after. Fed live by _worldObjects.Observe from the passive detection path.
        WorldMapForm EnsureWorldMapForm()
        {
            if (_worldMapForm == null || _worldMapForm.IsDisposed)
                _worldMapForm = new WorldMapForm(_worldObjects);
            return _worldMapForm;
        }

        // Modeless singleton, same pattern as the other wizard forms. Wires AirSimPanel's altitude/tilt
        // tune state through as get/set delegates so the form never owns flight state itself, and wires
        // the one-shot _onAltTuneDone/_onTiltTuneDone completion callbacks fresh each time Go is pressed
        // (they're one-shot by design, same contract as _onOrbitDone/_onLinePassDone - see those fields'
        // own doc comments) so every run notifies whichever form instance is currently open.
        AutoTuneForm EnsureAutoTuneForm()
        {
            if (_autoTuneForm == null || _autoTuneForm.IsDisposed)
                _autoTuneForm = new AutoTuneForm(
                    () => _tuneTestAltM, v => _tuneTestAltM = v,
                    () => { _onAltTuneDone = why => _autoTuneForm?.OnAltTuneFinished(why); StartAltitudeTune(); },
                    () => StopAltitudeTune("Altitude tune stopped by operator."),
                    () => _altTuneResult is { } r ? new AutoTuneForm.AltResult(r.Kp, r.Ki, r.Kd, r.VelocityGain, r.DeadTimeSec, r.Note) : null,
                    ApplyAltTuneResult,
                    () => _tiltTuneMaxAllowedDeg, v => _tiltTuneMaxAllowedDeg = v,
                    () => { _onTiltTuneDone = why => _autoTuneForm?.OnTiltTuneFinished(why); StartTiltTune(); },
                    () => StopTiltTune("Tilt tune stopped by operator."),
                    () => _tiltTuneResult is { } r ? new AutoTuneForm.TiltResult(r.PeakAccelDeg, r.PeakDecelDeg, r.SettleSec, r.RecommendedAggressiveness, r.Note) : null,
                    ApplyTiltTuneResult,
                    () => { _onHorizTuneDone = why => _autoTuneForm?.OnHorizTuneFinished(why); StartHorizontalTune(); },
                    () => StopHorizontalTune("Horizontal tune stopped by operator."),
                    () => _horizTuneResult is { } r ? new AutoTuneForm.HorizResult(r.Kp, r.Ki, r.Kd, r.VelocityGain, r.DeadTimeSec, r.Note) : null,
                    ApplyHorizTuneResult,
                    () => { _onYawTuneDone = why => _autoTuneForm?.OnYawTuneFinished(why); StartYawTune(); },
                    () => StopYawTune("Yaw tune stopped by operator."),
                    () => _yawTuneResult is { } r ? new AutoTuneForm.YawResult(r.Kp, r.Ki, r.Kd, r.VelocityGain, r.DeadTimeSec, r.Note) : null,
                    ApplyYawTuneResult);
            return _autoTuneForm;
        }

        // Scene Manager's "Use as target" callback: ground-truth the picked actor's position via the
        // same SimGetObjectPose QueryGroundTruth already uses, and open the wizard pre-filled with it.
        // SIM-ONLY TESTING CONVENIENCE, not a production path: a real drone has no oracle to ask "where
        // is this object" - it only has the vision pipeline (CaptureFocusedObject's lock, refined by
        // RunSegFrame's self-correcting multi-view ray fusion). This exists to validate/tune the
        // Solidify carve algorithm against a known-correct position while developing in AirSim; the
        // deployable algorithm is the vision-only lock, which is what has to work on real hardware.
        void OnUseAsOrbitTarget(string name)
        {
            if (_client.SimGetObjectPose(name) is not { } pose)
            {
                _lblSurvey.Text = $"Use as target: couldn't get '{name}''s pose from AirSim.";
                return;
            }
            EnsureOrbitWizard().SetTarget(new OrbitWizardForm.TargetInfo(name, pose.X, pose.Y, pose.Z));
        }

        // --- Orbit wizard orchestration --------------------------------------------------------
        // Drives the full "pick a target, set params, Go" sequence OrbitWizardForm exposes: lock the
        // target, start the orbit via the existing StartOrbitScan, and - only once StopOrbit reports a
        // CLEAN completion, not an abort - run the same RunCarve pass Solidify uses, then write the
        // requested export formats. setStatus reports progress back to the wizard's own status label;
        // every call site here may run on a background thread (StopOrbit's callers include OrbitLoop),
        // so setStatus is always routed through UiInvoke.
        public void RunAutoScan(OrbitWizardForm.TargetInfo target, OrbitWizardForm.ExportOptions export, Action<string> setStatus)
        {
            if (_orbiting) { setStatus("An orbit is already running - stop it first."); return; }
            _scanTarget = new ScanTarget(target.X, target.Y, 900, target.Name, null, target.CenterZ);
            ClearCarveBuffer();
            setStatus($"Locked on '{target.Name}' - starting orbit...");

            _onOrbitDone = why =>
            {
                // StopOrbit's message text is the only signal available (no structured event data in
                // this codebase's status-line idiom) - "complete" only appears in the natural full-loop
                // completion message, never in an abort one. If StopOrbit's wording changes, update this.
                bool completed = why.Contains("complete", StringComparison.OrdinalIgnoreCase);
                if (!completed) { UiInvoke(() => setStatus($"Orbit stopped: {why}")); return; }

                UiInvoke(() => setStatus("Orbit complete - solidifying..."));
                List<VoxelCarver.CarveFrame> frames;
                lock (_carveBufferLock) frames = new List<VoxelCarver.CarveFrame>(_carveBuffer);
                if (_scanTarget is not { } tgt || frames.Count < MinCarveFrames)
                {
                    UiInvoke(() => setStatus($"Only {frames.Count} buffered frame(s) - not enough to solidify or export."));
                    return;
                }
                _solidifying = true;
                RunCarve(tgt, frames, () => ExportAutoScan(target.Name, export, setStatus));
            };
            StartOrbitScan();
            // StartOrbitScan can bail early (not connected/armed/airborne) without ever calling
            // StopOrbit, which would otherwise leave _onOrbitDone dangling to fire on some later,
            // unrelated orbit's completion instead of this attempt's.
            if (!_orbiting) { _onOrbitDone = null; setStatus(_lblSurvey.Text); }
        }

        // Cancels an in-progress auto-scan; routes through the normal StopOrbit path so RunAutoScan's
        // _onOrbitDone continuation sees a non-"complete" reason and skips solidify/export, same as any
        // other abort.
        public void CancelAutoScan()
        {
            if (_orbiting) StopOrbit("Orbit wizard: cancelled by operator.");
        }

        // Writes whichever formats ExportOptions asked for to exports/<label>_<timestamp>/ under the
        // app base directory.
        void ExportAutoScan(string label, OrbitWizardForm.ExportOptions export, Action<string> setStatus)
        {
            try
            {
                string safeLabel = new string(label.Select(c => char.IsLetterOrDigit(c) || c is '_' or '-' ? c : '_').ToArray());
                string dir = Path.Combine(AppContext.BaseDirectory, "exports", $"{safeLabel}_{DateTime.Now:yyyyMMdd_HHmmss}");
                Directory.CreateDirectory(dir);
                var written = new List<string>();
                var snap = _pointCloud.GetSnapshot();
                if (export.Ply) { PointCloudExporter.Export(Path.Combine(dir, "cloud.ply"), _pointCloud, snap); written.Add("cloud.ply"); }
                if (export.Kml) { PointCloudExporter.Export(Path.Combine(dir, "cloud.kml"), _pointCloud, snap); written.Add("cloud.kml"); }
                if (export.Csv) { PointCloudExporter.Export(Path.Combine(dir, "cloud.csv"), _pointCloud, snap); written.Add("cloud.csv"); }
                if (export.MapKml) { KmlExporter.Export(Path.Combine(dir, "map.kml"), _triangulation, _triangulation.GetSnapshot()); written.Add("map.kml"); }
                UiInvoke(() => setStatus(written.Count == 0
                    ? $"Done - no export format selected. Folder: {dir}"
                    : $"Done - wrote {string.Join(", ", written)} to {dir}"));
            }
            catch (Exception ex) { UiInvoke(() => setStatus($"Export failed: {ex.Message}")); }
        }

        protected override bool ProcessCmdKey(ref Message msg, Keys keyData)
        {
            // Space = focused crosshair capture + lock. Skipped while a text field is focused (the name-
            // prompt dialog is modal, so this override won't fire there anyway) to avoid eating a space.
            if (keyData == Keys.Space && ActiveControl is not TextBoxBase)
            {
                CaptureFocusedObject();
                return true;
            }
            // Esc clears the scan-target lock so the passive cloud captures all classes again.
            if (keyData == Keys.Escape && _scanTarget is not null)
            {
                _scanTarget = null;
                ClearCarveBuffer();
                UiInvoke(() => _lblSurvey.Text = "Scan target unlocked - passive cloud captures all classes again.");
                return true;
            }
            // L toggles the look-vector overlays (red ground reticle + green boresight laser line).
            if (keyData == Keys.L && ActiveControl is not TextBoxBase)
            {
                _showLookOverlays = !_showLookOverlays;
                UiInvoke(() => _lblSurvey.Text = _showLookOverlays
                    ? "Look overlays ON - red = 10 m ahead, green = camera aim point."
                    : "Look overlays OFF.");
                return true;
            }
            // G scores the locked target against its true actor pose (ground-truth compare).
            if (keyData == Keys.G && ActiveControl is not TextBoxBase)
            {
                QueryGroundTruth();
                return true;
            }
            // U cycles the distance-readout units: m+cm -> cm -> in -> ft+in.
            if (keyData == Keys.U && ActiveControl is not TextBoxBase)
            {
                _distUnit = (DistUnit)(((int)_distUnit + 1) % 4);
                UiInvoke(() => _lblSurvey.Text = $"Units: {DistUnitName(_distUnit)}");
                return true;
            }
            return base.ProcessCmdKey(ref msg, keyData);
        }

        // One segmentation frame -> point cloud. Each mask's sampled pixels are handed to
        // ProjectDetectionToCloud, which anchors depth from the ground-contact pixel and billboards the
        // rest at that depth (see its own comment for why). Seg boxes still drive the on-screen overlay
        // and the 2D triangulation map so nothing is lost vs the plain box detector.
        Task RunSegFrame()
        {
            Bitmap? snapshot; FramePose pose;
            lock (_fullFrameLock) { snapshot = _latestFullFrame != null ? (Bitmap)_latestFullFrame.Clone() : null; pose = _latestFramePose; }
            if (snapshot == null) { UiInvoke(() => { if (_cloudEnabled) _detectLog.Text = "SEG: waiting for a video frame..."; }); return Task.CompletedTask; }

            var size = snapshot.Size;
            var segDets = _seg!.Detect(snapshot).Where(d => d.Confidence >= MinDetectConf).ToList();
            snapshot.Dispose();

            var cam = CameraModel.Build(pose.X, pose.Y, pose.AltM, pose.YawDeg, pose.PitchDeg, pose.RollDeg,
                pose.TiltRad, CameraOffsetX, CameraOffsetZ, pose.FovDeg, size.Width, size.Height);
            var boxDets = new List<(string Label, Rectangle Box, float Confidence)>(segDets.Count);
            var boundary = new List<PointF>();

            // Scan-target lock: when set, ONLY the detection nearest frame centre feeds the cloud, and it
            // is force-labelled with the locked class - so a flickering YOLO label can't fragment one
            // object into per-class ghosts, and every other object on screen is ignored for the cloud.
            // targetIdx stays -1 (nothing captured this frame) if the target isn't centred enough to trust.
            int targetIdx = -1;
            if (_scanTarget is not null && segDets.Count > 0)
            {
                double cx = size.Width / 2.0, cy = size.Height / 2.0;
                double best = Math.Pow(size.Width * 0.25, 2);   // must sit within 25% of centre to count
                for (int i = 0; i < segDets.Count; i++)
                {
                    var b = segDets[i].Box;
                    double d2 = Math.Pow(b.Left + b.Width / 2.0 - cx, 2) + Math.Pow(b.Top + b.Height / 2.0 - cy, 2);
                    if (d2 < best) { best = d2; targetIdx = i; }
                }
            }

            for (int i = 0; i < segDets.Count; i++)
            {
                var d = segDets[i];
                boxDets.Add((d.Label, d.Box, d.Confidence));   // overlay always shows every detection

                var samples = YoloSegDetector.SamplePixels(d, CloudBoundaryStride, CloudInteriorStride).ToList();
                foreach (var (u, v, isBoundary) in samples)
                    if (isBoundary && boundary.Count < 4000) boundary.Add(new PointF(u, v));   // overlay only

                float bcx = d.Box.Left + d.Box.Width / 2f, bcy = d.Box.Top + d.Box.Height / 2f;
                double bearingDeg = cam.AzimuthDeg(bcx, bcy);

                if (_scanTarget is { } tgt)
                {
                    if (i != targetIdx) continue;              // locked: ignore all but the centred target
                    // Force the locked identity onto whatever the detector called it this frame.
                    _triangulation.AddAutoDetection(tgt.Label, _droneX, _droneY, bearingDeg);   // 2D map still updates

                    // Self-correcting lock: feed this frame's ground-contact ray into the same 3D
                    // multi-view fusion the elevated-lift path uses (RayGeometry3D.FuseRays3D), bucketed
                    // by the lock's OWN current position (stable anchor) rather than this frame's noisy
                    // single-ray ground-cast. Once >=MinLiftRays well-separated views agree, this returns
                    // a real triangulated (X,Y,Z) - re-anchor the lock (and, mid-orbit, the orbit centre
                    // DriveOrbit slaves yaw to) on it instead of the rough guess CaptureFocusedObject made
                    // from a single ray. This is what lets the lock become accurate from the orbit itself
                    // rather than requiring the operator to hover directly over the target first.
                    var groundRay = cam.Ray(bcx, d.Box.Bottom);
                    var liftFix = _pointCloud.AddRayObservation(groundRay, tgt.ClassId, tgt.Label, d.Confidence, pose.When, (tgt.X, tgt.Y));
                    if (liftFix is { } lf)
                    {
                        _scanTarget = new ScanTarget(lf.X, lf.Y, tgt.ClassId, tgt.Label, lf.Z, null);
                        if (_orbiting) { _orbitCenterX = (float)lf.X; _orbitCenterY = (float)lf.Y; }
                    }

                    // Buffer for Solidify INSTEAD OF the old billboard fill - locking a target now means
                    // "capture this for Solidify", not "keep billboard-filling this one object too" (see
                    // _carveBuffer's own doc comment for why running both would defeat the point).
                    lock (_carveBufferLock)
                    {
                        _carveBuffer.Add(new VoxelCarver.CarveFrame(cam, d, size.Width, size.Height));
                        if (_carveBuffer.Count > CarveBufferCap) _carveBuffer.RemoveRange(0, _carveBuffer.Count - CarveBufferCap);
                    }
                    continue;
                }

                // Unlocked passive path: 2D map bearing + cloud projection with the class as detected.
                if (!ClassifyDetection(d.Label, out var canonLabel, out var canonClassId)) continue;
                var fusedXY = _triangulation.AddAutoDetection(canonLabel, _droneX, _droneY, bearingDeg);
                ProjectDetectionToCloud(cam, d.Box, canonClassId, canonLabel, d.Confidence, pose.When, samples, fusedXY);
            }

            // Stash for the Space hotkey (focused crosshair capture).
            lock (_captureStashLock)
                _captureStash = (segDets.Select(d => (d.Label, d.Box, d.ClassId, d.Confidence)).ToList(), size, pose);

            string status = _seg.LastError != null
                ? $"SEG {_seg.ModelName}: error - {_seg.LastError}"
                : $"SEG {_seg.ModelName}: {_seg.LastKeptCount} mask(s) ({_seg.LastInferenceMs}ms)   cloud: {_pointCloud.Count} pts";
            UiInvoke(() =>
            {
                if (!_cloudEnabled) return;
                _detections = boxDets; _detectionSourceSize = size; _segBoundaryPts = boundary;
                _detectLog.Text = status; RecomposeVideo();
            });
            return Task.CompletedTask;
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

        // Which source currently drives _pitch/_roll/_yaw/_throttle - the gamepad, or the on-screen
        // sticks. Both used to write those fields unconditionally at once (this loop every ~16ms
        // regardless of whether anyone was touching the on-screen sticks with the mouse), so simply
        // having a gamepad plugged in - even untouched, resting near its own centre deadzone - would
        // continuously re-assert a value UNDERNEATH whatever the mouse just set, which is what made
        // releasing an on-screen stick look like it "sprang back": the gamepad's read on the very next
        // 16ms tick, not any physics overshoot. A fresh gamepad connection takes over by default;
        // grabbing an on-screen stick hands control back; moving the gamepad's own sticks past a small
        // deadzone claims it again - so either side can be switched to at any time, and only the active
        // one's sticks are drawn (see RecomposeVideo).
        volatile bool _gamepadActive;
        bool _gamepadWasConnected;   // GamepadLoop-only, edge-detects a fresh connection

        async Task GamepadLoop(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    bool connected = XInputGamepad.TryGetState(0, out var gp);
                    if (connected && !_gamepadWasConnected) _gamepadActive = true;   // fresh connect takes over
                    if (!connected) _gamepadActive = false;                          // unplugged -> fall back
                    _gamepadWasConnected = connected;

                    if (connected)
                    {
                        const float ReactivateDeadzone = 0.15f;
                        if (!_gamepadActive &&
                            (MathF.Abs(gp.LeftX) > ReactivateDeadzone || MathF.Abs(gp.LeftY) > ReactivateDeadzone ||
                             MathF.Abs(gp.RightX) > ReactivateDeadzone || MathF.Abs(gp.RightY) > ReactivateDeadzone))
                            _gamepadActive = true;   // operator picked the gamepad back up

                        if (_gamepadActive)
                        {
                            _yaw = gp.LeftX;
                            _throttle = gp.LeftY;
                            _roll = gp.RightX;
                            _pitch = gp.RightY;
                        }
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
                            if (connected && _gamepadActive)
                            {
                                _stickLeft.SetVisualPosition(gp.LeftX, gp.LeftY);
                                _stickRight.SetVisualPosition(gp.RightX, gp.RightY);
                            }
                            RecomposeVideo();
                        });
                    }
                    await Task.Delay(16, ct);   // ~60Hz, typical game-controller poll rate
                }
            }
            catch (OperationCanceledException) { }
        }
    }
}
