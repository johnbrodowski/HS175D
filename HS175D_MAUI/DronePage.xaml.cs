using LibVLCSharp.Shared;

namespace HS175D_MAUI
{
    public partial class DronePage : ContentPage
    {
        LibVLC? _libVLC;
        MediaPlayer? _mediaPlayer;
        readonly DroneControl _control = new();
        readonly DroneJsonClient _json = new();

        // mirrors VideoPanel.cs's _lowLat/_csi toggle state exactly
        bool _lowLat;
        int _csi;

        // Bars alpha is user-adjustable (Settings panel) independent of the armed/disarmed colour -
        // ApplyBarsColor() re-combines both any time either changes.
        double _barsAlpha = 0.5;

#if ANDROID
        CancellationTokenSource? _immersiveCts;
#endif

        // rtsp-tcp: the drone's video is RTP interleaved over the RTSP TCP connection
        // (docs/COMMANDS.md), so force TCP transport rather than let VLC try UDP RTP first.
        const string RtspPath = "hy_syma:ls155633@{0}:19200/HYSymaH264VideoSMS";

        public DronePage()
        {
            InitializeComponent();

            // Left stick = throttle (vertical) + yaw (horizontal), right stick = pitch (vertical) +
            // roll (horizontal) - standard "Mode 2" RC convention. Swap here if that's backwards for
            // how you fly. Both axes self-centre to 128 on release, which matches this airframe's
            // real throttle behaviour (128 = hold, not off) as well as yaw/pitch/roll.
            StickLeft.ValueChanged += (x, y) => { _control.SetYaw(x); _control.SetThrottle(y); };
            StickRight.ValueChanged += (x, y) => { _control.SetRoll(x); _control.SetPitch(y); };

            _control.TelemetryUpdated += t => MainThread.BeginInvokeOnMainThread(() =>
            {
                HudBatt.Text = t.BattBars is int bars ? $"Batt: {bars}/4" : "Batt: --";
                HudGps.Text = t.Sats is int sats ? $"Sats: {sats} {(t.Fix == true ? "FIX" : "")}" : "Sats: --";
                HudAttitude.Text = t.Yaw is double yaw
                    ? $"Y:{yaw:F0} P:{t.Pitch:F0} R:{t.Roll:F0}"
                    : "Y/P/R: --";
                if (t.Pitch is double p && t.Roll is double r) Horizon.SetAttitude(p, r);
            });
        }

        protected override void OnAppearing()
        {
            base.OnAppearing();
#if ANDROID
            MainActivity.ApplyImmersiveMode();
            // A one-off (or even an 8-shot burst) re-apply wasn't enough - something keeps bringing the
            // bars back for as long as this page is open, not just once near the start. Keep reasserting
            // continuously until the page closes instead of trying to pin the exact trigger/timing.
            _immersiveCts = new CancellationTokenSource();
            _ = ReassertImmersiveModeAsync(_immersiveCts.Token);
#endif
            if (_libVLC == null)
            {
                Core.Initialize();
                _libVLC = new LibVLC("--rtsp-tcp", "--verbose=2");
                _libVLC.Log += (s, e) => System.Diagnostics.Debug.WriteLine($"[VLC {e.Level}] {e.Message}");

                _mediaPlayer = new MediaPlayer(_libVLC);
                _mediaPlayer.EncounteredError += (s, e) =>
                    MainThread.BeginInvokeOnMainThread(() => LblVideoStatus.Text = "Video: ERROR (see logcat [VLC])");
                _mediaPlayer.Playing += (s, e) =>
                    MainThread.BeginInvokeOnMainThread(() =>
                    {
                        LblVideoStatus.Text = "Video: playing";
#if ANDROID
                        MainActivity.ApplyImmersiveMode();
#endif
                    });
                _mediaPlayer.Buffering += (s, e) =>
                    MainThread.BeginInvokeOnMainThread(() => LblVideoStatus.Text = $"Video: buffering {e.Cache:F0}%");
                _mediaPlayer.EndReached += (s, e) =>
                    MainThread.BeginInvokeOnMainThread(() => LblVideoStatus.Text = "Video: stream ended");

                VideoView.MediaPlayer = _mediaPlayer;

#if ANDROID
                // The native SurfaceView never learns its real on-screen position/size until
                // something forces a layout recalculation (this is a known LibVLCSharp/Android gap -
                // rotating the phone was making it flash into view momentarily because rotation
                // forces exactly that recalculation). Force it explicitly whenever the view's actual
                // size becomes known instead of waiting on an OS-triggered relayout.
                VideoView.SizeChanged += (s, e) =>
                {
                    if (VideoView.Handler?.PlatformView is LibVLCSharp.Platforms.Android.VideoView androidVv)
                        androidVv.TriggerLayoutChangeListener();
                };
#endif
            }
        }

