namespace HS175D_MAUI
{
    public partial class MainPage : ContentPage
    {
        readonly DroneClient _client = new();

        public MainPage()
        {
            InitializeComponent();
            _client.OnStatus += s => MainThread.BeginInvokeOnMainThread(() => LblStatus.Text = s);
            _client.OnData += bytes => MainThread.BeginInvokeOnMainThread(() => AppendLog(Convert.ToHexString(bytes)));
        }

        async void OnConnectClicked(object? sender, EventArgs e)
        {
            if (_client.Connected)
            {
                _client.Disconnect();
                LblStatus.Text = "Disconnected";
                BtnConnect.Text = "Connect";
                return;
            }

            if (!int.TryParse(EntryPort.Text, out int port))
            {
                LblStatus.Text = "invalid port";
                return;
            }

            try
            {
                await _client.ConnectAsync(EntryHost.Text?.Trim() ?? "", port);
                BtnConnect.Text = "Disconnect";
            }
            catch (Exception ex)
            {
                LblStatus.Text = "connect failed: " + ex.Message;
            }
        }

        void AppendLog(string line) => EditorLog.Text += line + "\n";

        // Opened as a plain modal (not a Shell tab) so it's never subject to Shell's tab-transition
        // animations - those don't apply correctly to the native SurfaceView the video renders into,
        // which was leaving it stranded off-position after every transition.
        async void OnOpenDroneClicked(object? sender, EventArgs e) => await Navigation.PushModalAsync(new DronePage(), animated: false);
    }
}
