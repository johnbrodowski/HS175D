package com.hy.syma.usb;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6235g;

    public f(int i7) {
        this.f6235g = 0;
        this.f6229a = "HYUSB2";
        this.f6230b = 1;
        this.f6232d = i7;
        this.f6233e = 0;
        this.f6234f = 0;
    }

    public String a() {
        return this.f6229a;
    }

    public int b() {
        return this.f6232d;
    }

    public byte[] c() {
        byte[] bytes = this.f6229a.getBytes();
        byte[] bArr = {0, 0, 0, 0, 0, 0, (byte) this.f6230b, (byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255), (byte) this.f6232d, (byte) this.f6233e, (byte) this.f6234f, 0, 0};
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        int i7 = this.f6231c;
        return bArr;
    }

    public void d(int i7) {
        this.f6231c = i7;
    }

    public String toString() {
        return "USBAoaHead{Name='" + this.f6229a + "', Ver=" + this.f6230b + ", PacketType=" + this.f6232d + ", Direction=" + this.f6233e + ", ErrorCode=" + this.f6234f + ", Reserved=" + this.f6235g + '}';
    }

    public f(byte[] bArr) {
        this.f6235g = 0;
        if (bArr.length != 16) {
            return;
        }
        byte[] bArr2 = new byte[6];
        System.arraycopy(bArr, 0, bArr2, 0, 6);
        this.f6229a = new String(bArr2);
        this.f6230b = bArr[6] & 255;
        this.f6231c = (bArr[10] << 24) | (bArr[9] << 16) | (bArr[8] << 8) | (bArr[7] & 255);
        this.f6232d = bArr[11] & 255;
        this.f6233e = bArr[12] & 255;
        this.f6234f = bArr[13] & 255;
    }
}
