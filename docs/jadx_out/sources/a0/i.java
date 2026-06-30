package a0;

import com.badlogic.gdx.math.Matrix4;
import f0.r;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class i implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f57d = new i(1.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f58e = new i(0.0f, 1.0f, 0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f59f = new i(0.0f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f60g = new i(0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Matrix4 f61h = new Matrix4();
    private static final long serialVersionUID = 3840054589595372522L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f62a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f63b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f64c;

    public i() {
    }

    public static float h(float f7, float f8, float f9) {
        return (float) Math.sqrt((f7 * f7) + (f8 * f8) + (f9 * f9));
    }

    public i a(float f7, float f8, float f9) {
        return n(this.f62a + f7, this.f63b + f8, this.f64c + f9);
    }

    public i b(i iVar) {
        return a(iVar.f62a, iVar.f63b, iVar.f64c);
    }

    public i c(float f7, float f8, float f9) {
        float f10 = this.f63b;
        float f11 = this.f64c;
        float f12 = (f10 * f9) - (f11 * f8);
        float f13 = this.f62a;
        return n(f12, (f11 * f7) - (f9 * f13), (f13 * f8) - (f10 * f7));
    }

    public i d(i iVar) {
        float f7 = this.f63b;
        float f8 = iVar.f64c;
        float f9 = this.f64c;
        float f10 = iVar.f63b;
        float f11 = (f7 * f8) - (f9 * f10);
        float f12 = iVar.f62a;
        float f13 = this.f62a;
        return n(f11, (f9 * f12) - (f8 * f13), (f13 * f10) - (f7 * f12));
    }

    public float e(i iVar) {
        return (this.f62a * iVar.f62a) + (this.f63b * iVar.f63b) + (this.f64c * iVar.f64c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return r.a(this.f62a) == r.a(iVar.f62a) && r.a(this.f63b) == r.a(iVar.f63b) && r.a(this.f64c) == r.a(iVar.f64c);
    }

    public boolean f() {
        return this.f62a == 0.0f && this.f63b == 0.0f && this.f64c == 0.0f;
    }

    public float g() {
        float f7 = this.f62a;
        float f8 = this.f63b;
        float f9 = (f7 * f7) + (f8 * f8);
        float f10 = this.f64c;
        return (float) Math.sqrt(f9 + (f10 * f10));
    }

    public int hashCode() {
        return ((((r.a(this.f62a) + 31) * 31) + r.a(this.f63b)) * 31) + r.a(this.f64c);
    }

    public float i() {
        float f7 = this.f62a;
        float f8 = this.f63b;
        float f9 = (f7 * f7) + (f8 * f8);
        float f10 = this.f64c;
        return f9 + (f10 * f10);
    }

    public i j(Matrix4 matrix4) {
        float[] fArr = matrix4.f712a;
        float f7 = this.f62a;
        float f8 = fArr[0] * f7;
        float f9 = this.f63b;
        float f10 = f8 + (fArr[4] * f9);
        float f11 = this.f64c;
        return n(f10 + (fArr[8] * f11) + fArr[12], (fArr[1] * f7) + (fArr[5] * f9) + (fArr[9] * f11) + fArr[13], (f7 * fArr[2]) + (f9 * fArr[6]) + (f11 * fArr[10]) + fArr[14]);
    }

    public i k() {
        float fI = i();
        return (fI == 0.0f || fI == 1.0f) ? this : m(1.0f / ((float) Math.sqrt(fI)));
    }

    public i l(i iVar, float f7) {
        Matrix4 matrix4 = f61h;
        matrix4.p(iVar, f7);
        return j(matrix4);
    }

    public i m(float f7) {
        return n(this.f62a * f7, this.f63b * f7, this.f64c * f7);
    }

    public i n(float f7, float f8, float f9) {
        this.f62a = f7;
        this.f63b = f8;
        this.f64c = f9;
        return this;
    }

    public i o(i iVar) {
        return n(iVar.f62a, iVar.f63b, iVar.f64c);
    }

    public i p(float f7, float f8, float f9) {
        return n(this.f62a - f7, this.f63b - f8, this.f64c - f9);
    }

    public i q(i iVar) {
        return p(iVar.f62a, iVar.f63b, iVar.f64c);
    }

    public String toString() {
        return "(" + this.f62a + "," + this.f63b + "," + this.f64c + ")";
    }

    public i(float f7, float f8, float f9) {
        n(f7, f8, f9);
    }

    public i(i iVar) {
        o(iVar);
    }
}
