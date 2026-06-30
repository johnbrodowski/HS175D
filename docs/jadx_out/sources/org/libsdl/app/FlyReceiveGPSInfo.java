package org.libsdl.app;

/* JADX INFO: loaded from: classes.dex */
public class FlyReceiveGPSInfo {
    int AirplaneHomeLat;
    int AirplaneHomeLon;
    int AirplaneLat;
    int AirplaneLon;
    int Altitude = 1000;
    int Distance;
    int Speed;
    int Velocity;

    public int getAirplaneHomeLat() {
        return this.AirplaneHomeLat;
    }

    public int getAirplaneHomeLon() {
        return this.AirplaneHomeLon;
    }

    public int getAirplaneLat() {
        return this.AirplaneLat;
    }

    public int getAirplaneLon() {
        return this.AirplaneLon;
    }

    public int getAltitude() {
        return this.Altitude;
    }

    public int getDistance() {
        return this.Distance;
    }

    public int getSpeed() {
        return this.Speed;
    }

    public int getVelocity() {
        return this.Velocity;
    }

    public void setAirplaneHomeLat(int i7) {
        this.AirplaneHomeLat = i7;
    }

    public void setAirplaneHomeLon(int i7) {
        this.AirplaneHomeLon = i7;
    }

    public void setAirplaneLat(int i7) {
        this.AirplaneLat = i7;
    }

    public void setAirplaneLon(int i7) {
        this.AirplaneLon = i7;
    }

    public void setAltitude(int i7) {
        this.Altitude = i7;
    }

    public void setDistance(int i7) {
        this.Distance = i7;
    }

    public void setSpeed(int i7) {
        this.Speed = i7;
    }

    public void setVelocity(int i7) {
        this.Velocity = i7;
    }

    public String toString() {
        return "FlyReceiveGPSInfo{AirplaneLon=" + this.AirplaneLon + "AirplaneLat=" + this.AirplaneLat + "Altitude=" + this.Altitude + "Distance=" + this.Distance + "Speed=" + this.Speed + "Velocity=" + this.Velocity + '}';
    }
}
