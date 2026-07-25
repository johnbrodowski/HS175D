namespace HS175D
{
    /// <summary>One ground point marked via the bottom-camera ring-alignment trigger
    /// (AirSimPanel). World X/Y only (metres, same local frame as everything else here) - no
    /// altitude, since these are ground-plane targets for horizontal station-keeping, not full 3D
    /// survey fixes (compare SurveyGroup in ObjectTriangulation.cs, which does carry altitude).</summary>
    public sealed class Waypoint
    {
        public int Number;   // 1-based DISPLAY order - renumbered on every add/remove/reorder, not a stable ID
        public double X, Y;
        public override string ToString() => $"#{Number}   X={X:F1}  Y={Y:F1}";
    }

    /// <summary>Ordered, reorderable list of Waypoints - the "beginning implementation of waypoints"
    /// the align-to-point feature builds toward. Right now it only backs one-at-a-time
    /// align/station-keeping (AirSimPanel.StartAlign); nothing here sequences a flight through them
    /// yet.</summary>
    public sealed class WaypointList
    {
        readonly object _gate = new();
        readonly List<Waypoint> _points = new();

        public Waypoint Add(double x, double y)
        {
            lock (_gate)
            {
                var w = new Waypoint { X = x, Y = y };
                _points.Add(w);
                Renumber();
                return w;
            }
        }

        public void Remove(int number) { lock (_gate) { _points.RemoveAll(w => w.Number == number); Renumber(); } }

        public void Move(int number, int delta)
        {
            lock (_gate)
            {
                int idx = _points.FindIndex(w => w.Number == number);
                int dst = idx + delta;
                if (idx < 0 || dst < 0 || dst >= _points.Count) return;
                (_points[idx], _points[dst]) = (_points[dst], _points[idx]);
                Renumber();
            }
        }

        void Renumber() { for (int i = 0; i < _points.Count; i++) _points[i].Number = i + 1; }

        public List<Waypoint> Snapshot() { lock (_gate) return _points.Select(p => new Waypoint { Number = p.Number, X = p.X, Y = p.Y }).ToList(); }
    }
}
