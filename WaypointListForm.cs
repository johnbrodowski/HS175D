namespace HS175D
{
    /// <summary>Non-modal reorderable list for WaypointList (Waypoint.cs) - view/reorder/remove the
    /// points marked via the bottom-camera ring-alignment trigger, and re-fly to any of them.</summary>
    public partial class WaypointListForm : UserControl
    {
        readonly WaypointList _list;
        readonly Action<Waypoint> _onFlyTo;

        public WaypointListForm(WaypointList list, Action<Waypoint> onFlyTo)
        {
            _list = list;
            _onFlyTo = onFlyTo;
            InitializeComponent();
            Theme.Apply(this);
            RefreshList();
        }

        void refreshTimer_Tick(object? sender, EventArgs e) => RefreshList();

        // Only rebuilds when the content actually differs, so a 250ms poll doesn't drop the current
        // selection or flicker on every tick while nothing changed.
        void RefreshList()
        {
            var pts = _list.Snapshot();
            int selNumber = lst.SelectedItem is Waypoint w ? w.Number : -1;
            bool same = lst.Items.Count == pts.Count &&
                lst.Items.Cast<Waypoint>().Select(p => (p.Number, p.X, p.Y)).SequenceEqual(pts.Select(p => (p.Number, p.X, p.Y)));
            if (same) return;

            lst.BeginUpdate();
            lst.Items.Clear();
            foreach (var p in pts) lst.Items.Add(p);
            lst.EndUpdate();
            int restoreIdx = pts.FindIndex(p => p.Number == selNumber);
            if (restoreIdx >= 0) lst.SelectedIndex = restoreIdx;
        }

        void btnUp_Click(object? sender, EventArgs e) { if (lst.SelectedItem is Waypoint w) { _list.Move(w.Number, -1); RefreshList(); } }
        void btnDown_Click(object? sender, EventArgs e) { if (lst.SelectedItem is Waypoint w) { _list.Move(w.Number, 1); RefreshList(); } }
        void btnRemove_Click(object? sender, EventArgs e) { if (lst.SelectedItem is Waypoint w) { _list.Remove(w.Number); RefreshList(); } }
        void btnFlyTo_Click(object? sender, EventArgs e) { if (lst.SelectedItem is Waypoint w) _onFlyTo(w); }
    }
}
