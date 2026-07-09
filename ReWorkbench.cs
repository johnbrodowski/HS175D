using System.Collections.Concurrent;
using System.Globalization;
using System.Net;
using System.Net.Sockets;
using System.Text;

namespace HS175D
{
    /// <summary>One observed/recorded frame.</summary>
    sealed class PacketRecord
    {
        public long Ms;            // Environment.TickCount64 at observation
        public PacketDir Dir;
        public string Proto = "";  // "UDP19798" | "UDP23333" | "TCP4646" | "INJECT"
        public byte[] Data = Array.Empty<byte>();
    }

    /// <summary>
    /// Reverse-engineering workbench. A single resizable, dark "mission-control" surface with tabs:
    ///   Monitor   — live colour-coded hex of all app↔drone traffic (taps Form1, read-only).
    ///   Inject    — craft arbitrary frames with auto checksum/wrapper and fire them on any port.
    ///   Replay    — capture the live stream to a file and replay it back to the drone.
    ///   Telemetry — decoded 58xx readout (model / attitude / sats / GPS), flight-console style.
    ///   ESP32     — serial bridge to the ground-station firmware.
    /// Observation is non-invasive: Form1 raises a static PacketTap on its existing send/recv paths;
    /// nothing here changes the flight or telemetry logic.
    /// </summary>
    public sealed class ReWorkbench : Form
    {
        readonly string _ip;
        readonly TabControl _tabs = new() { Dock = DockStyle.Fill };

        // monitor
        readonly RichTextBox _mon = new()
        { Dock = DockStyle.Fill, ReadOnly = true, WordWrap = false, BackColor = Theme.Bg2, ForeColor = Theme.Text, Font = Theme.MonoSmall, BorderStyle = BorderStyle.None };
        readonly ConcurrentQueue<(Color c, string text)> _monQ = new();
        readonly System.Windows.Forms.Timer _flush = new() { Interval = 120 };
        CheckBox _fTx = null!, _fRx = null!, _fHideStream = null!, _fHideSession = null!, _fPause = null!;

        // capture / replay
        readonly List<PacketRecord> _store = new();
        volatile bool _capturing;
        List<PacketRecord> _replay = new();
        CancellationTokenSource? _replayCts;
        Label _capLbl = null!, _replayLbl = null!;

        // telemetry
        Label _tModel = null!, _tFw = null!, _tSats = null!, _tFix = null!, _tGps = null!, _tRaw = null!;
        Label _tBattery = null!, _tAlt = null!, _tMotors = null!, _tState = null!;
        ListBox _subList = null!;
        readonly Dictionary<byte, (int count, int len, string hex)> _subSeen = new();
        long _lastSubRefresh;

        // injector socket (independent of Form1's bound :9961)
        UdpClient? _inj;

        readonly ToolTip _tip = new() { AutoPopDelay = 30000, InitialDelay = 350, ReshowDelay = 80, ShowAlways = true };

        public ReWorkbench(string droneIp)
        {
            _ip = string.IsNullOrWhiteSpace(droneIp) ? "192.168.100.1" : droneIp.Trim();

            Text = "HS175D — RE Workbench";
            ClientSize = new Size(1040, 720);
            MinimumSize = new Size(720, 480);
            Font = new Font("Segoe UI", 9F);
            BackColor = Theme.Bg0;

            _tabs.TabPages.Add(BuildVideoTab());
            _tabs.TabPages.Add(BuildMonitorTab());
            _tabs.TabPages.Add(BuildInjectTab());
            _tabs.TabPages.Add(BuildRampTab());
            _tabs.TabPages.Add(BuildGpsTab());
            _tabs.TabPages.Add(BuildReplayTab());
            _tabs.TabPages.Add(BuildTelemetryTab());
            _tabs.TabPages.Add(BuildEsp32Tab());
            _tabs.TabPages.Add(BuildNrf24Tab());
            Controls.Add(_tabs);   // Dock.Fill — must be added BEFORE the top bar for correct docking
            BuildToolbar();         // Dock.Top
            Theme.StyleTabs(_tabs);

            _flush.Tick += (s, e) => FlushMonitor();
            _flush.Start();

            Form1.PacketTap += OnTap;

            // headless throttle ramp — driveable from curl during bench tests (see DebugBus :8731)
            DebugBus.Register("inject.ramp",
                "throttle ramp over UDP19798 — args {start?=128,target?=200,step?=5,delayMs?=50,framesPerStep?=1,holdSec?=0}  (128=idle/center)",
                this, a =>
                {
                    if (_rampCts != null) return new { error = "ramp already running" };
                    int start = DebugBus.Int(a, "start") ?? 128, target = DebugBus.Int(a, "target") ?? 200;
                    int step = DebugBus.Int(a, "step") ?? 5, delay = DebugBus.Int(a, "delayMs") ?? 50;
                    int perStep = DebugBus.Int(a, "framesPerStep") ?? 1, holdMs = (DebugBus.Int(a, "holdSec") ?? 0) * 1000;
                    RunRamp(start, target, step, delay, perStep, holdMs);
                    return new { started = true, start, target, step, delayMs = delay, framesPerStep = perStep, holdMs };
                });
            DebugBus.Register("inject.ramp.stop", "cancel a running throttle ramp", this,
                _ => { _rampCts?.Cancel(); return new { stopped = true }; });

            FormClosed += (s, e) =>
            {
                Form1.PacketTap -= OnTap;
                DebugBus.Unregister("inject.ramp");
                DebugBus.Unregister("inject.ramp.stop");
                _rampCts?.Cancel();
                _flush.Stop();
                _replayCts?.Cancel();
                SwdHold.Stop();   // release the probe if an optical hold is still running
                try { _inj?.Dispose(); } catch { }
            };
        }

