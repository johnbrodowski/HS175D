using System.Windows.Controls;
using System.Windows.Shapes;
using WpfPoint = System.Windows.Point;
using WpfMouseEventArgs = System.Windows.Input.MouseEventArgs;
using WpfMouseButtonEventArgs = System.Windows.Input.MouseButtonEventArgs;
using WpfColor = System.Windows.Media.Color;
using WpfBrushes = System.Windows.Media.Brushes;
using WpfSolidColorBrush = System.Windows.Media.SolidColorBrush;
using WpfRectangle = System.Windows.Shapes.Rectangle;
using DrawingPointF = System.Drawing.PointF;
using DrawingRectangle = System.Drawing.Rectangle;
using DrawingSize = System.Drawing.Size;

namespace HS175D.StreetView
{
    /// <summary>
    /// WPF-native overlay for AirSimStreetForm's embedded Street View: two self-centering joystick
    /// widgets plus Detect-box and Lines-edge overlays, composited directly on top of the live
    /// PanoramaViewer by WPF's own compositor - no capture/re-render step, so this is exactly as sharp
    /// as the Viewport3D underneath it. Exists specifically because a transparent WinForms Control
    /// overlaid on a sibling video surface does NOT composite correctly (see JoystickState.cs's own
    /// doc comment - .NET's control double-buffering paints to an off-screen buffer that isn't seeded
    /// with what's behind it, so "transparent" just shows garbage). WPF has no such limitation: this
    /// Canvas sits alongside PanoramaViewer in the same Grid (see StreetViewPanel), and WPF's retained-
    /// mode compositor blends overlapping elements correctly by design.
    ///
    /// Stick drag mechanics mirror JoystickState.cs's own convention (relative drag from wherever the
    /// knob currently sits, not click-to-position; snaps back to centre on release) but reports
    /// normalized -1..1 doubles instead of 0-255 bytes, since that's what AirSimStreetForm's
    /// _pitch/_roll-style stick consumption already expects.
    /// </summary>
    public sealed class StreetHud : Canvas
    {
        const double Radius = 55, KnobRadius = 22, MaxTravel = Radius - KnobRadius, EdgeMargin = 40;

        static Ellipse MakeRing() => new()
        {
            Width = Radius * 2, Height = Radius * 2,
            Fill = new WpfSolidColorBrush(WpfColor.FromArgb(70, 201, 209, 217)),
            Stroke = new WpfSolidColorBrush(WpfColor.FromArgb(120, 201, 209, 217)),
            StrokeThickness = 1.5,
            IsHitTestVisible = false,
        };

        static Ellipse MakeKnob() => new()
        {
            Width = KnobRadius * 2, Height = KnobRadius * 2,
            Fill = new WpfSolidColorBrush(WpfColor.FromArgb(220, 34, 211, 238)),
            IsHitTestVisible = false,
        };

        readonly Ellipse _leftRing = MakeRing(), _leftKnob = MakeKnob();
        readonly Ellipse _rightRing = MakeRing(), _rightKnob = MakeKnob();
        readonly Canvas _lineLayer = new();
        readonly Canvas _detectLayer = new();

        WpfPoint _leftCenter, _rightCenter;
        double _leftOffX, _leftOffY, _rightOffY, _rightOffX;   // pixel offset from each stick's own centre

        /// <summary>Normalized -1..1, 0 = centred. X positive = right, Y positive = pushed away from
        /// the user (up on screen) - matches JoystickState.SetVisualPosition's own ny convention.</summary>
        public double LeftX { get; private set; }
        public double LeftY { get; private set; }
        public double RightX { get; private set; }
        public double RightY { get; private set; }

        bool _draggingLeft, _draggingRight;
        WpfPoint _dragAnchorCursor;
        double _dragAnchorOffX, _dragAnchorOffY;

