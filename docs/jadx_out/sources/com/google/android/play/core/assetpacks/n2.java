package com.google.android.play.core.assetpacks;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f3167a = new byte[4096];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f3169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f3170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f3175i;

    public n2() {
        d();
    }

    private final int e(int i7, byte[] bArr, int i8, int i9) {
        int i10 = this.f3168b;
        if (i10 >= i7) {
            return 0;
        }
        int iMin = Math.min(i9, i7 - i10);
        System.arraycopy(bArr, i8, this.f3167a, this.f3168b, iMin);
        int i11 = this.f3168b + iMin;
        this.f3168b = i11;
        if (i11 < i7) {
            return -1;
        }
        return iMin;
    }

    public final int a() {
        return this.f3172f;
    }

    public final int b(byte[] bArr, int i7, int i8) {
        int iE = e(30, bArr, i7, i8);
        if (iE == -1) {
            return -1;
        }
        if (this.f3169c == -1) {
            long jB = q0.b(this.f3167a, 0);
            this.f3169c = jB;
            if (jB == 67324752) {
                this.f3174h = false;
                this.f3170d = q0.b(this.f3167a, 18);
                this.f3173g = q0.a(this.f3167a, 8);
                this.f3171e = q0.a(this.f3167a, 26);
                int iA = this.f3171e + 30 + q0.a(this.f3167a, 28);
                this.f3172f = iA;
                int length = this.f3167a.length;
                if (length < iA) {
                    do {
                        length += length;
                    } while (length < iA);
                    this.f3167a = Arrays.copyOf(this.f3167a, length);
                }
            } else {
                this.f3174h = true;
            }
        }
        int iE2 = e(this.f3172f, bArr, i7 + iE, i8 - iE);
        if (iE2 == -1) {
            return -1;
        }
        int i9 = iE + iE2;
        if (!this.f3174h && this.f3175i == null) {
            this.f3175i = new String(this.f3167a, 30, this.f3171e);
        }
        return i9;
    }

    public final o3 c() {
        int i7 = this.f3168b;
        int i8 = this.f3172f;
        if (i7 < i8) {
            return new p0(this.f3175i, this.f3170d, this.f3173g, true, this.f3174h, Arrays.copyOf(this.f3167a, i7));
        }
        p0 p0Var = new p0(this.f3175i, this.f3170d, this.f3173g, false, this.f3174h, Arrays.copyOf(this.f3167a, i8));
        d();
        return p0Var;
    }

    public final void d() {
        this.f3168b = 0;
        this.f3171e = -1;
        this.f3169c = -1L;
        this.f3174h = false;
        this.f3172f = 30;
        this.f3170d = -1L;
        this.f3173g = -1;
        this.f3175i = null;
    }
}
