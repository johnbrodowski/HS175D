using System.Net.Sockets;
using System.Text;

namespace HS175D_MAUI
{
    /// <summary>
    /// TCP 4646 JSON command channel - same wire format as Form1.cs's SendJson/ConnectJsonAsync:
    /// newline-terminated {"CMD":n,"PARAM":...} objects, camera/media/system only (no flight control,
    /// that's the UDP 19798 channel in DroneControl.cs). See docs/COMMANDS.md for the full CMD table.
    /// </summary>
    public sealed class DroneJsonClient : IDisposable
    {
        const int JsonPort = 4646;

        TcpClient? _tcp;
        NetworkStream? _stream;
        CancellationTokenSource? _cts;

        public bool Connected => _tcp?.Connected ?? false;
        public event Action<string>? OnLine;   // raw reply line, e.g. {"CMD":126,"RESULT":0,...}

        public async Task ConnectAsync(string host)
        {
            Disconnect();
            _tcp = new TcpClient();
            await _tcp.ConnectAsync(host, JsonPort);
            _stream = _tcp.GetStream();

            _cts = new CancellationTokenSource();
            _ = ReadLoop(_cts.Token);

            // init order observed in the phone app's own capture (Form1.cs ConnectJsonAsync)
            await SendAsync(0, "-1");
            await SendAsync(138, "{\"operation\":1,\"format\":\"\"}");
            await SendAsync(126, "{\"camera\":0}");
            await SendTimeSyncAsync();
        }

        public async Task SendTimeSyncAsync()
        {
            var n = DateTime.Now;
            await SendAsync(29, $"{{\"YEAR\":{n.Year},\"MONTH\":{n.Month},\"DAY\":{n.Day}," +
                                 $"\"HOUR\":{n.Hour},\"MINUTE\":{n.Minute},\"SECOND\":{n.Second}}}");
        }

        public async Task SendAsync(int cmd, string paramJson)
        {
            if (_stream == null) throw new InvalidOperationException("not connected");
            string msg = $"{{\"CMD\":{cmd},\"PARAM\":{paramJson}}}\n";
            byte[] b = Encoding.ASCII.GetBytes(msg);
            await _stream.WriteAsync(b);
        }

        async Task ReadLoop(CancellationToken ct)
        {
            var buf = new byte[4096];
            var lineBuf = new StringBuilder();
            try
            {
                while (!ct.IsCancellationRequested && _stream != null)
                {
                    int n = await _stream.ReadAsync(buf, ct);
                    if (n == 0) break;
                    lineBuf.Append(Encoding.ASCII.GetString(buf, 0, n));
                    int idx;
                    while ((idx = lineBuf.ToString().IndexOf('\n')) >= 0)
                    {
                        string line = lineBuf.ToString(0, idx).Trim();
                        lineBuf.Remove(0, idx + 1);
                        if (line.Length > 0) OnLine?.Invoke(line);
                    }
                }
            }
            catch (OperationCanceledException) { }
            catch { }
        }

        public void Disconnect()
        {
            _cts?.Cancel(); _cts = null;
            _stream?.Dispose(); _stream = null;
            _tcp?.Dispose(); _tcp = null;
        }

        public void Dispose() => Disconnect();
    }
}
