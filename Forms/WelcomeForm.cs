using HS175D;

namespace HS175D.Forms
{
    /// <summary>
    /// Startup launcher: a small always-first window that just picks which area of the app to open.
    /// Kept deliberately dumb - it owns no sockets, no timers and no drone/sim state; it only
    /// constructs the chosen Form, shows it modally, and closes itself when that Form closes (so
    /// the process exits normally with the launcher still being Application.Run's main form).
    /// </summary>
    public sealed partial class WelcomeForm : Form
    {
        public WelcomeForm()
        {
            InitializeComponent();
            Theme.Apply(this);
        }

        void OnStudioClick(object sender, EventArgs e) => Launch(new Form1());

        void OnWorkbenchClick(object sender, EventArgs e) => Launch(new ReWorkbench());

        void OnAirSimClick(object sender, EventArgs e) => Launch(new AirSimForm());

        void Launch(Form target)
        {
            Hide();
            using (target) target.ShowDialog();
            Close();
        }
    }
}
