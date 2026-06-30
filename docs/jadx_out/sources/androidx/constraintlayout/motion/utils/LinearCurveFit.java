package androidx.constraintlayout.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class LinearCurveFit extends CurveFit {
    private static final String TAG = "LinearCurveFit";
    private double[] mT;
    private double mTotalLength;
    private double[][] mY;

    public LinearCurveFit(double[] dArr, double[][] dArr2) {
        this.mTotalLength = Double.NaN;
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.mT = dArr;
        this.mY = dArr2;
        if (length2 <= 2) {
            return;
        }
        int i7 = 0;
        double d8 = 0.0d;
        while (true) {
            double d9 = d8;
            if (i7 >= dArr.length) {
                this.mTotalLength = 0.0d;
                return;
            }
            double d10 = dArr2[i7][0];
            if (i7 > 0) {
                Math.hypot(d10 - d8, d10 - d9);
            }
            i7++;
            d8 = d10;
        }
    }

    private double getLength2D(double d8) {
        if (Double.isNaN(this.mTotalLength)) {
            return 0.0d;
        }
        double[] dArr = this.mT;
        int length = dArr.length;
        if (d8 <= dArr[0]) {
            return 0.0d;
        }
        int i7 = length - 1;
        if (d8 >= dArr[i7]) {
            return this.mTotalLength;
        }
        double dHypot = 0.0d;
        double d9 = 0.0d;
        double d10 = 0.0d;
        int i8 = 0;
        while (i8 < i7) {
            double[] dArr2 = this.mY[i8];
            double d11 = dArr2[0];
            double d12 = dArr2[1];
            if (i8 > 0) {
                dHypot += Math.hypot(d11 - d9, d12 - d10);
            }
            double[] dArr3 = this.mT;
            double d13 = dArr3[i8];
            if (d8 == d13) {
                return dHypot;
            }
            int i9 = i8 + 1;
            double d14 = dArr3[i9];
            if (d8 < d14) {
                double d15 = (d8 - d13) / (d14 - d13);
                double[][] dArr4 = this.mY;
                double[] dArr5 = dArr4[i8];
                double d16 = dArr5[0];
                double[] dArr6 = dArr4[i9];
                double d17 = 1.0d - d15;
                return dHypot + Math.hypot(d12 - ((dArr5[1] * d17) + (dArr6[1] * d15)), d11 - ((d16 * d17) + (dArr6[0] * d15)));
            }
            i8 = i9;
            d9 = d11;
            d10 = d12;
        }
        return 0.0d;
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public void getPos(double d8, double[] dArr) {
        double[] dArr2 = this.mT;
        int length = dArr2.length;
        int i7 = 0;
        int length2 = this.mY[0].length;
        if (d8 <= dArr2[0]) {
            for (int i8 = 0; i8 < length2; i8++) {
                dArr[i8] = this.mY[0][i8];
            }
            return;
        }
        int i9 = length - 1;
        if (d8 >= dArr2[i9]) {
            while (i7 < length2) {
                dArr[i7] = this.mY[i9][i7];
                i7++;
            }
            return;
        }
        int i10 = 0;
        while (i10 < i9) {
            if (d8 == this.mT[i10]) {
                for (int i11 = 0; i11 < length2; i11++) {
                    dArr[i11] = this.mY[i10][i11];
                }
            }
            double[] dArr3 = this.mT;
            int i12 = i10 + 1;
            double d9 = dArr3[i12];
            if (d8 < d9) {
                double d10 = dArr3[i10];
                double d11 = (d8 - d10) / (d9 - d10);
                while (i7 < length2) {
                    double[][] dArr4 = this.mY;
                    dArr[i7] = (dArr4[i10][i7] * (1.0d - d11)) + (dArr4[i12][i7] * d11);
                    i7++;
                }
                return;
            }
            i10 = i12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000f A[PHI: r4
  0x000f: PHI (r4v5 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.motion.utils.CurveFit
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void getSlope(double r13, double[] r15) {
        /*
            r12 = this;
            double[] r0 = r12.mT
            int r1 = r0.length
            double[][] r2 = r12.mY
            r3 = 0
            r2 = r2[r3]
            int r2 = r2.length
            r4 = r0[r3]
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r6 > 0) goto L11
        Lf:
            r13 = r4
            goto L1a
        L11:
            int r4 = r1 + (-1)
            r4 = r0[r4]
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r0 < 0) goto L1a
            goto Lf
        L1a:
            r0 = r3
        L1b:
            int r4 = r1 + (-1)
            if (r0 >= r4) goto L41
            double[] r4 = r12.mT
            int r5 = r0 + 1
            r6 = r4[r5]
            int r8 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r8 > 0) goto L3f
            r13 = r4[r0]
            double r6 = r6 - r13
        L2c:
            if (r3 >= r2) goto L41
            double[][] r13 = r12.mY
            r14 = r13[r0]
            r8 = r14[r3]
            r13 = r13[r5]
            r10 = r13[r3]
            double r10 = r10 - r8
            double r10 = r10 / r6
            r15[r3] = r10
            int r3 = r3 + 1
            goto L2c
        L3f:
            r0 = r5
            goto L1b
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.utils.LinearCurveFit.getSlope(double, double[]):void");
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public double[] getTimePoints() {
        return this.mT;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000a A[PHI: r3
  0x000a: PHI (r3v4 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.motion.utils.CurveFit
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public double getSlope(double r8, int r10) {
        /*
            r7 = this;
            double[] r0 = r7.mT
            int r1 = r0.length
            r2 = 0
            r3 = r0[r2]
            int r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r5 >= 0) goto Lc
        La:
            r8 = r3
            goto L15
        Lc:
            int r3 = r1 + (-1)
            r3 = r0[r3]
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 < 0) goto L15
            goto La
        L15:
            int r0 = r1 + (-1)
            if (r2 >= r0) goto L35
            double[] r0 = r7.mT
            int r3 = r2 + 1
            r4 = r0[r3]
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 > 0) goto L33
            r8 = r0[r2]
            double r4 = r4 - r8
            double[][] r8 = r7.mY
            r9 = r8[r2]
            r0 = r9[r10]
            r8 = r8[r3]
            r9 = r8[r10]
            double r9 = r9 - r0
            double r9 = r9 / r4
            return r9
        L33:
            r2 = r3
            goto L15
        L35:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.utils.LinearCurveFit.getSlope(double, int):double");
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public void getPos(double d8, float[] fArr) {
        double[] dArr = this.mT;
        int length = dArr.length;
        int i7 = 0;
        int length2 = this.mY[0].length;
        if (d8 <= dArr[0]) {
            for (int i8 = 0; i8 < length2; i8++) {
                fArr[i8] = (float) this.mY[0][i8];
            }
            return;
        }
        int i9 = length - 1;
        if (d8 >= dArr[i9]) {
            while (i7 < length2) {
                fArr[i7] = (float) this.mY[i9][i7];
                i7++;
            }
            return;
        }
        int i10 = 0;
        while (i10 < i9) {
            if (d8 == this.mT[i10]) {
                for (int i11 = 0; i11 < length2; i11++) {
                    fArr[i11] = (float) this.mY[i10][i11];
                }
            }
            double[] dArr2 = this.mT;
            int i12 = i10 + 1;
            double d9 = dArr2[i12];
            if (d8 < d9) {
                double d10 = dArr2[i10];
                double d11 = (d8 - d10) / (d9 - d10);
                while (i7 < length2) {
                    double[][] dArr3 = this.mY;
                    fArr[i7] = (float) ((dArr3[i10][i7] * (1.0d - d11)) + (dArr3[i12][i7] * d11));
                    i7++;
                }
                return;
            }
            i10 = i12;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public double getPos(double d8, int i7) {
        double[] dArr = this.mT;
        int length = dArr.length;
        int i8 = 0;
        if (d8 <= dArr[0]) {
            return this.mY[0][i7];
        }
        int i9 = length - 1;
        if (d8 >= dArr[i9]) {
            return this.mY[i9][i7];
        }
        while (i8 < i9) {
            double[] dArr2 = this.mT;
            double d9 = dArr2[i8];
            if (d8 == d9) {
                return this.mY[i8][i7];
            }
            int i10 = i8 + 1;
            double d10 = dArr2[i10];
            if (d8 < d10) {
                double d11 = (d8 - d9) / (d10 - d9);
                double[][] dArr3 = this.mY;
                return (dArr3[i8][i7] * (1.0d - d11)) + (dArr3[i10][i7] * d11);
            }
            i8 = i10;
        }
        return 0.0d;
    }
}
