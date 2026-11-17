namespace HS175D
{
    partial class AnalysisWorkspaceForm
    {
        private System.ComponentModel.IContainer components = null;

        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null)) components.Dispose();
            base.Dispose(disposing);
        }

        private void InitializeComponent()
        {
            this.components = new System.ComponentModel.Container();
            this.tip = new System.Windows.Forms.ToolTip(this.components);
            this.topBar = new System.Windows.Forms.Panel();
            this.btnTileAll = new System.Windows.Forms.Button();
            this.lblHint = new System.Windows.Forms.Label();
            this.grid = new System.Windows.Forms.TableLayoutPanel();
            this.paneMap = new System.Windows.Forms.Panel();
            this.paneMapHost = new System.Windows.Forms.Panel();
            this.paneMapHeader = new System.Windows.Forms.Panel();
            this.lblMapTitle = new System.Windows.Forms.Label();
            this.btnMaxMap = new System.Windows.Forms.Button();
            this.pane3D = new System.Windows.Forms.Panel();
            this.pane3DHost = new System.Windows.Forms.Panel();
            this.pane3DHeader = new System.Windows.Forms.Panel();
            this.lbl3DTitle = new System.Windows.Forms.Label();
            this.btnMax3D = new System.Windows.Forms.Button();
            this.paneCloud = new System.Windows.Forms.Panel();
            this.paneCloudHost = new System.Windows.Forms.Panel();
            this.paneCloudHeader = new System.Windows.Forms.Panel();
            this.lblCloudTitle = new System.Windows.Forms.Label();
            this.btnMaxCloud = new System.Windows.Forms.Button();
            this.paneWaypoints = new System.Windows.Forms.Panel();
            this.paneWaypointsHost = new System.Windows.Forms.Panel();
            this.paneWaypointsHeader = new System.Windows.Forms.Panel();
            this.lblWaypointsTitle = new System.Windows.Forms.Label();
            this.btnMaxWaypoints = new System.Windows.Forms.Button();
            this.topBar.SuspendLayout();
            this.grid.SuspendLayout();
            this.paneMap.SuspendLayout();
            this.paneMapHeader.SuspendLayout();
            this.pane3D.SuspendLayout();
            this.pane3DHeader.SuspendLayout();
            this.paneCloud.SuspendLayout();
            this.paneCloudHeader.SuspendLayout();
            this.paneWaypoints.SuspendLayout();
            this.paneWaypointsHeader.SuspendLayout();
            this.SuspendLayout();
            //
            // topBar
            //
            this.topBar.Controls.Add(this.lblHint);
            this.topBar.Controls.Add(this.btnTileAll);
            this.topBar.Dock = System.Windows.Forms.DockStyle.Top;
            this.topBar.Location = new System.Drawing.Point(0, 0);
            this.topBar.Name = "topBar";
            this.topBar.Size = new System.Drawing.Size(1100, 36);
            this.topBar.TabIndex = 0;
            //
            // btnTileAll
            //
            this.btnTileAll.Location = new System.Drawing.Point(8, 5);
            this.btnTileAll.Name = "btnTileAll";
            this.btnTileAll.Size = new System.Drawing.Size(90, 26);
            this.btnTileAll.TabIndex = 0;
            this.btnTileAll.Text = "Tile All";
            this.btnTileAll.Click += new System.EventHandler(this.btnTileAll_Click);
            this.tip.SetToolTip(this.btnTileAll, "Go back to all four panes tiled 2x2.");
            //
            // lblHint
            //
            this.lblHint.AutoSize = true;
            this.lblHint.Location = new System.Drawing.Point(108, 11);
            this.lblHint.Name = "lblHint";
            this.lblHint.Size = new System.Drawing.Size(360, 15);
            this.lblHint.Text = "Click a pane\'s ⛶ to maximize it - click again (or Tile All) to go back to all four.";
            //
            // grid
            //
            this.grid.ColumnCount = 2;
            this.grid.ColumnStyles.Add(new System.Windows.Forms.ColumnStyle(System.Windows.Forms.SizeType.Percent, 50F));
            this.grid.ColumnStyles.Add(new System.Windows.Forms.ColumnStyle(System.Windows.Forms.SizeType.Percent, 50F));
            this.grid.Controls.Add(this.paneMap, 0, 0);
            this.grid.Controls.Add(this.pane3D, 1, 0);
            this.grid.Controls.Add(this.paneCloud, 0, 1);
            this.grid.Controls.Add(this.paneWaypoints, 1, 1);
            this.grid.Dock = System.Windows.Forms.DockStyle.Fill;
            this.grid.Location = new System.Drawing.Point(0, 36);
            this.grid.Name = "grid";
            this.grid.RowCount = 2;
            this.grid.RowStyles.Add(new System.Windows.Forms.RowStyle(System.Windows.Forms.SizeType.Percent, 50F));
            this.grid.RowStyles.Add(new System.Windows.Forms.RowStyle(System.Windows.Forms.SizeType.Percent, 50F));
            this.grid.Size = new System.Drawing.Size(1100, 664);
            this.grid.TabIndex = 1;
            //
            // paneMap
            //
            this.paneMap.Controls.Add(this.paneMapHost);
            this.paneMap.Controls.Add(this.paneMapHeader);
            this.paneMap.Dock = System.Windows.Forms.DockStyle.Fill;
            this.paneMap.Location = new System.Drawing.Point(4, 4);
            this.paneMap.Margin = new System.Windows.Forms.Padding(4);
            this.paneMap.Name = "paneMap";
            this.paneMap.Size = new System.Drawing.Size(542, 324);
            this.paneMap.TabIndex = 0;
            //
            // paneMapHost
            //
            this.paneMapHost.Dock = System.Windows.Forms.DockStyle.Fill;
            this.paneMapHost.Location = new System.Drawing.Point(0, 26);
            this.paneMapHost.Name = "paneMapHost";
            this.paneMapHost.Size = new System.Drawing.Size(542, 298);
            this.paneMapHost.TabIndex = 1;
            //
            // paneMapHeader
            //
            this.paneMapHeader.Controls.Add(this.btnMaxMap);
            this.paneMapHeader.Controls.Add(this.lblMapTitle);
            this.paneMapHeader.Dock = System.Windows.Forms.DockStyle.Top;
            this.paneMapHeader.Height = 26;
            this.paneMapHeader.Location = new System.Drawing.Point(0, 0);
            this.paneMapHeader.Name = "paneMapHeader";
            this.paneMapHeader.Size = new System.Drawing.Size(542, 26);
            this.paneMapHeader.TabIndex = 0;
            //
            // lblMapTitle
            //
            this.lblMapTitle.AutoSize = true;
            this.lblMapTitle.Location = new System.Drawing.Point(8, 6);
            this.lblMapTitle.Name = "lblMapTitle";
            this.lblMapTitle.Size = new System.Drawing.Size(80, 15);
            this.lblMapTitle.Text = "🗺 Map";
            //
            // btnMaxMap
            //
            this.btnMaxMap.Anchor = ((System.Windows.Forms.AnchorStyles)((System.Windows.Forms.AnchorStyles.Top | System.Windows.Forms.AnchorStyles.Right)));
            this.btnMaxMap.Location = new System.Drawing.Point(508, 1);
            this.btnMaxMap.Name = "btnMaxMap";
            this.btnMaxMap.Size = new System.Drawing.Size(30, 24);
            this.btnMaxMap.TabIndex = 1;
            this.btnMaxMap.Text = "⛶";
            this.btnMaxMap.Click += new System.EventHandler(this.btnMaxMap_Click);
            this.tip.SetToolTip(this.btnMaxMap, "Maximize the Map pane to fill the window. Click again to go back to tiled.");
            //
            // pane3D
            //
            this.pane3D.Controls.Add(this.pane3DHost);
            this.pane3D.Controls.Add(this.pane3DHeader);
            this.pane3D.Dock = System.Windows.Forms.DockStyle.Fill;
            this.pane3D.Location = new System.Drawing.Point(554, 4);
            this.pane3D.Margin = new System.Windows.Forms.Padding(4);
            this.pane3D.Name = "pane3D";
            this.pane3D.Size = new System.Drawing.Size(542, 324);
            this.pane3D.TabIndex = 1;
            //
            // pane3DHost
            //
            this.pane3DHost.Dock = System.Windows.Forms.DockStyle.Fill;
            this.pane3DHost.Location = new System.Drawing.Point(0, 26);
            this.pane3DHost.Name = "pane3DHost";
            this.pane3DHost.Size = new System.Drawing.Size(542, 298);
            this.pane3DHost.TabIndex = 1;
            //
            // pane3DHeader
            //
            this.pane3DHeader.Controls.Add(this.btnMax3D);
            this.pane3DHeader.Controls.Add(this.lbl3DTitle);
            this.pane3DHeader.Dock = System.Windows.Forms.DockStyle.Top;
            this.pane3DHeader.Height = 26;
            this.pane3DHeader.Location = new System.Drawing.Point(0, 0);
            this.pane3DHeader.Name = "pane3DHeader";
            this.pane3DHeader.Size = new System.Drawing.Size(542, 26);
            this.pane3DHeader.TabIndex = 0;
            //
            // lbl3DTitle
            //
            this.lbl3DTitle.AutoSize = true;
            this.lbl3DTitle.Location = new System.Drawing.Point(8, 6);
            this.lbl3DTitle.Name = "lbl3DTitle";
            this.lbl3DTitle.Size = new System.Drawing.Size(90, 15);
            this.lbl3DTitle.Text = "🧊 3D Survey";
            //
            // btnMax3D
            //
            this.btnMax3D.Anchor = ((System.Windows.Forms.AnchorStyles)((System.Windows.Forms.AnchorStyles.Top | System.Windows.Forms.AnchorStyles.Right)));
            this.btnMax3D.Location = new System.Drawing.Point(508, 1);
            this.btnMax3D.Name = "btnMax3D";
            this.btnMax3D.Size = new System.Drawing.Size(30, 24);
            this.btnMax3D.TabIndex = 1;
            this.btnMax3D.Text = "⛶";
            this.btnMax3D.Click += new System.EventHandler(this.btnMax3D_Click);
            this.tip.SetToolTip(this.btnMax3D, "Maximize the 3D Survey pane to fill the window. Click again to go back to tiled.");
            //
            // paneCloud
            //
            this.paneCloud.Controls.Add(this.paneCloudHost);
            this.paneCloud.Controls.Add(this.paneCloudHeader);
            this.paneCloud.Dock = System.Windows.Forms.DockStyle.Fill;
            this.paneCloud.Location = new System.Drawing.Point(4, 336);
            this.paneCloud.Margin = new System.Windows.Forms.Padding(4);
            this.paneCloud.Name = "paneCloud";
            this.paneCloud.Size = new System.Drawing.Size(542, 324);
            this.paneCloud.TabIndex = 2;
            //
            // paneCloudHost
            //
            this.paneCloudHost.Dock = System.Windows.Forms.DockStyle.Fill;
            this.paneCloudHost.Location = new System.Drawing.Point(0, 26);
            this.paneCloudHost.Name = "paneCloudHost";
            this.paneCloudHost.Size = new System.Drawing.Size(542, 298);
            this.paneCloudHost.TabIndex = 1;
            //
            // paneCloudHeader
            //
            this.paneCloudHeader.Controls.Add(this.btnMaxCloud);
            this.paneCloudHeader.Controls.Add(this.lblCloudTitle);
            this.paneCloudHeader.Dock = System.Windows.Forms.DockStyle.Top;
            this.paneCloudHeader.Height = 26;
            this.paneCloudHeader.Location = new System.Drawing.Point(0, 0);
            this.paneCloudHeader.Name = "paneCloudHeader";
            this.paneCloudHeader.Size = new System.Drawing.Size(542, 26);
            this.paneCloudHeader.TabIndex = 0;
            //
            // lblCloudTitle
            //
            this.lblCloudTitle.AutoSize = true;
            this.lblCloudTitle.Location = new System.Drawing.Point(8, 6);
            this.lblCloudTitle.Name = "lblCloudTitle";
            this.lblCloudTitle.Size = new System.Drawing.Size(120, 15);
            this.lblCloudTitle.Text = "🌐 Point Cloud";
            //
            // btnMaxCloud
            //
            this.btnMaxCloud.Anchor = ((System.Windows.Forms.AnchorStyles)((System.Windows.Forms.AnchorStyles.Top | System.Windows.Forms.AnchorStyles.Right)));
            this.btnMaxCloud.Location = new System.Drawing.Point(508, 1);
            this.btnMaxCloud.Name = "btnMaxCloud";
            this.btnMaxCloud.Size = new System.Drawing.Size(30, 24);
            this.btnMaxCloud.TabIndex = 1;
            this.btnMaxCloud.Text = "⛶";
            this.btnMaxCloud.Click += new System.EventHandler(this.btnMaxCloud_Click);
            this.tip.SetToolTip(this.btnMaxCloud, "Maximize the Point Cloud pane to fill the window. Click again to go back to tiled.");
            //
            // paneWaypoints
            //
            this.paneWaypoints.Controls.Add(this.paneWaypointsHost);
            this.paneWaypoints.Controls.Add(this.paneWaypointsHeader);
            this.paneWaypoints.Dock = System.Windows.Forms.DockStyle.Fill;
            this.paneWaypoints.Location = new System.Drawing.Point(554, 336);
            this.paneWaypoints.Margin = new System.Windows.Forms.Padding(4);
            this.paneWaypoints.Name = "paneWaypoints";
            this.paneWaypoints.Size = new System.Drawing.Size(542, 324);
            this.paneWaypoints.TabIndex = 3;
            //
            // paneWaypointsHost
            //
            this.paneWaypointsHost.AutoScroll = true;
            this.paneWaypointsHost.Dock = System.Windows.Forms.DockStyle.Fill;
            this.paneWaypointsHost.Location = new System.Drawing.Point(0, 26);
            this.paneWaypointsHost.Name = "paneWaypointsHost";
            this.paneWaypointsHost.Size = new System.Drawing.Size(542, 298);
            this.paneWaypointsHost.TabIndex = 1;
            //
            // paneWaypointsHeader
            //
            this.paneWaypointsHeader.Controls.Add(this.btnMaxWaypoints);
            this.paneWaypointsHeader.Controls.Add(this.lblWaypointsTitle);
            this.paneWaypointsHeader.Dock = System.Windows.Forms.DockStyle.Top;
            this.paneWaypointsHeader.Height = 26;
            this.paneWaypointsHeader.Location = new System.Drawing.Point(0, 0);
            this.paneWaypointsHeader.Name = "paneWaypointsHeader";
            this.paneWaypointsHeader.Size = new System.Drawing.Size(542, 26);
            this.paneWaypointsHeader.TabIndex = 0;
            //
            // lblWaypointsTitle
            //
            this.lblWaypointsTitle.AutoSize = true;
            this.lblWaypointsTitle.Location = new System.Drawing.Point(8, 6);
            this.lblWaypointsTitle.Name = "lblWaypointsTitle";
            this.lblWaypointsTitle.Size = new System.Drawing.Size(100, 15);
            this.lblWaypointsTitle.Text = "📌 Waypoints";
            //
            // btnMaxWaypoints
            //
            this.btnMaxWaypoints.Anchor = ((System.Windows.Forms.AnchorStyles)((System.Windows.Forms.AnchorStyles.Top | System.Windows.Forms.AnchorStyles.Right)));
            this.btnMaxWaypoints.Location = new System.Drawing.Point(508, 1);
            this.btnMaxWaypoints.Name = "btnMaxWaypoints";
            this.btnMaxWaypoints.Size = new System.Drawing.Size(30, 24);
            this.btnMaxWaypoints.TabIndex = 1;
            this.btnMaxWaypoints.Text = "⛶";
            this.btnMaxWaypoints.Click += new System.EventHandler(this.btnMaxWaypoints_Click);
            this.tip.SetToolTip(this.btnMaxWaypoints, "Maximize the Waypoints pane to fill the window. Click again to go back to tiled.");
            //
            // AnalysisWorkspaceForm
            //
            this.AutoScaleDimensions = new System.Drawing.SizeF(7F, 15F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.ClientSize = new System.Drawing.Size(1100, 700);
            this.Controls.Add(this.grid);
            this.Controls.Add(this.topBar);
            this.MinimumSize = new System.Drawing.Size(700, 500);
            this.Name = "AnalysisWorkspaceForm";
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterParent;
            this.Text = "Analysis Workspace";
            this.topBar.ResumeLayout(false);
            this.topBar.PerformLayout();
            this.grid.ResumeLayout(false);
            this.paneMap.ResumeLayout(false);
            this.paneMapHeader.ResumeLayout(false);
            this.paneMapHeader.PerformLayout();
            this.pane3D.ResumeLayout(false);
            this.pane3DHeader.ResumeLayout(false);
            this.pane3DHeader.PerformLayout();
            this.paneCloud.ResumeLayout(false);
            this.paneCloudHeader.ResumeLayout(false);
            this.paneCloudHeader.PerformLayout();
            this.paneWaypoints.ResumeLayout(false);
            this.paneWaypointsHeader.ResumeLayout(false);
            this.paneWaypointsHeader.PerformLayout();
            this.ResumeLayout(false);
        }

        private System.Windows.Forms.Panel topBar;
        private System.Windows.Forms.Button btnTileAll;
        private System.Windows.Forms.Label lblHint;
        private System.Windows.Forms.TableLayoutPanel grid;
        private System.Windows.Forms.Panel paneMap;
        private System.Windows.Forms.Panel paneMapHost;
        private System.Windows.Forms.Panel paneMapHeader;
        private System.Windows.Forms.Label lblMapTitle;
        private System.Windows.Forms.Button btnMaxMap;
        private System.Windows.Forms.Panel pane3D;
        private System.Windows.Forms.Panel pane3DHost;
        private System.Windows.Forms.Panel pane3DHeader;
        private System.Windows.Forms.Label lbl3DTitle;
        private System.Windows.Forms.Button btnMax3D;
        private System.Windows.Forms.Panel paneCloud;
        private System.Windows.Forms.Panel paneCloudHost;
        private System.Windows.Forms.Panel paneCloudHeader;
        private System.Windows.Forms.Label lblCloudTitle;
        private System.Windows.Forms.Button btnMaxCloud;
        private System.Windows.Forms.Panel paneWaypoints;
        private System.Windows.Forms.Panel paneWaypointsHost;
        private System.Windows.Forms.Panel paneWaypointsHeader;
        private System.Windows.Forms.Label lblWaypointsTitle;
        private System.Windows.Forms.Button btnMaxWaypoints;
        private System.Windows.Forms.ToolTip tip;
    }
}
