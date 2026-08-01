namespace HS175D
{
    partial class OrbitWizardForm
    {
        private System.ComponentModel.IContainer components = null;

        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null)) components.Dispose();
            base.Dispose(disposing);
        }

        private void InitializeComponent()
        {
            this.grpTarget = new System.Windows.Forms.GroupBox();
            this.lblTargetInfo = new System.Windows.Forms.Label();
            this.btnUseLock = new System.Windows.Forms.Button();
            this.grpOrbit = new System.Windows.Forms.GroupBox();
            this.lblRadius = new System.Windows.Forms.Label();
            this.numRadius = new System.Windows.Forms.NumericUpDown();
            this.lblHeight = new System.Windows.Forms.Label();
            this.numHeight = new System.Windows.Forms.NumericUpDown();
            this.lblSpeed = new System.Windows.Forms.Label();
            this.numSpeed = new System.Windows.Forms.NumericUpDown();
            this.grpCamera = new System.Windows.Forms.GroupBox();
            this.lblZoom = new System.Windows.Forms.Label();
            this.numZoom = new System.Windows.Forms.NumericUpDown();
            this.lblTilt = new System.Windows.Forms.Label();
            this.grpPreview = new System.Windows.Forms.GroupBox();
            this.previewBox = new System.Windows.Forms.PictureBox();
            this.grpExport = new System.Windows.Forms.GroupBox();
            this.chkPly = new System.Windows.Forms.CheckBox();
            this.chkKml = new System.Windows.Forms.CheckBox();
            this.chkCsv = new System.Windows.Forms.CheckBox();
            this.chkMapKml = new System.Windows.Forms.CheckBox();
            this.btnGo = new System.Windows.Forms.Button();
            this.btnStop = new System.Windows.Forms.Button();
            this.lblStatus = new System.Windows.Forms.Label();
            this.flowMain = new System.Windows.Forms.FlowLayoutPanel();
            this.pnlButtons = new System.Windows.Forms.Panel();
            this.grpTarget.SuspendLayout();
            this.grpOrbit.SuspendLayout();
            ((System.ComponentModel.ISupportInitialize)(this.numRadius)).BeginInit();
            ((System.ComponentModel.ISupportInitialize)(this.numHeight)).BeginInit();
            ((System.ComponentModel.ISupportInitialize)(this.numSpeed)).BeginInit();
            this.grpCamera.SuspendLayout();
            ((System.ComponentModel.ISupportInitialize)(this.numZoom)).BeginInit();
            this.grpPreview.SuspendLayout();
            ((System.ComponentModel.ISupportInitialize)(this.previewBox)).BeginInit();
            this.grpExport.SuspendLayout();
            this.pnlButtons.SuspendLayout();
            this.SuspendLayout();
            //
            // grpTarget
            //
            this.grpTarget.Controls.Add(this.lblTargetInfo);
            this.grpTarget.Controls.Add(this.btnUseLock);
            this.grpTarget.Location = new System.Drawing.Point(12, 12);
            this.grpTarget.Name = "grpTarget";
            this.grpTarget.Size = new System.Drawing.Size(390, 90);
            this.grpTarget.TabStop = false;
            this.grpTarget.Text = "Target";
            //
            // lblTargetInfo
            //
            this.lblTargetInfo.AutoSize = true;
            this.lblTargetInfo.Location = new System.Drawing.Point(14, 24);
            this.lblTargetInfo.Name = "lblTargetInfo";
            this.lblTargetInfo.Size = new System.Drawing.Size(200, 15);
            this.lblTargetInfo.Text = "No target selected.";
            //
            // btnUseLock
            //
            this.btnUseLock.Location = new System.Drawing.Point(14, 52);
            this.btnUseLock.Name = "btnUseLock";
            this.btnUseLock.Size = new System.Drawing.Size(220, 26);
            this.btnUseLock.TabIndex = 0;
            this.btnUseLock.Text = "Use current lock (Space)";
            this.btnUseLock.Click += new System.EventHandler(this.btnUseLock_Click);
            //
            // grpOrbit
            //
            this.grpOrbit.Controls.Add(this.lblRadius);
            this.grpOrbit.Controls.Add(this.numRadius);
            this.grpOrbit.Controls.Add(this.lblHeight);
            this.grpOrbit.Controls.Add(this.numHeight);
            this.grpOrbit.Controls.Add(this.lblSpeed);
            this.grpOrbit.Controls.Add(this.numSpeed);
            this.grpOrbit.Location = new System.Drawing.Point(12, 112);
            this.grpOrbit.Name = "grpOrbit";
            this.grpOrbit.Size = new System.Drawing.Size(390, 120);
            this.grpOrbit.TabStop = false;
            this.grpOrbit.Text = "Orbit settings";
            //
            // lblRadius
            //
            this.lblRadius.AutoSize = true;
            this.lblRadius.Location = new System.Drawing.Point(14, 28);
            this.lblRadius.Name = "lblRadius";
            this.lblRadius.Size = new System.Drawing.Size(70, 15);
            this.lblRadius.Text = "Radius (m):";
            //
            // numRadius
            //
            this.numRadius.Location = new System.Drawing.Point(160, 25);
            this.numRadius.Maximum = new decimal(new int[] { 40, 0, 0, 0 });
            this.numRadius.Minimum = new decimal(new int[] { 3, 0, 0, 0 });
            this.numRadius.Name = "numRadius";
            this.numRadius.Size = new System.Drawing.Size(80, 23);
            this.numRadius.TabIndex = 1;
            this.numRadius.Value = new decimal(new int[] { 8, 0, 0, 0 });
            this.numRadius.ValueChanged += new System.EventHandler(this.numRadius_ValueChanged);
            //
            // lblHeight
            //
            this.lblHeight.AutoSize = true;
            this.lblHeight.Location = new System.Drawing.Point(14, 58);
            this.lblHeight.Name = "lblHeight";
            this.lblHeight.Size = new System.Drawing.Size(78, 15);
            this.lblHeight.Text = "Altitude (m):";
            //
            // numHeight
            //
            this.numHeight.Location = new System.Drawing.Point(160, 55);
            this.numHeight.Maximum = new decimal(new int[] { 50, 0, 0, 0 });
            this.numHeight.Minimum = new decimal(new int[] { 2, 0, 0, 0 });
            this.numHeight.Name = "numHeight";
            this.numHeight.Size = new System.Drawing.Size(80, 23);
            this.numHeight.TabIndex = 2;
            this.numHeight.Value = new decimal(new int[] { 6, 0, 0, 0 });
            this.numHeight.ValueChanged += new System.EventHandler(this.numHeight_ValueChanged);
            //
            // lblSpeed
            //
            this.lblSpeed.AutoSize = true;
            this.lblSpeed.Location = new System.Drawing.Point(14, 88);
            this.lblSpeed.Name = "lblSpeed";
            this.lblSpeed.Size = new System.Drawing.Size(72, 15);
            this.lblSpeed.Text = "Speed (m/s):";
            //
            // numSpeed
            //
            this.numSpeed.DecimalPlaces = 1;
            this.numSpeed.Increment = new decimal(new int[] { 1, 0, 0, 65536 });
            this.numSpeed.Location = new System.Drawing.Point(160, 85);
            this.numSpeed.Maximum = new decimal(new int[] { 8, 0, 0, 0 });
            this.numSpeed.Minimum = new decimal(new int[] { 5, 0, 0, 65536 });
            this.numSpeed.Name = "numSpeed";
            this.numSpeed.Size = new System.Drawing.Size(80, 23);
            this.numSpeed.TabIndex = 3;
            this.numSpeed.Value = new decimal(new int[] { 25, 0, 0, 65536 });
            this.numSpeed.ValueChanged += new System.EventHandler(this.numSpeed_ValueChanged);
            //
            // grpCamera
            //
            this.grpCamera.Controls.Add(this.lblZoom);
            this.grpCamera.Controls.Add(this.numZoom);
            this.grpCamera.Controls.Add(this.lblTilt);
            this.grpCamera.Location = new System.Drawing.Point(12, 242);
            this.grpCamera.Name = "grpCamera";
            this.grpCamera.Size = new System.Drawing.Size(390, 80);
            this.grpCamera.TabStop = false;
            this.grpCamera.Text = "Camera";
            //
            // lblZoom
            //
            this.lblZoom.AutoSize = true;
            this.lblZoom.Location = new System.Drawing.Point(14, 28);
            this.lblZoom.Name = "lblZoom";
            this.lblZoom.Size = new System.Drawing.Size(110, 15);
            this.lblZoom.Text = "Zoom / FOV (deg):";
            //
            // numZoom
            //
            this.numZoom.Location = new System.Drawing.Point(160, 25);
            this.numZoom.Maximum = new decimal(new int[] { 120, 0, 0, 0 });
            this.numZoom.Minimum = new decimal(new int[] { 20, 0, 0, 0 });
            this.numZoom.Name = "numZoom";
            this.numZoom.Size = new System.Drawing.Size(80, 23);
            this.numZoom.TabIndex = 0;
            this.numZoom.Value = new decimal(new int[] { 120, 0, 0, 0 });
            this.numZoom.ValueChanged += new System.EventHandler(this.numZoom_ValueChanged);
            //
            // lblTilt
            //
            this.lblTilt.AutoSize = true;
            this.lblTilt.Location = new System.Drawing.Point(14, 58);
            this.lblTilt.Name = "lblTilt";
            this.lblTilt.Size = new System.Drawing.Size(140, 15);
            this.lblTilt.Text = "Camera tilt: 0° (auto)";
            //
            // grpPreview
            //
            this.grpPreview.Controls.Add(this.previewBox);
            this.grpPreview.Location = new System.Drawing.Point(12, 332);
            this.grpPreview.Name = "grpPreview";
            this.grpPreview.Size = new System.Drawing.Size(390, 170);
            this.grpPreview.TabStop = false;
            this.grpPreview.Text = "Preview (top-down)";
            //
            // previewBox
            //
            this.previewBox.BorderStyle = System.Windows.Forms.BorderStyle.FixedSingle;
            this.previewBox.Location = new System.Drawing.Point(10, 22);
            this.previewBox.Name = "previewBox";
            this.previewBox.Size = new System.Drawing.Size(370, 138);
            this.previewBox.TabIndex = 0;
            this.previewBox.TabStop = false;
            this.previewBox.Paint += new System.Windows.Forms.PaintEventHandler(this.previewBox_Paint);
            //
            // grpExport
            //
            this.grpExport.Controls.Add(this.chkPly);
            this.grpExport.Controls.Add(this.chkKml);
            this.grpExport.Controls.Add(this.chkCsv);
            this.grpExport.Controls.Add(this.chkMapKml);
            this.grpExport.Location = new System.Drawing.Point(12, 512);
            this.grpExport.Name = "grpExport";
            this.grpExport.Size = new System.Drawing.Size(390, 90);
            this.grpExport.TabStop = false;
            this.grpExport.Text = "Export on completion";
            //
            // chkPly
            //
            this.chkPly.AutoSize = true;
            this.chkPly.Checked = true;
            this.chkPly.CheckState = System.Windows.Forms.CheckState.Checked;
            this.chkPly.Location = new System.Drawing.Point(14, 24);
            this.chkPly.Name = "chkPly";
            this.chkPly.Size = new System.Drawing.Size(120, 19);
            this.chkPly.Text = "Point cloud PLY";
            //
            // chkKml
            //
            this.chkKml.AutoSize = true;
            this.chkKml.Location = new System.Drawing.Point(200, 24);
            this.chkKml.Name = "chkKml";
            this.chkKml.Size = new System.Drawing.Size(126, 19);
            this.chkKml.Text = "Point cloud KML";
            //
            // chkCsv
            //
            this.chkCsv.AutoSize = true;
            this.chkCsv.Location = new System.Drawing.Point(14, 54);
            this.chkCsv.Name = "chkCsv";
            this.chkCsv.Size = new System.Drawing.Size(120, 19);
            this.chkCsv.Text = "Point cloud CSV";
            //
            // chkMapKml
            //
            this.chkMapKml.AutoSize = true;
            this.chkMapKml.Location = new System.Drawing.Point(200, 54);
            this.chkMapKml.Name = "chkMapKml";
            this.chkMapKml.Size = new System.Drawing.Size(100, 19);
            this.chkMapKml.Text = "2D map KML";
            //
            // btnGo
            //
            this.btnGo.Location = new System.Drawing.Point(0, 0);
            this.btnGo.Name = "btnGo";
            this.btnGo.Size = new System.Drawing.Size(188, 34);
            this.btnGo.TabIndex = 4;
            this.btnGo.Text = "▶ Go";
            this.btnGo.Click += new System.EventHandler(this.btnGo_Click);
            //
            // btnStop
            //
            this.btnStop.Location = new System.Drawing.Point(202, 0);
            this.btnStop.Name = "btnStop";
            this.btnStop.Size = new System.Drawing.Size(188, 34);
            this.btnStop.TabIndex = 5;
            this.btnStop.Text = "■ Stop";
            this.btnStop.Click += new System.EventHandler(this.btnStop_Click);
            //
            // pnlButtons
            //
            this.pnlButtons.Controls.Add(this.btnGo);
            this.pnlButtons.Controls.Add(this.btnStop);
            this.pnlButtons.Margin = new System.Windows.Forms.Padding(3, 12, 3, 3);
            this.pnlButtons.Name = "pnlButtons";
            this.pnlButtons.Size = new System.Drawing.Size(390, 34);
            //
            // lblStatus
            //
            this.lblStatus.AutoSize = true;
            this.lblStatus.Margin = new System.Windows.Forms.Padding(3, 9, 3, 3);
            this.lblStatus.Name = "lblStatus";
            this.lblStatus.Size = new System.Drawing.Size(280, 15);
            this.lblStatus.Text = "Ready. Pick a target to begin.";
            //
            // flowMain
            //
            // AutoScroll + Dock=Fill so the whole stack (Target/Orbit/Camera/Preview/Export/Go-Stop/
            // Status - ~660px worth) is reachable by scrolling instead of clipped off the bottom of a
            // fixed-height, non-resizable dialog - see AutoTuneForm.Designer.cs's own flowMain for the
            // identical, already-fixed version of this same problem.
            this.flowMain.AutoScroll = true;
            this.flowMain.Dock = System.Windows.Forms.DockStyle.Fill;
            this.flowMain.FlowDirection = System.Windows.Forms.FlowDirection.TopDown;
            this.flowMain.WrapContents = false;
            this.flowMain.Padding = new System.Windows.Forms.Padding(12);
            this.flowMain.Controls.Add(this.grpTarget);
            this.flowMain.Controls.Add(this.grpOrbit);
            this.flowMain.Controls.Add(this.grpCamera);
            this.flowMain.Controls.Add(this.grpPreview);
            this.flowMain.Controls.Add(this.grpExport);
            this.flowMain.Controls.Add(this.pnlButtons);
            this.flowMain.Controls.Add(this.lblStatus);
            this.flowMain.Name = "flowMain";
            //
            // OrbitWizardForm
            //
            this.AutoScaleDimensions = new System.Drawing.SizeF(7F, 15F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.ClientSize = new System.Drawing.Size(414, 480);
            this.MinimumSize = new System.Drawing.Size(414, 300);
            // Whole-Size(0,0), not a partial (414,0) - see AutoTuneForm's own comment on this exact
            // pitfall: WinForms reads a partial zero literally as "max height/width = 0" and the form
            // renders as nothing but its title bar. Only Size.Empty means "no maximum" at all.
            this.MaximumSize = new System.Drawing.Size(0, 0);
            this.Controls.Add(this.flowMain);
            this.MinimizeBox = false;
            this.MaximizeBox = false;
            this.FormBorderStyle = System.Windows.Forms.FormBorderStyle.Sizable;
            this.Name = "OrbitWizardForm";
            this.StartPosition = System.Windows.Forms.FormStartPosition.CenterParent;
            this.Text = "Orbit Scan Wizard";
            this.grpTarget.ResumeLayout(false);
            this.grpTarget.PerformLayout();
            this.grpOrbit.ResumeLayout(false);
            this.grpOrbit.PerformLayout();
            ((System.ComponentModel.ISupportInitialize)(this.numRadius)).EndInit();
            ((System.ComponentModel.ISupportInitialize)(this.numHeight)).EndInit();
            ((System.ComponentModel.ISupportInitialize)(this.numSpeed)).EndInit();
            this.grpCamera.ResumeLayout(false);
            this.grpCamera.PerformLayout();
            ((System.ComponentModel.ISupportInitialize)(this.numZoom)).EndInit();
            this.grpPreview.ResumeLayout(false);
            ((System.ComponentModel.ISupportInitialize)(this.previewBox)).EndInit();
            this.grpExport.ResumeLayout(false);
            this.grpExport.PerformLayout();
            this.pnlButtons.ResumeLayout(false);
            this.ResumeLayout(false);
            this.PerformLayout();
        }

        private System.Windows.Forms.GroupBox grpTarget;
        private System.Windows.Forms.Label lblTargetInfo;
        private System.Windows.Forms.Button btnUseLock;
        private System.Windows.Forms.GroupBox grpOrbit;
        private System.Windows.Forms.Label lblRadius;
        private System.Windows.Forms.NumericUpDown numRadius;
        private System.Windows.Forms.Label lblHeight;
        private System.Windows.Forms.NumericUpDown numHeight;
        private System.Windows.Forms.Label lblSpeed;
        private System.Windows.Forms.NumericUpDown numSpeed;
        private System.Windows.Forms.GroupBox grpCamera;
        private System.Windows.Forms.Label lblZoom;
        private System.Windows.Forms.NumericUpDown numZoom;
        private System.Windows.Forms.Label lblTilt;
        private System.Windows.Forms.GroupBox grpPreview;
        private System.Windows.Forms.PictureBox previewBox;
        private System.Windows.Forms.GroupBox grpExport;
        private System.Windows.Forms.CheckBox chkPly;
        private System.Windows.Forms.CheckBox chkKml;
        private System.Windows.Forms.CheckBox chkCsv;
        private System.Windows.Forms.CheckBox chkMapKml;
        private System.Windows.Forms.Button btnGo;
        private System.Windows.Forms.Button btnStop;
        private System.Windows.Forms.Label lblStatus;
        private System.Windows.Forms.FlowLayoutPanel flowMain;
        private System.Windows.Forms.Panel pnlButtons;
    }
}
