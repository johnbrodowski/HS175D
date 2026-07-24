using Com.Alexvas.Rtsp.Widget;
using Microsoft.Maui.Handlers;

namespace HS175D_MAUI
{
    /// <summary>
    /// Hosts alexeyvasilyev/rtsp-client-android's RtspSurfaceView as the platform view behind
    /// RtspVideoView.cs. Play/Stop are imperative commands (not declarative properties) since they
    /// map directly onto the native Init()+Start()/Stop() calls - there's no meaningful "current
    /// state" to diff against on every property update the way a normal bindable property would.
    /// </summary>
    public class RtspVideoViewHandler : ViewHandler<RtspVideoView, RtspSurfaceView>
    {
        public static readonly IPropertyMapper<RtspVideoView, RtspVideoViewHandler> Mapper =
            new PropertyMapper<RtspVideoView, RtspVideoViewHandler>(ViewHandler.ViewMapper);

        public static readonly CommandMapper<RtspVideoView, RtspVideoViewHandler> Commands =
            new(ViewHandler.ViewCommandMapper)
            {
                [nameof(RtspVideoView.Play)] = MapPlay,
                [nameof(RtspVideoView.Stop)] = MapStop,
            };

        public RtspVideoViewHandler() : base(Mapper, Commands) { }

        StatusListener? _listener;

        protected override RtspSurfaceView CreatePlatformView()
        {
            var view = new RtspSurfaceView(MauiContext!.Context!);
            _listener = new StatusListener(VirtualView);
            view.SetStatusListener(_listener);
            return view;
        }

        protected override void DisconnectHandler(RtspSurfaceView platformView)
        {
            try { platformView.Stop(); } catch { }
            try { platformView.SetStatusListener(null); } catch { }
            _listener = null;
            base.DisconnectHandler(platformView);
        }

        static void MapPlay(RtspVideoViewHandler handler, RtspVideoView view, object? args)
        {
            string? url = view.PendingUrl;
            if (string.IsNullOrEmpty(url)) return;
            var uri = Android.Net.Uri.Parse(url);
            if (uri == null) return;   // Parse() returns null for a malformed URL
            // Stop first: Init()+Start() on an already-started view is how this library also
            // implements its own "reconnect" (see RtspVideoView.Play doc comment) - matches the
            // pattern DronePage.xaml.cs already uses for the LibVLC engine's auto-reconnect.
            try { handler.PlatformView.Stop(); } catch { }
            handler.PlatformView.Init(uri, view.PendingUsername, view.PendingPassword, null, null);
            handler.PlatformView.Start(requestVideo: true, requestAudio: false, requestApplication: false);
        }

        static void MapStop(RtspVideoViewHandler handler, RtspVideoView view, object? args)
        {
            try { handler.PlatformView.Stop(); } catch { }
        }

        // Kotlin default-interface-method callbacks - only the ones DronePage actually cares about
        // are wired to RtspVideoView events; the rest are explicit no-ops so JNI dispatch still
        // routes through this listener instance rather than silently falling through.
        sealed class StatusListener : Java.Lang.Object, IRtspStatusListener
        {
            readonly WeakReference<RtspVideoView> _view;
            public StatusListener(RtspVideoView view) => _view = new WeakReference<RtspVideoView>(view);

            public void OnRtspStatusConnecting() => Post(v => v.NotifyConnecting());
            public void OnRtspStatusConnected() => Post(v => v.NotifyConnected());
            public void OnRtspStatusDisconnecting() { }
            public void OnRtspStatusDisconnected() => Post(v => v.NotifyDisconnected());
            public void OnRtspStatusFailedUnauthorized() => Post(v => v.NotifyFailedUnauthorized());
            public void OnRtspStatusFailed(string? message) => Post(v => v.NotifyFailed(message));
            public void OnRtspFirstFrameRendered() => Post(v => v.NotifyFirstFrameRendered());
            public void OnRtspFrameSizeChanged(int width, int height) { }

            void Post(Action<RtspVideoView> action)
            {
                if (_view.TryGetTarget(out var v))
                    MainThread.BeginInvokeOnMainThread(() => action(v));
            }
        }
    }
}
