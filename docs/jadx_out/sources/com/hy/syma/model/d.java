package com.hy.syma.model;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5999a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6000b = "";

    public String a() {
        return this.f5999a;
    }

    public String b() {
        return this.f6000b;
    }

    public void c(String str) {
        this.f5999a = str;
    }

    public void d(String str) {
        this.f6000b = str;
    }

    public String toString() {
        return "FlyDevInfo{DroneName='" + this.f5999a + "', DroneVer='" + this.f6000b + "'}";
    }
}
