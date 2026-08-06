namespace HS175D
{
    /// <summary>Immutable render/export view of one RGB-D voxel in the shared NED-derived world frame.
    /// X is north, Y east, and Z is altitude up.</summary>
    public readonly record struct DenseScenePointView(double X, double Y, double Z, byte R, byte G, byte B,
        int Observations, DateTime FirstSeen, DateTime LastSeen);

    /// <summary>Thread-safe coloured scene cloud. Points are keyed by their fixed observed voxel rather
    /// than a moving running-mean key, so later observations cannot orphan an index entry.</summary>
    public sealed class DenseSceneCloud
    {
        readonly object _gate = new();
        readonly Dictionary<VoxelKey, Voxel> _voxels = new();
        readonly List<(double X, double Y, double Z)> _cameraPath = new();

        public double VoxelSizeM { get; }
        public int Capacity { get; }

        readonly record struct VoxelKey(int X, int Y, int Z);
        sealed class Voxel
        {
            public double SumX, SumY, SumZ, SumR, SumG, SumB;
            public int Count;
            public DateTime FirstSeen, LastSeen;
        }

        public DenseSceneCloud(double voxelSizeM = 0.10, int capacity = 2_000_000)
        {
            VoxelSizeM = Math.Max(0.01, voxelSizeM);
            Capacity = Math.Max(1_000, capacity);
        }

        VoxelKey KeyOf(double x, double y, double z) => new(
            (int)Math.Floor(x / VoxelSizeM), (int)Math.Floor(y / VoxelSizeM), (int)Math.Floor(z / VoxelSizeM));

        public void AddFrame(IReadOnlyList<SceneSample> samples, Vec3 cameraNed, DateTime when)
        {
            lock (_gate)
            {
                var cameraUp = (cameraNed.X, cameraNed.Y, -cameraNed.Z);
                if (_cameraPath.Count == 0 ||
                    RayGeometry.Distance(cameraUp.X, cameraUp.Y, _cameraPath[^1].X, _cameraPath[^1].Y) >= 0.25)
                    _cameraPath.Add(cameraUp);

                foreach (var sample in samples)
                {
                    if (!double.IsFinite(sample.Ned.X) || !double.IsFinite(sample.Ned.Y) || !double.IsFinite(sample.Ned.Z)) continue;
                    var key = KeyOf(sample.Ned.X, sample.Ned.Y, -sample.Ned.Z);
                    if (!_voxels.TryGetValue(key, out var voxel))
                    {
                        if (_voxels.Count >= Capacity) continue;
                        _voxels[key] = voxel = new Voxel { FirstSeen = when };
                    }
                    voxel.SumX += sample.Ned.X;
                    voxel.SumY += sample.Ned.Y;
                    voxel.SumZ += -sample.Ned.Z;
                    voxel.SumR += sample.R;
                    voxel.SumG += sample.G;
                    voxel.SumB += sample.B;
                    voxel.Count++;
                    voxel.LastSeen = when;
                }
            }
        }

        public void Clear()
        {
            lock (_gate) { _voxels.Clear(); _cameraPath.Clear(); }
        }

        public int Count { get { lock (_gate) return _voxels.Count; } }

        public DenseSceneSnapshot GetSnapshot()
        {
            lock (_gate)
            {
                var points = new List<DenseScenePointView>(_voxels.Count);
                foreach (var voxel in _voxels.Values)
                {
                    if (voxel.Count == 0) continue;
                    double inv = 1.0 / voxel.Count;
                    points.Add(new DenseScenePointView(voxel.SumX * inv, voxel.SumY * inv, voxel.SumZ * inv,
                        (byte)Math.Clamp((int)Math.Round(voxel.SumR * inv), 0, 255),
                        (byte)Math.Clamp((int)Math.Round(voxel.SumG * inv), 0, 255),
                        (byte)Math.Clamp((int)Math.Round(voxel.SumB * inv), 0, 255),
                        voxel.Count, voxel.FirstSeen, voxel.LastSeen));
                }
                return new DenseSceneSnapshot(points, new List<(double X, double Y, double Z)>(_cameraPath));
            }
        }
    }

    public readonly record struct SceneSample(Vec3 Ned, byte R, byte G, byte B);
    public sealed record DenseSceneSnapshot(IReadOnlyList<DenseScenePointView> Points,
        IReadOnlyList<(double X, double Y, double Z)> CameraPath);

    public static class DenseSceneExporter
    {
        public static void ExportPly(string path, DenseSceneSnapshot snapshot)
        {
            using var writer = new StreamWriter(path, false, System.Text.Encoding.ASCII);
            writer.WriteLine("ply");
            writer.WriteLine("format ascii 1.0");
            writer.WriteLine("comment HS175D AirSim RGB-D scene cloud");
            writer.WriteLine($"element vertex {snapshot.Points.Count}");
            writer.WriteLine("property float x"); writer.WriteLine("property float y"); writer.WriteLine("property float z");
            writer.WriteLine("property uchar red"); writer.WriteLine("property uchar green"); writer.WriteLine("property uchar blue");
            writer.WriteLine("end_header");
            foreach (var point in snapshot.Points)
                writer.WriteLine(string.Create(System.Globalization.CultureInfo.InvariantCulture,
                    $"{point.Y:F4} {point.X:F4} {point.Z:F4} {point.R} {point.G} {point.B}"));
        }
    }
}
