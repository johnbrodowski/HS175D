package p3;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes.dex */
public class h implements j {
    @Override // p3.j
    public void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        egl10.eglDestroySurface(eGLDisplay, eGLSurface);
    }

    @Override // p3.j
    public EGLSurface b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i7, int i8) {
        try {
            return egl10.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, i7, 12374, i8, 12344});
        } catch (IllegalArgumentException e8) {
            e8.printStackTrace();
            return null;
        }
    }

    @Override // p3.j
    public EGLSurface c(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj, int i7, int i8) {
        try {
            return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
        } catch (IllegalArgumentException e8) {
            e8.printStackTrace();
            return null;
        }
    }
}
