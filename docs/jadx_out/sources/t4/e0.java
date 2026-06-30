package t4;

import android.opengl.Matrix;

/* JADX INFO: loaded from: classes.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float[] f10920a = new float[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f10921b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f10922c = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f10923d = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};

    public float[] b() {
        float[] fArr = new float[16];
        Matrix.multiplyMM(fArr, 0, this.f10920a, 0, this.f10922c, 0);
        Matrix.multiplyMM(fArr, 0, this.f10921b, 0, fArr, 0);
        return fArr;
    }

    public void c(float f7, float f8, float f9, float f10, float f11, float f12) {
        Matrix.orthoM(this.f10921b, 0, f7, f8, f9, f10, f11, f12);
    }

    public void d(float f7, float f8, float f9, float f10) {
        Matrix.perspectiveM(this.f10921b, 0, f7, f8, f9, f10);
    }

    public void e() {
        this.f10922c = (float[]) this.f10923d.clone();
    }

    public void f(float f7, float f8, float f9) {
        Matrix.scaleM(this.f10922c, 0, f7, f8, f9);
    }

    public void g(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
        Matrix.setLookAtM(this.f10920a, 0, f7, f8, f9, f10, f11, f12, f13, f14, f15);
    }

    public void h(float f7, float f8, float f9) {
        Matrix.translateM(this.f10922c, 0, f7, f8, f9);
    }

    public void a() {
    }
}