        // ============================================================ toolbar
        void BuildToolbar()
        {
            var bar = new Panel { Dock = DockStyle.Top, Height = 34, BackColor = Theme.Bg1 };
            var title = Theme.Lbl("◢ MISSION CONTROL", 10, 9, Theme.Accent);
            title.Font = new Font("Consolas", 10F, FontStyle.Bold);
            var sub = Theme.Lbl($"drone {_ip}", 180, 11, Theme.Muted);
            var btnConsole = Theme.Btn("Drone Console (FTP/adb)", 0, 4, 180);
            btnConsole.Anchor = AnchorStyles.Top | AnchorStyles.Right;
            btnConsole.Location = new Point(ClientSize.Width - 188, 4);
            btnConsole.Click += (s, e) => new DroneConsole(_ip).Show(this);
            _tip.SetToolTip(btnConsole, "Open the Drone Console — FTP file browse + adb root shell.");

            // One-click SWD optical-mode hold (single non-halting OpenOCD session; see SwdHold.cs).
            var btnSwd = Theme.Btn("SWD: Hold Optical ▷", 0, 4, 184);
            btnSwd.Anchor = AnchorStyles.Top | AnchorStyles.Right;
            btnSwd.Location = new Point(ClientSize.Width - 380, 4);
            var swdBg = btnSwd.BackColor;
            btnSwd.Click += (s, e) =>
            {
                Action<string> log = m => _monQ.Enqueue((Theme.Accent, $"{DateTime.Now:HH:mm:ss.fff}  SWD  {m}\n"));
                if (SwdHold.Running) { SwdHold.Stop(log); btnSwd.Text = "SWD: Hold Optical ▷"; btnSwd.BackColor = swdBg; }
                else if (SwdHold.Start(log)) { btnSwd.Text = "SWD: HOLDING ■ (release)"; btnSwd.BackColor = Theme.Warn; }
            };
            _tip.SetToolTip(btnSwd, "One-click OpenOCD session that continuously rewrites the optical-mode SRAM flags — holds RC-free/GPS-free control open. Click again to release the probe.");

            var btnWifi = Theme.Btn("WiFi", 0, 4, 70);
            btnWifi.Anchor = AnchorStyles.Top | AnchorStyles.Right;
            btnWifi.Location = new Point(ClientSize.Width - 458, 4);
            btnWifi.Click += (s, e) => new WifiSettingsForm(_ip).Show(this);
            _tip.SetToolTip(btnWifi, "Open the drone's SoftAP control — band switch, multi-station, factory restore.");

            bar.Resize += (s, e) => { btnConsole.Left = bar.Width - 188; btnSwd.Left = bar.Width - 380; btnWifi.Left = bar.Width - 458; };
            bar.Controls.AddRange(new Control[] { title, sub, btnConsole, btnSwd, btnWifi });
            Controls.Add(bar);
        }

        // ============================================================ monitor
        TabPage BuildMonitorTab()
        {
            var page = new TabPage("Monitor") { BackColor = Theme.Bg1 };
            var top = new Panel { Dock = DockStyle.Top, Height = 36, BackColor = Theme.Bg1 };

            _fTx = Chk("TX", 10, true);
            _fRx = Chk("RX", 58, true);
            _fHideStream = Chk("hide stick/ping", 110, false);
            _fHideSession = Chk("hide 23333", 240, false);
            _fPause = Chk("pause", 350, false);
            var btnClear = Theme.Btn("Clear", 430, 6, 70, 24);
            btnClear.Click += (s, e) => { _mon.Clear(); while (_monQ.TryDequeue(out _)) { } };
            _tip.SetToolTip(btnClear, "Clear the monitor pane.");
            _tip.SetToolTip(_fTx, "Show outgoing (TX) frames.");
            _tip.SetToolTip(_fRx, "Show incoming (RX) frames.");
            _tip.SetToolTip(_fHideStream, "Hide the repetitive stick/ping frames to reduce noise.");
            _tip.SetToolTip(_fHideSession, "Hide the 23333 keepalive session frames.");
            _tip.SetToolTip(_fPause, "Pause the live scroll (frames keep queuing, just not drawn).");
            var legend = Theme.Lbl("48/68 ctrl   58 telem   52 session   88 gimbal   tcp json", 520, 10, Theme.Muted);
            legend.Font = Theme.MonoSmall;
            top.Controls.AddRange(new Control[] { _fTx, _fRx, _fHideStream, _fHideSession, _fPause, btnClear, legend });

            page.Controls.Add(_mon);
            page.Controls.Add(top);
            return page;
        }

        CheckBox Chk(string text, int x, bool on) => new()
        { Text = text, Location = new Point(x, 9), AutoSize = true, Checked = on, ForeColor = Theme.Text, BackColor = Theme.Bg1 };

        void OnTap(PacketDir dir, string proto, byte[] data)
        {
            var rec = new PacketRecord { Ms = Environment.TickCount64, Dir = dir, Proto = proto, Data = data };
            if (_capturing) lock (_store) _store.Add(rec);

            if (dir == PacketDir.Rx && proto == "UDP19798" && data.Length > 1 && data[0] == 0x58)
                DecodeTelemetry(data);

            if (_fPause is { Checked: true }) return;
            if (!PassesFilter(dir, proto, data)) return;

            string line = $"{DateTime.Now:HH:mm:ss.fff}  {(dir == PacketDir.Tx ? "TX" : "RX")} {proto,-9} [{data.Length,3}]  {Hex(data, 48)}\n";
            _monQ.Enqueue((FamColor(proto, data), line));
        }

        bool PassesFilter(PacketDir dir, string proto, byte[] d)
        {
            if (dir == PacketDir.Tx && !_fTx.Checked) return false;
            if (dir == PacketDir.Rx && !_fRx.Checked) return false;
            if (_fHideSession.Checked && proto == "UDP23333") return false;
            if (_fHideStream.Checked && d.Length > 0 && (d[0] == 0x48 || d[0] == 0x68)) return false;
            return true;
        }

        static Color FamColor(string proto, byte[] d)
        {
            if (proto.StartsWith("TCP")) return Color.FromArgb(180, 190, 200);
            byte h = d.Length > 0 ? d[0] : (byte)0;
            return h switch
            {
                0x48 or 0x68 => Theme.Accent,
                0x58 => Theme.Good,
                0x52 => Theme.Muted,
                0x88 => Theme.Warn,
                _ => Theme.Text,
            };
        }

