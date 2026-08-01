namespace HS175D
{
    partial class WorldMapForm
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
            this.chkLabels = new System.Windows.Forms.CheckBox();
            this.chkWireframe = new System.Windows.Forms.CheckBox();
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
            this.toolbar.Controls.Add(this.chkLabels);
            this.toolbar.Controls.Add(this.chkWireframe);
            this.toolbar.Controls.Add(this.btnClear);
            this.toolbar.Controls.Add(this.lblStatus);
            this.toolbar.Dock = System.Windows.Forms.DockStyle.Top;
            this.toolbar.Location = new System.Drawing.Point(0, 0);
            this.toolbar.Name = "toolbar";
            this.toolbar.Size = new System.Drawing.Size(880, 44);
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
            // chkLabels
            //
            this.chkLabels.AutoSize = true;
            this.chkLabels.Checked = true;
            this.chkLabels.CheckState = System.Windows.Forms.CheckState.Checked;
            this.chkLabels.Location = new System.Drawing.Point(92, 13);
            this.chkLabels.Name = "chkLabels";
            this.chkLabels.Size = new System.Drawing.Size(60, 19);
            this.chkLabels.TabIndex = 1;
            this.chkLabels.Text = "Labels";
            //
            // chkWireframe
            //
            this.chkWireframe.AutoSize = true;
            this.chkWireframe.Location = new System.Drawing.Point(160, 13);
            this.chkWireframe.Name = "chkWireframe";
            this.chkWireframe.Size = new System.Drawing.Size(90, 19);
            this.chkWireframe.TabIndex = 2;
            this.chkWireframe.Text = "Wireframe";
            //
            // btnClear
            //
            this.btnClear.Location = new System.Drawing.Point(258, 9);
            this.btnClear.Name = "btnClear";
            this.btnClear.Size = new System.Drawing.Size(70, 27);
            this.btnClear.TabIndex = 3;
            this.btnClear.Text = "Clear";
            this.btnClear.Click += new System.EventHandler(this.btnClear_Click);
            //
            // lblStatus
            //
            this.lblStatus.AutoSize = true;
            this.lblStatus.Location = new System.Drawing.Point(344, 15);
            this.lblStatus.Name = "lblStatus";
            this.lblStatus.Size = new System.Drawing.Size(300, 15);
            this.lblStatus.Text = "Left-drag = rotate, right-drag = pan, scroll = zoom";
            //
            // canvas
            //
            this.canvas.BackColor = System.Drawing.Color.White;
            this.canvas.Dock = System.Windows.Forms.DockStyle.Fill;
            this.canvas.Location = new System.Drawing.Point(0, 44);
            this.canvas.Name = "canvas";
            this.canvas.Size = new System.Drawing.Size(880, 556);
            this.canvas.TabIndex = 1;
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
            // WorldMapForm
            //
            this.AutoScaleDimensions = new System.Drawing.SizeF(7F, 15F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.ClientSize = new System.Drawing.Size(880, 600);
            this.Controls.Add(this.canvas);
            this.Controls.Add(this.toolbar);
            this.MinimumSize = new System.Drawing.Size(480, 360);
            this.Name = "WorldMapForm";
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterParent;
            this.Text = "World Model (live)";
            this.toolbar.ResumeLayout(false);
            this.toolbar.PerformLayout();
            this.ResumeLayout(false);
        }

        private System.Windows.Forms.Panel toolbar;
        private System.Windows.Forms.Button btnFit;
        private System.Windows.Forms.CheckBox chkLabels;
        private System.Windows.Forms.CheckBox chkWireframe;
        private System.Windows.Forms.Button btnClear;
        private System.Windows.Forms.Label lblStatus;
        private HS175D.DoubleBufferedPanel canvas;
        private System.Windows.Forms.Timer redrawTimer;
    }
}
