using System.Net.Sockets;
using System.Text;

namespace HS175D_MAUI
{
    /// <summary>
    /// Minimal TCP connect/send/receive to the drone's CMD channel (default port 4646),
    /// mirroring Form1.cs's OnConnectClick on the WinForms side. Proof-of-life first: get bytes
    /// flowing over a raw socket before layering the JSON command protocol on top.
    /// </summary>
    public sealed class DroneClient : IDisposable
    {
        TcpClient? _tcp;
        NetworkStream? _stream;
        CancellationTokenSource? _cts;

        public bool Connected => _tcp?.Connected ?? false;
        public event Action<string>? OnStatus;
        public event Action<byte[]>? OnData;

        public async Task ConnectAsync(string host, int port)
        {
            Disconnect();
            _tcp = new TcpClient();
            OnStatus?.Invoke($"connecting to {host}:{port}...");
            await _tcp.ConnectAsync(host, port);
            _stream = _tcp.GetStream();
            OnStatus?.Invoke($"connected to {host}:{port}");

            _cts = new CancellationTokenSource();
            _ = ReadLoop(_cts.Token);
        }

        async Task ReadLoop(CancellationToken ct)
        {
            var buf = new byte[4096];
            try
            {
                while (!ct.IsCancellationRequested && _stream != null)
                {
                    int n = await _stream.ReadAsync(buf, 0, buf.Length, ct);
                    if (n == 0) { OnStatus?.Invoke("connection closed by remote"); break; }
                    var data = new byte[n];
                    Array.Copy(buf, data, n);
                    OnData?.Invoke(data);
                }
            }
            catch (OperationCanceledException) { }
            catch (Exception ex) { OnStatus?.Invoke("read error: " + ex.Message); }
        }

        public async Task SendAsync(byte[] bytes)
        {
            if (_stream == null) throw new InvalidOperationException("not connected");
            await _stream.WriteAsync(bytes, 0, bytes.Length);
        }

        public Task SendTextAsync(string text) => SendAsync(Encoding.UTF8.GetBytes(text));

        public void Disconnect()
        {
            _cts?.Cancel();
            _cts = null;
            _stream?.Dispose(); _stream = null;
            _tcp?.Dispose(); _tcp = null;
        }

        public void Dispose() => Disconnect();
    }
}
