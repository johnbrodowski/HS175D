namespace HS175D.Forms
{
    // Real WinForms-Designer-style companion to AirSimForm.cs, matching Nrf24Panel.Designer.cs's
    // convention: every control is a plain field, built with a bare "new Type()" (no object
    // initializers, no Theme.* factory calls), given its properties one flat statement at a time.
    //
    // Third pass. No grouping Panels for the settings controls, no TabControl - every settings
    // control (label, slider, button, checkbox) is a DIRECT child of one native, standard
    // Panel with AutoScroll=true (the real "scrollable container in the toolbox" - a plain Panel
    // becomes one just by setting AutoScroll, using the OS's real scrollbar, which the Designer
    // drags/scrolls at design time exactly like it does at runtime, unlike the earlier custom-painted
    // FlatScrollHost). Each control's absolute position within that one panel is baked - the same
    // arithmetic a running-Y-cursor helper used to compute, worked out once into literal numbers.
    // Toolbar buttons and the status readouts are direct children of the FORM itself - no wrapping
    // Panel at all, just a fixed Location each.
    public sealed partial class AirSimForm
    {
        Button _btnConnect;
        Label _status;
        TextBox _airSimPath;
        Label _lblAirSimPath;
        Button _btnLaunchAirSim;
        Label _airSimStatus;
        TextBox _host;
        Label _lblHost;
        TextBox _port;
        Label _lblPort;

        Label _dotConnected;
        Label _dotArmed;
        Label _dotSticks;
        Label _dotGamepad;

        IconGlyphButton _btnApiControl;
        IconGlyphButton _btnArm;
        IconGlyphButton _btnTakeoff;
        IconGlyphButton _btnLand;
        IconGlyphButton _btnHover;
        IconGlyphButton _btnSticksLive;
        IconGlyphButton _btnDetect;
        IconGlyphButton _btnMap;
        IconGlyphButton _btn3D;
        IconGlyphButton _btnWaypoints;
        IconGlyphButton _btnMarkPoint;
        Label _lblSurvey;

        IconGlyphButton _btnCloud;
        IconGlyphButton _btnCloudView;
        IconGlyphButton _btnScene;
        IconGlyphButton _btnScan;
        IconGlyphButton _btnSaveLoc;
        IconGlyphButton _btnGoLoc;
        IconGlyphButton _btnLinePass;
        IconGlyphButton _btnOrbitWizard;
        IconGlyphButton _btnWorldMap;
        IconGlyphButton _btnAutoTune;
        IconGlyphButton _btnLines;
        IconGlyphButton _btnWorldGrid;
        IconGlyphButton _btnSolidify;
        ComboBox _cboSegModel;
        Label _lblSegModel;

        TrackBar _sldLineMergeRadius;
        TrackBar _sldLineMinLength;
        TrackBar _sldLineCollinearTol;
        TrackBar _sldLineParallelAngleTol;
        TrackBar _sldLineParallelOffsetTol;
        TrackBar _sldLineParallelMaxGap;
        TrackBar _sldLineMaxLiftLenM;
        TrackBar _sldLineMinLiftLenM;
        TrackBar _sldLineVerticalTol;
        TrackBar _sldLineMaxWallHeightM;
        TrackBar _sldLineCaptureMinTimeMs;
        TrackBar _sldLineCaptureMinDistCm;
        TrackBar _sldLineCaptureMinRotDeg;
        Button _btnLinesSweep;
        TrackBar _sldLineDetectScale, _sldLineDetectAngle, _sldLineDetectDensity, _sldLineDetectMinLen;
        // Live Sweep (no-flight settings preview) - checkbox+step-count per sweepable slider, cycling
        // the checked ones' cross-product against the CURRENT static frame via the existing sliderSnapshot
        // live-tuning path (see LinePassLoop), no motion/flight required. Separate from RunLinesSweep
        // ("Run settings sweep" button above), which flies a real pass per combo and logs metrics to CSV.
        CheckBox _chkSweepMergeRadius, _chkSweepMinLength, _chkSweepCollinearTol, _chkSweepParallelAngleTol, _chkSweepParallelOffsetTol, _chkSweepParallelMaxGap, _chkSweepMaxLiftLen, _chkSweepMinLiftLen, _chkSweepVerticalTol, _chkSweepMaxWallHeight, _chkSweepDetectScale, _chkSweepDetectAngle, _chkSweepDetectDensity, _chkSweepDetectMinLen;
        NumericUpDown _numSweepStepsMergeRadius, _numSweepStepsMinLength, _numSweepStepsCollinearTol, _numSweepStepsParallelAngleTol, _numSweepStepsParallelOffsetTol, _numSweepStepsParallelMaxGap, _numSweepStepsMaxLiftLen, _numSweepStepsMinLiftLen, _numSweepStepsVerticalTol, _numSweepStepsMaxWallHeight, _numSweepStepsDetectScale, _numSweepStepsDetectAngle, _numSweepStepsDetectDensity, _numSweepStepsDetectMinLen;
        Label _lblSecSweep, _lblSweepDelay, _lblSweepDelayUnit, _lblLiveSweepStatus;
        NumericUpDown _numSweepDelayMs;
        Button _btnLiveSweep, _btnLiveSweepPrev, _btnLiveSweepNext;

        Button _btnRecordFlight;
        Button _btnPlayFlight;
        Button _btnSaveFlight;
        Button _btnLoadFlight;
        Label _lblFlightRecStatus;

        TrackBar _sldWorldGridSpacingM;
        TrackBar _sldWorldGridRadiusM;

        CheckBox _chkUnifyAnimals;
        CheckBox _chkAnimalsOnly;
        TrackBar _sldMinDetectConf;

        TrackBar _sldCarveRadius;
        TrackBar _sldCarveHeight;
        TrackBar _sldCarveVoxel;

        Label _detectLog;
        Label _telemetry;
        Panel _altCorrectionLight;
        Panel _horizCorrectionLight;
        Panel _yawCorrectionLight;

        Button _btnToggleControls;
        CheckBox _chkShowMiniMap;

        Button _btnPhoto;
        Button _btnRecord;
        Label _lblCapture;
        CheckBox _chkBurnBoxes;
        CheckBox _chkMp4;

        Button _btnResetFlight;
        Button _btnResetSticks;
        Button _btnResetPerf;
        Button _btnResetAirSim;
        Button _btnResetCamera;

        TrackBar _sldStickSize;
        CheckBox _chkShowSticks;
        TrackBar _sldStickHeight;
        TrackBar _sldStickSpacing;
        TrackBar _sldRingOpacity;
        TrackBar _sldKnobOpacity;
        TrackBar _sldRingHue;
        TrackBar _sldKnobHue;
        TrackBar _sldPitchTrim;
        TrackBar _sldRollTrim;
        Label _lblTrim;

        TrackBar _sldTiltAggression;
        TrackBar _sldYawAggression;
        TrackBar _sldDecelAggression;
        TrackBar _sldWindSpeed;
        TrackBar _sldWindDir;
        CheckBox _chkWindGusts;
        TrackBar _sldGustTo;
        TrackBar _sldGustPeriod;
        TrackBar _sldWindWander;
        TrackBar _sldMaxSpeed;
        TrackBar _sldMaxClimb;
        TrackBar _sldOrbitRadius;
        TrackBar _sldOrbitHeight;
        TrackBar _sldOrbitSpeed;
        TrackBar _sldLineDistance;
        TrackBar _sldLineHeading;
        TrackBar _sldLineSpeed;
        TrackBar _sldMaxYawRate;
        TrackBar _sldStickExpo;

        TrackBar _sldCameraTilt;
        TrackBar _sldCameraZoom;
        Button _btnBottomCam;

        CheckBox _chkHideMessages;
        CheckBox _chkShowTelemetry;

        ComboBox _cmbResolution;
        Label _lblResolution;
        ComboBox _cmbPriority;
        Label _lblPriority;
        ComboBox _cmbCaptureMethod;
        Label _lblCaptureMethod;
        TrackBar _sldVideoSize;
        TrackBar _sldPollDelay;
        TrackBar _sldRenderQuality;

        ToolTip _tip;
        FlatScrollHost _settingsScroll;
        MenuStrip _menu;
        ToolStripMenuItem _mnuView;
        ToolStripMenuItem _mnuShowText;
        Label _lblCameraTilt, _lblCameraZoom;
        Label _lblMinDetectConf;
        Label _lblCarveRadius, _lblCarveHeight, _lblCarveVoxel;
        Label _lblLineMergeRadius, _lblLineMinLength, _lblLineCollinearTol, _lblLineParallelAngleTol,
              _lblLineParallelOffsetTol, _lblLineParallelMaxGap, _lblLineMaxLiftLen, _lblLineMinLiftLen,
              _lblLineVerticalTol, _lblLineMaxWallHeight, _lblLineCaptureMinTime, _lblLineCaptureMinDist, _lblLineCaptureMinRot;
        Label _lblSecLsd, _lblLineDetectScale, _lblLineDetectAngle, _lblLineDetectDensity, _lblLineDetectMinLen;
        Label _lblWorldGridSpacing, _lblWorldGridRadius;
        Label _lblTiltAggression, _lblDecelAggression, _lblYawAggression, _lblStickExpo, _lblMaxSpeed, _lblMaxClimb,
              _lblMaxYawRate, _lblOrbitRadius, _lblOrbitHeight, _lblOrbitSpeed, _lblLineDistance, _lblLineHeading,
              _lblLineSpeed, _lblWindSpeed, _lblWindDir, _lblGustTo, _lblGustPeriod, _lblWindWander;
        Label _lblVideoSize, _lblPollDelay, _lblRenderQuality;
        Label _lblStickHeight, _lblStickSpacing, _lblRingOpacity, _lblKnobOpacity, _lblRingHue, _lblKnobHue, _lblStickSize;
        Label _lblSec1, _lblSec2, _lblSec3, _lblSec4, _lblSec5, _lblSec6, _lblSec7, _lblSec8,
              _lblSec9, _lblSec10, _lblSec11, _lblSec12, _lblSec13, _lblSec14;

        void InitializeComponent()
        {
            components = new System.ComponentModel.Container();
            _host = new TextBox();
            _port = new TextBox();
            _btnConnect = new Button();
            _status = new Label();
            _airSimPath = new TextBox();
            _lblAirSimPath = new Label();
            _btnLaunchAirSim = new Button();
            _airSimStatus = new Label();
            _lblHost = new Label();
            _lblPort = new Label();
            _dotConnected = new Label();
            _dotArmed = new Label();
            _dotSticks = new Label();
            _dotGamepad = new Label();
            _btnApiControl = new IconGlyphButton();
            _btnArm = new IconGlyphButton();
            _btnTakeoff = new IconGlyphButton();
            _btnLand = new IconGlyphButton();
            _btnHover = new IconGlyphButton();
            _btnSticksLive = new IconGlyphButton();
            _btnDetect = new IconGlyphButton();
            _btnMap = new IconGlyphButton();
            _btn3D = new IconGlyphButton();
            _btnWaypoints = new IconGlyphButton();
            _btnMarkPoint = new IconGlyphButton();
            _btnCloud = new IconGlyphButton();
            _btnCloudView = new IconGlyphButton();
            _btnScene = new IconGlyphButton();
            _btnScan = new IconGlyphButton();
            _btnSaveLoc = new IconGlyphButton();
            _btnGoLoc = new IconGlyphButton();
            _btnLinePass = new IconGlyphButton();
            _btnOrbitWizard = new IconGlyphButton();
            _btnWorldMap = new IconGlyphButton();
            _btnAutoTune = new IconGlyphButton();
            _btnLines = new IconGlyphButton();
            _btnWorldGrid = new IconGlyphButton();
            _btnSolidify = new IconGlyphButton();
            _lblSurvey = new Label();
            _cboSegModel = new ComboBox();
            _lblSegModel = new Label();
            _sldLineMergeRadius = new TrackBar();
            _sldLineMinLength = new TrackBar();
            _sldLineCollinearTol = new TrackBar();
            _sldLineParallelAngleTol = new TrackBar();
            _sldLineParallelOffsetTol = new TrackBar();
            _sldLineParallelMaxGap = new TrackBar();
            _sldLineMaxLiftLenM = new TrackBar();
            _sldLineMinLiftLenM = new TrackBar();
            _sldLineVerticalTol = new TrackBar();
            _sldLineMaxWallHeightM = new TrackBar();
            _sldLineCaptureMinTimeMs = new TrackBar();
            _sldLineCaptureMinDistCm = new TrackBar();
            _sldLineCaptureMinRotDeg = new TrackBar();
            _btnLinesSweep = new Button();
            _sldLineDetectScale = new TrackBar();
            _sldLineDetectAngle = new TrackBar();
            _sldLineDetectDensity = new TrackBar();
            _sldLineDetectMinLen = new TrackBar();
            _lblSecLsd = new Label();
            _lblLineDetectScale = new Label();
            _lblLineDetectAngle = new Label();
            _lblLineDetectDensity = new Label();
            _lblLineDetectMinLen = new Label();
            _chkSweepMergeRadius = new CheckBox();
            _numSweepStepsMergeRadius = new NumericUpDown();
            _chkSweepMinLength = new CheckBox();
            _numSweepStepsMinLength = new NumericUpDown();
            _chkSweepCollinearTol = new CheckBox();
            _numSweepStepsCollinearTol = new NumericUpDown();
            _chkSweepParallelAngleTol = new CheckBox();
            _numSweepStepsParallelAngleTol = new NumericUpDown();
            _chkSweepParallelOffsetTol = new CheckBox();
            _numSweepStepsParallelOffsetTol = new NumericUpDown();
            _chkSweepParallelMaxGap = new CheckBox();
            _numSweepStepsParallelMaxGap = new NumericUpDown();
            _chkSweepMaxLiftLen = new CheckBox();
            _numSweepStepsMaxLiftLen = new NumericUpDown();
            _chkSweepMinLiftLen = new CheckBox();
            _numSweepStepsMinLiftLen = new NumericUpDown();
            _chkSweepVerticalTol = new CheckBox();
            _numSweepStepsVerticalTol = new NumericUpDown();
            _chkSweepMaxWallHeight = new CheckBox();
            _numSweepStepsMaxWallHeight = new NumericUpDown();
            _chkSweepDetectScale = new CheckBox();
            _numSweepStepsDetectScale = new NumericUpDown();
            _chkSweepDetectAngle = new CheckBox();
            _numSweepStepsDetectAngle = new NumericUpDown();
            _chkSweepDetectDensity = new CheckBox();
            _numSweepStepsDetectDensity = new NumericUpDown();
            _chkSweepDetectMinLen = new CheckBox();
            _numSweepStepsDetectMinLen = new NumericUpDown();
            _lblSecSweep = new Label();
            _lblSweepDelay = new Label();
            _numSweepDelayMs = new NumericUpDown();
            _lblSweepDelayUnit = new Label();
            _btnLiveSweep = new Button();
            _btnLiveSweepPrev = new Button();
            _btnLiveSweepNext = new Button();
            _lblLiveSweepStatus = new Label();
            _btnRecordFlight = new Button();
            _btnPlayFlight = new Button();
            _btnSaveFlight = new Button();
            _btnLoadFlight = new Button();
            _lblFlightRecStatus = new Label();
            _sldWorldGridSpacingM = new TrackBar();
            _sldWorldGridRadiusM = new TrackBar();
            _chkUnifyAnimals = new CheckBox();
            _chkAnimalsOnly = new CheckBox();
            _sldMinDetectConf = new TrackBar();
            _sldCarveRadius = new TrackBar();
            _sldCarveHeight = new TrackBar();
            _sldCarveVoxel = new TrackBar();
            _detectLog = new Label();
            _telemetry = new Label();
            _altCorrectionLight = new Panel();
            _horizCorrectionLight = new Panel();
            _yawCorrectionLight = new Panel();
            _btnToggleControls = new Button();
            _chkShowMiniMap = new CheckBox();
            _btnPhoto = new Button();
            _btnRecord = new Button();
            _lblCapture = new Label();
            _chkBurnBoxes = new CheckBox();
            _chkMp4 = new CheckBox();
            _btnResetFlight = new Button();
            _btnResetSticks = new Button();
            _btnResetPerf = new Button();
            _btnResetAirSim = new Button();
            _btnResetCamera = new Button();
            _sldStickSize = new TrackBar();
            _chkShowSticks = new CheckBox();
            _sldStickHeight = new TrackBar();
            _sldStickSpacing = new TrackBar();
            _sldRingOpacity = new TrackBar();
            _sldKnobOpacity = new TrackBar();
            _sldRingHue = new TrackBar();
            _sldKnobHue = new TrackBar();
            _sldPitchTrim = new TrackBar();
            _sldRollTrim = new TrackBar();
            _lblTrim = new Label();
            _sldTiltAggression = new TrackBar();
            _sldYawAggression = new TrackBar();
            _sldDecelAggression = new TrackBar();
            _sldWindSpeed = new TrackBar();
            _sldWindDir = new TrackBar();
            _chkWindGusts = new CheckBox();
            _sldGustTo = new TrackBar();
            _sldGustPeriod = new TrackBar();
            _sldWindWander = new TrackBar();
            _sldMaxSpeed = new TrackBar();
            _sldMaxClimb = new TrackBar();
            _sldOrbitRadius = new TrackBar();
            _sldOrbitHeight = new TrackBar();
            _sldOrbitSpeed = new TrackBar();
            _sldLineDistance = new TrackBar();
            _sldLineHeading = new TrackBar();
            _sldLineSpeed = new TrackBar();
            _sldMaxYawRate = new TrackBar();
            _sldStickExpo = new TrackBar();
            _sldCameraTilt = new TrackBar();
            _sldCameraZoom = new TrackBar();
            _btnBottomCam = new Button();
            _chkHideMessages = new CheckBox();
            _chkShowTelemetry = new CheckBox();
            _cmbResolution = new ComboBox();
            _lblResolution = new Label();
            _cmbPriority = new ComboBox();
            _lblPriority = new Label();
            _cmbCaptureMethod = new ComboBox();
            _lblCaptureMethod = new Label();
            _sldVideoSize = new TrackBar();
            _sldPollDelay = new TrackBar();
            _sldRenderQuality = new TrackBar();
            _tip = new ToolTip(components);
            _menu = new MenuStrip();
            _mnuView = new ToolStripMenuItem();
            _mnuShowText = new ToolStripMenuItem();
            _settingsScroll = new FlatScrollHost();
            _lblSec1 = new Label();
            _lblSec2 = new Label();
            _lblCameraTilt = new Label();
            _lblCameraZoom = new Label();
            _lblSec3 = new Label();
            _lblSec4 = new Label();
            _lblMinDetectConf = new Label();
            _lblSec5 = new Label();
            _lblCarveRadius = new Label();
            _lblCarveHeight = new Label();
            _lblCarveVoxel = new Label();
            _lblSec6 = new Label();
            _lblLineMergeRadius = new Label();
            _lblLineMinLength = new Label();
            _lblLineCollinearTol = new Label();
            _lblLineParallelAngleTol = new Label();
            _lblLineParallelOffsetTol = new Label();
            _lblLineParallelMaxGap = new Label();
            _lblLineMaxLiftLen = new Label();
            _lblLineMinLiftLen = new Label();
            _lblLineVerticalTol = new Label();
            _lblLineMaxWallHeight = new Label();
            _lblLineCaptureMinTime = new Label();
            _lblLineCaptureMinDist = new Label();
            _lblLineCaptureMinRot = new Label();
            _lblSec7 = new Label();
            _lblSec8 = new Label();
            _lblWorldGridSpacing = new Label();
            _lblWorldGridRadius = new Label();
            _lblSec9 = new Label();
            _lblSec10 = new Label();
            _lblSec11 = new Label();
            _lblTiltAggression = new Label();
            _lblDecelAggression = new Label();
            _lblYawAggression = new Label();
            _lblStickExpo = new Label();
            _lblMaxSpeed = new Label();
            _lblMaxClimb = new Label();
            _lblMaxYawRate = new Label();
            _lblOrbitRadius = new Label();
            _lblOrbitHeight = new Label();
            _lblOrbitSpeed = new Label();
            _lblLineDistance = new Label();
            _lblLineHeading = new Label();
            _lblLineSpeed = new Label();
            _lblWindSpeed = new Label();
            _lblWindDir = new Label();
            _lblGustTo = new Label();
            _lblGustPeriod = new Label();
            _lblWindWander = new Label();
            _lblSec12 = new Label();
            _lblStickHeight = new Label();
            _lblStickSpacing = new Label();
            _lblRingOpacity = new Label();
            _lblKnobOpacity = new Label();
            _lblRingHue = new Label();
            _lblKnobHue = new Label();
            _lblStickSize = new Label();
            _lblSec13 = new Label();
            _lblVideoSize = new Label();
            _lblPollDelay = new Label();
            _lblRenderQuality = new Label();
            _lblSec14 = new Label();
            _video = new TouchPictureBox();
            _videoArea = new Panel();
            _videoArea.SuspendLayout();
            ((System.ComponentModel.ISupportInitialize)_sldLineMergeRadius).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineMinLength).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineCollinearTol).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineParallelAngleTol).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineParallelOffsetTol).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineParallelMaxGap).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineMaxLiftLenM).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineMinLiftLenM).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineVerticalTol).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineMaxWallHeightM).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineCaptureMinTimeMs).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineCaptureMinDistCm).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineCaptureMinRotDeg).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineDetectScale).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineDetectAngle).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineDetectDensity).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineDetectMinLen).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsMergeRadius).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsMinLength).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsCollinearTol).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsParallelAngleTol).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsParallelOffsetTol).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsParallelMaxGap).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsMaxLiftLen).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsMinLiftLen).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsVerticalTol).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsMaxWallHeight).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsDetectScale).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsDetectAngle).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsDetectDensity).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsDetectMinLen).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepDelayMs).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldWorldGridSpacingM).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldWorldGridRadiusM).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldMinDetectConf).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldCarveRadius).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldCarveHeight).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldCarveVoxel).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldStickSize).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldStickHeight).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldStickSpacing).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldRingOpacity).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldKnobOpacity).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldRingHue).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldKnobHue).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldPitchTrim).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldRollTrim).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldTiltAggression).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldYawAggression).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldDecelAggression).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldWindSpeed).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldWindDir).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldGustTo).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldGustPeriod).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldWindWander).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldMaxSpeed).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldMaxClimb).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldOrbitRadius).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldOrbitHeight).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldOrbitSpeed).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineDistance).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineHeading).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineSpeed).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldMaxYawRate).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldStickExpo).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldCameraTilt).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldCameraZoom).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldVideoSize).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldPollDelay).BeginInit();
            ((System.ComponentModel.ISupportInitialize)_sldRenderQuality).BeginInit();
            _menu.SuspendLayout();
            _settingsScroll.Content.SuspendLayout();
            ((System.ComponentModel.ISupportInitialize)_video).BeginInit();
            SuspendLayout();
            // 
            // _host
            // 
            _host.Location = new Point(9, 257);
            _host.Name = "_host";
            _host.Size = new Size(194, 25);
            _host.TabIndex = 6;
            _host.Text = "127.0.0.1";
            // 
            // _port
            // 
            _port.Location = new Point(9, 315);
            _port.Name = "_port";
            _port.Size = new Size(194, 25);
            _port.TabIndex = 8;
            _port.Text = "41451";
            // 
            // _btnConnect
            // 
            _btnConnect.BackColor = Color.FromArgb(30, 41, 59);
            _btnConnect.FlatAppearance.BorderColor = Color.FromArgb(6, 182, 212);
            _btnConnect.FlatAppearance.MouseOverBackColor = Color.FromArgb(6, 182, 212);
            _btnConnect.FlatStyle = FlatStyle.Flat;
            _btnConnect.Font = new Font("Segoe UI", 9F);
            _btnConnect.ForeColor = Color.White;
            _btnConnect.Location = new Point(9, 351);
            _btnConnect.Name = "_btnConnect";
            _btnConnect.Size = new Size(194, 29);
            _btnConnect.TabIndex = 9;
            _btnConnect.Text = "Connect";
            _btnConnect.UseVisualStyleBackColor = false;
            // 
            // _status
            // 
            _status.Anchor = AnchorStyles.Top | AnchorStyles.Right;
            _status.AutoSize = true;
            _status.BackColor = Color.Transparent;
            _status.ForeColor = Color.FromArgb(220, 38, 38);
            _status.Location = new Point(1031, 40);
            _status.Name = "_status";
            _status.Size = new Size(86, 17);
            _status.TabIndex = 14;
            _status.Text = "Disconnected";
            // 
            // _airSimPath
            // 
            _airSimPath.Location = new Point(9, 133);
            _airSimPath.Name = "_airSimPath";
            _airSimPath.Size = new Size(194, 25);
            _airSimPath.TabIndex = 2;
            _airSimPath.Text = "C:\\Users\\johnb\\source\\repos\\AirSimNH\\WindowsNoEditor\\AirSimNH.exe";
            // 
            // _lblAirSimPath
            // 
            _lblAirSimPath.AutoSize = true;
            _lblAirSimPath.BackColor = Color.Transparent;
            _lblAirSimPath.ForeColor = Color.FromArgb(201, 209, 217);
            _lblAirSimPath.Location = new Point(9, 105);
            _lblAirSimPath.Name = "_lblAirSimPath";
            _lblAirSimPath.Size = new Size(99, 17);
            _lblAirSimPath.TabIndex = 1;
            _lblAirSimPath.Text = "AirSim exe path";
            // 
            // _btnLaunchAirSim
            // 
            _btnLaunchAirSim.BackColor = Color.FromArgb(55, 62, 71);
            _btnLaunchAirSim.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnLaunchAirSim.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnLaunchAirSim.FlatStyle = FlatStyle.Flat;
            _btnLaunchAirSim.Font = new Font("Segoe UI", 9F);
            _btnLaunchAirSim.ForeColor = Color.FromArgb(201, 209, 217);
            _btnLaunchAirSim.Location = new Point(9, 170);
            _btnLaunchAirSim.Name = "_btnLaunchAirSim";
            _btnLaunchAirSim.Size = new Size(194, 29);
            _btnLaunchAirSim.TabIndex = 3;
            _btnLaunchAirSim.Text = "Launch AirSim";
            _btnLaunchAirSim.UseVisualStyleBackColor = false;
            // 
            // _airSimStatus
            // 
            _airSimStatus.BackColor = Color.Transparent;
            _airSimStatus.ForeColor = Color.FromArgb(139, 148, 158);
            _airSimStatus.Location = new Point(9, 210);
            _airSimStatus.Name = "_airSimStatus";
            _airSimStatus.Size = new Size(194, 20);
            _airSimStatus.TabIndex = 4;
            _airSimStatus.Text = "AirSim: unknown";
            // 
            // _lblHost
            // 
            _lblHost.AutoSize = true;
            _lblHost.BackColor = Color.Transparent;
            _lblHost.ForeColor = Color.FromArgb(201, 209, 217);
            _lblHost.Location = new Point(9, 235);
            _lblHost.Name = "_lblHost";
            _lblHost.Size = new Size(35, 17);
            _lblHost.TabIndex = 5;
            _lblHost.Text = "Host";
            // 
            // _lblPort
            // 
            _lblPort.AutoSize = true;
            _lblPort.BackColor = Color.Transparent;
            _lblPort.ForeColor = Color.FromArgb(201, 209, 217);
            _lblPort.Location = new Point(9, 295);
            _lblPort.Name = "_lblPort";
            _lblPort.Size = new Size(32, 17);
            _lblPort.TabIndex = 7;
            _lblPort.Text = "Port";
            // 
            // _dotConnected
            // 
            _dotConnected.Anchor = AnchorStyles.Top | AnchorStyles.Right;
            _dotConnected.AutoSize = true;
            _dotConnected.BackColor = Color.Transparent;
            _dotConnected.ForeColor = Color.FromArgb(220, 38, 38);
            _dotConnected.Location = new Point(1035, 61);
            _dotConnected.Name = "_dotConnected";
            _dotConnected.Size = new Size(82, 17);
            _dotConnected.TabIndex = 15;
            _dotConnected.Text = "● Connected";
            // 
            // _dotArmed
            // 
            _dotArmed.Anchor = AnchorStyles.Top | AnchorStyles.Right;
            _dotArmed.AutoSize = true;
            _dotArmed.BackColor = Color.Transparent;
            _dotArmed.ForeColor = Color.FromArgb(220, 38, 38);
            _dotArmed.Location = new Point(1135, 61);
            _dotArmed.Name = "_dotArmed";
            _dotArmed.Size = new Size(59, 17);
            _dotArmed.TabIndex = 16;
            _dotArmed.Text = "● Armed";
            // 
            // _dotSticks
            // 
            _dotSticks.Anchor = AnchorStyles.Top | AnchorStyles.Right;
            _dotSticks.AutoSize = true;
            _dotSticks.BackColor = Color.Transparent;
            _dotSticks.ForeColor = Color.FromArgb(220, 38, 38);
            _dotSticks.Location = new Point(1035, 80);
            _dotSticks.Name = "_dotSticks";
            _dotSticks.Size = new Size(52, 17);
            _dotSticks.TabIndex = 17;
            _dotSticks.Text = "● Sticks";
            // 
            // _dotGamepad
            // 
            _dotGamepad.Anchor = AnchorStyles.Top | AnchorStyles.Right;
            _dotGamepad.AutoSize = true;
            _dotGamepad.BackColor = Color.Transparent;
            _dotGamepad.ForeColor = Color.FromArgb(220, 38, 38);
            _dotGamepad.Location = new Point(1135, 80);
            _dotGamepad.Name = "_dotGamepad";
            _dotGamepad.Size = new Size(77, 17);
            _dotGamepad.TabIndex = 18;
            _dotGamepad.Text = "● Gamepad";
            // 
            // _btnApiControl
            // 
            _btnApiControl.BackColor = Color.FromArgb(55, 62, 71);
            _btnApiControl.Caption = "API";
            _btnApiControl.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnApiControl.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnApiControl.FlatStyle = FlatStyle.Flat;
            _btnApiControl.Font = new Font("Segoe UI", 9F);
            _btnApiControl.ForeColor = Color.FromArgb(201, 209, 217);
            _btnApiControl.Glyph = "plug";
            _btnApiControl.Location = new Point(11, 36);
            _btnApiControl.Name = "_btnApiControl";
            _btnApiControl.Size = new Size(44, 50);
            _btnApiControl.TabIndex = 5;
            _btnApiControl.TextPosition = IconTextPosition.Bottom;
            _tip.SetToolTip(_btnApiControl, "Enable API Control.");
            _btnApiControl.UseVisualStyleBackColor = false;
            // 
            // _btnArm
            // 
            _btnArm.BackColor = Color.FromArgb(55, 62, 71);
            _btnArm.Caption = "Arm";
            _btnArm.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnArm.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnArm.FlatStyle = FlatStyle.Flat;
            _btnArm.Font = new Font("Segoe UI", 9F);
            _btnArm.ForeColor = Color.FromArgb(201, 209, 217);
            _btnArm.Glyph = "bolt";
            _btnArm.IconSize = IconSizeOption.Small;
            _btnArm.Location = new Point(61, 36);
            _btnArm.Name = "_btnArm";
            _btnArm.Size = new Size(44, 50);
            _btnArm.TabIndex = 6;
            _tip.SetToolTip(_btnArm, "Arm - AirSim has no stick arm-gesture like the real drone, this is the only arm lever.");
            _btnArm.UseVisualStyleBackColor = false;
            // 
            // _btnTakeoff
            // 
            _btnTakeoff.BackColor = Color.FromArgb(55, 62, 71);
            _btnTakeoff.Caption = "Takeoff";
            _btnTakeoff.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnTakeoff.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnTakeoff.FlatStyle = FlatStyle.Flat;
            _btnTakeoff.Font = new Font("Segoe UI", 9F);
            _btnTakeoff.ForeColor = Color.FromArgb(201, 209, 217);
            _btnTakeoff.Glyph = "takeoff";
            _btnTakeoff.IconSize = IconSizeOption.Small;
            _btnTakeoff.Location = new Point(111, 36);
            _btnTakeoff.Name = "_btnTakeoff";
            _btnTakeoff.Size = new Size(44, 50);
            _btnTakeoff.TabIndex = 7;
            _tip.SetToolTip(_btnTakeoff, "Takeoff - climbs to a default hover altitude.");
            _btnTakeoff.UseVisualStyleBackColor = false;
            // 
            // _btnLand
            // 
            _btnLand.BackColor = Color.FromArgb(55, 62, 71);
            _btnLand.Caption = "Land";
            _btnLand.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnLand.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnLand.FlatStyle = FlatStyle.Flat;
            _btnLand.Font = new Font("Segoe UI", 9F);
            _btnLand.ForeColor = Color.FromArgb(201, 209, 217);
            _btnLand.Glyph = "land";
            _btnLand.IconSize = IconSizeOption.Small;
            _btnLand.Location = new Point(161, 36);
            _btnLand.Name = "_btnLand";
            _btnLand.Size = new Size(44, 50);
            _btnLand.TabIndex = 8;
            _tip.SetToolTip(_btnLand, "Land.");
            _btnLand.UseVisualStyleBackColor = false;
            // 
            // _btnHover
            // 
            _btnHover.BackColor = Color.FromArgb(55, 62, 71);
            _btnHover.Caption = "Hover";
            _btnHover.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnHover.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnHover.FlatStyle = FlatStyle.Flat;
            _btnHover.Font = new Font("Segoe UI", 9F);
            _btnHover.ForeColor = Color.FromArgb(201, 209, 217);
            _btnHover.Glyph = "hover";
            _btnHover.IconSize = IconSizeOption.Small;
            _btnHover.Location = new Point(211, 36);
            _btnHover.Name = "_btnHover";
            _btnHover.Size = new Size(44, 50);
            _btnHover.TabIndex = 9;
            _tip.SetToolTip(_btnHover, "Hover - cancels whatever's in progress and holds position.");
            _btnHover.UseVisualStyleBackColor = false;
            // 
            // _btnSticksLive
            // 
            _btnSticksLive.BackColor = Color.FromArgb(55, 62, 71);
            _btnSticksLive.Caption = "Sticks";
            _btnSticksLive.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnSticksLive.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnSticksLive.FlatStyle = FlatStyle.Flat;
            _btnSticksLive.Font = new Font("Segoe UI", 9F);
            _btnSticksLive.ForeColor = Color.FromArgb(201, 209, 217);
            _btnSticksLive.Glyph = "joystick";
            _btnSticksLive.IconSize = IconSizeOption.Small;
            _btnSticksLive.Location = new Point(261, 36);
            _btnSticksLive.Name = "_btnSticksLive";
            _btnSticksLive.Size = new Size(44, 50);
            _btnSticksLive.TabIndex = 10;
            _tip.SetToolTip(_btnSticksLive, "Sticks: OFF - gates the flight-command loop.");
            _btnSticksLive.UseVisualStyleBackColor = false;
            // 
            // _btnDetect
            // 
            _btnDetect.BackColor = Color.FromArgb(55, 62, 71);
            _btnDetect.Caption = "Detect: OFF";
            _btnDetect.ContentMode = IconContentMode.IconAndText;
            _btnDetect.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnDetect.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnDetect.FlatStyle = FlatStyle.Flat;
            _btnDetect.Font = new Font("Segoe UI", 9F);
            _btnDetect.ForeColor = Color.FromArgb(201, 209, 217);
            _btnDetect.Glyph = "crosshair";
            _btnDetect.IconSize = IconSizeOption.Small;
            _btnDetect.Location = new Point(464, 43);
            _btnDetect.Name = "_btnDetect";
            _btnDetect.Size = new Size(112, 32);
            _btnDetect.TabIndex = 11;
            _btnDetect.UseVisualStyleBackColor = false;
            // 
            // _btnMap
            // 
            _btnMap.BackColor = Color.FromArgb(55, 62, 71);
            _btnMap.Caption = "Map";
            _btnMap.ContentMode = IconContentMode.IconAndText;
            _btnMap.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnMap.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnMap.FlatStyle = FlatStyle.Flat;
            _btnMap.Font = new Font("Segoe UI", 9F);
            _btnMap.ForeColor = Color.FromArgb(201, 209, 217);
            _btnMap.Glyph = "map";
            _btnMap.IconSize = IconSizeOption.Small;
            _btnMap.Location = new Point(582, 43);
            _btnMap.Name = "_btnMap";
            _btnMap.Size = new Size(76, 32);
            _btnMap.TabIndex = 12;
            _btnMap.UseVisualStyleBackColor = false;
            // 
            // _btn3D
            // 
            _btn3D.BackColor = Color.FromArgb(55, 62, 71);
            _btn3D.Caption = "3D View";
            _btn3D.ContentMode = IconContentMode.IconAndText;
            _btn3D.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btn3D.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btn3D.FlatStyle = FlatStyle.Flat;
            _btn3D.Font = new Font("Segoe UI", 9F);
            _btn3D.ForeColor = Color.FromArgb(201, 209, 217);
            _btn3D.Glyph = "axes3d";
            _btn3D.IconSize = IconSizeOption.Small;
            _btn3D.Location = new Point(664, 43);
            _btn3D.Name = "_btn3D";
            _btn3D.Size = new Size(92, 32);
            _btn3D.TabIndex = 13;
            _btn3D.UseVisualStyleBackColor = false;
            // 
            // _btnWaypoints
            // 
            _btnWaypoints.BackColor = Color.FromArgb(55, 62, 71);
            _btnWaypoints.Caption = "Waypoints";
            _btnWaypoints.ContentMode = IconContentMode.IconAndText;
            _btnWaypoints.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnWaypoints.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnWaypoints.FlatStyle = FlatStyle.Flat;
            _btnWaypoints.Font = new Font("Segoe UI", 9F);
            _btnWaypoints.ForeColor = Color.FromArgb(201, 209, 217);
            _btnWaypoints.Glyph = "route";
            _btnWaypoints.IconSize = IconSizeOption.Small;
            _btnWaypoints.Location = new Point(762, 43);
            _btnWaypoints.Name = "_btnWaypoints";
            _btnWaypoints.Size = new Size(104, 32);
            _btnWaypoints.TabIndex = 14;
            _btnWaypoints.UseVisualStyleBackColor = false;
            // 
            // _btnMarkPoint
            // 
            _btnMarkPoint.BackColor = Color.FromArgb(55, 62, 71);
            _btnMarkPoint.Caption = "Mark Point";
            _btnMarkPoint.ContentMode = IconContentMode.IconAndText;
            _btnMarkPoint.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnMarkPoint.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnMarkPoint.FlatStyle = FlatStyle.Flat;
            _btnMarkPoint.Font = new Font("Segoe UI", 9F);
            _btnMarkPoint.ForeColor = Color.FromArgb(201, 209, 217);
            _btnMarkPoint.Glyph = "pin";
            _btnMarkPoint.IconSize = IconSizeOption.Small;
            _btnMarkPoint.Location = new Point(872, 43);
            _btnMarkPoint.Name = "_btnMarkPoint";
            _btnMarkPoint.Size = new Size(112, 32);
            _btnMarkPoint.TabIndex = 15;
            _btnMarkPoint.UseVisualStyleBackColor = false;
            // 
            // _btnCloud
            // 
            _btnCloud.BackColor = Color.FromArgb(55, 62, 71);
            _btnCloud.Caption = "Cloud";
            _btnCloud.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnCloud.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnCloud.FlatStyle = FlatStyle.Flat;
            _btnCloud.ForeColor = Color.FromArgb(201, 209, 217);
            _btnCloud.Glyph = "cloud";
            _btnCloud.Location = new Point(11, 96);
            _btnCloud.Name = "_btnCloud";
            _btnCloud.Size = new Size(44, 50);
            _btnCloud.TabIndex = 16;
            _btnCloud.TextPosition = IconTextPosition.Bottom;
            _btnCloud.UseVisualStyleBackColor = false;
            // 
            // _btnCloudView
            // 
            _btnCloudView.BackColor = Color.FromArgb(55, 62, 71);
            _btnCloudView.Caption = "Cloud View";
            _btnCloudView.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnCloudView.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnCloudView.FlatStyle = FlatStyle.Flat;
            _btnCloudView.ForeColor = Color.FromArgb(201, 209, 217);
            _btnCloudView.Glyph = "orbit";
            _btnCloudView.Location = new Point(61, 96);
            _btnCloudView.Name = "_btnCloudView";
            _btnCloudView.Size = new Size(44, 50);
            _btnCloudView.TabIndex = 17;
            _btnCloudView.TextPosition = IconTextPosition.Bottom;
            _btnCloudView.UseVisualStyleBackColor = false;
            // 
            // _btnScene
            // 
            _btnScene.BackColor = Color.FromArgb(55, 62, 71);
            _btnScene.Caption = "Scene";
            _btnScene.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnScene.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnScene.FlatStyle = FlatStyle.Flat;
            _btnScene.ForeColor = Color.FromArgb(201, 209, 217);
            _btnScene.Glyph = "tree";
            _btnScene.Location = new Point(111, 96);
            _btnScene.Name = "_btnScene";
            _btnScene.Size = new Size(44, 50);
            _btnScene.TabIndex = 18;
            _btnScene.TextPosition = IconTextPosition.Bottom;
            _btnScene.UseVisualStyleBackColor = false;
            // 
            // _btnScan
            // 
            _btnScan.BackColor = Color.FromArgb(55, 62, 71);
            _btnScan.Caption = "Scan";
            _btnScan.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnScan.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnScan.FlatStyle = FlatStyle.Flat;
            _btnScan.ForeColor = Color.FromArgb(201, 209, 217);
            _btnScan.Glyph = "dish";
            _btnScan.Location = new Point(161, 96);
            _btnScan.Name = "_btnScan";
            _btnScan.Size = new Size(44, 50);
            _btnScan.TabIndex = 19;
            _btnScan.TextPosition = IconTextPosition.Bottom;
            _btnScan.UseVisualStyleBackColor = false;
            // 
            // _btnSaveLoc
            // 
            _btnSaveLoc.BackColor = Color.FromArgb(55, 62, 71);
            _btnSaveLoc.Caption = "Save Loc";
            _btnSaveLoc.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnSaveLoc.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnSaveLoc.FlatStyle = FlatStyle.Flat;
            _btnSaveLoc.ForeColor = Color.FromArgb(201, 209, 217);
            _btnSaveLoc.Glyph = "pin";
            _btnSaveLoc.Location = new Point(211, 96);
            _btnSaveLoc.Name = "_btnSaveLoc";
            _btnSaveLoc.Size = new Size(44, 50);
            _btnSaveLoc.TabIndex = 20;
            _btnSaveLoc.TextPosition = IconTextPosition.Bottom;
            _btnSaveLoc.UseVisualStyleBackColor = false;
            // 
            // _btnGoLoc
            // 
            _btnGoLoc.BackColor = Color.FromArgb(55, 62, 71);
            _btnGoLoc.Caption = "Go Loc";
            _btnGoLoc.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnGoLoc.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnGoLoc.FlatStyle = FlatStyle.Flat;
            _btnGoLoc.ForeColor = Color.FromArgb(201, 209, 217);
            _btnGoLoc.Glyph = "rocket";
            _btnGoLoc.Location = new Point(261, 96);
            _btnGoLoc.Name = "_btnGoLoc";
            _btnGoLoc.Size = new Size(44, 50);
            _btnGoLoc.TabIndex = 21;
            _btnGoLoc.TextPosition = IconTextPosition.Bottom;
            _btnGoLoc.UseVisualStyleBackColor = false;
            // 
            // _btnLinePass
            // 
            _btnLinePass.BackColor = Color.FromArgb(55, 62, 71);
            _btnLinePass.Caption = "Line Pass";
            _btnLinePass.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnLinePass.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnLinePass.FlatStyle = FlatStyle.Flat;
            _btnLinePass.ForeColor = Color.FromArgb(201, 209, 217);
            _btnLinePass.Glyph = "flag";
            _btnLinePass.Location = new Point(311, 96);
            _btnLinePass.Name = "_btnLinePass";
            _btnLinePass.Size = new Size(44, 50);
            _btnLinePass.TabIndex = 22;
            _btnLinePass.TextPosition = IconTextPosition.Bottom;
            _btnLinePass.UseVisualStyleBackColor = false;
            // 
            // _btnOrbitWizard
            // 
            _btnOrbitWizard.BackColor = Color.FromArgb(55, 62, 71);
            _btnOrbitWizard.Caption = "Auto Scan";
            _btnOrbitWizard.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnOrbitWizard.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnOrbitWizard.FlatStyle = FlatStyle.Flat;
            _btnOrbitWizard.ForeColor = Color.FromArgb(201, 209, 217);
            _btnOrbitWizard.Glyph = "wand";
            _btnOrbitWizard.Location = new Point(361, 96);
            _btnOrbitWizard.Name = "_btnOrbitWizard";
            _btnOrbitWizard.Size = new Size(44, 50);
            _btnOrbitWizard.TabIndex = 23;
            _btnOrbitWizard.TextPosition = IconTextPosition.Bottom;
            _btnOrbitWizard.UseVisualStyleBackColor = false;
            // 
            // _btnWorldMap
            // 
            _btnWorldMap.BackColor = Color.FromArgb(55, 62, 71);
            _btnWorldMap.Caption = "World Map";
            _btnWorldMap.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnWorldMap.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnWorldMap.FlatStyle = FlatStyle.Flat;
            _btnWorldMap.ForeColor = Color.FromArgb(201, 209, 217);
            _btnWorldMap.Glyph = "world";
            _btnWorldMap.Location = new Point(411, 96);
            _btnWorldMap.Name = "_btnWorldMap";
            _btnWorldMap.Size = new Size(44, 50);
            _btnWorldMap.TabIndex = 24;
            _btnWorldMap.TextPosition = IconTextPosition.Bottom;
            _btnWorldMap.UseVisualStyleBackColor = false;
            // 
            // _btnAutoTune
            // 
            _btnAutoTune.BackColor = Color.FromArgb(55, 62, 71);
            _btnAutoTune.Caption = "Auto-Tune";
            _btnAutoTune.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnAutoTune.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnAutoTune.FlatStyle = FlatStyle.Flat;
            _btnAutoTune.ForeColor = Color.FromArgb(201, 209, 217);
            _btnAutoTune.Glyph = "target";
            _btnAutoTune.Location = new Point(461, 96);
            _btnAutoTune.Name = "_btnAutoTune";
            _btnAutoTune.Size = new Size(44, 50);
            _btnAutoTune.TabIndex = 25;
            _btnAutoTune.TextPosition = IconTextPosition.Bottom;
            _btnAutoTune.UseVisualStyleBackColor = false;
            // 
            // _btnLines
            // 
            _btnLines.BackColor = Color.FromArgb(55, 62, 71);
            _btnLines.Caption = "Lines";
            _btnLines.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnLines.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnLines.FlatStyle = FlatStyle.Flat;
            _btnLines.ForeColor = Color.FromArgb(201, 209, 217);
            _btnLines.Glyph = "wireframe";
            _btnLines.Location = new Point(511, 96);
            _btnLines.Name = "_btnLines";
            _btnLines.Size = new Size(44, 50);
            _btnLines.TabIndex = 26;
            _btnLines.TextPosition = IconTextPosition.Bottom;
            _btnLines.UseVisualStyleBackColor = false;
            // 
            // _btnWorldGrid
            // 
            _btnWorldGrid.BackColor = Color.FromArgb(55, 62, 71);
            _btnWorldGrid.Caption = "World Grid";
            _btnWorldGrid.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnWorldGrid.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnWorldGrid.FlatStyle = FlatStyle.Flat;
            _btnWorldGrid.ForeColor = Color.FromArgb(201, 209, 217);
            _btnWorldGrid.Glyph = "grid";
            _btnWorldGrid.Location = new Point(561, 96);
            _btnWorldGrid.Name = "_btnWorldGrid";
            _btnWorldGrid.Size = new Size(44, 50);
            _btnWorldGrid.TabIndex = 27;
            _btnWorldGrid.TextPosition = IconTextPosition.Bottom;
            _btnWorldGrid.UseVisualStyleBackColor = false;
            // 
            // _btnSolidify
            // 
            _btnSolidify.BackColor = Color.FromArgb(55, 62, 71);
            _btnSolidify.Caption = "Solidify";
            _btnSolidify.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnSolidify.FlatAppearance.MouseOverBackColor = Color.FromArgb(14, 116, 144);
            _btnSolidify.FlatStyle = FlatStyle.Flat;
            _btnSolidify.ForeColor = Color.FromArgb(201, 209, 217);
            _btnSolidify.Glyph = "cube";
            _btnSolidify.Location = new Point(611, 96);
            _btnSolidify.Name = "_btnSolidify";
            _btnSolidify.Size = new Size(44, 50);
            _btnSolidify.TabIndex = 28;
            _btnSolidify.TextPosition = IconTextPosition.Bottom;
            _btnSolidify.UseVisualStyleBackColor = false;
            // 
            // _lblSurvey
            // 
            _lblSurvey.AutoSize = true;
            _lblSurvey.BackColor = Color.Transparent;
            _lblSurvey.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSurvey.Location = new Point(1044, 8);
            _lblSurvey.Name = "_lblSurvey";
            _lblSurvey.Size = new Size(0, 17);
            _lblSurvey.TabIndex = 11;
            // 
            // _cboSegModel
            // 
            _cboSegModel.BackColor = Color.FromArgb(55, 62, 71);
            _cboSegModel.DropDownStyle = ComboBoxStyle.DropDownList;
            _cboSegModel.FlatStyle = FlatStyle.Flat;
            _cboSegModel.Font = new Font("Segoe UI", 9F);
            _cboSegModel.ForeColor = Color.FromArgb(201, 209, 217);
            _cboSegModel.Location = new Point(104, 20);
            _cboSegModel.Name = "_cboSegModel";
            _cboSegModel.Size = new Size(99, 23);
            _cboSegModel.TabIndex = 13;
            _tip.SetToolTip(_cboSegModel, "Which YOLO-segmentation model feeds the cloud.");
            // 
            // _lblSegModel
            // 
            _lblSegModel.AutoSize = true;
            _lblSegModel.BackColor = Color.Transparent;
            _lblSegModel.ForeColor = Color.FromArgb(201, 209, 217);
            _lblSegModel.Location = new Point(9, 20);
            _lblSegModel.Name = "_lblSegModel";
            _lblSegModel.Size = new Size(71, 17);
            _lblSegModel.TabIndex = 12;
            _lblSegModel.Text = "Seg model";
            // 
            // _sldLineMergeRadius
            // 
            _sldLineMergeRadius.AutoSize = false;
            _sldLineMergeRadius.Location = new Point(9, 1163);
            _sldLineMergeRadius.Maximum = 30;
            _sldLineMergeRadius.Minimum = 1;
            _sldLineMergeRadius.Name = "_sldLineMergeRadius";
            _sldLineMergeRadius.Size = new Size(194, 28);
            _sldLineMergeRadius.TabIndex = 35;
            _sldLineMergeRadius.TickFrequency = 5;
            _sldLineMergeRadius.Value = 10;
            // 
            // _sldLineMinLength
            // 
            _sldLineMinLength.AutoSize = false;
            _sldLineMinLength.Location = new Point(9, 1219);
            _sldLineMinLength.Maximum = 60;
            _sldLineMinLength.Minimum = 1;
            _sldLineMinLength.Name = "_sldLineMinLength";
            _sldLineMinLength.Size = new Size(194, 28);
            _sldLineMinLength.TabIndex = 37;
            _sldLineMinLength.TickFrequency = 5;
            _sldLineMinLength.Value = 15;
            // 
            // _sldLineCollinearTol
            // 
            _sldLineCollinearTol.AutoSize = false;
            _sldLineCollinearTol.Location = new Point(9, 1276);
            _sldLineCollinearTol.Maximum = 45;
            _sldLineCollinearTol.Minimum = 1;
            _sldLineCollinearTol.Name = "_sldLineCollinearTol";
            _sldLineCollinearTol.Size = new Size(194, 28);
            _sldLineCollinearTol.TabIndex = 39;
            _sldLineCollinearTol.TickFrequency = 5;
            _sldLineCollinearTol.Value = 15;
            // 
            // _sldLineParallelAngleTol
            // 
            _sldLineParallelAngleTol.AutoSize = false;
            _sldLineParallelAngleTol.Location = new Point(9, 1333);
            _sldLineParallelAngleTol.Maximum = 30;
            _sldLineParallelAngleTol.Minimum = 1;
            _sldLineParallelAngleTol.Name = "_sldLineParallelAngleTol";
            _sldLineParallelAngleTol.Size = new Size(194, 28);
            _sldLineParallelAngleTol.TabIndex = 41;
            _sldLineParallelAngleTol.TickFrequency = 5;
            _sldLineParallelAngleTol.Value = 8;
            // 
            // _sldLineParallelOffsetTol
            // 
            _sldLineParallelOffsetTol.AutoSize = false;
            _sldLineParallelOffsetTol.Location = new Point(9, 1389);
            _sldLineParallelOffsetTol.Maximum = 60;
            _sldLineParallelOffsetTol.Minimum = 1;
            _sldLineParallelOffsetTol.Name = "_sldLineParallelOffsetTol";
            _sldLineParallelOffsetTol.Size = new Size(194, 28);
            _sldLineParallelOffsetTol.TabIndex = 43;
            _sldLineParallelOffsetTol.TickFrequency = 5;
            _sldLineParallelOffsetTol.Value = 12;
            // 
            // _sldLineParallelMaxGap
            // 
            _sldLineParallelMaxGap.AutoSize = false;
            _sldLineParallelMaxGap.Location = new Point(9, 1446);
            _sldLineParallelMaxGap.Maximum = 300;
            _sldLineParallelMaxGap.Minimum = 1;
            _sldLineParallelMaxGap.Name = "_sldLineParallelMaxGap";
            _sldLineParallelMaxGap.Size = new Size(194, 28);
            _sldLineParallelMaxGap.TabIndex = 45;
            _sldLineParallelMaxGap.TickFrequency = 20;
            _sldLineParallelMaxGap.Value = 40;
            // 
            // _sldLineMaxLiftLenM
            // 
            _sldLineMaxLiftLenM.AutoSize = false;
            _sldLineMaxLiftLenM.Location = new Point(9, 1503);
            _sldLineMaxLiftLenM.Maximum = 100;
            _sldLineMaxLiftLenM.Minimum = 1;
            _sldLineMaxLiftLenM.Name = "_sldLineMaxLiftLenM";
            _sldLineMaxLiftLenM.Size = new Size(194, 28);
            _sldLineMaxLiftLenM.TabIndex = 47;
            _sldLineMaxLiftLenM.TickFrequency = 10;
            _sldLineMaxLiftLenM.Value = 20;
            // 
            // _sldLineMinLiftLenM
            // 
            _sldLineMinLiftLenM.AutoSize = false;
            _sldLineMinLiftLenM.Location = new Point(9, 1559);
            _sldLineMinLiftLenM.Maximum = 20;
            _sldLineMinLiftLenM.Name = "_sldLineMinLiftLenM";
            _sldLineMinLiftLenM.Size = new Size(194, 28);
            _sldLineMinLiftLenM.TabIndex = 49;
            _sldLineMinLiftLenM.Value = 2;
            // 
            // _sldLineVerticalTol
            // 
            _sldLineVerticalTol.AutoSize = false;
            _sldLineVerticalTol.Location = new Point(9, 1616);
            _sldLineVerticalTol.Maximum = 45;
            _sldLineVerticalTol.Minimum = 1;
            _sldLineVerticalTol.Name = "_sldLineVerticalTol";
            _sldLineVerticalTol.Size = new Size(194, 28);
            _sldLineVerticalTol.TabIndex = 51;
            _sldLineVerticalTol.TickFrequency = 5;
            _sldLineVerticalTol.Value = 25;
            // 
            // _sldLineMaxWallHeightM
            // 
            _sldLineMaxWallHeightM.AutoSize = false;
            _sldLineMaxWallHeightM.Location = new Point(9, 1673);
            _sldLineMaxWallHeightM.Maximum = 100;
            _sldLineMaxWallHeightM.Minimum = 1;
            _sldLineMaxWallHeightM.Name = "_sldLineMaxWallHeightM";
            _sldLineMaxWallHeightM.Size = new Size(194, 28);
            _sldLineMaxWallHeightM.TabIndex = 53;
            _sldLineMaxWallHeightM.TickFrequency = 10;
            _sldLineMaxWallHeightM.Value = 30;
            // 
            // _sldLineCaptureMinTimeMs
            // 
            _sldLineCaptureMinTimeMs.AutoSize = false;
            _sldLineCaptureMinTimeMs.Location = new Point(9, 1729);
            _sldLineCaptureMinTimeMs.Maximum = 3000;
            _sldLineCaptureMinTimeMs.Name = "_sldLineCaptureMinTimeMs";
            _sldLineCaptureMinTimeMs.Size = new Size(194, 28);
            _sldLineCaptureMinTimeMs.TabIndex = 55;
            _sldLineCaptureMinTimeMs.TickFrequency = 250;
            _sldLineCaptureMinTimeMs.Value = 250;
            // 
            // _sldLineCaptureMinDistCm
            // 
            _sldLineCaptureMinDistCm.AutoSize = false;
            _sldLineCaptureMinDistCm.Location = new Point(9, 1786);
            _sldLineCaptureMinDistCm.Maximum = 500;
            _sldLineCaptureMinDistCm.Name = "_sldLineCaptureMinDistCm";
            _sldLineCaptureMinDistCm.Size = new Size(194, 28);
            _sldLineCaptureMinDistCm.TabIndex = 57;
            _sldLineCaptureMinDistCm.TickFrequency = 25;
            // 
            // _sldLineCaptureMinRotDeg
            // 
            _sldLineCaptureMinRotDeg.AutoSize = false;
            _sldLineCaptureMinRotDeg.Location = new Point(9, 1843);
            _sldLineCaptureMinRotDeg.Maximum = 45;
            _sldLineCaptureMinRotDeg.Name = "_sldLineCaptureMinRotDeg";
            _sldLineCaptureMinRotDeg.Size = new Size(194, 28);
            _sldLineCaptureMinRotDeg.TabIndex = 59;
            _sldLineCaptureMinRotDeg.TickFrequency = 5;
            // 
            // _btnLinesSweep
            // 
            _btnLinesSweep.BackColor = Color.FromArgb(55, 62, 71);
            _btnLinesSweep.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnLinesSweep.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnLinesSweep.FlatStyle = FlatStyle.Flat;
            _btnLinesSweep.Font = new Font("Segoe UI", 9F);
            _btnLinesSweep.ForeColor = Color.FromArgb(201, 209, 217);
            _btnLinesSweep.Location = new Point(9, 1879);
            _btnLinesSweep.Name = "_btnLinesSweep";
            _btnLinesSweep.Size = new Size(194, 29);
            _btnLinesSweep.TabIndex = 60;
            _btnLinesSweep.Text = "Run settings sweep";
            _btnLinesSweep.UseVisualStyleBackColor = false;
            //
            // _lblSecLsd
            //
            _lblSecLsd.AutoSize = true;
            _lblSecLsd.BackColor = Color.Transparent;
            _lblSecLsd.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSecLsd.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSecLsd.Location = new Point(9, 4770);
            _lblSecLsd.Name = "_lblSecLsd";
            _lblSecLsd.Size = new Size(104, 15);
            _lblSecLsd.TabIndex = 200;
            _lblSecLsd.Text = "LSD DETECTION (RAW)";
            //
            // _lblLineDetectScale
            //
            _lblLineDetectScale.AutoSize = true;
            _lblLineDetectScale.BackColor = Color.Transparent;
            _lblLineDetectScale.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineDetectScale.Location = new Point(9, 4794);
            _lblLineDetectScale.Name = "_lblLineDetectScale";
            _lblLineDetectScale.Size = new Size(104, 17);
            _lblLineDetectScale.TabIndex = 201;
            _lblLineDetectScale.Text = "Detection scale";
            //
            // _sldLineDetectScale
            //
            _sldLineDetectScale.AutoSize = false;
            _sldLineDetectScale.Location = new Point(9, 4814);
            _sldLineDetectScale.Maximum = 100;
            _sldLineDetectScale.Minimum = 30;
            _sldLineDetectScale.Name = "_sldLineDetectScale";
            _sldLineDetectScale.Size = new Size(194, 28);
            _sldLineDetectScale.TabIndex = 202;
            _sldLineDetectScale.TickFrequency = 10;
            _sldLineDetectScale.Value = 80;
            //
            // _lblLineDetectAngle
            //
            _lblLineDetectAngle.AutoSize = true;
            _lblLineDetectAngle.BackColor = Color.Transparent;
            _lblLineDetectAngle.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineDetectAngle.Location = new Point(9, 4851);
            _lblLineDetectAngle.Name = "_lblLineDetectAngle";
            _lblLineDetectAngle.Size = new Size(104, 17);
            _lblLineDetectAngle.TabIndex = 203;
            _lblLineDetectAngle.Text = "Detection angle tolerance";
            //
            // _sldLineDetectAngle
            //
            _sldLineDetectAngle.AutoSize = false;
            _sldLineDetectAngle.Location = new Point(9, 4871);
            _sldLineDetectAngle.Maximum = 45;
            _sldLineDetectAngle.Minimum = 5;
            _sldLineDetectAngle.Name = "_sldLineDetectAngle";
            _sldLineDetectAngle.Size = new Size(194, 28);
            _sldLineDetectAngle.TabIndex = 204;
            _sldLineDetectAngle.TickFrequency = 5;
            _sldLineDetectAngle.Value = 23;
            //
            // _lblLineDetectDensity
            //
            _lblLineDetectDensity.AutoSize = true;
            _lblLineDetectDensity.BackColor = Color.Transparent;
            _lblLineDetectDensity.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineDetectDensity.Location = new Point(9, 4908);
            _lblLineDetectDensity.Name = "_lblLineDetectDensity";
            _lblLineDetectDensity.Size = new Size(104, 17);
            _lblLineDetectDensity.TabIndex = 205;
            _lblLineDetectDensity.Text = "Detection density";
            //
            // _sldLineDetectDensity
            //
            _sldLineDetectDensity.AutoSize = false;
            _sldLineDetectDensity.Location = new Point(9, 4928);
            _sldLineDetectDensity.Maximum = 95;
            _sldLineDetectDensity.Minimum = 10;
            _sldLineDetectDensity.Name = "_sldLineDetectDensity";
            _sldLineDetectDensity.Size = new Size(194, 28);
            _sldLineDetectDensity.TabIndex = 206;
            _sldLineDetectDensity.TickFrequency = 10;
            _sldLineDetectDensity.Value = 70;
            //
            // _lblLineDetectMinLen
            //
            _lblLineDetectMinLen.AutoSize = true;
            _lblLineDetectMinLen.BackColor = Color.Transparent;
            _lblLineDetectMinLen.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineDetectMinLen.Location = new Point(9, 4965);
            _lblLineDetectMinLen.Name = "_lblLineDetectMinLen";
            _lblLineDetectMinLen.Size = new Size(104, 17);
            _lblLineDetectMinLen.TabIndex = 207;
            _lblLineDetectMinLen.Text = "Raw min segment length";
            //
            // _sldLineDetectMinLen
            //
            _sldLineDetectMinLen.AutoSize = false;
            _sldLineDetectMinLen.Location = new Point(9, 4985);
            _sldLineDetectMinLen.Maximum = 100;
            _sldLineDetectMinLen.Minimum = 3;
            _sldLineDetectMinLen.Name = "_sldLineDetectMinLen";
            _sldLineDetectMinLen.Size = new Size(194, 28);
            _sldLineDetectMinLen.TabIndex = 208;
            _sldLineDetectMinLen.TickFrequency = 10;
            _sldLineDetectMinLen.Value = 20;
            //
            // _chkSweepMergeRadius
            //
            _chkSweepMergeRadius.AutoSize = true;
            _chkSweepMergeRadius.BackColor = Color.Transparent;
            _chkSweepMergeRadius.ForeColor = Color.FromArgb(201, 209, 217);
            _chkSweepMergeRadius.Name = "_chkSweepMergeRadius";
            _chkSweepMergeRadius.Location = new Point(215, 1142);
            _chkSweepMergeRadius.Size = new Size( 65, 19);
            _chkSweepMergeRadius.TabIndex = 300;
            _chkSweepMergeRadius.Text = "Sweep";
            //
            // _numSweepStepsMergeRadius
            //
            _numSweepStepsMergeRadius.Maximum = 50;
            _numSweepStepsMergeRadius.Minimum = 2;
            _numSweepStepsMergeRadius.Name = "_numSweepStepsMergeRadius";
            _numSweepStepsMergeRadius.Location = new Point(280, 1142);
            _numSweepStepsMergeRadius.Size = new Size(45, 23);
            _numSweepStepsMergeRadius.TabIndex = 301;
            _numSweepStepsMergeRadius.Value = 5;
            //
            // _chkSweepMinLength
            //
            _chkSweepMinLength.AutoSize = true;
            _chkSweepMinLength.BackColor = Color.Transparent;
            _chkSweepMinLength.ForeColor = Color.FromArgb(201, 209, 217);
            _chkSweepMinLength.Name = "_chkSweepMinLength";
            _chkSweepMinLength.Location = new Point(215, 1199);
            _chkSweepMinLength.Size = new Size( 65, 19);
            _chkSweepMinLength.TabIndex = 302;
            _chkSweepMinLength.Text = "Sweep";
            //
            // _numSweepStepsMinLength
            //
            _numSweepStepsMinLength.Maximum = 50;
            _numSweepStepsMinLength.Minimum = 2;
            _numSweepStepsMinLength.Name = "_numSweepStepsMinLength";
            _numSweepStepsMinLength.Location = new Point(280, 1199);
            _numSweepStepsMinLength.Size = new Size(45, 23);
            _numSweepStepsMinLength.TabIndex = 303;
            _numSweepStepsMinLength.Value = 5;
            //
            // _chkSweepCollinearTol
            //
            _chkSweepCollinearTol.AutoSize = true;
            _chkSweepCollinearTol.BackColor = Color.Transparent;
            _chkSweepCollinearTol.ForeColor = Color.FromArgb(201, 209, 217);
            _chkSweepCollinearTol.Name = "_chkSweepCollinearTol";
            _chkSweepCollinearTol.Location = new Point(215, 1256);
            _chkSweepCollinearTol.Size = new Size( 65, 19);
            _chkSweepCollinearTol.TabIndex = 304;
            _chkSweepCollinearTol.Text = "Sweep";
            //
            // _numSweepStepsCollinearTol
            //
            _numSweepStepsCollinearTol.Maximum = 50;
            _numSweepStepsCollinearTol.Minimum = 2;
            _numSweepStepsCollinearTol.Name = "_numSweepStepsCollinearTol";
            _numSweepStepsCollinearTol.Location = new Point(280, 1256);
            _numSweepStepsCollinearTol.Size = new Size(45, 23);
            _numSweepStepsCollinearTol.TabIndex = 305;
            _numSweepStepsCollinearTol.Value = 5;
            //
            // _chkSweepParallelAngleTol
            //
            _chkSweepParallelAngleTol.AutoSize = true;
            _chkSweepParallelAngleTol.BackColor = Color.Transparent;
            _chkSweepParallelAngleTol.ForeColor = Color.FromArgb(201, 209, 217);
            _chkSweepParallelAngleTol.Name = "_chkSweepParallelAngleTol";
            _chkSweepParallelAngleTol.Location = new Point(215, 1312);
            _chkSweepParallelAngleTol.Size = new Size( 65, 19);
            _chkSweepParallelAngleTol.TabIndex = 306;
            _chkSweepParallelAngleTol.Text = "Sweep";
            //
            // _numSweepStepsParallelAngleTol
            //
            _numSweepStepsParallelAngleTol.Maximum = 50;
            _numSweepStepsParallelAngleTol.Minimum = 2;
            _numSweepStepsParallelAngleTol.Name = "_numSweepStepsParallelAngleTol";
            _numSweepStepsParallelAngleTol.Location = new Point(280, 1312);
            _numSweepStepsParallelAngleTol.Size = new Size(45, 23);
            _numSweepStepsParallelAngleTol.TabIndex = 307;
            _numSweepStepsParallelAngleTol.Value = 5;
            //
            // _chkSweepParallelOffsetTol
            //
            _chkSweepParallelOffsetTol.AutoSize = true;
            _chkSweepParallelOffsetTol.BackColor = Color.Transparent;
            _chkSweepParallelOffsetTol.ForeColor = Color.FromArgb(201, 209, 217);
            _chkSweepParallelOffsetTol.Name = "_chkSweepParallelOffsetTol";
            _chkSweepParallelOffsetTol.Location = new Point(215, 1369);
            _chkSweepParallelOffsetTol.Size = new Size( 65, 19);
            _chkSweepParallelOffsetTol.TabIndex = 308;
            _chkSweepParallelOffsetTol.Text = "Sweep";
            //
            // _numSweepStepsParallelOffsetTol
            //
            _numSweepStepsParallelOffsetTol.Maximum = 50;
            _numSweepStepsParallelOffsetTol.Minimum = 2;
            _numSweepStepsParallelOffsetTol.Name = "_numSweepStepsParallelOffsetTol";
            _numSweepStepsParallelOffsetTol.Location = new Point(280, 1369);
            _numSweepStepsParallelOffsetTol.Size = new Size(45, 23);
            _numSweepStepsParallelOffsetTol.TabIndex = 309;
            _numSweepStepsParallelOffsetTol.Value = 5;
            //
            // _chkSweepParallelMaxGap
            //
            _chkSweepParallelMaxGap.AutoSize = true;
            _chkSweepParallelMaxGap.BackColor = Color.Transparent;
            _chkSweepParallelMaxGap.ForeColor = Color.FromArgb(201, 209, 217);
            _chkSweepParallelMaxGap.Name = "_chkSweepParallelMaxGap";
            _chkSweepParallelMaxGap.Location = new Point(215, 1426);
            _chkSweepParallelMaxGap.Size = new Size( 65, 19);
            _chkSweepParallelMaxGap.TabIndex = 310;
            _chkSweepParallelMaxGap.Text = "Sweep";
            //
            // _numSweepStepsParallelMaxGap
            //
            _numSweepStepsParallelMaxGap.Maximum = 50;
            _numSweepStepsParallelMaxGap.Minimum = 2;
            _numSweepStepsParallelMaxGap.Name = "_numSweepStepsParallelMaxGap";
            _numSweepStepsParallelMaxGap.Location = new Point(280, 1426);
            _numSweepStepsParallelMaxGap.Size = new Size(45, 23);
            _numSweepStepsParallelMaxGap.TabIndex = 311;
            _numSweepStepsParallelMaxGap.Value = 5;
            //
            // _chkSweepMaxLiftLen
            //
            _chkSweepMaxLiftLen.AutoSize = true;
            _chkSweepMaxLiftLen.BackColor = Color.Transparent;
            _chkSweepMaxLiftLen.ForeColor = Color.FromArgb(201, 209, 217);
            _chkSweepMaxLiftLen.Name = "_chkSweepMaxLiftLen";
            _chkSweepMaxLiftLen.Location = new Point(215, 1482);
            _chkSweepMaxLiftLen.Size = new Size( 65, 19);
            _chkSweepMaxLiftLen.TabIndex = 312;
            _chkSweepMaxLiftLen.Text = "Sweep";
            //
            // _numSweepStepsMaxLiftLen
            //
            _numSweepStepsMaxLiftLen.Maximum = 50;
            _numSweepStepsMaxLiftLen.Minimum = 2;
            _numSweepStepsMaxLiftLen.Name = "_numSweepStepsMaxLiftLen";
            _numSweepStepsMaxLiftLen.Location = new Point(280, 1482);
            _numSweepStepsMaxLiftLen.Size = new Size(45, 23);
            _numSweepStepsMaxLiftLen.TabIndex = 313;
            _numSweepStepsMaxLiftLen.Value = 5;
            //
            // _chkSweepMinLiftLen
            //
            _chkSweepMinLiftLen.AutoSize = true;
            _chkSweepMinLiftLen.BackColor = Color.Transparent;
            _chkSweepMinLiftLen.ForeColor = Color.FromArgb(201, 209, 217);
            _chkSweepMinLiftLen.Name = "_chkSweepMinLiftLen";
            _chkSweepMinLiftLen.Location = new Point(215, 1539);
            _chkSweepMinLiftLen.Size = new Size( 65, 19);
            _chkSweepMinLiftLen.TabIndex = 314;
            _chkSweepMinLiftLen.Text = "Sweep";
            //
            // _numSweepStepsMinLiftLen
            //
            _numSweepStepsMinLiftLen.Maximum = 50;
            _numSweepStepsMinLiftLen.Minimum = 2;
            _numSweepStepsMinLiftLen.Name = "_numSweepStepsMinLiftLen";
            _numSweepStepsMinLiftLen.Location = new Point(280, 1539);
            _numSweepStepsMinLiftLen.Size = new Size(45, 23);
            _numSweepStepsMinLiftLen.TabIndex = 315;
            _numSweepStepsMinLiftLen.Value = 5;
            //
            // _chkSweepVerticalTol
            //
            _chkSweepVerticalTol.AutoSize = true;
            _chkSweepVerticalTol.BackColor = Color.Transparent;
            _chkSweepVerticalTol.ForeColor = Color.FromArgb(201, 209, 217);
            _chkSweepVerticalTol.Name = "_chkSweepVerticalTol";
            _chkSweepVerticalTol.Location = new Point(215, 1596);
            _chkSweepVerticalTol.Size = new Size( 65, 19);
            _chkSweepVerticalTol.TabIndex = 316;
            _chkSweepVerticalTol.Text = "Sweep";
            //
            // _numSweepStepsVerticalTol
            //
            _numSweepStepsVerticalTol.Maximum = 50;
            _numSweepStepsVerticalTol.Minimum = 2;
            _numSweepStepsVerticalTol.Name = "_numSweepStepsVerticalTol";
            _numSweepStepsVerticalTol.Location = new Point(280, 1596);
            _numSweepStepsVerticalTol.Size = new Size(45, 23);
            _numSweepStepsVerticalTol.TabIndex = 317;
            _numSweepStepsVerticalTol.Value = 5;
            //
            // _chkSweepMaxWallHeight
            //
            _chkSweepMaxWallHeight.AutoSize = true;
            _chkSweepMaxWallHeight.BackColor = Color.Transparent;
            _chkSweepMaxWallHeight.ForeColor = Color.FromArgb(201, 209, 217);
            _chkSweepMaxWallHeight.Name = "_chkSweepMaxWallHeight";
            _chkSweepMaxWallHeight.Location = new Point(215, 1652);
            _chkSweepMaxWallHeight.Size = new Size( 65, 19);
            _chkSweepMaxWallHeight.TabIndex = 318;
            _chkSweepMaxWallHeight.Text = "Sweep";
            //
            // _numSweepStepsMaxWallHeight
            //
            _numSweepStepsMaxWallHeight.Maximum = 50;
            _numSweepStepsMaxWallHeight.Minimum = 2;
            _numSweepStepsMaxWallHeight.Name = "_numSweepStepsMaxWallHeight";
            _numSweepStepsMaxWallHeight.Location = new Point(280, 1652);
            _numSweepStepsMaxWallHeight.Size = new Size(45, 23);
            _numSweepStepsMaxWallHeight.TabIndex = 319;
            _numSweepStepsMaxWallHeight.Value = 5;
            //
            // _chkSweepDetectScale
            //
            _chkSweepDetectScale.AutoSize = true;
            _chkSweepDetectScale.BackColor = Color.Transparent;
            _chkSweepDetectScale.ForeColor = Color.FromArgb(201, 209, 217);
            _chkSweepDetectScale.Name = "_chkSweepDetectScale";
            _chkSweepDetectScale.Location = new Point(215, 4794);
            _chkSweepDetectScale.Size = new Size( 65, 19);
            _chkSweepDetectScale.TabIndex = 320;
            _chkSweepDetectScale.Text = "Sweep";
            //
            // _numSweepStepsDetectScale
            //
            _numSweepStepsDetectScale.Maximum = 50;
            _numSweepStepsDetectScale.Minimum = 2;
            _numSweepStepsDetectScale.Name = "_numSweepStepsDetectScale";
            _numSweepStepsDetectScale.Location = new Point(280, 4794);
            _numSweepStepsDetectScale.Size = new Size(45, 23);
            _numSweepStepsDetectScale.TabIndex = 321;
            _numSweepStepsDetectScale.Value = 5;
            //
            // _chkSweepDetectAngle
            //
            _chkSweepDetectAngle.AutoSize = true;
            _chkSweepDetectAngle.BackColor = Color.Transparent;
            _chkSweepDetectAngle.ForeColor = Color.FromArgb(201, 209, 217);
            _chkSweepDetectAngle.Name = "_chkSweepDetectAngle";
            _chkSweepDetectAngle.Location = new Point(215, 4851);
            _chkSweepDetectAngle.Size = new Size( 65, 19);
            _chkSweepDetectAngle.TabIndex = 322;
            _chkSweepDetectAngle.Text = "Sweep";
            //
            // _numSweepStepsDetectAngle
            //
            _numSweepStepsDetectAngle.Maximum = 50;
            _numSweepStepsDetectAngle.Minimum = 2;
            _numSweepStepsDetectAngle.Name = "_numSweepStepsDetectAngle";
            _numSweepStepsDetectAngle.Location = new Point(280, 4851);
            _numSweepStepsDetectAngle.Size = new Size(45, 23);
            _numSweepStepsDetectAngle.TabIndex = 323;
            _numSweepStepsDetectAngle.Value = 5;
            //
            // _chkSweepDetectDensity
            //
            _chkSweepDetectDensity.AutoSize = true;
            _chkSweepDetectDensity.BackColor = Color.Transparent;
            _chkSweepDetectDensity.ForeColor = Color.FromArgb(201, 209, 217);
            _chkSweepDetectDensity.Name = "_chkSweepDetectDensity";
            _chkSweepDetectDensity.Location = new Point(215, 4908);
            _chkSweepDetectDensity.Size = new Size( 65, 19);
            _chkSweepDetectDensity.TabIndex = 324;
            _chkSweepDetectDensity.Text = "Sweep";
            //
            // _numSweepStepsDetectDensity
            //
            _numSweepStepsDetectDensity.Maximum = 50;
            _numSweepStepsDetectDensity.Minimum = 2;
            _numSweepStepsDetectDensity.Name = "_numSweepStepsDetectDensity";
            _numSweepStepsDetectDensity.Location = new Point(280, 4908);
            _numSweepStepsDetectDensity.Size = new Size(45, 23);
            _numSweepStepsDetectDensity.TabIndex = 325;
            _numSweepStepsDetectDensity.Value = 5;
            //
            // _chkSweepDetectMinLen
            //
            _chkSweepDetectMinLen.AutoSize = true;
            _chkSweepDetectMinLen.BackColor = Color.Transparent;
            _chkSweepDetectMinLen.ForeColor = Color.FromArgb(201, 209, 217);
            _chkSweepDetectMinLen.Name = "_chkSweepDetectMinLen";
            _chkSweepDetectMinLen.Location = new Point(215, 4965);
            _chkSweepDetectMinLen.Size = new Size( 65, 19);
            _chkSweepDetectMinLen.TabIndex = 326;
            _chkSweepDetectMinLen.Text = "Sweep";
            //
            // _numSweepStepsDetectMinLen
            //
            _numSweepStepsDetectMinLen.Maximum = 50;
            _numSweepStepsDetectMinLen.Minimum = 2;
            _numSweepStepsDetectMinLen.Name = "_numSweepStepsDetectMinLen";
            _numSweepStepsDetectMinLen.Location = new Point(280, 4965);
            _numSweepStepsDetectMinLen.Size = new Size(45, 23);
            _numSweepStepsDetectMinLen.TabIndex = 327;
            _numSweepStepsDetectMinLen.Value = 5;
            //
            // _lblSecSweep
            //
            _lblSecSweep.AutoSize = true;
            _lblSecSweep.BackColor = Color.Transparent;
            _lblSecSweep.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSecSweep.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSecSweep.Location = new Point(9, 5025);
            _lblSecSweep.Name = "_lblSecSweep";
            _lblSecSweep.Size = new Size(104, 15);
            _lblSecSweep.TabIndex = 328;
            _lblSecSweep.Text = "LIVE SWEEP (no flight)";
            //
            // _lblSweepDelay
            //
            _lblSweepDelay.AutoSize = true;
            _lblSweepDelay.BackColor = Color.Transparent;
            _lblSweepDelay.ForeColor = Color.FromArgb(201, 209, 217);
            _lblSweepDelay.Location = new Point(9, 5049);
            _lblSweepDelay.Name = "_lblSweepDelay";
            _lblSweepDelay.Size = new Size(140, 17);
            _lblSweepDelay.TabIndex = 329;
            _lblSweepDelay.Text = "Delay between combos";
            //
            // _numSweepDelayMs
            //
            _numSweepDelayMs.Location = new Point(9, 5069);
            _numSweepDelayMs.Maximum = 10000;
            _numSweepDelayMs.Minimum = 100;
            _numSweepDelayMs.Increment = 100;
            _numSweepDelayMs.Name = "_numSweepDelayMs";
            _numSweepDelayMs.Size = new Size(80, 23);
            _numSweepDelayMs.TabIndex = 330;
            _numSweepDelayMs.Value = 1200;
            //
            // _lblSweepDelayUnit
            //
            _lblSweepDelayUnit.AutoSize = true;
            _lblSweepDelayUnit.BackColor = Color.Transparent;
            _lblSweepDelayUnit.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSweepDelayUnit.Location = new Point(95, 5073);
            _lblSweepDelayUnit.Name = "_lblSweepDelayUnit";
            _lblSweepDelayUnit.Size = new Size(30, 17);
            _lblSweepDelayUnit.TabIndex = 331;
            _lblSweepDelayUnit.Text = "ms";
            //
            // _btnLiveSweep
            //
            _btnLiveSweep.BackColor = Color.FromArgb(55, 62, 71);
            _btnLiveSweep.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnLiveSweep.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnLiveSweep.FlatStyle = FlatStyle.Flat;
            _btnLiveSweep.Font = new Font("Segoe UI", 9F);
            _btnLiveSweep.ForeColor = Color.FromArgb(201, 209, 217);
            _btnLiveSweep.Location = new Point(9, 5102);
            _btnLiveSweep.Name = "_btnLiveSweep";
            _btnLiveSweep.Size = new Size(194, 29);
            _btnLiveSweep.TabIndex = 332;
            _btnLiveSweep.Text = "Start live sweep";
            _btnLiveSweep.UseVisualStyleBackColor = false;
            //
            // _btnLiveSweepPrev
            //
            _btnLiveSweepPrev.BackColor = Color.FromArgb(55, 62, 71);
            _btnLiveSweepPrev.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnLiveSweepPrev.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnLiveSweepPrev.FlatStyle = FlatStyle.Flat;
            _btnLiveSweepPrev.Font = new Font("Segoe UI", 9F);
            _btnLiveSweepPrev.ForeColor = Color.FromArgb(201, 209, 217);
            _btnLiveSweepPrev.Location = new Point(9, 5137);
            _btnLiveSweepPrev.Name = "_btnLiveSweepPrev";
            _btnLiveSweepPrev.Size = new Size(95, 29);
            _btnLiveSweepPrev.TabIndex = 333;
            _btnLiveSweepPrev.Text = "◀ Prev";
            _btnLiveSweepPrev.UseVisualStyleBackColor = false;
            //
            // _btnLiveSweepNext
            //
            _btnLiveSweepNext.BackColor = Color.FromArgb(55, 62, 71);
            _btnLiveSweepNext.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnLiveSweepNext.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnLiveSweepNext.FlatStyle = FlatStyle.Flat;
            _btnLiveSweepNext.Font = new Font("Segoe UI", 9F);
            _btnLiveSweepNext.ForeColor = Color.FromArgb(201, 209, 217);
            _btnLiveSweepNext.Location = new Point(108, 5137);
            _btnLiveSweepNext.Name = "_btnLiveSweepNext";
            _btnLiveSweepNext.Size = new Size(95, 29);
            _btnLiveSweepNext.TabIndex = 334;
            _btnLiveSweepNext.Text = "Next ▶";
            _btnLiveSweepNext.UseVisualStyleBackColor = false;
            //
            // _lblLiveSweepStatus
            //
            _lblLiveSweepStatus.AutoSize = false;
            _lblLiveSweepStatus.BackColor = Color.Transparent;
            _lblLiveSweepStatus.ForeColor = Color.FromArgb(139, 148, 158);
            _lblLiveSweepStatus.Location = new Point(9, 5172);
            _lblLiveSweepStatus.Name = "_lblLiveSweepStatus";
            _lblLiveSweepStatus.Size = new Size(196, 60);
            _lblLiveSweepStatus.TabIndex = 335;
            _lblLiveSweepStatus.Text = "Sweep: idle";
            //
            // _btnRecordFlight
            // 
            _btnRecordFlight.BackColor = Color.FromArgb(55, 62, 71);
            _btnRecordFlight.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnRecordFlight.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnRecordFlight.FlatStyle = FlatStyle.Flat;
            _btnRecordFlight.Font = new Font("Segoe UI", 9F);
            _btnRecordFlight.ForeColor = Color.FromArgb(201, 209, 217);
            _btnRecordFlight.Location = new Point(9, 1952);
            _btnRecordFlight.Name = "_btnRecordFlight";
            _btnRecordFlight.Size = new Size(194, 32);
            _btnRecordFlight.TabIndex = 62;
            _btnRecordFlight.Text = "Record flight";
            _btnRecordFlight.UseVisualStyleBackColor = false;
            // 
            // _btnPlayFlight
            // 
            _btnPlayFlight.BackColor = Color.FromArgb(55, 62, 71);
            _btnPlayFlight.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnPlayFlight.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnPlayFlight.FlatStyle = FlatStyle.Flat;
            _btnPlayFlight.Font = new Font("Segoe UI", 9F);
            _btnPlayFlight.ForeColor = Color.FromArgb(201, 209, 217);
            _btnPlayFlight.Location = new Point(9, 1990);
            _btnPlayFlight.Name = "_btnPlayFlight";
            _btnPlayFlight.Size = new Size(194, 32);
            _btnPlayFlight.TabIndex = 63;
            _btnPlayFlight.Text = "Play flight";
            _btnPlayFlight.UseVisualStyleBackColor = false;
            // 
            // _btnSaveFlight
            // 
            _btnSaveFlight.BackColor = Color.FromArgb(55, 62, 71);
            _btnSaveFlight.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnSaveFlight.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnSaveFlight.FlatStyle = FlatStyle.Flat;
            _btnSaveFlight.Font = new Font("Segoe UI", 9F);
            _btnSaveFlight.ForeColor = Color.FromArgb(201, 209, 217);
            _btnSaveFlight.Location = new Point(9, 2029);
            _btnSaveFlight.Name = "_btnSaveFlight";
            _btnSaveFlight.Size = new Size(194, 29);
            _btnSaveFlight.TabIndex = 64;
            _btnSaveFlight.Text = "Save recording...";
            _btnSaveFlight.UseVisualStyleBackColor = false;
            // 
            // _btnLoadFlight
            // 
            _btnLoadFlight.BackColor = Color.FromArgb(55, 62, 71);
            _btnLoadFlight.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnLoadFlight.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnLoadFlight.FlatStyle = FlatStyle.Flat;
            _btnLoadFlight.Font = new Font("Segoe UI", 9F);
            _btnLoadFlight.ForeColor = Color.FromArgb(201, 209, 217);
            _btnLoadFlight.Location = new Point(9, 2065);
            _btnLoadFlight.Name = "_btnLoadFlight";
            _btnLoadFlight.Size = new Size(194, 29);
            _btnLoadFlight.TabIndex = 65;
            _btnLoadFlight.Text = "Load recording...";
            _btnLoadFlight.UseVisualStyleBackColor = false;
            // 
            // _lblFlightRecStatus
            // 
            _lblFlightRecStatus.BackColor = Color.Transparent;
            _lblFlightRecStatus.ForeColor = Color.FromArgb(139, 148, 158);
            _lblFlightRecStatus.Location = new Point(9, 2101);
            _lblFlightRecStatus.MaximumSize = new Size(186, 0);
            _lblFlightRecStatus.Name = "_lblFlightRecStatus";
            _lblFlightRecStatus.Size = new Size(186, 0);
            _lblFlightRecStatus.TabIndex = 66;
            _lblFlightRecStatus.Text = "No recording loaded.";
            // 
            // _sldWorldGridSpacingM
            // 
            _sldWorldGridSpacingM.Location = new Point(9, 2203);
            _sldWorldGridSpacingM.Name = "_sldWorldGridSpacingM";
            _sldWorldGridSpacingM.Size = new Size(194, 45);
            _sldWorldGridSpacingM.TabIndex = 69;
            // 
            // _sldWorldGridRadiusM
            // 
            _sldWorldGridRadiusM.Location = new Point(9, 2260);
            _sldWorldGridRadiusM.Name = "_sldWorldGridRadiusM";
            _sldWorldGridRadiusM.Size = new Size(194, 45);
            _sldWorldGridRadiusM.TabIndex = 71;
            // 
            // _chkUnifyAnimals
            // 
            _chkUnifyAnimals.AutoSize = true;
            _chkUnifyAnimals.BackColor = Color.Transparent;
            _chkUnifyAnimals.ForeColor = Color.FromArgb(201, 209, 217);
            _chkUnifyAnimals.Location = new Point(9, 780);
            _chkUnifyAnimals.Name = "_chkUnifyAnimals";
            _chkUnifyAnimals.Size = new Size(143, 21);
            _chkUnifyAnimals.TabIndex = 22;
            _chkUnifyAnimals.Text = "Unify animal classes";
            _chkUnifyAnimals.UseVisualStyleBackColor = false;
            // 
            // _chkAnimalsOnly
            // 
            _chkAnimalsOnly.AutoSize = true;
            _chkAnimalsOnly.BackColor = Color.Transparent;
            _chkAnimalsOnly.ForeColor = Color.FromArgb(201, 209, 217);
            _chkAnimalsOnly.Location = new Point(9, 811);
            _chkAnimalsOnly.Name = "_chkAnimalsOnly";
            _chkAnimalsOnly.Size = new Size(100, 21);
            _chkAnimalsOnly.TabIndex = 23;
            _chkAnimalsOnly.Text = "Animals only";
            _chkAnimalsOnly.UseVisualStyleBackColor = false;
            // 
            // _sldMinDetectConf
            // 
            _sldMinDetectConf.AutoSize = false;
            _sldMinDetectConf.Location = new Point(9, 864);
            _sldMinDetectConf.Maximum = 95;
            _sldMinDetectConf.Name = "_sldMinDetectConf";
            _sldMinDetectConf.Size = new Size(194, 28);
            _sldMinDetectConf.TabIndex = 25;
            _sldMinDetectConf.TickFrequency = 10;
            _sldMinDetectConf.Value = 35;
            // 
            // _sldCarveRadius
            // 
            _sldCarveRadius.AutoSize = false;
            _sldCarveRadius.Location = new Point(9, 957);
            _sldCarveRadius.Maximum = 500;
            _sldCarveRadius.Minimum = 50;
            _sldCarveRadius.Name = "_sldCarveRadius";
            _sldCarveRadius.Size = new Size(194, 28);
            _sldCarveRadius.TabIndex = 28;
            _sldCarveRadius.TickFrequency = 50;
            _sldCarveRadius.Value = 300;
            // 
            // _sldCarveHeight
            // 
            _sldCarveHeight.AutoSize = false;
            _sldCarveHeight.Location = new Point(9, 1013);
            _sldCarveHeight.Maximum = 500;
            _sldCarveHeight.Minimum = 50;
            _sldCarveHeight.Name = "_sldCarveHeight";
            _sldCarveHeight.Size = new Size(194, 28);
            _sldCarveHeight.TabIndex = 30;
            _sldCarveHeight.TickFrequency = 50;
            _sldCarveHeight.Value = 300;
            // 
            // _sldCarveVoxel
            // 
            _sldCarveVoxel.AutoSize = false;
            _sldCarveVoxel.Location = new Point(9, 1070);
            _sldCarveVoxel.Maximum = 30;
            _sldCarveVoxel.Minimum = 2;
            _sldCarveVoxel.Name = "_sldCarveVoxel";
            _sldCarveVoxel.Size = new Size(194, 28);
            _sldCarveVoxel.TabIndex = 32;
            _sldCarveVoxel.TickFrequency = 2;
            _sldCarveVoxel.Value = 10;
            // 
            // _detectLog
            // 
            _detectLog.AutoEllipsis = true;
            _detectLog.BackColor = Color.FromArgb(45, 51, 59);
            _detectLog.ForeColor = Color.FromArgb(139, 148, 158);
            _detectLog.Location = new Point(12, 283);
            _detectLog.Name = "_detectLog";
            _detectLog.Padding = new Padding(6, 3, 6, 3);
            _detectLog.Size = new Size(620, 23);
            _detectLog.TabIndex = 4;
            _detectLog.Text = "YOLO: off";
            // 
            // _telemetry
            // 
            _telemetry.BackColor = Color.Transparent;
            _telemetry.ForeColor = Color.Blue;
            _telemetry.Location = new Point(12, 12);
            _telemetry.Name = "_telemetry";
            _telemetry.Padding = new Padding(8, 9, 8, 9);
            _telemetry.Size = new Size(340, 133);
            _telemetry.TabIndex = 0;
            _telemetry.Text = "no telemetry yet";
            // 
            // _altCorrectionLight
            // 
            _altCorrectionLight.BackColor = Color.DimGray;
            _altCorrectionLight.BorderStyle = BorderStyle.FixedSingle;
            _altCorrectionLight.Location = new Point(136, 171);
            _altCorrectionLight.Name = "_altCorrectionLight";
            _altCorrectionLight.Size = new Size(14, 16);
            _altCorrectionLight.TabIndex = 1;
            _tip.SetToolTip(_altCorrectionLight, "Lights up while the altitude-hold PID is actively correcting.");
            // 
            // _horizCorrectionLight
            // 
            _horizCorrectionLight.BackColor = Color.DimGray;
            _horizCorrectionLight.BorderStyle = BorderStyle.FixedSingle;
            _horizCorrectionLight.Location = new Point(156, 171);
            _horizCorrectionLight.Name = "_horizCorrectionLight";
            _horizCorrectionLight.Size = new Size(14, 16);
            _horizCorrectionLight.TabIndex = 2;
            _tip.SetToolTip(_horizCorrectionLight, "Lights up while the horizontal-position hold is actively correcting drift.");
            // 
            // _yawCorrectionLight
            // 
            _yawCorrectionLight.BackColor = Color.DimGray;
            _yawCorrectionLight.BorderStyle = BorderStyle.FixedSingle;
            _yawCorrectionLight.Location = new Point(176, 171);
            _yawCorrectionLight.Name = "_yawCorrectionLight";
            _yawCorrectionLight.Size = new Size(14, 16);
            _yawCorrectionLight.TabIndex = 3;
            _tip.SetToolTip(_yawCorrectionLight, "Lights up while the heading hold is actively correcting drift.");
            // 
            // _btnToggleControls
            // 
            _btnToggleControls.BackColor = Color.FromArgb(55, 62, 71);
            _btnToggleControls.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnToggleControls.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnToggleControls.FlatStyle = FlatStyle.Flat;
            _btnToggleControls.Font = new Font("Segoe UI", 9F);
            _btnToggleControls.ForeColor = Color.FromArgb(201, 209, 217);
            _btnToggleControls.Location = new Point(9, 2532);
            _btnToggleControls.Name = "_btnToggleControls";
            _btnToggleControls.Size = new Size(194, 29);
            _btnToggleControls.TabIndex = 79;
            _btnToggleControls.Text = "Hide Controls";
            _btnToggleControls.UseVisualStyleBackColor = false;
            // 
            // _chkShowMiniMap
            // 
            _chkShowMiniMap.AutoSize = true;
            _chkShowMiniMap.BackColor = Color.Transparent;
            _chkShowMiniMap.Checked = true;
            _chkShowMiniMap.CheckState = CheckState.Checked;
            _chkShowMiniMap.ForeColor = Color.FromArgb(201, 209, 217);
            _chkShowMiniMap.Location = new Point(9, 2568);
            _chkShowMiniMap.Name = "_chkShowMiniMap";
            _chkShowMiniMap.Size = new Size(117, 21);
            _chkShowMiniMap.TabIndex = 80;
            _chkShowMiniMap.Text = "Show mini-map";
            _chkShowMiniMap.UseVisualStyleBackColor = false;
            // 
            // _btnPhoto
            // 
            _btnPhoto.BackColor = Color.FromArgb(55, 62, 71);
            _btnPhoto.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnPhoto.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnPhoto.FlatStyle = FlatStyle.Flat;
            _btnPhoto.Font = new Font("Segoe UI", 9F);
            _btnPhoto.ForeColor = Color.FromArgb(201, 209, 217);
            _btnPhoto.Location = new Point(9, 2332);
            _btnPhoto.Name = "_btnPhoto";
            _btnPhoto.Size = new Size(194, 29);
            _btnPhoto.TabIndex = 73;
            _btnPhoto.Text = "Photo";
            _btnPhoto.UseVisualStyleBackColor = false;
            // 
            // _btnRecord
            // 
            _btnRecord.BackColor = Color.FromArgb(55, 62, 71);
            _btnRecord.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnRecord.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnRecord.FlatStyle = FlatStyle.Flat;
            _btnRecord.Font = new Font("Segoe UI", 9F);
            _btnRecord.ForeColor = Color.FromArgb(201, 209, 217);
            _btnRecord.Location = new Point(9, 2369);
            _btnRecord.Name = "_btnRecord";
            _btnRecord.Size = new Size(194, 29);
            _btnRecord.TabIndex = 74;
            _btnRecord.Text = "Record";
            _btnRecord.UseVisualStyleBackColor = false;
            // 
            // _lblCapture
            // 
            _lblCapture.BackColor = Color.Transparent;
            _lblCapture.ForeColor = Color.FromArgb(139, 148, 158);
            _lblCapture.Location = new Point(9, 2468);
            _lblCapture.Name = "_lblCapture";
            _lblCapture.Size = new Size(194, 20);
            _lblCapture.TabIndex = 77;
            _lblCapture.Text = "Ready";
            // 
            // _chkBurnBoxes
            // 
            _chkBurnBoxes.AutoSize = true;
            _chkBurnBoxes.BackColor = Color.Transparent;
            _chkBurnBoxes.ForeColor = Color.FromArgb(201, 209, 217);
            _chkBurnBoxes.Location = new Point(9, 2405);
            _chkBurnBoxes.Name = "_chkBurnBoxes";
            _chkBurnBoxes.Size = new Size(165, 21);
            _chkBurnBoxes.TabIndex = 75;
            _chkBurnBoxes.Text = "Include detection boxes";
            _chkBurnBoxes.UseVisualStyleBackColor = false;
            // 
            // _chkMp4
            // 
            _chkMp4.AutoSize = true;
            _chkMp4.BackColor = Color.Transparent;
            _chkMp4.Checked = true;
            _chkMp4.CheckState = CheckState.Checked;
            _chkMp4.ForeColor = Color.FromArgb(201, 209, 217);
            _chkMp4.Location = new Point(9, 2437);
            _chkMp4.Name = "_chkMp4";
            _chkMp4.Size = new Size(167, 21);
            _chkMp4.TabIndex = 76;
            _chkMp4.Text = "Convert to MP4 on stop";
            _chkMp4.UseVisualStyleBackColor = false;
            // 
            // _btnResetFlight
            // 
            _btnResetFlight.BackColor = Color.FromArgb(55, 62, 71);
            _btnResetFlight.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnResetFlight.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnResetFlight.FlatStyle = FlatStyle.Flat;
            _btnResetFlight.Font = new Font("Segoe UI", 9F);
            _btnResetFlight.ForeColor = Color.FromArgb(201, 209, 217);
            _btnResetFlight.Location = new Point(9, 3688);
            _btnResetFlight.Name = "_btnResetFlight";
            _btnResetFlight.Size = new Size(194, 29);
            _btnResetFlight.TabIndex = 119;
            _btnResetFlight.Text = "Reset to defaults";
            _btnResetFlight.UseVisualStyleBackColor = false;
            // 
            // _btnResetSticks
            // 
            _btnResetSticks.BackColor = Color.FromArgb(55, 62, 71);
            _btnResetSticks.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnResetSticks.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnResetSticks.FlatStyle = FlatStyle.Flat;
            _btnResetSticks.Font = new Font("Segoe UI", 9F);
            _btnResetSticks.ForeColor = Color.FromArgb(201, 209, 217);
            _btnResetSticks.Location = new Point(9, 4189);
            _btnResetSticks.Name = "_btnResetSticks";
            _btnResetSticks.Size = new Size(194, 29);
            _btnResetSticks.TabIndex = 136;
            _btnResetSticks.Text = "Reset to defaults";
            _btnResetSticks.UseVisualStyleBackColor = false;
            // 
            // _btnResetPerf
            // 
            _btnResetPerf.BackColor = Color.FromArgb(55, 62, 71);
            _btnResetPerf.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnResetPerf.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnResetPerf.FlatStyle = FlatStyle.Flat;
            _btnResetPerf.Font = new Font("Segoe UI", 9F);
            _btnResetPerf.ForeColor = Color.FromArgb(201, 209, 217);
            _btnResetPerf.Location = new Point(9, 4598);
            _btnResetPerf.Name = "_btnResetPerf";
            _btnResetPerf.Size = new Size(194, 29);
            _btnResetPerf.TabIndex = 150;
            _btnResetPerf.Text = "Reset to defaults";
            _btnResetPerf.UseVisualStyleBackColor = false;
            // 
            // _btnResetAirSim
            // 
            _btnResetAirSim.BackColor = Color.FromArgb(55, 62, 71);
            _btnResetAirSim.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnResetAirSim.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnResetAirSim.FlatStyle = FlatStyle.Flat;
            _btnResetAirSim.Font = new Font("Segoe UI", 9F);
            _btnResetAirSim.ForeColor = Color.FromArgb(201, 209, 217);
            _btnResetAirSim.Location = new Point(9, 4729);
            _btnResetAirSim.Name = "_btnResetAirSim";
            _btnResetAirSim.Size = new Size(194, 29);
            _btnResetAirSim.TabIndex = 154;
            _btnResetAirSim.Text = "Reset to defaults";
            _btnResetAirSim.UseVisualStyleBackColor = false;
            // 
            // _btnResetCamera
            // 
            _btnResetCamera.BackColor = Color.FromArgb(55, 62, 71);
            _btnResetCamera.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnResetCamera.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnResetCamera.FlatStyle = FlatStyle.Flat;
            _btnResetCamera.Font = new Font("Segoe UI", 9F);
            _btnResetCamera.ForeColor = Color.FromArgb(201, 209, 217);
            _btnResetCamera.Location = new Point(9, 573);
            _btnResetCamera.Name = "_btnResetCamera";
            _btnResetCamera.Size = new Size(194, 29);
            _btnResetCamera.TabIndex = 16;
            _btnResetCamera.Text = "Reset to defaults";
            _btnResetCamera.UseVisualStyleBackColor = false;
            // 
            // _sldStickSize
            // 
            _sldStickSize.AutoSize = false;
            _sldStickSize.Location = new Point(9, 4121);
            _sldStickSize.Maximum = 120;
            _sldStickSize.Minimum = 30;
            _sldStickSize.Name = "_sldStickSize";
            _sldStickSize.Size = new Size(194, 28);
            _sldStickSize.TabIndex = 134;
            _sldStickSize.TickFrequency = 10;
            _sldStickSize.Value = 55;
            // 
            // _chkShowSticks
            // 
            _chkShowSticks.AutoSize = true;
            _chkShowSticks.BackColor = Color.Transparent;
            _chkShowSticks.Checked = true;
            _chkShowSticks.CheckState = CheckState.Checked;
            _chkShowSticks.ForeColor = Color.FromArgb(201, 209, 217);
            _chkShowSticks.Location = new Point(9, 4157);
            _chkShowSticks.Name = "_chkShowSticks";
            _chkShowSticks.Size = new Size(155, 21);
            _chkShowSticks.TabIndex = 135;
            _chkShowSticks.Text = "Show on-screen sticks";
            _chkShowSticks.UseVisualStyleBackColor = false;
            // 
            // _sldStickHeight
            // 
            _sldStickHeight.AutoSize = false;
            _sldStickHeight.Location = new Point(9, 3781);
            _sldStickHeight.Maximum = 300;
            _sldStickHeight.Name = "_sldStickHeight";
            _sldStickHeight.Size = new Size(194, 28);
            _sldStickHeight.TabIndex = 122;
            _sldStickHeight.TickFrequency = 25;
            _sldStickHeight.Value = 24;
            // 
            // _sldStickSpacing
            // 
            _sldStickSpacing.AutoSize = false;
            _sldStickSpacing.Location = new Point(9, 3837);
            _sldStickSpacing.Maximum = 450;
            _sldStickSpacing.Name = "_sldStickSpacing";
            _sldStickSpacing.Size = new Size(194, 28);
            _sldStickSpacing.TabIndex = 124;
            _sldStickSpacing.TickFrequency = 45;
            _sldStickSpacing.Value = 24;
            // 
            // _sldRingOpacity
            // 
            _sldRingOpacity.AutoSize = false;
            _sldRingOpacity.Location = new Point(9, 3894);
            _sldRingOpacity.Maximum = 100;
            _sldRingOpacity.Minimum = 1;
            _sldRingOpacity.Name = "_sldRingOpacity";
            _sldRingOpacity.Size = new Size(194, 28);
            _sldRingOpacity.TabIndex = 126;
            _sldRingOpacity.TickFrequency = 10;
            _sldRingOpacity.Value = 100;
            // 
            // _sldKnobOpacity
            // 
            _sldKnobOpacity.AutoSize = false;
            _sldKnobOpacity.Location = new Point(9, 3951);
            _sldKnobOpacity.Maximum = 100;
            _sldKnobOpacity.Minimum = 1;
            _sldKnobOpacity.Name = "_sldKnobOpacity";
            _sldKnobOpacity.Size = new Size(194, 28);
            _sldKnobOpacity.TabIndex = 128;
            _sldKnobOpacity.TickFrequency = 10;
            _sldKnobOpacity.Value = 100;
            // 
            // _sldRingHue
            // 
            _sldRingHue.AutoSize = false;
            _sldRingHue.Location = new Point(9, 4007);
            _sldRingHue.Maximum = 360;
            _sldRingHue.Name = "_sldRingHue";
            _sldRingHue.Size = new Size(194, 28);
            _sldRingHue.TabIndex = 130;
            _sldRingHue.TickFrequency = 30;
            _sldRingHue.Value = 210;
            // 
            // _sldKnobHue
            // 
            _sldKnobHue.AutoSize = false;
            _sldKnobHue.Location = new Point(9, 4064);
            _sldKnobHue.Maximum = 360;
            _sldKnobHue.Name = "_sldKnobHue";
            _sldKnobHue.Size = new Size(194, 28);
            _sldKnobHue.TabIndex = 132;
            _sldKnobHue.TickFrequency = 30;
            _sldKnobHue.Value = 195;
            // 
            // _sldPitchTrim
            // 
            _sldPitchTrim.AutoSize = false;
            _sldPitchTrim.Location = new Point(9, 708);
            _sldPitchTrim.Maximum = 25;
            _sldPitchTrim.Minimum = -25;
            _sldPitchTrim.Name = "_sldPitchTrim";
            _sldPitchTrim.Size = new Size(194, 28);
            _sldPitchTrim.TabIndex = 20;
            _sldPitchTrim.TickFrequency = 5;
            // 
            // _sldRollTrim
            // 
            _sldRollTrim.AutoSize = false;
            _sldRollTrim.Location = new Point(9, 673);
            _sldRollTrim.Maximum = 25;
            _sldRollTrim.Minimum = -25;
            _sldRollTrim.Name = "_sldRollTrim";
            _sldRollTrim.Size = new Size(194, 28);
            _sldRollTrim.TabIndex = 19;
            _sldRollTrim.TickFrequency = 5;
            // 
            // _lblTrim
            // 
            _lblTrim.AutoSize = true;
            _lblTrim.BackColor = Color.Transparent;
            _lblTrim.ForeColor = Color.FromArgb(201, 209, 217);
            _lblTrim.Location = new Point(9, 646);
            _lblTrim.Name = "_lblTrim";
            _lblTrim.Size = new Size(33, 17);
            _lblTrim.TabIndex = 18;
            _lblTrim.Text = "Trim";
            // 
            // _sldTiltAggression
            // 
            _sldTiltAggression.AutoSize = false;
            _sldTiltAggression.Location = new Point(9, 2657);
            _sldTiltAggression.Maximum = 100;
            _sldTiltAggression.Name = "_sldTiltAggression";
            _sldTiltAggression.Size = new Size(194, 28);
            _sldTiltAggression.TabIndex = 83;
            _sldTiltAggression.TickFrequency = 25;
            _sldTiltAggression.Value = 20;
            // 
            // _sldYawAggression
            // 
            _sldYawAggression.AutoSize = false;
            _sldYawAggression.Location = new Point(9, 2770);
            _sldYawAggression.Maximum = 100;
            _sldYawAggression.Name = "_sldYawAggression";
            _sldYawAggression.Size = new Size(194, 28);
            _sldYawAggression.TabIndex = 87;
            _sldYawAggression.TickFrequency = 25;
            _sldYawAggression.Value = 100;
            // 
            // _sldDecelAggression
            // 
            _sldDecelAggression.AutoSize = false;
            _sldDecelAggression.Location = new Point(9, 2713);
            _sldDecelAggression.Maximum = 100;
            _sldDecelAggression.Name = "_sldDecelAggression";
            _sldDecelAggression.Size = new Size(194, 28);
            _sldDecelAggression.TabIndex = 85;
            _sldDecelAggression.TickFrequency = 25;
            _sldDecelAggression.Value = 100;
            // 
            // _sldWindSpeed
            // 
            _sldWindSpeed.AutoSize = false;
            _sldWindSpeed.Location = new Point(9, 3393);
            _sldWindSpeed.Maximum = 500;
            _sldWindSpeed.Name = "_sldWindSpeed";
            _sldWindSpeed.Size = new Size(194, 28);
            _sldWindSpeed.TabIndex = 109;
            _sldWindSpeed.TickFrequency = 50;
            // 
            // _sldWindDir
            // 
            _sldWindDir.AutoSize = false;
            _sldWindDir.Location = new Point(9, 3450);
            _sldWindDir.Maximum = 359;
            _sldWindDir.Name = "_sldWindDir";
            _sldWindDir.Size = new Size(194, 28);
            _sldWindDir.TabIndex = 111;
            _sldWindDir.TickFrequency = 45;
            _sldWindDir.Value = 270;
            // 
            // _chkWindGusts
            // 
            _chkWindGusts.AutoSize = true;
            _chkWindGusts.BackColor = Color.Transparent;
            _chkWindGusts.ForeColor = Color.FromArgb(201, 209, 217);
            _chkWindGusts.Location = new Point(9, 3656);
            _chkWindGusts.Name = "_chkWindGusts";
            _chkWindGusts.Size = new Size(71, 21);
            _chkWindGusts.TabIndex = 118;
            _chkWindGusts.Text = "Gusting";
            _chkWindGusts.UseVisualStyleBackColor = false;
            // 
            // _sldGustTo
            // 
            _sldGustTo.AutoSize = false;
            _sldGustTo.Location = new Point(9, 3507);
            _sldGustTo.Maximum = 500;
            _sldGustTo.Name = "_sldGustTo";
            _sldGustTo.Size = new Size(194, 28);
            _sldGustTo.TabIndex = 113;
            _sldGustTo.TickFrequency = 50;
            _sldGustTo.Value = 60;
            // 
            // _sldGustPeriod
            // 
            _sldGustPeriod.AutoSize = false;
            _sldGustPeriod.Location = new Point(9, 3563);
            _sldGustPeriod.Maximum = 120;
            _sldGustPeriod.Minimum = 2;
            _sldGustPeriod.Name = "_sldGustPeriod";
            _sldGustPeriod.Size = new Size(194, 28);
            _sldGustPeriod.TabIndex = 115;
            _sldGustPeriod.TickFrequency = 10;
            _sldGustPeriod.Value = 12;
            // 
            // _sldWindWander
            // 
            _sldWindWander.AutoSize = false;
            _sldWindWander.Location = new Point(9, 3620);
            _sldWindWander.Maximum = 180;
            _sldWindWander.Name = "_sldWindWander";
            _sldWindWander.Size = new Size(194, 28);
            _sldWindWander.TabIndex = 117;
            _sldWindWander.TickFrequency = 30;
            // 
            // _sldMaxSpeed
            // 
            _sldMaxSpeed.AutoSize = false;
            _sldMaxSpeed.Location = new Point(9, 2883);
            _sldMaxSpeed.Maximum = 300;
            _sldMaxSpeed.Minimum = 1;
            _sldMaxSpeed.Name = "_sldMaxSpeed";
            _sldMaxSpeed.Size = new Size(194, 28);
            _sldMaxSpeed.TabIndex = 91;
            _sldMaxSpeed.TickFrequency = 25;
            _sldMaxSpeed.Value = 75;
            // 
            // _sldMaxClimb
            // 
            _sldMaxClimb.AutoSize = false;
            _sldMaxClimb.Location = new Point(9, 2940);
            _sldMaxClimb.Maximum = 150;
            _sldMaxClimb.Minimum = 1;
            _sldMaxClimb.Name = "_sldMaxClimb";
            _sldMaxClimb.Size = new Size(194, 28);
            _sldMaxClimb.TabIndex = 93;
            _sldMaxClimb.TickFrequency = 25;
            _sldMaxClimb.Value = 50;
            // 
            // _sldOrbitRadius
            // 
            _sldOrbitRadius.AutoSize = false;
            _sldOrbitRadius.Location = new Point(9, 3053);
            _sldOrbitRadius.Maximum = 40;
            _sldOrbitRadius.Minimum = 3;
            _sldOrbitRadius.Name = "_sldOrbitRadius";
            _sldOrbitRadius.Size = new Size(194, 28);
            _sldOrbitRadius.TabIndex = 97;
            _sldOrbitRadius.TickFrequency = 5;
            _sldOrbitRadius.Value = 8;
            // 
            // _sldOrbitHeight
            // 
            _sldOrbitHeight.AutoSize = false;
            _sldOrbitHeight.Location = new Point(9, 3110);
            _sldOrbitHeight.Maximum = 50;
            _sldOrbitHeight.Minimum = 2;
            _sldOrbitHeight.Name = "_sldOrbitHeight";
            _sldOrbitHeight.Size = new Size(194, 28);
            _sldOrbitHeight.TabIndex = 99;
            _sldOrbitHeight.TickFrequency = 5;
            _sldOrbitHeight.Value = 6;
            // 
            // _sldOrbitSpeed
            // 
            _sldOrbitSpeed.AutoSize = false;
            _sldOrbitSpeed.Location = new Point(9, 3167);
            _sldOrbitSpeed.Maximum = 80;
            _sldOrbitSpeed.Minimum = 5;
            _sldOrbitSpeed.Name = "_sldOrbitSpeed";
            _sldOrbitSpeed.Size = new Size(194, 28);
            _sldOrbitSpeed.TabIndex = 101;
            _sldOrbitSpeed.TickFrequency = 5;
            _sldOrbitSpeed.Value = 25;
            // 
            // _sldLineDistance
            // 
            _sldLineDistance.AutoSize = false;
            _sldLineDistance.Location = new Point(9, 3223);
            _sldLineDistance.Maximum = 200;
            _sldLineDistance.Minimum = 2;
            _sldLineDistance.Name = "_sldLineDistance";
            _sldLineDistance.Size = new Size(194, 28);
            _sldLineDistance.TabIndex = 103;
            _sldLineDistance.TickFrequency = 20;
            _sldLineDistance.Value = 20;
            // 
            // _sldLineHeading
            // 
            _sldLineHeading.AutoSize = false;
            _sldLineHeading.Location = new Point(9, 3280);
            _sldLineHeading.Maximum = 359;
            _sldLineHeading.Name = "_sldLineHeading";
            _sldLineHeading.Size = new Size(194, 28);
            _sldLineHeading.TabIndex = 105;
            _sldLineHeading.TickFrequency = 45;
            // 
            // _sldLineSpeed
            // 
            _sldLineSpeed.AutoSize = false;
            _sldLineSpeed.Location = new Point(9, 3337);
            _sldLineSpeed.Maximum = 80;
            _sldLineSpeed.Minimum = 5;
            _sldLineSpeed.Name = "_sldLineSpeed";
            _sldLineSpeed.Size = new Size(194, 28);
            _sldLineSpeed.TabIndex = 107;
            _sldLineSpeed.TickFrequency = 5;
            _sldLineSpeed.Value = 25;
            // 
            // _sldMaxYawRate
            // 
            _sldMaxYawRate.AutoSize = false;
            _sldMaxYawRate.Location = new Point(9, 2997);
            _sldMaxYawRate.Maximum = 500;
            _sldMaxYawRate.Minimum = 10;
            _sldMaxYawRate.Name = "_sldMaxYawRate";
            _sldMaxYawRate.Size = new Size(194, 28);
            _sldMaxYawRate.TabIndex = 95;
            _sldMaxYawRate.TickFrequency = 50;
            _sldMaxYawRate.Value = 225;
            // 
            // _sldStickExpo
            // 
            _sldStickExpo.AutoSize = false;
            _sldStickExpo.Location = new Point(9, 2827);
            _sldStickExpo.Maximum = 100;
            _sldStickExpo.Name = "_sldStickExpo";
            _sldStickExpo.Size = new Size(194, 28);
            _sldStickExpo.TabIndex = 89;
            _sldStickExpo.TickFrequency = 25;
            _sldStickExpo.Value = 60;
            // 
            // _sldCameraTilt
            // 
            _sldCameraTilt.AutoSize = false;
            _sldCameraTilt.Location = new Point(9, 481);
            _sldCameraTilt.Maximum = 0;
            _sldCameraTilt.Minimum = -90;
            _sldCameraTilt.Name = "_sldCameraTilt";
            _sldCameraTilt.Size = new Size(194, 28);
            _sldCameraTilt.TabIndex = 13;
            _sldCameraTilt.TickFrequency = 15;
            // 
            // _sldCameraZoom
            // 
            _sldCameraZoom.AutoSize = false;
            _sldCameraZoom.Location = new Point(9, 537);
            _sldCameraZoom.Maximum = 120;
            _sldCameraZoom.Minimum = 20;
            _sldCameraZoom.Name = "_sldCameraZoom";
            _sldCameraZoom.Size = new Size(194, 28);
            _sldCameraZoom.TabIndex = 15;
            _sldCameraZoom.TickFrequency = 20;
            _sldCameraZoom.Value = 120;
            // 
            // _btnBottomCam
            // 
            _btnBottomCam.BackColor = Color.FromArgb(55, 62, 71);
            _btnBottomCam.FlatAppearance.BorderColor = Color.FromArgb(68, 76, 86);
            _btnBottomCam.FlatAppearance.MouseOverBackColor = Color.FromArgb(30, 41, 59);
            _btnBottomCam.FlatStyle = FlatStyle.Flat;
            _btnBottomCam.Font = new Font("Segoe UI", 9F);
            _btnBottomCam.ForeColor = Color.FromArgb(201, 209, 217);
            _btnBottomCam.Location = new Point(9, 424);
            _btnBottomCam.Name = "_btnBottomCam";
            _btnBottomCam.Size = new Size(194, 29);
            _btnBottomCam.TabIndex = 11;
            _btnBottomCam.Text = "Cam: Forward";
            _btnBottomCam.UseVisualStyleBackColor = false;
            // 
            // _chkHideMessages
            // 
            _chkHideMessages.AutoSize = true;
            _chkHideMessages.BackColor = Color.Transparent;
            _chkHideMessages.Checked = true;
            _chkHideMessages.CheckState = CheckState.Checked;
            _chkHideMessages.ForeColor = Color.FromArgb(201, 209, 217);
            _chkHideMessages.Location = new Point(9, 4670);
            _chkHideMessages.Name = "_chkHideMessages";
            _chkHideMessages.Size = new Size(219, 21);
            _chkHideMessages.TabIndex = 152;
            _chkHideMessages.Text = "Hide AirSim on-screen messages";
            _chkHideMessages.UseVisualStyleBackColor = false;
            // 
            // _chkShowTelemetry
            // 
            _chkShowTelemetry.AutoSize = true;
            _chkShowTelemetry.BackColor = Color.Transparent;
            _chkShowTelemetry.Checked = true;
            _chkShowTelemetry.CheckState = CheckState.Checked;
            _chkShowTelemetry.ForeColor = Color.FromArgb(201, 209, 217);
            _chkShowTelemetry.Location = new Point(9, 4700);
            _chkShowTelemetry.Name = "_chkShowTelemetry";
            _chkShowTelemetry.Size = new Size(162, 21);
            _chkShowTelemetry.TabIndex = 153;
            _chkShowTelemetry.Text = "Show telemetry overlay";
            _chkShowTelemetry.UseVisualStyleBackColor = false;
            // 
            // _cmbResolution
            // 
            _cmbResolution.BackColor = Color.FromArgb(55, 62, 71);
            _cmbResolution.DropDownStyle = ComboBoxStyle.DropDownList;
            _cmbResolution.FlatStyle = FlatStyle.Flat;
            _cmbResolution.ForeColor = Color.FromArgb(201, 209, 217);
            _cmbResolution.Items.AddRange(new object[] { "640x360 (fastest)", "854x480 (default)", "1280x720 (sharpest)" });
            _cmbResolution.Location = new Point(9, 4282);
            _cmbResolution.Name = "_cmbResolution";
            _cmbResolution.Size = new Size(194, 25);
            _cmbResolution.TabIndex = 139;
            // 
            // _lblResolution
            // 
            _lblResolution.AutoSize = true;
            _lblResolution.BackColor = Color.Transparent;
            _lblResolution.ForeColor = Color.FromArgb(201, 209, 217);
            _lblResolution.Location = new Point(9, 4261);
            _lblResolution.Name = "_lblResolution";
            _lblResolution.Size = new Size(146, 17);
            _lblResolution.TabIndex = 138;
            _lblResolution.Text = "Resolution (next launch)";
            // 
            // _cmbPriority
            // 
            _cmbPriority.BackColor = Color.FromArgb(55, 62, 71);
            _cmbPriority.DropDownStyle = ComboBoxStyle.DropDownList;
            _cmbPriority.FlatStyle = FlatStyle.Flat;
            _cmbPriority.ForeColor = Color.FromArgb(201, 209, 217);
            _cmbPriority.Items.AddRange(new object[] { "Normal", "Below Normal", "High" });
            _cmbPriority.Location = new Point(9, 4337);
            _cmbPriority.Name = "_cmbPriority";
            _cmbPriority.Size = new Size(194, 25);
            _cmbPriority.TabIndex = 141;
            // 
            // _lblPriority
            // 
            _lblPriority.AutoSize = true;
            _lblPriority.BackColor = Color.Transparent;
            _lblPriority.ForeColor = Color.FromArgb(201, 209, 217);
            _lblPriority.Location = new Point(9, 4317);
            _lblPriority.Name = "_lblPriority";
            _lblPriority.Size = new Size(141, 17);
            _lblPriority.TabIndex = 140;
            _lblPriority.Text = "AirSim process priority";
            // 
            // _cmbCaptureMethod
            // 
            _cmbCaptureMethod.BackColor = Color.FromArgb(55, 62, 71);
            _cmbCaptureMethod.DropDownStyle = ComboBoxStyle.DropDownList;
            _cmbCaptureMethod.FlatStyle = FlatStyle.Flat;
            _cmbCaptureMethod.ForeColor = Color.FromArgb(201, 209, 217);
            _cmbCaptureMethod.Items.AddRange(new object[] { "Window capture (best quality)", "RPC - PNG", "RPC - Raw (uncompressed)" });
            _cmbCaptureMethod.Location = new Point(9, 4393);
            _cmbCaptureMethod.Name = "_cmbCaptureMethod";
            _cmbCaptureMethod.Size = new Size(194, 25);
            _cmbCaptureMethod.TabIndex = 143;
            // 
            // _lblCaptureMethod
            // 
            _lblCaptureMethod.AutoSize = true;
            _lblCaptureMethod.BackColor = Color.Transparent;
            _lblCaptureMethod.ForeColor = Color.FromArgb(201, 209, 217);
            _lblCaptureMethod.Location = new Point(9, 4372);
            _lblCaptureMethod.Name = "_lblCaptureMethod";
            _lblCaptureMethod.Size = new Size(103, 17);
            _lblCaptureMethod.TabIndex = 142;
            _lblCaptureMethod.Text = "Capture method";
            // 
            // _sldVideoSize
            // 
            _sldVideoSize.AutoSize = false;
            _sldVideoSize.Location = new Point(9, 4448);
            _sldVideoSize.Maximum = 100;
            _sldVideoSize.Minimum = 30;
            _sldVideoSize.Name = "_sldVideoSize";
            _sldVideoSize.Size = new Size(194, 28);
            _sldVideoSize.TabIndex = 145;
            _sldVideoSize.TickFrequency = 10;
            _sldVideoSize.Value = 100;
            // 
            // _sldPollDelay
            // 
            _sldPollDelay.AutoSize = false;
            _sldPollDelay.Location = new Point(9, 4505);
            _sldPollDelay.Maximum = 100;
            _sldPollDelay.Name = "_sldPollDelay";
            _sldPollDelay.Size = new Size(194, 28);
            _sldPollDelay.TabIndex = 147;
            _sldPollDelay.TickFrequency = 10;
            _sldPollDelay.Value = 10;
            // 
            // _sldRenderQuality
            // 
            _sldRenderQuality.AutoSize = false;
            _sldRenderQuality.Location = new Point(9, 4562);
            _sldRenderQuality.Maximum = 3;
            _sldRenderQuality.Name = "_sldRenderQuality";
            _sldRenderQuality.Size = new Size(194, 28);
            _sldRenderQuality.TabIndex = 149;
            // 
            // _tip
            // 
            _tip.AutoPopDelay = 30000;
            _tip.InitialDelay = 350;
            _tip.ReshowDelay = 80;
            _tip.ShowAlways = true;
            // 
            // _menu
            // 
            _menu.Anchor = AnchorStyles.Top | AnchorStyles.Left | AnchorStyles.Right;
            _menu.BackColor = Color.FromArgb(30, 34, 40);
            _menu.Dock = DockStyle.None;
            _menu.ForeColor = Color.FromArgb(201, 209, 217);
            _menu.Items.AddRange(new ToolStripItem[] { _mnuView });
            _menu.Location = new Point(0, 0);
            _menu.Name = "_menu";
            _menu.Size = new Size(55, 25);
            _menu.TabIndex = 29;
            // 
            // _mnuView
            // 
            _mnuView.DropDownItems.AddRange(new ToolStripItem[] { _mnuShowText });
            _mnuView.Name = "_mnuView";
            _mnuView.Size = new Size(47, 21);
            _mnuView.Text = "View";
            // 
            // _mnuShowText
            // 
            _mnuShowText.CheckOnClick = true;
            _mnuShowText.Name = "_mnuShowText";
            _mnuShowText.Size = new Size(175, 22);
            _mnuShowText.Text = "Show Button Text";
            // 
            // _settingsScroll
            // 
            _settingsScroll.Anchor = AnchorStyles.Top | AnchorStyles.Bottom | AnchorStyles.Right;
            _settingsScroll.BackColor = Color.FromArgb(45, 51, 59);
            // 
            // 
            // 
            _settingsScroll.Content.Controls.Add(_lblSec1);
            _settingsScroll.Content.Controls.Add(_lblAirSimPath);
            _settingsScroll.Content.Controls.Add(_airSimPath);
            _settingsScroll.Content.Controls.Add(_btnLaunchAirSim);
            _settingsScroll.Content.Controls.Add(_airSimStatus);
            _settingsScroll.Content.Controls.Add(_lblHost);
            _settingsScroll.Content.Controls.Add(_host);
            _settingsScroll.Content.Controls.Add(_lblPort);
            _settingsScroll.Content.Controls.Add(_port);
            _settingsScroll.Content.Controls.Add(_btnConnect);
            _settingsScroll.Content.Controls.Add(_lblSec2);
            _settingsScroll.Content.Controls.Add(_btnBottomCam);
            _settingsScroll.Content.Controls.Add(_lblSegModel);
            _settingsScroll.Content.Controls.Add(_lblCameraTilt);
            _settingsScroll.Content.Controls.Add(_sldCameraTilt);
            _settingsScroll.Content.Controls.Add(_cboSegModel);
            _settingsScroll.Content.Controls.Add(_lblCameraZoom);
            _settingsScroll.Content.Controls.Add(_sldCameraZoom);
            _settingsScroll.Content.Controls.Add(_btnResetCamera);
            _settingsScroll.Content.Controls.Add(_lblSec3);
            _settingsScroll.Content.Controls.Add(_lblTrim);
            _settingsScroll.Content.Controls.Add(_sldRollTrim);
            _settingsScroll.Content.Controls.Add(_sldPitchTrim);
            _settingsScroll.Content.Controls.Add(_lblSec4);
            _settingsScroll.Content.Controls.Add(_chkUnifyAnimals);
            _settingsScroll.Content.Controls.Add(_chkAnimalsOnly);
            _settingsScroll.Content.Controls.Add(_lblMinDetectConf);
            _settingsScroll.Content.Controls.Add(_sldMinDetectConf);
            _settingsScroll.Content.Controls.Add(_lblSec5);
            _settingsScroll.Content.Controls.Add(_lblCarveRadius);
            _settingsScroll.Content.Controls.Add(_sldCarveRadius);
            _settingsScroll.Content.Controls.Add(_lblCarveHeight);
            _settingsScroll.Content.Controls.Add(_sldCarveHeight);
            _settingsScroll.Content.Controls.Add(_lblCarveVoxel);
            _settingsScroll.Content.Controls.Add(_sldCarveVoxel);
            _settingsScroll.Content.Controls.Add(_lblSec6);
            _settingsScroll.Content.Controls.Add(_lblLineMergeRadius);
            _settingsScroll.Content.Controls.Add(_sldLineMergeRadius);
            _settingsScroll.Content.Controls.Add(_lblLineMinLength);
            _settingsScroll.Content.Controls.Add(_sldLineMinLength);
            _settingsScroll.Content.Controls.Add(_lblLineCollinearTol);
            _settingsScroll.Content.Controls.Add(_sldLineCollinearTol);
            _settingsScroll.Content.Controls.Add(_lblLineParallelAngleTol);
            _settingsScroll.Content.Controls.Add(_sldLineParallelAngleTol);
            _settingsScroll.Content.Controls.Add(_lblLineParallelOffsetTol);
            _settingsScroll.Content.Controls.Add(_sldLineParallelOffsetTol);
            _settingsScroll.Content.Controls.Add(_lblLineParallelMaxGap);
            _settingsScroll.Content.Controls.Add(_sldLineParallelMaxGap);
            _settingsScroll.Content.Controls.Add(_lblLineMaxLiftLen);
            _settingsScroll.Content.Controls.Add(_sldLineMaxLiftLenM);
            _settingsScroll.Content.Controls.Add(_lblLineMinLiftLen);
            _settingsScroll.Content.Controls.Add(_sldLineMinLiftLenM);
            _settingsScroll.Content.Controls.Add(_lblLineVerticalTol);
            _settingsScroll.Content.Controls.Add(_sldLineVerticalTol);
            _settingsScroll.Content.Controls.Add(_lblLineMaxWallHeight);
            _settingsScroll.Content.Controls.Add(_sldLineMaxWallHeightM);
            _settingsScroll.Content.Controls.Add(_lblLineCaptureMinTime);
            _settingsScroll.Content.Controls.Add(_sldLineCaptureMinTimeMs);
            _settingsScroll.Content.Controls.Add(_lblLineCaptureMinDist);
            _settingsScroll.Content.Controls.Add(_sldLineCaptureMinDistCm);
            _settingsScroll.Content.Controls.Add(_lblLineCaptureMinRot);
            _settingsScroll.Content.Controls.Add(_sldLineCaptureMinRotDeg);
            _settingsScroll.Content.Controls.Add(_btnLinesSweep);
            _settingsScroll.Content.Controls.Add(_lblSecLsd);
            _settingsScroll.Content.Controls.Add(_lblLineDetectScale);
            _settingsScroll.Content.Controls.Add(_sldLineDetectScale);
            _settingsScroll.Content.Controls.Add(_lblLineDetectAngle);
            _settingsScroll.Content.Controls.Add(_sldLineDetectAngle);
            _settingsScroll.Content.Controls.Add(_lblLineDetectDensity);
            _settingsScroll.Content.Controls.Add(_sldLineDetectDensity);
            _settingsScroll.Content.Controls.Add(_lblLineDetectMinLen);
            _settingsScroll.Content.Controls.Add(_sldLineDetectMinLen);
            _settingsScroll.Content.Controls.Add(_chkSweepMergeRadius);
            _settingsScroll.Content.Controls.Add(_numSweepStepsMergeRadius);
            _settingsScroll.Content.Controls.Add(_chkSweepMinLength);
            _settingsScroll.Content.Controls.Add(_numSweepStepsMinLength);
            _settingsScroll.Content.Controls.Add(_chkSweepCollinearTol);
            _settingsScroll.Content.Controls.Add(_numSweepStepsCollinearTol);
            _settingsScroll.Content.Controls.Add(_chkSweepParallelAngleTol);
            _settingsScroll.Content.Controls.Add(_numSweepStepsParallelAngleTol);
            _settingsScroll.Content.Controls.Add(_chkSweepParallelOffsetTol);
            _settingsScroll.Content.Controls.Add(_numSweepStepsParallelOffsetTol);
            _settingsScroll.Content.Controls.Add(_chkSweepParallelMaxGap);
            _settingsScroll.Content.Controls.Add(_numSweepStepsParallelMaxGap);
            _settingsScroll.Content.Controls.Add(_chkSweepMaxLiftLen);
            _settingsScroll.Content.Controls.Add(_numSweepStepsMaxLiftLen);
            _settingsScroll.Content.Controls.Add(_chkSweepMinLiftLen);
            _settingsScroll.Content.Controls.Add(_numSweepStepsMinLiftLen);
            _settingsScroll.Content.Controls.Add(_chkSweepVerticalTol);
            _settingsScroll.Content.Controls.Add(_numSweepStepsVerticalTol);
            _settingsScroll.Content.Controls.Add(_chkSweepMaxWallHeight);
            _settingsScroll.Content.Controls.Add(_numSweepStepsMaxWallHeight);
            _settingsScroll.Content.Controls.Add(_chkSweepDetectScale);
            _settingsScroll.Content.Controls.Add(_numSweepStepsDetectScale);
            _settingsScroll.Content.Controls.Add(_chkSweepDetectAngle);
            _settingsScroll.Content.Controls.Add(_numSweepStepsDetectAngle);
            _settingsScroll.Content.Controls.Add(_chkSweepDetectDensity);
            _settingsScroll.Content.Controls.Add(_numSweepStepsDetectDensity);
            _settingsScroll.Content.Controls.Add(_chkSweepDetectMinLen);
            _settingsScroll.Content.Controls.Add(_numSweepStepsDetectMinLen);
            _settingsScroll.Content.Controls.Add(_chkSweepMergeRadius);
            _settingsScroll.Content.Controls.Add(_numSweepStepsMergeRadius);
            _settingsScroll.Content.Controls.Add(_chkSweepMinLength);
            _settingsScroll.Content.Controls.Add(_numSweepStepsMinLength);
            _settingsScroll.Content.Controls.Add(_chkSweepCollinearTol);
            _settingsScroll.Content.Controls.Add(_numSweepStepsCollinearTol);
            _settingsScroll.Content.Controls.Add(_chkSweepParallelAngleTol);
            _settingsScroll.Content.Controls.Add(_numSweepStepsParallelAngleTol);
            _settingsScroll.Content.Controls.Add(_chkSweepParallelOffsetTol);
            _settingsScroll.Content.Controls.Add(_numSweepStepsParallelOffsetTol);
            _settingsScroll.Content.Controls.Add(_chkSweepParallelMaxGap);
            _settingsScroll.Content.Controls.Add(_numSweepStepsParallelMaxGap);
            _settingsScroll.Content.Controls.Add(_chkSweepMaxLiftLen);
            _settingsScroll.Content.Controls.Add(_numSweepStepsMaxLiftLen);
            _settingsScroll.Content.Controls.Add(_chkSweepMinLiftLen);
            _settingsScroll.Content.Controls.Add(_numSweepStepsMinLiftLen);
            _settingsScroll.Content.Controls.Add(_chkSweepVerticalTol);
            _settingsScroll.Content.Controls.Add(_numSweepStepsVerticalTol);
            _settingsScroll.Content.Controls.Add(_chkSweepMaxWallHeight);
            _settingsScroll.Content.Controls.Add(_numSweepStepsMaxWallHeight);
            _settingsScroll.Content.Controls.Add(_chkSweepDetectScale);
            _settingsScroll.Content.Controls.Add(_numSweepStepsDetectScale);
            _settingsScroll.Content.Controls.Add(_chkSweepDetectAngle);
            _settingsScroll.Content.Controls.Add(_numSweepStepsDetectAngle);
            _settingsScroll.Content.Controls.Add(_chkSweepDetectDensity);
            _settingsScroll.Content.Controls.Add(_numSweepStepsDetectDensity);
            _settingsScroll.Content.Controls.Add(_chkSweepDetectMinLen);
            _settingsScroll.Content.Controls.Add(_numSweepStepsDetectMinLen);
            _settingsScroll.Content.Controls.Add(_lblSecSweep);
            _settingsScroll.Content.Controls.Add(_lblSweepDelay);
            _settingsScroll.Content.Controls.Add(_numSweepDelayMs);
            _settingsScroll.Content.Controls.Add(_lblSweepDelayUnit);
            _settingsScroll.Content.Controls.Add(_btnLiveSweep);
            _settingsScroll.Content.Controls.Add(_btnLiveSweepPrev);
            _settingsScroll.Content.Controls.Add(_btnLiveSweepNext);
            _settingsScroll.Content.Controls.Add(_lblLiveSweepStatus);
            _settingsScroll.Content.Controls.Add(_lblSec7);
            _settingsScroll.Content.Controls.Add(_btnRecordFlight);
            _settingsScroll.Content.Controls.Add(_btnPlayFlight);
            _settingsScroll.Content.Controls.Add(_btnSaveFlight);
            _settingsScroll.Content.Controls.Add(_btnLoadFlight);
            _settingsScroll.Content.Controls.Add(_lblFlightRecStatus);
            _settingsScroll.Content.Controls.Add(_lblSec8);
            _settingsScroll.Content.Controls.Add(_lblWorldGridSpacing);
            _settingsScroll.Content.Controls.Add(_sldWorldGridSpacingM);
            _settingsScroll.Content.Controls.Add(_lblWorldGridRadius);
            _settingsScroll.Content.Controls.Add(_sldWorldGridRadiusM);
            _settingsScroll.Content.Controls.Add(_lblSec9);
            _settingsScroll.Content.Controls.Add(_btnPhoto);
            _settingsScroll.Content.Controls.Add(_btnRecord);
            _settingsScroll.Content.Controls.Add(_chkBurnBoxes);
            _settingsScroll.Content.Controls.Add(_chkMp4);
            _settingsScroll.Content.Controls.Add(_lblCapture);
            _settingsScroll.Content.Controls.Add(_lblSec10);
            _settingsScroll.Content.Controls.Add(_btnToggleControls);
            _settingsScroll.Content.Controls.Add(_chkShowMiniMap);
            _settingsScroll.Content.Controls.Add(_lblSec11);
            _settingsScroll.Content.Controls.Add(_lblTiltAggression);
            _settingsScroll.Content.Controls.Add(_sldTiltAggression);
            _settingsScroll.Content.Controls.Add(_lblDecelAggression);
            _settingsScroll.Content.Controls.Add(_sldDecelAggression);
            _settingsScroll.Content.Controls.Add(_lblYawAggression);
            _settingsScroll.Content.Controls.Add(_sldYawAggression);
            _settingsScroll.Content.Controls.Add(_lblStickExpo);
            _settingsScroll.Content.Controls.Add(_sldStickExpo);
            _settingsScroll.Content.Controls.Add(_lblMaxSpeed);
            _settingsScroll.Content.Controls.Add(_sldMaxSpeed);
            _settingsScroll.Content.Controls.Add(_lblMaxClimb);
            _settingsScroll.Content.Controls.Add(_sldMaxClimb);
            _settingsScroll.Content.Controls.Add(_lblMaxYawRate);
            _settingsScroll.Content.Controls.Add(_sldMaxYawRate);
            _settingsScroll.Content.Controls.Add(_lblOrbitRadius);
            _settingsScroll.Content.Controls.Add(_sldOrbitRadius);
            _settingsScroll.Content.Controls.Add(_lblOrbitHeight);
            _settingsScroll.Content.Controls.Add(_sldOrbitHeight);
            _settingsScroll.Content.Controls.Add(_lblOrbitSpeed);
            _settingsScroll.Content.Controls.Add(_sldOrbitSpeed);
            _settingsScroll.Content.Controls.Add(_lblLineDistance);
            _settingsScroll.Content.Controls.Add(_sldLineDistance);
            _settingsScroll.Content.Controls.Add(_lblLineHeading);
            _settingsScroll.Content.Controls.Add(_sldLineHeading);
            _settingsScroll.Content.Controls.Add(_lblLineSpeed);
            _settingsScroll.Content.Controls.Add(_sldLineSpeed);
            _settingsScroll.Content.Controls.Add(_lblWindSpeed);
            _settingsScroll.Content.Controls.Add(_sldWindSpeed);
            _settingsScroll.Content.Controls.Add(_lblWindDir);
            _settingsScroll.Content.Controls.Add(_sldWindDir);
            _settingsScroll.Content.Controls.Add(_lblGustTo);
            _settingsScroll.Content.Controls.Add(_sldGustTo);
            _settingsScroll.Content.Controls.Add(_lblGustPeriod);
            _settingsScroll.Content.Controls.Add(_sldGustPeriod);
            _settingsScroll.Content.Controls.Add(_lblWindWander);
            _settingsScroll.Content.Controls.Add(_sldWindWander);
            _settingsScroll.Content.Controls.Add(_chkWindGusts);
            _settingsScroll.Content.Controls.Add(_btnResetFlight);
            _settingsScroll.Content.Controls.Add(_lblSec12);
            _settingsScroll.Content.Controls.Add(_lblStickHeight);
            _settingsScroll.Content.Controls.Add(_sldStickHeight);
            _settingsScroll.Content.Controls.Add(_lblStickSpacing);
            _settingsScroll.Content.Controls.Add(_sldStickSpacing);
            _settingsScroll.Content.Controls.Add(_lblRingOpacity);
            _settingsScroll.Content.Controls.Add(_sldRingOpacity);
            _settingsScroll.Content.Controls.Add(_lblKnobOpacity);
            _settingsScroll.Content.Controls.Add(_sldKnobOpacity);
            _settingsScroll.Content.Controls.Add(_lblRingHue);
            _settingsScroll.Content.Controls.Add(_sldRingHue);
            _settingsScroll.Content.Controls.Add(_lblKnobHue);
            _settingsScroll.Content.Controls.Add(_sldKnobHue);
            _settingsScroll.Content.Controls.Add(_lblStickSize);
            _settingsScroll.Content.Controls.Add(_sldStickSize);
            _settingsScroll.Content.Controls.Add(_chkShowSticks);
            _settingsScroll.Content.Controls.Add(_btnResetSticks);
            _settingsScroll.Content.Controls.Add(_lblSec13);
            _settingsScroll.Content.Controls.Add(_lblResolution);
            _settingsScroll.Content.Controls.Add(_cmbResolution);
            _settingsScroll.Content.Controls.Add(_lblPriority);
            _settingsScroll.Content.Controls.Add(_cmbPriority);
            _settingsScroll.Content.Controls.Add(_lblCaptureMethod);
            _settingsScroll.Content.Controls.Add(_cmbCaptureMethod);
            _settingsScroll.Content.Controls.Add(_lblVideoSize);
            _settingsScroll.Content.Controls.Add(_sldVideoSize);
            _settingsScroll.Content.Controls.Add(_lblPollDelay);
            _settingsScroll.Content.Controls.Add(_sldPollDelay);
            _settingsScroll.Content.Controls.Add(_lblRenderQuality);
            _settingsScroll.Content.Controls.Add(_sldRenderQuality);
            _settingsScroll.Content.Controls.Add(_btnResetPerf);
            _settingsScroll.Content.Controls.Add(_lblSec14);
            _settingsScroll.Content.Controls.Add(_chkHideMessages);
            _settingsScroll.Content.Controls.Add(_chkShowTelemetry);
            _settingsScroll.Content.Controls.Add(_btnResetAirSim);
            _settingsScroll.Content.Location = new Point(0, 0);
            _settingsScroll.Content.Name = "";
            _settingsScroll.Content.Size = new Size(365, 5260);
            _settingsScroll.Content.TabIndex = 0;
            _settingsScroll.Location = new Point(894, 156);
            _settingsScroll.Name = "_settingsScroll";
            _settingsScroll.Size = new Size(373, 343);
            _settingsScroll.TabIndex = 20;
            // 
            // _lblSec1
            // 
            _lblSec1.AutoSize = true;
            _lblSec1.BackColor = Color.Transparent;
            _lblSec1.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSec1.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSec1.Location = new Point(9, 84);
            _lblSec1.Name = "_lblSec1";
            _lblSec1.Size = new Size(83, 15);
            _lblSec1.TabIndex = 0;
            _lblSec1.Text = "CONNECTION";
            // 
            // _lblSec2
            // 
            _lblSec2.AutoSize = true;
            _lblSec2.BackColor = Color.Transparent;
            _lblSec2.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSec2.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSec2.Location = new Point(9, 399);
            _lblSec2.Name = "_lblSec2";
            _lblSec2.Size = new Size(55, 15);
            _lblSec2.TabIndex = 10;
            _lblSec2.Text = "CAMERA";
            // 
            // _lblCameraTilt
            // 
            _lblCameraTilt.AutoSize = true;
            _lblCameraTilt.BackColor = Color.Transparent;
            _lblCameraTilt.ForeColor = Color.FromArgb(201, 209, 217);
            _lblCameraTilt.Location = new Point(9, 460);
            _lblCameraTilt.Name = "_lblCameraTilt";
            _lblCameraTilt.Size = new Size(25, 17);
            _lblCameraTilt.TabIndex = 12;
            _lblCameraTilt.Text = "Tilt";
            // 
            // _lblCameraZoom
            // 
            _lblCameraZoom.AutoSize = true;
            _lblCameraZoom.BackColor = Color.Transparent;
            _lblCameraZoom.ForeColor = Color.FromArgb(201, 209, 217);
            _lblCameraZoom.Location = new Point(9, 517);
            _lblCameraZoom.Name = "_lblCameraZoom";
            _lblCameraZoom.Size = new Size(78, 17);
            _lblCameraZoom.TabIndex = 14;
            _lblCameraZoom.Text = "Zoom (FOV)";
            // 
            // _lblSec3
            // 
            _lblSec3.AutoSize = true;
            _lblSec3.BackColor = Color.Transparent;
            _lblSec3.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSec3.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSec3.Location = new Point(9, 621);
            _lblSec3.Name = "_lblSec3";
            _lblSec3.Size = new Size(37, 15);
            _lblSec3.TabIndex = 17;
            _lblSec3.Text = "TRIM";
            // 
            // _lblSec4
            // 
            _lblSec4.AutoSize = true;
            _lblSec4.BackColor = Color.Transparent;
            _lblSec4.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSec4.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSec4.Location = new Point(9, 755);
            _lblSec4.Name = "_lblSec4";
            _lblSec4.Size = new Size(71, 15);
            _lblSec4.TabIndex = 21;
            _lblSec4.Text = "DETECTION";
            // 
            // _lblMinDetectConf
            // 
            _lblMinDetectConf.AutoSize = true;
            _lblMinDetectConf.BackColor = Color.Transparent;
            _lblMinDetectConf.ForeColor = Color.FromArgb(201, 209, 217);
            _lblMinDetectConf.Location = new Point(9, 843);
            _lblMinDetectConf.Name = "_lblMinDetectConf";
            _lblMinDetectConf.Size = new Size(137, 17);
            _lblMinDetectConf.TabIndex = 24;
            _lblMinDetectConf.Text = "Min detect confidence";
            // 
            // _lblSec5
            // 
            _lblSec5.AutoSize = true;
            _lblSec5.BackColor = Color.Transparent;
            _lblSec5.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSec5.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSec5.Location = new Point(9, 911);
            _lblSec5.Name = "_lblSec5";
            _lblSec5.Size = new Size(44, 15);
            _lblSec5.TabIndex = 26;
            _lblSec5.Text = "CARVE";
            // 
            // _lblCarveRadius
            // 
            _lblCarveRadius.AutoSize = true;
            _lblCarveRadius.BackColor = Color.Transparent;
            _lblCarveRadius.ForeColor = Color.FromArgb(201, 209, 217);
            _lblCarveRadius.Location = new Point(9, 936);
            _lblCarveRadius.Name = "_lblCarveRadius";
            _lblCarveRadius.Size = new Size(107, 17);
            _lblCarveRadius.TabIndex = 27;
            _lblCarveRadius.Text = "Carve box radius";
            // 
            // _lblCarveHeight
            // 
            _lblCarveHeight.AutoSize = true;
            _lblCarveHeight.BackColor = Color.Transparent;
            _lblCarveHeight.ForeColor = Color.FromArgb(201, 209, 217);
            _lblCarveHeight.Location = new Point(9, 993);
            _lblCarveHeight.Name = "_lblCarveHeight";
            _lblCarveHeight.Size = new Size(107, 17);
            _lblCarveHeight.TabIndex = 29;
            _lblCarveHeight.Text = "Carve box height";
            // 
            // _lblCarveVoxel
            // 
            _lblCarveVoxel.AutoSize = true;
            _lblCarveVoxel.BackColor = Color.Transparent;
            _lblCarveVoxel.ForeColor = Color.FromArgb(201, 209, 217);
            _lblCarveVoxel.Location = new Point(9, 1049);
            _lblCarveVoxel.Name = "_lblCarveVoxel";
            _lblCarveVoxel.Size = new Size(103, 17);
            _lblCarveVoxel.TabIndex = 31;
            _lblCarveVoxel.Text = "Carve resolution";
            // 
            // _lblSec6
            // 
            _lblSec6.AutoSize = true;
            _lblSec6.BackColor = Color.Transparent;
            _lblSec6.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSec6.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSec6.Location = new Point(9, 1117);
            _lblSec6.Name = "_lblSec6";
            _lblSec6.Size = new Size(76, 15);
            _lblSec6.TabIndex = 33;
            _lblSec6.Text = "LINE GRAPH";
            // 
            // _lblLineMergeRadius
            // 
            _lblLineMergeRadius.AutoSize = true;
            _lblLineMergeRadius.BackColor = Color.Transparent;
            _lblLineMergeRadius.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineMergeRadius.Location = new Point(9, 1142);
            _lblLineMergeRadius.Name = "_lblLineMergeRadius";
            _lblLineMergeRadius.Size = new Size(142, 17);
            _lblLineMergeRadius.TabIndex = 34;
            _lblLineMergeRadius.Text = "Endpoint merge radius";
            // 
            // _lblLineMinLength
            // 
            _lblLineMinLength.AutoSize = true;
            _lblLineMinLength.BackColor = Color.Transparent;
            _lblLineMinLength.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineMinLength.Location = new Point(9, 1199);
            _lblLineMinLength.Name = "_lblLineMinLength";
            _lblLineMinLength.Size = new Size(104, 17);
            _lblLineMinLength.TabIndex = 36;
            _lblLineMinLength.Text = "Min edge length";
            // 
            // _lblLineCollinearTol
            // 
            _lblLineCollinearTol.AutoSize = true;
            _lblLineCollinearTol.BackColor = Color.Transparent;
            _lblLineCollinearTol.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineCollinearTol.Location = new Point(9, 1256);
            _lblLineCollinearTol.Name = "_lblLineCollinearTol";
            _lblLineCollinearTol.Size = new Size(117, 17);
            _lblLineCollinearTol.TabIndex = 38;
            _lblLineCollinearTol.Text = "Collinear tolerance";
            // 
            // _lblLineParallelAngleTol
            // 
            _lblLineParallelAngleTol.AutoSize = true;
            _lblLineParallelAngleTol.BackColor = Color.Transparent;
            _lblLineParallelAngleTol.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineParallelAngleTol.Location = new Point(9, 1312);
            _lblLineParallelAngleTol.Name = "_lblLineParallelAngleTol";
            _lblLineParallelAngleTol.Size = new Size(144, 17);
            _lblLineParallelAngleTol.TabIndex = 40;
            _lblLineParallelAngleTol.Text = "Parallel angle tolerance";
            // 
            // _lblLineParallelOffsetTol
            // 
            _lblLineParallelOffsetTol.AutoSize = true;
            _lblLineParallelOffsetTol.BackColor = Color.Transparent;
            _lblLineParallelOffsetTol.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineParallelOffsetTol.Location = new Point(9, 1369);
            _lblLineParallelOffsetTol.Name = "_lblLineParallelOffsetTol";
            _lblLineParallelOffsetTol.Size = new Size(145, 17);
            _lblLineParallelOffsetTol.TabIndex = 42;
            _lblLineParallelOffsetTol.Text = "Parallel offset tolerance";
            // 
            // _lblLineParallelMaxGap
            // 
            _lblLineParallelMaxGap.AutoSize = true;
            _lblLineParallelMaxGap.BackColor = Color.Transparent;
            _lblLineParallelMaxGap.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineParallelMaxGap.Location = new Point(9, 1426);
            _lblLineParallelMaxGap.Name = "_lblLineParallelMaxGap";
            _lblLineParallelMaxGap.Size = new Size(105, 17);
            _lblLineParallelMaxGap.TabIndex = 44;
            _lblLineParallelMaxGap.Text = "Parallel max gap";
            // 
            // _lblLineMaxLiftLen
            // 
            _lblLineMaxLiftLen.AutoSize = true;
            _lblLineMaxLiftLen.BackColor = Color.Transparent;
            _lblLineMaxLiftLen.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineMaxLiftLen.Location = new Point(9, 1482);
            _lblLineMaxLiftLen.Name = "_lblLineMaxLiftLen";
            _lblLineMaxLiftLen.Size = new Size(111, 17);
            _lblLineMaxLiftLen.TabIndex = 46;
            _lblLineMaxLiftLen.Text = "Max 3D lift length";
            // 
            // _lblLineMinLiftLen
            // 
            _lblLineMinLiftLen.AutoSize = true;
            _lblLineMinLiftLen.BackColor = Color.Transparent;
            _lblLineMinLiftLen.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineMinLiftLen.Location = new Point(9, 1539);
            _lblLineMinLiftLen.Name = "_lblLineMinLiftLen";
            _lblLineMinLiftLen.Size = new Size(108, 17);
            _lblLineMinLiftLen.TabIndex = 48;
            _lblLineMinLiftLen.Text = "Min 3D lift length";
            // 
            // _lblLineVerticalTol
            // 
            _lblLineVerticalTol.AutoSize = true;
            _lblLineVerticalTol.BackColor = Color.Transparent;
            _lblLineVerticalTol.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineVerticalTol.Location = new Point(9, 1596);
            _lblLineVerticalTol.Name = "_lblLineVerticalTol";
            _lblLineVerticalTol.Size = new Size(134, 17);
            _lblLineVerticalTol.TabIndex = 50;
            _lblLineVerticalTol.Text = "Vertical wall tolerance";
            // 
            // _lblLineMaxWallHeight
            // 
            _lblLineMaxWallHeight.AutoSize = true;
            _lblLineMaxWallHeight.BackColor = Color.Transparent;
            _lblLineMaxWallHeight.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineMaxWallHeight.Location = new Point(9, 1652);
            _lblLineMaxWallHeight.Name = "_lblLineMaxWallHeight";
            _lblLineMaxWallHeight.Size = new Size(99, 17);
            _lblLineMaxWallHeight.TabIndex = 52;
            _lblLineMaxWallHeight.Text = "Max wall height";
            // 
            // _lblLineCaptureMinTime
            // 
            _lblLineCaptureMinTime.AutoSize = true;
            _lblLineCaptureMinTime.BackColor = Color.Transparent;
            _lblLineCaptureMinTime.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineCaptureMinTime.Location = new Point(9, 1709);
            _lblLineCaptureMinTime.Name = "_lblLineCaptureMinTime";
            _lblLineCaptureMinTime.Size = new Size(166, 17);
            _lblLineCaptureMinTime.TabIndex = 54;
            _lblLineCaptureMinTime.Text = "Min time between captures";
            // 
            // _lblLineCaptureMinDist
            // 
            _lblLineCaptureMinDist.AutoSize = true;
            _lblLineCaptureMinDist.BackColor = Color.Transparent;
            _lblLineCaptureMinDist.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineCaptureMinDist.Location = new Point(9, 1766);
            _lblLineCaptureMinDist.Name = "_lblLineCaptureMinDist";
            _lblLineCaptureMinDist.Size = new Size(189, 17);
            _lblLineCaptureMinDist.TabIndex = 56;
            _lblLineCaptureMinDist.Text = "Min distance between captures";
            // 
            // _lblLineCaptureMinRot
            // 
            _lblLineCaptureMinRot.AutoSize = true;
            _lblLineCaptureMinRot.BackColor = Color.Transparent;
            _lblLineCaptureMinRot.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineCaptureMinRot.Location = new Point(9, 1822);
            _lblLineCaptureMinRot.Name = "_lblLineCaptureMinRot";
            _lblLineCaptureMinRot.Size = new Size(187, 17);
            _lblLineCaptureMinRot.TabIndex = 58;
            _lblLineCaptureMinRot.Text = "Min rotation between captures";
            // 
            // _lblSec7
            // 
            _lblSec7.AutoSize = true;
            _lblSec7.BackColor = Color.Transparent;
            _lblSec7.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSec7.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSec7.Location = new Point(9, 1927);
            _lblSec7.Name = "_lblSec7";
            _lblSec7.Size = new Size(120, 15);
            _lblSec7.TabIndex = 61;
            _lblSec7.Text = "FLIGHT RECORDING";
            // 
            // _lblSec8
            // 
            _lblSec8.AutoSize = true;
            _lblSec8.BackColor = Color.Transparent;
            _lblSec8.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSec8.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSec8.Location = new Point(9, 2158);
            _lblSec8.Name = "_lblSec8";
            _lblSec8.Size = new Size(84, 15);
            _lblSec8.TabIndex = 67;
            _lblSec8.Text = "WORLD GRID";
            // 
            // _lblWorldGridSpacing
            // 
            _lblWorldGridSpacing.AutoSize = true;
            _lblWorldGridSpacing.BackColor = Color.Transparent;
            _lblWorldGridSpacing.ForeColor = Color.FromArgb(201, 209, 217);
            _lblWorldGridSpacing.Location = new Point(9, 2183);
            _lblWorldGridSpacing.Name = "_lblWorldGridSpacing";
            _lblWorldGridSpacing.Size = new Size(82, 17);
            _lblWorldGridSpacing.TabIndex = 68;
            _lblWorldGridSpacing.Text = "Grid spacing";
            // 
            // _lblWorldGridRadius
            // 
            _lblWorldGridRadius.AutoSize = true;
            _lblWorldGridRadius.BackColor = Color.Transparent;
            _lblWorldGridRadius.ForeColor = Color.FromArgb(201, 209, 217);
            _lblWorldGridRadius.Location = new Point(9, 2239);
            _lblWorldGridRadius.Name = "_lblWorldGridRadius";
            _lblWorldGridRadius.Size = new Size(113, 17);
            _lblWorldGridRadius.TabIndex = 70;
            _lblWorldGridRadius.Text = "Grid max distance";
            // 
            // _lblSec9
            // 
            _lblSec9.AutoSize = true;
            _lblSec9.BackColor = Color.Transparent;
            _lblSec9.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSec9.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSec9.Location = new Point(9, 2307);
            _lblSec9.Name = "_lblSec9";
            _lblSec9.Size = new Size(59, 15);
            _lblSec9.TabIndex = 72;
            _lblSec9.Text = "CAPTURE";
            // 
            // _lblSec10
            // 
            _lblSec10.AutoSize = true;
            _lblSec10.BackColor = Color.Transparent;
            _lblSec10.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSec10.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSec10.Location = new Point(9, 2507);
            _lblSec10.Name = "_lblSec10";
            _lblSec10.Size = new Size(37, 15);
            _lblSec10.TabIndex = 78;
            _lblSec10.Text = "VIEW";
            // 
            // _lblSec11
            // 
            _lblSec11.AutoSize = true;
            _lblSec11.BackColor = Color.Transparent;
            _lblSec11.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSec11.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSec11.Location = new Point(9, 2611);
            _lblSec11.Name = "_lblSec11";
            _lblSec11.Size = new Size(109, 15);
            _lblSec11.TabIndex = 81;
            _lblSec11.Text = "FLIGHT & WEATHER";
            // 
            // _lblTiltAggression
            // 
            _lblTiltAggression.AutoSize = true;
            _lblTiltAggression.BackColor = Color.Transparent;
            _lblTiltAggression.ForeColor = Color.FromArgb(201, 209, 217);
            _lblTiltAggression.Location = new Point(9, 2636);
            _lblTiltAggression.Name = "_lblTiltAggression";
            _lblTiltAggression.Size = new Size(118, 17);
            _lblTiltAggression.TabIndex = 82;
            _lblTiltAggression.Text = "Tilt aggressiveness";
            // 
            // _lblDecelAggression
            // 
            _lblDecelAggression.AutoSize = true;
            _lblDecelAggression.BackColor = Color.Transparent;
            _lblDecelAggression.ForeColor = Color.FromArgb(201, 209, 217);
            _lblDecelAggression.Location = new Point(9, 2693);
            _lblDecelAggression.Name = "_lblDecelAggression";
            _lblDecelAggression.Size = new Size(109, 17);
            _lblDecelAggression.TabIndex = 84;
            _lblDecelAggression.Text = "Stop smoothness";
            // 
            // _lblYawAggression
            // 
            _lblYawAggression.AutoSize = true;
            _lblYawAggression.BackColor = Color.Transparent;
            _lblYawAggression.ForeColor = Color.FromArgb(201, 209, 217);
            _lblYawAggression.Location = new Point(9, 2749);
            _lblYawAggression.Name = "_lblYawAggression";
            _lblYawAggression.Size = new Size(87, 17);
            _lblYawAggression.TabIndex = 86;
            _lblYawAggression.Text = "Rotation stop";
            // 
            // _lblStickExpo
            // 
            _lblStickExpo.AutoSize = true;
            _lblStickExpo.BackColor = Color.Transparent;
            _lblStickExpo.ForeColor = Color.FromArgb(201, 209, 217);
            _lblStickExpo.Location = new Point(9, 2806);
            _lblStickExpo.Name = "_lblStickExpo";
            _lblStickExpo.Size = new Size(67, 17);
            _lblStickExpo.TabIndex = 88;
            _lblStickExpo.Text = "Stick expo";
            // 
            // _lblMaxSpeed
            // 
            _lblMaxSpeed.AutoSize = true;
            _lblMaxSpeed.BackColor = Color.Transparent;
            _lblMaxSpeed.ForeColor = Color.FromArgb(201, 209, 217);
            _lblMaxSpeed.Location = new Point(9, 2863);
            _lblMaxSpeed.Name = "_lblMaxSpeed";
            _lblMaxSpeed.Size = new Size(73, 17);
            _lblMaxSpeed.TabIndex = 90;
            _lblMaxSpeed.Text = "Max speed";
            // 
            // _lblMaxClimb
            // 
            _lblMaxClimb.AutoSize = true;
            _lblMaxClimb.BackColor = Color.Transparent;
            _lblMaxClimb.ForeColor = Color.FromArgb(201, 209, 217);
            _lblMaxClimb.Location = new Point(9, 2919);
            _lblMaxClimb.Name = "_lblMaxClimb";
            _lblMaxClimb.Size = new Size(95, 17);
            _lblMaxClimb.TabIndex = 92;
            _lblMaxClimb.Text = "Max climb rate";
            // 
            // _lblMaxYawRate
            // 
            _lblMaxYawRate.AutoSize = true;
            _lblMaxYawRate.BackColor = Color.Transparent;
            _lblMaxYawRate.ForeColor = Color.FromArgb(201, 209, 217);
            _lblMaxYawRate.Location = new Point(9, 2976);
            _lblMaxYawRate.Name = "_lblMaxYawRate";
            _lblMaxYawRate.Size = new Size(86, 17);
            _lblMaxYawRate.TabIndex = 94;
            _lblMaxYawRate.Text = "Max yaw rate";
            // 
            // _lblOrbitRadius
            // 
            _lblOrbitRadius.AutoSize = true;
            _lblOrbitRadius.BackColor = Color.Transparent;
            _lblOrbitRadius.ForeColor = Color.FromArgb(201, 209, 217);
            _lblOrbitRadius.Location = new Point(9, 3033);
            _lblOrbitRadius.Name = "_lblOrbitRadius";
            _lblOrbitRadius.Size = new Size(78, 17);
            _lblOrbitRadius.TabIndex = 96;
            _lblOrbitRadius.Text = "Orbit radius";
            // 
            // _lblOrbitHeight
            // 
            _lblOrbitHeight.AutoSize = true;
            _lblOrbitHeight.BackColor = Color.Transparent;
            _lblOrbitHeight.ForeColor = Color.FromArgb(201, 209, 217);
            _lblOrbitHeight.Location = new Point(9, 3089);
            _lblOrbitHeight.Name = "_lblOrbitHeight";
            _lblOrbitHeight.Size = new Size(78, 17);
            _lblOrbitHeight.TabIndex = 98;
            _lblOrbitHeight.Text = "Orbit height";
            // 
            // _lblOrbitSpeed
            // 
            _lblOrbitSpeed.AutoSize = true;
            _lblOrbitSpeed.BackColor = Color.Transparent;
            _lblOrbitSpeed.ForeColor = Color.FromArgb(201, 209, 217);
            _lblOrbitSpeed.Location = new Point(9, 3146);
            _lblOrbitSpeed.Name = "_lblOrbitSpeed";
            _lblOrbitSpeed.Size = new Size(78, 17);
            _lblOrbitSpeed.TabIndex = 100;
            _lblOrbitSpeed.Text = "Orbit speed";
            // 
            // _lblLineDistance
            // 
            _lblLineDistance.AutoSize = true;
            _lblLineDistance.BackColor = Color.Transparent;
            _lblLineDistance.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineDistance.Location = new Point(9, 3203);
            _lblLineDistance.Name = "_lblLineDistance";
            _lblLineDistance.Size = new Size(114, 17);
            _lblLineDistance.TabIndex = 102;
            _lblLineDistance.Text = "Line pass distance";
            // 
            // _lblLineHeading
            // 
            _lblLineHeading.AutoSize = true;
            _lblLineHeading.BackColor = Color.Transparent;
            _lblLineHeading.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineHeading.Location = new Point(9, 3259);
            _lblLineHeading.Name = "_lblLineHeading";
            _lblLineHeading.Size = new Size(113, 17);
            _lblLineHeading.TabIndex = 104;
            _lblLineHeading.Text = "Line pass heading";
            // 
            // _lblLineSpeed
            // 
            _lblLineSpeed.AutoSize = true;
            _lblLineSpeed.BackColor = Color.Transparent;
            _lblLineSpeed.ForeColor = Color.FromArgb(201, 209, 217);
            _lblLineSpeed.Location = new Point(9, 3316);
            _lblLineSpeed.Name = "_lblLineSpeed";
            _lblLineSpeed.Size = new Size(102, 17);
            _lblLineSpeed.TabIndex = 106;
            _lblLineSpeed.Text = "Line pass speed";
            // 
            // _lblWindSpeed
            // 
            _lblWindSpeed.AutoSize = true;
            _lblWindSpeed.BackColor = Color.Transparent;
            _lblWindSpeed.ForeColor = Color.FromArgb(201, 209, 217);
            _lblWindSpeed.Location = new Point(9, 3373);
            _lblWindSpeed.Name = "_lblWindSpeed";
            _lblWindSpeed.Size = new Size(78, 17);
            _lblWindSpeed.TabIndex = 108;
            _lblWindSpeed.Text = "Wind speed";
            // 
            // _lblWindDir
            // 
            _lblWindDir.AutoSize = true;
            _lblWindDir.BackColor = Color.Transparent;
            _lblWindDir.ForeColor = Color.FromArgb(201, 209, 217);
            _lblWindDir.Location = new Point(9, 3429);
            _lblWindDir.Name = "_lblWindDir";
            _lblWindDir.Size = new Size(70, 17);
            _lblWindDir.TabIndex = 110;
            _lblWindDir.Text = "Wind from";
            // 
            // _lblGustTo
            // 
            _lblGustTo.AutoSize = true;
            _lblGustTo.BackColor = Color.Transparent;
            _lblGustTo.ForeColor = Color.FromArgb(201, 209, 217);
            _lblGustTo.Location = new Point(9, 3486);
            _lblGustTo.Name = "_lblGustTo";
            _lblGustTo.Size = new Size(50, 17);
            _lblGustTo.TabIndex = 112;
            _lblGustTo.Text = "Gust to";
            // 
            // _lblGustPeriod
            // 
            _lblGustPeriod.AutoSize = true;
            _lblGustPeriod.BackColor = Color.Transparent;
            _lblGustPeriod.ForeColor = Color.FromArgb(201, 209, 217);
            _lblGustPeriod.Location = new Point(9, 3543);
            _lblGustPeriod.Name = "_lblGustPeriod";
            _lblGustPeriod.Size = new Size(77, 17);
            _lblGustPeriod.TabIndex = 114;
            _lblGustPeriod.Text = "Gust period";
            // 
            // _lblWindWander
            // 
            _lblWindWander.AutoSize = true;
            _lblWindWander.BackColor = Color.Transparent;
            _lblWindWander.ForeColor = Color.FromArgb(201, 209, 217);
            _lblWindWander.Location = new Point(9, 3599);
            _lblWindWander.Name = "_lblWindWander";
            _lblWindWander.Size = new Size(107, 17);
            _lblWindWander.TabIndex = 116;
            _lblWindWander.Text = "Direction wander";
            // 
            // _lblSec12
            // 
            _lblSec12.AutoSize = true;
            _lblSec12.BackColor = Color.Transparent;
            _lblSec12.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSec12.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSec12.Location = new Point(9, 3735);
            _lblSec12.Name = "_lblSec12";
            _lblSec12.Size = new Size(47, 15);
            _lblSec12.TabIndex = 120;
            _lblSec12.Text = "STICKS";
            // 
            // _lblStickHeight
            // 
            _lblStickHeight.AutoSize = true;
            _lblStickHeight.BackColor = Color.Transparent;
            _lblStickHeight.ForeColor = Color.FromArgb(201, 209, 217);
            _lblStickHeight.Location = new Point(9, 3760);
            _lblStickHeight.Name = "_lblStickHeight";
            _lblStickHeight.Size = new Size(46, 17);
            _lblStickHeight.TabIndex = 121;
            _lblStickHeight.Text = "Height";
            // 
            // _lblStickSpacing
            // 
            _lblStickSpacing.AutoSize = true;
            _lblStickSpacing.BackColor = Color.Transparent;
            _lblStickSpacing.ForeColor = Color.FromArgb(201, 209, 217);
            _lblStickSpacing.Location = new Point(9, 3817);
            _lblStickSpacing.Name = "_lblStickSpacing";
            _lblStickSpacing.Size = new Size(54, 17);
            _lblStickSpacing.TabIndex = 123;
            _lblStickSpacing.Text = "Spacing";
            // 
            // _lblRingOpacity
            // 
            _lblRingOpacity.AutoSize = true;
            _lblRingOpacity.BackColor = Color.Transparent;
            _lblRingOpacity.ForeColor = Color.FromArgb(201, 209, 217);
            _lblRingOpacity.Location = new Point(9, 3874);
            _lblRingOpacity.Name = "_lblRingOpacity";
            _lblRingOpacity.Size = new Size(114, 17);
            _lblRingOpacity.TabIndex = 125;
            _lblRingOpacity.Text = "Outer ring opacity";
            // 
            // _lblKnobOpacity
            // 
            _lblKnobOpacity.AutoSize = true;
            _lblKnobOpacity.BackColor = Color.Transparent;
            _lblKnobOpacity.ForeColor = Color.FromArgb(201, 209, 217);
            _lblKnobOpacity.Location = new Point(9, 3930);
            _lblKnobOpacity.Name = "_lblKnobOpacity";
            _lblKnobOpacity.Size = new Size(117, 17);
            _lblKnobOpacity.TabIndex = 127;
            _lblKnobOpacity.Text = "Inner circle opacity";
            // 
            // _lblRingHue
            // 
            _lblRingHue.AutoSize = true;
            _lblRingHue.BackColor = Color.Transparent;
            _lblRingHue.ForeColor = Color.FromArgb(201, 209, 217);
            _lblRingHue.Location = new Point(9, 3987);
            _lblRingHue.Name = "_lblRingHue";
            _lblRingHue.Size = new Size(109, 17);
            _lblRingHue.TabIndex = 129;
            _lblRingHue.Text = "Outer ring colour";
            // 
            // _lblKnobHue
            // 
            _lblKnobHue.AutoSize = true;
            _lblKnobHue.BackColor = Color.Transparent;
            _lblKnobHue.ForeColor = Color.FromArgb(201, 209, 217);
            _lblKnobHue.Location = new Point(9, 4044);
            _lblKnobHue.Name = "_lblKnobHue";
            _lblKnobHue.Size = new Size(112, 17);
            _lblKnobHue.TabIndex = 131;
            _lblKnobHue.Text = "Inner circle colour";
            // 
            // _lblStickSize
            // 
            _lblStickSize.AutoSize = true;
            _lblStickSize.BackColor = Color.Transparent;
            _lblStickSize.ForeColor = Color.FromArgb(201, 209, 217);
            _lblStickSize.Location = new Point(9, 4100);
            _lblStickSize.Name = "_lblStickSize";
            _lblStickSize.Size = new Size(60, 17);
            _lblStickSize.TabIndex = 133;
            _lblStickSize.Text = "Stick size";
            // 
            // _lblSec13
            // 
            _lblSec13.AutoSize = true;
            _lblSec13.BackColor = Color.Transparent;
            _lblSec13.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSec13.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSec13.Location = new Point(9, 4236);
            _lblSec13.Name = "_lblSec13";
            _lblSec13.Size = new Size(92, 15);
            _lblSec13.TabIndex = 137;
            _lblSec13.Text = "PERFORMANCE";
            // 
            // _lblVideoSize
            // 
            _lblVideoSize.AutoSize = true;
            _lblVideoSize.BackColor = Color.Transparent;
            _lblVideoSize.ForeColor = Color.FromArgb(201, 209, 217);
            _lblVideoSize.Location = new Point(9, 4428);
            _lblVideoSize.Name = "_lblVideoSize";
            _lblVideoSize.Size = new Size(113, 17);
            _lblVideoSize.TabIndex = 144;
            _lblVideoSize.Text = "Video display size";
            // 
            // _lblPollDelay
            // 
            _lblPollDelay.AutoSize = true;
            _lblPollDelay.BackColor = Color.Transparent;
            _lblPollDelay.ForeColor = Color.FromArgb(201, 209, 217);
            _lblPollDelay.Location = new Point(9, 4485);
            _lblPollDelay.Name = "_lblPollDelay";
            _lblPollDelay.Size = new Size(115, 17);
            _lblPollDelay.TabIndex = 146;
            _lblPollDelay.Text = "Capture poll delay";
            // 
            // _lblRenderQuality
            // 
            _lblRenderQuality.AutoSize = true;
            _lblRenderQuality.BackColor = Color.Transparent;
            _lblRenderQuality.ForeColor = Color.FromArgb(201, 209, 217);
            _lblRenderQuality.Location = new Point(9, 4541);
            _lblRenderQuality.Name = "_lblRenderQuality";
            _lblRenderQuality.Size = new Size(169, 17);
            _lblRenderQuality.TabIndex = 148;
            _lblRenderQuality.Text = "Render quality (next launch)";
            // 
            // _lblSec14
            // 
            _lblSec14.AutoSize = true;
            _lblSec14.BackColor = Color.Transparent;
            _lblSec14.Font = new Font("Segoe UI", 9F, FontStyle.Bold);
            _lblSec14.ForeColor = Color.FromArgb(139, 148, 158);
            _lblSec14.Location = new Point(9, 4646);
            _lblSec14.Name = "_lblSec14";
            _lblSec14.Size = new Size(104, 15);
            _lblSec14.TabIndex = 151;
            _lblSec14.Text = "AIRSIM OPTIONS";
            // 
            // _video
            // 
            _video.BackColor = Color.Black;
            _video.Dock = DockStyle.Fill;
            _video.Location = new Point(0, 0);
            _video.Name = "_video";
            _video.Size = new Size(1035, 316);
            _video.TabIndex = 31;
            _video.TabStop = false;
            //
            // _videoArea
            //
            _videoArea.Anchor = AnchorStyles.Top | AnchorStyles.Bottom | AnchorStyles.Left | AnchorStyles.Right;
            _videoArea.BackColor = Color.Black;
            _videoArea.Controls.Add(_telemetry);
            _videoArea.Controls.Add(_altCorrectionLight);
            _videoArea.Controls.Add(_horizCorrectionLight);
            _videoArea.Controls.Add(_yawCorrectionLight);
            _videoArea.Controls.Add(_detectLog);
            _videoArea.Controls.Add(_video);
            _videoArea.Location = new Point(3, 152);
            _videoArea.Name = "_videoArea";
            _videoArea.Size = new Size(885, 316);
            _videoArea.TabIndex = 31;
            // 
            // AirSimForm
            // 
            AutoScaleDimensions = new SizeF(7F, 17F);
            AutoScaleMode = AutoScaleMode.Font;
            BackColor = Color.FromArgb(30, 34, 40);
            ClientSize = new Size(1267, 499);
            Controls.Add(_btnApiControl);
            Controls.Add(_btnArm);
            Controls.Add(_btnTakeoff);
            Controls.Add(_btnLand);
            Controls.Add(_btnHover);
            Controls.Add(_btnSticksLive);
            Controls.Add(_btnDetect);
            Controls.Add(_btnMap);
            Controls.Add(_btn3D);
            Controls.Add(_btnWaypoints);
            Controls.Add(_btnMarkPoint);
            Controls.Add(_btnCloud);
            Controls.Add(_btnCloudView);
            Controls.Add(_btnScene);
            Controls.Add(_btnScan);
            Controls.Add(_btnSaveLoc);
            Controls.Add(_btnGoLoc);
            Controls.Add(_btnLinePass);
            Controls.Add(_btnOrbitWizard);
            Controls.Add(_btnWorldMap);
            Controls.Add(_btnAutoTune);
            Controls.Add(_btnLines);
            Controls.Add(_btnWorldGrid);
            Controls.Add(_btnSolidify);
            Controls.Add(_lblSurvey);
            Controls.Add(_status);
            Controls.Add(_dotConnected);
            Controls.Add(_dotArmed);
            Controls.Add(_dotSticks);
            Controls.Add(_dotGamepad);
            Controls.Add(_settingsScroll);
            Controls.Add(_menu);
            Controls.Add(_videoArea);
            MainMenuStrip = _menu;
            Name = "AirSimForm";
            Text = "AirSim";
            ((System.ComponentModel.ISupportInitialize)_sldLineMergeRadius).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineMinLength).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineCollinearTol).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineParallelAngleTol).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineParallelOffsetTol).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineParallelMaxGap).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineMaxLiftLenM).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineMinLiftLenM).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineVerticalTol).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineMaxWallHeightM).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineCaptureMinTimeMs).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineCaptureMinDistCm).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineCaptureMinRotDeg).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineDetectScale).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineDetectAngle).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineDetectDensity).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineDetectMinLen).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsMergeRadius).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsMinLength).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsCollinearTol).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsParallelAngleTol).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsParallelOffsetTol).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsParallelMaxGap).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsMaxLiftLen).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsMinLiftLen).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsVerticalTol).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsMaxWallHeight).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsDetectScale).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsDetectAngle).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsDetectDensity).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepStepsDetectMinLen).EndInit();
            ((System.ComponentModel.ISupportInitialize)_numSweepDelayMs).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldWorldGridSpacingM).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldWorldGridRadiusM).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldMinDetectConf).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldCarveRadius).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldCarveHeight).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldCarveVoxel).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldStickSize).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldStickHeight).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldStickSpacing).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldRingOpacity).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldKnobOpacity).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldRingHue).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldKnobHue).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldPitchTrim).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldRollTrim).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldTiltAggression).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldYawAggression).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldDecelAggression).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldWindSpeed).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldWindDir).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldGustTo).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldGustPeriod).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldWindWander).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldMaxSpeed).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldMaxClimb).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldOrbitRadius).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldOrbitHeight).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldOrbitSpeed).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineDistance).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineHeading).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldLineSpeed).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldMaxYawRate).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldStickExpo).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldCameraTilt).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldCameraZoom).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldVideoSize).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldPollDelay).EndInit();
            ((System.ComponentModel.ISupportInitialize)_sldRenderQuality).EndInit();
            _menu.ResumeLayout(false);
            _menu.PerformLayout();
            _settingsScroll.Content.ResumeLayout(false);
            _settingsScroll.Content.PerformLayout();
            ((System.ComponentModel.ISupportInitialize)_video).EndInit();
            _videoArea.ResumeLayout(false);
            ResumeLayout(false);
            PerformLayout();
        }

        private System.ComponentModel.IContainer components;
        private TouchPictureBox _video;
        private Panel _videoArea;
    }
}
