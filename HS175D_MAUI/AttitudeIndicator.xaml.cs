using Microsoft.Maui.Graphics;

namespace HS175D_MAUI
{
    /// <summary>
    /// Classic aircraft-style electronic horizon: a horizon line that tilts with roll and shifts
    /// with pitch, plus a fixed centre reticle representing the drone's own reference (like the
    /// little aircraft symbol on a real attitude indicator - it never moves, everything else does).
    /// Optional overlay, toggled from DronePage - purely cosmetic/situational awareness, doesn't
    /// feed back into control.
    /// </summary>
    public partial class AttitudeIndicator : ContentView
    {
        readonly HorizonDrawable _drawable = new();

        public AttitudeIndicator()
        {
            InitializeComponent();
            Canvas.Drawable = _drawable;
        }

        public void SetAttitude(double pitchDeg, double rollDeg)
        {
            _drawable.Pitch = pitchDeg;
            _drawable.Roll = rollDeg;
            Canvas.Invalidate();
        }

        sealed class HorizonDrawable : IDrawable
        {
            public double Pitch, Roll;
            const float PxPerDegree = 3f;
            const float ReticleGap = 5f, ReticleLen = 14f;

            public void Draw(ICanvas canvas, RectF bounds)
            {
                float cx = bounds.Width / 2, cy = bounds.Height / 2;

                // Horizon line: rotates with roll (bank), shifts vertically with pitch, clamped so
                // it can't fly off past the visible circle at extreme angles.
                float pitchOffset = Math.Clamp((float)Pitch * PxPerDegree, -bounds.Height / 2, bounds.Height / 2);
                canvas.SaveState();
                canvas.Translate(cx, cy);
                canvas.Rotate((float)-Roll);
                canvas.StrokeColor = Color.FromRgba(1f, 1f, 1f, 0.45f);
                canvas.StrokeSize = 1;
                float halfLine = bounds.Width * 0.28f;
                canvas.DrawLine(-halfLine, pitchOffset, halfLine, pitchOffset);
                canvas.RestoreState();

                // Fixed centre reticle - the drone's own reference, always level/centred.
                canvas.StrokeColor = Color.FromRgba(1f, 0.85f, 0f, 0.9f);
                canvas.StrokeSize = 2;
                canvas.DrawLine(cx - ReticleGap - ReticleLen, cy, cx - ReticleGap, cy);
                canvas.DrawLine(cx + ReticleGap, cy, cx + ReticleGap + ReticleLen, cy);
                canvas.DrawLine(cx, cy - ReticleGap - 4, cx, cy - ReticleGap);
                canvas.DrawCircle(cx, cy, 2);
            }
        }
    }
}
