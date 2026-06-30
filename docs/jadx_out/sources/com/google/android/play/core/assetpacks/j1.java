package com.google.android.play.core.assetpacks;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
final class j1 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final y2.i0 f3083k = new y2.i0("ExtractorLooper");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b2 f3084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d1 f3085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m3 f3086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p2 f3087d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t2 f3088e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b3 f3089f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f3 f3090g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e2 f3091h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f3092i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final y2.o f3093j;

    j1(b2 b2Var, y2.o oVar, d1 d1Var, m3 m3Var, p2 p2Var, t2 t2Var, b3 b3Var, f3 f3Var, e2 e2Var) {
        this.f3084a = b2Var;
        this.f3093j = oVar;
        this.f3085b = d1Var;
        this.f3086c = m3Var;
        this.f3087d = p2Var;
        this.f3088e = t2Var;
        this.f3089f = b3Var;
        this.f3090g = f3Var;
        this.f3091h = e2Var;
    }

    private final void b(int i7, Exception exc) {
        try {
            this.f3084a.k(i7, 5);
            this.f3084a.l(i7);
        } catch (i1 unused) {
            f3083k.b("Error during error handling: %s", exc.getMessage());
        }
    }

    final void a() {
        d2 d2VarA;
        y2.i0 i0Var = f3083k;
        i0Var.a("Run extractor loop", new Object[0]);
        if (!this.f3092i.compareAndSet(false, true)) {
            i0Var.e("runLoop already looping; return", new Object[0]);
            return;
        }
        while (true) {
            try {
                d2VarA = this.f3091h.a();
            } catch (i1 e8) {
                f3083k.b("Error while getting next extraction task: %s", e8.getMessage());
                if (e8.f3067a >= 0) {
                    ((e4) this.f3093j.a()).d(e8.f3067a);
                    b(e8.f3067a, e8);
                }
                d2VarA = null;
            }
            if (d2VarA == null) {
                this.f3092i.set(false);
                return;
            }
            try {
                if (d2VarA instanceof c1) {
                    this.f3085b.a((c1) d2VarA);
                } else if (d2VarA instanceof l3) {
                    this.f3086c.a((l3) d2VarA);
                } else if (d2VarA instanceof o2) {
                    this.f3087d.a((o2) d2VarA);
                } else if (d2VarA instanceof r2) {
                    this.f3088e.a((r2) d2VarA);
                } else if (d2VarA instanceof a3) {
                    this.f3089f.a((a3) d2VarA);
                } else if (d2VarA instanceof d3) {
                    this.f3090g.a((d3) d2VarA);
                } else {
                    f3083k.b("Unknown task type: %s", d2VarA.getClass().getName());
                }
            } catch (Exception e9) {
                f3083k.b("Error during extraction task: %s", e9.getMessage());
                ((e4) this.f3093j.a()).d(d2VarA.f3003a);
                b(d2VarA.f3003a, e9);
            }
        }
    }
}
