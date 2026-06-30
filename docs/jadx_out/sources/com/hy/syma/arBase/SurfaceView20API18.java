package com.hy.syma.arBase;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.os.SystemClock;
import android.util.Log;
import android.view.KeyEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.badlogic.gdx.backends.android.surfaceview.b;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import p3.i;

/* JADX INFO: loaded from: classes.dex */
public class SurfaceView20API18 extends SurfaceViewAPI18 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static String f5635n = "GL2JNIView";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final com.badlogic.gdx.backends.android.surfaceview.b f5636m;

    class a extends BaseInputConnection {
        a(View view, boolean z7) {
            super(view, z7);
        }

        private void a(int i7) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            super.sendKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 0, i7, 0, 0, -1, 0, 6));
            super.sendKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), jUptimeMillis, 1, i7, 0, 0, -1, 0, 6));
        }

        @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int i7, int i8) {
            if (i7 != 1 || i8 != 0) {
                return super.deleteSurroundingText(i7, i8);
            }
            a(67);
            return true;
        }
    }

    private static class b implements GLSurfaceView.EGLConfigChooser {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static int[] f5638h = {12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f5639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f5640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f5641c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected int f5642d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        protected int f5643e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        protected int f5644f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int[] f5645g = new int[1];

        public b(int i7, int i8, int i9, int i10, int i11, int i12) {
            this.f5639a = i7;
            this.f5640b = i8;
            this.f5641c = i9;
            this.f5642d = i10;
            this.f5643e = i11;
            this.f5644f = i12;
        }

        private int b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i7, int i8) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i7, this.f5645g) ? this.f5645g[0] : i8;
        }

        public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            for (EGLConfig eGLConfig : eGLConfigArr) {
                int iB = b(egl10, eGLDisplay, eGLConfig, 12325, 0);
                int iB2 = b(egl10, eGLDisplay, eGLConfig, 12326, 0);
                if (iB >= this.f5643e && iB2 >= this.f5644f) {
                    int iB3 = b(egl10, eGLDisplay, eGLConfig, 12324, 0);
                    int iB4 = b(egl10, eGLDisplay, eGLConfig, 12323, 0);
                    int iB5 = b(egl10, eGLDisplay, eGLConfig, 12322, 0);
                    int iB6 = b(egl10, eGLDisplay, eGLConfig, 12321, 0);
                    if (iB3 == this.f5639a && iB4 == this.f5640b && iB5 == this.f5641c && iB6 == this.f5642d) {
                        return eGLConfig;
                    }
                }
            }
            return null;
        }

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            egl10.eglChooseConfig(eGLDisplay, f5638h, null, 0, iArr);
            int i7 = iArr[0];
            if (i7 <= 0) {
                throw new IllegalArgumentException("No configs match configSpec");
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i7];
            egl10.eglChooseConfig(eGLDisplay, f5638h, eGLConfigArr, i7, iArr);
            return a(egl10, eGLDisplay, eGLConfigArr);
        }
    }

    static class c implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static int f5646a = 12440;

        c() {
        }

        @Override // p3.i
        public void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            egl10.eglDestroyContext(eGLDisplay, eGLContext);
        }

        @Override // p3.i
        public EGLContext b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            Log.w(SurfaceView20API18.f5635n, "creating OpenGL ES 2.0 context");
            SurfaceView20API18.g("Before eglCreateContext", egl10);
            EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{f5646a, 2, 12344});
            SurfaceView20API18.g("After eglCreateContext", egl10);
            return eGLContextEglCreateContext;
        }
    }

    public SurfaceView20API18(Context context, com.badlogic.gdx.backends.android.surfaceview.b bVar) {
        super(context);
        this.f5636m = bVar;
        h(false, 16, 0);
    }

    static void g(String str, EGL10 egl10) {
        while (true) {
            int iEglGetError = egl10.eglGetError();
            if (iEglGetError == 12288) {
                return;
            } else {
                Log.e(f5635n, String.format("%s: EGL error: 0x%x", str, Integer.valueOf(iEglGetError)));
            }
        }
    }

    private void h(boolean z7, int i7, int i8) {
        if (z7) {
            getHolder().setFormat(-3);
        }
        setEGLContextFactory(new c());
        setEGLConfigChooser(z7 ? new b(8, 8, 8, 8, i7, i8) : new b(5, 6, 5, 0, i7, i8));
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (editorInfo != null) {
            editorInfo.imeOptions |= 268435456;
        }
        return new a(this, false);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i7, int i8) {
        b.a aVarA = this.f5636m.a(i7, i8);
        setMeasuredDimension(aVarA.f666a, aVarA.f667b);
    }

    @Override // com.hy.syma.arBase.SurfaceViewAPI18, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i7, int i8, int i9) {
        super.surfaceChanged(surfaceHolder, i7, i8, i9);
        String str = f5635n;
        StringBuilder sb = new StringBuilder();
        sb.append("holder:");
        sb.append(surfaceHolder == null);
        sb.append(" ");
        sb.append(surfaceHolder.getSurface() == null);
        Log.d(str, sb.toString());
    }
}
