using System.Collections.Concurrent;
using System.Diagnostics;
using System.Net;
using System.Net.Sockets;
using System.Text;

namespace DroneLink
{
    /// <summary>
    /// Self-contained client for the HS175D / Syma X30 Pro drone: telemetry, camera control
    /// (photo/record/gimbal) and the RTSP video stream URL. Deliberately has no flight-stick
    /// (roll/pitch/throttle/yaw) surface - this is the "watch and point the camera" half of the
    /// protocol only. Wire format reverse-engineered in the HS175D project; see that repo's
    /// docs/PROTOCOL.md and docs/COMMANDS.md for the full writeup and confidence notes.
    /// </summary>
    public sealed class DroneLinkClient : IDisposable
    {
        const int TelemetryControlPort = 19798;
        const int LocalControlPort = 9961;   // drone telemetry replies here; must bind this exact port
        const int SessionPort = 23333;
        const int CameraJsonPort = 4646;
        const int VideoRtspPort = 19200;
        const string RtspUser = "hy_syma";
        const string RtspPass = "ls155633";
        const byte AxisNeutral = 0x80;

        static readonly byte[] SessionToken = Convert.FromHexString(
            "52001dad2f12da724c454044074af7608455c00000504383fe3a6a0000000000");

        string? _host;
        Socket? _controlUdp;
        Socket? _sessionUdp;
        TcpClient? _cameraTcp;
        NetworkStream? _cameraStream;
        CancellationTokenSource? _cts;

        volatile byte _gimbalFlag;   // 0x00 idle, 0x40/0x80 while a gimbal-tilt button is held

        readonly Stopwatch _clock = new();
        readonly object _telemetryLock = new();
        readonly Queue<DroneTelemetry> _history = new();
        static readonly TimeSpan HistoryWindow = TimeSpan.FromSeconds(5);

        readonly ConcurrentDictionary<byte, long> _unknownFrameCounts = new();

        DroneTelemetry _telemetry;
        public bool Connected { get; private set; }

        /// <summary>Time elapsed since <see cref="ConnectAsync"/>, on a monotonic clock. Every
        /// <see cref="DroneTelemetry"/> is stamped with this at receipt - read it yourself when a
        /// video frame arrives so telemetry and video can be aligned on the same timeline.</summary>
        public TimeSpan Uptime => _clock.Elapsed;

        /// <summary>Snapshot of the most recent telemetry sample (thread-safe copy).</summary>
        public DroneTelemetry LatestTelemetry { get { lock (_telemetryLock) return _telemetry; } }

        /// <summary>Counts of received 58xx frame types this class doesn't decode, keyed by the
        /// type byte (f[1]). Populated even outside <see cref="VerboseTelemetryLogging"/> so a
        /// protocol change silently dropping data can still be noticed.</summary>
        public IReadOnlyDictionary<byte, long> UnknownFrameCounts => _unknownFrameCounts;

        /// <summary>When true, <see cref="DiagnosticLog"/> fires for every telemetry frame with the
        /// type, length, and a hex dump of whatever bytes the parser does not otherwise consume -
        /// intended for a one-off capture flight to find undecoded fields (altitude, etc.), not for
        /// normal operation.</summary>
        public bool VerboseTelemetryLogging { get; set; }

        /// <summary>Fires on receipt of any 58xx telemetry frame, off the caller's thread.</summary>
        public event Action<DroneTelemetry>? TelemetryUpdated;
        /// <summary>Raw reply line from the camera JSON channel, e.g. {"CMD":100,"RESULT":0,...}.</summary>
        public event Action<string>? CameraReplyReceived;
        public event Action<string>? StatusChanged;
        /// <summary>Only fires when <see cref="VerboseTelemetryLogging"/> is on.</summary>
        public event Action<string>? DiagnosticLog;

