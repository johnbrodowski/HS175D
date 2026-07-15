using Microsoft.Maui.Controls;
using Microsoft.Maui.Graphics;

namespace HS175D_MAUI
{
    /// <summary>
    /// Semi-transparent self-centering virtual stick: drag the knob within the circle, release to
    /// snap back to dead-centre. Reports both axes as 0-255 bytes (128 = centre), matching the
    /// drone's stick-value convention directly - no separate conversion needed by callers.
    ///
    /// Drawn via GraphicsView/IDrawable rather than BoxView+CornerRadius - the clipped-BoxView
    /// approach rendered as solid opaque boxes instead of blending, next to the video's native
    /// SurfaceView. Direct drawing sidesteps that entirely.
    /// </summary>
    public partial class Joystick : ContentView
    {
        const float Radius = 68;
        const float KnobRadius = 26;
        const float MaxTravel = Radius - KnobRadius;

        readonly JoystickDrawable _drawable = new();

        /// <summary>x, y as 0-255, 128 = centre. Fires continuously while dragging and once more
        /// (with 128,128) when released.</summary>
        public event Action<byte, byte>? ValueChanged;

        public Joystick()
        {
            InitializeComponent();
            Canvas.Drawable = _drawable;
            var pan = new PanGestureRecognizer();
            pan.PanUpdated += OnPanUpdated;
            Canvas.GestureRecognizers.Add(pan);
        }

        void OnPanUpdated(object? sender, PanUpdatedEventArgs e)
        {
            switch (e.StatusType)
            {
                case GestureStatus.Running:
                    double x = e.TotalX, y = e.TotalY;
                    double dist = Math.Sqrt(x * x + y * y);
                    if (dist > MaxTravel)
                    {
                        double scale = MaxTravel / dist;
                        x *= scale; y *= scale;
                    }
                    SetKnob((float)x, (float)y);
                    Report(x, y);
                    break;

                case GestureStatus.Completed:
                case GestureStatus.Canceled:
                    SetKnob(0, 0);
                    Report(0, 0);
                    break;
            }
        }

        void SetKnob(float x, float y)
        {
            _drawable.KnobX = x;
            _drawable.KnobY = y;
            Canvas.Invalidate();
        }

        void Report(double x, double y)
        {
            // screen-down is positive y, but "up" should mean a higher stick value, hence the minus.
            byte bx = (byte)Math.Clamp(128 + x / MaxTravel * 127, 0, 255);
            byte by = (byte)Math.Clamp(128 - y / MaxTravel * 127, 0, 255);
            ValueChanged?.Invoke(bx, by);
        }

        /// <summary>0-1 opacity of the outer ring / knob, independently adjustable.</summary>
        public double RingOpacity
        {
            get => _drawable.RingAlpha;
            set { _drawable.RingAlpha = (float)value; Canvas.Invalidate(); }
        }
        public double KnobOpacity
        {
            get => _drawable.KnobAlpha;
            set { _drawable.KnobAlpha = (float)value; Canvas.Invalidate(); }
        }

        sealed class JoystickDrawable : IDrawable
        {
            public float KnobX, KnobY;
            public float RingAlpha = 0.15f;
            public float KnobAlpha = 0.55f;

            public void Draw(ICanvas canvas, RectF bounds)
            {
                float cx = bounds.Width / 2, cy = bounds.Height / 2;
                canvas.FillColor = new Color(1, 1, 1, RingAlpha);
                canvas.FillCircle(cx, cy, Radius);
                canvas.FillColor = new Color(1, 1, 1, KnobAlpha);
                canvas.FillCircle(cx + KnobX, cy + KnobY, KnobRadius);
            }
        }
    }
}
