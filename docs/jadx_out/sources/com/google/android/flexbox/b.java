package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f934i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    float f935j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    float f936k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f937l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f938m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f940o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f941p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f942q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    boolean f943r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f926a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f927b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f928c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f929d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    List f939n = new ArrayList();

    b() {
    }

    public int a() {
        return this.f932g;
    }

    public int b() {
        return this.f933h;
    }

    public int c() {
        return this.f933h - this.f934i;
    }

    void d(View view, int i7, int i8, int i9, int i10) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f926a = Math.min(this.f926a, (view.getLeft() - flexItem.v()) - i7);
        this.f927b = Math.min(this.f927b, (view.getTop() - flexItem.z()) - i8);
        this.f928c = Math.max(this.f928c, view.getRight() + flexItem.p() + i9);
        this.f929d = Math.max(this.f929d, view.getBottom() + flexItem.u() + i10);
    }
}
