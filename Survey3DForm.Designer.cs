namespace HS175D
{
    partial class Survey3DForm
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
            this.btnFit = new System.Windows.Forms.Button();
            this.canvas = new HS175D.DoubleBufferedPanel();
            this.redrawTimer = new System.Windows.Forms.Timer(this.components);
            this.toolbar.SuspendLayout();
            this.SuspendLayout();
            //
            // toolbar
            //
            this.toolbar.Controls.Add(this.lblStatus);
            this.toolbar.Controls.Add(this.btnFit);
            this.toolbar.Dock = System.Windows.Forms.DockStyle.Top;
            this.toolbar.Location = new System.Drawing.Point(0, 0);
            this.toolbar.Name = "toolbar";
            this.toolbar.Size = new System.Drawing.Size(760, 40);
            this.toolbar.TabIndex = 0;
            //
            // lblStatus
            //
            this.lblStatus.AutoSize = true;
            this.lblStatus.Location = new System.Drawing.Point(120, 12);
            this.lblStatus.Name = "lblStatus";
            this.lblStatus.Size = new System.Drawing.Size(400, 15);
            this.lblStatus.Text = "Left-drag = rotate, right-drag = pan, scroll = zoom";
            //
            // btnFit
            //
            this.btnFit.Location = new System.Drawing.Point(12, 7);
            this.btnFit.Name = "btnFit";
            this.btnFit.Size = new System.Drawing.Size(90, 27);
            this.btnFit.TabIndex = 1;
            this.btnFit.Text = "Fit";
            this.btnFit.Click += new System.EventHandler(this.btnFit_Click);
            //
            // canvas
            //
            this.canvas.BackColor = System.Drawing.Color.White;
            this.canvas.Dock = System.Windows.Forms.DockStyle.Fill;
            this.canvas.Location = new System.Drawing.Point(0, 40);
            this.canvas.Name = "canvas";
            this.canvas.Size = new System.Drawing.Size(760, 460);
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
            // Survey3DForm
            //
            this.AutoScaleDimensions = new System.Drawing.SizeF(7F, 15F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.ClientSize = new System.Drawing.Size(760, 500);
            this.Controls.Add(this.canvas);
            this.Controls.Add(this.toolbar);
            this.MinimumSize = new System.Drawing.Size(400, 320);
            this.Name = "Survey3DForm";
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterParent;
            this.Text = "Survey Points - 3D View";
            this.ResumeLayout(false);
            this.PerformLayout();
        }

        private System.Windows.Forms.Panel toolbar;
        private System.Windows.Forms.Label lblStatus;
        private System.Windows.Forms.Button btnFit;
        private HS175D.DoubleBufferedPanel canvas;
        private System.Windows.Forms.Timer redrawTimer;
    }
}
