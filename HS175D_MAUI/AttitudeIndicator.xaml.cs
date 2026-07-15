using Microsoft.Maui.Graphics;

namespace HS175D_MAUI
{
    /// <summary>
    /// Aircraft-style electronic horizon, sci-fi HUD aesthetic (thin monochrome lines, a smoked-glass
    /// backing disc, bracket/tick accents) rather than a solid instrument-panel look. The horizon line
    /// tilts with roll and shifts with pitch; the centre reticle is the drone's own fixed reference -
    /// it never moves, everything else does. Optional overlay, toggled from DronePage - cosmetic only,
    /// doesn't feed back into control.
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

        /// <summary>0-1. How opaque the smoked-glass backing disc is - independent of the line work,
        /// so the panel can be made nearly invisible while the horizon lines stay legible, or vice versa.</summary>
        public double BackingOpacity
        {
            get => _drawable.BackingAlpha;
            set { _drawable.BackingAlpha = (float)value; Canvas.Invalidate(); }
        }

        /// <summary>0-1. Opacity of the ring/bracket/tick/horizon line work.</summary>
        public double LineOpacity
        {
            get => _drawable.LineAlpha;
            set { _drawable.LineAlpha = (float)value; Canvas.Invalidate(); }
        }

        sealed class HorizonDrawable : IDrawable
        {
            public double Pitch, Roll;
            public float BackingAlpha = 0.28f;
            public float LineAlpha = 0.6f;
            const float PxPerDegree = 3f;

            public void Draw(ICanvas canvas, RectF bounds)
            {
                float cx = bounds.Width / 2, cy = bounds.Height / 2;
                float r = Math.Min(bounds.Width, bounds.Height) / 2 - 6;

                // Smoked-glass backing disc - a neutral grey panel, not solid black, so it reads as
                // tinted glass over the video rather than a hole punched in it.
                canvas.FillColor = Color.FromRgba(0.55f, 0.58f, 0.6f, BackingAlpha);
                canvas.FillCircle(cx, cy, r);

                canvas.StrokeColor = Color.FromRgba(1f, 1f, 1f, LineAlpha);
                canvas.StrokeSize = 1;
                canvas.DrawCircle(cx, cy, r);

                // Side brackets, "( )" style, flanking the reticle - decorative HUD framing.
                float bw = r * 0.45f, bh = r * 1.1f;
                canvas.DrawArc(cx - r - bw * 0.6f, cy - bh / 2, bw, bh, 250, 110, true, false);
                canvas.DrawArc(cx + r - bw * 0.4f, cy - bh / 2, bw, bh, 70, -70, true, false);

                // Top tick scale - purely decorative (no heading data feeds this yet).
                float tickY = cy - r + 10;
                for (int i = -3; i <= 3; i++)
                {
                    float x = cx + i * 16;
                    canvas.DrawLine(x, tickY - 4, x, tickY + 4);
                }

                // Horizon line: rotates with roll (bank), shifts vertically with pitch, clamped so it
                // can't fly off past the visible ring at extreme angles.
                float pitchOffset = Math.Clamp((float)Pitch * PxPerDegree, -r, r);
                canvas.SaveState();
                canvas.Translate(cx, cy);
                canvas.Rotate((float)-Roll);
                canvas.StrokeColor = Color.FromRgba(1f, 1f, 1f, LineAlpha);
                canvas.StrokeSize = 1;
                float halfLine = r * 0.62f;
                canvas.DrawLine(-halfLine, pitchOffset, halfLine, pitchOffset);
                canvas.RestoreState();

                // Fixed centre reticle - always level/centred, the drone's own reference.
                float reticleAlpha = Math.Min(1f, LineAlpha + 0.25f);
                canvas.StrokeColor = Color.FromRgba(1f, 1f, 1f, reticleAlpha);
                canvas.StrokeSize = 1.5f;
                canvas.DrawLine(cx - 15, cy, cx - 5, cy);
                canvas.DrawLine(cx + 5, cy, cx + 15, cy);
                canvas.DrawLine(cx, cy - 15, cx, cy - 5);
                canvas.DrawCircle(cx, cy, 3);
            }
        }
    }
}
