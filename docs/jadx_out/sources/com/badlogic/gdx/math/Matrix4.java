package com.badlogic.gdx.math;

import a0.f;
import a0.i;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class Matrix4 implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float[] f701b = new float[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static f f702c = new f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static f f703d = new f();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final i f704e = new i();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final i f705f = new i();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final i f706g = new i();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final i f707h = new i();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final Matrix4 f708i = new Matrix4();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final i f709j = new i();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final i f710k = new i();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final i f711l = new i();
    private static final long serialVersionUID = -2717655254359579617L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f712a;

    public Matrix4() {
        float[] fArr = new float[16];
        this.f712a = fArr;
        fArr[0] = 1.0f;
        fArr[5] = 1.0f;
        fArr[10] = 1.0f;
        fArr[15] = 1.0f;
    }

    public static native boolean inv(float[] fArr);

    public static native void mul(float[] fArr, float[] fArr2);

    public static native void prj(float[] fArr, float[] fArr2, int i7, int i8, int i9);

    public Matrix4 a() {
        float[] fArr = this.f712a;
        fArr[0] = 1.0f;
        fArr[4] = 0.0f;
        fArr[8] = 0.0f;
        fArr[12] = 0.0f;
        fArr[1] = 0.0f;
        fArr[5] = 1.0f;
        fArr[9] = 0.0f;
        fArr[13] = 0.0f;
        fArr[2] = 0.0f;
        fArr[6] = 0.0f;
        fArr[10] = 1.0f;
        fArr[14] = 0.0f;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
        return this;
    }

    public Matrix4 b() {
        float[] fArr = this.f712a;
        float f7 = fArr[3];
        float f8 = fArr[6];
        float f9 = fArr[9];
        float f10 = fArr[12];
        float f11 = fArr[2];
        float f12 = fArr[7];
        float f13 = fArr[5];
        float f14 = fArr[10];
        float f15 = fArr[1];
        float f16 = fArr[11];
        float f17 = fArr[8];
        float f18 = fArr[13];
        float f19 = fArr[4];
        float f20 = fArr[0];
        float f21 = fArr[14];
        float f22 = fArr[15];
        float f23 = (((((((((((((((((((((((((f7 * f8) * f9) * f10) - (((f11 * f12) * f9) * f10)) - (((f7 * f13) * f14) * f10)) + (((f15 * f12) * f14) * f10)) + (((f11 * f13) * f16) * f10)) - (((f15 * f8) * f16) * f10)) - (((f7 * f8) * f17) * f18)) + (((f11 * f12) * f17) * f18)) + (((f7 * f19) * f14) * f18)) - (((f20 * f12) * f14) * f18)) - (((f11 * f19) * f16) * f18)) + (((f20 * f8) * f16) * f18)) + (((f7 * f13) * f17) * f21)) - (((f15 * f12) * f17) * f21)) - (((f7 * f19) * f9) * f21)) + (((f20 * f12) * f9) * f21)) + (((f15 * f19) * f16) * f21)) - (((f20 * f13) * f16) * f21)) - (((f11 * f13) * f17) * f22)) + (((f15 * f8) * f17) * f22)) + (((f11 * f19) * f9) * f22)) - (((f20 * f8) * f9) * f22)) - (((f15 * f19) * f14) * f22)) + (f20 * f13 * f14 * f22);
        if (f23 == 0.0f) {
            throw new RuntimeException("non-invertible matrix");
        }
        float f24 = 1.0f / f23;
        float[] fArr2 = f701b;
        float f25 = ((((((f9 * f21) * f12) - ((f18 * f14) * f12)) + ((f18 * f8) * f16)) - ((f13 * f21) * f16)) - ((f9 * f8) * f22)) + (f13 * f14 * f22);
        fArr2[0] = f25;
        float f26 = ((((((f10 * f14) * f12) - ((f17 * f21) * f12)) - ((f10 * f8) * f16)) + ((f19 * f21) * f16)) + ((f17 * f8) * f22)) - ((f19 * f14) * f22);
        fArr2[4] = f26;
        float f27 = fArr[4];
        float f28 = ((((((f17 * f18) * f12) - ((f10 * f9) * f12)) + ((f10 * f13) * f16)) - ((f27 * f18) * f16)) - ((f17 * f13) * f22)) + (f27 * f9 * f22);
        fArr2[8] = f28;
        float f29 = fArr[8];
        float f30 = ((((((f10 * f9) * f8) - ((f29 * f18) * f8)) - ((f10 * f13) * f14)) + ((f27 * f18) * f14)) + ((f13 * f29) * f21)) - ((f27 * f9) * f21);
        fArr2[12] = f30;
        float f31 = ((((((f18 * f14) * f7) - ((f9 * f21) * f7)) - ((f18 * f11) * f16)) + ((f15 * f21) * f16)) + ((f9 * f11) * f22)) - ((f15 * f14) * f22);
        fArr2[1] = f31;
        float f32 = fArr[12];
        float f33 = fArr[0];
        float f34 = ((((((f29 * f21) * f7) - ((f32 * f14) * f7)) + ((f32 * f11) * f16)) - ((f33 * f21) * f16)) - ((f29 * f11) * f22)) + (f33 * f14 * f22);
        fArr2[5] = f34;
        float f35 = fArr[1];
        float f36 = ((((((f32 * f9) * f7) - ((f29 * f18) * f7)) - ((f32 * f35) * f16)) + ((f33 * f18) * f16)) + ((f29 * f35) * f22)) - ((f9 * f33) * f22);
        fArr2[9] = f36;
        float f37 = fArr[9];
        float f38 = ((((((f29 * f18) * f11) - ((f32 * f37) * f11)) + ((f32 * f35) * f14)) - ((f18 * f33) * f14)) - ((f29 * f35) * f21)) + (f33 * f37 * f21);
        fArr2[13] = f38;
        float f39 = fArr[5];
        float f40 = fArr[13];
        float f41 = ((((((f39 * f21) * f7) - ((f40 * f8) * f7)) + ((f40 * f11) * f12)) - ((f35 * f21) * f12)) - ((f11 * f39) * f22)) + (f35 * f8 * f22);
        fArr2[2] = f41;
        float f42 = fArr[2];
        float f43 = ((((((f32 * f8) * f7) - ((f27 * f21) * f7)) - ((f32 * f42) * f12)) + ((f33 * f21) * f12)) + ((f27 * f42) * f22)) - ((f8 * f33) * f22);
        fArr2[6] = f43;
        float f44 = ((((((f27 * f40) * f7) - ((f32 * f39) * f7)) + ((f32 * f35) * f12)) - ((f33 * f40) * f12)) - ((f27 * f35) * f22)) + (f33 * f39 * f22);
        fArr2[10] = f44;
        float f45 = fArr[6];
        float f46 = ((((((f32 * f39) * f42) - ((f27 * f40) * f42)) - ((f32 * f35) * f45)) + ((f40 * f33) * f45)) + ((f27 * f35) * f21)) - ((f33 * f39) * f21);
        fArr2[14] = f46;
        float f47 = fArr[10];
        float f48 = ((((((f37 * f45) * f7) - ((f39 * f47) * f7)) - ((f37 * f42) * f12)) + ((f35 * f47) * f12)) + ((f39 * f42) * f16)) - ((f35 * f45) * f16);
        fArr2[3] = f48;
        float f49 = fArr[3];
        float f50 = ((((((f27 * f47) * f49) - ((f29 * f45) * f49)) + ((f29 * f42) * f12)) - ((f33 * f47) * f12)) - ((f27 * f42) * f16)) + (f33 * f45 * f16);
        fArr2[7] = f50;
        float f51 = fArr[7];
        float f52 = ((((((f29 * f39) * f49) - ((f27 * f37) * f49)) - ((f29 * f35) * f51)) + ((f33 * f37) * f51)) + ((f27 * f35) * f16)) - ((f33 * f39) * f16);
        fArr2[11] = f52;
        float f53 = ((((((f27 * f37) * f42) - ((f29 * f39) * f42)) + ((f29 * f35) * f45)) - ((f37 * f33) * f45)) - ((f27 * f35) * f47)) + (f33 * f39 * f47);
        fArr2[15] = f53;
        fArr[0] = f25 * f24;
        fArr[4] = f26 * f24;
        fArr[8] = f28 * f24;
        fArr[12] = f30 * f24;
        fArr[1] = f31 * f24;
        fArr[5] = f34 * f24;
        fArr[9] = f36 * f24;
        fArr[13] = f38 * f24;
        fArr[2] = f41 * f24;
        fArr[6] = f43 * f24;
        fArr[10] = f44 * f24;
        fArr[14] = f46 * f24;
        fArr[3] = f48 * f24;
        fArr[7] = f50 * f24;
        fArr[11] = f52 * f24;
        fArr[15] = f53 * f24;
        return this;
    }

    public Matrix4 c(Matrix4 matrix4) {
        mul(this.f712a, matrix4.f712a);
        return this;
    }

    public Matrix4 d(f fVar) {
        float[] fArr = f701b;
        fVar.i(fArr);
        mul(this.f712a, fArr);
        return this;
    }

    public Matrix4 e(float f7, float f8, float f9) {
        float[] fArr = f701b;
        fArr[0] = f7;
        fArr[4] = 0.0f;
        fArr[8] = 0.0f;
        fArr[12] = 0.0f;
        fArr[1] = 0.0f;
        fArr[5] = f8;
        fArr[9] = 0.0f;
        fArr[13] = 0.0f;
        fArr[2] = 0.0f;
        fArr[6] = 0.0f;
        fArr[10] = f9;
        fArr[14] = 0.0f;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
        mul(this.f712a, fArr);
        return this;
    }

    public Matrix4 f(float f7, float f8, float f9, float f10) {
        return g(0.0f, 0.0f, 0.0f, f7, f8, f9, f10);
    }

    public Matrix4 g(float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        float f14 = f10 * 2.0f;
        float f15 = f11 * 2.0f;
        float f16 = 2.0f * f12;
        float f17 = f13 * f14;
        float f18 = f13 * f15;
        float f19 = f13 * f16;
        float f20 = f14 * f10;
        float f21 = f10 * f15;
        float f22 = f10 * f16;
        float f23 = f15 * f11;
        float f24 = f11 * f16;
        float f25 = f16 * f12;
        float[] fArr = this.f712a;
        fArr[0] = 1.0f - (f23 + f25);
        fArr[4] = f21 - f19;
        fArr[8] = f22 + f18;
        fArr[12] = f7;
        fArr[1] = f21 + f19;
        fArr[5] = 1.0f - (f25 + f20);
        fArr[9] = f24 - f17;
        fArr[13] = f8;
        fArr[2] = f22 - f18;
        fArr[6] = f24 + f17;
        fArr[10] = 1.0f - (f20 + f23);
        fArr[14] = f9;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
        return this;
    }

    public Matrix4 h(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        float f17 = f10 * 2.0f;
        float f18 = f11 * 2.0f;
        float f19 = 2.0f * f12;
        float f20 = f13 * f17;
        float f21 = f13 * f18;
        float f22 = f13 * f19;
        float f23 = f17 * f10;
        float f24 = f10 * f18;
        float f25 = f10 * f19;
        float f26 = f18 * f11;
        float f27 = f11 * f19;
        float f28 = f19 * f12;
        float[] fArr = this.f712a;
        fArr[0] = (1.0f - (f26 + f28)) * f14;
        fArr[4] = (f24 - f22) * f15;
        fArr[8] = (f25 + f21) * f16;
        fArr[12] = f7;
        fArr[1] = f14 * (f24 + f22);
        fArr[5] = (1.0f - (f28 + f23)) * f15;
        fArr[9] = (f27 - f20) * f16;
        fArr[13] = f8;
        fArr[2] = f14 * (f25 - f21);
        fArr[6] = f15 * (f27 + f20);
        fArr[10] = (1.0f - (f23 + f26)) * f16;
        fArr[14] = f9;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
        return this;
    }

    public Matrix4 i(f fVar) {
        return f(fVar.f46a, fVar.f47b, fVar.f48c, fVar.f49d);
    }

    public Matrix4 j(i iVar, f fVar, i iVar2) {
        return h(iVar.f62a, iVar.f63b, iVar.f64c, fVar.f46a, fVar.f47b, fVar.f48c, fVar.f49d, iVar2.f62a, iVar2.f63b, iVar2.f64c);
    }

    public Matrix4 k(Matrix4 matrix4) {
        return l(matrix4.f712a);
    }

    public Matrix4 l(float[] fArr) {
        float[] fArr2 = this.f712a;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        return this;
    }

    public Matrix4 m(i iVar, i iVar2) {
        i iVar3 = f704e;
        iVar3.o(iVar).k();
        i iVar4 = f705f;
        iVar4.o(iVar).k();
        iVar4.d(iVar2).k();
        i iVar5 = f706g;
        iVar5.o(iVar4).d(iVar3).k();
        a();
        float[] fArr = this.f712a;
        fArr[0] = iVar4.f62a;
        fArr[4] = iVar4.f63b;
        fArr[8] = iVar4.f64c;
        fArr[1] = iVar5.f62a;
        fArr[5] = iVar5.f63b;
        fArr[9] = iVar5.f64c;
        fArr[2] = -iVar3.f62a;
        fArr[6] = -iVar3.f63b;
        fArr[10] = -iVar3.f64c;
        return this;
    }

    public Matrix4 n(i iVar, i iVar2, i iVar3) {
        i iVar4 = f707h;
        iVar4.o(iVar2).q(iVar);
        m(iVar4, iVar3);
        c(f708i.q(-iVar.f62a, -iVar.f63b, -iVar.f64c));
        return this;
    }

    public Matrix4 o(float f7, float f8, float f9, float f10) {
        a();
        float fTan = (float) (1.0d / Math.tan((((double) f9) * 0.017453292519943295d) / 2.0d));
        float f11 = f7 - f8;
        float f12 = (f8 + f7) / f11;
        float f13 = ((f8 * 2.0f) * f7) / f11;
        float[] fArr = this.f712a;
        fArr[0] = fTan / f10;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = fTan;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = f12;
        fArr[11] = -1.0f;
        fArr[12] = 0.0f;
        fArr[13] = 0.0f;
        fArr[14] = f13;
        fArr[15] = 0.0f;
        return this;
    }

    public Matrix4 p(i iVar, float f7) {
        if (f7 != 0.0f) {
            return i(f702c.f(iVar, f7));
        }
        a();
        return this;
    }

    public Matrix4 q(float f7, float f8, float f9) {
        a();
        float[] fArr = this.f712a;
        fArr[12] = f7;
        fArr[13] = f8;
        fArr[14] = f9;
        return this;
    }

    public Matrix4 r(float f7, float f8, float f9) {
        float[] fArr = f701b;
        fArr[0] = 1.0f;
        fArr[4] = 0.0f;
        fArr[8] = 0.0f;
        fArr[12] = f7;
        fArr[1] = 0.0f;
        fArr[5] = 1.0f;
        fArr[9] = 0.0f;
        fArr[13] = f8;
        fArr[2] = 0.0f;
        fArr[6] = 0.0f;
        fArr[10] = 1.0f;
        fArr[14] = f9;
        fArr[3] = 0.0f;
        fArr[7] = 0.0f;
        fArr[11] = 0.0f;
        fArr[15] = 1.0f;
        mul(this.f712a, fArr);
        return this;
    }

    public String toString() {
        return "[" + this.f712a[0] + "|" + this.f712a[4] + "|" + this.f712a[8] + "|" + this.f712a[12] + "]\n[" + this.f712a[1] + "|" + this.f712a[5] + "|" + this.f712a[9] + "|" + this.f712a[13] + "]\n[" + this.f712a[2] + "|" + this.f712a[6] + "|" + this.f712a[10] + "|" + this.f712a[14] + "]\n[" + this.f712a[3] + "|" + this.f712a[7] + "|" + this.f712a[11] + "|" + this.f712a[15] + "]\n";
    }

    public Matrix4(Matrix4 matrix4) {
        this.f712a = new float[16];
        k(matrix4);
    }
}
