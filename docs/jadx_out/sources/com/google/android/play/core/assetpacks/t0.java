package com.google.android.play.core.assetpacks;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class t0 extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n2 f3238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f3239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f3240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3242e;

    t0(InputStream inputStream) {
        super(inputStream);
        this.f3238a = new n2();
        this.f3239b = new byte[4096];
        this.f3241d = false;
        this.f3242e = false;
    }

    private final int e(byte[] bArr, int i7, int i8) {
        return Math.max(0, super.read(bArr, i7, i8));
    }

    private final boolean f(int i7) {
        int iE = e(this.f3239b, 0, i7);
        if (iE != i7) {
            int i8 = i7 - iE;
            if (e(this.f3239b, iE, i8) != i8) {
                this.f3238a.b(this.f3239b, 0, iE);
                return false;
            }
        }
        this.f3238a.b(this.f3239b, 0, i7);
        return true;
    }

    final long a() {
        return this.f3240c;
    }

    final o3 b() {
        byte[] bArr;
        if (this.f3240c > 0) {
            do {
                bArr = this.f3239b;
            } while (read(bArr, 0, bArr.length) != -1);
        }
        if (this.f3241d || this.f3242e) {
            return new p0(null, -1L, -1, false, false, null);
        }
        if (!f(30)) {
            this.f3241d = true;
            return this.f3238a.c();
        }
        o3 o3VarC = this.f3238a.c();
        if (o3VarC.d()) {
            this.f3242e = true;
            return o3VarC;
        }
        if (o3VarC.b() == 4294967295L) {
            throw new i1("Files bigger than 4GiB are not supported.");
        }
        int iA = this.f3238a.a() - 30;
        int length = this.f3239b.length;
        long j7 = iA;
        if (j7 > length) {
            do {
                length += length;
            } while (length < j7);
            this.f3239b = Arrays.copyOf(this.f3239b, length);
        }
        if (!f(iA)) {
            this.f3241d = true;
            return this.f3238a.c();
        }
        o3 o3VarC2 = this.f3238a.c();
        this.f3240c = o3VarC2.b();
        return o3VarC2;
    }

    final boolean c() {
        return this.f3242e;
    }

    final boolean d() {
        return this.f3241d;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) {
        long j7 = this.f3240c;
        if (j7 <= 0 || this.f3241d) {
            return -1;
        }
        int iE = e(bArr, i7, (int) Math.min(j7, i8));
        this.f3240c -= (long) iE;
        if (iE != 0) {
            return iE;
        }
        this.f3241d = true;
        return 0;
    }
}