        public async Task ConnectAsync(string host)
        {
            Disconnect();
            _host = host;
            var ip = IPAddress.Parse(host);

            _controlUdp = new Socket(AddressFamily.InterNetwork, SocketType.Dgram, ProtocolType.Udp);
            _controlUdp.SetSocketOption(SocketOptionLevel.Socket, SocketOptionName.ReuseAddress, true);
            _controlUdp.Bind(new IPEndPoint(IPAddress.Any, LocalControlPort));
            _controlUdp.Connect(new IPEndPoint(ip, TelemetryControlPort));

            _sessionUdp = new Socket(AddressFamily.InterNetwork, SocketType.Dgram, ProtocolType.Udp);
            _sessionUdp.SetSocketOption(SocketOptionLevel.Socket, SocketOptionName.ReuseAddress, true);
            _sessionUdp.Bind(new IPEndPoint(IPAddress.Any, 0));
            _sessionUdp.Connect(new IPEndPoint(ip, SessionPort));

            _cameraTcp = new TcpClient();
            StatusChanged?.Invoke($"connecting to {host}:{CameraJsonPort}...");
            await _cameraTcp.ConnectAsync(host, CameraJsonPort);
            _cameraStream = _cameraTcp.GetStream();
            StatusChanged?.Invoke($"connected to {host}:{CameraJsonPort}");

            lock (_telemetryLock)
            {
                _telemetry = default;
                _history.Clear();
            }
            _unknownFrameCounts.Clear();
            _clock.Restart();
            _cts = new CancellationTokenSource();
            Connected = true;
            _ = ControlLoop(_cts.Token);
            _ = SessionLoop(_cts.Token);
            _ = TelemetryLoop(_cts.Token);
            _ = CameraReadLoop(_cts.Token);

            // init order observed in the phone app's own capture
            await SendCameraCommandAsync(0, "-1");
            await SendCameraCommandAsync(138, "{\"operation\":1,\"format\":\"\"}");
            await SendCameraCommandAsync(126, "{\"camera\":0}");
            await SendTimeSyncAsync();
        }

        public void Disconnect()
        {
            Connected = false;
            _gimbalFlag = 0;
            _clock.Stop();
            _cts?.Cancel(); _cts = null;
            _controlUdp?.Close(); _controlUdp = null;
            _sessionUdp?.Close(); _sessionUdp = null;
            _cameraStream?.Dispose(); _cameraStream = null;
            _cameraTcp?.Dispose(); _cameraTcp = null;
        }

        /// <param name="flag">0x40 or 0x80 while held, 0x00 to release. Which value is physically
        /// "up" vs "down" is unconfirmed - try both.</param>
        public void SetGimbal(byte flag) => _gimbalFlag = flag;

        /// <summary>CMD_IMG_RC_CAPTURE (97). Confirmed to exist in the app's CMD enum; the PARAM
        /// shape below is a best-effort guess by analogy to other camera CMDs, not live-confirmed -
        /// verify against a packet capture before depending on it.</summary>
        public Task TakePhotoAsync() => SendCameraCommandAsync(97, "{\"camera\":0}");

        /// <summary>CMD_VID_RC_START (98). See TakePhotoAsync's PARAM-shape caveat.</summary>
        public Task StartRecordingAsync() => SendCameraCommandAsync(98, "{\"camera\":0}");

        /// <summary>CMD_VID_RC_STOP (99). See TakePhotoAsync's PARAM-shape caveat.</summary>
        public Task StopRecordingAsync() => SendCameraCommandAsync(99, "{\"camera\":0}");

        /// <summary>CMD_GET_VIDEO_STATUS (100, live-confirmed). Reply arrives via
        /// CameraReplyReceived as {"CMD":100,"PARAM":{"recording":...}}.</summary>
        public Task RequestVideoStatusAsync() => SendCameraCommandAsync(100, "0");

        public async Task SendTimeSyncAsync()
        {
            var n = DateTime.Now;
            await SendCameraCommandAsync(29, $"{{\"YEAR\":{n.Year},\"MONTH\":{n.Month},\"DAY\":{n.Day}," +
                                 $"\"HOUR\":{n.Hour},\"MINUTE\":{n.Minute},\"SECOND\":{n.Second}}}");
        }

        public async Task SendCameraCommandAsync(int cmd, string paramJson)
        {
            if (_cameraStream == null) throw new InvalidOperationException("not connected");
            string msg = $"{{\"CMD\":{cmd},\"PARAM\":{paramJson}}}\n";
            await _cameraStream.WriteAsync(Encoding.ASCII.GetBytes(msg));
        }

        /// <summary>RTSP URL for the live video stream (TCP 19200). Handing this to a player
        /// (ffmpeg/mpv/VLC/etc.) is the intended way to consume the stream - decoding H.264/H.265
        /// is out of scope for this class.</summary>
        public string GetVideoStreamUrl(bool h265 = false)
        {
            if (_host == null) throw new InvalidOperationException("not connected");
            string path = h265 ? "HYSymaH265VideoSMS" : "HYSymaH264VideoSMS";
            return $"rtsp://{RtspUser}:{RtspPass}@{_host}:{VideoRtspPort}/{path}";
        }