        async void OnConnectClicked(object? sender, EventArgs e)
        {
            if (_control.Connected)
            {
                _control.Disconnect();
                _json.Disconnect();
                _mediaPlayer?.Stop();
                LblStatus.Text = "Disconnected";
                LblVideoStatus.Text = "Video: -";
                BtnConnect.Text = "Connect";
                SwArm.IsToggled = false;
                HudBatt.Text = "Batt: --"; HudGps.Text = "Sats: --"; HudAttitude.Text = "Y/P/R: --";
                return;
            }

            string host = EntryHost.Text?.Trim() ?? "";
            if (string.IsNullOrEmpty(host)) { LblStatus.Text = "enter a host/IP"; return; }

            try
            {
                _control.Connect(host);
                LblStatus.Text = $"Connected to {host}";
                BtnConnect.Text = "Disconnect";

                try { await _json.ConnectAsync(host); }
                catch (Exception jex) { LblStatus.Text += $"  (JSON failed: {jex.Message})"; }

#if ANDROID
                if (VideoView.Handler?.PlatformView is LibVLCSharp.Platforms.Android.VideoView androidVv)
                    androidVv.TriggerLayoutChangeListener();
#endif
                var uri = new Uri("rtsp://" + string.Format(RtspPath, host));
                using var media = new Media(_libVLC!, uri);
                _mediaPlayer?.Play(media);
                LblVideoStatus.Text = "Video: connecting...";
            }
            catch (Exception ex)
            {
                LblStatus.Text = "Connect failed: " + ex.Message;
            }
        }

        void OnGimbalUpPressed(object? sender, EventArgs e) => _control.SetGimbal(0x80);
        void OnGimbalDownPressed(object? sender, EventArgs e) => _control.SetGimbal(0x40);
        void OnGimbalReleased(object? sender, EventArgs e) => _control.SetGimbal(0x00);

        // SAFETY GATE, matches Form1.cs's "Enable flight commands" checkbox - off streams neutral
        // only, on lets the joysticks actually reach the drone. Also tints the top bar red while
        // armed, a compact version of the WinForms app's full-screen red overlay.
        void OnArmToggled(object? sender, ToggledEventArgs e)
        {
            _control.SetArmed(e.Value);
            ApplyBarsColor();
        }

        // Recombines the armed/disarmed base colour with the user's Bars-opacity slider value -
        // called any time either input changes, so neither one silently overwrites the other.
        void ApplyBarsColor()
        {
            int a = (int)Math.Clamp(_barsAlpha * 255, 0, 255);
            Color c = SwArm.IsToggled ? Color.FromRgba(204, 0, 0, a) : Color.FromRgba(0, 0, 0, a);
            TopBar.BackgroundColor = c;
            BottomBar.BackgroundColor = c;
        }

        void OnToggleSticksClicked(object? sender, EventArgs e)
        {
            bool show = !StickLeft.IsVisible;
            StickLeft.IsVisible = show;
            StickRight.IsVisible = show;
        }

        void OnMenuClicked(object? sender, EventArgs e) => MenuPanel.IsVisible = !MenuPanel.IsVisible;

        void OnToggleHorizonClicked(object? sender, EventArgs e) => Horizon.IsVisible = !Horizon.IsVisible;

        void OnSettingsClicked(object? sender, EventArgs e) => SettingsPanel.IsVisible = !SettingsPanel.IsVisible;

