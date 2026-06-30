package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f1493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1498f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1499g = true;

    public e(View view) {
        this.f1493a = view;
    }

    void a() {
        View view = this.f1493a;
        ViewCompat.offsetTopAndBottom(view, this.f1496d - (view.getTop() - this.f1494b));
        View view2 = this.f1493a;
        ViewCompat.offsetLeftAndRight(view2, this.f1497e - (view2.getLeft() - this.f1495c));
    }

    public int b() {
        return this.f1494b;
    }

    public int c() {
        return this.f1497e;
    }

    public int d() {
        return this.f1496d;
    }

    public boolean e() {
        return this.f1499g;
    }

    public boolean f() {
        return this.f1498f;
    }

    void g() {
        this.f1494b = this.f1493a.getTop();
        this.f1495c = this.f1493a.getLeft();
    }

    public void h(boolean z7) {
        this.f1499g = z7;
    }

    public boolean i(int i7) {
        if (!this.f1499g || this.f1497e == i7) {
            return false;
        }
        this.f1497e = i7;
        a();
        return true;
    }

    public boolean j(int i7) {
        if (!this.f1498f || this.f1496d == i7) {
            return false;
        }
        this.f1496d = i7;
        a();
        return true;
    }

    public void k(boolean z7) {
        this.f1498f = z7;
    }
}
