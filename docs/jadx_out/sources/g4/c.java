package g4;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f8263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f8266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f8267e = new ArrayList();

    public void a(b bVar) {
        this.f8267e.add(bVar);
    }

    public String b() {
        return this.f8263a;
    }

    public String c() {
        return this.f8265c;
    }

    public String d() {
        return this.f8266d;
    }

    public List e() {
        return this.f8267e;
    }

    public String f() {
        return this.f8264b;
    }

    public void g(String str) {
        this.f8263a = str;
    }

    public void h(String str) {
        this.f8265c = str;
    }

    public void i(String str) {
        this.f8266d = str;
    }

    public void j(String str) {
        this.f8264b = str;
    }

    public String toString() {
        return "TrackSegment{appname='" + this.f8263a + "', wifiname='" + this.f8264b + "', appversion='" + this.f8265c + "', client='" + this.f8266d + "'}";
    }
}
