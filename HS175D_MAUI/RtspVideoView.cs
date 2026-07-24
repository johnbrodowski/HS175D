namespace HS175D_MAUI
{
    /// <summary>
    /// Cross-platform-shaped wrapper around alexeyvasilyev/rtsp-client-android's RtspSurfaceView
    /// (see RtspClientBinding/) - a low-latency RTSP client that renders H.264 frames straight off
    /// MediaCodec with no read-ahead buffering, unlike LibVLCSharp's ~1s-tuned-best-case pipeline.
    /// Only implemented on Android (RtspVideoViewHandler.cs under Platforms/Android/) since the
    /// underlying bindings project is Android-only; on other platforms this control has no handler
    /// registered and is simply never rendered (DronePage still uses LibVLC's VideoView there).
    /// </summary>
    public class RtspVideoView : View
    {
        public event EventHandler? Connecting;
        public event EventHandler? Connected;
        public event EventHandler? Disconnected;
        public event EventHandler? FailedUnauthorized;
        public event EventHandler<string?>? Failed;
        public event EventHandler? FirstFrameRendered;

        internal void NotifyConnecting() => Connecting?.Invoke(this, EventArgs.Empty);
        internal void NotifyConnected() => Connected?.Invoke(this, EventArgs.Empty);
        internal void NotifyDisconnected() => Disconnected?.Invoke(this, EventArgs.Empty);
        internal void NotifyFailedUnauthorized() => FailedUnauthorized?.Invoke(this, EventArgs.Empty);
        internal void NotifyFailed(string? message) => Failed?.Invoke(this, message);
        internal void NotifyFirstFrameRendered() => FirstFrameRendered?.Invoke(this, EventArgs.Empty);

        /// <summary>Starts (or restarts) the stream at the given rtsp:// URL. Credentials are
        /// separate params, not embedded in the URL, matching the native Init() signature.</summary>
        public void Play(string url, string? username = null, string? password = null)
        {
            _url = url; _username = username; _password = password;
            Handler?.Invoke(nameof(Play));
        }

        public void Stop() => Handler?.Invoke(nameof(Stop));

        // Read by the handler when it processes the Play/Stop commands - plain fields rather than
        // BindableProperty since these are imperative one-shot commands, not declarative state.
        string? _url, _username, _password;
        internal string? PendingUrl => _url;
        internal string? PendingUsername => _username;
        internal string? PendingPassword => _password;
    }
}
