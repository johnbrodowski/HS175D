package com.google.android.play.core.assetpacks;

import android.os.Handler;
import android.os.Looper;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class r3 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final y2.i0 f3209k = new y2.i0("AssetPackManager");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f3210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0 f3211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y2.c f3212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b2 f3213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m1 f3214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final u0 f3215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w2 f3216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Handler f3217h = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final y2.o f3218i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final y2.o f3219j;

    r3(h0 h0Var, y2.o oVar, b0 b0Var, y2.c cVar, b2 b2Var, m1 m1Var, u0 u0Var, y2.o oVar2, w2 w2Var) {
        this.f3210a = h0Var;
        this.f3218i = oVar;
        this.f3211b = b0Var;
        this.f3212c = cVar;
        this.f3213d = b2Var;
        this.f3214e = m1Var;
        this.f3215f = u0Var;
        this.f3219j = oVar2;
        this.f3216g = w2Var;
    }

    private final void e() {
        ((Executor) this.f3219j.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.v2
            @Override // java.lang.Runnable
            public final void run() {
                this.f3270a.c();
            }
        });
    }

    final /* synthetic */ void c() {
        i2.g gVarB = ((e4) this.f3218i.a()).b(this.f3210a.F());
        Executor executor = (Executor) this.f3219j.a();
        final h0 h0Var = this.f3210a;
        Objects.requireNonNull(h0Var);
        gVarB.d(executor, new i2.e() { // from class: com.google.android.play.core.assetpacks.p3
            @Override // i2.e
            public final void a(Object obj) {
                h0Var.c((List) obj);
            }
        }).c((Executor) this.f3219j.a(), new i2.d() { // from class: com.google.android.play.core.assetpacks.q3
            @Override // i2.d
            public final void c(Exception exc) {
                r3.f3209k.e(String.format("Could not sync active asset packs. %s", exc), new Object[0]);
            }
        });
    }

    final void d(boolean z7) {
        b0 b0Var = this.f3211b;
        boolean zE = b0Var.e();
        b0Var.c(z7);
        if (!z7 || zE) {
            return;
        }
        e();
    }
}