        void FlushMonitor()
        {
            if (_monQ.IsEmpty) return;
            if (_mon.TextLength > 200_000) _mon.Clear();
            int budget = 250;   // cap per tick so a flood can't freeze the UI
            var sb = new StringBuilder();
            Color cur = Color.Empty;
            while (budget-- > 0 && _monQ.TryDequeue(out var item))
            {
                if (item.c != cur && sb.Length > 0) { AppendColored(cur, sb.ToString()); sb.Clear(); }
                cur = item.c; sb.Append(item.text);
            }
            if (sb.Length > 0) AppendColored(cur, sb.ToString());
            _mon.SelectionStart = _mon.TextLength;
            _mon.ScrollToCaret();
            if (_monQ.Count > 2000) while (_monQ.TryDequeue(out _)) { }   // drop backlog if we fell behind
        }

        void AppendColored(Color c, string text)
        {
            _mon.SelectionStart = _mon.TextLength;
            _mon.SelectionLength = 0;
            _mon.SelectionColor = c == Color.Empty ? Theme.Text : c;
            _mon.AppendText(text);
        }

        // ============================================================ inject
        TextBox _injHex = null!, _injIp = null!, _injPort = null!, _injReply = null!;
        NumericUpDown _injR = null!, _injP = null!, _injT = null!, _injY = null!, _injCount = null!;
        ComboBox _injCksum = null!;

        TabPage BuildInjectTab()
        {
            var page = new TabPage("Inject") { BackColor = Theme.Bg1 };
            var p = new Panel { Dock = DockStyle.Fill, BackColor = Theme.Bg1, Padding = new Padding(12) };

            p.Controls.Add(Theme.Lbl("Target", 12, 14, Theme.Accent));
            _injIp = Theme.Mono_(false, false); _injIp.SetBounds(70, 11, 130, 23); _injIp.Text = _ip;
            p.Controls.Add(Theme.Lbl("port", 210, 14)); _injPort = Theme.Mono_(false, false); _injPort.SetBounds(244, 11, 60, 23); _injPort.Text = "19798";
            p.Controls.Add(_injIp); p.Controls.Add(_injPort);
            p.Controls.Add(Theme.Lbl("checksum", 320, 14));
            _injCksum = new ComboBox { DropDownStyle = ComboBoxStyle.DropDownList, BackColor = Theme.Bg2, ForeColor = Theme.Text, FlatStyle = FlatStyle.Flat };
            _injCksum.SetBounds(390, 11, 170, 23);
            _injCksum.Items.AddRange(new object[] { "XOR inner[1..n-1)", "Additive sum", "None" });
            _injCksum.SelectedIndex = 0;
            p.Controls.Add(_injCksum);

            p.Controls.Add(Theme.Lbl("Wire bytes (hex) — sent literally; use the builders below to prepare it:", 12, 48, Theme.Muted));
            _injHex = Theme.Mono_(false); _injHex.SetBounds(12, 70, 720, 90);
            _injHex.Anchor = AnchorStyles.Top | AnchorStyles.Left | AnchorStyles.Right;
            _injHex.Text = "48 00 04 11 68 01 0d 80 80 00 80 20 18 00 00 00 00 00 00 00 34";
            p.Controls.Add(_injHex);

            // transforms
            var bXs = Theme.Btn("Append checksum", 12, 168, 130);
            bXs.Click += (s, e) =>
            {
                var b = ParseHex(_injHex.Text);
                _injHex.Text = _injCksum.SelectedIndex switch
                {
                    0 => Hex(WithXor(b)),       // XOR inner[1..n-1)
                    1 => Hex(WithAdditive(b)),  // additive sum (MCU/optical-flow family)
                    _ => Hex(b),                // None
                };
            };
            var bWrap = Theme.Btn("Wrap 48 00 04", 148, 168, 120);
            bWrap.Click += (s, e) => { var b = ParseHex(_injHex.Text); _injHex.Text = Hex(Wrap48(b)); };
            _tip.SetToolTip(bXs, "Recompute and append the checksum byte (per the checksum dropdown) to the current hex.");
            _tip.SetToolTip(bWrap, "Wrap the current inner bytes in the 48 00 04 frame header.");
            p.Controls.AddRange(new Control[] { bXs, bWrap });

            // stick builder
            p.Controls.Add(Theme.Lbl("Stick builder (roll / pitch / throttle / yaw, 0–255 — all self-center at 128; throttle >128 climb, <128 descend):", 12, 206, Theme.Accent));
            _injR = Num(12, 228); _injP = Num(78, 228); _injT = Num(144, 228); _injY = Num(210, 228);
            // all four axes self-center at 128 (altitude/attitude-hold model). throttle 128 = idle/hold, >128 climbs, <128 descends.
            _injR.Value = 128; _injP.Value = 128; _injT.Value = 128; _injY.Value = 128;
            var bStick = Theme.Btn("Build stick → hex", 280, 227, 140);
            bStick.Click += (s, e) =>
            {
                byte[] inner = { 0x68, 0x01, 0x0d, (byte)_injR.Value, (byte)_injP.Value, (byte)_injT.Value, (byte)_injY.Value,
                                 0x20, 0x18, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00 };
                _injHex.Text = Hex(Wrap48(WithXor(inner)));
                _injCksum.SelectedIndex = 0;
            };
            _tip.SetToolTip(bStick, "Pack the four stick values above into a wrapped, checksummed stick frame.");
            p.Controls.AddRange(new Control[] { _injR, _injP, _injT, _injY, bStick });

            // send
            p.Controls.Add(Theme.Lbl("count", 12, 268)); _injCount = Num(58, 265); _injCount.Minimum = 1; _injCount.Maximum = 1000; _injCount.Value = 1;
            var bSend = Theme.AccentBtn("▶ SEND", 130, 264, 110, 28);
            bSend.Click += (s, e) => SendInject();
            _tip.SetToolTip(bSend, "Send the hex bytes above to Target:port, 'count' times, and show any reply.");
            p.Controls.AddRange(new Control[] { bSend });

            p.Controls.Add(Theme.Lbl("Reply (≤500 ms; note: drone telemetry usually returns to the app's :9961, not here):", 12, 304, Theme.Muted));
            _injReply = Theme.Mono_(true); _injReply.SetBounds(12, 326, 720, 90);
            _injReply.Anchor = AnchorStyles.Top | AnchorStyles.Bottom | AnchorStyles.Left | AnchorStyles.Right;
            p.Controls.Add(_injReply);

            page.Controls.Add(p);
            return page;
        }

