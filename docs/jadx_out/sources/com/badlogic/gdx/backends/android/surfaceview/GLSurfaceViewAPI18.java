package com.badlogic.gdx.backends.android.surfaceview;

import android.content.Context;
import android.opengl.GLDebugHelper;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes.dex */
public class GLSurfaceViewAPI18 extends SurfaceView implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final j f609k = new j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f611b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private GLSurfaceView.Renderer f612c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GLSurfaceView.EGLConfigChooser f614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private g f616g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f617h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f618i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f619j;

    private abstract class b implements GLSurfaceView.EGLConfigChooser {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int[] f620a;

        public b(int[] iArr) {
            this.f620a = b(iArr);
        }

        private int[] b(int[] iArr) {
            if (GLSurfaceViewAPI18.this.f618i != 2) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i7 = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i7);
            iArr2[i7] = 12352;
            iArr2[length] = 4;
            iArr2[length + 1] = 12344;
            return iArr2;
        }

        abstract EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f620a, null, 0, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            }
            int i7 = iArr[0];
            if (i7 <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i7];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f620a, eGLConfigArr, i7, iArr)) {
                throw new IllegalArgumentException("eglChooseConfig#2 failed");
            }
            EGLConfig eGLConfigA = a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigA != null) {
                return eGLConfigA;
            }
            throw new IllegalArgumentException("No config chosen");
        }
    }

    private class c extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int[] f622c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f623d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected int f624e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected int f625f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        protected int f626g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected int f627h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        protected int f628i;

        public c(int i7, int i8, int i9, int i10, int i11, int i12) {
            super(new int[]{12324, i7, 12323, i8, 12322, i9, 12321, i10, 12325, i11, 12326, i12, 12344});
            this.f622c = new int[1];
            this.f623d = i7;
            this.f624e = i8;
            this.f625f = i9;
            this.f626g = i10;
            this.f627h = i11;
            this.f628i = i12;
        }

        private int c(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i7, int i8) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i7, this.f622c) ? this.f622c[0] : i8;
        }

        @Override // com.badlogic.gdx.backends.android.surfaceview.GLSurfaceViewAPI18.b
        public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int iC = c(egl10, eGLDisplay, eGLConfig, 12325, 0);
                int iC2 = c(egl10, eGLDisplay, eGLConfig, 12326, 0);
                if (iC >= this.f627h && iC2 >= this.f628i) {
                    int iC3 = c(egl10, eGLDisplay, eGLConfig, 12324, 0);
                    int iC4 = c(egl10, eGLDisplay, eGLConfig, 12323, 0);
                    int iC5 = c(egl10, eGLDisplay, eGLConfig, 12322, 0);
                    int iC6 = c(egl10, eGLDisplay, eGLConfig, 12321, 0);
                    if (iC3 == this.f623d && iC4 == this.f624e && iC5 == this.f625f && iC6 == this.f626g) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }
    }

    private class d implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f630a;

        private d() {
            this.f630a = 12440;
        }

        @Override // com.badlogic.gdx.backends.android.surfaceview.GLSurfaceViewAPI18.f
        public void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            Log.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
            h.l("eglDestroyContex", egl10.eglGetError());
        }

        @Override // com.badlogic.gdx.backends.android.surfaceview.GLSurfaceViewAPI18.f
        public EGLContext b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.f630a, GLSurfaceViewAPI18.this.f618i, 12344};
            EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
            if (GLSurfaceViewAPI18.this.f618i == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
        }
    }

    private static class e implements g {
        private e() {
        }

        @Override // com.badlogic.gdx.backends.android.surfaceview.GLSurfaceViewAPI18.g
        public void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }

        @Override // com.badlogic.gdx.backends.android.surfaceview.GLSurfaceViewAPI18.g
        public EGLSurface b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e8) {
                Log.e("GLSurfaceViewAPI18", "eglCreateWindowSurface", e8);
                return null;
            }
        }
    }

    public interface f {
        void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);

        EGLContext b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);
    }

    public interface g {
        void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);

        EGLSurface b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);
    }

    private static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference f632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        EGL10 f633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        EGLDisplay f634c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        EGLSurface f635d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        EGLConfig f636e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        EGLContext f637f;

        public h(WeakReference weakReference) {
            this.f632a = weakReference;
        }

        private void d() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.f635d;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.f633b.eglMakeCurrent(this.f634c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            GLSurfaceViewAPI18 gLSurfaceViewAPI18 = (GLSurfaceViewAPI18) this.f632a.get();
            if (gLSurfaceViewAPI18 != null) {
                gLSurfaceViewAPI18.f616g.a(this.f633b, this.f634c, this.f635d);
            }
            this.f635d = null;
        }

        public static String f(String str, int i7) {
            return str + " failed: " + g(i7);
        }

        private static String g(int i7) {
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

        public static void h(String str, String str2, int i7) {
            Log.w(str, f(str2, i7));
        }

        private void k(String str) {
            l(str, this.f633b.eglGetError());
        }

        public static void l(String str, int i7) {
            throw new RuntimeException(f(str, i7));
        }

        GL a() {
            GL gl = this.f637f.getGL();
            GLSurfaceViewAPI18 gLSurfaceViewAPI18 = (GLSurfaceViewAPI18) this.f632a.get();
            if (gLSurfaceViewAPI18 == null) {
                return gl;
            }
            GLSurfaceViewAPI18.f(gLSurfaceViewAPI18);
            if ((gLSurfaceViewAPI18.f617h & 3) != 0) {
                return GLDebugHelper.wrap(gl, (gLSurfaceViewAPI18.f617h & 1) == 0 ? 0 : 1, (gLSurfaceViewAPI18.f617h & 2) != 0 ? new l() : null);
            }
            return gl;
        }

        public boolean b() {
            if (this.f633b == null) {
                throw new RuntimeException("egl not initialized");
            }
            if (this.f634c == null) {
                throw new RuntimeException("eglDisplay not initialized");
            }
            if (this.f636e == null) {
                throw new RuntimeException("mEglConfig not initialized");
            }
            d();
            GLSurfaceViewAPI18 gLSurfaceViewAPI18 = (GLSurfaceViewAPI18) this.f632a.get();
            if (gLSurfaceViewAPI18 != null) {
                this.f635d = gLSurfaceViewAPI18.f616g.b(this.f633b, this.f634c, this.f636e, gLSurfaceViewAPI18.getHolder());
            } else {
                this.f635d = null;
            }
            EGLSurface eGLSurface = this.f635d;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.f633b.eglGetError() == 12299) {
                    Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.f633b.eglMakeCurrent(this.f634c, eGLSurface, eGLSurface, this.f637f)) {
                return true;
            }
            h("EGLHelper", "eglMakeCurrent", this.f633b.eglGetError());
            return false;
        }

        public void c() {
            d();
        }

        public void e() {
            if (this.f637f != null) {
                GLSurfaceViewAPI18 gLSurfaceViewAPI18 = (GLSurfaceViewAPI18) this.f632a.get();
                if (gLSurfaceViewAPI18 != null) {
                    gLSurfaceViewAPI18.f615f.a(this.f633b, this.f634c, this.f637f);
                }
                this.f637f = null;
            }
            EGLDisplay eGLDisplay = this.f634c;
            if (eGLDisplay != null) {
                this.f633b.eglTerminate(eGLDisplay);
                this.f634c = null;
            }
        }

        public void i() {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f633b = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f634c = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                throw new RuntimeException("eglGetDisplay failed");
            }
            if (!this.f633b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                throw new RuntimeException("eglInitialize failed");
            }
            GLSurfaceViewAPI18 gLSurfaceViewAPI18 = (GLSurfaceViewAPI18) this.f632a.get();
            if (gLSurfaceViewAPI18 == null) {
                this.f636e = null;
                this.f637f = null;
            } else {
                this.f636e = gLSurfaceViewAPI18.f614e.chooseConfig(this.f633b, this.f634c);
                this.f637f = gLSurfaceViewAPI18.f615f.b(this.f633b, this.f634c, this.f636e);
            }
            EGLContext eGLContext = this.f637f;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f637f = null;
                k("createContext");
            }
            this.f635d = null;
        }

        public int j() {
            if (this.f633b.eglSwapBuffers(this.f634c, this.f635d)) {
                return 12288;
            }
            return this.f633b.eglGetError();
        }
    }

    static class i extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f640c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f641d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f642e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f643f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f644g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f645h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f646i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f647j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f648k;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f653p;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private h f656s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private WeakReference f657t;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private ArrayList f654q = new ArrayList();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f655r = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f649l = 0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f650m = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f652o = true;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f651n = 1;

        i(WeakReference weakReference) {
            this.f657t = weakReference;
        }

        /* JADX WARN: Removed duplicated region for block: B:169:0x0223 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void d() {
            /*
                Method dump skipped, instruction units count: 558
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.backends.android.surfaceview.GLSurfaceViewAPI18.i.d():void");
        }

        private boolean f() {
            return !this.f641d && this.f642e && !this.f643f && this.f649l > 0 && this.f650m > 0 && (this.f652o || this.f651n == 1);
        }

        private void j() {
            if (this.f645h) {
                this.f656s.e();
                this.f645h = false;
                GLSurfaceViewAPI18.f609k.c(this);
            }
        }

        private void k() {
            if (this.f646i) {
                this.f646i = false;
                this.f656s.c();
            }
        }

        public boolean a() {
            return this.f645h && this.f646i && f();
        }

        public int c() {
            int i7;
            synchronized (GLSurfaceViewAPI18.f609k) {
                i7 = this.f651n;
            }
            return i7;
        }

        public void e(int i7, int i8) {
            synchronized (GLSurfaceViewAPI18.f609k) {
                this.f649l = i7;
                this.f650m = i8;
                this.f655r = true;
                this.f652o = true;
                this.f653p = false;
                GLSurfaceViewAPI18.f609k.notifyAll();
                while (!this.f639b && !this.f641d && !this.f653p && a()) {
                    try {
                        GLSurfaceViewAPI18.f609k.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void g() {
            synchronized (GLSurfaceViewAPI18.f609k) {
                this.f638a = true;
                GLSurfaceViewAPI18.f609k.notifyAll();
                while (!this.f639b) {
                    try {
                        GLSurfaceViewAPI18.f609k.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void h() {
            this.f648k = true;
            GLSurfaceViewAPI18.f609k.notifyAll();
        }

        public void i(int i7) {
            if (i7 < 0 || i7 > 1) {
                throw new IllegalArgumentException("renderMode");
            }
            synchronized (GLSurfaceViewAPI18.f609k) {
                this.f651n = i7;
                GLSurfaceViewAPI18.f609k.notifyAll();
            }
        }

        public void l() {
            synchronized (GLSurfaceViewAPI18.f609k) {
                this.f642e = true;
                this.f647j = false;
                GLSurfaceViewAPI18.f609k.notifyAll();
                while (this.f644g && !this.f647j && !this.f639b) {
                    try {
                        GLSurfaceViewAPI18.f609k.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        public void m() {
            synchronized (GLSurfaceViewAPI18.f609k) {
                this.f642e = false;
                GLSurfaceViewAPI18.f609k.notifyAll();
                while (!this.f644g && !this.f639b) {
                    try {
                        GLSurfaceViewAPI18.f609k.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                d();
            } catch (InterruptedException unused) {
            } catch (Throwable th) {
                GLSurfaceViewAPI18.f609k.f(this);
                throw th;
            }
            GLSurfaceViewAPI18.f609k.f(this);
        }
    }

    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f660c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f661d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f662e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private i f663f;

        private j() {
        }

        private void b() {
            if (this.f658a) {
                return;
            }
            this.f659b = 131072;
            this.f661d = true;
            this.f658a = true;
        }

        public synchronized void a(GL10 gl10) {
            try {
                if (!this.f660c) {
                    b();
                    String strGlGetString = gl10.glGetString(7937);
                    if (this.f659b < 131072) {
                        this.f661d = !strGlGetString.startsWith("Q3Dimension MSM7500 ");
                        notifyAll();
                    }
                    this.f662e = !this.f661d;
                    this.f660c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public void c(i iVar) {
            if (this.f663f == iVar) {
                this.f663f = null;
            }
            notifyAll();
        }

        public synchronized boolean d() {
            return this.f662e;
        }

        public synchronized boolean e() {
            b();
            return !this.f661d;
        }

        public synchronized void f(i iVar) {
            try {
                iVar.f639b = true;
                if (this.f663f == iVar) {
                    this.f663f = null;
                }
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }

        public boolean g(i iVar) {
            i iVar2 = this.f663f;
            if (iVar2 == iVar || iVar2 == null) {
                this.f663f = iVar;
                notifyAll();
                return true;
            }
            b();
            if (this.f661d) {
                return true;
            }
            i iVar3 = this.f663f;
            if (iVar3 == null) {
                return false;
            }
            iVar3.h();
            return false;
        }
    }

    public interface k {
    }

    static class l extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private StringBuilder f664a = new StringBuilder();

        l() {
        }

        private void a() {
            if (this.f664a.length() > 0) {
                Log.v("GLSurfaceView", this.f664a.toString());
                StringBuilder sb = this.f664a;
                sb.delete(0, sb.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i7, int i8) {
            for (int i9 = 0; i9 < i8; i9++) {
                char c8 = cArr[i7 + i9];
                if (c8 == '\n') {
                    a();
                } else {
                    this.f664a.append(c8);
                }
            }
        }
    }

    private class m extends c {
        public m(boolean z7) {
            super(8, 8, 8, 0, z7 ? 16 : 0, 0);
        }
    }

    public GLSurfaceViewAPI18(Context context) {
        super(context);
        this.f610a = new WeakReference(this);
        k();
    }

    static /* synthetic */ k f(GLSurfaceViewAPI18 gLSurfaceViewAPI18) {
        gLSurfaceViewAPI18.getClass();
        return null;
    }

    private void j() {
        if (this.f611b != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    private void k() {
        getHolder().addCallback(this);
    }

    protected void finalize() throws Throwable {
        try {
            i iVar = this.f611b;
            if (iVar != null) {
                iVar.g();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.f617h;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f619j;
    }

    public int getRenderMode() {
        return this.f611b.c();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f613d && this.f612c != null) {
            i iVar = this.f611b;
            int iC = iVar != null ? iVar.c() : 1;
            i iVar2 = new i(this.f610a);
            this.f611b = iVar2;
            if (iC != 1) {
                iVar2.i(iC);
            }
            this.f611b.start();
        }
        this.f613d = false;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
        i iVar = this.f611b;
        if (iVar != null) {
            iVar.g();
        }
        this.f613d = true;
        super.onDetachedFromWindow();
    }

    public void setDebugFlags(int i7) {
        this.f617h = i7;
    }

    public void setEGLConfigChooser(GLSurfaceView.EGLConfigChooser eGLConfigChooser) {
        j();
        this.f614e = eGLConfigChooser;
    }

    public void setEGLContextClientVersion(int i7) {
        j();
        this.f618i = i7;
    }

    public void setEGLContextFactory(f fVar) {
        j();
        this.f615f = fVar;
    }

    public void setEGLWindowSurfaceFactory(g gVar) {
        j();
        this.f616g = gVar;
    }

    public void setGLWrapper(k kVar) {
    }

    public void setPreserveEGLContextOnPause(boolean z7) {
        this.f619j = z7;
    }

    public void setRenderMode(int i7) {
        this.f611b.i(i7);
    }

    public void setRenderer(GLSurfaceView.Renderer renderer) {
        j();
        if (this.f614e == null) {
            this.f614e = new m(true);
        }
        if (this.f615f == null) {
            this.f615f = new d();
        }
        if (this.f616g == null) {
            this.f616g = new e();
        }
        this.f612c = renderer;
        i iVar = new i(this.f610a);
        this.f611b = iVar;
        iVar.start();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i7, int i8, int i9) {
        this.f611b.e(i8, i9);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f611b.l();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f611b.m();
    }

    public void setEGLConfigChooser(boolean z7) {
        setEGLConfigChooser(new m(z7));
    }

    public GLSurfaceViewAPI18(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f610a = new WeakReference(this);
        k();
    }
}
