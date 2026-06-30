package com.hy.syma.arBase;

import android.opengl.GLDebugHelper;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import p3.c;
import p3.l;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakReference f5659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EGL10 f5660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private EGLDisplay f5661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private EGLConfig f5662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private EGLContext f5663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f5664f = new ArrayList();

    public a(WeakReference weakReference) {
        this.f5659a = weakReference;
    }

    public static String g(String str, int i7) {
        return str + " failed: " + h(i7);
    }

    private static String h(int i7) {
        switch (i7) {
            case 12288:
                return "EGL_SUCCESS";
            case 12289:
                return "EGL_NOT_INITIALIZED";
            case 12290:
                return "EGL_BAD_ACCESS";
            case 12291:
                return "EGL_BAD_ALLOC";
            case 12292:
                return "EGL_BAD_ATTRIBUTE";
            case 12293:
                return "EGL_BAD_CONFIG";
            case 12294:
                return "EGL_BAD_CONTEXT";
            case 12295:
                return "EGL_BAD_CURRENT_SURFACE";
            case 12296:
                return "EGL_BAD_DISPLAY";
            case 12297:
                return "EGL_BAD_MATCH";
            case 12298:
                return "EGL_BAD_NATIVE_PIXMAP";
            case 12299:
                return "EGL_BAD_NATIVE_WINDOW";
            case 12300:
                return "EGL_BAD_PARAMETER";
            case 12301:
                return "EGL_BAD_SURFACE";
            case 12302:
                return "EGL_CONTEXT_LOST";
            default:
                return "0x" + Integer.toHexString(i7);
        }
    }

    public static void k(String str, String str2, int i7) {
        Log.w(str, g(str2, i7));
    }

    private void o(String str) {
        p(str, this.f5660b.eglGetError());
    }

    public static void p(String str, int i7) {
        throw new RuntimeException(g(str, i7));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(int r10, int r11, int r12, android.view.Surface r13) {
        /*
            r9 = this;
            r9.b()
            java.lang.ref.WeakReference r0 = r9.f5659a
            java.lang.Object r0 = r0.get()
            com.hy.syma.arBase.SurfaceViewAPI18 r0 = (com.hy.syma.arBase.SurfaceViewAPI18) r0
            r1 = 1
            if (r0 == 0) goto L4c
            if (r10 == 0) goto L35
            if (r10 == r1) goto L25
            r13 = 2
            if (r10 == r13) goto L16
            goto L4c
        L16:
            p3.j r2 = r0.f5655h
            javax.microedition.khronos.egl.EGL10 r3 = r9.f5660b
            javax.microedition.khronos.egl.EGLDisplay r4 = r9.f5661c
            javax.microedition.khronos.egl.EGLConfig r5 = r9.f5662d
            r6 = r11
            r7 = r12
            javax.microedition.khronos.egl.EGLSurface r13 = r2.b(r3, r4, r5, r6, r7)
            goto L4d
        L25:
            p3.j r2 = r0.f5655h
            javax.microedition.khronos.egl.EGL10 r3 = r9.f5660b
            javax.microedition.khronos.egl.EGLDisplay r4 = r9.f5661c
            javax.microedition.khronos.egl.EGLConfig r5 = r9.f5662d
            r6 = r13
            r7 = r11
            r8 = r12
            javax.microedition.khronos.egl.EGLSurface r13 = r2.c(r3, r4, r5, r6, r7, r8)
            goto L4d
        L35:
            p3.j r2 = r0.f5655h
            javax.microedition.khronos.egl.EGL10 r3 = r9.f5660b
            javax.microedition.khronos.egl.EGLDisplay r4 = r9.f5661c
            javax.microedition.khronos.egl.EGLConfig r5 = r9.f5662d
            android.view.SurfaceHolder r13 = r0.getHolder()
            android.view.Surface r6 = r13.getSurface()
            r7 = r11
            r8 = r12
            javax.microedition.khronos.egl.EGLSurface r13 = r2.c(r3, r4, r5, r6, r7, r8)
            goto L4d
        L4c:
            r13 = 0
        L4d:
            if (r13 == 0) goto L62
            javax.microedition.khronos.egl.EGLSurface r0 = javax.microedition.khronos.egl.EGL10.EGL_NO_SURFACE
            if (r13 != r0) goto L54
            goto L62
        L54:
            r9.l(r13)
            p3.c r0 = new p3.c
            r0.<init>(r13, r10, r11, r12)
            java.util.List r10 = r9.f5664f
            r10.add(r0)
            return r1
        L62:
            javax.microedition.khronos.egl.EGL10 r10 = r9.f5660b
            int r10 = r10.eglGetError()
            r11 = 12299(0x300b, float:1.7235E-41)
            if (r10 != r11) goto L73
            java.lang.String r10 = "EglHelper"
            java.lang.String r11 = "createWindowSurface returned EGL_BAD_NATIVE_WINDOW."
            android.util.Log.e(r10, r11)
        L73:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.arBase.a.a(int, int, int, android.view.Surface):boolean");
    }

    public void b() {
        if (this.f5660b == null) {
            throw new RuntimeException("egl not initialized");
        }
        if (this.f5661c == null) {
            throw new RuntimeException("eglDisplay not initialized");
        }
        if (this.f5662d == null) {
            throw new RuntimeException("mEglConfig not initialized");
        }
    }

    public GL c() {
        GL gl = this.f5663e.getGL();
        SurfaceViewAPI18 surfaceViewAPI18 = (SurfaceViewAPI18) this.f5659a.get();
        if (surfaceViewAPI18 == null) {
            return gl;
        }
        int i7 = surfaceViewAPI18.f5656i;
        if ((i7 & 3) != 0) {
            return GLDebugHelper.wrap(gl, (i7 & 1) != 0 ? 1 : 0, (i7 & 2) != 0 ? new l() : null);
        }
        return gl;
    }

    public void d() {
        Iterator it = this.f5664f.iterator();
        while (it.hasNext()) {
            e((c) it.next());
            it.remove();
        }
    }

    public void e(c cVar) {
        if (cVar != null) {
            EGLSurface eGLSurfaceA = cVar.a();
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            if (eGLSurfaceA != eGLSurface) {
                this.f5660b.eglMakeCurrent(this.f5661c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
                SurfaceViewAPI18 surfaceViewAPI18 = (SurfaceViewAPI18) this.f5659a.get();
                if (surfaceViewAPI18 != null) {
                    surfaceViewAPI18.f5655h.a(this.f5660b, this.f5661c, cVar.a());
                }
                cVar.e(null);
            }
        }
    }

    public void f() {
        if (this.f5663e != null) {
            SurfaceViewAPI18 surfaceViewAPI18 = (SurfaceViewAPI18) this.f5659a.get();
            if (surfaceViewAPI18 != null) {
                surfaceViewAPI18.f5654g.a(this.f5660b, this.f5661c, this.f5663e);
            }
            this.f5663e = null;
        }
        EGLDisplay eGLDisplay = this.f5661c;
        if (eGLDisplay != null) {
            this.f5660b.eglTerminate(eGLDisplay);
            this.f5661c = null;
        }
    }

    public List i() {
        return this.f5664f;
    }

    public EGLConfig j() {
        return this.f5662d;
    }

    public boolean l(EGLSurface eGLSurface) {
        if (this.f5660b.eglMakeCurrent(this.f5661c, eGLSurface, eGLSurface, this.f5663e)) {
            return true;
        }
        k("EGLHelper", "eglMakeCurrent", this.f5660b.eglGetError());
        return false;
    }

    public void m() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.f5660b = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f5661c = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            throw new RuntimeException("eglGetDisplay failed");
        }
        if (!this.f5660b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
            throw new RuntimeException("eglInitialize failed");
        }
        SurfaceViewAPI18 surfaceViewAPI18 = (SurfaceViewAPI18) this.f5659a.get();
        if (surfaceViewAPI18 == null) {
            this.f5662d = null;
            this.f5663e = null;
        } else {
            EGLConfig eGLConfigChooseConfig = surfaceViewAPI18.f5653f.chooseConfig(this.f5660b, this.f5661c);
            this.f5662d = eGLConfigChooseConfig;
            this.f5663e = surfaceViewAPI18.f5654g.b(this.f5660b, this.f5661c, eGLConfigChooseConfig);
        }
        EGLContext eGLContext = this.f5663e;
        if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
            this.f5663e = null;
            o("createContext");
        }
    }

    public int n(EGLSurface eGLSurface) {
        if (this.f5660b.eglSwapBuffers(this.f5661c, eGLSurface)) {
            return 12288;
        }
        return this.f5660b.eglGetError();
    }
}
