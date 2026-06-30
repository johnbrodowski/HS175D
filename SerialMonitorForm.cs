using System.IO.Ports;
using System.Text;

namespace HS175D
{
    /// <summary>
    /// Bare-bones passive serial monitor — pick a COM port + baud, connect, and watch the
    /// incoming bytes as Text or Hex. No protocol, no drone assumptions: built for sniffing the
    /// FC's UART TX off a USB-TTL adapter (wire = GND + board-TX → adapter-RX, nothing else).
    /// Reads RAW bytes (not ReadExisting), so binary/framed telemetry renders correctly in Hex.
    /// Receive-only for now — no send box, so it can't accidentally drive a wired line.
    /// </summary>
    public sealed class SerialMonitorForm : Form
    {
        SerialPort? _port;
        readonly ComboBox _cboPort = new() { DropDownStyle = ComboBoxStyle.DropDownList };
        readonly ComboBox _cboBaud = new() { DropDownStyle = ComboBoxStyle.DropDownList };
        readonly Button _btnRefresh = Theme.Btn("⟳", 0, 0, 32);
        readonly Button _btnConnect = Theme.AccentBtn("Connect", 0, 0, 96);
        readonly Button _btnClear   = Theme.Btn("Clear", 0, 0, 64);
        readonly CheckBox _chkHex   = new() { Text = "Hex", AutoSize = true };
        readonly Label _status = Theme.Lbl("Disconnected", 0, 0, Theme.Danger);
        readonly TextBox _rx = Theme.Mono_(readOnly: true);

        readonly List<byte> _raw = new();    // bounded backlog, re-rendered when the view mode flips
        const int RawCap = 65536;
        volatile bool _hex;                  // mirror of _chkHex.Checked, safe to read off-thread
        long _count;                         // total bytes this session

        public SerialMonitorForm()
        {
            Text = "Serial Monitor";
            BackColor = Theme.Bg1;
            ClientSize = new Size(760, 480);
            MinimumSize = new Size(420, 240);
            StartPosition = FormStartPosition.CenterParent;

            var top = new Panel { Dock = DockStyle.Top, Height = 44, BackColor = Theme.Bg1 };
            _cboPort.SetBounds(8, 10, 120, 24); _cboPort.BackColor = Theme.Bg2; _cboPort.ForeColor = Theme.Text; _cboPort.FlatStyle = FlatStyle.Flat;
            _btnRefresh.Location = new Point(132, 9);
            _cboBaud.SetBounds(172, 10, 90, 24); _cboBaud.BackColor = Theme.Bg2; _cboBaud.ForeColor = Theme.Text; _cboBaud.FlatStyle = FlatStyle.Flat;
            _cboBaud.Items.AddRange(new object[] { 4800, 9600, 19200, 38400, 57600, 74880, 115200, 230400, 460800, 921600 });
            _cboBaud.SelectedItem = 115200;
            _btnConnect.Location = new Point(268, 9);
            _chkHex.Location = new Point(372, 14); _chkHex.ForeColor = Theme.Text; _chkHex.BackColor = Color.Transparent;
            _btnClear.Location = new Point(424, 9);
            _status.Location = new Point(498, 14);
            top.Controls.AddRange(new Control[] { _cboPort, _btnRefresh, _cboBaud, _btnConnect, _chkHex, _btnClear, _status });

            _rx.Dock = DockStyle.Fill;
            _rx.WordWrap = true;
            _rx.ScrollBars = ScrollBars.Vertical;

            Controls.Add(_rx);
            Controls.Add(top);

            _btnRefresh.Click += (s, e) => RefreshPorts();
            _btnConnect.Click += (s, e) => Toggle();
            _btnClear.Click   += (s, e) => { lock (_raw) _raw.Clear(); _count = 0; _rx.Clear(); UpdateStatusCount(); };
            _chkHex.CheckedChanged += (s, e) => { _hex = _chkHex.Checked; Rerender(); };

            RefreshPorts();
            FormClosed += (s, e) => ClosePort();
        }

