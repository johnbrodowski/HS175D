package com.google.android.material.progressindicator;

import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

/* JADX INFO: loaded from: classes.dex */
abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected h f2455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final float[] f2456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final int[] f2457c;

    protected g(int i7) {
        this.f2456b = new float[i7 * 2];
        this.f2457c = new int[i7];
    }

    abstract void a();

    protected float b(int i7, int i8, int i9) {
        return (i7 - i8) / i9;
    }

    public abstract void c();

    public abstract void d(Animatable2Compat.AnimationCallback animationCallback);

    protected void e(h hVar) {
        this.f2455a = hVar;
    }

    abstract void f();

    abstract void g();

    public abstract void h();
}
