using System.Net;
using System.Net.Sockets;

namespace HS175D
{
    /// <summary>
    /// Embedded RTSP viewer for the drone camera. The feed is H.264 (or H.265) RTP interleaved over
    /// TCP on port 19200; URL + creds recovered from the HS GPS V5 app (see Form1.OpenVideo /
    /// docs/PROTOCOL.md §1). Rendered in-app via the <b>mpv</b> engine (FFmpeg-based, low latency) —
    /// its native libmpv-2.dll ships with the Endpne.LibMPV.Windows package and is embedded straight
    /// into <c>_videoHost</c> via mpv's <c>wid</c> option (see <see cref="MpvClient"/>). mpv replaced
    /// LibVLC here because it tracks the live feed with far less delay and cleaner picture — matching
    /// the phone apps — and reconnects/switches codecs without the single-client hangs VLC had.
    ///
    /// The toolbar controls (play/stop/snap/codec/scale/probe/status) are real Designer controls in
    /// <c>VideoPanel.Designer.cs</c>. The mpv player is created lazily on first Play (it needs the
    /// host panel's live HWND) and lives for the control's lifetime; if libmpv fails to load, the
    /// panel degrades to a message.
    /// </summary>
    public sealed partial class VideoPanel : UserControl
    {
        const int RtspPort = 19200;
        const string RtspUser = "hy_syma";
        const string RtspPass = "ls155633";

        Func<string>? _ipProvider;
        MpvClient? _mpv;
        bool _runtimeReady;

        // The ONLY thing the ctor does is build the Designer controls, so this drops cleanly onto
        // Form1's surface and shows its buttons AT DESIGN TIME with zero side effects — no theming,
        // no mpv, no errors. All runtime wiring is deferred to SetIpProvider (below), which the
        // designer never calls. _videoHost stays a plain black placeholder panel until then.
        public VideoPanel()
        {
            InitializeComponent();
        }

        // Called once at RUNTIME by the host (Form1 / ReWorkbench). Supplies the LIVE Drone IP so
        // Play/Probe follow whatever IP is set in the host window (e.g. 10.9.1.1 for the AirCard
        // bridge), and lazily brings up theming. Because only runtime code calls this, the native
        // libs are never touched at design time. mpv itself is created on first Play (below).
        public void SetIpProvider(Func<string> ipProvider)
        {
            _ipProvider = ipProvider;
            if (_runtimeReady) return;
            _runtimeReady = true;
            Disposed += (s, e) => Cleanup();   // release mpv — dropped in the Designer refactor

            Dock = DockStyle.Fill;
            BackColor = Theme.Bg1;

            Theme.Apply(this);                                  // recolor the Designer controls
            // Accent the Play button + mute the status label (special cases Theme.Apply won't infer).
            btnPlay.BackColor = Theme.AccentDim; btnPlay.ForeColor = Color.White;
            btnPlay.FlatAppearance.BorderColor = Theme.Accent;
            btnPlay.FlatAppearance.MouseOverBackColor = Theme.Accent;
            _status.ForeColor = Theme.Muted;
            _videoHost.BackColor = Color.Black;
        }

        // ── event handlers (wired in VideoPanel.Designer.cs) ─────────────────────────────
        void btnPlay_Click(object? sender, EventArgs e) => Play();
        void btnStop_Click(object? sender, EventArgs e) { try { _mpv?.Stop(); SetStatus("stopped", Theme.Muted); } catch { } }
        void btnSnap_Click(object? sender, EventArgs e) => Snapshot();
        void btnProbe_Click(object? sender, EventArgs e) => ProbeUdp1563();
        void scaleMode_Changed(object? sender, EventArgs e) => ApplyScaleMode();

        // Resolve the Drone IP fresh each time (falls back to the drone's factory AP IP).
        string Ip()
        {
            string v = _ipProvider?.Invoke() ?? "";
            return string.IsNullOrWhiteSpace(v) ? "192.168.100.1" : v.Trim();
        }

        string Url() => _codec.SelectedIndex == 1
            ? $"rtsp://{RtspUser}:{RtspPass}@{Ip()}:{RtspPort}/HYSymaH265VideoSMS"
            : $"rtsp://{RtspUser}:{RtspPass}@{Ip()}:{RtspPort}/HYSymaH264VideoSMS";

        void Play()
        {
            try
            {
                // Create mpv lazily on first Play — _videoHost.Handle is guaranteed live by now and
                // becomes mpv's render target (wid). loadfile replaces any current stream, so it also
                // cleanly closes the old RTSP session when reconnecting or switching H.264<->H.265
                // (the drone's RTSP server is single-client and used to hang under LibVLC on this).
                _mpv ??= new MpvClient(_videoHost.Handle);
                _mpv.Load(Url());
                ApplyScaleMode();
                SetStatus("playing " + Url(), Theme.Good);
            }
            catch (Exception ex)
            {
                SetStatus("play failed: " + ex.Message, Theme.Danger);
                if (_mpv == null)
                    _videoHost.Controls.Add(new Label
                    {
                        Dock = DockStyle.Fill, ForeColor = Theme.Danger, BackColor = Color.Black,
                        TextAlign = ContentAlignment.MiddleCenter, Font = Theme.Mono,
                        Text = "mpv (libmpv) failed to load:\r\n" + ex.Message + "\r\n\r\nUse the main window's 'Open Video' (external player) instead."
                    });
            }
        }

