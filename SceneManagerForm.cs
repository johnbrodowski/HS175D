using System.Windows.Forms;
using HS175D.AirSim;

namespace HS175D
{
    /// <summary>Runtime control panel for the AirSim/Unreal environment - the deer/cars/people in a
    /// packaged level are baked-in actors with no settings.json count knob, so the only lever is the
    /// scene RPCs: list the actors, destroy the ones in the way, spawn a controlled set. Everything runs
    /// on a background task (the RPC client serialises one call at a time) so a stalled call - or AirSim
    /// not running - never freezes the panel; results marshal back to the UI. Modeless: keep it open and
    /// fly while you cull.</summary>
    public partial class SceneManagerForm : Form
    {
        readonly AirSimMultirotorClient _client;
        readonly Func<(float X, float Y, float Z)> _getDroneNed;

        public SceneManagerForm(AirSimMultirotorClient client, Func<(float X, float Y, float Z)> getDroneNed)
        {
            _client = client;
            _getDroneNed = getDroneNed;
            InitializeComponent();
            Theme.Apply(this);
            txtSceneFilter.Text = ".*";
        }

        void Ui(Action a) { if (IsHandleCreated && !IsDisposed) { try { BeginInvoke(a); } catch { } } }
        void SetStatus(string s) => Ui(() => lblStatus.Text = s);

        // --- scene objects ---------------------------------------------------------------------

        void btnRefreshScene_Click(object? sender, EventArgs e) => RefreshScene();

        void RefreshScene()
        {
            string filter = txtSceneFilter.Text.Trim();
            if (filter.Length == 0) filter = ".*";
            SetStatus($"listing /{filter}/ ...");
            Task.Run(() =>
            {
                try
                {
                    var names = _client.SimListSceneObjects(filter);
                    Ui(() =>
                    {
                        lstScene.BeginUpdate();
                        lstScene.Items.Clear();
                        foreach (var n in names.OrderBy(s => s)) lstScene.Items.Add(n);
                        lstScene.EndUpdate();
                        lblStatus.Text = $"{names.Length} actor(s) match /{filter}/";
                    });
                }
                catch (Exception ex) { SetStatus("list failed: " + ex.Message); }
            });
        }

        void btnDestroySel_Click(object? sender, EventArgs e)
        {
            var sel = lstScene.SelectedItems.Cast<object>().Select(o => o.ToString() ?? "").Where(s => s.Length > 0).ToList();
            if (sel.Count == 0) { SetStatus("select one or more actors to destroy first."); return; }
            DestroyNames(sel, $"{sel.Count} selected");
        }

        void btnDestroyAll_Click(object? sender, EventArgs e)
        {
            var all = lstScene.Items.Cast<object>().Select(o => o.ToString() ?? "").Where(s => s.Length > 0).ToList();
            if (all.Count == 0) { SetStatus("nothing listed - Refresh first."); return; }
            if (MessageBox.Show(this, $"Destroy all {all.Count} listed actor(s)?", "Confirm",
                    MessageBoxButtons.YesNo, MessageBoxIcon.Warning) != DialogResult.Yes) return;
            DestroyNames(all, $"all {all.Count} listed");
        }

        void DestroyNames(List<string> names, string what)
        {
            SetStatus($"destroying {what} ...");
            Task.Run(() =>
            {
                int ok = 0;
                foreach (var n in names) { try { if (_client.SimDestroyObject(n)) ok++; } catch { } }
                SetStatus($"destroyed {ok}/{names.Count} ({what})");
                RefreshScene();
            });
        }

        // Quick-cull shortcuts. The regexes are best-guess actor-name patterns for the AirSimNH
        // neighborhood; if a cull reports 0, Refresh with ".*" to read the real names and filter by hand.
        void btnCullDeer_Click(object? sender, EventArgs e) => Cull("[Dd]eer.*", "deer");
        void btnCullVehicles_Click(object? sender, EventArgs e) =>
            Cull("[Cc]ar.*|[Vv]ehicle.*|[Ss]edan.*|[Tt]ruck.*|SUV.*|[Hh]atchback.*|[Vv]an.*|[Ss]port.*", "cars");
        void btnCullPeople_Click(object? sender, EventArgs e) =>
            Cull("[Pp]erson.*|[Pp]edestrian.*|[Hh]uman.*|[Cc]itizen.*|[Pp]eople.*", "people");

