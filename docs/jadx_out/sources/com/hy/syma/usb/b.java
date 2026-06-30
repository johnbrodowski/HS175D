package com.hy.syma.usb;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6211f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6212g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f6214i;

    public b() {
    }

    public int a() {
        return this.f6209d;
    }

    public byte[] b() {
        return this.f6214i;
    }

    public int c() {
        return this.f6213h;
    }

    public byte[] d() {
        byte[] bArr;
        byte[] bArr2 = new byte[this.f6213h + 25];
        byte[] bytes = this.f6206a.getBytes();
        System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
        int i7 = this.f6207b;
        bArr2[15] = (byte) (i7 & 255);
        bArr2[16] = (byte) (i7 >> 8);
        bArr2[17] = (byte) this.f6208c;
        bArr2[18] = (byte) this.f6209d;
        bArr2[19] = (byte) this.f6210e;
        bArr2[20] = (byte) this.f6211f;
        int i8 = this.f6212g;
        bArr2[21] = (byte) (i8 & 255);
        bArr2[22] = (byte) (i8 >> 8);
        int i9 = this.f6213h;
        bArr2[23] = (byte) (i9 & 255);
        bArr2[24] = (byte) (i9 >> 8);
        if (i9 > 0 && (bArr = this.f6214i) != null) {
            System.arraycopy(bArr, 0, bArr2, 25, bArr.length);
        }
        return bArr2;
    }

    public void e(int i7) {
        this.f6209d = i7;
    }

    public void f(int i7) {
        this.f6212g = i7;
    }

    public void g(int i7) {
        this.f6210e = i7;
    }

    public void h(String str) {
        this.f6206a = str;
    }

    public void i(int i7) {
        this.f6208c = i7;
    }

    public void j(int i7) {
        this.f6211f = i7;
    }

    public void k(byte[] bArr) {
        this.f6213h = bArr.length;
        this.f6214i = bArr;
    }

    public void l(int i7) {
        this.f6213h = i7;
    }

    public void m(int i7) {
        this.f6207b = i7;
    }

    public String toString() {
        return "USBAoaControl{ipaddr='" + this.f6206a + "', port=" + this.f6207b + ", iptype=" + this.f6208c + ", commandid=" + this.f6209d + ", currentpacket=" + this.f6210e + ", lastpacket=" + this.f6211f + ", crc16=" + this.f6212g + ", payloadlen=" + this.f6213h + ", length=25, payload=" + t4.c.b(this.f6214i) + '}';
    }

    public b(byte[] bArr) {
        if (bArr.length != 25) {
            return;
        }
        byte[] bArr2 = new byte[15];
        System.arraycopy(bArr, 0, bArr2, 0, 15);
        this.f6206a = new String(bArr2);
        this.f6207b = (bArr[15] & 255) | ((bArr[16] & 255) << 8);
        this.f6208c = bArr[17] & 255;
        this.f6209d = bArr[18] & 255;
        this.f6210e = bArr[19] & 255;
        this.f6211f = bArr[20] & 255;
        this.f6212g = ((bArr[22] & 255) << 8) | (bArr[21] & 255);
        this.f6213h = (bArr[23] & 255) | ((bArr[24] & 255) << 8);
    }
}
