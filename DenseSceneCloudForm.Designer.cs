namespace HS175D
{
    partial class DenseSceneCloudForm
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
            this.btnExport = new System.Windows.Forms.Button();
            this.btnClear = new System.Windows.Forms.Button();
            this.lblStatus = new System.Windows.Forms.Label();
            this.canvas = new HS175D.DoubleBufferedPanel();
            this.redrawTimer = new System.Windows.Forms.Timer(this.components);
            this.toolbar.SuspendLayout();
            this.SuspendLayout();
            //
            // toolbar
            //
            this.toolbar.Controls.Add(this.btnFit);
            this.toolbar.Controls.Add(this.btnExport);
            this.toolbar.Controls.Add(this.btnClear);
            this.toolbar.Controls.Add(this.lblStatus);
            this.toolbar.Dock = System.Windows.Forms.DockStyle.Top;
            this.toolbar.Location = new System.Drawing.Point(0, 0);
            this.toolbar.Name = "toolbar";
            this.toolbar.Size = new System.Drawing.Size(860, 38);
            this.toolbar.TabIndex = 0;
            //
            // btnFit
            //
            this.btnFit.Location = new System.Drawing.Point(8, 6);
            this.btnFit.Name = "btnFit";
            this.btnFit.Size = new System.Drawing.Size(56, 26);
            this.btnFit.TabIndex = 0;
            this.btnFit.Text = "Fit";
            this.btnFit.Click += new System.EventHandler(this.btnFit_Click);
            //
            // btnExport
            //
            this.btnExport.Location = new System.Drawing.Point(70, 6);
            this.btnExport.Name = "btnExport";
            this.btnExport.Size = new System.Drawing.Size(86, 26);
            this.btnExport.TabIndex = 1;
            this.btnExport.Text = "Export PLY";
            this.btnExport.Click += new System.EventHandler(this.btnExport_Click);
            //
            // btnClear
            //
            this.btnClear.Location = new System.Drawing.Point(162, 6);
            this.btnClear.Name = "btnClear";
            this.btnClear.Size = new System.Drawing.Size(60, 26);
            this.btnClear.TabIndex = 2;
            this.btnClear.Text = "Clear";
            this.btnClear.Click += new System.EventHandler(this.btnClear_Click);
            //
            // lblStatus
            //
            this.lblStatus.Anchor = ((System.Windows.Forms.AnchorStyles)(((System.Windows.Forms.AnchorStyles.Top | System.Windows.Forms.AnchorStyles.Left)
                | System.Windows.Forms.AnchorStyles.Right)));
            this.lblStatus.Location = new System.Drawing.Point(232, 12);
            this.lblStatus.Name = "lblStatus";
            this.lblStatus.Size = new System.Drawing.Size(620, 20);
            this.lblStatus.TabIndex = 3;
            this.lblStatus.TextAlign = System.Drawing.ContentAlignment.MiddleLeft;
            //
            // canvas
            //
            this.canvas.BackColor = System.Drawing.Color.White;
            this.canvas.Dock = System.Windows.Forms.DockStyle.Fill;
            this.canvas.Location = new System.Drawing.Point(0, 38);
            this.canvas.Name = "canvas";
            this.canvas.Size = new System.Drawing.Size(860, 538);
            this.canvas.TabIndex = 1;
            this.canvas.Paint += new System.Windows.Forms.PaintEventHandler(this.canvas_Paint);
            this.canvas.MouseDown += new System.Windows.Forms.MouseEventHandler(this.canvas_MouseDown);
            this.canvas.MouseMove += new System.Windows.Forms.MouseEventHandler(this.canvas_MouseMove);
            this.canvas.MouseUp += new System.Windows.Forms.MouseEventHandler(this.canvas_MouseUp);
            this.canvas.MouseWheel += new System.Windows.Forms.MouseEventHandler(this.canvas_MouseWheel);
            //
            // redrawTimer
            //
            this.redrawTimer.Enabled = true;
            this.redrawTimer.Interval = 500;
            this.redrawTimer.Tick += new System.EventHandler(this.redrawTimer_Tick);
            //
            // DenseSceneCloudForm
            //
            this.AutoScaleDimensions = new System.Drawing.SizeF(7F, 15F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.Controls.Add(this.canvas);
            this.Controls.Add(this.toolbar);
            this.Name = "DenseSceneCloudForm";
            this.Size = new System.Drawing.Size(860, 576);
            this.toolbar.ResumeLayout(false);
            this.toolbar.PerformLayout();
            this.ResumeLayout(false);
        }

        private System.Windows.Forms.Panel toolbar;
        private System.Windows.Forms.Button btnFit;
        private System.Windows.Forms.Button btnExport;
        private System.Windows.Forms.Button btnClear;
        private System.Windows.Forms.Label lblStatus;
        private HS175D.DoubleBufferedPanel canvas;
        private System.Windows.Forms.Timer redrawTimer;
    }
}
