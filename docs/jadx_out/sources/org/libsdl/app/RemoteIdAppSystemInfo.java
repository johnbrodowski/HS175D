package org.libsdl.app;

import m4.d;
import t4.e;

/* JADX INFO: loaded from: classes.dex */
public class RemoteIdAppSystemInfo {
    private int AppCMD;
    private float OperatorAltitudeGeo;
    private double OperatorLatitude;
    private double OperatorLongitude;
    private int Timestamp;
    private int length = 20;
    private byte[] data = new byte[24];

    public static void main(String[] strArr) {
        RemoteIdAppSystemInfo remoteIdAppSystemInfo = new RemoteIdAppSystemInfo();
        remoteIdAppSystemInfo.setOperatorLatitude(22.5789d);
        remoteIdAppSystemInfo.setOperatorLongitude(113.9241d);
        remoteIdAppSystemInfo.setOperatorAltitudeGeo(21.5f);
        remoteIdAppSystemInfo.setTimestamp((int) (System.currentTimeMillis() / 1000));
        System.out.println(d.e(remoteIdAppSystemInfo.onToByte()));
    }

    public int getAppCMD() {
        return this.AppCMD;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getLength() {
        return this.length;
    }

    public float getOperatorAltitudeGeo() {
        return this.OperatorAltitudeGeo;
    }

    public double getOperatorLatitude() {
        return this.OperatorLatitude;
    }

    public double getOperatorLongitude() {
        return this.OperatorLongitude;
    }

    public int getTimestamp() {
        return this.Timestamp;
    }

    public byte[] onToByte() {
        byte[] bArr = new byte[32];
        bArr[0] = 82;
        bArr[1] = 0;
        bArr[2] = 29;
        byte[] bArrA = e.a(getOperatorLatitude());
        byte[] bArrA2 = e.a(getOperatorLongitude());
        byte[] bArrB = e.b(getOperatorAltitudeGeo());
        byte[] bArrC = e.c((int) (System.currentTimeMillis() / 1000));
        byte[] bArrC2 = e.c(getAppCMD());
        System.arraycopy(bArrA, 0, bArr, 3, 8);
        System.arraycopy(bArrA2, 0, bArr, 11, 8);
        System.arraycopy(bArrB, 0, bArr, 19, 4);
        System.arraycopy(bArrC, 0, bArr, 23, 4);
        System.arraycopy(bArrC2, 0, bArr, 27, 4);
        return bArr;
    }

    public void setAppCMD(int i7) {
        this.AppCMD = i7;
    }

    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setLength(int i7) {
        this.length = i7;
    }

    public void setOperatorAltitudeGeo(float f7) {
        this.OperatorAltitudeGeo = f7;
    }

    public void setOperatorLatitude(double d8) {
        this.OperatorLatitude = d8;
    }

    public void setOperatorLongitude(double d8) {
        this.OperatorLongitude = d8;
    }

    public void setTimestamp(int i7) {
        this.Timestamp = i7;
    }

    public String toString() {
        return "RemoteIdAppSystemInfo{OperatorLatitude=" + this.OperatorLatitude + ", OperatorLongitude=" + this.OperatorLongitude + ", OperatorAltitudeGeo=" + this.OperatorAltitudeGeo + ", Timestamp=" + this.Timestamp + ", AppCMD=" + this.AppCMD + '}';
    }
}
