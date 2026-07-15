using System.Net;
using System.Net.Sockets;
using System.Threading;

namespace HS175D_MAUI
{
    /// <summary>
    /// UDP control channel to the drone - same wire format as the WinForms app's MakeStickBuf/
    /// Session23333Loop (see Form1.cs), reimplemented here rather than shared since the two apps
    /// don't share a project yet. See docs/PROTOCOL.md for the byte-level writeup.
    ///
    /// Frame (21 bytes): 48 00 04 11 | 68 01 0D roll pitch thr yaw 20 18 (tail x7) XOR
    /// roll/pitch/throttle/yaw centre at 0x80 (neutral/hold). tail[0]=discrete command byte,
    /// tail[1]=gimbal/cal flag (0x40/0x80 = gimbal tilt while held, 0x00 = released).
    /// Checksum = XOR of bytes [5..19] inclusive.
    ///
    /// A second UDP stream replays a captured 23333 "session" token (the drone does not
    /// hard-validate its contents, only that *something* arrives ~10Hz) - without it the drone
    /// ignores the stick stream entirely.
    /// </summary>
    /// <summary>Decoded telemetry snapshot - fields are individually optional (null until that
    /// frame type has arrived at least once). Byte offsets bench-confirmed against this exact
    /// airframe earlier in this project (see docs/PROTOCOL.md and Form1.cs's ParseTelemetry).</summary>
    public readonly record struct DroneTelemetry(
        string? Model, int? Sats, bool? Fix, int? BattBars, int? BattRaw,
        double? Yaw, double? Pitch, double? Roll, double? Lat, double? Lon);

    public sealed class DroneControl : IDisposable
    {
        const int ControlPort = 19798;
        const int LocalControlPort = 9961;   // must bind this exact port or telemetry is starved
        const int SessionPort = 23333;
        const byte AxisNeutral = 0x80;

        static readonly byte[] SessionToken = Convert.FromHexString(
            "52001dad2f12da724c454044074af7608455c00000504383fe3a6a0000000000");

        Socket? _control;
        Socket? _session;
        CancellationTokenSource? _cts;

        volatile byte _gimbalFlag;   // 0x00 idle, 0x40/0x80 while a gimbal button is held
        volatile byte _tailFlag;     // payload[8] (buf[15]) pulse value - photo/video-flag candidates
        long _tailFlagDeadlineMs;    // accessed via Interlocked - volatile long isn't legal in C#

        // Flight axes - only reach the drone while Armed is true (Form1.cs's exact safety gate: while
        // disarmed the working app sends no live stick values at all, so a leftover slider position can
        // never reach the drone). Gimbal stays independent of this gate - it already works without one.
        volatile bool _armed;
        volatile byte _throttle = AxisNeutral, _yaw = AxisNeutral, _pitch = AxisNeutral, _roll = AxisNeutral;

        public bool Connected { get; private set; }

        DroneTelemetry _tel;
        /// <summary>Fires on receipt of any 58xx telemetry frame, off the UI thread - marshal
        /// yourself before touching UI controls.</summary>
        public event Action<DroneTelemetry>? TelemetryUpdated;

        public void Connect(string host)
        {
            Disconnect();
            var ip = IPAddress.Parse(host);

            _control = new Socket(AddressFamily.InterNetwork, SocketType.Dgram, ProtocolType.Udp);
            _control.SetSocketOption(SocketOptionLevel.Socket, SocketOptionName.ReuseAddress, true);
            _control.Bind(new IPEndPoint(IPAddress.Any, LocalControlPort));
            _control.Connect(new IPEndPoint(ip, ControlPort));

            _session = new Socket(AddressFamily.InterNetwork, SocketType.Dgram, ProtocolType.Udp);
            _session.SetSocketOption(SocketOptionLevel.Socket, SocketOptionName.ReuseAddress, true);
            _session.Bind(new IPEndPoint(IPAddress.Any, 0));
            _session.Connect(new IPEndPoint(ip, SessionPort));

            _tel = default;
            _cts = new CancellationTokenSource();
            Connected = true;
            _ = ControlLoop(_cts.Token);
            _ = SessionLoop(_cts.Token);
            _ = TelemetryLoop(_cts.Token);
        }

        public void Disconnect()
        {
            Connected = false;
            _gimbalFlag = 0;
            _armed = false;
            _throttle = _yaw = _pitch = _roll = AxisNeutral;
            _cts?.Cancel(); _cts = null;
            _control?.Close(); _control = null;
            _session?.Close(); _session = null;
        }

        /// <param name="flag">0x40 or 0x80 while held, 0x00 to release. Which value is
        /// physically "up" vs "down" is unconfirmed (docs/PROTOCOL.md) - try both.</param>
        public void SetGimbal(byte flag) => _gimbalFlag = flag;

