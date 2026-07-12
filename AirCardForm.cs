using System.Text.RegularExpressions;

namespace HS175D
{
    public partial class AirCardForm : Form
    {
        private WebApi? _web;

        public AirCardForm()
        {
            InitializeComponent();
            Theme.Apply(this);
            Load += (_, _) => Log("OPENLOCK keygen self-test: " + (OpenLockKeygen.SelfTest() ? "PASS" : "FAIL"));
        }

        private string Ip => txtIp.Text.Trim();

        private void Log(string msg)
        {
            void Append()
            {
                txtLog.AppendText($"[{DateTime.Now:HH:mm:ss}] {msg}{Environment.NewLine}");
            }
            if (txtLog.InvokeRequired) txtLog.BeginInvoke(Append);
            else Append();
        }

        private bool RequireWeb()
        {
            if (_web != null) return true;
            Log("Not connected — click Connect first.");
            return false;
        }

        // ── Connection ───────────────────────────────────────────────
        private async void btnConnect_Click(object sender, EventArgs e)
        {
            btnConnect.Enabled = false;
            try
            {
                _web = new WebApi(Ip);
                string r = await _web.LoginAsync(txtPwd.Text);
                Log(r);
                bool admin = _web.Role.Equals("Admin", StringComparison.OrdinalIgnoreCase);
                lblConn.Text = admin ? $"Connected ({_web.Role})" : $"Login failed (role={_web.Role})";
                lblConn.ForeColor = admin ? Color.Green : Color.Firebrick;
                if (admin) await RefreshStatusAsync();
            }
            catch (Exception ex)
            {
                lblConn.Text = "Connection error";
                lblConn.ForeColor = Color.Firebrick;
                Log("Connect error: " + ex.Message);
            }
            finally { btnConnect.Enabled = true; }
        }

        // ── Status ───────────────────────────────────────────────────
        private async void btnRefresh_Click(object sender, EventArgs e) => await RefreshStatusAsync();

        private async Task RefreshStatusAsync()
        {
            if (!RequireWeb()) return;
            try
            {
                string json = await _web!.GetModelJsonAsync();
                txtStatus.Text = WebApi.Summarize(json)
                    + Environment.NewLine + "── raw model.json ──" + Environment.NewLine + json;
                Log("Status refreshed.");
            }
            catch (Exception ex) { Log("Refresh error: " + ex.Message); }
        }

        // ── Settings: hidden menu ────────────────────────────────────
        private async void btnApplyHidden_Click(object sender, EventArgs e)
        {
            if (!RequireWeb()) return;
            try { Log(await _web!.SetAsync("custom.hiddenMenuEnabled", chkHiddenMenu.Checked ? "1" : "0")); }
            catch (Exception ex) { Log("Apply error: " + ex.Message); }
        }

        // ── Settings: Wi-Fi ──────────────────────────────────────────
        private async void btnApplyWifi_Click(object sender, EventArgs e)
        {
            if (!RequireWeb()) return;
            var fields = new Dictionary<string, string>();
            if (txtWifiSsid.Text.Length > 0) fields["wifi.SSID"] = txtWifiSsid.Text;
            if (txtWifiPass.Text.Length > 0) fields["wifi.passPhrase"] = txtWifiPass.Text;
            if (fields.Count == 0) { Log("Nothing to apply (SSID/passphrase empty)."); return; }
            try { Log(await _web!.SetManyAsync(fields)); }
            catch (Exception ex) { Log("Apply Wi-Fi error: " + ex.Message); }
        }

        // ── Settings: Offload / station mode ─────────────────────────
        private async void btnOffloadConnect_Click(object sender, EventArgs e)
        {
            string ssid = txtOffloadSsid.Text.Trim();
            string pass = txtOffloadPass.Text;
            bool enable = chkOffloadEnabled.Checked;
            Log($"Offload connect: enable={enable} ssid='{ssid}' (via dx, root telnet)");
            await Task.Run(() =>
            {
                try
                {
                    var sh = new RootShell(Ip);
                    Log("  " + sh.DxSet("Wlan.Offload.Enabled", enable ? "1" : "0"));
                    if (ssid.Length > 0)
                        Log("  " + sh.DxSet("Wlan.Offload.ConnectionSsid", $"\"{ssid}\""));
                    // NOTE: credential/passphrase provisioning uses the Offload CredentialList
                    // record API; exact NV path still being mapped. Use the dx Console to
                    // experiment with Wlan.Offload.CredentialList if a plain set is rejected.
                    string st = sh.DxGet("Wlan.Offload");
                    Log("  offload status re-read below (see dx output).");
                    UpdateOffloadLabels(st);
                }
                catch (Exception ex) { Log("  Offload error: " + ex.Message); }
            });
        }

