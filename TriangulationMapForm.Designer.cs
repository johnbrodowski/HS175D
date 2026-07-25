namespace HS175D
{
    partial class TriangulationMapForm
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
            this.toolbar = new System.Windows.Forms.Panel();
            this.lblStatus = new System.Windows.Forms.Label();
            this.btnClear = new System.Windows.Forms.Button();
            this.btnConnectMode = new System.Windows.Forms.Button();
            this.btnFit = new System.Windows.Forms.Button();
            this.btnExport = new System.Windows.Forms.Button();
            this.canvas = new HS175D.DoubleBufferedPanel();
            this.lstFilter = new System.Windows.Forms.CheckedListBox();
            this.lblFilter = new System.Windows.Forms.Label();
            this.filterPanel = new System.Windows.Forms.Panel();
            this.redrawTimer = new System.Windows.Forms.Timer(this.components);
            this.toolbar.SuspendLayout();
            this.filterPanel.SuspendLayout();
            this.SuspendLayout();
            //
            // toolbar
            //
            this.toolbar.Controls.Add(this.lblStatus);
            this.toolbar.Controls.Add(this.btnClear);
            this.toolbar.Controls.Add(this.btnConnectMode);
            this.toolbar.Controls.Add(this.btnFit);
            this.toolbar.Controls.Add(this.btnExport);
            this.toolbar.Dock = System.Windows.Forms.DockStyle.Top;
            this.toolbar.Location = new System.Drawing.Point(0, 0);
            this.toolbar.Name = "toolbar";
            this.toolbar.Size = new System.Drawing.Size(900, 40);
            this.toolbar.TabIndex = 0;
            //
            // lblStatus
            //
            this.lblStatus.AutoSize = true;
            this.lblStatus.Location = new System.Drawing.Point(500, 12);
            this.lblStatus.Name = "lblStatus";
            this.lblStatus.Size = new System.Drawing.Size(120, 15);
            this.lblStatus.Text = "";
            //
            // btnClear
            //
            this.btnClear.Location = new System.Drawing.Point(150, 7);
            this.btnClear.Name = "btnClear";
            this.btnClear.Size = new System.Drawing.Size(110, 27);
            this.btnClear.TabIndex = 1;
            this.btnClear.Text = "Clear map";
            this.btnClear.Click += new System.EventHandler(this.btnClear_Click);
            //
            // btnConnectMode
            //
            this.btnConnectMode.Location = new System.Drawing.Point(12, 7);
            this.btnConnectMode.Name = "btnConnectMode";
            this.btnConnectMode.Size = new System.Drawing.Size(126, 27);
            this.btnConnectMode.TabIndex = 2;
            this.btnConnectMode.Text = "\U0001F517 Connect: OFF";
            this.btnConnectMode.Click += new System.EventHandler(this.btnConnectMode_Click);
            //
            // btnFit
            //
            this.btnFit.Location = new System.Drawing.Point(270, 7);
            this.btnFit.Name = "btnFit";
            this.btnFit.Size = new System.Drawing.Size(90, 27);
            this.btnFit.TabIndex = 3;
            this.btnFit.Text = "Fit";
            this.btnFit.Click += new System.EventHandler(this.btnFit_Click);
            //
            // btnExport
            //
            this.btnExport.Location = new System.Drawing.Point(370, 7);
            this.btnExport.Name = "btnExport";
            this.btnExport.Size = new System.Drawing.Size(120, 27);
            this.btnExport.TabIndex = 4;
            this.btnExport.Text = "\U0001F4BE Export...";
            this.btnExport.Click += new System.EventHandler(this.btnExport_Click);
            //
            // canvas
            //
            this.canvas.BackColor = System.Drawing.Color.White;
            this.canvas.Dock = System.Windows.Forms.DockStyle.Fill;
            this.canvas.Location = new System.Drawing.Point(0, 40);
            this.canvas.Name = "canvas";
            this.canvas.Size = new System.Drawing.Size(730, 560);
            this.canvas.TabIndex = 1;
            this.canvas.Paint += new System.Windows.Forms.PaintEventHandler(this.canvas_Paint);
            this.canvas.MouseClick += new System.Windows.Forms.MouseEventHandler(this.canvas_MouseClick);
            this.canvas.MouseDown += new System.Windows.Forms.MouseEventHandler(this.canvas_MouseDown);
            this.canvas.MouseMove += new System.Windows.Forms.MouseEventHandler(this.canvas_MouseMove);
            this.canvas.MouseUp += new System.Windows.Forms.MouseEventHandler(this.canvas_MouseUp);
            //
            // filterPanel
            //
            this.filterPanel.Controls.Add(this.lstFilter);
            this.filterPanel.Controls.Add(this.lblFilter);
            this.filterPanel.Dock = System.Windows.Forms.DockStyle.Right;
            this.filterPanel.Location = new System.Drawing.Point(730, 40);
            this.filterPanel.Name = "filterPanel";
            this.filterPanel.Size = new System.Drawing.Size(170, 560);
            this.filterPanel.TabIndex = 2;
            //
            // lblFilter
            //
            this.lblFilter.AutoSize = true;
            this.lblFilter.Dock = System.Windows.Forms.DockStyle.Top;
            this.lblFilter.Padding = new System.Windows.Forms.Padding(6, 6, 0, 4);
            this.lblFilter.Name = "lblFilter";
            this.lblFilter.Text = "Show on map:";
            //
            // lstFilter
            //
            this.lstFilter.CheckOnClick = true;
            this.lstFilter.Dock = System.Windows.Forms.DockStyle.Fill;
            this.lstFilter.DrawMode = System.Windows.Forms.DrawMode.OwnerDrawFixed;
            this.lstFilter.IntegralHeight = false;
            this.lstFilter.ItemHeight = 20;
            this.lstFilter.Location = new System.Drawing.Point(0, 25);
            this.lstFilter.Name = "lstFilter";
            this.lstFilter.Size = new System.Drawing.Size(170, 535);
            this.lstFilter.TabIndex = 0;
            this.lstFilter.DrawItem += new System.Windows.Forms.DrawItemEventHandler(this.lstFilter_DrawItem);
            //
            // redrawTimer
            //
            this.redrawTimer.Enabled = true;
            this.redrawTimer.Interval = 200;
            this.redrawTimer.Tick += new System.EventHandler(this.redrawTimer_Tick);
            //
            // TriangulationMapForm
            //
            this.AutoScaleDimensions = new System.Drawing.SizeF(7F, 15F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.ClientSize = new System.Drawing.Size(900, 600);
            this.Controls.Add(this.canvas);
            this.Controls.Add(this.filterPanel);
            this.Controls.Add(this.toolbar);
            this.MinimumSize = new System.Drawing.Size(500, 400);
            this.Name = "TriangulationMapForm";
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterParent;
            this.Text = "Triangulation Map";
            this.filterPanel.ResumeLayout(false);
            this.filterPanel.PerformLayout();
            this.ResumeLayout(false);
            this.PerformLayout();
        }

        private System.Windows.Forms.Panel toolbar;
        private System.Windows.Forms.Label lblStatus;
        private System.Windows.Forms.Panel filterPanel;
        private System.Windows.Forms.Label lblFilter;
        private System.Windows.Forms.CheckedListBox lstFilter;
        private System.Windows.Forms.Button btnClear;
        private System.Windows.Forms.Button btnConnectMode;
        private System.Windows.Forms.Button btnFit;
        private System.Windows.Forms.Button btnExport;
        private HS175D.DoubleBufferedPanel canvas;
        private System.Windows.Forms.Timer redrawTimer;
    }
}
