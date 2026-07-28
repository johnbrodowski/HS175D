namespace HS175D
{
    /// <summary>The primitive shape a class of object is drawn as in the world-model view.</summary>
    public enum PrimitiveKind { Box, CylinderSphere, Capsule }

    /// <summary>How to draw one class: which primitive, and the default footprint/height to fall back on
    /// until enough sightings give a measured size.</summary>
    public readonly record struct ShapeRecipe(PrimitiveKind Kind, double DefaultWidthM, double DefaultHeightM);

    /// <summary>An immutable render view of one tracked world object - what WorldMapForm reads.</summary>
    public readonly record struct WorldObjectView(
        double X, double Y, double Z, string Label, int ClassId,
        double WidthM, double HeightM, int Observations, float Confidence);

    /// <summary>
    /// The persistent "one instance per real physical object" model behind the live world-model view
    /// (WorldMapForm) - the Tier-1 rough map: instead of accumulating raw points like PointCloudModel,
    /// each real object the drone detects while flying becomes ONE tracked instance with a running-mean
    /// position + rough width/height, refined (Welford) as more sightings arrive, then rendered as a
    /// simple primitive (box / cylinder+sphere / capsule) sized and placed from that estimate.
    ///
    /// Identity = label + spatial proximity: a new sighting merges into the nearest same-label instance
    /// within <see cref="MergeRadiusM"/>, else starts a new one. That radius is object-scale (a few
    /// metres), deliberately much coarser than PointCloudModel's ~1.2 m point-merge, because here two
    /// nearby readings of the same car SHOULD be one car, not two points. Count is dozens of objects,
    /// not millions of points, so a plain linear scan is fine - no voxel grid needed.
    ///
    /// Threading mirrors PointCloudModel/TriangulationStore: one lock guards all mutation and the
    /// snapshot the UI reads.
    /// </summary>
    public sealed class WorldObjectRegistry
    {
        public double MergeRadiusM = 3.0;   // same-label sightings within this fuse into one instance

        readonly object _gate = new();
        readonly List<Instance> _objects = new();

        sealed class Instance
        {
            public string Label = "";
            public int ClassId;
            public int Observations;
            public double SumConf;
            public double MeanX, MeanY, MeanZ;   // world frame X=north, Y=east, Z=up (ground-contact point)
            public double M2X, M2Y, M2Z;         // Welford sum-of-squared-deviations (position spread)
            public double MeanW, MeanH;          // running-mean rough width/height, metres
            public float Confidence;
            public DateTime FirstSeen, LastSeen;

            public float DetConfAvg => Observations > 0 ? (float)(SumConf / Observations) : 0f;
            public double ErrorM => Observations > 1 ? Math.Sqrt((M2X + M2Y + M2Z) / (Observations - 1)) : double.NaN;
        }

        /// <summary>Fold one detection sighting into the registry. <paramref name="position"/> is the
        /// object's ground-contact point in world frame (X=north, Y=east, Z=up). Width/height are the
        /// rough real-world extents estimated from the detection box (see CameraModel.EstimateSpanM);
        /// zero/negative means "no measurement this frame" and the running mean is left to the recipe
        /// default via the snapshot.</summary>
        public void Observe(string label, int classId, Vec3 position, double widthM, double heightM, float detConf, DateTime when)
        {
            lock (_gate)
            {
                var inst = FindNear(label, position) ?? NewInstance(label, classId, position, when);
                inst.Observations++;
                double dx = position.X - inst.MeanX; inst.MeanX += dx / inst.Observations; inst.M2X += dx * (position.X - inst.MeanX);
                double dy = position.Y - inst.MeanY; inst.MeanY += dy / inst.Observations; inst.M2Y += dy * (position.Y - inst.MeanY);
                double dz = position.Z - inst.MeanZ; inst.MeanZ += dz / inst.Observations; inst.M2Z += dz * (position.Z - inst.MeanZ);
                if (widthM > 0) inst.MeanW += (widthM - inst.MeanW) / inst.Observations;
                if (heightM > 0) inst.MeanH += (heightM - inst.MeanH) / inst.Observations;
                inst.SumConf += detConf;
                inst.LastSeen = when;
                inst.Confidence = ComputeConfidence(inst);
            }
        }

        Instance? FindNear(string label, Vec3 p)
        {
            Instance? best = null; double bestD = MergeRadiusM;
            foreach (var o in _objects)
            {
                if (!string.Equals(o.Label, label, StringComparison.OrdinalIgnoreCase)) continue;
                double d = Math.Sqrt((o.MeanX - p.X) * (o.MeanX - p.X) + (o.MeanY - p.Y) * (o.MeanY - p.Y) + (o.MeanZ - p.Z) * (o.MeanZ - p.Z));
                if (d <= bestD) { bestD = d; best = o; }
            }
            return best;
        }

        Instance NewInstance(string label, int classId, Vec3 p, DateTime when)
        {
            var inst = new Instance { Label = label, ClassId = classId, MeanX = p.X, MeanY = p.Y, MeanZ = p.Z, FirstSeen = when };
            _objects.Add(inst);
            return inst;
        }

        // Same shape as PointCloudModel.ComputeConfidence: saturating observation count + the detector's
        // own confidence + how tightly the sightings agree spatially. Lets a fresh single sighting render
        // faint/tentative and firm up as it's re-seen, giving the "converging" feel.
        static float ComputeConfidence(Instance o)
        {
            double obsFactor = 1.0 - Math.Exp(-o.Observations / 4.0);       // ~0.22@1, ~0.63@4, ~0.92@10
            double err = o.ErrorM;
            double agree = double.IsNaN(err) ? 0.5 : 1.0 / (1.0 + err);     // 1 m spread -> 0.5
            double c = 0.5 * obsFactor + 0.3 * o.DetConfAvg + 0.2 * agree;
            return (float)Math.Clamp(c, 0.0, 1.0);
        }

        public void Clear() { lock (_gate) _objects.Clear(); }

        public int Count { get { lock (_gate) return _objects.Count; } }

        /// <summary>Immutable snapshot for the renderer. Width/height fall back to the class recipe's
        /// defaults when no real measurement has landed yet (mean still 0), so a just-detected object
        /// still draws at a plausible size instead of a zero-size point.</summary>
        public IReadOnlyList<WorldObjectView> GetSnapshot()
        {
            lock (_gate)
            {
                var list = new List<WorldObjectView>(_objects.Count);
                foreach (var o in _objects)
                {
                    var recipe = RecipeFor(o.Label);
                    double w = o.MeanW > 0.05 ? o.MeanW : recipe.DefaultWidthM;
                    double h = o.MeanH > 0.05 ? o.MeanH : recipe.DefaultHeightM;
                    list.Add(new WorldObjectView(o.MeanX, o.MeanY, o.MeanZ, o.Label, o.ClassId, w, h, o.Observations, o.Confidence));
                }
                return list;
            }
        }

        // ---- class -> primitive shape recipes ----------------------------------------------------
        // Explicit entries for the COCO-80 classes actually likely to show up in an AirSimNH-style
        // scene; everything else gets GenericFallback, so an unmapped class still renders (as a small
        // box) rather than being silently dropped. A future model that emits "house"/"tree" only needs
        // rows added here - no other code changes. Default sizes are rough real-world metres; a measured
        // width/height from EstimateSpanM overrides them once sightings converge.
        static readonly ShapeRecipe GenericFallback = new(PrimitiveKind.Box, 1.0, 1.0);
        static readonly Dictionary<string, ShapeRecipe> Recipes = new(StringComparer.OrdinalIgnoreCase)
        {
            ["car"] = new(PrimitiveKind.Box, 1.8, 1.5),
            ["truck"] = new(PrimitiveKind.Box, 2.4, 3.0),
            ["bus"] = new(PrimitiveKind.Box, 2.5, 3.2),
            ["motorcycle"] = new(PrimitiveKind.Box, 0.8, 1.2),
            ["bicycle"] = new(PrimitiveKind.Box, 0.6, 1.1),
            ["bench"] = new(PrimitiveKind.Box, 1.5, 0.9),
            ["person"] = new(PrimitiveKind.Capsule, 0.6, 1.8),
            ["dog"] = new(PrimitiveKind.Capsule, 0.5, 0.6),
            ["cat"] = new(PrimitiveKind.Capsule, 0.4, 0.4),
            ["horse"] = new(PrimitiveKind.Capsule, 0.8, 1.8),
            ["cow"] = new(PrimitiveKind.Capsule, 0.9, 1.6),
            ["sheep"] = new(PrimitiveKind.Capsule, 0.6, 1.0),
            ["bird"] = new(PrimitiveKind.Capsule, 0.3, 0.3),
            ["elephant"] = new(PrimitiveKind.Capsule, 1.5, 3.0),
            ["bear"] = new(PrimitiveKind.Capsule, 1.0, 1.4),
            ["potted plant"] = new(PrimitiveKind.CylinderSphere, 0.8, 1.2),
            // Stand-in for the unified "animal" identity (see AirSimPanel.ClassifyDetection).
            ["animal"] = new(PrimitiveKind.Capsule, 0.8, 1.2),
        };

        public static ShapeRecipe RecipeFor(string label) =>
            Recipes.TryGetValue(label, out var r) ? r : GenericFallback;
    }
}
