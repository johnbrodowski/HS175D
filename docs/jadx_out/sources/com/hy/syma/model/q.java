package com.hy.syma.model;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f6062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f6063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6066e;

    public q(double d8, double d9, int i7, int i8, int i9) {
        this.f6062a = d8;
        this.f6063b = d9;
        this.f6064c = i7;
        this.f6065d = i8;
        this.f6066e = i9;
    }

    public int a() {
        return this.f6066e;
    }

    public double b() {
        return this.f6062a;
    }

    public double c() {
        return this.f6063b;
    }

    public int d() {
        return this.f6065d;
    }

    public String toString() {
        return "wayPoint[LatLon:" + this.f6062a + "," + this.f6063b + "height:" + this.f6064c + "; speed:" + this.f6065d + "; hoverTime:" + this.f6066e + "];";
    }
}