        NumericUpDown Num(int x, int y) => new()
        { Location = new Point(x, y), Size = new Size(60, 23), Minimum = 0, Maximum = 255, BackColor = Theme.Bg2, ForeColor = Theme.Text, BorderStyle = BorderStyle.FixedSingle, Hexadecimal = false };

        async void SendInject()
        {
            byte[] bytes;
            try { bytes = ParseHex(_injHex.Text); }
            catch (Exception ex) { _injReply.Text = "bad hex: " + ex.Message; return; }
            if (bytes.Length == 0) return;
            if (!int.TryParse(_injPort.Text.Trim(), out int port)) { _injReply.Text = "bad port"; return; }
            string ip = _injIp.Text.Trim();
            int count = (int)_injCount.Value;
            try
            {
                _inj ??= new UdpClient(0);   // ephemeral local port
                for (int i = 0; i < count; i++) await _inj.SendAsync(bytes, bytes.Length, ip, port);
                _monQ.Enqueue((Theme.Warn, $"{DateTime.Now:HH:mm:ss.fff}  TX INJECT    [{bytes.Length,3}]  {Hex(bytes, 48)}  x{count}\n"));

                _inj.Client.ReceiveTimeout = 500;
                try
                {
                    var from = new IPEndPoint(IPAddress.Any, 0);
                    byte[] r = _inj.Receive(ref from);
                    _injReply.Text = $"{from}: {Hex(r)}";
                }
                catch (SocketException) { _injReply.Text = "(no reply)"; }
            }
            catch (Exception ex) { _injReply.Text = "send failed: " + ex.Message; }
        }

        // ============================================================ throttle ramp
        NumericUpDown _rStart = null!, _rTarget = null!, _rStep = null!, _rDelay = null!, _rPerStep = null!, _rHold = null!;
        TextBox _rStatus = null!;
        System.Threading.CancellationTokenSource? _rampCts;

        TabPage BuildRampTab()
        {
            var page = new TabPage("Ramp") { BackColor = Theme.Bg1 };
            var p = new Panel { Dock = DockStyle.Fill, BackColor = Theme.Bg1, Padding = new Padding(12) };

            p.Controls.Add(Theme.Lbl("Throttle ramp — drives the main window's single control loop (one coherent stream: 23333 keepalive + :9961 source).", 12, 10, Theme.Muted));
            p.Controls.Add(Theme.Lbl("Requires Connect + Enable flight commands (arm) + 23333 session ON. step=255 ⇒ jump; step=1 ⇒ full ramp; delayMs = ms between steps. frames/step unused here. Sweeps 128→target→back to 128, then broadcasts 128 (stick center / idle).", 12, 30, Theme.Warn));

            int y = 64;
            p.Controls.Add(Theme.Lbl("start", 12, y));   _rStart = Num(60, y - 3);  _rStart.Value = 128;
            p.Controls.Add(Theme.Lbl("target", 140, y)); _rTarget = Num(190, y - 3); _rTarget.Value = 200;
            p.Controls.Add(Theme.Lbl("step", 270, y));   _rStep = Num(315, y - 3);  _rStep.Minimum = 1; _rStep.Value = 5;

            y = 100;
            p.Controls.Add(Theme.Lbl("step delay ms", 12, y)); _rDelay = Num(110, y - 3); _rDelay.Maximum = 5000; _rDelay.Value = 50;
            p.Controls.Add(Theme.Lbl("frames/step", 190, y)); _rPerStep = Num(280, y - 3); _rPerStep.Minimum = 1; _rPerStep.Maximum = 50; _rPerStep.Value = 1;

            y = 136;
            p.Controls.Add(Theme.Lbl("hold target (s)", 12, y)); _rHold = Num(110, y - 3); _rHold.Maximum = 120; _rHold.Value = 3;

            p.Controls.AddRange(new Control[] { _rStart, _rTarget, _rStep, _rDelay, _rPerStep, _rHold });

            var bRamp = Theme.AccentBtn("▶ RAMP", 12, 176, 110, 28);
            bRamp.Click += (s, e) => StartRamp();
            _tip.SetToolTip(bRamp, "Ramp throttle start→target→back to 128 over the main window's live control loop. Requires Connect + arm + 23333 ON.");
            var bStop = Theme.Btn("■ STOP", 132, 176, 90);
            bStop.Click += (s, e) =>
            {
                try { DebugBus.Dispatch("throttle.ramp.stop"); _rStatus.AppendText("  STOP sent (control loop → floor)\r\n"); }
                catch (Exception ex) { _rStatus.AppendText("  error: " + ex.Message + "\r\n"); }
            };
            _tip.SetToolTip(bStop, "Cancel a running ramp and drop the control loop back to floor/neutral.");
            p.Controls.AddRange(new Control[] { bRamp, bStop });

            _rStatus = Theme.Mono_(true); _rStatus.SetBounds(12, 216, 720, 200);
            _rStatus.Anchor = AnchorStyles.Top | AnchorStyles.Bottom | AnchorStyles.Left | AnchorStyles.Right;
            p.Controls.Add(_rStatus);

            page.Controls.Add(p);
            return page;
        }

        // throttle-only stick frame (roll/pitch/yaw centred at 128), reusing the 68-family XOR + 48-wrapper
        byte[] StickFrame(int thr) =>
            Wrap48(WithXor(new byte[] { 0x68, 0x01, 0x0d, 128, 128, (byte)thr, 128,
                                        0x20, 0x18, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00 }));

