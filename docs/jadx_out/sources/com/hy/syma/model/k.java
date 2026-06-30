package com.hy.syma.model;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f6032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f6035d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6036e = 1.7777778f;

    public k(float f7, float f8, float f9) {
        this.f6032a = f7;
        this.f6033b = f8;
        this.f6034c = f9;
    }

    public float a() {
        return this.f6032a;
    }

    public float b() {
        return this.f6033b;
    }

    public float c() {
        return this.f6034c;
    }

    public String toString() {
        return "MVScaleParam{scale=" + this.f6032a + ", x=" + this.f6033b + ", y=" + this.f6034c + ", angle=" + this.f6035d + ", multiple=" + this.f6036e + '}';
    }
}
