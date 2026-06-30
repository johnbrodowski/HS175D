package com.hy.syma.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class a implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f5968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f5970f;

    public a(int i7, String str, int i8, String str2, String str3) {
        this.f5969e = i7;
        this.f5965a = str;
        this.f5966b = i8;
        this.f5967c = str2;
        this.f5968d = str3;
    }

    public int a() {
        return this.f5970f;
    }

    public String b() {
        return this.f5967c;
    }

    public String c() {
        return this.f5965a;
    }

    public int d() {
        return this.f5966b;
    }

    public String toString() {
        return "AACInfo{localId=" + this.f5969e + ",path='" + this.f5965a + "', time=" + this.f5966b + ", name='" + this.f5967c + "', fileName='" + this.f5968d + "', aacType=" + this.f5970f + '}';
    }
}
