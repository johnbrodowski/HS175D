using Microsoft.Extensions.Logging;
using LibVLCSharp.MAUI;

namespace HS175D_MAUI
{
    public static class MauiProgram
    {
        public static MauiApp CreateMauiApp()
        {
            var builder = MauiApp.CreateBuilder();
            builder
                .UseMauiApp<App>()
                .UseLibVLCSharp()
                .ConfigureFonts(fonts =>
                {
                    fonts.AddFont("OpenSans-Regular.ttf", "OpenSansRegular");
                    fonts.AddFont("OpenSans-Semibold.ttf", "OpenSansSemibold");
                })
#if ANDROID
                .ConfigureMauiHandlers(handlers =>
                {
                    handlers.AddHandler<RtspVideoView, RtspVideoViewHandler>();
                })
#endif
                ;

#if DEBUG
    		builder.Logging.AddDebug();
#endif

            return builder.Build();
        }
    }
}
