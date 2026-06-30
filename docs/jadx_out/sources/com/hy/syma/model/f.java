package com.hy.syma.model;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ByteBuffer f6009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ByteBuffer f6010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ByteBuffer f6011i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ByteBuffer f6012j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ByteBuffer f6013k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ByteBuffer f6014l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f6015m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f6016n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6017o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6018p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6019q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6020r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f6003a = new int[1];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f6004b = new int[1];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f6005c = new int[1];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f6006d = new int[1];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f6007e = new int[1];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f6008f = new int[1];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f6021s = false;

    public void a(int i7, int i8) {
        this.f6019q = i7;
        this.f6020r = i8;
        this.f6003a[0] = -1;
        this.f6004b[0] = -1;
        this.f6005c[0] = -1;
        this.f6006d[0] = -1;
        this.f6007e[0] = -1;
        this.f6008f[0] = -1;
        this.f6016n = false;
        this.f6015m = false;
        this.f6018p = false;
        this.f6017o = false;
        int i9 = i7 * i8;
        this.f6009g = ByteBuffer.allocate(i9);
        int i10 = i9 / 4;
        this.f6010h = ByteBuffer.allocate(i10);
        this.f6011i = ByteBuffer.allocate(i10);
        this.f6012j = ByteBuffer.allocate(i9);
        this.f6013k = ByteBuffer.allocate(i10);
        this.f6014l = ByteBuffer.allocate(i10);
    }

    public ByteBuffer b() {
        return this.f6010h;
    }

    public int[] c() {
        return this.f6004b;
    }

    public ByteBuffer d() {
        return this.f6011i;
    }

    public int[] e() {
        return this.f6005c;
    }

    public ByteBuffer f() {
        return this.f6009g;
    }

    public int[] g() {
        return this.f6003a;
    }

    public boolean h() {
        return this.f6021s;
    }

    public boolean i() {
        return this.f6017o;
    }

    public boolean j() {
        return this.f6015m;
    }

    public void k(byte[] bArr) {
        this.f6009g.clear();
        this.f6009g.put(bArr, 0, this.f6019q * this.f6020r);
        this.f6009g.position(0);
        this.f6010h.clear();
        ByteBuffer byteBuffer = this.f6010h;
        int i7 = this.f6019q;
        int i8 = this.f6020r;
        byteBuffer.put(bArr, i7 * i8, (i7 * i8) / 4);
        this.f6010h.position(0);
        this.f6011i.clear();
        ByteBuffer byteBuffer2 = this.f6011i;
        int i9 = this.f6019q;
        int i10 = this.f6020r;
        byteBuffer2.put(bArr, ((i9 * i10) * 5) / 4, (i9 * i10) / 4);
        this.f6011i.position(0);
        this.f6021s = true;
    }

    public void l() {
        this.f6021s = false;
        this.f6009g.clear();
        this.f6010h.clear();
        this.f6011i.clear();
        this.f6012j.clear();
        this.f6013k.clear();
        this.f6014l.clear();
    }

    public void m(boolean z7) {
        this.f6017o = z7;
    }

    public void n(boolean z7) {
        this.f6015m = z7;
    }
}
