namespace DroneLink
{
    /// <summary>Decoded telemetry snapshot from the drone's 58xx UDP frames. Fields are individually
    /// optional (null until that frame type has arrived at least once). <see cref="Timestamp"/> is
    /// <see cref="DroneLinkClient.Uptime"/> at the moment this sample was received - stamp video
    /// frames with the same property to align the two streams on one clock.</summary>
    public readonly record struct DroneTelemetry(
        string? Model, int? Sats, bool? Fix, int? BattBars, int? BattRaw,
        double? Yaw, double? Pitch, double? Roll, double? Lat, double? Lon,
        TimeSpan Timestamp = default);
}
