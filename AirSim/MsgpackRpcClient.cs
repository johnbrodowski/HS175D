using System.Buffers;
using System.Net.Sockets;
using MessagePack;

namespace HS175D.AirSim
{
    /// <summary>Thrown when AirSim's RPC server returns a non-nil error slot for a call.</summary>
    public sealed class AirSimRpcException : Exception
    {
        public AirSimRpcException(string message) : base(message) { }
    }

    /// <summary>Writes a call's params array. Takes the writer by ref because MessagePackWriter is
    /// a mutable struct - a plain Action&lt;MessagePackWriter&gt; would only ever mutate a copy.</summary>
    public delegate void WriteParamsAction(ref MessagePackWriter writer);

    /// <summary>
    /// Talks rpclib's wire protocol directly - AirSim's RpcLibServerBase is built straight on
    /// rpclib (https://github.com/rpclib/rpclib), which implements the standard msgpack-rpc spec:
    /// request = [0, msgid, method, params[]], response = [1, msgid, error, result]. There is no
    /// official C#/.NET client for AirSim, so every call site (AirSimMultirotorClient) and every
    /// struct's field layout was pulled directly from AirSim's own C++ source (the local checkout
    /// at ../AirSim/AirLib/include/{api,vehicles/multirotor/api}/*.hpp) rather than guessed - in
    /// particular every struct uses MSGPACK_DEFINE_MAP (map-of-fieldname, not positional array),
    /// which is why requests are built as string-keyed maps below and responses are decoded via
    /// MessagePack's typeless object graph (Dictionary&lt;object,object&gt; for maps) rather than
    /// a schema, so field order never matters and unrelated fields are simply ignored.
    ///
    /// One call is ever in flight at a time (serialized via a lock) - this is a control-panel
    /// client, not a high-throughput binding, so a single blocking round trip per call keeps the
    /// framing trivial: read exactly one complete msgpack value per response, no interleaving.
    /// </summary>
    public sealed class MsgpackRpcClient : IDisposable
    {
        TcpClient? _tcp;
        NetworkStream? _stream;
        uint _nextMsgId;
        readonly SemaphoreSlim _callLock = new(1, 1);
        readonly byte[] _readBuf = new byte[64 * 1024];
        byte[] _acc = Array.Empty<byte>();

        public bool Connected => _tcp?.Connected == true;

        public void Connect(string host, int port = 41451, int timeoutMs = 3000)
        {
            Disconnect();
            _tcp = new TcpClient();
            if (!_tcp.ConnectAsync(host, port).Wait(timeoutMs))
            {
                Disconnect();
                throw new TimeoutException($"AirSim RPC connect to {host}:{port} timed out");
            }
            _stream = _tcp.GetStream();
            // Without this, a response that never arrives (server hiccup, wrong port answering with
            // something else, etc.) blocks Read() forever - the caller (e.g. the UI thread on
            // Connect-click) hangs indefinitely instead of getting a clean error.
            _stream.ReadTimeout = _stream.WriteTimeout = 5000;
            _nextMsgId = 0;
            _acc = Array.Empty<byte>();
        }

        public void Disconnect()
        {
            try { _stream?.Dispose(); } catch { }
            try { _tcp?.Dispose(); } catch { }
            _stream = null; _tcp = null;
            _acc = Array.Empty<byte>();
        }

        /// <summary>Invokes an rpclib method. <paramref name="writeParams"/> must write exactly the
        /// method's params array (WriteArrayHeader(n) followed by n values). <paramref name="timeoutMs"/>
        /// overrides the default 5s read timeout - takeoff/land/hover legitimately take longer than
        /// that server-side (they block until the manoeuvre finishes or their own timeoutSec param
        /// elapses), so callers of those must pass a longer budget or a real landing gets cut off
        /// client-side mid-descent even though AirSim is still working correctly. Safe to change
        /// per-call since only one Call() runs at a time (_callLock). Returns the decoded result
        /// (bool/long/double/string/object[]/IDictionary&lt;object,object&gt;/null).</summary>
        public object? Call(string method, WriteParamsAction writeParams, int timeoutMs = 5000)
        {
            if (_stream == null) throw new InvalidOperationException("AirSim RPC: not connected");

            _callLock.Wait();
            try
            {
                _stream.ReadTimeout = timeoutMs;
                uint msgId = _nextMsgId++;

                var buffer = new ArrayBufferWriter<byte>();
                var writer = new MessagePackWriter(buffer);
                writer.WriteArrayHeader(4);
                writer.Write(0);   // msgpack-rpc request type
                writer.Write(msgId);
                writer.Write(method);
                // MessagePackWriter is an ordinary mutable struct (not a ref struct) in this
                // MessagePack version - passing it by value into a plain Action<MessagePackWriter>
                // would hand the callback a throwaway COPY, silently discarding every write it
                // makes. The params array would then never actually be serialized even though the
                // header above already promised 4 elements, producing a truncated request that
                // AirSim's server waits forever to finish receiving. Must be passed by ref.
                writeParams(ref writer);
                writer.Flush();

                _stream.Write(buffer.WrittenSpan);

                return ReadResponse(msgId);
            }
            finally { _callLock.Release(); }
        }

        object? ReadResponse(uint expectedMsgId)
        {
            while (true)
            {
                if (_acc.Length > 0 && TryTakeFrame(out uint msgId, out object? error, out object? result))
                {
                    if (msgId != expectedMsgId) continue;   // shouldn't happen (calls are serialized), but don't hang on it
                    if (error != null) throw new AirSimRpcException(Describe(error));
                    return result;
                }

                int n = _stream!.Read(_readBuf, 0, _readBuf.Length);
                if (n <= 0) throw new IOException("AirSim RPC connection closed");
                int oldLen = _acc.Length;
                Array.Resize(ref _acc, oldLen + n);
                Array.Copy(_readBuf, 0, _acc, oldLen, n);
            }
        }

        bool TryTakeFrame(out uint msgId, out object? error, out object? result)
        {
            msgId = 0; error = null; result = null;

            var probe = new MessagePackReader(new ReadOnlySequence<byte>(_acc));
            try { probe.Skip(); }
            catch (EndOfStreamException) { return false; }   // incomplete frame - need more bytes
            int frameLen = checked((int)probe.Consumed);

            var reader = new MessagePackReader(new ReadOnlySequence<byte>(_acc, 0, frameLen));
            reader.ReadArrayHeader();       // 4: [type, msgid, error, result]
            reader.ReadInt32();             // type == 1 (response) - rpclib never sends us a request
            msgId = reader.ReadUInt32();
            error = reader.TryReadNil() ? null : MessagePackSerializer.Deserialize<object>(ref reader);
            result = MessagePackSerializer.Deserialize<object>(ref reader);

            var leftover = _acc.Length - frameLen;
            if (leftover > 0) Array.Copy(_acc, frameLen, _acc, 0, leftover);
            Array.Resize(ref _acc, leftover);

            return true;
        }

        static string Describe(object error) => error switch
        {
            string s => s,
            IDictionary<object, object> m => string.Join(", ", m.Select(kv => $"{kv.Key}={kv.Value}")),
            _ => error.ToString() ?? "unknown AirSim RPC error"
        };

        public void Dispose() => Disconnect();
    }
}