        // Fit = preserve source aspect (letterbox). Fill = crop the source to fill the whole box with
        // no black bars and no stretching — mpv's panscan does exactly this (1.0 = fully cropped-to-fill).
        void ApplyScaleMode()
        {
            try { _mpv?.SetProperty("panscan", _scaleMode.SelectedIndex == 1 ? "1.0" : "0.0"); }
            catch { /* best-effort */ }
        }

        void Snapshot()
        {
            if (_mpv == null) { SetStatus("snapshot failed (is it playing?)", Theme.Warn); return; }
            try
            {
                string dir = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.MyPictures), "HS175D");
                Directory.CreateDirectory(dir);
                string path = Path.Combine(dir, $"snap_{DateTime.Now:yyyyMMdd_HHmmss}.png");
                _mpv.Command("screenshot-to-file", path, "video");   // "video" = raw frame, no OSD
                SetStatus("saved " + path, Theme.Accent);
            }
            catch (Exception ex) { SetStatus("snapshot error: " + ex.Message, Theme.Danger); }
        }

        // Exploratory: the sibling hs260 streams raw H.264 NAL over UDP 1563 after a D8 C0 D9 handshake.
        // Our PROTOCOL.md §1 saw d8c0d9 on :1563 but dismissed it. This sends the handshake and dumps
        // whatever comes back (Annex-B start codes prepended) to a .h264 file mpv can open — proving or
        // closing the 2nd video path before any decoder work. Does NOT touch the working RTSP player.
        void ProbeUdp1563()
        {
            SetStatus("probing UDP 1563 …", Theme.Accent);
            new Thread(() =>
            {
                UdpClient? udp = null;
                try
                {
                    udp = new UdpClient();
                    udp.Client.SetSocketOption(SocketOptionLevel.Socket, SocketOptionName.ReuseAddress, true);
                    udp.Client.Bind(new IPEndPoint(IPAddress.Any, 1563));
                    udp.Connect(Ip(), 1563);
                    udp.Client.ReceiveTimeout = 1000;
                    udp.Send(new byte[] { 0xD8, 0xC0, 0xD9 }, 3);

                    string dir = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.MyPictures), "HS175D");
                    Directory.CreateDirectory(dir);
                    string path = Path.Combine(dir, $"udp1563_{DateTime.Now:yyyyMMdd_HHmmss}.h264");
                    int packets = 0; long bytes = 0; string first = "";
                    byte[] startCode = { 0x00, 0x00, 0x00, 0x01 };

                    using (var fs = new FileStream(path, FileMode.Create))
                    {
                        long deadline = Environment.TickCount64 + 5000;   // capture ~5 s
                        var from = new IPEndPoint(IPAddress.Any, 0);
                        while (Environment.TickCount64 < deadline)
                        {
                            byte[] data;
                            try { data = udp.Receive(ref from); }
                            catch (SocketException) { continue; }   // timeout — keep waiting until deadline
                            if (data.Length == 0) continue;
                            if (packets == 0)
                            {
                                var sb = new System.Text.StringBuilder();
                                for (int i = 0; i < Math.Min(16, data.Length); i++) sb.Append(data[i].ToString("x2")).Append(' ');
                                first = sb.ToString().TrimEnd();
                            }
                            packets++; bytes += data.Length;
                            fs.Write(startCode, 0, 4);                 // re-frame to Annex-B for the decoder
                            fs.Write(data, 0, data.Length);
                        }
                    }

                    if (packets == 0) { File.Delete(path); SetStatus("UDP 1563: no data (lead closed / drone not streaming there)", Theme.Warn); }
                    else SetStatus($"UDP 1563: {packets} pkts / {bytes} B → {path}  (first: {first})", Theme.Good);
                }
                catch (Exception ex) { SetStatus("UDP 1563 probe failed: " + ex.Message, Theme.Danger); }
                finally { try { udp?.Dispose(); } catch { } }
            })
            { IsBackground = true }.Start();
        }

        void SetStatus(string t, Color c)
        {
            if (!IsHandleCreated) { _status.Text = t; _status.ForeColor = c; return; }
            try { BeginInvoke(() => { _status.Text = t; _status.ForeColor = c; }); } catch { }
        }

        void Cleanup()
        {
            try { _mpv?.Dispose(); } catch { }
            _mpv = null;
        }
    }
}
