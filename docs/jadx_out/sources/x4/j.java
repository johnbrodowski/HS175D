package x4;

import androidx.core.app.FrameMetricsAggregator;

/* JADX INFO: loaded from: classes.dex */
final class j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f12919q = {0, 1, 3, 7, 15, 31, 63, 127, 255, FrameMetricsAggregator.EVERY_DURATION, 1023, 2047, 4095, 8191, 16383, 32767, 65535};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f12920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f12921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int[] f12922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f12923d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f12924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f12925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f12926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f12927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    byte f12928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    byte f12929j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int[] f12930k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f12931l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int[] f12932m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f12933n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p f12934o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final i f12935p;

    j(p pVar, i iVar) {
        this.f12934o = pVar;
        this.f12935p = iVar;
    }

    int b(int i7, int i8, int[] iArr, int i9, int[] iArr2, int i10, i iVar, p pVar) {
        int i11;
        int i12;
        int i13;
        int i14 = pVar.f12995b;
        int i15 = pVar.f12996c;
        int i16 = iVar.f12910q;
        int i17 = iVar.f12909p;
        int i18 = iVar.f12915v;
        int i19 = iVar.f12914u;
        int i20 = i18 < i19 ? (i19 - i18) - 1 : iVar.f12913t - i18;
        int[] iArr3 = f12919q;
        int i21 = iArr3[i7];
        int i22 = iArr3[i8];
        while (true) {
            if (i17 >= 20) {
                int i23 = i16 & i21;
                int i24 = (i9 + i23) * 3;
                int i25 = iArr[i24];
                if (i25 == 0) {
                    int i26 = iArr[i24 + 1];
                    i16 >>= i26;
                    i17 -= i26;
                    i13 = i18 + 1;
                    iVar.f12912s[i18] = (byte) iArr[i24 + 2];
                } else {
                    do {
                        int i27 = iArr[i24 + 1];
                        i16 >>= i27;
                        i17 -= i27;
                        if ((i25 & 16) != 0) {
                            int i28 = i25 & 15;
                            int i29 = iArr[i24 + 2] + (f12919q[i28] & i16);
                            int i30 = i16 >> i28;
                            int i31 = i17 - i28;
                            while (i31 < 15) {
                                i15--;
                                i30 |= (pVar.f12994a[i14] & 255) << i31;
                                i31 += 8;
                                i14++;
                            }
                            int i32 = i30 & i22;
                            int i33 = (i10 + i32) * 3;
                            int i34 = iArr2[i33];
                            while (true) {
                                int i35 = iArr2[i33 + 1];
                                i30 >>= i35;
                                i31 -= i35;
                                if ((i34 & 16) != 0) {
                                    int i36 = i34 & 15;
                                    while (i31 < i36) {
                                        i15--;
                                        i30 |= (pVar.f12994a[i14] & 255) << i31;
                                        i31 += 8;
                                        i14++;
                                    }
                                    int i37 = iArr2[i33 + 2] + (f12919q[i36] & i30);
                                    int i38 = i30 >> i36;
                                    int i39 = i31 - i36;
                                    int i40 = i20 - i29;
                                    if (i18 >= i37) {
                                        int i41 = i18 - i37;
                                        int i42 = i18 - i41;
                                        if (i42 <= 0 || 2 <= i42) {
                                            byte[] bArr = iVar.f12912s;
                                            System.arraycopy(bArr, i41, bArr, i18, 2);
                                            i18 += 2;
                                            i11 = i41 + 2;
                                        } else {
                                            byte[] bArr2 = iVar.f12912s;
                                            int i43 = i18 + 1;
                                            int i44 = i41 + 1;
                                            bArr2[i18] = bArr2[i41];
                                            i18 += 2;
                                            i11 = i41 + 2;
                                            bArr2[i43] = bArr2[i44];
                                        }
                                        i29 -= 2;
                                    } else {
                                        i11 = i18 - i37;
                                        do {
                                            i12 = iVar.f12913t;
                                            i11 += i12;
                                        } while (i11 < 0);
                                        int i45 = i12 - i11;
                                        if (i29 > i45) {
                                            i29 -= i45;
                                            int i46 = i18 - i11;
                                            if (i46 <= 0 || i45 <= i46) {
                                                byte[] bArr3 = iVar.f12912s;
                                                System.arraycopy(bArr3, i11, bArr3, i18, i45);
                                                i18 += i45;
                                            } else {
                                                while (true) {
                                                    byte[] bArr4 = iVar.f12912s;
                                                    int i47 = i11 + 1;
                                                    bArr4[i18] = bArr4[i11];
                                                    i45--;
                                                    i18++;
                                                    if (i45 == 0) {
                                                        break;
                                                    }
                                                    i11 = i47;
                                                }
                                            }
                                            i11 = 0;
                                        }
                                    }
                                    int i48 = i18 - i11;
                                    if (i48 <= 0 || i29 <= i48) {
                                        byte[] bArr5 = iVar.f12912s;
                                        System.arraycopy(bArr5, i11, bArr5, i18, i29);
                                        i18 += i29;
                                    } else {
                                        while (true) {
                                            byte[] bArr6 = iVar.f12912s;
                                            int i49 = i11 + 1;
                                            bArr6[i18] = bArr6[i11];
                                            i29--;
                                            i18++;
                                            if (i29 == 0) {
                                                break;
                                            }
                                            i11 = i49;
                                        }
                                    }
                                    i16 = i38;
                                    i17 = i39;
                                    i20 = i40;
                                } else {
                                    if ((i34 & 64) != 0) {
                                        pVar.f13002i = "invalid distance code";
                                        int i50 = pVar.f12996c - i15;
                                        int i51 = i31 >> 3;
                                        if (i51 < i50) {
                                            i50 = i51;
                                        }
                                        int i52 = i14 - i50;
                                        iVar.f12910q = i30;
                                        iVar.f12909p = i31 - (i50 << 3);
                                        pVar.f12996c = i15 + i50;
                                        pVar.f12997d += (long) (i52 - pVar.f12995b);
                                        pVar.f12995b = i52;
                                        iVar.f12915v = i18;
                                        return -3;
                                    }
                                    i32 = i32 + iArr2[i33 + 2] + (f12919q[i34] & i30);
                                    i33 = (i10 + i32) * 3;
                                    i34 = iArr2[i33];
                                }
                            }
                        } else {
                            if ((i25 & 64) != 0) {
                                if ((i25 & 32) != 0) {
                                    int i53 = pVar.f12996c - i15;
                                    int i54 = i17 >> 3;
                                    if (i54 < i53) {
                                        i53 = i54;
                                    }
                                    int i55 = i14 - i53;
                                    iVar.f12910q = i16;
                                    iVar.f12909p = i17 - (i53 << 3);
                                    pVar.f12996c = i15 + i53;
                                    pVar.f12997d += (long) (i55 - pVar.f12995b);
                                    pVar.f12995b = i55;
                                    iVar.f12915v = i18;
                                    return 1;
                                }
                                pVar.f13002i = "invalid literal/length code";
                                int i56 = pVar.f12996c - i15;
                                int i57 = i17 >> 3;
                                if (i57 < i56) {
                                    i56 = i57;
                                }
                                int i58 = i14 - i56;
                                iVar.f12910q = i16;
                                iVar.f12909p = i17 - (i56 << 3);
                                pVar.f12996c = i15 + i56;
                                pVar.f12997d += (long) (i58 - pVar.f12995b);
                                pVar.f12995b = i58;
                                iVar.f12915v = i18;
                                return -3;
                            }
                            i23 = i23 + iArr[i24 + 2] + (f12919q[i25] & i16);
                            i24 = (i9 + i23) * 3;
                            i25 = iArr[i24];
                        }
                    } while (i25 != 0);
                    int i59 = iArr[i24 + 1];
                    i16 >>= i59;
                    i17 -= i59;
                    i13 = i18 + 1;
                    iVar.f12912s[i18] = (byte) iArr[i24 + 2];
                }
                i20--;
                i18 = i13;
                if (i20 < 258 || i15 < 10) {
                    break;
                }
            } else {
                i15--;
                i16 |= (pVar.f12994a[i14] & 255) << i17;
                i17 += 8;
                i14++;
            }
        }
        int i60 = pVar.f12996c - i15;
        int i61 = i17 >> 3;
        if (i61 < i60) {
            i60 = i61;
        }
        int i62 = i14 - i60;
        iVar.f12910q = i16;
        iVar.f12909p = i17 - (i60 << 3);
        pVar.f12996c = i15 + i60;
        pVar.f12997d += (long) (i62 - pVar.f12995b);
        pVar.f12995b = i62;
        iVar.f12915v = i18;
        return 0;
    }

    void c(int i7, int i8, int[] iArr, int i9, int[] iArr2, int i10) {
        this.f12920a = 0;
        this.f12928i = (byte) i7;
        this.f12929j = (byte) i8;
        this.f12930k = iArr;
        this.f12931l = i9;
        this.f12932m = iArr2;
        this.f12933n = i10;
        this.f12922c = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a3, code lost:
    
        r0 = r17.f12935p;
        r0.f12910q = r3;
        r0.f12909p = r4;
        r3 = r17.f12934o;
        r3.f12996c = r1;
        r3.f12997d += (long) (r2 - r3.f12995b);
        r3.f12995b = r2;
        r0.f12915v = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00bf, code lost:
    
        return r0.b(1);
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x024b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x023c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0378 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x036d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c9 A[LOOP:1: B:55:0x0147->B:89:0x01c9, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int d(int r18) {
        /*
            Method dump skipped, instruction units count: 1042
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x4.j.d(int):int");
    }

    void a(p pVar) {
    }
}
