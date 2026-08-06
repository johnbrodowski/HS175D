namespace HS175D
{
    /// <summary>
    /// Shape-from-silhouette (visual hull) reconstruction via voxel carving. This is the deliberate
    /// alternative to the single-depth "billboard" fill (CameraModel.ProjectAtDepth /
    /// AirSimPanel.ProjectDetectionToCloud) for a LOCKED target captured from many angles: every point
    /// from one billboard frame is coplanar (same depth), so stacking several flat cards from different
    /// angles just superimposes cutouts instead of reconstructing volume - confirmed this session across
    /// many real captures that no amount of tuning triangulation accuracy, voxel merge size, or
    /// boundary/interior sampling density turns a billboard fill into a recognizable shape. Carving
    /// instead discretizes a box around the target into a voxel grid and, for every voxel, checks its
    /// projection against EVERY buffered frame's own detected silhouette; a voxel that lands outside the
    /// silhouette in even one frame (while still being genuinely visible to that frame) is carved away.
    /// What survives approximates the true 3D shape.
    ///
    /// Pure static geometry - no WinForms/Task/UI concerns, same division of labour as
    /// RayGeometry3D/RayGeometry; AirSimPanel.cs owns the frame buffering, threading, and point-cloud
    /// injection.
    ///
    /// Known, accepted limitation of the classical technique (not a bug here): concavities the
    /// silhouette can never see into from any buffered angle (e.g. a tight gap between two legs that no
    /// viewpoint ever showed background through) stay filled in. More/better-spread viewpoints shrink
    /// this, they don't eliminate it in principle.
    /// </summary>
    public static class VoxelCarver
    {
        /// <summary>One buffered observation: the camera pose that produced it, the locked target's own
        /// decoded segmentation mask that frame, and that ORIGINAL frame's pixel size. FrameW/FrameH are
        /// needed to distinguish "this voxel projects outside the detected box, i.e. is definitely
        /// background" from "this voxel isn't even inside this frame's field of view this time" - the
        /// latter must NOT carve (see Carve's comment for why that distinction is load-bearing).</summary>
        public readonly record struct CarveFrame(CameraModel Camera, YoloSegDetector.SegDetection Mask, int FrameW, int FrameH);

        /// <summary>The volume to carve, in world NED metres. Centred at (CenterX,CenterY) - normally the
        /// locked target's own triangulated/ground-cast fix (AirSimPanel's _scanTarget). Spans
        /// +/-RadiusM horizontally and from GroundZ (ground, NED Z, usually 0) up to GroundZ-HeightM
        /// (NED Z is DOWN, so "up" is more negative). VoxelM is the carving grid's cell edge - a
        /// SEPARATE notion from PointCloudModel.VoxelSizeM (that one is a persistent display/merge
        /// tolerance; this one is a one-shot computation granularity thrown away once ShellPoints is
        /// produced) - see AirSimPanel.Solidify for why the two still have to be reconciled once the
        /// result is injected.</summary>
        public readonly record struct CarveRegion(double CenterX, double CenterY, double GroundZ, double RadiusM, double HeightM, double VoxelM);

        public sealed record CarveResult(
            IReadOnlyList<Vec3> ShellPoints,     // NED metres - feed straight into PointCloudModel.AddGroundObservation
            int VoxelsTotal, int VoxelsSurvived, int FramesUsed, TimeSpan Elapsed);

        public static CarveResult Carve(CarveRegion region, IReadOnlyList<CarveFrame> frames)
        {
            var sw = System.Diagnostics.Stopwatch.StartNew();
            int nx = Math.Max(1, (int)Math.Ceiling(2 * region.RadiusM / region.VoxelM));
            int ny = nx;
            int nz = Math.Max(1, (int)Math.Ceiling(region.HeightM / region.VoxelM));
            double x0 = region.CenterX - nx * region.VoxelM / 2.0;
            double y0 = region.CenterY - ny * region.VoxelM / 2.0;

            int Idx(int i, int j, int k) => (i * ny + j) * nz + k;
            Vec3 Center(int i, int j, int k) => new(
                x0 + (i + 0.5) * region.VoxelM,
                y0 + (j + 0.5) * region.VoxelM,
                region.GroundZ - (k + 0.5) * region.VoxelM);   // k=0 near ground, k=nz-1 highest

            var survived = new bool[nx * ny * nz];
            int survivedCount = 0;

            for (int i = 0; i < nx; i++)
                for (int j = 0; j < ny; j++)
                    for (int k = 0; k < nz; k++)
                    {
                        var c = Center(i, j, k);
                        bool carved = false;
                        int visibleViews = 0;
                        foreach (var f in frames)
                        {
                            var p = f.Camera.Project(c);
                            if (p is not { } px) continue;                                             // behind this camera - no info, don't carve
                            if (px.X < 0 || px.Y < 0 || px.X >= f.FrameW || px.Y >= f.FrameH) continue; // outside this frame's FOV - no info
                            visibleViews++;
                            if (!f.Mask.Box.Contains((int)px.X, (int)px.Y)) { carved = true; break; }   // in frame, outside detected box = definitely background
                            int mx = Math.Clamp((int)Math.Round((px.X - f.Mask.Box.Left) / f.Mask.Box.Width * f.Mask.MaskW - 0.5), 0, f.Mask.MaskW - 1);
                            int my = Math.Clamp((int)Math.Round((px.Y - f.Mask.Box.Top) / f.Mask.Box.Height * f.Mask.MaskH - 0.5), 0, f.Mask.MaskH - 1);
                            if (f.Mask.Mask[my * f.Mask.MaskW + mx] == 0) { carved = true; break; }      // in box, outside the actual silhouette
                        }
                        // A voxel never visible in any frame is unknown, not evidence of solid matter.
                        // Requiring several views prevents a missed/off-frame carve box becoming a full cube.
                        if (!carved && visibleViews >= Math.Min(3, frames.Count)) { survived[Idx(i, j, k)] = true; survivedCount++; }
                    }

            // --- Surface shell extraction: a naive carve keeps every surviving INTERIOR voxel too,
            // producing a solid block. Keep only survivors with >=1 carved-away or out-of-grid
            // 6-connected face-neighbour, so the result reads as a recognizable outline, not a blob.
            bool Alive(int i, int j, int k) => i >= 0 && i < nx && j >= 0 && j < ny && k >= 0 && k < nz && survived[Idx(i, j, k)];
            var shell = new List<Vec3>(Math.Min(survivedCount, 200_000));
            for (int i = 0; i < nx; i++)
                for (int j = 0; j < ny; j++)
                    for (int k = 0; k < nz; k++)
                    {
                        if (!survived[Idx(i, j, k)]) continue;
                        if (!Alive(i - 1, j, k) || !Alive(i + 1, j, k) ||
                            !Alive(i, j - 1, k) || !Alive(i, j + 1, k) ||
                            !Alive(i, j, k - 1) || !Alive(i, j, k + 1))
                            shell.Add(Center(i, j, k));
                    }

            return new CarveResult(shell, nx * ny * nz, survivedCount, frames.Count, sw.Elapsed);
        }
    }
}
