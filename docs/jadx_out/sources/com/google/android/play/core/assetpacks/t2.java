package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f3245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b2 f3246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m1 f3247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w2 f3248d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y2.o f3249e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y2.o f3250f;

    t2(h0 h0Var, y2.o oVar, b2 b2Var, y2.o oVar2, m1 m1Var, w2 w2Var) {
        this.f3245a = h0Var;
        this.f3249e = oVar;
        this.f3246b = b2Var;
        this.f3250f = oVar2;
        this.f3247c = m1Var;
        this.f3248d = w2Var;
    }

    public final void a(final r2 r2Var) {
        h0 h0Var = this.f3245a;
        String str = r2Var.f3004b;
        int i7 = r2Var.f3206c;
        long j7 = r2Var.f3207d;
        File fileV = h0Var.v(str, i7, j7);
        File fileX = h0Var.x(str, i7, j7);
        if (!fileV.exists() || !fileX.exists()) {
            throw new i1(String.format("Cannot find pack files to move for pack %s.", r2Var.f3004b), r2Var.f3003a);
        }
        File fileT = this.f3245a.t(r2Var.f3004b, r2Var.f3206c, r2Var.f3207d);
        fileT.mkdirs();
        if (!fileV.renameTo(fileT)) {
            throw new i1("Cannot move merged pack files to final location.", r2Var.f3003a);
        }
        new File(this.f3245a.t(r2Var.f3004b, r2Var.f3206c, r2Var.f3207d), "merge.tmp").delete();
        File fileU = this.f3245a.u(r2Var.f3004b, r2Var.f3206c, r2Var.f3207d);
        fileU.mkdirs();
        if (!fileX.renameTo(fileU)) {
            throw new i1("Cannot move metadata files to final location.", r2Var.f3003a);
        }
        try {
            this.f3248d.b(r2Var.f3004b, r2Var.f3206c, r2Var.f3207d, r2Var.f3208e);
            ((Executor) this.f3250f.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.s2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f3223a.b(r2Var);
                }
            });
            this.f3246b.i(r2Var.f3004b, r2Var.f3206c, r2Var.f3207d);
            this.f3247c.c(r2Var.f3004b);
            ((e4) this.f3249e.a()).f(r2Var.f3003a, r2Var.f3004b);
        } catch (IOException e8) {
            throw new i1(String.format("Could not write asset pack version tag for pack %s: %s", r2Var.f3004b, e8.getMessage()), r2Var.f3003a);
        }
    }

    final /* synthetic */ void b(r2 r2Var) {
        this.f3245a.b(r2Var.f3004b, r2Var.f3206c, r2Var.f3207d);
    }
}
