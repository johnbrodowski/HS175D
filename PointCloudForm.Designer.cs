namespace HS175D
{
    partial class PointCloudForm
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
            this.btnFit = new System.Windows.Forms.Button();
            this.lblColor = new System.Windows.Forms.Label();
            this.cmbColorMode = new System.Windows.Forms.ComboBox();
            this.lblConf = new System.Windows.Forms.Label();
            this.trkConfidence = new System.Windows.Forms.TrackBar();
            this.lblStatus = new System.Windows.Forms.Label();
            this.lblDetail = new System.Windows.Forms.Label();
            this.trkDetail = new System.Windows.Forms.TrackBar();
            this.btnViewTop = new System.Windows.Forms.Button();
            this.btnViewFront = new System.Windows.Forms.Button();
            this.btnViewSide = new System.Windows.Forms.Button();
            this.side = new System.Windows.Forms.Panel();
            this.lblClasses = new System.Windows.Forms.Label();
            this.clbClasses = new System.Windows.Forms.CheckedListBox();
            this.chkLift = new System.Windows.Forms.CheckBox();
            this.chkContactOnly = new System.Windows.Forms.CheckBox();
            this.btnPrune = new System.Windows.Forms.Button();
            this.btnExport = new System.Windows.Forms.Button();
            this.btnClear = new System.Windows.Forms.Button();
            this.canvas = new HS175D.DoubleBufferedPanel();
            this.redrawTimer = new System.Windows.Forms.Timer(this.components);
            this.toolbar.SuspendLayout();
            this.side.SuspendLayout();
            ((System.ComponentModel.ISupportInitialize)(this.trkConfidence)).BeginInit();
            ((System.ComponentModel.ISupportInitialize)(this.trkDetail)).BeginInit();
            this.SuspendLayout();
            //
            // toolbar
            //
            this.toolbar.Controls.Add(this.btnFit);
            this.toolbar.Controls.Add(this.lblColor);
            this.toolbar.Controls.Add(this.cmbColorMode);
            this.toolbar.Controls.Add(this.lblConf);
            this.toolbar.Controls.Add(this.trkConfidence);
            this.toolbar.Controls.Add(this.lblStatus);
            this.toolbar.Controls.Add(this.lblDetail);
            this.toolbar.Controls.Add(this.trkDetail);
            this.toolbar.Controls.Add(this.btnViewTop);
            this.toolbar.Controls.Add(this.btnViewFront);
            this.toolbar.Controls.Add(this.btnViewSide);
            this.toolbar.Dock = System.Windows.Forms.DockStyle.Top;
            this.toolbar.Location = new System.Drawing.Point(0, 0);
            this.toolbar.Name = "toolbar";
            this.toolbar.Size = new System.Drawing.Size(860, 80);
            this.toolbar.TabIndex = 0;
            //
            // btnFit
            //
            this.btnFit.Location = new System.Drawing.Point(12, 9);
            this.btnFit.Name = "btnFit";
            this.btnFit.Size = new System.Drawing.Size(70, 27);
            this.btnFit.TabIndex = 0;
            this.btnFit.Text = "Fit";
            this.btnFit.Click += new System.EventHandler(this.btnFit_Click);
            //
            // lblColor
            //
            this.lblColor.AutoSize = true;
            this.lblColor.Location = new System.Drawing.Point(96, 15);
            this.lblColor.Name = "lblColor";
            this.lblColor.Size = new System.Drawing.Size(40, 15);
            this.lblColor.Text = "Color:";
            //
            // cmbColorMode
            //
            this.cmbColorMode.DropDownStyle = System.Windows.Forms.ComboBoxStyle.DropDownList;
            this.cmbColorMode.Location = new System.Drawing.Point(140, 11);
            this.cmbColorMode.Name = "cmbColorMode";
            this.cmbColorMode.Size = new System.Drawing.Size(130, 23);
            this.cmbColorMode.TabIndex = 1;
            //
            // lblConf
            //
            this.lblConf.AutoSize = true;
            this.lblConf.Location = new System.Drawing.Point(288, 15);
            this.lblConf.Name = "lblConf";
            this.lblConf.Size = new System.Drawing.Size(60, 15);
            this.lblConf.Text = "Min conf:";
            //
            // trkConfidence
            //
            this.trkConfidence.Location = new System.Drawing.Point(352, 6);
            this.trkConfidence.Maximum = 100;
            this.trkConfidence.Name = "trkConfidence";
            this.trkConfidence.Size = new System.Drawing.Size(150, 30);
            this.trkConfidence.TabIndex = 2;
            this.trkConfidence.TickFrequency = 10;
            this.trkConfidence.Scroll += new System.EventHandler(this.trkConfidence_Scroll);
            //
            // lblStatus
            //
            this.lblStatus.AutoSize = true;
            this.lblStatus.Location = new System.Drawing.Point(516, 15);
            this.lblStatus.Name = "lblStatus";
            this.lblStatus.Size = new System.Drawing.Size(300, 15);
            this.lblStatus.Text = "Left-drag = rotate, right-drag = pan, scroll = zoom";
            //
            // lblDetail
            //
            this.lblDetail.AutoSize = true;
            this.lblDetail.Location = new System.Drawing.Point(12, 51);
            this.lblDetail.Name = "lblDetail";
            this.lblDetail.Size = new System.Drawing.Size(46, 15);
            this.lblDetail.Text = "Detail:";
            //
            // trkDetail
            //
            this.trkDetail.Location = new System.Drawing.Point(70, 46);
            this.trkDetail.Minimum = 1;
            this.trkDetail.Maximum = 20;
            this.trkDetail.Value = 10;
            this.trkDetail.Name = "trkDetail";
            this.trkDetail.Size = new System.Drawing.Size(150, 30);
            this.trkDetail.TabIndex = 6;
            this.trkDetail.TickFrequency = 5;
            this.trkDetail.Scroll += new System.EventHandler(this.trkDetail_Scroll);
            //
            // btnViewTop
            //
            this.btnViewTop.Location = new System.Drawing.Point(240, 48);
            this.btnViewTop.Name = "btnViewTop";
            this.btnViewTop.Size = new System.Drawing.Size(60, 27);
            this.btnViewTop.TabIndex = 7;
            this.btnViewTop.Text = "Top";
            this.btnViewTop.Click += new System.EventHandler(this.btnViewTop_Click);
            //
            // btnViewFront
            //
            this.btnViewFront.Location = new System.Drawing.Point(306, 48);
            this.btnViewFront.Name = "btnViewFront";
            this.btnViewFront.Size = new System.Drawing.Size(60, 27);
            this.btnViewFront.TabIndex = 8;
            this.btnViewFront.Text = "Front";
            this.btnViewFront.Click += new System.EventHandler(this.btnViewFront_Click);
            //
            // btnViewSide
            //
            this.btnViewSide.Location = new System.Drawing.Point(372, 48);
            this.btnViewSide.Name = "btnViewSide";
            this.btnViewSide.Size = new System.Drawing.Size(60, 27);
            this.btnViewSide.TabIndex = 9;
            this.btnViewSide.Text = "Side";
            this.btnViewSide.Click += new System.EventHandler(this.btnViewSide_Click);
            //
            // side
            //
            this.side.Controls.Add(this.lblClasses);
            this.side.Controls.Add(this.clbClasses);
            this.side.Controls.Add(this.chkLift);
            this.side.Controls.Add(this.chkContactOnly);
            this.side.Controls.Add(this.btnPrune);
            this.side.Controls.Add(this.btnExport);
            this.side.Controls.Add(this.btnClear);
            this.side.Dock = System.Windows.Forms.DockStyle.Right;
            this.side.Location = new System.Drawing.Point(700, 80);
            this.side.Name = "side";
            this.side.Size = new System.Drawing.Size(160, 496);
            this.side.TabIndex = 1;
            //
            // lblClasses
            //
            this.lblClasses.AutoSize = true;
            this.lblClasses.Location = new System.Drawing.Point(10, 10);
            this.lblClasses.Name = "lblClasses";
            this.lblClasses.Size = new System.Drawing.Size(90, 15);
            this.lblClasses.Text = "Classes (filter)";
            //
            // clbClasses
            //
            this.clbClasses.Anchor = ((System.Windows.Forms.AnchorStyles)((((System.Windows.Forms.AnchorStyles.Top | System.Windows.Forms.AnchorStyles.Bottom)
                | System.Windows.Forms.AnchorStyles.Left) | System.Windows.Forms.AnchorStyles.Right)));
            this.clbClasses.CheckOnClick = true;
            this.clbClasses.IntegralHeight = false;
            this.clbClasses.Location = new System.Drawing.Point(10, 32);
            this.clbClasses.Name = "clbClasses";
            this.clbClasses.Size = new System.Drawing.Size(142, 300);
            this.clbClasses.TabIndex = 0;
            this.clbClasses.ItemCheck += new System.Windows.Forms.ItemCheckEventHandler(this.clbClasses_ItemCheck);
            //
            // chkLift
            //
            this.chkLift.Anchor = ((System.Windows.Forms.AnchorStyles)(((System.Windows.Forms.AnchorStyles.Bottom | System.Windows.Forms.AnchorStyles.Left)
                | System.Windows.Forms.AnchorStyles.Right)));
            this.chkLift.AutoSize = true;
            this.chkLift.Location = new System.Drawing.Point(10, 340);
            this.chkLift.Name = "chkLift";
            this.chkLift.Size = new System.Drawing.Size(120, 19);
            this.chkLift.TabIndex = 2;
            this.chkLift.Text = "Multi-view refine";
            this.chkLift.CheckedChanged += new System.EventHandler(this.chkLift_CheckedChanged);
            //
            // chkContactOnly
            //
            this.chkContactOnly.Anchor = ((System.Windows.Forms.AnchorStyles)(((System.Windows.Forms.AnchorStyles.Bottom | System.Windows.Forms.AnchorStyles.Left)
                | System.Windows.Forms.AnchorStyles.Right)));
            this.chkContactOnly.AutoSize = true;
            this.chkContactOnly.Location = new System.Drawing.Point(10, 364);
            this.chkContactOnly.Name = "chkContactOnly";
            this.chkContactOnly.Size = new System.Drawing.Size(120, 19);
            this.chkContactOnly.TabIndex = 5;
            this.chkContactOnly.Text = "Contact points only";
            this.chkContactOnly.CheckedChanged += new System.EventHandler(this.chkContactOnly_CheckedChanged);
            //
            // btnPrune
            //
            this.btnPrune.Anchor = ((System.Windows.Forms.AnchorStyles)(((System.Windows.Forms.AnchorStyles.Bottom | System.Windows.Forms.AnchorStyles.Left)
                | System.Windows.Forms.AnchorStyles.Right)));
            this.btnPrune.Location = new System.Drawing.Point(10, 392);
            this.btnPrune.Name = "btnPrune";
            this.btnPrune.Size = new System.Drawing.Size(142, 27);
            this.btnPrune.TabIndex = 3;
            this.btnPrune.Text = "Prune weak";
            this.btnPrune.Click += new System.EventHandler(this.btnPrune_Click);
            //
            // btnExport
            //
            this.btnExport.Anchor = ((System.Windows.Forms.AnchorStyles)(((System.Windows.Forms.AnchorStyles.Bottom | System.Windows.Forms.AnchorStyles.Left)
                | System.Windows.Forms.AnchorStyles.Right)));
            this.btnExport.Location = new System.Drawing.Point(10, 424);
            this.btnExport.Name = "btnExport";
            this.btnExport.Size = new System.Drawing.Size(142, 27);
            this.btnExport.TabIndex = 4;
            this.btnExport.Text = "Export…";
            this.btnExport.Click += new System.EventHandler(this.btnExport_Click);
            //
            // btnClear
            //
            this.btnClear.Anchor = ((System.Windows.Forms.AnchorStyles)(((System.Windows.Forms.AnchorStyles.Bottom | System.Windows.Forms.AnchorStyles.Left)
                | System.Windows.Forms.AnchorStyles.Right)));
            this.btnClear.Location = new System.Drawing.Point(10, 456);
            this.btnClear.Name = "btnClear";
            this.btnClear.Size = new System.Drawing.Size(142, 27);
            this.btnClear.TabIndex = 1;
            this.btnClear.Text = "Clear Cloud";
            this.btnClear.Click += new System.EventHandler(this.btnClear_Click);
            //
            // canvas
            //
            this.canvas.BackColor = System.Drawing.Color.White;
            this.canvas.Dock = System.Windows.Forms.DockStyle.Fill;
            this.canvas.Location = new System.Drawing.Point(0, 80);
            this.canvas.Name = "canvas";
            this.canvas.Size = new System.Drawing.Size(700, 496);
            this.canvas.TabIndex = 2;
            this.canvas.Paint += new System.Windows.Forms.PaintEventHandler(this.canvas_Paint);
            this.canvas.MouseDown += new System.Windows.Forms.MouseEventHandler(this.canvas_MouseDown);
            this.canvas.MouseMove += new System.Windows.Forms.MouseEventHandler(this.canvas_MouseMove);
            this.canvas.MouseUp += new System.Windows.Forms.MouseEventHandler(this.canvas_MouseUp);
            //
            // redrawTimer
            //
            this.redrawTimer.Enabled = true;
            this.redrawTimer.Interval = 250;
            this.redrawTimer.Tick += new System.EventHandler(this.redrawTimer_Tick);
            //
            // PointCloudForm
            //
            this.AutoScaleDimensions = new System.Drawing.SizeF(7F, 15F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.Size = new System.Drawing.Size(860, 576);
            this.Controls.Add(this.canvas);
            this.Controls.Add(this.side);
            this.Controls.Add(this.toolbar);
            this.MinimumSize = new System.Drawing.Size(480, 360);
            this.Name = "PointCloudForm";
            this.toolbar.ResumeLayout(false);
            this.toolbar.PerformLayout();
            this.side.ResumeLayout(false);
            this.side.PerformLayout();
            ((System.ComponentModel.ISupportInitialize)(this.trkConfidence)).EndInit();
            ((System.ComponentModel.ISupportInitialize)(this.trkDetail)).EndInit();
            this.ResumeLayout(false);
        }

        private System.Windows.Forms.Panel toolbar;
        private System.Windows.Forms.Button btnFit;
        private System.Windows.Forms.Label lblColor;
        private System.Windows.Forms.ComboBox cmbColorMode;
        private System.Windows.Forms.Label lblConf;
        private System.Windows.Forms.TrackBar trkConfidence;
        private System.Windows.Forms.Label lblDetail;
        private System.Windows.Forms.TrackBar trkDetail;
        private System.Windows.Forms.Button btnViewTop;
        private System.Windows.Forms.Button btnViewFront;
        private System.Windows.Forms.Button btnViewSide;
        private System.Windows.Forms.Label lblStatus;
        private System.Windows.Forms.Panel side;
        private System.Windows.Forms.Label lblClasses;
        private System.Windows.Forms.CheckedListBox clbClasses;
        private System.Windows.Forms.CheckBox chkLift;
        private System.Windows.Forms.CheckBox chkContactOnly;
        private System.Windows.Forms.Button btnPrune;
        private System.Windows.Forms.Button btnExport;
        private System.Windows.Forms.Button btnClear;
        private HS175D.DoubleBufferedPanel canvas;
        private System.Windows.Forms.Timer redrawTimer;
    }
}