        // ▶ RAMP rides Form1's single 50 Hz control loop — one coherent stream (23333 keepalive + :9961
        // source port) — via the throttle.ramp command, instead of firing a parallel inject from an
        // ephemeral socket that fights the main stream. Requires Connect + "Enable flight commands" (arm)
        // + 23333 session ON in the main window. (frames/step has no effect here — the loop is fixed-rate.)
        void StartRamp()
        {
            var args = new Dictionary<string, string>
            {
                ["start"]   = ((int)_rStart.Value).ToString(),
                ["target"]  = ((int)_rTarget.Value).ToString(),
                ["step"]    = ((int)_rStep.Value).ToString(),
                ["delayMs"] = ((int)_rDelay.Value).ToString(),
                ["holdSec"] = ((int)_rHold.Value).ToString(),
                ["settle"]  = "128",   // sweep up→target→back down to 128 (stick center), then broadcast 128
            };
            try
            {
                var r = DebugBus.Dispatch("throttle.ramp", args);
                _rStatus.AppendText($"{DateTime.Now:HH:mm:ss.fff}  RAMP via control loop → {System.Text.Json.JsonSerializer.Serialize(r)}\r\n");
            }
            catch (Exception ex) { _rStatus.AppendText("  error: " + ex.Message + "\r\n"); }
        }

        // shared by the ▶ RAMP button and the DebugBus "inject.ramp" command
        async void RunRamp(int start, int target, int step, int delay, int perStep, int holdMs)
        {
            if (_rampCts != null) { _rStatus.AppendText("already running — STOP first\r\n"); return; }
            start = Math.Clamp(start, 0, 255); target = Math.Clamp(target, 0, 255);
            step = Math.Max(1, step); perStep = Math.Max(1, perStep);
            int dir = target >= start ? 1 : -1;
            var cts = _rampCts = new System.Threading.CancellationTokenSource();
            var ct = cts.Token;
            _inj ??= new UdpClient(0);
            _rStatus.AppendText($"{DateTime.Now:HH:mm:ss.fff}  RAMP {start}->{target} step {step} every {delay}ms x{perStep}, hold {holdMs}ms\r\n");
            _monQ.Enqueue((Theme.Warn, $"{DateTime.Now:HH:mm:ss.fff}  TX RAMP      {start}->{target} step {step} every {delay}ms x{perStep}\n"));
            try
            {
                for (int thr = start; ; thr += dir * step)
                {
                    if (dir > 0 && thr > target) thr = target;
                    if (dir < 0 && thr < target) thr = target;
                    byte[] f = StickFrame(thr);
                    for (int k = 0; k < perStep; k++)
                    {
                        await _inj.SendAsync(f, f.Length, _ip, 19798);
                        if (delay > 0) await Task.Delay(delay, ct);
                    }
                    _rStatus.AppendText($"  thr={thr}\r\n");
                    if (thr == target) break;
                }
                if (holdMs > 0)
                {
                    _rStatus.AppendText($"  holding {target} for {holdMs}ms\r\n");
                    byte[] f = StickFrame(target);
                    long endTick = Environment.TickCount64 + holdMs;
                    while (Environment.TickCount64 < endTick)
                    {
                        await _inj.SendAsync(f, f.Length, _ip, 19798);
                        await Task.Delay(delay > 0 ? delay : 50, ct);
                    }
                }
                _rStatus.AppendText("  DONE\r\n");
            }
            catch (OperationCanceledException) { _rStatus.AppendText("  STOPPED\r\n"); }
            catch (Exception ex) { _rStatus.AppendText("  error: " + ex.Message + "\r\n"); }
            finally { cts.Dispose(); _rampCts = null; }
        }

        // ============================================================ gps / autonomous
        TextBox _gLat = null!, _gLon = null!, _gAlt = null!, _gSpeed = null!, _gRadius = null!, _gCmdId = null!, _gHex = null!, _gReply = null!;
        ComboBox _gMode = null!;

        TabPage BuildGpsTab()
        {
            var page = new TabPage("GPS") { BackColor = Theme.Bg1 };
            var p = new Panel { Dock = DockStyle.Fill, BackColor = Theme.Bg1, Padding = new Padding(12) };

            p.Controls.Add(Theme.Lbl("Autonomous GPS frame builder — coords deg×1e7, radius m×10 (PROTOCOL.md §8 #6).", 12, 10, Theme.Muted));
            p.Controls.Add(Theme.Lbl("⚠ UNVERIFIED native packing — build, then diff against a real phone tap-to-fly/orbit capture.", 12, 30, Theme.Warn));

            p.Controls.Add(Theme.Lbl("mode", 12, 62));
            _gMode = new ComboBox { DropDownStyle = ComboBoxStyle.DropDownList, BackColor = Theme.Bg2, ForeColor = Theme.Text, FlatStyle = FlatStyle.Flat };
            _gMode.SetBounds(60, 59, 160, 23);
            _gMode.Items.AddRange(new object[] { "Waypoint (tap-to-fly)", "Orbit (circle-fly)" });
            _gMode.SelectedIndex = 0;
            p.Controls.Add(_gMode);
            p.Controls.Add(Theme.Lbl("inner cmd id (hex)", 240, 62));
            _gCmdId = Field("0x?", 360, 59, 50); _gCmdId.Text = "20";
            p.Controls.Add(_gCmdId);

            _gLat = Field("lat", 60, 92, 130); _gLat.Text = "0.0000000";
            _gLon = Field("lon", 250, 92, 130); _gLon.Text = "0.0000000";
            p.Controls.Add(Theme.Lbl("lat", 12, 95)); p.Controls.Add(Theme.Lbl("lon", 202, 95));
            p.Controls.AddRange(new Control[] { _gLat, _gLon });

            _gAlt = Field("alt", 60, 122, 70); _gAlt.Text = "10";
            _gSpeed = Field("spd", 200, 122, 70); _gSpeed.Text = "5";
            _gRadius = Field("rad", 350, 122, 70); _gRadius.Text = "10";
            p.Controls.Add(Theme.Lbl("alt m", 12, 125)); p.Controls.Add(Theme.Lbl("speed", 150, 125)); p.Controls.Add(Theme.Lbl("radius m", 300, 125));
            p.Controls.AddRange(new Control[] { _gAlt, _gSpeed, _gRadius });

            var bBuild = Theme.Btn("Build → hex", 12, 156, 110);
            bBuild.Click += (s, e) => _gHex.Text = Hex(BuildGpsFrame());
            _tip.SetToolTip(bBuild, "Pack the mode/coords/alt/speed/radius fields above into a wire-format hex frame.");
            var bSendG = Theme.AccentBtn("▶ SEND", 130, 154, 110, 28);
            bSendG.Click += (s, e) => SendGps();
            _tip.SetToolTip(bSendG, "Send the hex frame (building it first if the box is empty) as a waypoint/orbit command — UNVERIFIED.");
            p.Controls.AddRange(new Control[] { bBuild, bSendG });

            p.Controls.Add(Theme.Lbl("Wire bytes (hex):", 12, 192, Theme.Muted));
            _gHex = Theme.Mono_(false); _gHex.SetBounds(12, 212, 720, 70);
            _gHex.Anchor = AnchorStyles.Top | AnchorStyles.Left | AnchorStyles.Right;
            p.Controls.Add(_gHex);
            _gReply = Theme.Mono_(true); _gReply.SetBounds(12, 290, 720, 70);
            _gReply.Anchor = AnchorStyles.Top | AnchorStyles.Bottom | AnchorStyles.Left | AnchorStyles.Right;
            p.Controls.Add(_gReply);

            page.Controls.Add(p);
            return page;
        }

