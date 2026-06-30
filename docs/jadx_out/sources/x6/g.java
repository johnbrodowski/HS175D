package x6;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class g implements Serializable {
    private static final long serialVersionUID = 9010790363003271996L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f13049h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean[][] f13051j = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, 3, 3);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f13045d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f13042a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13043b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f13044c = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f13046e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f13047f = "";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Calendar f13050i = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f13048g = null;

    public String a() {
        return this.f13048g;
    }

    public String b() {
        return this.f13045d;
    }

    public long c() {
        return this.f13044c;
    }

    public Calendar d() {
        return this.f13050i;
    }

    public boolean e() {
        return this.f13042a == 1;
    }

    public void f(String str) {
        this.f13047f = str;
    }

    public void g(int i7) {
        this.f13043b = i7;
    }

    public void h(String str) {
        this.f13049h = str;
    }

    public void i(String str) {
        this.f13048g = str;
    }

    public void j(int i7, int i8, boolean z7) {
        this.f13051j[i7][i8] = z7;
    }

    public void k(String str) {
        this.f13045d = str;
    }

    public void l(long j7) {
        this.f13044c = j7;
    }

    public void m(Calendar calendar) {
        this.f13050i = calendar;
    }

    public void n(int i7) {
        this.f13042a = i7;
    }

    public void o(String str) {
        this.f13046e = str;
    }

    public String toString() {
        return b();
    }
}
