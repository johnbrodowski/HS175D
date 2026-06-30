package com.lgGlView;

import android.util.Log;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes.dex */
public class lgEglEnv {
    private static final int EGL_CONTEXT_CLIENT_VERSION = 12440;
    public static final int SURFACE_PBUFFER = 1;
    public static final int SURFACE_PIM = 2;
    public static final int SURFACE_WINDOW = 3;
    public EGL10 mEgl = null;
    public GL10 mGL = null;
    public EGLDisplay mEglDisplay = null;
    public EGLConfig mEglConfig = null;
    public EGLContext mEglContext = null;
    private int red = 8;
    private int green = 8;
    private int blue = 8;
    private int alpha = 8;
    private int depth = 16;
    private int renderType = 4;
    private int bufferType = 12421;
    private EGLContext shareContext = EGL10.EGL_NO_CONTEXT;

    public void config(int i7, int i8, int i9, int i10, int i11, int i12) {
        this.red = i7;
        this.green = i8;
        this.blue = i9;
        this.alpha = i10;
        this.depth = i11;
        this.renderType = i12;
    }

    public EGLSurface createPbufferSurface(int i7, int i8) {
        EGLDisplay eGLDisplay;
        EGLConfig eGLConfig;
        EGL10 egl10 = this.mEgl;
        if (egl10 == null || (eGLDisplay = this.mEglDisplay) == null || (eGLConfig = this.mEglConfig) == null) {
            return null;
        }
        return egl10.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, i7, 12374, i8, 12344});
    }

    public EGLSurface createPixmapSurface(Object obj) {
        EGLDisplay eGLDisplay;
        EGLConfig eGLConfig;
        EGL10 egl10 = this.mEgl;
        if (egl10 == null || (eGLDisplay = this.mEglDisplay) == null || (eGLConfig = this.mEglConfig) == null) {
            return null;
        }
        return egl10.eglCreatePixmapSurface(eGLDisplay, eGLConfig, obj, null);
    }

    public EGLSurface createWindowSurface(Object obj) {
        EGLDisplay eGLDisplay;
        EGLConfig eGLConfig;
        EGL10 egl10 = this.mEgl;
        if (egl10 == null || (eGLDisplay = this.mEglDisplay) == null || (eGLConfig = this.mEglConfig) == null) {
            return null;
        }
        return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
    }

    public void destroy() {
        EGLDisplay eGLDisplay;
        synchronized (this) {
            try {
                EGL10 egl10 = this.mEgl;
                if (egl10 != null && (eGLDisplay = this.mEglDisplay) != null && this.mEglContext != null) {
                    EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
                    egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
                    this.mEgl.eglDestroyContext(this.mEglDisplay, this.mEglContext);
                    this.mEgl.eglTerminate(this.mEglDisplay);
                    this.mEgl = null;
                    this.mGL = null;
                }
            } finally {
            }
        }
    }

    public void destroySurface(EGLSurface eGLSurface) {
        EGLDisplay eGLDisplay;
        EGL10 egl10 = this.mEgl;
        if (egl10 == null || (eGLDisplay = this.mEglDisplay) == null || eGLSurface == null) {
            return;
        }
        egl10.eglDestroySurface(eGLDisplay, eGLSurface);
    }

    public int eglInit() {
        int[] iArr = {12324, this.red, 12323, this.green, 12322, this.blue, 12321, this.alpha, 12325, this.depth, 12352, this.renderType, 12344};
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.mEgl = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.mEglDisplay = eGLDisplayEglGetDisplay;
        this.mEgl.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr2 = new int[1];
        this.mEgl.eglChooseConfig(this.mEglDisplay, iArr, null, 0, iArr2);
        int i7 = iArr2[0];
        if (i7 == 0) {
            return -1;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i7];
        this.mEgl.eglChooseConfig(this.mEglDisplay, iArr, eGLConfigArr, i7, iArr2);
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.mEglConfig = eGLConfig;
        this.mEglContext = this.mEgl.eglCreateContext(this.mEglDisplay, eGLConfig, this.shareContext, new int[]{EGL_CONTEXT_CLIENT_VERSION, 2, 12344});
        return 0;
    }

    public int getHeight(EGLSurface eGLSurface) {
        EGLDisplay eGLDisplay;
        EGL10 egl10 = this.mEgl;
        if (egl10 == null || (eGLDisplay = this.mEglDisplay) == null || eGLSurface == null) {
            return 0;
        }
        int[] iArr = new int[1];
        egl10.eglQuerySurface(eGLDisplay, eGLSurface, 12374, iArr);
        return iArr[0];
    }

    public int getWidth(EGLSurface eGLSurface) {
        EGLDisplay eGLDisplay;
        EGL10 egl10 = this.mEgl;
        if (egl10 == null || (eGLDisplay = this.mEglDisplay) == null || eGLSurface == null) {
            return 0;
        }
        int[] iArr = new int[1];
        egl10.eglQuerySurface(eGLDisplay, eGLSurface, 12375, iArr);
        return iArr[0];
    }

    public boolean makeCurrent(EGLSurface eGLSurface) {
        EGLDisplay eGLDisplay;
        EGLContext eGLContext;
        synchronized (this) {
            try {
                EGL10 egl10 = this.mEgl;
                if (egl10 != null && (eGLDisplay = this.mEglDisplay) != null && eGLSurface != null && (eGLContext = this.mEglContext) != null) {
                    boolean zEglMakeCurrent = egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
                    Log.i("lgEglEnv", "ret:" + zEglMakeCurrent);
                    this.mGL = (GL10) this.mEglContext.getGL();
                    return zEglMakeCurrent;
                }
                Log.i("lgEglEnv", "mEgl:" + this.mEgl + " mEglDisplay:" + this.mEglDisplay + " mEglContext:" + this.mEglContext + " surface:" + eGLSurface);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean setPresentationTime(EGLSurface eGLSurface, long j7) {
        return false;
    }

    public boolean swapBuffers(EGLSurface eGLSurface) {
        EGLDisplay eGLDisplay;
        synchronized (this) {
            try {
                EGL10 egl10 = this.mEgl;
                if (egl10 != null && (eGLDisplay = this.mEglDisplay) != null && eGLSurface != null) {
                    return egl10.eglSwapBuffers(eGLDisplay, eGLSurface);
                }
                return false;
            } finally {
            }
        }
    }
}
