package p3;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes.dex */
public class f extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f10044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f10045d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f10046e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f10047f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f10048g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f10049h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f10050i;

    public f(int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        super(i7, new int[]{12324, i8, 12323, i9, 12322, i10, 12321, i11, 12325, i12, 12326, i13, 12344});
        this.f10044c = new int[1];
        this.f10045d = i8;
        this.f10046e = i9;
        this.f10047f = i10;
        this.f10048g = i11;
        this.f10049h = i12;
        this.f10050i = i13;
    }

    private int c(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i7, int i8) {
        return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i7, this.f10044c) ? this.f10044c[0] : i8;
    }

    @Override // p3.e
    public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
        for (EGLConfig eGLConfig : eGLConfigArr) {
            int iC = c(egl10, eGLDisplay, eGLConfig, 12325, 0);
            int iC2 = c(egl10, eGLDisplay, eGLConfig, 12326, 0);
            if (iC >= this.f10049h && iC2 >= this.f10050i) {
                int iC3 = c(egl10, eGLDisplay, eGLConfig, 12324, 0);
                int iC4 = c(egl10, eGLDisplay, eGLConfig, 12323, 0);
                int iC5 = c(egl10, eGLDisplay, eGLConfig, 12322, 0);
                int iC6 = c(egl10, eGLDisplay, eGLConfig, 12321, 0);
                if (iC3 == this.f10045d && iC4 == this.f10046e && iC5 == this.f10047f && iC6 == this.f10048g) {
                    return eGLConfig;
                }
            }
        }
        return null;
    }
}