        public StreetHud()
        {
            // Non-null Background (even fully transparent) is what makes WPF hit-test the whole
            // Canvas area, not just where child shapes actually paint - unrelated to (and unaffected
            // by) the WinForms transparent-compositing problem described above, since this is purely
            // about WPF's OWN hit-testing rules within its own visual tree.
            Background = WpfBrushes.Transparent;

            Children.Add(_lineLayer);
            Children.Add(_detectLayer);
            Children.Add(_leftRing);
            Children.Add(_leftKnob);
            Children.Add(_rightRing);
            Children.Add(_rightKnob);

            SizeChanged += (s, e) => LayoutSticks();
            LayoutSticks();

            MouseLeftButtonDown += OnMouseDown;
            MouseMove += OnMouseMove;
            MouseLeftButtonUp += OnMouseUp;
            MouseLeave += (s, e) => EndDrag();
        }

        void LayoutSticks()
        {
            _leftCenter = new WpfPoint(EdgeMargin + Radius, Math.Max(Radius, ActualHeight - EdgeMargin - Radius));
            _rightCenter = new WpfPoint(Math.Max(Radius, ActualWidth - EdgeMargin - Radius), Math.Max(Radius, ActualHeight - EdgeMargin - Radius));
            SetLeft(_leftRing, _leftCenter.X - Radius); SetTop(_leftRing, _leftCenter.Y - Radius);
            SetLeft(_rightRing, _rightCenter.X - Radius); SetTop(_rightRing, _rightCenter.Y - Radius);
            PositionKnob(_leftKnob, _leftCenter, _leftOffX, _leftOffY);
            PositionKnob(_rightKnob, _rightCenter, _rightOffX, _rightOffY);
        }

        static void PositionKnob(Ellipse knob, WpfPoint center, double offX, double offY)
        {
            SetLeft(knob, center.X + offX - KnobRadius);
            SetTop(knob, center.Y + offY - KnobRadius);
        }

        void OnMouseDown(object sender, WpfMouseButtonEventArgs e)
        {
            WpfPoint p = e.GetPosition(this);
            bool hitLeft = Dist(p, _leftCenter) <= Radius;
            bool hitRight = !hitLeft && Dist(p, _rightCenter) <= Radius;
            if (!hitLeft && !hitRight) return;

            _draggingLeft = hitLeft;
            _draggingRight = hitRight;
            _dragAnchorCursor = p;
            _dragAnchorOffX = hitLeft ? _leftOffX : _rightOffX;
            _dragAnchorOffY = hitLeft ? _leftOffY : _rightOffY;
            CaptureMouse();
        }

        void OnMouseMove(object sender, WpfMouseEventArgs e)
        {
            if (!_draggingLeft && !_draggingRight) return;
            WpfPoint p = e.GetPosition(this);
            double dx = _dragAnchorOffX + (p.X - _dragAnchorCursor.X);
            double dy = _dragAnchorOffY + (p.Y - _dragAnchorCursor.Y);
            double dist = Math.Sqrt(dx * dx + dy * dy);
            if (dist > MaxTravel) { double scale = MaxTravel / dist; dx *= scale; dy *= scale; }

            if (_draggingLeft)
            {
                _leftOffX = dx; _leftOffY = dy;
                LeftX = dx / MaxTravel; LeftY = -dy / MaxTravel;   // screen-down positive -> up positive
                PositionKnob(_leftKnob, _leftCenter, _leftOffX, _leftOffY);
            }
            else
            {
                _rightOffX = dx; _rightOffY = dy;
                RightX = dx / MaxTravel; RightY = -dy / MaxTravel;
                PositionKnob(_rightKnob, _rightCenter, _rightOffX, _rightOffY);
            }
        }

        void OnMouseUp(object sender, WpfMouseButtonEventArgs e) => EndDrag();

        void EndDrag()
        {
            if (!_draggingLeft && !_draggingRight) return;
            if (_draggingLeft) { _leftOffX = _leftOffY = 0; LeftX = LeftY = 0; PositionKnob(_leftKnob, _leftCenter, 0, 0); }
            if (_draggingRight) { _rightOffX = _rightOffY = 0; RightX = RightY = 0; PositionKnob(_rightKnob, _rightCenter, 0, 0); }
            _draggingLeft = _draggingRight = false;
            ReleaseMouseCapture();
        }