        // ---- Settings panel: live opacity controls for the overlay chrome ----
        void OnBarsOpacityChanged(object? sender, ValueChangedEventArgs e)
        {
            _barsAlpha = e.NewValue;
            ApplyBarsColor();
        }
        void OnStickRingOpacityChanged(object? sender, ValueChangedEventArgs e)
        {
            StickLeft.RingOpacity = e.NewValue;
            StickRight.RingOpacity = e.NewValue;
        }
        void OnStickKnobOpacityChanged(object? sender, ValueChangedEventArgs e)
        {
            StickLeft.KnobOpacity = e.NewValue;
            StickRight.KnobOpacity = e.NewValue;
        }
        void OnHorizonBackingOpacityChanged(object? sender, ValueChangedEventArgs e) => Horizon.BackingOpacity = e.NewValue;
        void OnHorizonLinesOpacityChanged(object? sender, ValueChangedEventArgs e) => Horizon.LineOpacity = e.NewValue;
        void OnMenuPanelOpacityChanged(object? sender, ValueChangedEventArgs e)
        {
            int a = (int)Math.Clamp(e.NewValue * 255, 0, 255);
            MenuPanel.BackgroundColor = Color.FromRgba(0, 0, 0, a);
        }

        async void OnCloseClicked(object? sender, EventArgs e) => await Navigation.PopAsync(animated: false);

        // Photo has no confirmed JSON command in the working WinForms app - the only implemented
        // path is this UDP stick pulse (payload[8]=0x01), labeled "Photo?" there too. Mirrored as-is.
        void OnPhotoClicked(object? sender, EventArgs e) => _control.PulsePhoto();

        // Record on/off: JSON CMD 100 PARAM "1"/"0" - matches Form1.cs's BtnRecOn_Click/BtnRecOff_Click
        // exactly (unlike Photo, these buttons carry no "?" - the more-trusted, actually-wired path).
        async void OnRecOnClicked(object? sender, EventArgs e) => await TrySendJson(100, "1");
        async void OnRecOffClicked(object? sender, EventArgs e) => await TrySendJson(100, "0");

        // CMD 127 camera resolution/fps toggle - matches VideoPanel.cs's btnLowLat_Click exactly,
        // including the safety guard: sending it with no live stream wedges the drone's video until
        // a reboot, so this only fires while playback is actually running.
        async void OnLowLatClicked(object? sender, EventArgs e)
        {
            if (_mediaPlayer == null || !_mediaPlayer.IsPlaying) { LblStatus.Text = "hit Connect first"; return; }
            _lowLat = !_lowLat;
            await TrySendJson(127, _lowLat ? "{\"camera\":0,\"reso\":\"2K_L\",\"fps\":50}"
                                            : "{\"camera\":0,\"reso\":\"2.7K\",\"fps\":25}");
            BtnLowLat.Text = _lowLat ? "⚡2.7K" : "⚡2K";
        }

        // CMD 75 CSI_SWITCH camera source - matches VideoPanel.cs's btnCam_Click exactly, same
        // live-stream guard, cycling csi_num 0->1->2 (front/bottom mapping undocumented for this unit).
        async void OnCamClicked(object? sender, EventArgs e)
        {
            if (_mediaPlayer == null || !_mediaPlayer.IsPlaying) { LblStatus.Text = "hit Connect first"; return; }
            _csi = (_csi + 1) % 3;
            await TrySendJson(75, $"{{\"csi_num\":{_csi}}}");
            BtnCam.Text = $"Cam:{_csi}";
        }

        async Task TrySendJson(int cmd, string paramJson)
        {
            try { await _json.SendAsync(cmd, paramJson); }
            catch (Exception ex) { LblStatus.Text = $"CMD {cmd} failed: {ex.Message}"; }
        }

#if ANDROID
        async Task ReassertImmersiveModeAsync(CancellationToken ct)
        {
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    await Task.Delay(500, ct);
                    MainActivity.ApplyImmersiveMode();
                }
            }
            catch (OperationCanceledException) { }
        }
#endif

        protected override void OnDisappearing()
        {
            base.OnDisappearing();
#if ANDROID
            _immersiveCts?.Cancel();
            _immersiveCts = null;
#endif
            _control.Disconnect();
            _json.Disconnect();
            _mediaPlayer?.Stop();
        }
    }
}