        TextBox Field(string _, int x, int y, int w)
        {
            var t = Theme.Mono_(false, false);
            t.SetBounds(x, y, w, 23);
            return t;
        }

        byte[] BuildGpsFrame()
        {
            bool orbit = _gMode.SelectedIndex == 1;
            double lat = ParseD(_gLat.Text), lon = ParseD(_gLon.Text);
            int alt = (int)ParseD(_gAlt.Text), speed = (int)ParseD(_gSpeed.Text);
            int radius = (int)(ParseD(_gRadius.Text) * 10);   // m → decimetres
            byte cmdId = (byte)Convert.ToInt32(_gCmdId.Text.Trim().Replace("0x", ""), 16);

            var pl = new List<byte>();
            pl.AddRange(BitConverter.GetBytes((int)(lon * 1e7)));   // int32 LE, deg×1e7 (matches 58 8c)
            pl.AddRange(BitConverter.GetBytes((int)(lat * 1e7)));
            pl.AddRange(BitConverter.GetBytes((short)alt));
            pl.Add((byte)speed);
            if (orbit) pl.AddRange(BitConverter.GetBytes((short)radius));
            pl.Add(0x01);                                            // point/circle number (guess)

            var body = new byte[3 + pl.Count];
            body[0] = 0x68; body[1] = cmdId; body[2] = (byte)pl.Count;
            pl.CopyTo(body, 3);
            return Wrap48(WithXor(body));   // reuse the 68-family XOR + 48-wrapper helpers
        }

        async void SendGps()
        {
            byte[] bytes;
            try { bytes = _gHex.Text.Trim().Length > 0 ? ParseHex(_gHex.Text) : BuildGpsFrame(); }
            catch (Exception ex) { _gReply.Text = "build/parse error: " + ex.Message; return; }
            try
            {
                _inj ??= new UdpClient(0);
                await _inj.SendAsync(bytes, bytes.Length, _ip, 19798);
                _monQ.Enqueue((Theme.Warn, $"{DateTime.Now:HH:mm:ss.fff}  TX GPS       [{bytes.Length,3}]  {Hex(bytes, 48)}\n"));
                _gReply.Text = "sent (UNVERIFIED) — capture in Monitor and compare to a real phone session.";
            }
            catch (Exception ex) { _gReply.Text = "send failed: " + ex.Message; }
        }

        static double ParseD(string s) => double.TryParse(s.Trim(), System.Globalization.NumberStyles.Any, CultureInfo.InvariantCulture, out var d) ? d : 0;

        // ============================================================ replay
        TabPage BuildReplayTab()
        {
            var page = new TabPage("Replay") { BackColor = Theme.Bg1 };
            var p = new Panel { Dock = DockStyle.Fill, BackColor = Theme.Bg1, Padding = new Padding(12) };

            p.Controls.Add(Theme.Lbl("Capture the live stream, save it, and replay it back to the drone.", 12, 12, Theme.Muted));

            var bStart = Theme.Btn("● Start capture", 12, 40, 120);
            var bStop = Theme.Btn("■ Stop", 138, 40, 80);
            _capLbl = Theme.Lbl("0 frames buffered", 230, 45, Theme.Accent);
            bStart.Click += (s, e) => { lock (_store) _store.Clear(); _capturing = true; UpdateCapLbl(); };
            bStop.Click += (s, e) => { _capturing = false; UpdateCapLbl(); };
            _tip.SetToolTip(bStart, "Clear the buffer and start capturing live TX/RX frames.");
            _tip.SetToolTip(bStop, "Stop capturing.");

            var bSave = Theme.Btn("Save buffer…", 12, 76, 120);
            var bLoad = Theme.Btn("Load file…", 138, 76, 100);
            bSave.Click += (s, e) => SaveBuffer();
            bLoad.Click += (s, e) => LoadReplay();
            _tip.SetToolTip(bSave, "Save the captured buffer to a file.");
            _tip.SetToolTip(bLoad, "Load a previously-saved capture file for replay.");
            _replayLbl = Theme.Lbl("no replay loaded", 250, 81, Theme.Muted);

            p.Controls.Add(Theme.Lbl("speed ×", 12, 120)); var rate = Num(70, 117); rate.Minimum = 1; rate.Maximum = 20; rate.Value = 1;
            var txOnly = new CheckBox { Text = "TX frames only", Location = new Point(140, 119), AutoSize = true, Checked = true, ForeColor = Theme.Text, BackColor = Theme.Bg1 };
            var bReplay = Theme.AccentBtn("▶ REPLAY", 280, 115, 110, 28);
            var bStopR = Theme.Btn("Stop", 396, 116, 70, 26);
            bReplay.Click += (s, e) => StartReplay((int)rate.Value, txOnly.Checked);
            bStopR.Click += (s, e) => _replayCts?.Cancel();
            _tip.SetToolTip(bReplay, "Replay the loaded capture back to the drone at the chosen speed multiplier.");
            _tip.SetToolTip(bStopR, "Cancel a running replay.");
            _tip.SetToolTip(rate, "Replay speed multiplier.");
            _tip.SetToolTip(txOnly, "Only replay TX (outgoing) frames, skipping recorded RX.");

            p.Controls.AddRange(new Control[] { bStart, bStop, _capLbl, bSave, bLoad, _replayLbl, rate, txOnly, bReplay, bStopR });
            page.Controls.Add(p);

            var t = new System.Windows.Forms.Timer { Interval = 400 };
            t.Tick += (s, e) => { if (_capturing) UpdateCapLbl(); };
            t.Start();
            page.Disposed += (s, e) => t.Dispose();
            return page;
        }

