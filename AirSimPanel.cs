using System.Diagnostics;
using System.Drawing.Drawing2D;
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
        // ControlLoop-only state (single writer/reader, no cross-thread contention) for the slew-rate
        // ramp: the actual last-commanded velocity, moved toward the raw-stick target by at most
        // MaxAccel/MaxYawAccel per tick rather than snapping straight to it.
        float _curVx, _curVy, _curVz, _curYawRate;
        readonly Stopwatch _controlSw = Stopwatch.StartNew();
        double _lastControlTick;
        volatile bool _cameraPosed;   // gates the one-time initial SimSetCameraPose call on connect
        // Camera offset (behind/above the vehicle) stays fixed; tilt/FOV are user-adjustable and
        // re-sent live whenever their sliders move, independent of _cameraPosed/VideoLoop's cadence.
        const float CameraOffsetX = -4f, CameraOffsetZ = -1.5f;
        volatile float _cameraTiltRad = 0.3f;
        volatile float _cameraFovDeg = 90f;   // AirSim's own CameraDefaults default

        readonly TextBox _host = new() { Text = "127.0.0.1" };
        readonly TextBox _port = new() { Text = "41451" };
        readonly Button _btnConnect = Theme.AccentBtn("Connect", 0, 0, 96);
        readonly Label _status = Theme.Lbl("Disconnected", 0, 0, Theme.Danger);

        // Launches AirSimNH.exe itself (separate from Connect, which only opens the RPC socket to
        // an already-running instance) - same headless + lowered-quality flags used manually
        // throughout this project's development (RenderOffscreen + scalability console commands),
        // which measured ~2x faster capture with no change in resolution.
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
        readonly PictureBox _video = new() { Dock = DockStyle.Fill, BackColor = Color.Black, SizeMode = PictureBoxSizeMode.Normal };
        // Latest video frame BEFORE the sticks are drawn onto it - kept separate from _video.Image
        // (which is always the final composited result) so RecomposeVideo can redraw the sticks at
        // their current position on top of it without needing a fresh capture from AirSim every
        // time (mouse drag events fire far more often than video frames arrive).
        Bitmap? _baseFrame;
        readonly JoystickState _stickLeft = new();    // yaw (x) + throttle (y)
        readonly JoystickState _stickRight = new();   // roll (x) + pitch (y)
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
        readonly Button _btnCameraSettings = Theme.Btn("📷 Camera", 0, 0, 90);
        readonly Panel _cameraSettingsPanel = new() { BackColor = Theme.Bg1, Visible = false, Size = new Size(340, 76) };
        readonly TrackBar _sldCameraTilt = new() { Minimum = -60, Maximum = 60, Value = 17, TickFrequency = 15 };
        readonly TrackBar _sldCameraZoom = new() { Minimum = 20, Maximum = 120, Value = 90, TickFrequency = 20 };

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
            _tip.SetToolTip(_btnLaunchAirSim, "Starts AirSimNH.exe headless (-RenderOffscreen) with shadows/post-process/effects/view-distance/AA/foliage quality turned down - same flags measured to roughly halve simGetImage latency with no change in capture resolution. Click again once running to kill it.");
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
            _tip.SetToolTip(_btnApiControl, "enableApiControl(true) - required before armDisarm/MoveByStick will do anything.");
            _tip.SetToolTip(_btnArm, "armDisarm - AirSim has no stick arm-gesture like the real drone, this is the only arm lever.");
            _tip.SetToolTip(_btnTakeoff, "takeoff RPC - climbs to a default hover altitude and waits for it to finish.");
            _tip.SetToolTip(_btnHover, "hover RPC - cancels whatever's in progress and holds position.");
            _tip.SetToolTip(_btnSticksLive, "Gates the ~33Hz moveByRollPitchYawrateThrottle loop, same safety-gate idea as Form1's \"Enable flight commands\".");
            toolbar.Controls.AddRange(new Control[] { _btnApiControl, _btnArm, _btnTakeoff, _btnLand, _btnHover, _btnSticksLive });

            // Video fills the whole remaining area; joysticks/HUD float on top of it at fixed
            // margins from the corners, repositioned on every resize rather than relying on Anchor
            // math against a size guessed at construction time.
            var videoArea = new Panel { Dock = DockStyle.Fill, BackColor = Color.Black };

            _telemetry.AutoSize = true;
            _telemetry.BackColor = Theme.Bg1;
            _telemetry.Padding = new Padding(8);

            // Per-stick tooltips aren't possible any more (they're not Controls - see JoystickState's
            // doc comment) - one combined tooltip on _video itself covers both.
            _tip.SetToolTip(_video, $"Left stick (Mode 2): yaw rate (±{MaxYawRateDeg:F0} deg/s) / climb rate (±{MaxVerticalSpeed:F1} m/s). Right stick: lateral / forward-back speed (±{MaxLateralSpeed:F1} m/s). Centre on either = stop and hold - SimpleFlight's own velocity controller actively brakes, same as the real drone.");
            _stickLeft.ValueChanged += (x, y) => { _yaw = (x - 128) / 127f; _throttle = (y - 128) / 127f; };
            _stickRight.ValueChanged += (x, y) => { _roll = (x - 128) / 127f; _pitch = (y - 128) / 127f; };

            // Sticks aren't Controls, so _video itself owns hit-testing/dragging for both - Capture
            // keeps Move/Up events coming even if the drag goes outside _video's bounds, same as the
            // old JoystickControl's per-control Capture did.
            _video.MouseDown += (s, e) =>
            {
                if (_stickLeft.HitTest(e.Location)) { _video.Capture = true; _stickLeft.MouseDown(e.Location); RecomposeVideo(); }
                else if (_stickRight.HitTest(e.Location)) { _video.Capture = true; _stickRight.MouseDown(e.Location); RecomposeVideo(); }
            };
            _video.MouseMove += (s, e) =>
            {
                if (!_stickLeft.Dragging && !_stickRight.Dragging) return;
                if (_stickLeft.Dragging) _stickLeft.MouseMove(e.Location);
                if (_stickRight.Dragging) _stickRight.MouseMove(e.Location);
                RecomposeVideo();
            };
            _video.MouseUp += (s, e) =>
            {
                if (!_stickLeft.Dragging && !_stickRight.Dragging) return;
                _video.Capture = false;
                if (_stickLeft.Dragging) _stickLeft.MouseUp();
                if (_stickRight.Dragging) _stickRight.MouseUp();
                RecomposeVideo();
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
            _tip.SetToolTip(_btnCameraSettings, "Adjust the chase camera's tilt and zoom.");
            _btnCameraSettings.Click += (s, e) => _cameraSettingsPanel.Visible = !_cameraSettingsPanel.Visible;
            _sldCameraTilt.ValueChanged += (s, e) =>
            {
                _cameraTiltRad = _sldCameraTilt.Value * MathF.PI / 180f;
                if (_videoClient.Connected)
                {
                    float tilt = _cameraTiltRad;
                    Task.Run(() => { try { _videoClient.SimSetCameraPose("0", CameraOffsetX, 0f, CameraOffsetZ, tilt, 0f, 0f); } catch { } });
                }
            };
            _sldCameraZoom.ValueChanged += (s, e) =>
            {
                _cameraFovDeg = _sldCameraZoom.Value;
                if (_videoClient.Connected)
                {
                    float fov = _cameraFovDeg;
                    Task.Run(() => { try { _videoClient.SimSetCameraFov("0", fov); } catch { } });
                }
            };

            // The sticks are NOT added here - they're not Controls any more, they're drawn directly
            // onto _video's own bitmap (RecomposeVideo). Only the HUD/buttons/settings panels are
            // real overlapping Controls now.
            videoArea.Controls.Add(_video);
            videoArea.Controls.Add(_telemetry);
            videoArea.Controls.Add(_btnToggleControls);
            videoArea.Controls.Add(_btnStickSettings);
            videoArea.Controls.Add(_stickSettingsPanel);
            videoArea.Controls.Add(_btnCameraSettings);
            videoArea.Controls.Add(_cameraSettingsPanel);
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
                _btnToggleControls.Location = new Point(videoArea.ClientSize.Width - _btnToggleControls.Width - 12, 12);
                _btnStickSettings.Location = new Point(_btnToggleControls.Left - _btnStickSettings.Width - 8, 12);
                _stickSettingsPanel.Location = new Point(_btnStickSettings.Left - _stickSettingsPanel.Width + _btnStickSettings.Width, _btnStickSettings.Bottom + 4);
                _btnCameraSettings.Location = new Point(_btnStickSettings.Left - _btnCameraSettings.Width - 8, 12);
                _cameraSettingsPanel.Location = new Point(_btnCameraSettings.Left - _cameraSettingsPanel.Width + _btnCameraSettings.Width, _btnCameraSettings.Bottom + 4);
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
            Disposed += (s, e) => { _lifetimeCts.Cancel(); _client.Dispose(); _videoClient.Dispose(); _video.Image?.Dispose(); _baseFrame?.Dispose(); };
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

            var composite = new Bitmap(target.Width, target.Height);
            using (var g = Graphics.FromImage(composite))
            {
                g.SmoothingMode = SmoothingMode.AntiAlias;
                if (_baseFrame != null) g.DrawImage(_baseFrame, 0, 0, target.Width, target.Height);
                else g.Clear(Color.Black);

                _stickLeft.Draw(g);
                _stickRight.Draw(g);
            }

            var old = _video.Image;
            _video.Image = composite;
            old?.Dispose();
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
                Process.Start(new ProcessStartInfo
                {
                    FileName = exePath,
                    // -RenderOffscreen + these scalability console commands measured ~2x faster
                    // simGetImage (560ms -> 230-290ms/frame) at the SAME capture resolution and
                    // near-identical file size - none of these touch actual capture resolution,
                    // only rendering cost (shadows/post-process/effects/view-distance/AA/foliage).
                    Arguments = "-windowed -RenderOffscreen -ExecCmds=\"sg.ShadowQuality 0, sg.PostProcessQuality 0, sg.EffectsQuality 0, sg.ViewDistanceQuality 0, sg.AntiAliasingQuality 0, sg.FoliageQuality 0\"",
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

        void UiInvoke(Action a)
        {
            if (!IsHandleCreated || IsDisposed) return;
            try { BeginInvoke(a); } catch { }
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
                        float targetVx = _pitch * MaxForwardSpeed;
                        float targetVy = _roll * MaxLateralSpeed;
                        float targetVz = -_throttle * MaxVerticalSpeed;
                        float targetYawRate = _yaw * MaxYawRateDeg;

                        float alpha = 1f - MathF.Exp(-dt / VelocitySmoothingTau);
                        _curVx += (targetVx - _curVx) * alpha;
                        _curVy += (targetVy - _curVy) * alpha;
                        _curVz += (targetVz - _curVz) * alpha;
                        _curYawRate += (targetYawRate - _curYawRate) * alpha;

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
                            string text = $"pos (x,y,z): {t.X:F2}, {t.Y:F2}, {t.Z:F2} m\r\n" +
                                          $"attitude (r,p,y): {t.RollDeg:F1}, {t.PitchDeg:F1}, {t.YawDeg:F1} deg\r\n" +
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

        // AirSim has no video-streaming protocol for external/chase views - simGetImage is a
        // one-shot PNG-compressed screenshot over the same RPC channel, so this is a polling
        // slideshow, not real video. Measured ~400ms/call (near AirSim's own capture+encode
        // ceiling) - a near-zero delay just re-issues the next capture as soon as the last one
        // lands rather than stacking extra wait on top of it. Runs on _videoClient, a separate
        // connection from _client, so these slow calls can never block stick responsiveness.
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
                            // Behind and above the vehicle, tilted down to look at it - relative to
                            // the vehicle body (see AirSimMultirotorClient.SimSetCameraPose), so the
                            // offset+tilt only needs to run once per connection; the camera then
                            // rides along. Uses whatever tilt/FOV the sliders are currently set to
                            // (including if adjusted before ever connecting), not fixed defaults.
                            try
                            {
                                _videoClient.SimSetCameraPose("0", CameraOffsetX, 0f, CameraOffsetZ, _cameraTiltRad, 0f, 0f);
                                _videoClient.SimSetCameraFov("0", _cameraFovDeg);
                                _cameraPosed = true;
                            }
                            catch { /* retry next tick */ }
                        }
                        try
                        {
                            byte[] png = _videoClient.SimGetImage();
                            if (png.Length > 0)
                            {
                                Bitmap frame;
                                using (var ms = new MemoryStream(png))
                                using (var tmp = new Bitmap(ms))
                                    frame = new Bitmap(tmp);   // real pixel copy - safe to use after ms/tmp are disposed
                                UiInvoke(() =>
                                {
                                    var scaled = ScaleToFit(frame, _video.ClientSize);
                                    frame.Dispose();
                                    _baseFrame?.Dispose();
                                    _baseFrame = scaled;
                                    RecomposeVideo();
                                });
                            }
                        }
                        catch { /* transient RPC hiccup - next tick retries */ }
                    }
                    await Task.Delay(10, ct);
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
                    foreach (var p in procs) p.Dispose();

                    UiInvoke(() =>
                    {
                        if (running)
                        {
                            _airSimStatus.Text = "AirSim: running"; _airSimStatus.ForeColor = Theme.Good;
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
                    UiInvoke(() =>
                    {
                        SetDot(_dotGamepad, connected);
                        if (connected)
                        {
                            _stickLeft.SetVisualPosition(gp.LeftX, gp.LeftY);
                            _stickRight.SetVisualPosition(gp.RightX, gp.RightY);
                            RecomposeVideo();
                        }
                    });
                    await Task.Delay(16, ct);   // ~60Hz, typical game-controller poll rate
                }
            }
            catch (OperationCanceledException) { }
        }
    }
}
