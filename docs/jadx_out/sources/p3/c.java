package p3;

import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EGLSurface f10038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10041d;

    public c(EGLSurface eGLSurface, int i7, int i8, int i9) {
        this.f10038a = eGLSurface;
        this.f10039b = i7;
        this.f10040c = i8;
        this.f10041d = i9;
    }

    public EGLSurface a() {
        return this.f10038a;
    }

    public int b() {
        return this.f10041d;
    }

    public int c() {
        return this.f10039b;
    }

    public int d() {
        return this.f10040c;
    }

    public void e(EGLSurface eGLSurface) {
        this.f10038a = eGLSurface;
    }
}
