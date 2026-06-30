package com.hy.syma.usb;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f6218d;

    public c(int i7) {
        this.f6215a = i7;
        this.f6216b = 0;
    }

    public int a() {
        return this.f6217c;
    }

    public int b() {
        return this.f6215a;
    }

    public void c(byte[] bArr) {
        this.f6217c = bArr.length;
        this.f6218d = bArr;
    }

    public c(byte[] bArr) {
        if (bArr.length != 5) {
            return;
        }
        this.f6215a = bArr[0] & 255;
        this.f6216b = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
        this.f6217c = (bArr[3] & 255) | ((bArr[4] & 255) << 8);
    }
}
