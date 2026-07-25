namespace HS175D
{
    partial class WaypointListForm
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
            this.lst = new System.Windows.Forms.ListBox();
            this.btnUp = new System.Windows.Forms.Button();
            this.btnDown = new System.Windows.Forms.Button();
            this.btnRemove = new System.Windows.Forms.Button();
            this.btnFlyTo = new System.Windows.Forms.Button();
            this.lblHint = new System.Windows.Forms.Label();
            this.refreshTimer = new System.Windows.Forms.Timer(this.components);
            this.SuspendLayout();
            //
            // lst
            //
            this.lst.Font = new System.Drawing.Font("Consolas", 9.5F);
            this.lst.FormattingEnabled = true;
            this.lst.ItemHeight = 18;
            this.lst.Location = new System.Drawing.Point(12, 12);
            this.lst.Name = "lst";
            this.lst.Size = new System.Drawing.Size(260, 328);
            this.lst.TabIndex = 0;
            //
            // btnUp
            //
            this.btnUp.Location = new System.Drawing.Point(284, 12);
            this.btnUp.Name = "btnUp";
            this.btnUp.Size = new System.Drawing.Size(90, 28);
            this.btnUp.TabIndex = 1;
            this.btnUp.Text = "▲ Up";
            this.btnUp.Click += new System.EventHandler(this.btnUp_Click);
            //
            // btnDown
            //
            this.btnDown.Location = new System.Drawing.Point(284, 46);
            this.btnDown.Name = "btnDown";
            this.btnDown.Size = new System.Drawing.Size(90, 28);
            this.btnDown.TabIndex = 2;
            this.btnDown.Text = "▼ Down";
            this.btnDown.Click += new System.EventHandler(this.btnDown_Click);
            //
            // btnRemove
            //
            this.btnRemove.Location = new System.Drawing.Point(284, 88);
            this.btnRemove.Name = "btnRemove";
            this.btnRemove.Size = new System.Drawing.Size(90, 28);
            this.btnRemove.TabIndex = 3;
            this.btnRemove.Text = "✕ Remove";
            this.btnRemove.Click += new System.EventHandler(this.btnRemove_Click);
            //
            // btnFlyTo
            //
            this.btnFlyTo.Location = new System.Drawing.Point(284, 312);
            this.btnFlyTo.Name = "btnFlyTo";
            this.btnFlyTo.Size = new System.Drawing.Size(90, 28);
            this.btnFlyTo.TabIndex = 4;
            this.btnFlyTo.Text = "▶ Fly to";
            this.btnFlyTo.Click += new System.EventHandler(this.btnFlyTo_Click);
            //
            // lblHint
            //
            this.lblHint.AutoSize = true;
            this.lblHint.Location = new System.Drawing.Point(12, 348);
            this.lblHint.Name = "lblHint";
            this.lblHint.Size = new System.Drawing.Size(300, 15);
            this.lblHint.Text = "Right-click outside the sticks in bottom-cam mode to add a point.";
            //
            // refreshTimer
            //
            this.refreshTimer.Enabled = true;
            this.refreshTimer.Interval = 250;
            this.refreshTimer.Tick += new System.EventHandler(this.refreshTimer_Tick);
            //
            // WaypointListForm
            //
            this.AutoScaleDimensions = new System.Drawing.SizeF(7F, 15F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.ClientSize = new System.Drawing.Size(386, 375);
            this.Controls.Add(this.lst);
            this.Controls.Add(this.btnUp);
            this.Controls.Add(this.btnDown);
            this.Controls.Add(this.btnRemove);
            this.Controls.Add(this.btnFlyTo);
            this.Controls.Add(this.lblHint);
            this.MinimumSize = new System.Drawing.Size(402, 414);
            this.Name = "WaypointListForm";
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterParent;
            this.Text = "Waypoints";
            this.ResumeLayout(false);
            this.PerformLayout();
        }

        private System.Windows.Forms.ListBox lst;
        private System.Windows.Forms.Button btnUp;
        private System.Windows.Forms.Button btnDown;
        private System.Windows.Forms.Button btnRemove;
        private System.Windows.Forms.Button btnFlyTo;
        private System.Windows.Forms.Label lblHint;
        private System.Windows.Forms.Timer refreshTimer;
    }
}