        void UpdateCapLbl()
        {
            int n; lock (_store) n = _store.Count;
            _capLbl.Text = $"{n} frames buffered" + (_capturing ? "  ● REC" : "");
            _capLbl.ForeColor = _capturing ? Theme.Danger : Theme.Accent;
        }

        void SaveBuffer()
        {
            List<PacketRecord> snap; lock (_store) snap = new List<PacketRecord>(_store);
            if (snap.Count == 0) { _replayLbl.Text = "buffer empty — start a capture first"; return; }
            using var sfd = new SaveFileDialog { Filter = "hex log (*.hexlog)|*.hexlog|all|*.*", FileName = $"capture_{DateTime.Now:yyyyMMdd_HHmmss}.hexlog" };
            if (sfd.ShowDialog(this) != DialogResult.OK) return;
            long t0 = snap[0].Ms;
            var sb = new StringBuilder();
            sb.AppendLine("# HS175D capture  ms dir proto hex");
            foreach (var r in snap)
                sb.AppendLine($"{r.Ms - t0} {(r.Dir == PacketDir.Tx ? "TX" : "RX")} {r.Proto} {Hex(r.Data)}");
            File.WriteAllText(sfd.FileName, sb.ToString());
            _replayLbl.Text = $"saved {snap.Count} frames";
        }

        void LoadReplay()
        {
            using var ofd = new OpenFileDialog { Filter = "hex log (*.hexlog)|*.hexlog|all|*.*" };
            if (ofd.ShowDialog(this) != DialogResult.OK) return;
            var list = new List<PacketRecord>();
            foreach (var raw in File.ReadAllLines(ofd.FileName))
            {
                var ln = raw.Trim();
                if (ln.Length == 0 || ln.StartsWith('#')) continue;
                int s1 = ln.IndexOf(' '); int s2 = ln.IndexOf(' ', s1 + 1); int s3 = ln.IndexOf(' ', s2 + 1);
                if (s1 < 0 || s2 < 0 || s3 < 0) continue;
                try
                {
                    list.Add(new PacketRecord
                    {
                        Ms = long.Parse(ln[..s1]),
                        Dir = ln[(s1 + 1)..s2] == "TX" ? PacketDir.Tx : PacketDir.Rx,
                        Proto = ln[(s2 + 1)..s3],
                        Data = ParseHex(ln[(s3 + 1)..]),
                    });
                }
                catch { }
            }
            _replay = list;
            _replayLbl.Text = $"loaded {list.Count} frames from {Path.GetFileName(ofd.FileName)}";
        }

        void StartReplay(int speed, bool txOnly)
        {
            if (_replay.Count == 0) { _replayLbl.Text = "nothing loaded"; return; }
            _replayCts?.Cancel();
            _replayCts = new CancellationTokenSource();
            var ct = _replayCts.Token;
            var frames = _replay.Where(r => (!txOnly || r.Dir == PacketDir.Tx) && r.Proto != "TCP4646").ToList();
            string ip = _ip;
            _ = Task.Run(async () =>
            {
                using var udp = new UdpClient(0);
                long t0 = frames.Count > 0 ? frames[0].Ms : 0;
                long start = Environment.TickCount64;
                int sent = 0;
                foreach (var r in frames)
                {
                    if (ct.IsCancellationRequested) break;
                    long due = start + (r.Ms - t0) / speed;
                    long wait = due - Environment.TickCount64;
                    if (wait > 0) { try { await Task.Delay((int)wait, ct); } catch { break; } }
                    int port = r.Proto == "UDP23333" ? 23333 : 19798;
                    try { await udp.SendAsync(r.Data, r.Data.Length, ip, port); sent++; } catch { }
                    _monQ.Enqueue((Theme.Warn, $"{DateTime.Now:HH:mm:ss.fff}  TX REPLAY    [{r.Data.Length,3}]  {Hex(r.Data, 48)}\n"));
                }
                SetReplayLbl($"replay done — {sent} frames sent");
            }, ct);
            _replayLbl.Text = $"replaying {frames.Count} frames ×{speed} …";
        }

        void SetReplayLbl(string t) { try { BeginInvoke(() => _replayLbl.Text = t); } catch { } }

        // ============================================================ telemetry
        TabPage BuildTelemetryTab()
        {
            var page = new TabPage("Telemetry") { BackColor = Theme.Bg1 };
            var p = new Panel { Dock = DockStyle.Fill, BackColor = Theme.Bg1, Padding = new Padding(16) };

            int y = 20;
            _tModel = Big("MODEL", ref y, p);
            _tSats = Big("SATELLITES", ref y, p);
            _tFix = Big("GPS FIX", ref y, p);
            _tGps = Big("POSITION", ref y, p);
            // From sibling FlyReceiveInfo — carrier 58xx subtype/offset not yet known for our drone:
            _tBattery = Big("BATTERY", ref y, p, hint: true);
            _tAlt = Big("ALTITUDE", ref y, p, hint: true);
            _tMotors = Big("MOTORS", ref y, p, hint: true);
            _tState = Big("FLIGHT STATE", ref y, p, hint: true);
            _tRaw = Big("LAST 58xx", ref y, p);
            _tFw = _tRaw; // firmware not in 58xx; alias so it's never null
            p.Controls.Add(Theme.Lbl("Live 58xx telemetry (drone → :9961). battery/altitude/motors await offset mapping — use the subtype list →", 18, y + 8, Theme.Muted));

            // 58xx subtype hunter — every distinct subtype seen, with count/len/last bytes, so the
            // battery/altitude/motorRunning carriers (named in sibling FlyReceiveInfo) can be located.
            p.Controls.Add(Theme.Lbl("58xx SUBTYPES SEEN", 470, 18, Theme.Accent));
            _subList = new ListBox
            {
                Location = new Point(470, 40), Size = new Size(420, 360),
                Anchor = AnchorStyles.Top | AnchorStyles.Bottom | AnchorStyles.Left | AnchorStyles.Right,
                BackColor = Theme.Bg2, ForeColor = Theme.Text, BorderStyle = BorderStyle.FixedSingle,
                Font = Theme.MonoSmall, IntegralHeight = false
            };
            p.Controls.Add(_subList);
            page.Controls.Add(p);
            return page;
        }

