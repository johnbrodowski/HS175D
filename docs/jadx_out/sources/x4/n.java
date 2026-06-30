package x4;

/* JADX INFO: loaded from: classes.dex */
final class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int[] f12975d = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int[] f12976e = {0, 0, 0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11, 11, 12, 12, 13, 13};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int[] f12977f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final byte[] f12978g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final byte[] f12979h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final byte[] f12980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int[] f12981j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int[] f12982k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    short[] f12983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f12984b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    m f12985c;

    static {
        int[] iArr = new int[19];
        iArr[16] = 2;
        iArr[17] = 3;
        iArr[18] = 7;
        f12977f = iArr;
        f12978g = new byte[]{16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};
        f12979h = new byte[]{0, 1, 2, 3, 4, 4, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 13, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 14, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 15, 0, 0, 16, 17, 18, 18, 19, 19, 20, 20, 20, 20, 21, 21, 21, 21, 22, 22, 22, 22, 22, 22, 22, 22, 23, 23, 23, 23, 23, 23, 23, 23, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 28, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29, 29};
        f12980i = new byte[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 8, 9, 9, 10, 10, 11, 11, 12, 12, 12, 12, 13, 13, 13, 13, 14, 14, 14, 14, 15, 15, 15, 15, 16, 16, 16, 16, 16, 16, 16, 16, 17, 17, 17, 17, 17, 17, 17, 17, 18, 18, 18, 18, 18, 18, 18, 18, 19, 19, 19, 19, 19, 19, 19, 19, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 20, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 21, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 22, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 23, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 25, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 26, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 27, 28};
        f12981j = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 10, 12, 14, 16, 20, 24, 28, 32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 0};
        f12982k = new int[]{0, 1, 2, 3, 4, 6, 8, 12, 16, 24, 32, 48, 64, 96, 128, 192, 256, 384, 512, 768, 1024, 1536, 2048, 3072, 4096, 6144, 8192, 12288, 16384, 24576};
    }

    n() {
    }

    private static final int a(int i7, int i8) {
        int i9 = 0;
        do {
            int i10 = i9 | (i7 & 1);
            i7 >>>= 1;
            i9 = i10 << 1;
            i8--;
        } while (i8 > 0);
        return i9 >>> 1;
    }

    static int c(int i7) {
        return i7 < 256 ? f12979h[i7] : f12979h[(i7 >>> 7) + 256];
    }

    private static final void e(short[] sArr, int i7, short[] sArr2, short[] sArr3) {
        sArr3[0] = 0;
        short s7 = 0;
        for (int i8 = 1; i8 <= 15; i8++) {
            s7 = (short) ((s7 + sArr2[i8 - 1]) << 1);
            sArr3[i8] = s7;
        }
        for (int i9 = 0; i9 <= i7; i9++) {
            int i10 = i9 * 2;
            short s8 = sArr[i10 + 1];
            if (s8 != 0) {
                short s9 = sArr3[s8];
                sArr3[s8] = (short) (s9 + 1);
                sArr[i10] = (short) a(s9, s8);
            }
        }
    }

    void b(d dVar) {
        int i7;
        int i8;
        int i9;
        short[] sArr = this.f12983a;
        m mVar = this.f12985c;
        short[] sArr2 = mVar.f12970a;
        int i10 = mVar.f12973d;
        dVar.T = 0;
        dVar.U = 573;
        int i11 = -1;
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = i12 * 2;
            if (sArr[i13] != 0) {
                int[] iArr = dVar.S;
                int i14 = dVar.T + 1;
                dVar.T = i14;
                iArr[i14] = i12;
                dVar.V[i12] = 0;
                i11 = i12;
            } else {
                sArr[i13 + 1] = 0;
            }
        }
        while (true) {
            i7 = dVar.T;
            if (i7 >= 2) {
                break;
            }
            int[] iArr2 = dVar.S;
            int i15 = i7 + 1;
            dVar.T = i15;
            if (i11 < 2) {
                i9 = i11 + 1;
                i8 = i9;
            } else {
                i8 = i11;
                i9 = 0;
            }
            iArr2[i15] = i9;
            int i16 = i9 * 2;
            sArr[i16] = 1;
            dVar.V[i9] = 0;
            dVar.f12836a0--;
            if (sArr2 != null) {
                dVar.f12838b0 -= sArr2[i16 + 1];
            }
            i11 = i8;
        }
        this.f12984b = i11;
        for (int i17 = i7 / 2; i17 >= 1; i17--) {
            dVar.A(sArr, i17);
        }
        while (true) {
            int[] iArr3 = dVar.S;
            int i18 = iArr3[1];
            int i19 = dVar.T;
            dVar.T = i19 - 1;
            iArr3[1] = iArr3[i19];
            dVar.A(sArr, 1);
            int[] iArr4 = dVar.S;
            int i20 = iArr4[1];
            int i21 = dVar.U;
            iArr4[i21 - 1] = i18;
            int i22 = i21 - 2;
            dVar.U = i22;
            iArr4[i22] = i20;
            int i23 = i18 * 2;
            int i24 = i20 * 2;
            sArr[i10 * 2] = (short) (sArr[i23] + sArr[i24]);
            byte[] bArr = dVar.V;
            bArr[i10] = (byte) (Math.max((int) bArr[i18], (int) bArr[i20]) + 1);
            short s7 = (short) i10;
            sArr[i24 + 1] = s7;
            sArr[i23 + 1] = s7;
            int i25 = i10 + 1;
            dVar.S[1] = i10;
            dVar.A(sArr, 1);
            if (dVar.T < 2) {
                int[] iArr5 = dVar.S;
                int i26 = dVar.U - 1;
                dVar.U = i26;
                iArr5[i26] = iArr5[1];
                d(dVar);
                e(sArr, i11, dVar.Q, dVar.R);
                return;
            }
            i10 = i25;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void d(d dVar) {
        short[] sArr;
        short s7;
        short[] sArr2 = this.f12983a;
        m mVar = this.f12985c;
        short[] sArr3 = mVar.f12970a;
        int[] iArr = mVar.f12971b;
        int i7 = mVar.f12972c;
        int i8 = mVar.f12974e;
        for (int i9 = 0; i9 <= 15; i9++) {
            dVar.Q[i9] = 0;
        }
        int[] iArr2 = dVar.S;
        int i10 = dVar.U;
        sArr2[(iArr2[i10] * 2) + 1] = 0;
        int i11 = i10 + 1;
        int i12 = 0;
        while (i11 < 573) {
            int i13 = dVar.S[i11];
            int i14 = i13 * 2;
            int i15 = i14 + 1;
            int i16 = sArr2[(sArr2[i15] * 2) + 1] + 1;
            if (i16 > i8) {
                i12++;
                i16 = i8;
            }
            sArr2[i15] = (short) i16;
            if (i13 <= this.f12984b) {
                short[] sArr4 = dVar.Q;
                sArr4[i16] = (short) (sArr4[i16] + 1);
                int i17 = i13 >= i7 ? iArr[i13 - i7] : 0;
                short s8 = sArr2[i14];
                dVar.f12836a0 += (i16 + i17) * s8;
                if (sArr3 != null) {
                    dVar.f12838b0 += s8 * (sArr3[i15] + i17);
                }
            }
            i11++;
        }
        if (i12 == 0) {
            return;
        }
        int i18 = i12;
        do {
            int i19 = i8 - 1;
            while (true) {
                sArr = dVar.Q;
                s7 = sArr[i19];
                if (s7 != 0) {
                    break;
                } else {
                    i19--;
                }
            }
            sArr[i19] = (short) (s7 - 1);
            int i20 = i19 + 1;
            sArr[i20] = (short) (sArr[i20] + 2);
            sArr[i8] = (short) (sArr[i8] - 1);
            i18 -= 2;
        } while (i18 > 0);
        for (int i21 = i8; i21 != 0; i21--) {
            short s9 = dVar.Q[i21];
            while (s9 != 0) {
                i11--;
                int i22 = dVar.S[i11];
                if (i22 <= this.f12984b) {
                    int i23 = i22 * 2;
                    int i24 = i23 + 1;
                    short s10 = sArr2[i24];
                    if (s10 != i21) {
                        dVar.f12836a0 = (int) (((long) dVar.f12836a0) + ((((long) i21) - ((long) s10)) * ((long) sArr2[i23])));
                        sArr2[i24] = (short) i21;
                    }
                    s9--;
                }
            }
        }
    }
}
