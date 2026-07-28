namespace HS175D
{
    /// <summary>
    /// Front end over AirSimPanel's two auto-tune routines (StartAltitudeTune/StartTiltTune) - this form
    /// owns no flight state itself, it only reads/writes AirSimPanel's fields through the get/set
    /// delegates passed into the constructor, same pattern OrbitWizardForm already uses. Modeless
    /// singleton, opened from AirSimPanel like SceneManagerForm/OrbitWizardForm/WorldMapForm.
    ///
    /// Both routines are single-pass "measure once, report, you click Apply" by design - see
    /// AirSimPanel's own doc comments on StartAltitudeTune/StartTiltTune for why (reviewing the numbers
    /// before they take effect is the actual safety point, not an afterthought).
    /// </summary>
    public partial class AutoTuneForm : Form
    {
        public readonly record struct AltResult(double Kp, double Ki, double Kd, double VelocityGain, double DeadTimeSec, string Note);
        public readonly record struct TiltResult(float PeakAccelDeg, float PeakDecelDeg, double SettleSec, float RecommendedAggressiveness, string Note);

        readonly Func<float> _getTestAlt; readonly Action<float> _setTestAlt;
        readonly Action _startAltTune; readonly Action _stopAltTune;
        readonly Func<AltResult?> _getAltResult; readonly Action _applyAltResult;

        readonly Func<float> _getMaxTiltDeg; readonly Action<float> _setMaxTiltDeg;
        readonly Action _startTiltTune; readonly Action _stopTiltTune;
        readonly Func<TiltResult?> _getTiltResult; readonly Action _applyTiltResult;

        public AutoTuneForm(
            Func<float> getTestAlt, Action<float> setTestAlt,
            Action startAltTune, Action stopAltTune,
            Func<AltResult?> getAltResult, Action applyAltResult,
            Func<float> getMaxTiltDeg, Action<float> setMaxTiltDeg,
            Action startTiltTune, Action stopTiltTune,
            Func<TiltResult?> getTiltResult, Action applyTiltResult)
        {
            _getTestAlt = getTestAlt; _setTestAlt = setTestAlt;
            _startAltTune = startAltTune; _stopAltTune = stopAltTune;
            _getAltResult = getAltResult; _applyAltResult = applyAltResult;
            _getMaxTiltDeg = getMaxTiltDeg; _setMaxTiltDeg = setMaxTiltDeg;
            _startTiltTune = startTiltTune; _stopTiltTune = stopTiltTune;
            _getTiltResult = getTiltResult; _applyTiltResult = applyTiltResult;

            InitializeComponent();
            Theme.Apply(this);

            numTestAlt.Value = Math.Clamp((decimal)_getTestAlt(), numTestAlt.Minimum, numTestAlt.Maximum);
            numMaxTilt.Value = Math.Clamp((decimal)_getMaxTiltDeg(), numMaxTilt.Minimum, numMaxTilt.Maximum);
        }

        void numTestAlt_ValueChanged(object? sender, EventArgs e) => _setTestAlt((float)numTestAlt.Value);
        void numMaxTilt_ValueChanged(object? sender, EventArgs e) => _setMaxTiltDeg((float)numMaxTilt.Value);

        void btnAltGo_Click(object? sender, EventArgs e)
        {
            lblAltStatus.Text = "Running - watch the main panel status line for live phase updates.";
            lblAltResult.Text = "";
            btnAltApply.Enabled = false;
            _startAltTune();
        }

        void btnAltStop_Click(object? sender, EventArgs e) => _stopAltTune();

        /// <summary>Called by AirSimPanel's one-shot completion callback (wired once in
        /// EnsureAutoTuneForm) whenever an altitude tune run ends, clean or aborted.</summary>
        public void OnAltTuneFinished(string why)
        {
            lblAltStatus.Text = why;
            if (_getAltResult() is { } r)
            {
                lblAltResult.Text = $"Kp={r.Kp:F3}  Ki={r.Ki:F3}  Kd={r.Kd:F3}\r\n" +
                                     $"measured: {r.VelocityGain:F3} m/s per unit throttle, dead time {r.DeadTimeSec:F2}s" +
                                     (r.Note.Length > 0 ? $"\r\n{r.Note}" : "");
                btnAltApply.Enabled = true;
            }
        }

        void btnAltApply_Click(object? sender, EventArgs e)
        {
            _applyAltResult();
            lblAltStatus.Text = "Applied - new gains are live for Orbit Scan and Line Pass.";
        }

        void btnTiltGo_Click(object? sender, EventArgs e)
        {
            lblTiltStatus.Text = "Running - flies the current Line Pass distance/heading/speed settings.";
            lblTiltResult.Text = "";
            btnTiltApply.Enabled = false;
            _startTiltTune();
        }

        void btnTiltStop_Click(object? sender, EventArgs e) => _stopTiltTune();

        /// <summary>Called by AirSimPanel's one-shot completion callback whenever a tilt tune run ends.</summary>
        public void OnTiltTuneFinished(string why)
        {
            lblTiltStatus.Text = why;
            if (_getTiltResult() is { } r)
            {
                lblTiltResult.Text = $"Peak accel {r.PeakAccelDeg:F1}°  Peak decel {r.PeakDecelDeg:F1}°  settled in {r.SettleSec:F1}s\r\n" +
                                     $"Recommended Tilt aggressiveness: {r.RecommendedAggressiveness * 100:F0}%\r\n{r.Note}";
                btnTiltApply.Enabled = true;
            }
        }

        void btnTiltApply_Click(object? sender, EventArgs e)
        {
            _applyTiltResult();
            lblTiltStatus.Text = "Applied - Tilt aggressiveness updated in Flight settings.";
        }
    }
}
