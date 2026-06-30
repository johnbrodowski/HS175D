package org.libsdl.app;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class FlySendWayPointInfo {
    int PointAltitude;
    int PointGpsLat;
    int PointGpsLon;
    int PointNum;
    int PointSpeed;
    int PointTime;
    private int length = 16;
    private byte[] data = new byte[16];

    public byte[] getData() {
        return this.data;
    }

    public int getLength() {
        return this.length;
    }

    public int getPointAltitude() {
        return this.PointAltitude;
    }

    public int getPointGpsLat() {
        return this.PointGpsLat;
    }

    public int getPointGpsLon() {
        return this.PointGpsLon;
    }

    public int getPointNum() {
        return this.PointNum;
    }

    public int getPointSpeed() {
        return this.PointSpeed;
    }

    public int getPointTime() {
        return this.PointTime;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setLength(int i7) {
        this.length = i7;
    }

    public void setPointAltitude(int i7) {
        this.PointAltitude = i7;
    }

    public void setPointGpsLat(int i7) {
        this.PointGpsLat = i7;
    }

    public void setPointGpsLon(int i7) {
        this.PointGpsLon = i7;
    }

    public void setPointNum(int i7) {
        this.PointNum = i7;
    }

    public void setPointSpeed(int i7) {
        this.PointSpeed = i7;
    }

    public void setPointTime(int i7) {
        this.PointTime = i7;
    }

    public String toString() {
        return "FlySendWayPointInfo{PointGpsLon=" + this.PointGpsLon + ", PointGpsLat=" + this.PointGpsLat + ", PointNum=" + this.PointNum + ", PointAltitude=" + this.PointAltitude + ", PointSpeed=" + this.PointSpeed + ", PointTime=" + this.PointTime + ", data=" + Arrays.toString(this.data) + '}';
    }
}
