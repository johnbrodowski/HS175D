package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
final class l1 extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n2 f3135a = new n2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f3136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i3 f3137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f3138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f3139e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private FileOutputStream f3140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private o3 f3141g;

    l1(File file, i3 i3Var) {
        this.f3136b = file;
        this.f3137c = i3Var;
    }

    @Override // java.io.OutputStream
    public final void write(int i7) throws IOException {
        write(new byte[]{(byte) i7}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i7, int i8) throws IOException {
        int iMin;
        while (i8 > 0) {
            if (this.f3138d == 0 && this.f3139e == 0) {
                int iB = this.f3135a.b(bArr, i7, i8);
                if (iB == -1) {
                    return;
                }
                i7 += iB;
                i8 -= iB;
                o3 o3VarC = this.f3135a.c();
                this.f3141g = o3VarC;
                if (o3VarC.d()) {
                    this.f3138d = 0L;
                    this.f3137c.l(this.f3141g.f(), 0, this.f3141g.f().length);
                    this.f3139e = this.f3141g.f().length;
                } else if (this.f3141g.h() && !this.f3141g.g()) {
                    this.f3137c.j(this.f3141g.f());
                    File file = new File(this.f3136b, this.f3141g.c());
                    file.getParentFile().mkdirs();
                    this.f3138d = this.f3141g.b();
                    this.f3140f = new FileOutputStream(file);
                } else {
                    byte[] bArrF = this.f3141g.f();
                    this.f3137c.l(bArrF, 0, bArrF.length);
                    this.f3138d = this.f3141g.b();
                }
            }
            if (!this.f3141g.g()) {
                long j7 = i8;
                if (this.f3141g.d()) {
                    this.f3137c.e(this.f3139e, bArr, i7, i8);
                    this.f3139e += j7;
                    iMin = i8;
                } else if (this.f3141g.h()) {
                    iMin = (int) Math.min(j7, this.f3138d);
                    this.f3140f.write(bArr, i7, iMin);
                    long j8 = this.f3138d - ((long) iMin);
                    this.f3138d = j8;
                    if (j8 == 0) {
                        this.f3140f.close();
                    }
                } else {
                    iMin = (int) Math.min(j7, this.f3138d);
                    this.f3137c.e((((long) this.f3141g.f().length) + this.f3141g.b()) - this.f3138d, bArr, i7, iMin);
                    this.f3138d -= (long) iMin;
                }
                i7 += iMin;
                i8 -= iMin;
            }
        }
    }
}
