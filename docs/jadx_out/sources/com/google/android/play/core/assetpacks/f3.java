package com.google.android.play.core.assetpacks;

import java.io.File;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class f3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f3026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b2 f3027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m1 f3028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y2.o f3029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final y2.o f3030e;

    f3(h0 h0Var, y2.o oVar, b2 b2Var, y2.o oVar2, m1 m1Var) {
        this.f3026a = h0Var;
        this.f3029d = oVar;
        this.f3027b = b2Var;
        this.f3030e = oVar2;
        this.f3028c = m1Var;
    }

    public final void a(final d3 d3Var) {
        File fileT = this.f3026a.t(d3Var.f3004b, d3Var.f3005c, d3Var.f3007e);
        if (!fileT.exists()) {
            throw new i1(String.format("Cannot find pack files to promote for pack %s at %s", d3Var.f3004b, fileT.getAbsolutePath()), d3Var.f3003a);
        }
        File fileT2 = this.f3026a.t(d3Var.f3004b, d3Var.f3006d, d3Var.f3007e);
        fileT2.mkdirs();
        if (!fileT.renameTo(fileT2)) {
            throw new i1(String.format("Cannot promote pack %s from %s to %s", d3Var.f3004b, fileT.getAbsolutePath(), fileT2.getAbsolutePath()), d3Var.f3003a);
        }
        ((Executor) this.f3030e.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.e3
            @Override // java.lang.Runnable
            public final void run() {
                this.f3017a.b(d3Var);
            }
        });
        this.f3027b.i(d3Var.f3004b, d3Var.f3006d, d3Var.f3007e);
        this.f3028c.c(d3Var.f3004b);
        ((e4) this.f3029d.a()).f(d3Var.f3003a, d3Var.f3004b);
    }

    final /* synthetic */ void b(d3 d3Var) {
        this.f3026a.b(d3Var.f3004b, d3Var.f3006d, d3Var.f3007e);
    }
}
