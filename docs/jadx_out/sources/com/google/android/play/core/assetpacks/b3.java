package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes.dex */
final class b3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final y2.i0 f2966c = new y2.i0("PatchSliceTaskHandler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f2967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y2.o f2968b;

    b3(h0 h0Var, y2.o oVar) {
        this.f2967a = h0Var;
        this.f2968b = oVar;
    }

    public final void a(a3 a3Var) {
        h0 h0Var = this.f2967a;
        String str = a3Var.f3004b;
        int i7 = a3Var.f2939c;
        long j7 = a3Var.f2940d;
        File fileT = h0Var.t(str, i7, j7);
        File file = new File(h0Var.u(str, i7, j7), a3Var.f2944h);
        try {
            InputStream gZIPInputStream = a3Var.f2946j;
            if (a3Var.f2943g == 2) {
                gZIPInputStream = new GZIPInputStream(gZIPInputStream, 8192);
            }
            try {
                k0 k0Var = new k0(fileT, file);
                File fileB = this.f2967a.B(a3Var.f3004b, a3Var.f2941e, a3Var.f2942f, a3Var.f2944h);
                if (!fileB.exists()) {
                    fileB.mkdirs();
                }
                i3 i3Var = new i3(this.f2967a, a3Var.f3004b, a3Var.f2941e, a3Var.f2942f, a3Var.f2944h);
                y2.k.a(k0Var, gZIPInputStream, new l1(fileB, i3Var), a3Var.f2945i);
                i3Var.i(0);
                gZIPInputStream.close();
                f2966c.d("Patching and extraction finished for slice %s of pack %s.", a3Var.f2944h, a3Var.f3004b);
                ((e4) this.f2968b.a()).c(a3Var.f3003a, a3Var.f3004b, a3Var.f2944h, 0);
                try {
                    a3Var.f2946j.close();
                } catch (IOException unused) {
                    f2966c.e("Could not close file for slice %s of pack %s.", a3Var.f2944h, a3Var.f3004b);
                }
            } finally {
            }
        } catch (IOException e8) {
            f2966c.b("IOException during patching %s.", e8.getMessage());
            throw new i1(String.format("Error patching slice %s of pack %s.", a3Var.f2944h, a3Var.f3004b), e8, a3Var.f3003a);
        }
    }
}