        async Task ControlLoop(CancellationToken ct)
        {
            // Keeps the control channel alive so telemetry keeps flowing, and carries the gimbal
            // flag. Stick axes are always neutral - this class doesn't drive flight.
            var buf = new byte[21];
            buf[0] = 0x48; buf[1] = 0x00; buf[2] = 0x04; buf[3] = 0x11;
            buf[4] = 0x68; buf[5] = 0x01; buf[6] = 0x0D;
            buf[7] = buf[8] = buf[9] = buf[10] = AxisNeutral;
            buf[11] = 0x20; buf[12] = 0x18;

            try
            {
                while (!ct.IsCancellationRequested)
                {
                    buf[13] = 0x00;
                    buf[14] = _gimbalFlag;
                    buf[15] = buf[16] = buf[17] = buf[18] = buf[19] = 0x00;
                    buf[20] = Xor(buf, 5, 20);
                    try { _controlUdp?.Send(buf); } catch { }
                    await Task.Delay(50, ct);   // 20 Hz
                }
            }
            catch (OperationCanceledException) { }
        }

        async Task SessionLoop(CancellationToken ct)
        {
            var pkt = (byte[])SessionToken.Clone();
            byte ctr = SessionToken[23];
            try
            {
                while (!ct.IsCancellationRequested)
                {
                    pkt[23] = ctr++;
                    try { _sessionUdp?.Send(pkt); } catch { }
                    await Task.Delay(100, ct);   // ~10 Hz
                }
            }
            catch (OperationCanceledException) { }
        }

        static byte Xor(byte[] b, int start, int end)
        {
            byte r = 0;
            for (int i = start; i < end; i++) r ^= b[i];
            return r;
        }

        async Task TelemetryLoop(CancellationToken ct)
        {
            var buf = new byte[512];
            try
            {
                while (!ct.IsCancellationRequested && _controlUdp != null)
                {
                    int n;
                    try { n = await _controlUdp.ReceiveAsync(buf, ct); }
                    catch (OperationCanceledException) { break; }
                    catch { continue; }
                    if (n < 3 || buf[0] != 0x58) continue;
                    ParseTelemetry(buf, n);
                }
            }
            catch (OperationCanceledException) { }
        }

        void ParseTelemetry(byte[] f, int len)
        {
            byte type = f[1];
            TimeSpan now = _clock.Elapsed;
            DroneTelemetry sample;

            switch (type)
            {
                case 0x8a when len >= 11:
                    string model = Encoding.ASCII.GetString(f, 3, 8).TrimEnd('\0', ' ');
                    lock (_telemetryLock) sample = _telemetry = _telemetry with { Model = model, Timestamp = now };
                    LogUnconsumed(type, f, len, (0, 11));
                    break;

                case 0x8b when len > 14:
                    short rollRaw = BitConverter.ToInt16(f, 3);
                    short pitchRaw = BitConverter.ToInt16(f, 5);
                    short yawRaw = BitConverter.ToInt16(f, 7);
                    byte battRaw = f[11];
                    int battVal = battRaw & 0x7f;
                    int battBars = Math.Clamp(battVal / 20, 0, 4);
                    byte q = f[14];
                    int sats = (q >> 2) & 0x1f;
                    bool fix = ((q >> 7) & 1) == 1;
                    lock (_telemetryLock)
                    {
                        sample = _telemetry = _telemetry with
                        {
                            Roll = rollRaw / 100.0, Pitch = pitchRaw / 100.0, Yaw = yawRaw / 100.0,
                            BattRaw = battVal, BattBars = battBars, Sats = sats, Fix = fix, Timestamp = now
                        };
                    }
                    // Bytes 9-10 and 12-13 are never read - altitude (a barometric int16, same
                    // encoding as roll/pitch/yaw three bytes earlier) is the leading suspect.
                    LogUnconsumed(type, f, len, (0, 9), (11, 12), (14, 15));
                    break;

                case 0x8c when len >= 11:
                    int lonRaw = BitConverter.ToInt32(f, 3);
                    int latRaw = BitConverter.ToInt32(f, 7);
                    lock (_telemetryLock) sample = _telemetry = _telemetry with { Lon = lonRaw / 1e7, Lat = latRaw / 1e7, Timestamp = now };
                    // Anything past offset 10 (len > 11) is unaccounted for - a candidate for a
                    // third int32 GPS-altitude field trailing lon/lat.
                    LogUnconsumed(type, f, len, (0, 11));
                    break;

                default:
                    _unknownFrameCounts.AddOrUpdate(type, 1, (_, c) => c + 1);
                    if (VerboseTelemetryLogging)
                        DiagnosticLog?.Invoke($"[0x{type:X2} UNKNOWN] len={len} hex={Convert.ToHexString(f, 0, len)}");
                    return;
            }

            lock (_telemetryLock)
            {
                _history.Enqueue(sample);
                while (_history.Count > 0 && now - _history.Peek().Timestamp > HistoryWindow)
                    _history.Dequeue();
            }
            TelemetryUpdated?.Invoke(sample);
        }

