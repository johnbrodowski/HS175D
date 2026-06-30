package com.hy.syma.model;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6024c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6025d = -1;

    public g() {
    }

    public int a() {
        return this.f6022a;
    }

    public String b() {
        return this.f6023b;
    }

    public int c() {
        return this.f6025d;
    }

    public int d() {
        return this.f6024c;
    }

    public void e(int i7) {
        this.f6022a = i7;
    }

    public void f(String str) {
        this.f6023b = str;
    }

    public void g(int i7) {
        this.f6025d = i7;
    }

    public void h(int i7) {
        this.f6024c = i7;
    }

    public String toString() {
        return "JsonInfo{cmd=" + this.f6022a + "report=" + this.f6025d + ", param='" + this.f6023b + "', result=" + this.f6024c + '}';
    }

    public g(int i7) {
        this.f6022a = i7;
    }
}
