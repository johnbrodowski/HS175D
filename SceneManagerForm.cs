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
        readonly Action<string>? _onUseAsTarget;

        // Curated actor-name keyword groups, shared by the Category dropdown (client-side substring
        // search - see RefreshScene) and the quick-cull buttons (see Cull), so both use the one list
        // instead of the buttons carrying their own separate regexes. Best-guess actor-name fragments for
        // the AirSimNH neighborhood; if a category/cull reports 0, Refresh with an empty filter to read
        // the real names and search by hand.
        // Best-guess, not verified against a real AirSimNH actor listing - genuinely undocumented
        // upstream, and the game only confirms actual names when Refresh (with an empty filter) is run
        // against a live level. Use "Copy list" below to grab the real names and extend these. Internal
        // (not private) so AirSimPanel's detection-side "animals only"/"unify animal classes" filters
        // reuse the SAME taxonomy instead of carrying their own separate, driftable copy.
        internal static readonly Dictionary<string, string[]> Categories = new(StringComparer.OrdinalIgnoreCase)
        {
            ["Animals"] = new[] { "deer", "dog", "cat", "bird", "horse", "cow", "sheep", "raccoon", "elk", "fox", "rabbit", "goat", "pig", "duck", "chicken", "squirrel" },
            ["Vehicles"] = new[] { "car", "vehicle", "sedan", "truck", "suv", "hatchback", "van", "sport" },
            ["People"] = new[] { "person", "pedestrian", "human", "citizen", "people" },
        };

        public SceneManagerForm(AirSimMultirotorClient client, Func<(float X, float Y, float Z)> getDroneNed,
            Action<string>? onUseAsTarget = null)
        {
            _client = client;
            _getDroneNed = getDroneNed;
            _onUseAsTarget = onUseAsTarget;
            InitializeComponent();
            Theme.Apply(this);
            cboCategory.Items.Add("(all)");
            foreach (var name in Categories.Keys) cboCategory.Items.Add(name);
            cboCategory.SelectedIndex = 0;
        }

        void cboCategory_SelectedIndexChanged(object? sender, EventArgs e) => RefreshScene();

        void Ui(Action a) { if (IsHandleCreated && !IsDisposed) { try { BeginInvoke(a); } catch { } } }
        void SetStatus(string s) => Ui(() => lblStatus.Text = s);

        // --- scene objects ---------------------------------------------------------------------

        void btnRefreshScene_Click(object? sender, EventArgs e) => RefreshScene();

        // Grabs every actor NAME currently shown (Refresh with an empty filter/category first to see
        // everything) so it can be pasted elsewhere - the real list is otherwise only visible on screen,
        // and the Categories/Cull keyword lists above are guesses until checked against it.
        void btnCopyList_Click(object? sender, EventArgs e)
        {
            var names = lstScene.Items.Cast<object>().Select(o => o.ToString() ?? "").Where(s => s.Length > 0).ToList();
            if (names.Count == 0) { SetStatus("nothing listed - Refresh first."); return; }
            try { Clipboard.SetText(string.Join(Environment.NewLine, names)); } catch { }
            SetStatus($"copied {names.Count} actor name(s) to clipboard.");
        }

        // Plain substring search instead of the raw regex simListSceneObjects itself takes: always list
        // EVERYTHING from AirSim, then filter client-side the same way btnRefreshAssets_Click already
        // does for the asset list - so typing "bench" matches "bench", "bench_2", "Brown_Bench",
        // "green_bench3", etc. A selected Category takes priority over the free-text box (matches any of
        // that category's keywords); clear the category ("(all)") to go back to typing your own search.
        void RefreshScene()
        {
            string freeText = txtSceneFilter.Text.Trim();
            string? category = cboCategory.SelectedItem as string;
            if (category == "(all)") category = null;
            string[]? keywords = category != null && Categories.TryGetValue(category, out var kw) ? kw : null;

            string what = keywords != null ? $"category '{category}'" : freeText.Length == 0 ? "all actors" : $"\"{freeText}\"";
            SetStatus($"listing {what} ...");
            Task.Run(() =>
            {
                try
                {
                    var all = _client.SimListSceneObjects(".*");
                    var names = all.Where(n => Matches(n, freeText, keywords)).ToArray();
                    Ui(() =>
                    {
                        lstScene.BeginUpdate();
                        lstScene.Items.Clear();
                        foreach (var n in names.OrderBy(s => s)) lstScene.Items.Add(n);
                        lstScene.EndUpdate();
                        lblStatus.Text = $"{names.Length}/{all.Length} actor(s) match {what}";
                    });
                }
                catch (Exception ex) { SetStatus("list failed: " + ex.Message); }
            });
        }

        static bool Matches(string name, string freeText, string[]? keywords)
        {
            if (keywords != null) return keywords.Any(k => name.Contains(k, StringComparison.OrdinalIgnoreCase));
            return freeText.Length == 0 || name.Contains(freeText, StringComparison.OrdinalIgnoreCase);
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

        // Quick-cull shortcuts, sharing the same keyword groups as the Category dropdown above.
        void btnCullDeer_Click(object? sender, EventArgs e) => Cull(Categories["Animals"], "animals");
        void btnCullVehicles_Click(object? sender, EventArgs e) => Cull(Categories["Vehicles"], "vehicles");
        void btnCullPeople_Click(object? sender, EventArgs e) => Cull(Categories["People"], "people");

        void Cull(string[] keywords, string what)
        {
            SetStatus($"culling {what} ...");
            Task.Run(() =>
            {
                int ok = 0, total = 0;
                try
                {
                    var names = _client.SimListSceneObjects(".*").Where(n => Matches(n, "", keywords)).ToArray();
                    total = names.Length;
                    foreach (var n in names) { try { if (_client.SimDestroyObject(n)) ok++; } catch { } }
                }
                catch (Exception ex) { SetStatus($"cull {what} failed: {ex.Message}"); return; }
                SetStatus(total == 0
                    ? $"no actors matched {what} - Refresh with an empty filter to see the real names."
                    : $"{what}: destroyed {ok}/{total}");
                RefreshScene();
            });
        }

        // Hands the selected actor's name off to whoever asked for it (AirSimPanel, via the orbit
        // wizard) - this form doesn't know or care what happens with it beyond that.
        //
        // SIM-ONLY GROUND TRUTH, not a real-world capability: AirSimPanel resolves the name to a
        // position via SimGetObjectPose, which only exists because AirSim can be asked "where is this
        // actor really." A physical drone has no such oracle - it only ever has the vision pipeline
        // (segmentation + camera geometry + multi-view ray fusion). This button is for validating/tuning
        // the Solidify carve algorithm against a known-correct position in the sim, the same role
        // QueryGroundTruth already plays for the passive cloud - it is deliberately NOT part of the
        // production, vision-only lock path (CaptureFocusedObject / RunSegFrame's self-correcting lock),
        // which is what actually has to work on real hardware.
        void btnUseAsTarget_Click(object? sender, EventArgs e)
        {
            string? name = lstScene.SelectedItems.Cast<object>().Select(o => o.ToString()).FirstOrDefault(s => !string.IsNullOrEmpty(s));
            if (name is null) { SetStatus("select an actor in the list first."); return; }
            if (_onUseAsTarget is null) { SetStatus("no orbit wizard listening - nothing to send the target to."); return; }
            _onUseAsTarget(name);
            SetStatus($"'{name}' sent as orbit target.");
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
