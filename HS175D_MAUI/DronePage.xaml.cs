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

        // The RTSP *video* session reliably dies after ~30s-60s even though the UDP control link
        // (gimbal etc.) stays up throughout - classic embedded-RTSP-server session timeout, not a
        // real connection loss. A fresh SETUP/PLAY always recovers instantly, so instead of making
        // the operator notice and manually hit Disconnect/Connect, EncounteredError/EndReached below
        // re-run just the video half automatically. _host is only set/cleared alongside a real
        // connect/disconnect so this never fires after the operator has actually disconnected.
        string? _host;
        bool _reconnectingVideo;

#if ANDROID
        // Low-latency video engine (alexeyvasilyev/rtsp-client-android via RtspClientBinding/) -
        // renders H.264 straight off MediaCodec with no read-ahead buffering, unlike LibVLC's
        // ~1s-tuned-best-case pipeline. Created once in OnAppearing and inserted into RootGrid right
        // after VideoView (see DronePage.xaml); PlayVideo below routes to whichever engine is live.
        RtspVideoView? _rtspVideo;
#endif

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

            LoadSettings();
        }

        // ---- Settings persistence: overlay opacities + stick layout survive app restarts ----
        void LoadSettings()
        {
            SldBars.Value = Preferences.Get("dp_bars", SldBars.Value);
            SldStickRing.Value = Preferences.Get("dp_stickRing", SldStickRing.Value);
            SldStickKnob.Value = Preferences.Get("dp_stickKnob", SldStickKnob.Value);
            SldHorizonBacking.Value = Preferences.Get("dp_horizonBacking", SldHorizonBacking.Value);
            SldHorizonLines.Value = Preferences.Get("dp_horizonLines", SldHorizonLines.Value);
            SldMenuPanel.Value = Preferences.Get("dp_menuPanel", SldMenuPanel.Value);
            SldStickSpacing.Value = Preferences.Get("dp_stickSpacing", SldStickSpacing.Value);
            SldStickHeight.Value = Preferences.Get("dp_stickHeight", SldStickHeight.Value);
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
                // LibVLC's defaults assume a jittery WAN and buffer ~1s+ before showing a frame -
                // on this direct local WiFi link that's pure added delay, not jitter protection.
                // Mirrors MpvClient.cs's low-latency recipe (untimed/desync/framedrop/low_delay) as
                // closely as LibVLC's knobs allow: tiny network buffer, no AV-sync smoothing (there's
                // no audio track to sync to anyway - hy_syma:...HYSymaH264VideoSMS is video-only).
                _libVLC = new LibVLC("--rtsp-tcp", "--network-caching=100", "--clock-jitter=0",
                                     "--clock-synchro=0", "--no-audio", "--verbose=2");
                _libVLC.Log += (s, e) => System.Diagnostics.Debug.WriteLine($"[VLC {e.Level}] {e.Message}");

                _mediaPlayer = new MediaPlayer(_libVLC);
                _mediaPlayer.EncounteredError += (s, e) =>
                    MainThread.BeginInvokeOnMainThread(() =>
                    {
                        LblVideoStatus.Text = "Video: ERROR (see logcat [VLC])";
                        BtnLowLat.IsEnabled = BtnCam.IsEnabled = false;
                        TriggerVideoReconnect();
                    });
                _mediaPlayer.Playing += (s, e) =>
                    MainThread.BeginInvokeOnMainThread(() =>
                    {
                        LblVideoStatus.Text = "Video: playing";
                        BtnLowLat.IsEnabled = BtnCam.IsEnabled = true;
#if ANDROID
                        MainActivity.ApplyImmersiveMode();
#endif
                    });
                _mediaPlayer.Buffering += (s, e) =>
                    MainThread.BeginInvokeOnMainThread(() => LblVideoStatus.Text = $"Video: buffering {e.Cache:F0}%");
                _mediaPlayer.EndReached += (s, e) =>
                    MainThread.BeginInvokeOnMainThread(() =>
                    {
                        LblVideoStatus.Text = "Video: stream ended";
                        BtnLowLat.IsEnabled = BtnCam.IsEnabled = false;
                        TriggerVideoReconnect();
                    });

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

                _rtspVideo = new RtspVideoView { IsVisible = false };
                _rtspVideo.Connecting += (s, e) =>
                    MainThread.BeginInvokeOnMainThread(() => LblVideoStatus.Text = "Video: connecting...");
                _rtspVideo.FirstFrameRendered += (s, e) =>
                    MainThread.BeginInvokeOnMainThread(() =>
                    {
                        LblVideoStatus.Text = "Video: playing";
                        BtnLowLat.IsEnabled = BtnCam.IsEnabled = true;
                        MainActivity.ApplyImmersiveMode();
                    });
                _rtspVideo.Disconnected += (s, e) =>
                    MainThread.BeginInvokeOnMainThread(() =>
                    {
                        LblVideoStatus.Text = "Video: stream ended";
                        BtnLowLat.IsEnabled = BtnCam.IsEnabled = false;
                        TriggerVideoReconnect();
                    });
                _rtspVideo.Failed += (s, message) =>
                    MainThread.BeginInvokeOnMainThread(() =>
                    {
                        LblVideoStatus.Text = $"Video: ERROR {message}";
                        BtnLowLat.IsEnabled = BtnCam.IsEnabled = false;
                        TriggerVideoReconnect();
                    });
                _rtspVideo.FailedUnauthorized += (s, e) =>
                    MainThread.BeginInvokeOnMainThread(() => LblVideoStatus.Text = "Video: auth failed");
                // index 1 = right after VideoView (index 0) - same low z-order, still under every
                // bar/panel/joystick/scrim declared later in DronePage.xaml.
                RootGrid.Children.Insert(1, _rtspVideo);
#endif
            }
        }

        async void OnConnectClicked(object? sender, EventArgs e)
        {
            if (_control.Connected)
            {
                _host = null;   // stops any in-flight/future auto-reconnect from resurrecting video
                _control.Disconnect();
                _json.Disconnect();
                _mediaPlayer?.Stop();
#if ANDROID
                _rtspVideo?.Stop();
#endif
                LblStatus.Text = "Disconnected";
                LblVideoStatus.Text = "Video: -";
                BtnConnect.Text = "Connect";
                BtnLowLat.IsEnabled = BtnCam.IsEnabled = false;
                SwArm.IsToggled = false;
                HudBatt.Text = "Batt: --"; HudGps.Text = "Sats: --"; HudAttitude.Text = "Y/P/R: --";
                return;
            }

            string host = EntryHost.Text?.Trim() ?? "";
            if (string.IsNullOrEmpty(host)) { LblStatus.Text = "enter a host/IP"; return; }

            try
            {
                _control.Connect(host);
                _host = host;
                LblStatus.Text = $"Connected to {host}";
                BtnConnect.Text = "Disconnect";

                try { await _json.ConnectAsync(host); }
                catch (Exception jex) { LblStatus.Text += $"  (JSON failed: {jex.Message})"; }

#if ANDROID
                if (VideoView.Handler?.PlatformView is LibVLCSharp.Platforms.Android.VideoView androidVv)
                    androidVv.TriggerLayoutChangeListener();
#endif
                PlayVideo(host);
            }
            catch (Exception ex)
            {
                LblStatus.Text = "Connect failed: " + ex.Message;
            }
        }

        void PlayVideo(string host)
        {
#if ANDROID
            if (_rtspVideo != null)
            {
                VideoView.IsVisible = false;
                _rtspVideo.IsVisible = true;
                _rtspVideo.Play($"rtsp://{host}:19200/HYSymaH264VideoSMS", "hy_syma", "ls155633");
                LblVideoStatus.Text = "Video: connecting...";
                return;
            }
#endif
            var uri = new Uri("rtsp://" + string.Format(RtspPath, host));
            using var media = new Media(_libVLC!, uri);
            _mediaPlayer?.Play(media);
            LblVideoStatus.Text = "Video: connecting...";
        }

        // The embedded RTSP server times out the video session periodically (~30s-60s) even though
        // the UDP control link stays healthy throughout - a fresh SETUP/PLAY always recovers
        // instantly, so re-run just that instead of making the operator notice and manually
        // reconnect. Guarded by _reconnectingVideo (no overlapping attempts) and _host (never fires
        // once the operator has actually disconnected).
        void TriggerVideoReconnect()
        {
            if (_reconnectingVideo || _host == null) return;
            _reconnectingVideo = true;
            _ = ReconnectVideoAsync();
        }

        async Task ReconnectVideoAsync()
        {
            try
            {
                await Task.Delay(300);
                if (_host != null) PlayVideo(_host);
            }
            finally { _reconnectingVideo = false; }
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

        // Popup panels close on an outside tap via Scrim (below), so both toggles here also keep
        // the scrim's visibility in sync with "is any panel open".
        void OnMenuClicked(object? sender, EventArgs e)
        {
            MenuPanel.IsVisible = !MenuPanel.IsVisible;
            UpdateScrim();
        }

        void OnToggleHorizonClicked(object? sender, EventArgs e) => Horizon.IsVisible = !Horizon.IsVisible;

        void OnSettingsClicked(object? sender, EventArgs e)
        {
            SettingsPanel.IsVisible = !SettingsPanel.IsVisible;
            UpdateScrim();
        }

        void UpdateScrim() => Scrim.IsVisible = MenuPanel.IsVisible || SettingsPanel.IsVisible;

        // Full-screen invisible scrim tap: closes whichever popup panel is open, so tapping
        // anywhere outside it (e.g. to get back to a joystick quickly) dismisses it.
        void OnScrimTapped(object? sender, TappedEventArgs e)
        {
            MenuPanel.IsVisible = false;
            SettingsPanel.IsVisible = false;
            Scrim.IsVisible = false;
        }

        // ---- Settings panel: live opacity/layout controls for the overlay chrome, persisted via
        // Preferences so they're restored next time the app opens. ----
        void OnBarsOpacityChanged(object? sender, ValueChangedEventArgs e)
        {
            _barsAlpha = e.NewValue;
            ApplyBarsColor();
            Preferences.Set("dp_bars", e.NewValue);
        }
        void OnStickRingOpacityChanged(object? sender, ValueChangedEventArgs e)
        {
            StickLeft.RingOpacity = e.NewValue;
            StickRight.RingOpacity = e.NewValue;
            Preferences.Set("dp_stickRing", e.NewValue);
        }
        void OnStickKnobOpacityChanged(object? sender, ValueChangedEventArgs e)
        {
            StickLeft.KnobOpacity = e.NewValue;
            StickRight.KnobOpacity = e.NewValue;
            Preferences.Set("dp_stickKnob", e.NewValue);
        }
        void OnHorizonBackingOpacityChanged(object? sender, ValueChangedEventArgs e)
        {
            Horizon.BackingOpacity = e.NewValue;
            Preferences.Set("dp_horizonBacking", e.NewValue);
        }
        void OnHorizonLinesOpacityChanged(object? sender, ValueChangedEventArgs e)
        {
            Horizon.LineOpacity = e.NewValue;
            Preferences.Set("dp_horizonLines", e.NewValue);
        }
        void OnMenuPanelOpacityChanged(object? sender, ValueChangedEventArgs e)
        {
            int a = (int)Math.Clamp(e.NewValue * 255, 0, 255);
            MenuPanel.BackgroundColor = Color.FromRgba(0, 0, 0, a);
            Preferences.Set("dp_menuPanel", e.NewValue);
        }

        // Stick spacing = inset from the screen edge (bigger = closer together); stick height =
        // bottom margin (bigger = higher up the screen). Both apply to left/right symmetrically.
        void OnStickSpacingChanged(object? sender, ValueChangedEventArgs e)
        {
            StickLeft.Margin = new Thickness(e.NewValue, 0, 0, StickLeft.Margin.Bottom);
            StickRight.Margin = new Thickness(0, 0, e.NewValue, StickRight.Margin.Bottom);
            Preferences.Set("dp_stickSpacing", e.NewValue);
        }
        void OnStickHeightChanged(object? sender, ValueChangedEventArgs e)
        {
            StickLeft.Margin = new Thickness(StickLeft.Margin.Left, 0, 0, e.NewValue);
            StickRight.Margin = new Thickness(0, 0, StickRight.Margin.Right, e.NewValue);
            Preferences.Set("dp_stickHeight", e.NewValue);
        }

        async void OnCloseClicked(object? sender, EventArgs e) => await Navigation.PopAsync(animated: false);

        // Photo has no confirmed JSON command in the working WinForms app - the only implemented
        // path is this UDP stick pulse (payload[8]=0x01), labeled "Photo?" there too. Mirrored as-is.
        void OnPhotoClicked(object? sender, EventArgs e) => _control.PulsePhoto();

        // Record on/off: JSON CMD 100 PARAM "1"/"0" - matches Form1.cs's BtnRecOn_Click/BtnRecOff_Click
        // exactly (unlike Photo, these buttons carry no "?" - the more-trusted, actually-wired path).
        async void OnRecOnClicked(object? sender, EventArgs e) => await TrySendJson(100, "1");
        async void OnRecOffClicked(object? sender, EventArgs e) => await TrySendJson(100, "0");

        // CMD 127 camera resolution/fps toggle - matches VideoPanel.cs's btnLowLat_Click exactly.
        // Sending it with no live stream wedges the drone's video until a reboot, so the button
        // itself stays IsEnabled=false until Playing fires (see OnAppearing) - it's physically
        // untappable before that, rather than tappable-but-rejected.
        async void OnLowLatClicked(object? sender, EventArgs e)
        {
            _lowLat = !_lowLat;
            await TrySendJson(127, _lowLat ? "{\"camera\":0,\"reso\":\"2K_L\",\"fps\":50}"
                                            : "{\"camera\":0,\"reso\":\"2.7K\",\"fps\":25}");
            BtnLowLat.Text = _lowLat ? "⚡2.7K" : "⚡2K";
        }

        // CMD 75 CSI_SWITCH camera source - matches VideoPanel.cs's btnCam_Click exactly, same
        // Playing-gated IsEnabled as BtnLowLat above, cycling csi_num 0->1->2 (front/bottom mapping
        // undocumented for this unit).
        async void OnCamClicked(object? sender, EventArgs e)
        {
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
#if ANDROID
            _rtspVideo?.Stop();
#endif
        }
    }
}
