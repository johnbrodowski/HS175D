using System.ComponentModel;

namespace HS175D
{
    /// <summary>
    /// One-click SoftAP control: 2.4/5 GHz band, multi-station (ap_isolate off), factory restore.
    /// All actions run through <see cref="DroneWifi"/> over adb — no file editing. Applying restarts
    /// hostapd and briefly drops WiFi; if the SSID/band changed you may need to rejoin the AP.
    /// </summary>
    public sealed class WifiSettingsForm : Form
    {
        readonly string _ip;
        readonly TextBox _status;
        readonly CheckBox _persist;
        readonly Button[] _actions;

        public WifiSettingsForm(string ip)
        {
            _ip = ip;
            Text = "Drone WiFi — SoftAP control";
            ClientSize = new Size(470, 430);
            BackColor = Theme.Bg1;
            StartPosition = FormStartPosition.CenterParent;
            MinimizeBox = false; MaximizeBox = false;
            FormBorderStyle = FormBorderStyle.FixedDialog;

            Controls.Add(Theme.Lbl($"AP control — drone {ip}", 12, 10, Theme.Accent));

            _status = Theme.Mono_(readOnly: true, multiline: true);
            _status.SetBounds(12, 36, 446, 150);
            _status.ScrollBars = ScrollBars.Vertical;
            Controls.Add(_status);

            var btnRefresh = Theme.Btn("Refresh status", 12, 194, 130);
            btnRefresh.Click += (s, e) => Run("Status", () => DroneWifi.Status(_ip), refreshAfter: false);
            Controls.Add(btnRefresh);

            _persist = new CheckBox
            {
                Text = "Make persistent (survives reboot)",
                ForeColor = Theme.Muted, BackColor = Theme.Bg1, AutoSize = true,
                Location = new Point(156, 198)
            };
            Controls.Add(_persist);

            var b24 = Theme.Btn("2.4 GHz + multi-station", 12, 236, 220, 30);
            b24.Click += (s, e) => Run("Set 2.4 GHz", () => DroneWifi.Set24G(_ip, _persist.Checked));

            var b5 = Theme.Btn("5 GHz (stock)", 240, 236, 218, 30);
            b5.Click += (s, e) => Run("Set 5 GHz", () => DroneWifi.Set5G(_ip, _persist.Checked));

            var bMulti = Theme.Btn("Multi-station only (isolation off)", 12, 274, 446, 30);
            bMulti.Click += (s, e) => Run("Multi-station", () => DroneWifi.EnsureMultiStation(_ip));

            var bFactory = Theme.Btn("⟲ Restore factory AP (stock 5 GHz)", 12, 312, 446, 30);
            bFactory.BackColor = Theme.Warn; bFactory.ForeColor = Color.Black;
            bFactory.Click += (s, e) =>
            {
                if (MessageBox.Show("Restore factory AP (stock 5 GHz, drop the persistent 2.4 override)?",
                        "Confirm", MessageBoxButtons.YesNo, MessageBoxIcon.Warning) == DialogResult.Yes)
                    Run("Restore factory", () => DroneWifi.RestoreFactory(_ip));
            };

            _actions = new[] { btnRefresh, b24, b5, bMulti, bFactory };
            Controls.AddRange(new Control[] { b24, b5, bMulti, bFactory });

            var warn = Theme.Lbl(
                "Applying restarts hostapd → WiFi drops ~5–8 s. If the band/SSID changed,\n" +
                "rejoin the AP, then Refresh. Self-heal reverts to stock 5 GHz if hostapd fails.",
                12, 350, Theme.Muted);
            warn.AutoSize = true;
            Controls.Add(warn);

            Shown += (s, e) => Run("Status", () => DroneWifi.Status(_ip), refreshAfter: false);
        }

        void Log(string s) => _status.AppendText(s.TrimEnd() + "\r\n");

        void Run(string label, Func<string> action, bool refreshAfter = true)
        {
            foreach (var b in _actions) b.Enabled = false;
            Log($"--- {label} @ {DateTime.Now:HH:mm:ss} ---");
            var bg = new BackgroundWorker();
            bg.DoWork += (s, e) => e.Result = action();
            bg.RunWorkerCompleted += (s, e) =>
            {
                Log(e.Error != null ? "(error) " + e.Error.Message : (string)(e.Result ?? ""));
                if (refreshAfter)
                {
                    Log("(waiting ~8 s for hostapd to come back…)");
                    var t = new System.Windows.Forms.Timer { Interval = 8000 };
                    t.Tick += (ts, te) =>
                    {
                        t.Stop(); t.Dispose();
                        var bg2 = new BackgroundWorker();
                        bg2.DoWork += (s2, e2) => e2.Result = DroneWifi.Status(_ip);
                        bg2.RunWorkerCompleted += (s2, e2) =>
                        {
                            Log("--- status ---"); Log((string)(e2.Result ?? ""));
                            foreach (var b in _actions) b.Enabled = true;
                        };
                        bg2.RunWorkerAsync();
                    };
                    t.Start();
                }
                else foreach (var b in _actions) b.Enabled = true;
            };
            bg.RunWorkerAsync();
        }
    }
}
