package a0;

import f0.r;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class f implements Serializable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static f f44e = new f(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static f f45f = new f(0.0f, 0.0f, 0.0f, 0.0f);
    private static final long serialVersionUID = -7661875440774897168L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f46a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f47b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f48c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f49d;

    public f(float f7, float f8, float f9, float f10) {
        d(f7, f8, f9, f10);
    }

    public f a() {
        return d(0.0f, 0.0f, 0.0f, 1.0f);
    }

    public float b() {
        float f7 = this.f46a;
        float f8 = this.f47b;
        float f9 = (f7 * f7) + (f8 * f8);
        float f10 = this.f48c;
        float f11 = f9 + (f10 * f10);
        float f12 = this.f49d;
        return f11 + (f12 * f12);
    }

    public f c() {
        float fB = b();
        if (fB != 0.0f && !d.a(fB, 1.0f)) {
            float fSqrt = (float) Math.sqrt(fB);
            this.f49d /= fSqrt;
            this.f46a /= fSqrt;
            this.f47b /= fSqrt;
            this.f48c /= fSqrt;
        }
        return this;
    }

    public f d(float f7, float f8, float f9, float f10) {
        this.f46a = f7;
        this.f47b = f8;
        this.f48c = f9;
        this.f49d = f10;
        return this;
    }

    public f e(f fVar) {
        return d(fVar.f46a, fVar.f47b, fVar.f48c, fVar.f49d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return r.b(this.f49d) == r.b(fVar.f49d) && r.b(this.f46a) == r.b(fVar.f46a) && r.b(this.f47b) == r.b(fVar.f47b) && r.b(this.f48c) == r.b(fVar.f48c);
    }

    public f f(i iVar, float f7) {
        return g(iVar.f62a, iVar.f63b, iVar.f64c, f7);
    }

    public f g(float f7, float f8, float f9, float f10) {
        return h(f7, f8, f9, f10 * 0.017453292f);
    }

    public f h(float f7, float f8, float f9, float f10) {
        float fH = i.h(f7, f8, f9);
        if (fH == 0.0f) {
            return a();
        }
        float f11 = 1.0f / fH;
        double d8 = (f10 < 0.0f ? 6.2831855f - ((-f10) % 6.2831855f) : f10 % 6.2831855f) / 2.0f;
        float fSin = (float) Math.sin(d8);
        return d(f7 * f11 * fSin, f8 * f11 * fSin, f11 * f9 * fSin, (float) Math.cos(d8)).c();
    }

    public int hashCode() {
        return ((((((r.b(this.f49d) + 31) * 31) + r.b(this.f46a)) * 31) + r.b(this.f47b)) * 31) + r.b(this.f48c);
    }

    public void i(float[] fArr) {
        float f7 = this.f46a;
        float f8 = f7 * f7;
        float f9 = this.f47b;
        float f10 = f7 * f9;
        float f11 = this.f48c;
        float f12 = f7 * f11;
        float f13 = this.f49d;
        float f14 = f7 * f13;
        float f15 = f9 * f9;
        float f16 = f9 * f11;
        float f17 = f9 * f13;
        float f18 = f11 * f11;
        float f19 = f11 * f13;
        fArr[0] = 1.0f - ((f15 + f18) * 2.0f);
        fArr[4] = (f10 - f19) * 2.0f;
        fArr[8] = (f12 + f17) * 2.0f;
        fArr[12] = 0.0f;
        fArr[1] = (f10 + f19) * 2.0f;
        fArr[5] = 1.0f - ((f18 + f8) * 2.0f);
        fArr[9] = (f16 - f14) * 2.0f;
        fArr[13] = 0.0f;
        fArr[2] = (f12 - f17) * 2.0f;
        fArr[6] = (f16 + f14) * 2.0f;
        fArr[10] = 1.0f - ((f8 + f15) * 2.0f);
        fArr[14] = 0.0f;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
    }

    public String toString() {
        return "[" + this.f46a + "|" + this.f47b + "|" + this.f48c + "|" + this.f49d + "]";
    }

    public f() {
        a();
    }

    public f(f fVar) {
        e(fVar);
    }
}
