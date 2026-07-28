using System.Globalization;
using System.IO.Compression;
using System.Text;

namespace HS175D
{
    /// <summary>
    /// Exports the semantic point cloud (<see cref="PointCloudModel"/>). PLY is the primary format -
    /// the universal point-cloud interchange that MeshLab / CloudCompare open directly, carrying
    /// per-point RGB (coloured by class) so the semantics survive the trip. KML/KMZ is the secondary,
    /// geo-referenced format for Google Earth, using the cloud's live GPS anchor the same flat-earth
    /// way <see cref="KmlExporter"/> does for the triangulation map.
    /// </summary>
    public static class PointCloudExporter
    {
        public static void Export(string path, PointCloudModel cloud, PointCloudModel.Snapshot snap)
        {
            if (path.EndsWith(".ply", StringComparison.OrdinalIgnoreCase)) File.WriteAllText(path, BuildPly(snap), Encoding.ASCII);
            else if (path.EndsWith(".csv", StringComparison.OrdinalIgnoreCase)) File.WriteAllText(path, BuildCsv(cloud, snap), Encoding.UTF8);
            else if (path.EndsWith(".kmz", StringComparison.OrdinalIgnoreCase))
            {
                using var fs = new FileStream(path, FileMode.Create);
                using var zip = new ZipArchive(fs, ZipArchiveMode.Create);
                using var w = new StreamWriter(zip.CreateEntry("doc.kml").Open(), Encoding.UTF8);
                w.Write(BuildKml(cloud, snap));
            }
            else File.WriteAllText(path, BuildKml(cloud, snap), Encoding.UTF8);
        }

        // One row per CloudPointView - the tabular alternative to PLY/KML for spreadsheet/CSV-consuming
        // tools. Lat/Lon blank when no GPS anchor has arrived yet (same condition PLY/KML don't hit since
        // they don't carry lat/lon per row the way this does).
        static string BuildCsv(PointCloudModel cloud, PointCloudModel.Snapshot snap)
        {
            var sb = new StringBuilder();
            sb.AppendLine("X,Y,Z,Lat,Lon,ClassId,Label,Observations,Confidence,ErrorM,FirstSeen,LastSeen");
            foreach (var p in snap.Points)
            {
                var ll = cloud.ToLatLon(p.X, p.Y);
                sb.Append(Inv(p.X)).Append(',').Append(Inv(p.Y)).Append(',').Append(Inv(p.Z)).Append(',')
                  .Append(ll is { } l ? Inv(l.Lat) : "").Append(',').Append(ll is { } l2 ? Inv(l2.Lon) : "").Append(',')
                  .Append(p.ClassId).Append(',').Append(CsvField(p.Label)).Append(',')
                  .Append(p.Observations).Append(',').Append(Inv(p.Confidence)).Append(',')
                  .Append(double.IsNaN(p.ErrorM) ? "" : Inv(p.ErrorM)).Append(',')
                  .Append(p.FirstSeen.ToString("O")).Append(',').Append(p.LastSeen.ToString("O"))
                  .Append('\n');
            }
            return sb.ToString();
        }

        static string CsvField(string s) => s.Contains(',') || s.Contains('"')
            ? "\"" + s.Replace("\"", "\"\"") + "\""
            : s;

        // ASCII PLY. Cloud frame X=north, Y=east, Z=up maps to a right-handed PLY (x=east, y=north,
        // z=up) so it opens the intuitive way up in a viewer.
        static string BuildPly(PointCloudModel.Snapshot snap)
        {
            var sb = new StringBuilder();
            sb.Append("ply\n").Append("format ascii 1.0\n");
            sb.Append("comment HS175D vision point cloud - ").Append(DateTime.Now.ToString("yyyy-MM-dd HH:mm")).Append('\n');
            sb.Append("element vertex ").Append(snap.Points.Count).Append('\n');
            sb.Append("property float x\nproperty float y\nproperty float z\n");
            sb.Append("property uchar red\nproperty uchar green\nproperty uchar blue\n");
            sb.Append("end_header\n");
            foreach (var p in snap.Points)
            {
                var c = TriangulationMapForm.ColorForLabel(p.Label);
                sb.Append(Inv(p.Y)).Append(' ').Append(Inv(p.X)).Append(' ').Append(Inv(p.Z)).Append(' ')
                  .Append(c.R).Append(' ').Append(c.G).Append(' ').Append(c.B).Append('\n');
            }
            return sb.ToString();
        }

        static string BuildKml(PointCloudModel cloud, PointCloudModel.Snapshot snap)
        {
            var sb = new StringBuilder();
            sb.AppendLine("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
            sb.AppendLine("<kml xmlns=\"http://www.opengis.net/kml/2.2\"><Document>");
            sb.Append("<name>").Append(Xml($"HS175D Point Cloud - {DateTime.Now:yyyy-MM-dd HH:mm}")).AppendLine("</name>");

            // Group points into a folder per class so Google Earth's tree lets you toggle classes.
            foreach (var cls in snap.Points.GroupBy(p => p.Label).OrderBy(g => g.Key, StringComparer.OrdinalIgnoreCase))
            {
                string col = KmlColor(TriangulationMapForm.ColorForLabel(cls.Key));
                sb.Append("<Folder><name>").Append(Xml(cls.Key)).Append(" (").Append(cls.Count()).AppendLine(")</name>");
                sb.Append("<Style id=\"s\"><IconStyle><color>").Append(col).AppendLine("</color><scale>0.5</scale></IconStyle></Style>");
                foreach (var p in cls)
                {
                    if (cloud.ToLatLon(p.X, p.Y) is not { } ll) continue;
                    sb.Append("<Placemark><styleUrl>#s</styleUrl>");
                    sb.Append("<Point><altitudeMode>relativeToGround</altitudeMode><coordinates>")
                      .Append(Inv(ll.Lon)).Append(',').Append(Inv(ll.Lat)).Append(',').Append(Inv(p.Z))
                      .Append("</coordinates></Point></Placemark>\n");
                }
                sb.AppendLine("</Folder>");
            }
            sb.AppendLine("</Document></kml>");
            return sb.ToString();
        }

        static string Inv(double d) => d.ToString("0.###", CultureInfo.InvariantCulture);
        static string Xml(string s) => s.Replace("&", "&amp;").Replace("<", "&lt;").Replace(">", "&gt;").Replace("\"", "&quot;");
        static string KmlColor(Color c) => $"{c.A:x2}{c.B:x2}{c.G:x2}{c.R:x2}";
    }
}
