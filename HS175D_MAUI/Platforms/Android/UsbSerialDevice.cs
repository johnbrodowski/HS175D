using Android.App;
using Android.Content;
using Android.Hardware.Usb;
using Android.OS;
using AndroidX.Core.Content;

namespace HS175D_MAUI
{
    /// <summary>
    /// Minimal Android USB-Host CDC-ACM serial driver (no third-party library — everything here is
    /// part of the stock Android SDK, exposed 1:1 through .NET for Android's Android.Hardware.Usb
    /// bindings). Covers boards that present as a standard CDC-ACM device (e.g. a Pico running
    /// TinyUSB/pico-sdk stdio_usb, or an ESP32-S2/S3 native-USB CDC). Chip-specific USB-serial
    /// adapters (CP210x, CH340, FTDI, PL2303) are NOT handled — those need vendor-specific control
    /// transfers this class doesn't implement.
    /// </summary>
    public sealed class UsbSerialDevice : IDisposable
    {
        const string ActionUsbPermission = "com.companyname.hs175d_maui.USB_PERMISSION";

        readonly UsbManager _manager;
        UsbDeviceConnection? _connection;
        UsbEndpoint? _epIn, _epOut;
        UsbInterface? _dataIface;
        CancellationTokenSource? _cts;

        public event Action<string>? OnStatus;
        public event Action<byte[]>? OnData;

        public UsbSerialDevice()
        {
            _manager = (UsbManager)Platform.AppContext.GetSystemService(Context.UsbService)!;
        }

        public IList<UsbDevice> ListDevices() => _manager.DeviceList!.Values.ToList();

        public async Task<bool> ConnectAsync(UsbDevice device)
        {
            if (!_manager.HasPermission(device))
            {
                var granted = await RequestPermissionAsync(device);
                if (!granted) { OnStatus?.Invoke("USB permission denied"); return false; }
            }

            // CDC devices expose two interfaces: Comm (class 2, control commands) and CdcData
            // (class 0x0A, the bulk IN/OUT pipes we actually read/write). Find the data interface.
            UsbInterface? commIface = null;
            for (int i = 0; i < device.InterfaceCount; i++)
            {
                var iface = device.GetInterface(i)!;
                if (iface.InterfaceClass == UsbClass.CdcData) _dataIface = iface;
                else if (iface.InterfaceClass == UsbClass.Comm) commIface = iface;
            }
            if (_dataIface == null)
            {
                OnStatus?.Invoke("no CDC data interface found (not a CDC-ACM device?)");
                return false;
            }

            for (int i = 0; i < _dataIface.EndpointCount; i++)
            {
                var ep = _dataIface.GetEndpoint(i)!;
                if (ep.Type != UsbAddressing.XferBulk) continue;
                if (ep.Direction == UsbAddressing.In) _epIn = ep;
                else if (ep.Direction == UsbAddressing.Out) _epOut = ep;
            }
            if (_epIn == null || _epOut == null)
            {
                OnStatus?.Invoke("CDC data interface has no bulk in/out endpoints");
                return false;
            }

            _connection = _manager.OpenDevice(device);
            if (_connection == null) { OnStatus?.Invoke("failed to open device"); return false; }
            _connection.ClaimInterface(_dataIface, true);
            if (commIface != null) _connection.ClaimInterface(commIface, true);

            // CDC SET_LINE_CODING (115200 8N1) + SET_CONTROL_LINE_STATE (assert DTR/RTS) — most
            // CDC-ACM boards (Pico/ESP32 included) only start streaming once DTR is asserted.
            byte[] lineCoding = { 0x00, 0xC2, 0x01, 0x00, 0x00, 0x00, 0x08 }; // 115200 baud, 1 stop, no parity, 8 data bits
            _connection.ControlTransfer((UsbAddressing)0x21, 0x20, 0, commIface?.Id ?? 0, lineCoding, lineCoding.Length, 1000);
            _connection.ControlTransfer((UsbAddressing)0x21, 0x22, 0x03, commIface?.Id ?? 0, null, 0, 1000);

            OnStatus?.Invoke($"connected to {device.DeviceName}");
            _cts = new CancellationTokenSource();
            _ = ReadLoop(_cts.Token);
            return true;
        }

        async Task<bool> RequestPermissionAsync(UsbDevice device)
        {
            var tcs = new TaskCompletionSource<bool>();
            var receiver = new UsbPermissionReceiver(granted => tcs.TrySetResult(granted));
            var filter = new IntentFilter(ActionUsbPermission);
            if (OperatingSystem.IsAndroidVersionAtLeast(33))
                Platform.AppContext.RegisterReceiver(receiver, filter, ReceiverFlags.NotExported);
            else
                Platform.AppContext.RegisterReceiver(receiver, filter);

            int flags = OperatingSystem.IsAndroidVersionAtLeast(31) ? (int)PendingIntentFlags.Mutable : 0;
            var pi = PendingIntent.GetBroadcast(Platform.AppContext, 0, new Intent(ActionUsbPermission), (PendingIntentFlags)flags);
            _manager.RequestPermission(device, pi);

            bool result = await tcs.Task;
            try { Platform.AppContext.UnregisterReceiver(receiver); } catch { }
            return result;
        }

        sealed class UsbPermissionReceiver : BroadcastReceiver
        {
            readonly Action<bool> _onResult;
            public UsbPermissionReceiver(Action<bool> onResult) => _onResult = onResult;
            public override void OnReceive(Context? context, Intent? intent)
            {
                if (intent?.Action != ActionUsbPermission) return;
                bool granted = intent.GetBooleanExtra(UsbManager.ExtraPermissionGranted, false);
                _onResult(granted);
            }
        }

        async Task ReadLoop(CancellationToken ct)
        {
            var buf = new byte[4096];
            try
            {
                while (!ct.IsCancellationRequested && _connection != null && _epIn != null)
                {
                    int n = await Task.Run(() => _connection.BulkTransfer(_epIn, buf, buf.Length, 200), ct);
                    if (n > 0)
                    {
                        var data = new byte[n];
                        Array.Copy(buf, data, n);
                        OnData?.Invoke(data);
                    }
                    else
                    {
                        await Task.Delay(20, ct);
                    }
                }
            }
            catch (System.OperationCanceledException) { }
            catch (Exception ex) { OnStatus?.Invoke("read error: " + ex.Message); }
        }

        public Task<int> SendAsync(byte[] bytes)
        {
            if (_connection == null || _epOut == null) throw new InvalidOperationException("not connected");
            return Task.Run(() => _connection.BulkTransfer(_epOut, bytes, bytes.Length, 1000));
        }

        public void Disconnect()
        {
            _cts?.Cancel(); _cts = null;
            if (_dataIface != null) _connection?.ReleaseInterface(_dataIface);
            _connection?.Close(); _connection = null;
            _epIn = null; _epOut = null; _dataIface = null;
        }

        public void Dispose() => Disconnect();
    }
}