        void RefreshPorts()
        {
            _cboPort.Items.Clear();
            var ports = SerialPort.GetPortNames().OrderBy(p => p).ToArray();
            _cboPort.Items.AddRange(ports);
            if (ports.Length > 0 && _cboPort.SelectedIndex < 0) _cboPort.SelectedIndex = ports.Length - 1;
        }

        void Toggle()
        {
            if (_port is { IsOpen: true }) { ClosePort(); return; }
            if (_cboPort.SelectedItem is not string name) { SetStatus("pick a COM port", Theme.Danger); return; }
            try
            {
                // DTR/RTS off: we only wired GND + RX, so don't toggle handshake lines toward the adapter.
                _port = new SerialPort(name, (int)_cboBaud.SelectedItem!, Parity.None, 8, StopBits.One)
                { DtrEnable = false, RtsEnable = false, ReadTimeout = 500 };
                _port.DataReceived += OnData;
                _port.Open();
                _btnConnect.Text = "Disconnect";
                UpdateStatusCount();
            }
            catch (Exception ex) { SetStatus("open failed: " + ex.Message, Theme.Danger); ClosePort(); }
        }

        void ClosePort()
        {
            try { if (_port != null) { _port.DataReceived -= OnData; if (_port.IsOpen) _port.Close(); _port.Dispose(); } }
            catch { }
            _port = null;
            if (_btnConnect.IsHandleCreated) _btnConnect.Text = "Connect";
            SetStatus("Disconnected", Theme.Danger);
        }

        void OnData(object sender, SerialDataReceivedEventArgs e)
        {
            try
            {
                var p = _port;
                if (p == null) return;
                int n = p.BytesToRead;
                if (n <= 0) return;
                var buf = new byte[n];
                int got = p.Read(buf, 0, n);
                if (got <= 0) return;
                if (got != n) Array.Resize(ref buf, got);

                _count += got;
                lock (_raw)
                {
                    _raw.AddRange(buf);
                    if (_raw.Count > RawCap) _raw.RemoveRange(0, _raw.Count - RawCap);
                }
                AppendUi(Format(buf, _hex));
            }
            catch { }
        }

        static string Format(byte[] b, bool hex)
        {
            var sb = new StringBuilder(b.Length * (hex ? 3 : 1));
            if (hex)
                foreach (var x in b) { sb.Append(x.ToString("x2")); sb.Append(' '); }
            else
                foreach (var x in b)
                    sb.Append(x == 0x0a ? "\r\n" : x == 0x0d ? "" : (x >= 0x20 && x < 0x7f) ? (char)x : '.');
            return sb.ToString();
        }

        void Rerender()
        {
            byte[] snap;
            lock (_raw) snap = _raw.ToArray();
            if (!IsHandleCreated) return;
            try { BeginInvoke(() => { _rx.Clear(); _rx.AppendText(Format(snap, _hex)); }); } catch { }
        }

        void AppendUi(string s)
        {
            if (!IsHandleCreated || s.Length == 0) return;
            try
            {
                BeginInvoke(() =>
                {
                    if (_rx.TextLength > 400000) _rx.Clear();   // keep the box from growing unbounded
                    _rx.AppendText(s);
                    UpdateStatusCount();
                });
            }
            catch { }
        }

        void UpdateStatusCount()
        {
            if (_port is { IsOpen: true })
                SetStatus($"Connected {_port.PortName} @ {_cboBaud.SelectedItem} — {_count:N0} B", Theme.Good);
        }

        void SetStatus(string t, Color c)
        {
            if (!IsHandleCreated) { _status.Text = t; _status.ForeColor = c; return; }
            try { BeginInvoke(() => { _status.Text = t; _status.ForeColor = c; }); } catch { }
        }
    }
}
