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

        // Opened as a regular (non-modal) page push, NOT a Shell tab and NOT PushModalAsync.
        // - Not a Shell tab: avoids Shell's tab-transition animation, which doesn't apply correctly
        //   to the native SurfaceView the video renders into (left it stranded off-position).
        // - Not PushModalAsync: on Android that routes through an internal ModalNavigationManager/
        //   ModalContainer that doesn't properly inherit the Activity's fullscreen/status-bar state -
        //   a confirmed, still-open dotnet/maui framework bug (github.com/dotnet/maui/issues/18033,
        //   /26867, /6214), not something fixable from app code. Regular PushAsync doesn't go through
        //   that path.
        async void OnOpenDroneClicked(object? sender, EventArgs e) => await Navigation.PushAsync(new DronePage(), animated: false);
    }
}
