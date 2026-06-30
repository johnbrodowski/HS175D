package l;

import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes.dex */
public class a implements GLSurfaceView.EGLConfigChooser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f8847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f8848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f8849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f8850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected int f8851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f8852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected int f8853g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f8855i = new int[1];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected final int[] f8854h = {12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};

    public a(int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.f8847a = i7;
        this.f8848b = i8;
        this.f8849c = i9;
        this.f8850d = i10;
        this.f8851e = i11;
        this.f8852f = i12;
        this.f8853g = i13;
    }

    private int b(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i7, int i8) {
        return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i7, this.f8855i) ? this.f8855i[0] : i8;
    }

    public EGLConfig a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
        int i7;
        EGLConfig eGLConfig;
        EGLConfig[] eGLConfigArr2 = eGLConfigArr;
        int length = eGLConfigArr2.length;
        EGLConfig eGLConfig2 = null;
        EGLConfig eGLConfig3 = null;
        EGLConfig eGLConfig4 = null;
        int i8 = 0;
        while (i8 < length) {
            EGLConfig eGLConfig5 = eGLConfigArr2[i8];
            int iB = b(egl10, eGLDisplay, eGLConfig5, 12325, 0);
            int iB2 = b(egl10, eGLDisplay, eGLConfig5, 12326, 0);
            if (iB < this.f8851e || iB2 < this.f8852f) {
                i7 = length;
            } else {
                int iB3 = b(egl10, eGLDisplay, eGLConfig5, 12324, 0);
                int iB4 = b(egl10, eGLDisplay, eGLConfig5, 12323, 0);
                int iB5 = b(egl10, eGLDisplay, eGLConfig5, 12322, 0);
                int iB6 = b(egl10, eGLDisplay, eGLConfig5, 12321, 0);
                if (eGLConfig2 == null && iB3 == 5 && iB4 == 6 && iB5 == 5 && iB6 == 0) {
                    eGLConfig2 = eGLConfig5;
                }
                if (eGLConfig3 == null && iB3 == this.f8847a && iB4 == this.f8848b && iB5 == this.f8849c && iB6 == this.f8850d) {
                    eGLConfig3 = eGLConfig5;
                    if (this.f8853g == 0) {
                        break;
                    }
                }
                i7 = length;
                int iB7 = b(egl10, eGLDisplay, eGLConfig5, 12338, 0);
                EGLConfig eGLConfig6 = eGLConfig2;
                int iB8 = b(egl10, eGLDisplay, eGLConfig5, 12337, 0);
                if (eGLConfig4 == null && iB7 == 1 && iB8 >= this.f8853g && iB3 == this.f8847a && iB4 == this.f8848b && iB5 == this.f8849c && iB6 == this.f8850d) {
                    eGLConfig = eGLConfig3;
                } else {
                    eGLConfig = eGLConfig3;
                    int iB9 = b(egl10, eGLDisplay, eGLConfig5, 12512, 0);
                    int iB10 = b(egl10, eGLDisplay, eGLConfig5, 12513, 0);
                    if (eGLConfig4 == null && iB9 == 1 && iB10 >= this.f8853g && iB3 == this.f8847a && iB4 == this.f8848b && iB5 == this.f8849c && iB6 == this.f8850d) {
                    }
                    eGLConfig3 = eGLConfig;
                    eGLConfig2 = eGLConfig6;
                }
                eGLConfig4 = eGLConfig5;
                eGLConfig3 = eGLConfig;
                eGLConfig2 = eGLConfig6;
            }
            i8++;
            eGLConfigArr2 = eGLConfigArr;
            length = i7;
        }
        return eGLConfig4 != null ? eGLConfig4 : eGLConfig3 != null ? eGLConfig3 : eGLConfig2;
    }

    @Override // android.opengl.GLSurfaceView.EGLConfigChooser
    public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
        int[] iArr = new int[1];
        egl10.eglChooseConfig(eGLDisplay, this.f8854h, null, 0, iArr);
        int i7 = iArr[0];
        if (i7 <= 0) {
            throw new IllegalArgumentException("No configs match configSpec");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i7];
        egl10.eglChooseConfig(eGLDisplay, this.f8854h, eGLConfigArr, i7, iArr);
        return a(egl10, eGLDisplay, eGLConfigArr);
    }
}
