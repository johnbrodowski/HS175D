package com.hy.syma.helper;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static f f5818h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5819a = "LocationHelper";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5820b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f5821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f5822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f5823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f5824f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f5825g;

    public interface a {
        void m(double d8, double d9, double d10);
    }

    public f(Context context) {
        this.f5821c = context;
    }

    public static synchronized f b(Context context) {
        try {
            if (f5818h == null) {
                f5818h = new f(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5818h;
    }

    public double a() {
        return this.f5822d;
    }

    public double c() {
        return this.f5823e;
    }

    public double d() {
        return this.f5824f;
    }

    public void e(double d8, double d9, double d10) {
        this.f5822d = d8;
        this.f5823e = d9;
        this.f5824f = d10;
        a aVar = this.f5825g;
        if (aVar != null) {
            aVar.m(d8, d9, d10);
        }
    }

    public void f(a aVar) {
        this.f5825g = aVar;
    }
}