        static double Dist(WpfPoint a, WpfPoint b) => Math.Sqrt(Math.Pow(a.X - b.X, 2) + Math.Pow(a.Y - b.Y, 2));

        // Same source-size-to-display aspect-fit ("letterbox") mapping AirSimStreetForm's own
        // DrawDetections/DrawLines use for the AirSim feed, so placement accuracy matches exactly -
        // just producing WPF shapes instead of GDI+ draw calls.
        static (float scale, float padX, float padY) FitMapping(DrawingSize src, double dstW, double dstH)
        {
            if (src.Width <= 0 || src.Height <= 0 || dstW <= 0 || dstH <= 0) return (0, 0, 0);
            float srcAspect = (float)src.Width / src.Height;
            float dstAspect = (float)(dstW / dstH);
            float scale, padX = 0, padY = 0;
            if (srcAspect > dstAspect) { scale = (float)(dstW / src.Width); padY = (float)((dstH - src.Height * scale) / 2); }
            else { scale = (float)(dstH / src.Height); padX = (float)((dstW - src.Width * scale) / 2); }
            return (scale, padX, padY);
        }

        public void SetDetections(IReadOnlyList<(string Label, DrawingRectangle Box, float Confidence)> detections, DrawingSize sourceSize)
        {
            _detectLayer.Children.Clear();
            var (scale, padX, padY) = FitMapping(sourceSize, ActualWidth, ActualHeight);
            if (scale <= 0) return;

            foreach (var (label, box, _) in detections)
            {
                var rect = new WpfRectangle
                {
                    Width = Math.Max(0, box.Width * scale),
                    Height = Math.Max(0, box.Height * scale),
                    Stroke = WpfBrushes.Lime,
                    StrokeThickness = 2,
                    Fill = WpfBrushes.Transparent,
                    IsHitTestVisible = false,
                };
                SetLeft(rect, padX + box.X * scale);
                SetTop(rect, padY + box.Y * scale);
                _detectLayer.Children.Add(rect);

                var text = new TextBlock
                {
                    Text = label, Foreground = WpfBrushes.Lime, Background = new WpfSolidColorBrush(WpfColor.FromArgb(160, 0, 0, 0)),
                    FontSize = 12, IsHitTestVisible = false,
                };
                SetLeft(text, padX + box.X * scale);
                SetTop(text, padY + box.Y * scale - 16);
                _detectLayer.Children.Add(text);
            }
        }

        public void SetLines(IReadOnlyList<(DrawingPointF A, DrawingPointF B)> edges, IReadOnlyList<DrawingPointF> vertices, DrawingSize sourceSize)
        {
            _lineLayer.Children.Clear();
            var (scale, padX, padY) = FitMapping(sourceSize, ActualWidth, ActualHeight);
            if (scale <= 0) return;

            WpfPoint ToScreen(DrawingPointF p) => new(padX + p.X * scale, padY + p.Y * scale);

            foreach (var (a, b) in edges)
            {
                WpfPoint p1 = ToScreen(a), p2 = ToScreen(b);
                var line = new Line { X1 = p1.X, Y1 = p1.Y, X2 = p2.X, Y2 = p2.Y, Stroke = WpfBrushes.Orange, StrokeThickness = 2, IsHitTestVisible = false };
                _lineLayer.Children.Add(line);
            }
            foreach (var v in vertices)
            {
                WpfPoint sp = ToScreen(v);
                var dot = new Ellipse { Width = 6, Height = 6, Fill = WpfBrushes.Cyan, IsHitTestVisible = false };
                SetLeft(dot, sp.X - 3); SetTop(dot, sp.Y - 3);
                _lineLayer.Children.Add(dot);
            }
        }
    }
}
