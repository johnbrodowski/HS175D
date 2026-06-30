package a;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EGLDisplay f5a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EGLContext f6b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EGLConfig f7c;

    public c() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f5a = eGLDisplayEglGetDisplay;
        int[] iArr = new int[2];
        EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(this.f5a, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0);
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.f7c = eGLConfig;
        this.f6b = EGL14.eglCreateContext(this.f5a, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
    }

    public final EGLConfig a() {
        return this.f7c;
    }

    public final EGLContext b() {
        return this.f6b;
    }

    public final EGLDisplay c() {
        return this.f5a;
    }

    public final void d() {
        EGL14.eglDestroyContext(this.f5a, this.f6b);
        EGL14.eglTerminate(this.f5a);
    }
}
