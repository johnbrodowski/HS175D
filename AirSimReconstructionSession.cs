using HS175D.AirSim;

namespace HS175D
{
    /// <summary>Shared RGB-D reconstruction worker for every supported AirSim surface. Submission is
    /// deliberately non-blocking: an occupied worker drops a newer capture instead of accumulating a
    /// backlog that would make the UI stale.</summary>
    public sealed class AirSimReconstructionSession
    {
        readonly DenseSceneCloud _cloud;
        readonly object _gate = new();
        AirSimCameraPose? _lastAcceptedPose;
        DateTime _lastAcceptedUtc = DateTime.MinValue;
        int _processing;

        public const int SampleStride = 4;
        public const double MinDepthM = 0.15;
        public const double MaxDepthM = 80.0;
        public int AcceptedFrames { get; private set; }
        public int DroppedFrames { get; private set; }
        // Captures that never even reached Submit (SimGetRgbdFrame threw, or returned null because
        // AirSim's response didn't pass the width/depth/pose validation) - tracked separately from
        // AcceptedFrames/DroppedFrames above, which only count frames that DID reach Submit and were
        // then throttled by the movement/timing accept gate. A caller stuck at 0/0 needs this to tell
        // "reconstruction never gets usable frames" apart from "frames arrive but nothing moved yet".
        public int CaptureFailures { get; private set; }
        public string? LastCaptureFailure { get; private set; }
        public DenseSceneCloud Cloud => _cloud;

        public AirSimReconstructionSession(DenseSceneCloud? cloud = null) => _cloud = cloud ?? new DenseSceneCloud();

        public void RecordCaptureFailure(string reason)
        {
            CaptureFailures++;
            LastCaptureFailure = reason;
        }

        public bool Submit(AirSimRgbdFrame frame)
        {
            lock (_gate)
            {
                if (!ShouldAccept(frame.CameraPose)) { DroppedFrames++; return false; }
                if (Interlocked.CompareExchange(ref _processing, 1, 0) != 0) { DroppedFrames++; return false; }
                _lastAcceptedPose = frame.CameraPose;
                _lastAcceptedUtc = DateTime.UtcNow;
                AcceptedFrames++;
            }
            _ = Task.Run(() =>
            {
                try { Reconstruct(frame); }
                finally { Volatile.Write(ref _processing, 0); }
            });
            return true;
        }

        bool ShouldAccept(AirSimCameraPose pose)
        {
            if (DateTime.UtcNow - _lastAcceptedUtc < TimeSpan.FromSeconds(1.0 / 3.0)) return false;
            if (_lastAcceptedPose is not { } prior) return true;
            double dx = pose.X - prior.X, dy = pose.Y - prior.Y, dz = pose.Z - prior.Z;
            if (Math.Sqrt(dx * dx + dy * dy + dz * dz) >= 0.25) return true;
            double dot = Math.Abs(pose.W * prior.W + pose.Qx * prior.Qx + pose.Qy * prior.Qy + pose.Qz * prior.Qz);
            dot = Math.Clamp(dot, -1.0, 1.0);
            return 2.0 * Math.Acos(dot) * 180.0 / Math.PI >= 5.0;
        }

        void Reconstruct(AirSimRgbdFrame frame)
        {
            var camera = CameraModel.BuildFromAirSimPose(frame.CameraPose, frame.HorizontalFovDeg, frame.Width, frame.Height);
            var samples = new List<SceneSample>((frame.Width / SampleStride + 1) * (frame.Height / SampleStride + 1));
            for (int v = 0; v < frame.Height; v += SampleStride)
                for (int u = 0; u < frame.Width; u += SampleStride)
                {
                    int i = v * frame.Width + u;
                    float depth = frame.DepthPlanarM[i];
                    if (!float.IsFinite(depth) || depth < MinDepthM || depth > MaxDepthM) continue;
                    var point = camera.ProjectPlanarDepth(u, v, depth);
                    int bi = i * 3;
                    samples.Add(new SceneSample(point, frame.SceneBgr[bi + 2], frame.SceneBgr[bi + 1], frame.SceneBgr[bi]));
                }
            _cloud.AddFrame(samples, camera.Origin, DateTime.UtcNow);
        }
    }
}