        void Cull(string regex, string what)
        {
            SetStatus($"culling {what} ...");
            Task.Run(() =>
            {
                int ok = 0, total = 0;
                try
                {
                    var names = _client.SimListSceneObjects(regex);
                    total = names.Length;
                    foreach (var n in names) { try { if (_client.SimDestroyObject(n)) ok++; } catch { } }
                }
                catch (Exception ex) { SetStatus($"cull {what} failed: {ex.Message}"); return; }
                SetStatus(total == 0
                    ? $"no actors matched {what} - Refresh with .* to see the real names."
                    : $"{what}: destroyed {ok}/{total}");
                RefreshScene();
            });
        }

        // --- assets + spawn --------------------------------------------------------------------

        void btnRefreshAssets_Click(object? sender, EventArgs e)
        {
            string filter = txtAssetFilter.Text.Trim();
            SetStatus("listing assets ...");
            Task.Run(() =>
            {
                try
                {
                    var all = _client.SimListAssets();
                    var shown = filter.Length == 0
                        ? all
                        : all.Where(a => a.Contains(filter, StringComparison.OrdinalIgnoreCase)).ToArray();
                    Ui(() =>
                    {
                        lstAssets.BeginUpdate();
                        lstAssets.Items.Clear();
                        foreach (var a in shown.OrderBy(s => s)) lstAssets.Items.Add(a);
                        lstAssets.EndUpdate();
                        lblStatus.Text = all.Length == 0
                            ? "simListAssets returned nothing (older AirSim) - spawn by a known asset name still works."
                            : $"{shown.Length}/{all.Length} asset(s)";
                    });
                }
                catch (Exception ex) { SetStatus("asset list failed: " + ex.Message); }
            });
        }

        void btnSpawn_Click(object? sender, EventArgs e)
        {
            string asset = (lstAssets.SelectedItem?.ToString() ?? txtAssetFilter.Text).Trim();
            if (asset.Length == 0) { SetStatus("pick an asset in the list or type its name in the filter box."); return; }
            string baseName = txtSpawnName.Text.Trim();
            if (baseName.Length == 0) baseName = asset;
            int count = (int)numCount.Value;
            bool blueprint = chkBlueprint.Checked;
            float scale = float.TryParse(txtScale.Text.Trim(), out var sc) && sc > 0 ? sc : 1f;

            float x, y, z;
            if (chkNearDrone.Checked) { var d = _getDroneNed(); x = d.X; y = d.Y; z = 0f; }
            else
            {
                float.TryParse(txtX.Text.Trim(), out x);
                float.TryParse(txtY.Text.Trim(), out y);
                float.TryParse(txtZ.Text.Trim(), out z);
            }

            string stamp = DateTime.Now.ToString("HHmmss");
            SetStatus($"spawning {count}x {asset} ...");
            Task.Run(() =>
            {
                int ok = 0; string last = "";
                for (int i = 0; i < count; i++)
                {
                    // fan multiples out on a small grid so they don't all stack on one point
                    float ox = x + (i % 5) * 2f, oy = y + (i / 5) * 2f;
                    try
                    {
                        var nm = _client.SimSpawnObject($"{baseName}_{stamp}_{i}", asset, ox, oy, z, scale, false, blueprint);
                        if (nm.Length > 0) { ok++; last = nm; }
                    }
                    catch { }
                }
                SetStatus(ok > 0
                    ? $"spawned {ok}/{count} (last: {last})"
                    : $"spawned 0 - '{asset}' not found in the build, or wrong blueprint flag.");
                RefreshScene();
            });
        }
    }
}
