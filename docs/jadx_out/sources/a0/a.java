package a0;

import f0.b0;
import f0.l;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private short[] f27b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f28c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f29d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f26a = new b0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l f30e = new l();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b0 f31f = new b0();

    private int a(int i7) {
        short[] sArr = this.f27b;
        int i8 = sArr[i(i7)] * 2;
        int i9 = sArr[i7] * 2;
        int i10 = sArr[h(i7)] * 2;
        float[] fArr = this.f28c;
        return b(fArr[i8], fArr[i8 + 1], fArr[i9], fArr[i9 + 1], fArr[i10], fArr[i10 + 1]);
    }

    private static int b(float f7, float f8, float f9, float f10, float f11, float f12) {
        return (int) Math.signum((f7 * (f12 - f10)) + (f9 * (f8 - f12)) + (f11 * (f10 - f8)));
    }

    private void e(int i7) {
        short[] sArr = this.f27b;
        b0 b0Var = this.f31f;
        b0Var.a(sArr[i(i7)]);
        b0Var.a(sArr[i7]);
        b0Var.a(sArr[h(i7)]);
        this.f26a.d(i7);
        this.f30e.d(i7);
        this.f29d--;
    }

    private int f() {
        int i7 = this.f29d;
        for (int i8 = 0; i8 < i7; i8++) {
            if (g(i8)) {
                return i8;
            }
        }
        int[] iArr = this.f30e.f7911a;
        for (int i9 = 0; i9 < i7; i9++) {
            if (iArr[i9] != -1) {
                return i9;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean g(int i7) {
        int i8;
        int[] iArr = this.f30e.f7911a;
        if (iArr[i7] == -1) {
            return false;
        }
        int i9 = i(i7);
        int iH = h(i7);
        short[] sArr = this.f27b;
        int i10 = sArr[i9] * 2;
        int i11 = sArr[i7] * 2;
        int i12 = sArr[iH] * 2;
        float[] fArr = this.f28c;
        float f7 = fArr[i10];
        int i13 = 1;
        float f8 = fArr[i10 + 1];
        float f9 = fArr[i11];
        float f10 = fArr[i11 + 1];
        float f11 = fArr[i12];
        float f12 = fArr[i12 + 1];
        int iH2 = h(iH);
        while (iH2 != i9) {
            if (iArr[iH2] != i13) {
                int i14 = sArr[iH2] * 2;
                float f13 = fArr[i14];
                float f14 = fArr[i14 + i13];
                i8 = i13;
                if (b(f11, f12, f7, f8, f13, f14) >= 0 && b(f7, f8, f9, f10, f13, f14) >= 0 && b(f9, f10, f11, f12, f13, f14) >= 0) {
                    return false;
                }
            } else {
                i8 = i13;
            }
            iH2 = h(iH2);
            i13 = i8;
        }
        return i13;
    }

    private int h(int i7) {
        return (i7 + 1) % this.f29d;
    }

    private int i(int i7) {
        if (i7 == 0) {
            i7 = this.f29d;
        }
        return i7 - 1;
    }

    private void j() {
        int i7;
        int[] iArr = this.f30e.f7911a;
        while (true) {
            i7 = this.f29d;
            int i8 = 0;
            if (i7 <= 3) {
                break;
            }
            int iF = f();
            e(iF);
            int i9 = i(iF);
            if (iF != this.f29d) {
                i8 = iF;
            }
            iArr[i9] = a(i9);
            iArr[i8] = a(i8);
        }
        if (i7 == 3) {
            b0 b0Var = this.f31f;
            short[] sArr = this.f27b;
            b0Var.a(sArr[0]);
            b0Var.a(sArr[1]);
            b0Var.a(sArr[2]);
        }
    }

    public b0 c(float[] fArr) {
        return d(fArr, 0, fArr.length);
    }

    public b0 d(float[] fArr, int i7, int i8) {
        this.f28c = fArr;
        int i9 = i8 / 2;
        this.f29d = i9;
        int i10 = i7 / 2;
        b0 b0Var = this.f26a;
        b0Var.b();
        b0Var.c(i9);
        b0Var.f7866b = i9;
        short[] sArr = b0Var.f7865a;
        this.f27b = sArr;
        if (c.a(fArr, i7, i8)) {
            for (short s7 = 0; s7 < i9; s7 = (short) (s7 + 1)) {
                sArr[s7] = (short) (i10 + s7);
            }
        } else {
            int i11 = i9 - 1;
            for (int i12 = 0; i12 < i9; i12++) {
                sArr[i12] = (short) ((i10 + i11) - i12);
            }
        }
        l lVar = this.f30e;
        lVar.b();
        lVar.c(i9);
        for (int i13 = 0; i13 < i9; i13++) {
            lVar.a(a(i13));
        }
        b0 b0Var2 = this.f31f;
        b0Var2.b();
        b0Var2.c(Math.max(0, i9 - 2) * 3);
        j();
        return b0Var2;
    }
}
