using System.Globalization;
using System.IO.Compression;
using System.Text;

namespace HS175D
{
    /// <summary>
    /// Exports the triangulation map (ObjectTriangulation.cs) to KML - or KMZ, which is just that
    /// same KML zipped, picked automatically from the save dialog's chosen extension. KML is the
    /// right primary format here: it's the one Google Earth/Maps format that natively expresses
    /// named points with per-point altitude and connecting lines, which is exactly this data
    /// (survey points, object sightings, flight path, corner-to-corner edges) - KMZ only matters
    /// once you want to bundle custom icon images, which this doesn't need (colors are done via
    /// KML's own icon tint).
    ///
    /// AirSim's local X/Y (metres) has no inherent geo-reference; TriangulationStore.ToLatLon
    /// converts via a flat-earth offset from the drone's live GPS, which is the same approximation
    /// AirSim itself uses for its local frame around the scene's OriginGeopoint - fine at this scale.
    /// Raw sighting/survey bearing LINES are deliberately left out of the export (there can be
    /// thousands) - only confirmed fixes, the flight path, and manual connections are written.
    /// </summary>
    public static class KmlExporter
    {
        public static void Export(string path, TriangulationStore store, TriangulationStore.Snapshot snap)
        {
            string kml = BuildKml(store, snap);
            if (path.EndsWith(".kmz", StringComparison.OrdinalIgnoreCase))
            {
                using var fs = new FileStream(path, FileMode.Create);
                using var zip = new ZipArchive(fs, ZipArchiveMode.Create);
                using var writer = new StreamWriter(zip.CreateEntry("doc.kml").Open(), Encoding.UTF8);
                writer.Write(kml);
            }
            else
            {
                File.WriteAllText(path, kml, Encoding.UTF8);
            }
        }

        static string BuildKml(TriangulationStore store, TriangulationStore.Snapshot snap)
        {
            var sb = new StringBuilder();
            sb.AppendLine("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
            sb.AppendLine("<kml xmlns=\"http://www.opengis.net/kml/2.2\"><Document>");
            sb.Append("<name>").Append(Xml($"HS175D Triangulation Map - {DateTime.Now:yyyy-MM-dd HH:mm}")).AppendLine("</name>");

            if (snap.DronePath.Count > 1)
            {
                sb.AppendLine("<Placemark><name>Flight path</name><Style><LineStyle><color>ffff6f1e</color><width>2</width></LineStyle></Style>");
                sb.Append("<LineString><tessellate>1</tessellate><coordinates>");
                foreach (var p in snap.DronePath)
                    if (store.ToLatLon(p.X, p.Y) is { } ll) sb.Append(Inv(ll.Lon)).Append(',').Append(Inv(ll.Lat)).Append(' ');
                sb.AppendLine("</coordinates></LineString></Placemark>");
            }

            foreach (var t in snap.Tracks)
            {
                if (t.Estimate is not { } est || store.ToLatLon(est.X, est.Y) is not { } ll) continue;
                sb.AppendLine("<Placemark>");
                sb.Append("<name>").Append(Xml(t.Label)).AppendLine("</name>");
                sb.Append("<description>").Append(t.Rays.Count).AppendLine(" sighting(s)</description>");
                sb.Append("<Style><IconStyle><color>").Append(KmlColor(TriangulationMapForm.ColorForLabel(t.Label))).AppendLine("</color><scale>1.1</scale></IconStyle></Style>");
                sb.Append("<Point><coordinates>").Append(Inv(ll.Lon)).Append(',').Append(Inv(ll.Lat)).AppendLine("</coordinates></Point>");
                sb.AppendLine("</Placemark>");
            }

            var byNumber = new Dictionary<int, SurveyGroup>();
            foreach (var g in snap.Groups)
            {
                byNumber[g.Number] = g;
                if (g.Estimate is not { } est || store.ToLatLon(est.X, est.Y) is not { } ll) continue;
                sb.AppendLine("<Placemark>");
                sb.Append("<name>#").Append(g.Number).Append(' ').Append(Xml(g.Name)).AppendLine("</name>");
                sb.Append("<description>").Append(g.Captures.Count).Append(" capture(s), ").Append(Inv(g.AverageAltitudeM)).AppendLine("m altitude</description>");
                sb.AppendLine("<Style><IconStyle><color>ff000000</color><scale>1.2</scale></IconStyle></Style>");
                sb.Append("<Point><altitudeMode>relativeToGround</altitudeMode><coordinates>")
                  .Append(Inv(ll.Lon)).Append(',').Append(Inv(ll.Lat)).Append(',').Append(Inv(g.AverageAltitudeM))
                  .AppendLine("</coordinates></Point>");
                sb.AppendLine("</Placemark>");
            }

            foreach (var (a, b) in snap.Connections)
            {
                if (!byNumber.TryGetValue(a, out var ga) || !byNumber.TryGetValue(b, out var gb)) continue;
                if (ga.Estimate is not { } ea || gb.Estimate is not { } eb) continue;
                if (store.ToLatLon(ea.X, ea.Y) is not { } lla || store.ToLatLon(eb.X, eb.Y) is not { } llb) continue;
                double flat = RayGeometry.Distance(ea.X, ea.Y, eb.X, eb.Y);
                double dist3d = Math.Sqrt(flat * flat + Math.Pow(gb.AverageAltitudeM - ga.AverageAltitudeM, 2));
                sb.AppendLine("<Placemark>");
                sb.Append("<name>").Append(Xml(ga.Name)).Append(" - ").Append(Xml(gb.Name)).Append(" (").Append(dist3d.ToString("F1", CultureInfo.InvariantCulture)).AppendLine("m)</name>");
                sb.AppendLine("<Style><LineStyle><color>ff008cff</color><width>3</width></LineStyle></Style>");
                sb.Append("<LineString><altitudeMode>relativeToGround</altitudeMode><coordinates>")
                  .Append(Inv(lla.Lon)).Append(',').Append(Inv(lla.Lat)).Append(',').Append(Inv(ga.AverageAltitudeM)).Append(' ')
                  .Append(Inv(llb.Lon)).Append(',').Append(Inv(llb.Lat)).Append(',').Append(Inv(gb.AverageAltitudeM))
                  .AppendLine("</coordinates></LineString>");
                sb.AppendLine("</Placemark>");
            }

            sb.AppendLine("</Document></kml>");
            return sb.ToString();
        }

        static string Inv(double d) => d.ToString(CultureInfo.InvariantCulture);

        static string Xml(string s) => s.Replace("&", "&amp;").Replace("<", "&lt;").Replace(">", "&gt;").Replace("\"", "&quot;");

        // KML color order is aabbggrr, the opposite byte order from .NET's Color.
        static string KmlColor(Color c) => $"{c.A:x2}{c.B:x2}{c.G:x2}{c.R:x2}";
    }
}
