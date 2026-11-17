namespace HS175D
{
    /// <summary>
    /// Single window hosting the four analysis views (Map, 3D Survey, Point Cloud, Waypoints) that
    /// used to be four separate floating Forms - each one still works exactly the same (same classes,
    /// same data), just embedded as a UserControl in one of this window's four panes instead of popping
    /// its own top-level window. Tiled 2x2 by default; any pane's ⛶ button (or AirSimPanel's own
    /// per-view toolbar buttons, via <see cref="SetMaximized"/>) expands that one pane to fill the
    /// window and collapses the other three to nothing, without reparenting anything - just zeroing
    /// out the TableLayoutPanel's other row/column so the maximized cell gets 100% of both.
    /// </summary>
    public partial class AnalysisWorkspaceForm : Form
    {
        int _maximized = -1;   // -1 = tiled 2x2; 0=Map, 1=3D, 2=Cloud, 3=Waypoints

        public AnalysisWorkspaceForm(TriangulationStore triangulation, PointCloudModel pointCloud,
            DenseSceneCloud sceneCloud, LineCloud3D lineCloud, WaypointList waypoints, Action<Waypoint> onFlyTo,
            AirSimReconstructionSession? reconstructionSession = null, DenseSceneCloud? groundCastCloud = null,
            DenseSceneCloud? sfmCloud = null)
        {
            InitializeComponent();

            var map = new TriangulationMapForm(triangulation) { Dock = DockStyle.Fill };
            var survey3D = new Survey3DForm(triangulation) { Dock = DockStyle.Fill };
            var cloud = new DenseSceneCloudForm(sceneCloud, pointCloud, lineCloud, reconstructionSession, groundCastCloud, sfmCloud) { Dock = DockStyle.Fill };
            var wpts = new WaypointListForm(waypoints, onFlyTo) { Dock = DockStyle.Fill };

            paneMapHost.Controls.Add(map);
            pane3DHost.Controls.Add(survey3D);
            paneCloudHost.Controls.Add(cloud);
            paneWaypointsHost.Controls.Add(wpts);

            Theme.Apply(this);   // one pass, now that the embedded views are already in the tree
            foreach (var header in new[] { paneMapHeader, pane3DHeader, paneCloudHeader, paneWaypointsHeader })
                header.BackColor = Theme.Bg2;
        }

        /// <summary>Jump straight to one pane maximized - what AirSimPanel's Map/3D View/Cloud
        /// View/Waypoints buttons call, so clicking any of them still feels like "open that view",
        /// just inside the shared window instead of a new one. paneIndex -1 tiles all four.</summary>
        public void SetMaximized(int paneIndex)
        {
            _maximized = paneIndex;
            // Column 0 = Map/Cloud, column 1 = 3D/Waypoints; row 0 = Map/3D, row 1 = Cloud/Waypoints.
            bool fullCol0 = paneIndex is -1 or 0 or 2, fullCol1 = paneIndex is -1 or 1 or 3;
            bool fullRow0 = paneIndex is -1 or 0 or 1, fullRow1 = paneIndex is -1 or 2 or 3;
            grid.ColumnStyles[0].Width = paneIndex == -1 ? 50f : fullCol0 ? 100f : 0f;
            grid.ColumnStyles[1].Width = paneIndex == -1 ? 50f : fullCol1 ? 100f : 0f;
            grid.RowStyles[0].Height = paneIndex == -1 ? 50f : fullRow0 ? 100f : 0f;
            grid.RowStyles[1].Height = paneIndex == -1 ? 50f : fullRow1 ? 100f : 0f;
            // Style changes alone don't reliably repaint every pane's newly-exposed/vacated screen
            // area (a plain PerformLayout doesn't force GDI to redraw), which is what left stale
            // pixels/ghosted text from the previous tile arrangement behind after switching panes.
            grid.PerformLayout();
            grid.Invalidate(true);
        }

        void btnTileAll_Click(object? sender, EventArgs e) => SetMaximized(-1);
        void btnMaxMap_Click(object? sender, EventArgs e) => SetMaximized(_maximized == 0 ? -1 : 0);
        void btnMax3D_Click(object? sender, EventArgs e) => SetMaximized(_maximized == 1 ? -1 : 1);
        void btnMaxCloud_Click(object? sender, EventArgs e) => SetMaximized(_maximized == 2 ? -1 : 2);
        void btnMaxWaypoints_Click(object? sender, EventArgs e) => SetMaximized(_maximized == 3 ? -1 : 3);
    }
}
