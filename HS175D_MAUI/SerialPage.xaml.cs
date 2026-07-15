using System.Text;
#if ANDROID
using Android.Hardware.Usb;
#endif

namespace HS175D_MAUI
{
    public partial class SerialPage : ContentPage
    {
#if ANDROID
        readonly UsbSerialDevice _serial = new();
        List<UsbDevice> _devices = new();
#endif

        public SerialPage()
        {
            InitializeComponent();
#if ANDROID
            _serial.OnStatus += s => MainThread.BeginInvokeOnMainThread(() => LblStatus.Text = s);
            _serial.OnData += bytes => MainThread.BeginInvokeOnMainThread(() =>
                EditorLog.Text += Encoding.UTF8.GetString(bytes) + "\n");
#else
            LblStatus.Text = "USB serial is Android-only for now";
            BtnScan.IsEnabled = false;
            BtnConnect.IsEnabled = false;
#endif
        }

#if ANDROID
        void OnScanClicked(object? sender, EventArgs e)
        {
            _devices = _serial.ListDevices().ToList();
            PickerDevices.ItemsSource = _devices.Select(d => $"{d.DeviceName}  ({d.DeviceId})").ToList();
            LblStatus.Text = $"found {_devices.Count} device(s)";
        }

        async void OnConnectClicked(object? sender, EventArgs e)
        {
            int idx = PickerDevices.SelectedIndex;
            if (idx < 0 || idx >= _devices.Count) { LblStatus.Text = "select a device first"; return; }
            await _serial.ConnectAsync(_devices[idx]);
        }

        async void OnSendClicked(object? sender, EventArgs e)
        {
            if (string.IsNullOrEmpty(EntrySend.Text)) return;
            await _serial.SendAsync(Encoding.UTF8.GetBytes(EntrySend.Text));
        }
#else
        void OnScanClicked(object? sender, EventArgs e) { }
        void OnConnectClicked(object? sender, EventArgs e) { }
        void OnSendClicked(object? sender, EventArgs e) { }
#endif
    }
}
