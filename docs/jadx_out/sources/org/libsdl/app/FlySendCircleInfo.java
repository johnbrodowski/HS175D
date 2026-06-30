package org.libsdl.app;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class FlySendCircleInfo {
    int CircleAltitude;
    int CircleGpsLat;
    int CircleGpsLon;
    int CircleNumber;
    int CircleRadius;
    int CircleSpeed;
    private int length = 16;
    private byte[] data = new byte[16];

    public int getCircleAltitude() {
        return this.CircleAltitude;
    }

    public int getCircleGpsLat() {
        return this.CircleGpsLat;
    }

    public int getCircleGpsLon() {
        return this.CircleGpsLon;
    }

    public int getCircleNumber() {
        return this.CircleNumber;
    }

    public int getCircleRadius() {
        return this.CircleRadius;
    }

    public int getCircleSpeed() {
        return this.CircleSpeed;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getLength() {
        return this.length;
    }

    public void setCircleAltitude(int i7) {
        this.CircleAltitude = i7;
    }

    public void setCircleGpsLat(int i7) {
        this.CircleGpsLat = i7;
    }

    public void setCircleGpsLon(int i7) {
        this.CircleGpsLon = i7;
    }

    public void setCircleNumber(int i7) {
        this.CircleNumber = i7;
    }

    public void setCircleRadius(int i7) {
        this.CircleRadius = i7;
    }

    public void setCircleSpeed(int i7) {
        this.CircleSpeed = i7;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setLength(int i7) {
        this.length = i7;
    }

    public String toString() {
        return "FlySendCircleInfo{CircleGpsLon=" + this.CircleGpsLon + ", CircleGpsLat=" + this.CircleGpsLat + ", CircleSpeed=" + this.CircleSpeed + ", CircleAltitude=" + this.CircleAltitude + ", CircleRadius=" + this.CircleRadius + ", CircleNumber=" + this.CircleNumber + ", data=" + Arrays.toString(this.data) + '}';
    }
}
