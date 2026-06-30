package com.hy.syma.model;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class h implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Point f6026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6028c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RectF f6029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Bitmap f6030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6031f;

    public h(int i7) {
        this.f6031f = i7;
    }

    public Bitmap a() {
        return this.f6030e;
    }

    public String b() {
        return this.f6027b;
    }

    public Point c() {
        return this.f6026a;
    }

    public Object clone() {
        try {
            return (h) super.clone();
        } catch (CloneNotSupportedException e8) {
            e8.printStackTrace();
            return null;
        }
    }

    public RectF d() {
        return this.f6029d;
    }

    public int e() {
        return this.f6031f;
    }

    public int f() {
        return this.f6028c;
    }

    public String toString() {
        return "MVBuoyInfo{point=" + this.f6026a + ", content='" + this.f6027b + "', rId=" + this.f6028c + ", rectf=" + this.f6029d + ", bitmap=" + this.f6030e + ", type=" + this.f6031f + '}';
    }
}
