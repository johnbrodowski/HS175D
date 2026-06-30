package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    a f2453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f2454b;

    public f(a aVar) {
        this.f2453a = aVar;
    }

    abstract void a(Canvas canvas, float f7);

    abstract void b(Canvas canvas, Paint paint, float f7, float f8, int i7);

    abstract void c(Canvas canvas, Paint paint);

    abstract int d();

    abstract int e();

    protected void f(e eVar) {
        this.f2454b = eVar;
    }

    void g(Canvas canvas, float f7) {
        this.f2453a.e();
        a(canvas, f7);
    }
}
