namespace HS175D.Forms
{
    // Real WinForms-Designer-style companion to WelcomeForm.cs: every control is a plain field,
    // built with a bare "new Type()" and given its properties one flat statement at a time, with
    // absolute Locations baked in - same convention as AirSimForm.Designer.cs / Nrf24Panel.Designer.cs.
    public sealed partial class WelcomeForm
    {
        Label _title;
        Label _subtitle;
        Button _btnStudio;
        Label _lblStudioDesc;
        Button _btnWorkbench;
        Label _lblWorkbenchDesc;
        Button _btnAirSim;
        Label _lblAirSimDesc;

        System.ComponentModel.IContainer components = null;

        protected override void Dispose(bool disposing)
        {
            if (disposing && components != null) components.Dispose();
            base.Dispose(disposing);
        }

        void InitializeComponent()
        {
            _title = new Label();
            _subtitle = new Label();
            _btnStudio = new Button();
            _lblStudioDesc = new Label();
            _btnWorkbench = new Button();
            _lblWorkbenchDesc = new Label();
            _btnAirSim = new Button();
            _lblAirSimDesc = new Label();

            SuspendLayout();

            // _title
            _title.AutoSize = false;
            _title.Location = new Point(20, 16);
            _title.Size = new Size(320, 22);
            _title.Text = "HS175D";
            _title.Font = new Font("Segoe UI", 12F, FontStyle.Bold);
            _title.TextAlign = ContentAlignment.MiddleLeft;

            // _subtitle
            _subtitle.AutoSize = false;
            _subtitle.Location = new Point(21, 38);
            _subtitle.Size = new Size(320, 16);
            _subtitle.Text = "Open:";
            _subtitle.Font = new Font("Segoe UI", 8.25F);
            _subtitle.TextAlign = ContentAlignment.MiddleLeft;

            // _btnStudio
            _btnStudio.Location = new Point(20, 62);
            _btnStudio.Size = new Size(322, 30);
            _btnStudio.Text = "Drone RE Studio";
            _btnStudio.Font = new Font("Segoe UI", 9.75F, FontStyle.Bold);
            _btnStudio.FlatStyle = FlatStyle.Flat;
            _btnStudio.TextAlign = ContentAlignment.MiddleLeft;
            _btnStudio.Padding = new Padding(10, 0, 0, 0);
            _btnStudio.Click += OnStudioClick;

            // _lblStudioDesc
            _lblStudioDesc.AutoSize = false;
            _lblStudioDesc.Location = new Point(22, 93);
            _lblStudioDesc.Size = new Size(320, 15);
            _lblStudioDesc.Text = "Main cockpit — live drone control, video, telemetry.";
            _lblStudioDesc.Font = new Font("Segoe UI", 8F);
            _lblStudioDesc.TextAlign = ContentAlignment.MiddleLeft;

            // _btnWorkbench
            _btnWorkbench.Location = new Point(20, 116);
            _btnWorkbench.Size = new Size(322, 30);
            _btnWorkbench.Text = "RE Workbench";
            _btnWorkbench.Font = new Font("Segoe UI", 9.75F, FontStyle.Bold);
            _btnWorkbench.FlatStyle = FlatStyle.Flat;
            _btnWorkbench.TextAlign = ContentAlignment.MiddleLeft;
            _btnWorkbench.Padding = new Padding(10, 0, 0, 0);
            _btnWorkbench.Click += OnWorkbenchClick;

            // _lblWorkbenchDesc
            _lblWorkbenchDesc.AutoSize = false;
            _lblWorkbenchDesc.Location = new Point(22, 147);
            _lblWorkbenchDesc.Size = new Size(320, 15);
            _lblWorkbenchDesc.Text = "Monitor, inject, replay, packet catalog.";
            _lblWorkbenchDesc.Font = new Font("Segoe UI", 8F);
            _lblWorkbenchDesc.TextAlign = ContentAlignment.MiddleLeft;

            // _btnAirSim
            _btnAirSim.Location = new Point(20, 170);
            _btnAirSim.Size = new Size(322, 30);
            _btnAirSim.Text = "AirSim";
            _btnAirSim.Font = new Font("Segoe UI", 9.75F, FontStyle.Bold);
            _btnAirSim.FlatStyle = FlatStyle.Flat;
            _btnAirSim.TextAlign = ContentAlignment.MiddleLeft;
            _btnAirSim.Padding = new Padding(10, 0, 0, 0);
            _btnAirSim.Click += OnAirSimClick;

            // _lblAirSimDesc
            _lblAirSimDesc.AutoSize = false;
            _lblAirSimDesc.Location = new Point(22, 201);
            _lblAirSimDesc.Size = new Size(320, 15);
            _lblAirSimDesc.Text = "Sim bench — autonomy without hardware.";
            _lblAirSimDesc.Font = new Font("Segoe UI", 8F);
            _lblAirSimDesc.TextAlign = ContentAlignment.MiddleLeft;

            // WelcomeForm
            AutoScaleDimensions = new SizeF(7F, 15F);
            AutoScaleMode = AutoScaleMode.Font;
            ClientSize = new Size(362, 230);
            Controls.Add(_title);
            Controls.Add(_subtitle);
            Controls.Add(_btnStudio);
            Controls.Add(_lblStudioDesc);
            Controls.Add(_btnWorkbench);
            Controls.Add(_lblWorkbenchDesc);
            Controls.Add(_btnAirSim);
            Controls.Add(_lblAirSimDesc);
            FormBorderStyle = FormBorderStyle.FixedDialog;
            MaximizeBox = false;
            MinimizeBox = false;
            StartPosition = FormStartPosition.CenterScreen;
            Text = "HS175D — Launcher";
            Name = "WelcomeForm";

            ResumeLayout(false);
        }
    }
}
