namespace HS175D
{
    /// <summary>
    /// Self-centering virtual stick: drag inside the ring, release to snap back to dead-centre.
    /// Reports both axes as 0-255 bytes (128 = centre) - same convention as the real drone's stick
    /// bytes, so callers convert exactly like DronePage.xaml.cs does.
    ///
    /// Deliberately NOT a WinForms Control - an earlier version (JoystickControl) was, using the
    /// standard "see-through overlay" trick (WS_EX_TRANSPARENT + BackColor=Transparent +
    /// SupportsTransparentBackColor) to render translucently over a sibling PictureBox showing the
    /// video. Confirmed NOT working here: that trick relies on the OS compositing this control
    /// against whatever's already on screen beneath it, but .NET's own double-buffering
    /// (ControlStyles.OptimizedDoubleBuffer, needed to avoid flicker while dragging) paints to an
    /// off-screen bitmap first that is NOT seeded with the actual screen content behind it - so the
    /// "transparent" area just showed whatever that buffer defaulted to, not the video. Drawing the
    /// stick directly onto the SAME bitmap as the video frame (see AirSimPanel.RecomposeVideo)
    /// sidesteps window compositing entirely: it's just GDI+ drawing pixels onto pixels, so the
    /// alpha blending is unconditionally correct regardless of what WinForms/the OS do with windows.
    /// AirSimPanel owns mouse hit-testing (via _video's own Mouse events) and calls MouseDown/
    /// MouseMove/MouseUp here, then repaints by calling Draw again - there's no Handle/Invalidate of
    /// its own since this isn't a Control.
    /// </summary>
    public sealed class JoystickState
    {
        public const int Radius = 55;
        public const int KnobRadius = 22;
        public const int Diameter = 2 * Radius + 16;   // matches the old Control's Size (padding included)
        const int MaxTravel = Radius - KnobRadius;

        int _knobX, _knobY;   // pixel offset from centre

        /// <summary>Centre of the stick, in the same pixel space Draw()/HitTest() are called with
        /// (AirSimPanel keeps this as _video's own local coordinates).</summary>
        public Point Center;

        /// <summary>0.0 (invisible) - 1.0 (fully opaque); scales both the ring and knob alpha together.</summary>
        public float Opacity = 1f;

        public bool Dragging { get; private set; }

        /// <summary>Fires continuously while dragging and once more (128,128) on release.</summary>
        public event Action<byte, byte>? ValueChanged;

        public bool HitTest(Point p)
        {
            double dx = p.X - Center.X, dy = p.Y - Center.Y;
            return dx * dx + dy * dy <= (double)Radius * Radius;
        }

        public void MouseDown(Point p) { Dragging = true; UpdateKnob(p); }
        public void MouseMove(Point p) { if (Dragging) UpdateKnob(p); }

        public void MouseUp()
        {
            Dragging = false;
            _knobX = 0; _knobY = 0;
            Report();
        }

        void UpdateKnob(Point p)
        {
            int dx = p.X - Center.X, dy = p.Y - Center.Y;
            double dist = Math.Sqrt((double)dx * dx + (double)dy * dy);
            if (dist > MaxTravel)
            {
                double scale = MaxTravel / dist;
                dx = (int)(dx * scale); dy = (int)(dy * scale);
            }
            _knobX = dx; _knobY = dy;
            Report();
        }

        void Report()
        {
            byte bx = (byte)Math.Clamp(128 + _knobX / (double)MaxTravel * 127, 0, 255);
            // screen-down is positive y, but "up" should mean a higher stick value, hence the minus.
            byte by = (byte)Math.Clamp(128 - _knobY / (double)MaxTravel * 127, 0, 255);
            ValueChanged?.Invoke(bx, by);
        }

        /// <summary>Draws the ring+knob centred at Center directly onto the given Graphics surface -
        /// caller is responsible for that surface eventually landing somewhere on screen (see
        /// AirSimPanel.RecomposeVideo, which draws this onto a copy of the latest video frame).</summary>
        public void Draw(Graphics g)
        {
            int cx = Center.X, cy = Center.Y;
            using (var ringBrush = new SolidBrush(Color.FromArgb((int)(70 * Opacity), Theme.Text)))
                g.FillEllipse(ringBrush, cx - Radius, cy - Radius, Radius * 2, Radius * 2);
            using (var ringPen = new Pen(Color.FromArgb((int)(120 * Opacity), Theme.Muted)))
                g.DrawEllipse(ringPen, cx - Radius, cy - Radius, Radius * 2, Radius * 2);
            using (var knobBrush = new SolidBrush(Color.FromArgb((int)(190 * Opacity), Theme.Accent)))
                g.FillEllipse(knobBrush, cx + _knobX - KnobRadius, cy + _knobY - KnobRadius, KnobRadius * 2, KnobRadius * 2);
        }
    }
}
