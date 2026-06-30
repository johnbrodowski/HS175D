package p3;

import android.util.Log;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes.dex */
public class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10051a = 12440;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10052b;

    public g(int i7) {
        this.f10052b = i7;
    }

    @Override // p3.i
    public void a(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
        if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
            return;
        }
        Log.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
        com.hy.syma.arBase.a.p("eglDestroyContex", egl10.eglGetError());
    }

    @Override // p3.i
    public EGLContext b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
        int i7 = this.f10052b;
        int[] iArr = {this.f10051a, i7, 12344};
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        if (i7 == 0) {
            iArr = null;
        }
        return egl10.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, iArr);
    }
}
