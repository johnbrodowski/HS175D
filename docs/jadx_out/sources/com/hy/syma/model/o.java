package com.hy.syma.model;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f6049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f6050c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f6053f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f6048a = Float.NaN;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f6051d = 0.0d;

    public enum a {
        LEFT,
        MIDDLE,
        RIGHT,
        UP,
        DOWN
    }

    public void a(a aVar) {
        this.f6049b = aVar;
    }

    public void b(double d8) {
        this.f6051d = d8;
    }

    public void c(float f7) {
        this.f6048a = f7;
    }

    public void d(float f7) {
        this.f6052e = f7;
    }

    public void e(float f7) {
        this.f6053f = f7;
    }

    public String toString() {
        return "TrailInfo{tan=" + this.f6048a + ", direction=" + this.f6049b + ", angle=" + this.f6050c + ", distance=" + this.f6051d + '}';
    }
}
