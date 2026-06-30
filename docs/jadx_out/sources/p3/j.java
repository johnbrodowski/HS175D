package p3;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: loaded from: classes.dex */
public interface j {
    void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);

    EGLSurface b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i7, int i8);

    EGLSurface c(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj, int i7, int i8);
}
