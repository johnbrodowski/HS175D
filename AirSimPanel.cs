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
        const float MaxForwardSpeed = 7.5f;   // m/s, pitch stick full deflection
        const float MaxLateralSpeed = 7.5f;   // m/s, roll stick full deflection
        const float MaxVerticalSpeed = 5.0f;  // m/s, throttle stick full deflection
        const float MaxYawRateDeg = 225f;     // deg/s, yaw stick full deflection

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
        const float StickExpo = 0.6f;   // 0 = fully linear, 1 = fully cubic

        static float Expo(float v) => StickExpo * v * v * v + (1f - StickExpo) * v;   // v^3 keeps the sign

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
        volatile float _tiltAggressiveness = 1f;   // 1.0 = 100% = the measured-best tau=0.8s tuning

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
        volatile float _cameraTiltRad = 0.3f;
        volatile float _cameraFovDeg = 90f;   // AirSim's own CameraDefaults default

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
        readonly Dictionary<int, JoystickState> _activeTouches = new();   // live touch pointer ID -> the stick that finger grabbed

        // Local YOLOv5s detection (YoloOnnxDetector.cs), same model family the real drone runs on
        // its NPU, run here directly against sim frames instead. _latestFullFrame is the raw
        // captured frame BEFORE VideoLoop's display-size scaling, so detection accuracy doesn't
        // degrade when the "Video display size" slider is turned down; DetectionLoop runs on its
        // own cadence (inference takes real time) rather than every VideoLoop tick.
        readonly Button _btnDetect = Theme.Btn("🎯 Detect: OFF", 0, 0, 130);
        bool _detectEnabled;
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
        readonly Button _btnStickSettings = Theme.Btn("⚙ Sticks", 0, 0, 90);
        readonly Panel _stickSettingsPanel = new() { BackColor = Theme.Bg1, Visible = false, Size = new Size(230, 176) };
        readonly TrackBar _sldStickHeight = new() { Minimum = 0, Maximum = 300, Value = 24, TickFrequency = 25 };
        readonly TrackBar _sldStickSpacing = new() { Minimum = 0, Maximum = 450, Value = 24, TickFrequency = 45 };
        readonly TrackBar _sldStickOpacity = new() { Minimum = 5, Maximum = 100, Value = 100, TickFrequency = 10 };

        // Chase-cam tilt/zoom, live-adjustable, side by side (an earlier stacked layout let the
        // zoom slider get clipped by too-short a panel). Tilt range +-60deg around the initial
        // 0.3rad (~17deg) down-tilt; zoom is real FOV (narrower = more zoomed in), range picked to
        // stay sane (a very wide FOV distorts, a very narrow one is hard to frame the vehicle in).
        readonly Button _btnFlightSettings = Theme.Btn("🛩 Flight", 0, 0, 86);
        readonly Panel _flightSettingsPanel = new() { BackColor = Theme.Bg1, Visible = false, Size = new Size(400, 76) };
        readonly TrackBar _sldTiltAggression = new() { Minimum = 0, Maximum = 100, Value = 100, TickFrequency = 25 };
        readonly TrackBar _sldYawAggression = new() { Minimum = 0, Maximum = 100, Value = 100, TickFrequency = 25 };
        readonly Button _btnCameraSettings = Theme.Btn("📷 Camera", 0, 0, 90);
        readonly Panel _cameraSettingsPanel = new() { BackColor = Theme.Bg1, Visible = false, Size = new Size(340, 76) };
        readonly TrackBar _sldCameraTilt = new() { Minimum = -60, Maximum = 60, Value = 17, TickFrequency = 15 };
        readonly TrackBar _sldCameraZoom = new() { Minimum = 20, Maximum = 120, Value = 90, TickFrequency = 20 };

        // AirSim options: window capture shows the WHOLE window, unlike simGetImage's clean
        // camera-only render, so AirSim's own on-screen log/debug text is now visible too unless
        // explicitly hidden (simRunConsoleCommand "DisableAllScreenMessages") - defaults ON since
        // that clutter is never wanted. Telemetry-overlay visibility is local-only (no RPC).
        bool _hideAirSimMessages = true;
        readonly Button _btnAirSimOptions = Theme.Btn("🛰 AirSim", 0, 0, 90);
        readonly Panel _airSimOptionsPanel = new() { BackColor = Theme.Bg1, Visible = false, Size = new Size(240, 76) };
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
        readonly Button _btnPerfSettings = Theme.Btn("⚡ Performance", 0, 0, 110);
        readonly Panel _perfSettingsPanel = new() { BackColor = Theme.Bg1, Visible = false, Size = new Size(260, 344) };
        readonly ComboBox _cmbResolution = new() { DropDownStyle = ComboBoxStyle.DropDownList, FlatStyle = FlatStyle.Flat, BackColor = Theme.Bg2, ForeColor = Theme.Text };
        readonly ComboBox _cmbPriority = new() { DropDownStyle = ComboBoxStyle.DropDownList, FlatStyle = FlatStyle.Flat, BackColor = Theme.Bg2, ForeColor = Theme.Text };
        readonly ComboBox _cmbCaptureMethod = new() { DropDownStyle = ComboBoxStyle.DropDownList, FlatStyle = FlatStyle.Flat, BackColor = Theme.Bg2, ForeColor = Theme.Text };
        readonly TrackBar _sldVideoSize = new() { Minimum = 30, Maximum = 100, Value = 100, TickFrequency = 10 };
        readonly TrackBar _sldPollDelay = new() { Minimum = 0, Maximum = 100, Value = 10, TickFrequency = 10 };
        readonly TrackBar _sldRenderQuality = new() { Minimum = 0, Maximum = 3, Value = 0, TickFrequency = 1 };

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
            _tip.SetToolTip(_btnApiControl, "enableApiControl(true) - required before armDisarm/MoveByStick will do anything.");
            _tip.SetToolTip(_btnArm, "armDisarm - AirSim has no stick arm-gesture like the real drone, this is the only arm lever.");
            _tip.SetToolTip(_btnTakeoff, "takeoff RPC - climbs to a default hover altitude and waits for it to finish.");
            _tip.SetToolTip(_btnHover, "hover RPC - cancels whatever's in progress and holds position.");
            _tip.SetToolTip(_btnSticksLive, "Gates the ~33Hz moveByRollPitchYawrateThrottle loop, same safety-gate idea as Form1's \"Enable flight commands\".");
            _tip.SetToolTip(_btnDetect, "Runs YOLOv5s locally (models/yolov5s.onnx) against each captured frame and draws bounding boxes - same model family the real drone runs on its NPU, run directly here instead. First click loads the model (a moment's pause).");
            toolbar.Controls.AddRange(new Control[] { _btnApiControl, _btnArm, _btnTakeoff, _btnLand, _btnHover, _btnSticksLive, _btnDetect });
            _btnDetect.Click += (s, e) =>
            {
                _detectEnabled = !_detectEnabled;
                _btnDetect.Text = _detectEnabled ? "🎯 Detect: ON" : "🎯 Detect: OFF";
                SetActive(_btnDetect, _detectEnabled);
                _detectLog.Text = _detectEnabled ? "YOLO: starting..." : "YOLO: off";
                if (!_detectEnabled) { _detections = new(); RecomposeVideo(); }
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
            _tip.SetToolTip(_video, $"Left stick (Mode 2): yaw rate (±{MaxYawRateDeg:F0} deg/s) / climb rate (±{MaxVerticalSpeed:F1} m/s). Right stick: lateral / forward-back speed (±{MaxLateralSpeed:F1} m/s). Centre on either = stop and hold - SimpleFlight's own velocity controller actively brakes, same as the real drone.");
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
                if (_stickLeft.HitTest(e.Location)) { _video.Capture = true; _stickLeft.MouseDown(e.Location); RecomposeVideo(); }
                else if (_stickRight.HitTest(e.Location)) { _video.Capture = true; _stickRight.MouseDown(e.Location); RecomposeVideo(); }
            };
            _video.MouseMove += (s, e) =>
            {
                if (TouchPictureBox.IsSyntheticTouchMessage()) return;
                if (!_stickLeft.Dragging && !_stickRight.Dragging) return;
                if (_stickLeft.Dragging) _stickLeft.MouseMove(e.Location);
                if (_stickRight.Dragging) _stickRight.MouseMove(e.Location);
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
            var lblStickHeight = Theme.Lbl("Height", 8, 6);
            _sldStickHeight.SetBounds(8, 24, 210, 40);
            var lblStickSpacing = Theme.Lbl("Spacing", 8, 62);
            _sldStickSpacing.SetBounds(8, 80, 210, 40);
            var lblStickOpacity = Theme.Lbl("Opacity", 8, 118);
            _sldStickOpacity.SetBounds(8, 136, 210, 40);
            _tip.SetToolTip(_sldStickHeight, "How far up from the bottom edge the sticks sit.");
            _tip.SetToolTip(_sldStickSpacing, "How far the sticks are inset from the side edges - higher = closer together, for easier reach on a tablet.");
            _tip.SetToolTip(_sldStickOpacity, "How see-through the sticks are over the video.");
            _stickSettingsPanel.Controls.AddRange(new Control[] { lblStickHeight, _sldStickHeight, lblStickSpacing, _sldStickSpacing, lblStickOpacity, _sldStickOpacity });
            _tip.SetToolTip(_btnStickSettings, "Adjust how far up, how close together, and how see-through the flight sticks are.");
            _btnStickSettings.Click += (s, e) => _stickSettingsPanel.Visible = !_stickSettingsPanel.Visible;
            _sldStickHeight.ValueChanged += (s, e) => { _stickBottomMargin = _sldStickHeight.Value; RepositionOverlay(); };
            _sldStickSpacing.ValueChanged += (s, e) => { _stickSideMargin = _sldStickSpacing.Value; RepositionOverlay(); };
            _sldStickOpacity.ValueChanged += (s, e) => { _stickLeft.Opacity = _stickRight.Opacity = _sldStickOpacity.Value / 100f; RecomposeVideo(); };

            // Chase-cam tilt/zoom, side by side rather than stacked - applied live via a background
            // call (not on the UI thread, same reasoning as every other RPC call in this file)
            // whenever their sliders move, using whatever connection is up (_videoClient); harmless
            // no-op if not connected yet.
            var lblCameraTilt = Theme.Lbl("Tilt", 8, 6);
            _sldCameraTilt.SetBounds(8, 24, 150, 40);
            var lblCameraZoom = Theme.Lbl("Zoom (FOV)", 172, 6);
            _sldCameraZoom.SetBounds(172, 24, 150, 40);
            _tip.SetToolTip(_sldCameraTilt, "Tilts the chase camera up/down. Negative = looks up, positive = looks down at the vehicle.");
            _tip.SetToolTip(_sldCameraZoom, "Camera field of view in degrees - lower = more zoomed in, higher = wider angle.");
            _cameraSettingsPanel.Controls.AddRange(new Control[] { lblCameraTilt, _sldCameraTilt, lblCameraZoom, _sldCameraZoom });
            _tip.SetToolTip(_btnCameraSettings, "Adjust the FPV camera's tilt and zoom.");
            _btnCameraSettings.Click += (s, e) => _cameraSettingsPanel.Visible = !_cameraSettingsPanel.Visible;
            _sldCameraTilt.ValueChanged += (s, e) =>
            {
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
            var lblTiltAggression = Theme.Lbl("Tilt aggressiveness", 8, 6);
            _sldTiltAggression.SetBounds(8, 24, 184, 40);
            var lblYawAggression = Theme.Lbl("Rotation stop", 200, 6);
            _sldYawAggression.SetBounds(200, 24, 184, 40);
            _tip.SetToolTip(_sldTiltAggression, "How hard the drone is allowed to tilt when SPEEDING UP. 100% = the responsive default. Lower values ease each speed increase in more gradually, so the airframe stays visually level instead of pitching into it - it still reaches the same top speed, it just takes longer to get there. Slowing down is unaffected at every setting: centring the sticks always stops the drone promptly and holds position.");
            _tip.SetToolTip(_sldYawAggression, "How sharply rotation starts and stops. 100% = centring the stick stops the turn almost immediately, like the real drone. Lower values let it coast round to a stop instead. Independent of tilt - changing yaw rate doesn't tilt the airframe, so there's no reason a snappy stop should cost you anything.");
            _flightSettingsPanel.Controls.AddRange(new Control[] { lblTiltAggression, _sldTiltAggression, lblYawAggression, _sldYawAggression });
            _tip.SetToolTip(_btnFlightSettings, "Adjust how aggressively the drone tilts when accelerating or braking, and how sharply it stops rotating.");
            _btnFlightSettings.Click += (s, e) => _flightSettingsPanel.Visible = !_flightSettingsPanel.Visible;
            _sldTiltAggression.ValueChanged += (s, e) => _tiltAggressiveness = _sldTiltAggression.Value / 100f;
            _sldYawAggression.ValueChanged += (s, e) => _yawAggressiveness = _sldYawAggression.Value / 100f;

            _chkHideMessages.SetBounds(8, 6, 224, 20);
            _chkShowTelemetry.SetBounds(8, 32, 224, 20);
            _tip.SetToolTip(_chkHideMessages, "Sends DisableAllScreenMessages to AirSim so its own on-screen log/debug text doesn't show up in the captured video - only relevant for Window capture (the RPC capture methods only ever grab a clean camera image, never the window's on-screen text).");
            _tip.SetToolTip(_chkShowTelemetry, "Shows/hides the altitude/heading/pitch/roll/speed readout in the corner of the video.");
            _airSimOptionsPanel.Controls.AddRange(new Control[] { _chkHideMessages, _chkShowTelemetry });
            _tip.SetToolTip(_btnAirSimOptions, "AirSim-specific display options: hide its on-screen messages, show/hide the telemetry overlay.");
            _btnAirSimOptions.Click += (s, e) => _airSimOptionsPanel.Visible = !_airSimOptionsPanel.Visible;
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
            var lblResolution = Theme.Lbl("Resolution (on next launch)", 8, 6);
            _cmbResolution.SetBounds(8, 24, 244, 24);
            _cmbResolution.Items.AddRange(new object[] { "640x360 (fastest)", "854x480 (default)", "1280x720 (sharpest)" });
            _cmbResolution.SelectedIndex = 1;
            var lblPriority = Theme.Lbl("AirSim process priority", 8, 54);
            _cmbPriority.SetBounds(8, 72, 244, 24);
            _cmbPriority.Items.AddRange(new object[] { "Normal", "Below Normal", "High" });
            _cmbPriority.SelectedIndex = 0;
            var lblCaptureMethod = Theme.Lbl("Capture method", 8, 102);
            _cmbCaptureMethod.SetBounds(8, 120, 244, 24);
            _cmbCaptureMethod.Items.AddRange(new object[] { "Window capture (best quality)", "RPC - PNG", "RPC - Raw (uncompressed)" });
            _cmbCaptureMethod.SelectedIndex = 0;
            var lblVideoSize = Theme.Lbl("Video display size", 8, 150);
            _sldVideoSize.SetBounds(8, 168, 244, 40);
            var lblPollDelay = Theme.Lbl("Capture poll delay", 8, 212);
            _sldPollDelay.SetBounds(8, 230, 244, 40);
            var lblRenderQuality = Theme.Lbl("Render quality (on next launch)", 8, 274);
            _sldRenderQuality.SetBounds(8, 292, 244, 40);
            _tip.SetToolTip(_cmbResolution, "AirSim capture resolution - only used by the RPC capture methods (written to settings.json, next-launch only). Window capture ignores this - it grabs the window at its own native size instead.");
            _tip.SetToolTip(_cmbPriority, "Windows process priority for the AirSim process itself - applied immediately if it's already running, and on every future launch.");
            _tip.SetToolTip(_cmbCaptureMethod, "Window capture grabs pixels straight off AirSim's own rendered window (native quality, no RPC/PNG round-trip) - requires AirSim running windowed (not headless), which is now the default from this panel's Launch button. RPC modes fall back to asking AirSim's API for a screenshot instead.");
            _tip.SetToolTip(_sldVideoSize, "Shrinks the video image within this panel - doesn't change what AirSim captures, just how big it's drawn here.");
            _tip.SetToolTip(_sldPollDelay, "Wait between capture requests - 0 polls as fast as the connection allows (more CPU, less lag); higher values trade smoothness for lower CPU use.");
            _tip.SetToolTip(_sldRenderQuality, "Unreal's shadow/post-process/effects/view-distance/anti-aliasing/foliage scalability level (0=lowest/fastest) - only takes effect the next time AirSim is launched from this panel.");
            _perfSettingsPanel.Controls.AddRange(new Control[]
            {
                lblResolution, _cmbResolution, lblPriority, _cmbPriority, lblCaptureMethod, _cmbCaptureMethod,
                lblVideoSize, _sldVideoSize, lblPollDelay, _sldPollDelay, lblRenderQuality, _sldRenderQuality
            });
            _tip.SetToolTip(_btnPerfSettings, "Adjust resolution, capture method, render quality, and process priority to trade quality for speed.");
            _btnPerfSettings.Click += (s, e) => _perfSettingsPanel.Visible = !_perfSettingsPanel.Visible;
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
            videoArea.Controls.Add(_video);
            videoArea.Controls.Add(_telemetry);
            videoArea.Controls.Add(_detectLog);
            videoArea.Controls.Add(_btnToggleControls);
            videoArea.Controls.Add(_btnStickSettings);
            videoArea.Controls.Add(_stickSettingsPanel);
            videoArea.Controls.Add(_btnCameraSettings);
            videoArea.Controls.Add(_cameraSettingsPanel);
            videoArea.Controls.Add(_btnPerfSettings);
            videoArea.Controls.Add(_perfSettingsPanel);
            videoArea.Controls.Add(_btnAirSimOptions);
            videoArea.Controls.Add(_airSimOptionsPanel);
            videoArea.Controls.Add(_btnFlightSettings);
            videoArea.Controls.Add(_flightSettingsPanel);
            // WinForms z-order is the opposite of what Add-order suggests: Controls[0] is the
            // FRONT-most (topmost) control, and later Adds land further back - so _video, added
            // first, was actually painting IN FRONT of the HUD/buttons the whole time, hiding them
            // completely even though the video itself rendered fine. SendToBack fixes that.
            _video.SendToBack();
            void RepositionOverlay()
            {
                int half = JoystickState.Diameter / 2;
                _stickLeft.Center = new Point(_stickSideMargin + half, videoArea.ClientSize.Height - _stickBottomMargin - half);
                _stickRight.Center = new Point(videoArea.ClientSize.Width - _stickSideMargin - half, videoArea.ClientSize.Height - _stickBottomMargin - half);
                _telemetry.Location = new Point(12, 12);
                _detectLog.Location = new Point(12, videoArea.ClientSize.Height - _detectLog.Height - 10);
                _btnToggleControls.Location = new Point(videoArea.ClientSize.Width - _btnToggleControls.Width - 12, 12);
                _btnStickSettings.Location = new Point(_btnToggleControls.Left - _btnStickSettings.Width - 8, 12);
                _stickSettingsPanel.Location = new Point(_btnStickSettings.Left - _stickSettingsPanel.Width + _btnStickSettings.Width, _btnStickSettings.Bottom + 4);
                _btnCameraSettings.Location = new Point(_btnStickSettings.Left - _btnCameraSettings.Width - 8, 12);
                _cameraSettingsPanel.Location = new Point(_btnCameraSettings.Left - _cameraSettingsPanel.Width + _btnCameraSettings.Width, _btnCameraSettings.Bottom + 4);
                _btnPerfSettings.Location = new Point(_btnCameraSettings.Left - _btnPerfSettings.Width - 8, 12);
                _perfSettingsPanel.Location = new Point(_btnPerfSettings.Left - _perfSettingsPanel.Width + _btnPerfSettings.Width, _btnPerfSettings.Bottom + 4);
                _btnAirSimOptions.Location = new Point(_btnPerfSettings.Left - _btnAirSimOptions.Width - 8, 12);
                _airSimOptionsPanel.Location = new Point(_btnAirSimOptions.Left - _airSimOptionsPanel.Width + _btnAirSimOptions.Width, _btnAirSimOptions.Bottom + 4);
                _btnFlightSettings.Location = new Point(_btnAirSimOptions.Left - _btnFlightSettings.Width - 8, 12);
                _flightSettingsPanel.Location = new Point(_btnFlightSettings.Left - _flightSettingsPanel.Width + _btnFlightSettings.Width, _btnFlightSettings.Bottom + 4);
                RecomposeVideo();
            }
            videoArea.Resize += (s, e) => RepositionOverlay();
            RepositionOverlay();

            Controls.Add(videoArea);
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
            Disposed += (s, e) =>
            {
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
                WriteViewMode("Fpv");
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
        // Written just before launch because AirSim only reads settings.json at startup.
        static void WriteViewMode(string mode)
        {
            try
            {
                string path = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.MyDocuments), "AirSim", "settings.json");
                if (!File.Exists(path)) return;
                var root = JsonNode.Parse(File.ReadAllText(path)) as JsonObject;
                if (root == null) return;
                root["ViewMode"] = mode;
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
                        float targetVx = Expo(_pitch) * MaxForwardSpeed;
                        float targetVy = Expo(_roll) * MaxLateralSpeed;
                        float targetVz = -Expo(_throttle) * MaxVerticalSpeed;
                        float targetYawRate = Expo(_yaw) * MaxYawRateDeg;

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
                            string landed = t.LandedState == 0 ? "Landed" : "Flying";
                            // NED: +z is down, so altitude/climb-rate are the negation of Z/VzMps.
                            double heading = t.YawDeg < 0 ? t.YawDeg + 360 : t.YawDeg;
                            double groundSpeed = Math.Sqrt(t.VxMps * t.VxMps + t.VyMps * t.VyMps);
                            string text = $"Altitude: {-t.Z:F1} m\r\n" +
                                          $"Heading: {heading:F0} deg\r\n" +
                                          $"Pitch: {t.PitchDeg:F1} deg   Roll: {t.RollDeg:F1} deg\r\n" +
                                          $"Speed: {groundSpeed:F1} m/s   Climb: {-t.VzMps:F1} m/s\r\n" +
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
