using System.Text.Json;

namespace HS175D
{
    /// <summary>
    /// Tiny persisted app preferences (currently just the last-used Drone IP), stored as
    /// JSON next to the exe. Mirrors the best-effort load/save convention in <see cref="Theme"/>
    /// (<c>theme.json</c>) so the two behave the same. Never throws — settings are a convenience.
    /// </summary>
    internal static class AppSettings
    {
        private static string SettingsPath => Path.Combine(AppContext.BaseDirectory, "app-settings.json");

        /// <summary>Last Drone IP the user entered (null until loaded/set).</summary>
        public static string? DroneIp { get; set; }

        /// <summary>A saved AirSim spot (NED metres + heading) to jump back to across sessions. All null
        /// until the user saves one. See AirSimPanel's Save/Go-to-Location buttons.</summary>
        public static double? SavedX { get; set; }
        public static double? SavedY { get; set; }
        public static double? SavedZ { get; set; }
        public static double? SavedYawDeg { get; set; }
        public static bool HasSavedLocation => SavedX.HasValue && SavedY.HasValue && SavedZ.HasValue;

        public static void Load()
        {
            try
            {
                if (!File.Exists(SettingsPath)) return;
                var s = JsonSerializer.Deserialize<Data>(File.ReadAllText(SettingsPath));
                if (s is null) return;
                DroneIp = s.DroneIp;
                SavedX = s.SavedX; SavedY = s.SavedY; SavedZ = s.SavedZ; SavedYawDeg = s.SavedYawDeg;
            }
            catch { /* best-effort */ }
        }

        public static void Save()
        {
            try
            {
                File.WriteAllText(SettingsPath,
                    JsonSerializer.Serialize(new Data
                    {
                        DroneIp = DroneIp,
                        SavedX = SavedX, SavedY = SavedY, SavedZ = SavedZ, SavedYawDeg = SavedYawDeg
                    }, new JsonSerializerOptions { WriteIndented = true }));
            }
            catch { /* best-effort */ }
        }

        private sealed class Data
        {
            public string? DroneIp { get; set; }
            public double? SavedX { get; set; }
            public double? SavedY { get; set; }
            public double? SavedZ { get; set; }
            public double? SavedYawDeg { get; set; }
        }
    }
}