        /// <summary>SAFETY GATE, matches Form1.cs's "Enable flight commands" checkbox exactly: while
        /// false, ControlLoop forces the wire frame's axes to neutral every tick no matter what the
        /// stored slider values are - disarming always wins immediately. The stored values themselves
        /// are left alone so re-arming doesn't lose slider position, same as the WinForms app.</summary>
        public void SetArmed(bool armed) => _armed = armed;

        /// <summary>0-255, centre/idle 128. On this airframe throttle is a climb-RATE request that
        /// self-centres to 128=HOLD, not a raw-power stick (docs/PROTOCOL.md) - the physical arm
        /// gesture is raising this past ~240 then releasing back to 128, same as the WinForms app.
        /// Matches Form1.cs: the slider value is always stored, whether armed or not - ControlLoop
        /// is what decides whether it actually reaches the drone, so re-arming doesn't lose position.</summary>
        public void SetThrottle(byte v) => _throttle = v;
        public void SetYaw(byte v) => _yaw = v;
        public void SetPitch(byte v) => _pitch = v;
        public void SetRoll(byte v) => _roll = v;

        /// <summary>Pulse payload[8]=0x01 for ~1.2s, matching Form1.cs's BtnPhoto_Click
        /// (PulseCommand(8, 0x01, false, "Photo?")) exactly - the only implemented photo path in the
        /// working app, unconfirmed but real. No JSON-based photo command was ever wired up there.</summary>
        public void PulsePhoto()
        {
            _tailFlag = 0x01;
            Interlocked.Exchange(ref _tailFlagDeadlineMs, Environment.TickCount64 + 1200);
        }

        async Task ControlLoop(CancellationToken ct)
        {
            var buf = new byte[21];
            buf[0] = 0x48; buf[1] = 0x00; buf[2] = 0x04; buf[3] = 0x11;
            buf[4] = 0x68; buf[5] = 0x01; buf[6] = 0x0D;
            buf[11] = 0x20; buf[12] = 0x18;

            try
            {
                while (!ct.IsCancellationRequested)
                {
                    // SAFETY GATE: axes only carry live values while armed, matching Form1.cs's
                    // ControlLoopThread exactly (disarmed => neutral goes out, never a stale slider
                    // position). Gimbal/photo stay independent - they already work without an arm gate.
                    bool armed = _armed;
                    buf[7] = armed ? _roll : AxisNeutral;
                    buf[8] = armed ? _pitch : AxisNeutral;
                    buf[9] = armed ? _throttle : AxisNeutral;
                    buf[10] = armed ? _yaw : AxisNeutral;
                    buf[13] = 0x00;          // discrete command byte - unused here
                    buf[14] = _gimbalFlag;    // gimbal tilt flag
                    buf[15] = Environment.TickCount64 < Interlocked.Read(ref _tailFlagDeadlineMs) ? _tailFlag : (byte)0x00;
                    buf[16] = buf[17] = buf[18] = buf[19] = 0x00;
                    buf[20] = Xor(buf, 5, 20);
                    try { _control?.Send(buf); } catch { }
                    await Task.Delay(50, ct);   // 20 Hz - plenty for gimbal, well under the drone's ~66Hz drain rate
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
                    try { _session?.Send(pkt); } catch { }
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

        // Telemetry (58 xx family) rides back on the same connected UDP socket, to the same local
        // port 9961 the control frames go out from - matches Form1.cs's ParseTelemetry exactly.
        async Task TelemetryLoop(CancellationToken ct)
        {
            var buf = new byte[512];
            try
            {
                while (!ct.IsCancellationRequested && _control != null)
                {
                    int n;
                    try { n = await _control.ReceiveAsync(buf, ct); }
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
            switch (f[1])
            {
                case 0x8a when len >= 11:
                    string model = System.Text.Encoding.ASCII.GetString(f, 3, 8).TrimEnd('\0', ' ');
                    _tel = _tel with { Model = model };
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
                    _tel = _tel with
                    {
                        Roll = rollRaw / 100.0, Pitch = pitchRaw / 100.0, Yaw = yawRaw / 100.0,
                        BattRaw = battVal, BattBars = battBars, Sats = sats, Fix = fix
                    };
                    break;

                case 0x8c when len >= 11:
                    int lonRaw = BitConverter.ToInt32(f, 3);
                    int latRaw = BitConverter.ToInt32(f, 7);
                    _tel = _tel with { Lon = lonRaw / 1e7, Lat = latRaw / 1e7 };
                    break;

                default: return;
            }
            TelemetryUpdated?.Invoke(_tel);
        }

        public void Dispose() => Disconnect();
    }
}
