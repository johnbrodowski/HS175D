using Android.App;
using Android.Content.PM;
using Android.OS;
using Android.Views;

namespace HS175D_MAUI
{
    [Activity(Theme = "@style/Maui.SplashTheme", MainLauncher = true, LaunchMode = LaunchMode.SingleTop, ConfigurationChanges = ConfigChanges.ScreenSize | ConfigChanges.Orientation | ConfigChanges.UiMode | ConfigChanges.ScreenLayout | ConfigChanges.SmallestScreenSize | ConfigChanges.Density)]
    public class MainActivity : MauiAppCompatActivity
    {
        protected override void OnCreate(Bundle? savedInstanceState)
        {
            base.OnCreate(savedInstanceState);
            HideSystemBars();
        }

        // System bars auto-reappear on focus changes (task switch, dialogs, etc.) - reassert
        // immersive mode whenever focus returns instead of only once at startup.
        public override void OnWindowFocusChanged(bool hasFocus)
        {
            base.OnWindowFocusChanged(hasFocus);
            if (hasFocus) HideSystemBars();
        }

        void HideSystemBars() => Apply(Window);

        // Public/static so pages can re-assert immersive mode themselves (e.g. DronePage.OnAppearing)
        // - pushing a modal page apparently resets the system bars in a way OnWindowFocusChanged
        // doesn't catch, most likely the video SurfaceView requesting its own window layout pass.
        public static void ApplyImmersiveMode() => Apply(Microsoft.Maui.ApplicationModel.Platform.CurrentActivity?.Window);

        static void Apply(Android.Views.Window? window)
        {
            if (window == null) return;
            if (OperatingSystem.IsAndroidVersionAtLeast(30))
            {
                window.SetDecorFitsSystemWindows(false);
                var controller = window.InsetsController;
                if (controller != null)
                {
                    controller.Hide(WindowInsets.Type.SystemBars());
                    controller.SystemBarsBehavior = (int)WindowInsetsControllerBehavior.ShowTransientBarsBySwipe;
                }
            }
            else
            {
#pragma warning disable CA1422
                window.DecorView.SystemUiVisibility = (StatusBarVisibility)(
                    SystemUiFlags.ImmersiveSticky | SystemUiFlags.HideNavigation | SystemUiFlags.Fullscreen |
                    SystemUiFlags.LayoutStable | SystemUiFlags.LayoutHideNavigation | SystemUiFlags.LayoutFullscreen);
#pragma warning restore CA1422
            }
        }
    }
}
