package a;

import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f23a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Surface f24b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EGLSurface f25c;

    public h(c cVar, Surface surface) {
        this.f23a = cVar;
        this.f24b = surface;
        this.f25c = EGL14.eglCreateWindowSurface(cVar.c(), this.f23a.a(), surface, new int[]{12344}, 0);
    }

    public final void a() {
        EGLDisplay eGLDisplayC = this.f23a.c();
        EGLSurface eGLSurface = this.f25c;
        EGL14.eglMakeCurrent(eGLDisplayC, eGLSurface, eGLSurface, this.f23a.b());
    }

    public final void b(long j7) {
        EGLExt.eglPresentationTimeANDROID(this.f23a.c(), this.f25c, j7);
    }

    public final void c() {
        EGL14.eglDestroySurface(this.f23a.c(), this.f25c);
    }

    public final void d() {
        EGL14.eglSwapBuffers(this.f23a.c(), this.f25c);
    }
}
