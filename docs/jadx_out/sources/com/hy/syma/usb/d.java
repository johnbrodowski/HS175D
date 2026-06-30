package com.hy.syma.usb;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f6219d = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f6222c;

    public d() {
    }

    public int a() {
        return this.f6221b;
    }

    public int b() {
        return this.f6220a;
    }

    public byte[] c() {
        byte[] bArr;
        int i7 = f6219d;
        int i8 = this.f6221b;
        byte[] bArr2 = new byte[i7 + i8];
        int i9 = this.f6220a;
        bArr2[0] = (byte) i9;
        bArr2[1] = (byte) (i9 >> 8);
        bArr2[2] = (byte) i8;
        bArr2[3] = (byte) (i8 >> 8);
        if (i8 > 0 && (bArr = this.f6222c) != null) {
            System.arraycopy(bArr, 0, bArr2, 4, bArr.length);
        }
        return bArr2;
    }

    public void d(byte[] bArr) {
        this.f6221b = bArr.length;
        this.f6222c = bArr;
    }

    public void e(int i7) {
        this.f6220a = i7;
    }

    public String toString() {
        return "USBAoaFileHead{port=" + this.f6220a + ", payloadlen=" + this.f6221b + '}';
    }

    public d(byte[] bArr) {
        if (bArr.length != f6219d) {
            return;
        }
        this.f6220a = ((bArr[1] & 255) << 8) | (bArr[0] & 255);
        this.f6221b = (bArr[2] & 255) | ((bArr[3] & 255) << 8);
    }
}