        // ── One-click bridge: PC → AirCard → drone (proven multidrone.sh slot-1 path) ──
        private async void btnBridge_Click(object sender, EventArgs e)
        {
            string ssid = txtOffloadSsid.Text.Trim();
            if (ssid.Length == 0) { ssid = "HolyStoneFPV_2.4G_50043d"; Log($"No SSID entered — using default '{ssid}'."); }
            string ip = Ip;
            btnBridge.Enabled = false;
            Log("──────── One-click bridge starting ────────");
            bool ok = await Task.Run(() => DroneBridge.Run(ip, ssid, Log));
            Log(ok ? "──────── Bridge complete ✅ ────────" : "──────── Bridge stopped ⛔ (see the stage above) ────────");
            btnBridge.Enabled = true;
        }

        private async void btnOffloadRefresh_Click(object sender, EventArgs e)
        {
            await Task.Run(() =>
            {
                try
                {
                    var sh = new RootShell(Ip);
                    string st = sh.DxGet("Wlan.Offload");
                    UpdateOffloadLabels(st);
                    Log("Offload status refreshed.");
                }
                catch (Exception ex) { Log("Offload refresh error: " + ex.Message); }
            });
        }

        private void UpdateOffloadLabels(string dxText)
        {
            string status = Field(dxText, "Status");
            string ip = Field(dxText, "StationIPv4");
            void Set()
            {
                if (status.Length > 0) lblOffloadStatus.Text = status;
                if (ip.Length > 0) lblStationIp.Text = ip;
            }
            if (lblOffloadStatus.InvokeRequired) lblOffloadStatus.BeginInvoke(Set); else Set();
        }

        // parse "[Field] - value" lines from dx output
        private static string Field(string dxText, string name)
        {
            var m = Regex.Match(dxText, @"\[" + Regex.Escape(name) + @"\]\s*-\s*(.*)");
            return m.Success ? m.Groups[1].Value.Trim() : "";
        }

        // ── dx Console ───────────────────────────────────────────────
        private async void btnDxGet_Click(object sender, EventArgs e)
        {
            string key = txtDxKey.Text.Trim();
            await Task.Run(() =>
            {
                try { AppendDx(new RootShell(Ip).DxGet(key), $"dx {key}"); }
                catch (Exception ex) { Log("dx get error: " + ex.Message); }
            });
        }

        private async void btnDxSet_Click(object sender, EventArgs e)
        {
            string key = txtDxKey.Text.Trim();
            string val = txtDxVal.Text.Trim();
            await Task.Run(() =>
            {
                try { AppendDx(new RootShell(Ip).DxSet(key, val), $"dx -c {key} {val}"); }
                catch (Exception ex) { Log("dx set error: " + ex.Message); }
            });
        }

        private void AppendDx(string output, string cmd)
        {
            void Append() => txtDxOut.AppendText($"$ {cmd}{Environment.NewLine}{output}{Environment.NewLine}{Environment.NewLine}");
            if (txtDxOut.InvokeRequired) txtDxOut.BeginInvoke(Append); else Append();
        }

        // ── AT Console ───────────────────────────────────────────────
        private async void btnAtSend_Click(object sender, EventArgs e)
        {
            string cmd = txtAtCmd.Text.Trim();
            await Task.Run(() =>
            {
                try { AppendAt(new AtPort(Ip).Send(cmd), cmd); }
                catch (Exception ex) { Log("AT error: " + ex.Message); }
            });
        }

        private async void btnUnlock_Click(object sender, EventArgs e)
        {
            await Task.Run(() =>
            {
                try { AppendAt(new AtPort(Ip).Unlock(), "AT!OPENLOCK (keygen)"); }
                catch (Exception ex) { Log("Unlock error: " + ex.Message); }
            });
        }

        private void AppendAt(string output, string cmd)
        {
            void Append() => txtAtOut.AppendText($"$ {cmd}{Environment.NewLine}{output}{Environment.NewLine}{Environment.NewLine}");
            if (txtAtOut.InvokeRequired) txtAtOut.BeginInvoke(Append); else Append();
        }
    }
}
