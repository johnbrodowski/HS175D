package com.hy.syma.helper;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f5789c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f5790a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f5791b = new ArrayList();

    public static c c() {
        return f5789c;
    }

    public ArrayList a() {
        return this.f5790a;
    }

    public ArrayList b() {
        return this.f5791b;
    }

    public void d(ArrayList arrayList) {
        this.f5790a = arrayList;
    }

    public void e(ArrayList arrayList) {
        this.f5791b = arrayList;
    }
}
