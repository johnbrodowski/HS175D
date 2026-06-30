package com.hy.syma.usb;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6242a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ByteBuffer f6246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f6247f;

    public h() {
    }

    public int a() {
        return this.f6243b;
    }

    public int b() {
        return this.f6245d;
    }

    public int c() {
        return this.f6242a;
    }

    public int d() {
        return this.f6244c;
    }

    public byte[] e() {
        return this.f6247f;
    }

    public byte[] f() {
        int i7 = this.f6245d;
        byte[] bArr = new byte[i7 + 13];
        bArr[0] = (byte) this.f6242a;
        int i8 = this.f6243b;
        bArr[1] = (byte) (i8 & 255);
        bArr[2] = (byte) ((i8 >> 8) & 255);
        bArr[3] = (byte) ((i8 >> 16) & 255);
        bArr[4] = (byte) ((i8 >> 24) & 255);
        int i9 = this.f6244c;
        bArr[5] = (byte) (i9 & 255);
        bArr[6] = (byte) ((i9 >> 8) & 255);
        bArr[7] = (byte) ((i9 >> 16) & 255);
        bArr[8] = (byte) ((i9 >> 24) & 255);
        bArr[9] = (byte) (i7 & 255);
        bArr[10] = (byte) ((i7 >> 8) & 255);
        bArr[11] = (byte) ((i7 >> 16) & 255);
        bArr[12] = (byte) ((i7 >> 24) & 255);
        byte[] bArr2 = this.f6247f;
        if (bArr2 != null) {
            System.arraycopy(bArr2, 0, bArr, 13, i7);
        } else {
            System.arraycopy(this.f6246e.array(), 0, bArr, 13, this.f6245d);
        }
        return bArr;
    }

    public void g() {
        this.f6247f = null;
        ByteBuffer byteBuffer = this.f6246e;
        if (byteBuffer != null) {
            byteBuffer.clear();
            this.f6246e = null;
        }
    }

    public void h(int i7) {
        this.f6243b = i7;
    }

    public void i(int i7) {
        this.f6245d = i7;
    }

    public void j(int i7) {
        this.f6242a = i7;
    }

    public void k(int i7) {
        this.f6244c = i7;
    }

    public void l(byte[] bArr) {
        this.f6247f = bArr;
        this.f6245d = bArr.length;
    }

    public String toString() {
        return "USBAoaStream{datatype=" + this.f6242a + ", currentpacket=" + this.f6243b + ", lastpacket=" + this.f6244c + ", datalen=" + this.f6245d + '}';
    }

    public h(byte[] bArr) {
        if (bArr.length != 13) {
            return;
        }
        this.f6242a = bArr[0] & 255;
        this.f6243b = ((bArr[4] & 255) << 24) | ((bArr[3] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[1] & 255);
        this.f6244c = ((bArr[8] & 255) << 24) | ((bArr[7] & 255) << 16) | ((bArr[6] & 255) << 8) | (bArr[5] & 255);
        this.f6245d = (bArr[9] & 255) | ((bArr[12] & 255) << 24) | ((bArr[11] & 255) << 16) | ((bArr[10] & 255) << 8);
    }
}
