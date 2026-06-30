package com.google.android.material.bottomappbar;

import v2.f;
import v2.o;

/* JADX INFO: loaded from: classes.dex */
public class a extends f implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f1606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f1607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f1608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f1609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f1610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f1611f = -1.0f;

    public a(float f7, float f8, float f9) {
        this.f1607b = f7;
        this.f1606a = f8;
        i(f9);
        this.f1610e = 0.0f;
    }

    @Override // v2.f
    public void b(float f7, float f8, float f9, o oVar) {
        float f10;
        float f11;
        float f12 = this.f1608c;
        if (f12 == 0.0f) {
            oVar.m(f7, 0.0f);
            return;
        }
        float f13 = ((this.f1607b * 2.0f) + f12) / 2.0f;
        float f14 = f9 * this.f1606a;
        float f15 = f8 + this.f1610e;
        float f16 = (this.f1609d * f9) + ((1.0f - f9) * f13);
        if (f16 / f13 >= 1.0f) {
            oVar.m(f7, 0.0f);
            return;
        }
        float f17 = this.f1611f;
        float f18 = f17 * f9;
        boolean z7 = f17 == -1.0f || Math.abs((f17 * 2.0f) - f12) < 0.1f;
        if (z7) {
            f10 = f16;
            f11 = 0.0f;
        } else {
            f11 = 1.75f;
            f10 = 0.0f;
        }
        float f19 = f13 + f14;
        float f20 = f10 + f14;
        float fSqrt = (float) Math.sqrt((f19 * f19) - (f20 * f20));
        float f21 = f15 - fSqrt;
        float f22 = f15 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f20));
        float f23 = (90.0f - degrees) + f11;
        oVar.m(f21, 0.0f);
        float f24 = f14 * 2.0f;
        oVar.a(f21 - f14, 0.0f, f21 + f14, f24, 270.0f, degrees);
        if (z7) {
            oVar.a(f15 - f13, (-f13) - f10, f15 + f13, f13 - f10, 180.0f - f23, (f23 * 2.0f) - 180.0f);
        } else {
            float f25 = this.f1607b;
            float f26 = f18 * 2.0f;
            float f27 = f15 - f13;
            oVar.a(f27, -(f18 + f25), f27 + f25 + f26, f25 + f18, 180.0f - f23, ((f23 * 2.0f) - 180.0f) / 2.0f);
            float f28 = f15 + f13;
            float f29 = this.f1607b;
            oVar.m(f28 - ((f29 / 2.0f) + f18), f29 + f18);
            float f30 = this.f1607b;
            oVar.a(f28 - (f26 + f30), -(f18 + f30), f28, f30 + f18, 90.0f, f23 - 90.0f);
        }
        oVar.a(f22 - f14, 0.0f, f22 + f14, f24, 270.0f - degrees, degrees);
        oVar.m(f7, 0.0f);
    }

    float c() {
        return this.f1609d;
    }

    public float d() {
        return this.f1611f;
    }

    float e() {
        return this.f1607b;
    }

    float f() {
        return this.f1606a;
    }

    public float g() {
        return this.f1608c;
    }

    public float h() {
        return this.f1610e;
    }

    void i(float f7) {
        if (f7 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f1609d = f7;
    }

    public void j(float f7) {
        this.f1611f = f7;
    }

    void k(float f7) {
        this.f1607b = f7;
    }

    void l(float f7) {
        this.f1606a = f7;
    }

    public void m(float f7) {
        this.f1608c = f7;
    }

    void n(float f7) {
        this.f1610e = f7;
    }
}
