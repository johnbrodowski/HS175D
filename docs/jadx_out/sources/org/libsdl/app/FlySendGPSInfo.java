package org.libsdl.app;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class FlySendGPSInfo {
    int FollowGpsLat;
    int FollowGpsLon;
    private int length = 12;
    private byte[] data = new byte[12];

    public byte[] getData() {
        return this.data;
    }

    public int getFollowGpsLat() {
        return this.FollowGpsLat;
    }

    public int getFollowGpsLon() {
        return this.FollowGpsLon;
    }

    public int getLength() {
        return this.length;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setFollowGpsLat(int i7) {
        this.FollowGpsLat = i7;
    }

    public void setFollowGpsLon(int i7) {
        this.FollowGpsLon = i7;
    }

    public void setLength(int i7) {
        this.length = i7;
    }

    public String toString() {
        return "FlyGPSSendInfo{FollowGpsLon=" + this.FollowGpsLon + ", FollowGpsLat=" + this.FollowGpsLat + ", data=" + Arrays.toString(this.data) + '}';
    }
}