        Label Big(string caption, ref int y, Panel host, bool hint = false)
        {
            host.Controls.Add(new Label { Text = caption, Location = new Point(18, y), AutoSize = true, ForeColor = Theme.Muted, Font = new Font("Consolas", 8.5F) });
            var v = new Label
            {
                Text = hint ? "— (map)" : "—", Location = new Point(200, y - 6), AutoSize = true,
                ForeColor = hint ? Theme.Muted : Theme.Accent, Font = new Font("Consolas", 15F, FontStyle.Bold)
            };
            host.Controls.Add(v);
            y += 42;
            return v;
        }

        void DecodeTelemetry(byte[] f)
        {
            try
            {
                switch (f[1])
                {
                    case 0x8a when f.Length >= 11:
                        string model = Encoding.ASCII.GetString(f, 3, 8).TrimEnd('\0', ' ');
                        SetLbl(_tModel, model);
                        break;
                    case 0x8b when f.Length > 14:
                        byte q = f[14];
                        SetLbl(_tSats, ((q >> 2) & 0x1f).ToString());
                        SetLbl(_tFix, ((q >> 7) & 1) == 1 ? "LOCK" : "no fix");
                        break;
                    case 0x8c when f.Length >= 11:
                        double lon = BitConverter.ToInt32(f, 3) / 1e7;
                        double lat = BitConverter.ToInt32(f, 7) / 1e7;
                        SetLbl(_tGps, $"{lat.ToString("F6", CultureInfo.InvariantCulture)}, {lon.ToString("F6", CultureInfo.InvariantCulture)}");
                        break;
                }
                SetLbl(_tRaw, "58" + f[1].ToString("x2"));
                TrackSubtype(f);
            }
            catch { }
        }

        // Tally every distinct 58xx subtype (count / length / last bytes) so the battery/altitude/
        // motorRunning carriers (named in sibling FlyReceiveInfo) can be spotted and mapped later.
        void TrackSubtype(byte[] f)
        {
            lock (_subSeen)
            {
                int c = _subSeen.TryGetValue(f[1], out var e) ? e.count : 0;
                _subSeen[f[1]] = (c + 1, f.Length, Hex(f, 24));
            }
            long now = Environment.TickCount64;
            if (now - _lastSubRefresh < 500) return;   // throttle UI refresh
            _lastSubRefresh = now;
            List<string> rows;
            lock (_subSeen)
                rows = _subSeen.OrderBy(k => k.Key)
                    .Select(k => $"58{k.Key:x2}  n={k.Value.count,-5} len={k.Value.len,-3} {k.Value.hex}")
                    .ToList();
            try { BeginInvoke(() => { _subList.BeginUpdate(); _subList.Items.Clear(); _subList.Items.AddRange(rows.ToArray()); _subList.EndUpdate(); }); } catch { }
        }

        void SetLbl(Label l, string v) { try { BeginInvoke(() => l.Text = v); } catch { } }

        // ============================================================ video
        TabPage BuildVideoTab()
        {
            var page = new TabPage("Video") { BackColor = Theme.Bg1 };
            page.Controls.Add(new VideoPanel(_ip));
            return page;
        }

        // ============================================================ esp32
        TabPage BuildEsp32Tab()
        {
            var page = new TabPage("ESP32") { BackColor = Theme.Bg1 };
            page.Controls.Add(new Esp32Panel());
            return page;
        }

        TabPage BuildNrf24Tab()
        {
            var page = new TabPage("RC-Link (nRF24)") { BackColor = Theme.Bg1 };
            page.Controls.Add(new Nrf24Panel());
            return page;
        }

        // ============================================================ helpers
        static string Hex(byte[] b) => Hex(b, int.MaxValue);
        static string Hex(byte[] b, int max)
        {
            int n = Math.Min(b.Length, max);
            var sb = new StringBuilder(n * 3);
            for (int i = 0; i < n; i++) { sb.Append(b[i].ToString("x2")); sb.Append(' '); }
            if (b.Length > max) sb.Append('…');
            return sb.ToString().TrimEnd();
        }

        static byte[] ParseHex(string s)
        {
            var clean = new StringBuilder();
            foreach (char c in s) if (Uri.IsHexDigit(c)) clean.Append(c);
            if (clean.Length % 2 != 0) throw new FormatException("odd number of hex digits");
            var b = new byte[clean.Length / 2];
            for (int i = 0; i < b.Length; i++) b[i] = Convert.ToByte(clean.ToString(i * 2, 2), 16);
            return b;
        }

        // checksum helpers mirror docs/PROTOCOL.md §2/§6
        static byte[] WithAdditive(byte[] inner)
        {
            byte sum = 0;
            for (int i = 1; i < inner.Length; i++) sum += inner[i];
            var outb = new byte[inner.Length + 1];
            Array.Copy(inner, outb, inner.Length);
            outb[^1] = sum;
            return outb;
        }

        static byte[] WithXor(byte[] inner)
        {
            // XS = XOR of inner[1 .. n-1); appended as the last byte (overwrites if already present? we append)
            byte x = 0;
            for (int i = 1; i < inner.Length; i++) x ^= inner[i];
            // The 68-family stores XS as the final byte AFTER the payload. If caller passed the 16-byte
            // body without XS, append it; if they passed a full frame, this still appends a fresh trailer.
            var outb = new byte[inner.Length + 1];
            Array.Copy(inner, outb, inner.Length);
            outb[^1] = x;
            return outb;
        }

        static byte[] Wrap48(byte[] inner)
        {
            var w = new byte[4 + inner.Length];
            w[0] = 0x48; w[1] = 0x00; w[2] = 0x04; w[3] = (byte)inner.Length;
            Array.Copy(inner, 0, w, 4, inner.Length);
            return w;
        }
    }
}
