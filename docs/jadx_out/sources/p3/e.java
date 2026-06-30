package p3;

import android.opengl.GLSurfaceView;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements GLSurfaceView.EGLConfigChooser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int[] f10043b;

    public e(int i7, int[] iArr) {
        this.f10042a = i7;
        this.f10043b = b(iArr);
    }

    private int[] b(int[] iArr) {
        if (this.f10042a != 2) {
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
        if (!egl10.eglChooseConfig(eGLDisplay, this.f10043b, null, 0, iArr)) {
            throw new IllegalArgumentException("eglChooseConfig failed");
        }
        int i7 = iArr[0];
        if (i7 <= 0) {
            throw new IllegalArgumentException("No configs match configSpec");
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i7];
        if (!egl10.eglChooseConfig(eGLDisplay, this.f10043b, eGLConfigArr, i7, iArr)) {
            throw new IllegalArgumentException("eglChooseConfig#2 failed");
        }
        EGLConfig eGLConfigA = a(egl10, eGLDisplay, eGLConfigArr);
        if (eGLConfigA != null) {
            return eGLConfigA;
        }
        throw new IllegalArgumentException("No config chosen");
    }
}