        /// <summary>Emits, via <see cref="DiagnosticLog"/>, the hex of whatever byte ranges in a
        /// known frame the parser above does NOT read (the complement of <paramref name="consumed"/>
        /// within [0,len)). No-op unless <see cref="VerboseTelemetryLogging"/> is set.</summary>
        void LogUnconsumed(byte type, byte[] f, int len, params (int start, int end)[] consumed)
        {
            if (!VerboseTelemetryLogging) return;
            var sb = new StringBuilder($"[0x{type:X2}] len={len}");
            int cursor = 0;
            foreach (var (start, end) in consumed)
            {
                if (start > cursor)
                    sb.Append($" gap[{cursor}..{start - 1}]={Convert.ToHexString(f, cursor, start - cursor)}");
                cursor = Math.Max(cursor, end);
            }
            if (cursor < len)
                sb.Append($" gap[{cursor}..{len - 1}]={Convert.ToHexString(f, cursor, len - cursor)}");
            DiagnosticLog?.Invoke(sb.ToString());
        }

        /// <summary>Looks up (and linearly interpolates between) telemetry samples for a given
        /// <see cref="Uptime"/>-based timestamp, e.g. the receipt time of a video frame that needs a
        /// pose. Returns null only if no telemetry has arrived yet, or the request predates the
        /// oldest buffered sample (last <see cref="HistoryWindow"/> - currently 5s). Yaw wraps
        /// shortest-arc; other fields lerp normally; a field null on either side is left null rather
        /// than guessed.</summary>
        public DroneTelemetry? GetPoseAt(TimeSpan hostTime)
        {
            DroneTelemetry? prev = null, next = null;
            lock (_telemetryLock)
            {
                if (_history.Count == 0) return null;
                foreach (var s in _history)
                {
                    if (s.Timestamp <= hostTime) prev = s;
                    else { next = s; break; }
                }
            }
            if (prev == null) return next;               // request predates the buffer
            if (next == null) return prev;                // request is at/after the latest sample
            if (prev.Value.Timestamp == next.Value.Timestamp) return prev;

            double t = (hostTime - prev.Value.Timestamp).Ticks / (double)(next.Value.Timestamp - prev.Value.Timestamp).Ticks;
            return new DroneTelemetry(
                Model: next.Value.Model ?? prev.Value.Model,
                Sats: next.Value.Sats ?? prev.Value.Sats,
                Fix: next.Value.Fix ?? prev.Value.Fix,
                BattBars: next.Value.BattBars ?? prev.Value.BattBars,
                BattRaw: next.Value.BattRaw ?? prev.Value.BattRaw,
                Yaw: LerpAngleDeg(prev.Value.Yaw, next.Value.Yaw, t),
                Pitch: Lerp(prev.Value.Pitch, next.Value.Pitch, t),
                Roll: Lerp(prev.Value.Roll, next.Value.Roll, t),
                Lat: Lerp(prev.Value.Lat, next.Value.Lat, t),
                Lon: Lerp(prev.Value.Lon, next.Value.Lon, t),
                Timestamp: hostTime);
        }

        static double? Lerp(double? a, double? b, double t) =>
            a is null || b is null ? b ?? a : a + (b - a) * t;

        // Yaw is stored as a signed short/100 (docs/PROTOCOL.md), i.e. roughly [-180,180) - keep the
        // interpolated result in that same convention rather than [0,360) to match raw samples.
        static double? LerpAngleDeg(double? a, double? b, double t)
        {
            if (a is null || b is null) return b ?? a;
            double delta = ((b.Value - a.Value + 540) % 360) - 180;   // shortest arc, wraps at +-180
            double r = a.Value + delta * t;
            r = ((r + 180) % 360 + 360) % 360 - 180;
            return r;
        }

        async Task CameraReadLoop(CancellationToken ct)
        {
            var buf = new byte[4096];
            var lineBuf = new StringBuilder();
            try
            {
                while (!ct.IsCancellationRequested && _cameraStream != null)
                {
                    int n = await _cameraStream.ReadAsync(buf, ct);
                    if (n == 0) break;
                    lineBuf.Append(Encoding.ASCII.GetString(buf, 0, n));
                    // Materialize once per read rather than once per line - the old code re-stringified
                    // the whole accumulated buffer on every loop iteration to find each '\n'.
                    string pending = lineBuf.ToString();
                    int idx;
                    int consumed = 0;
                    while ((idx = pending.IndexOf('\n', consumed)) >= 0)
                    {
                        string line = pending[consumed..idx].Trim();
                        consumed = idx + 1;
                        if (line.Length > 0) CameraReplyReceived?.Invoke(line);
                    }
                    lineBuf.Clear();
                    if (consumed < pending.Length) lineBuf.Append(pending, consumed, pending.Length - consumed);
                }
            }
            catch (OperationCanceledException) { }
            catch { }
        }

        public void Dispose() => Disconnect();
    }
}
