package f0;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f7892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Comparator f7893b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7896e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7894c = 7;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f7897f = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object[] f7895d = new Object[256];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f7898g = new int[40];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f7899h = new int[40];

    h0() {
    }

    private static void a(Object[] objArr, int i7, int i8, int i9, Comparator comparator) {
        if (i9 == i7) {
            i9++;
        }
        while (i9 < i8) {
            Object obj = objArr[i9];
            int i10 = i7;
            int i11 = i9;
            while (i10 < i11) {
                int i12 = (i10 + i11) >>> 1;
                if (comparator.compare(obj, objArr[i12]) < 0) {
                    i11 = i12;
                } else {
                    i10 = i12 + 1;
                }
            }
            int i13 = i9 - i10;
            if (i13 == 1) {
                objArr[i10 + 1] = objArr[i10];
            } else if (i13 != 2) {
                System.arraycopy(objArr, i10, objArr, i10 + 1, i13);
            } else {
                objArr[i10 + 2] = objArr[i10 + 1];
                objArr[i10 + 1] = objArr[i10];
            }
            objArr[i10] = obj;
            i9++;
        }
    }

    private static int b(Object[] objArr, int i7, int i8, Comparator comparator) {
        int i9 = i7 + 1;
        if (i9 == i8) {
            return 1;
        }
        int i10 = i7 + 2;
        if (comparator.compare(objArr[i9], objArr[i7]) < 0) {
            while (i10 < i8 && comparator.compare(objArr[i10], objArr[i10 - 1]) < 0) {
                i10++;
            }
            o(objArr, i7, i10);
        } else {
            while (i10 < i8 && comparator.compare(objArr[i10], objArr[i10 - 1]) >= 0) {
                i10++;
            }
        }
        return i10 - i7;
    }

    private Object[] d(int i7) {
        this.f7896e = Math.max(this.f7896e, i7);
        if (this.f7895d.length < i7) {
            int i8 = (i7 >> 1) | i7;
            int i9 = i8 | (i8 >> 2);
            int i10 = i9 | (i9 >> 4);
            int i11 = i10 | (i10 >> 8);
            int i12 = (i11 | (i11 >> 16)) + 1;
            if (i12 >= 0) {
                i7 = Math.min(i12, this.f7892a.length >>> 1);
            }
            this.f7895d = new Object[i7];
        }
        return this.f7895d;
    }

    private static int e(Object obj, Object[] objArr, int i7, int i8, int i9, Comparator comparator) {
        int i10;
        int i11;
        int i12 = i7 + i9;
        if (comparator.compare(obj, objArr[i12]) > 0) {
            int i13 = i8 - i9;
            int i14 = 0;
            int i15 = 1;
            while (i15 < i13 && comparator.compare(obj, objArr[i12 + i15]) > 0) {
                int i16 = (i15 << 1) + 1;
                if (i16 <= 0) {
                    i14 = i15;
                    i15 = i13;
                } else {
                    int i17 = i15;
                    i15 = i16;
                    i14 = i17;
                }
            }
            if (i15 <= i13) {
                i13 = i15;
            }
            i10 = i14 + i9;
            i11 = i13 + i9;
        } else {
            int i18 = i9 + 1;
            int i19 = 0;
            int i20 = 1;
            while (i20 < i18 && comparator.compare(obj, objArr[i12 - i20]) <= 0) {
                int i21 = (i20 << 1) + 1;
                if (i21 <= 0) {
                    i19 = i20;
                    i20 = i18;
                } else {
                    int i22 = i20;
                    i20 = i21;
                    i19 = i22;
                }
            }
            if (i20 <= i18) {
                i18 = i20;
            }
            int i23 = i9 - i18;
            int i24 = i9 - i19;
            i10 = i23;
            i11 = i24;
        }
        int i25 = i10 + 1;
        while (i25 < i11) {
            int i26 = ((i11 - i25) >>> 1) + i25;
            if (comparator.compare(obj, objArr[i7 + i26]) > 0) {
                i25 = i26 + 1;
            } else {
                i11 = i26;
            }
        }
        return i11;
    }

    private static int f(Object obj, Object[] objArr, int i7, int i8, int i9, Comparator comparator) {
        int i10;
        int i11;
        int i12 = i7 + i9;
        if (comparator.compare(obj, objArr[i12]) < 0) {
            int i13 = i9 + 1;
            int i14 = 0;
            int i15 = 1;
            while (i15 < i13 && comparator.compare(obj, objArr[i12 - i15]) < 0) {
                int i16 = (i15 << 1) + 1;
                if (i16 <= 0) {
                    i14 = i15;
                    i15 = i13;
                } else {
                    int i17 = i15;
                    i15 = i16;
                    i14 = i17;
                }
            }
            if (i15 <= i13) {
                i13 = i15;
            }
            i11 = i9 - i13;
            i10 = i9 - i14;
        } else {
            int i18 = i8 - i9;
            int i19 = 0;
            int i20 = 1;
            while (i20 < i18 && comparator.compare(obj, objArr[i12 + i20]) >= 0) {
                int i21 = (i20 << 1) + 1;
                if (i21 <= 0) {
                    i19 = i20;
                    i20 = i18;
                } else {
                    int i22 = i20;
                    i20 = i21;
                    i19 = i22;
                }
            }
            if (i20 <= i18) {
                i18 = i20;
            }
            int i23 = i19 + i9;
            i10 = i9 + i18;
            i11 = i23;
        }
        int i24 = i11 + 1;
        while (i24 < i10) {
            int i25 = ((i10 - i24) >>> 1) + i24;
            if (comparator.compare(obj, objArr[i7 + i25]) < 0) {
                i10 = i25;
            } else {
                i24 = i25 + 1;
            }
        }
        return i10;
    }

    private void g(int i7) {
        int[] iArr = this.f7898g;
        int i8 = iArr[i7];
        int[] iArr2 = this.f7899h;
        int i9 = iArr2[i7];
        int i10 = i7 + 1;
        int i11 = iArr[i10];
        int i12 = iArr2[i10];
        iArr2[i7] = i9 + i12;
        int i13 = this.f7897f;
        if (i7 == i13 - 3) {
            int i14 = i7 + 2;
            iArr[i10] = iArr[i14];
            iArr2[i10] = iArr2[i14];
        }
        this.f7897f = i13 - 1;
        Object[] objArr = this.f7892a;
        int iF = f(objArr[i11], objArr, i8, i9, 0, this.f7893b);
        int i15 = i8 + iF;
        int i16 = i9 - iF;
        if (i16 == 0) {
            return;
        }
        Object[] objArr2 = this.f7892a;
        int iE = e(objArr2[(i15 + i16) - 1], objArr2, i11, i12, i12 - 1, this.f7893b);
        if (iE == 0) {
            return;
        }
        if (i16 <= iE) {
            k(i15, i16, i11, iE);
        } else {
            j(i15, i16, i11, iE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void h() {
        /*
            r6 = this;
        L0:
            int r0 = r6.f7897f
            r1 = 1
            if (r0 <= r1) goto L48
            int r2 = r0 + (-2)
            if (r2 < r1) goto L18
            int[] r1 = r6.f7899h
            int r3 = r0 + (-3)
            r3 = r1[r3]
            r4 = r1[r2]
            int r5 = r0 + (-1)
            r1 = r1[r5]
            int r4 = r4 + r1
            if (r3 <= r4) goto L2a
        L18:
            r1 = 2
            if (r2 < r1) goto L39
            int[] r1 = r6.f7899h
            int r3 = r0 + (-4)
            r3 = r1[r3]
            r4 = r1[r2]
            int r5 = r0 + (-3)
            r1 = r1[r5]
            int r4 = r4 + r1
            if (r3 > r4) goto L39
        L2a:
            int[] r1 = r6.f7899h
            int r3 = r0 + (-3)
            r3 = r1[r3]
            int r4 = r0 + (-1)
            r1 = r1[r4]
            if (r3 >= r1) goto L44
            int r2 = r0 + (-3)
            goto L44
        L39:
            int[] r1 = r6.f7899h
            r3 = r1[r2]
            int r0 = r0 + (-1)
            r0 = r1[r0]
            if (r3 <= r0) goto L44
            goto L48
        L44:
            r6.g(r2)
            goto L0
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.h0.h():void");
    }

    private void i() {
        while (true) {
            int i7 = this.f7897f;
            if (i7 <= 1) {
                return;
            }
            int i8 = i7 - 2;
            if (i8 > 0) {
                int[] iArr = this.f7899h;
                if (iArr[i7 - 3] < iArr[i7 - 1]) {
                    i8 = i7 - 3;
                }
            }
            g(i8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        r12 = r1;
        r13 = r2;
        r14 = r3;
        r15 = r4;
        r16 = r5;
        r17 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
    
        r6 = r15 - f(r8[r16], r7, r22, r15, r15 - 1, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008d, code lost:
    
        if (r6 == 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008f, code lost:
    
        r12 = r12 - r6;
        r3 = r14 - r6;
        r4 = r15 - r6;
        java.lang.System.arraycopy(r7, r3 + 1, r7, r12 + 1, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009b, code lost:
    
        if (r4 != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009d, code lost:
    
        r2 = r13;
        r5 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a0, code lost:
    
        r6 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
    
        r14 = r3;
        r15 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a6, code lost:
    
        r18 = r12 - 1;
        r19 = r16 - 1;
        r7[r12] = r8[r16];
        r12 = r13 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b0, code lost:
    
        if (r12 != 1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b2, code lost:
    
        r2 = r12;
        r3 = r14;
        r4 = r15;
        r6 = r17;
        r12 = r18;
        r5 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bc, code lost:
    
        r1 = r12 - e(r7[r14], r8, 0, r12, r13 - 2, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cb, code lost:
    
        if (r1 == 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cd, code lost:
    
        r2 = r18 - r1;
        r5 = r19 - r1;
        r3 = r12 - r1;
        java.lang.System.arraycopy(r8, r5 + 1, r7, r2 + 1, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00da, code lost:
    
        if (r3 > 1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00dc, code lost:
    
        r12 = r2;
        r2 = r3;
        r3 = r14;
        r4 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e1, code lost:
    
        r18 = r2;
        r12 = r3;
        r16 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e7, code lost:
    
        r16 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e9, code lost:
    
        r2 = r18 - 1;
        r3 = r14 - 1;
        r7[r18] = r7[r14];
        r15 = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f3, code lost:
    
        if (r15 != 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f5, code lost:
    
        r4 = r15;
        r5 = r16;
        r6 = r17;
        r20 = r12;
        r12 = r2;
        r2 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0124, code lost:
    
        r17 = r17 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0127, code lost:
    
        if (r6 < 7) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0129, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012b, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x012c, code lost:
    
        if (r1 < 7) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x012e, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0130, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0132, code lost:
    
        if ((r1 | r5) != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0134, code lost:
    
        if (r17 >= 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0136, code lost:
    
        r17 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0141, code lost:
    
        r14 = r3;
        r13 = r12;
        r12 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0076 A[EDGE_INSN: B:76:0x0076->B:24:0x0076 BREAK  A[LOOP:1: B:12:0x0040->B:77:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[LOOP:1: B:12:0x0040->B:77:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(int r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.h0.j(int, int, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        r12 = r1;
        r13 = r2;
        r14 = r3;
        r15 = r4;
        r16 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0071, code lost:
    
        r9 = r6;
        r6 = f(r7[r15], r8, r6, r13, 0, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007d, code lost:
    
        if (r6 == 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007f, code lost:
    
        java.lang.System.arraycopy(r8, r9, r7, r14, r6);
        r1 = r14 + r6;
        r2 = r9 + r6;
        r3 = r13 - r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0088, code lost:
    
        if (r3 > r10) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008a, code lost:
    
        r6 = r2;
        r2 = r3;
        r9 = r10;
        r4 = r15;
        r5 = r16;
        r17 = r12;
        r12 = r1;
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
    
        r14 = r1;
        r9 = r2;
        r13 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009a, code lost:
    
        r5 = r14 + 1;
        r4 = r15 + 1;
        r7[r14] = r7[r15];
        r12 = r12 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a4, code lost:
    
        if (r12 != 0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
    
        r6 = r9;
        r9 = r10;
        r1 = r12;
        r2 = r13;
        r12 = r5;
        r5 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ae, code lost:
    
        r15 = r4;
        r1 = e(r8[r9], r7, r4, r12, 0, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bd, code lost:
    
        if (r1 == 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bf, code lost:
    
        java.lang.System.arraycopy(r7, r15, r7, r5, r1);
        r2 = r5 + r1;
        r4 = r15 + r1;
        r3 = r12 - r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c8, code lost:
    
        if (r3 != 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ca, code lost:
    
        r12 = r2;
        r1 = r3;
        r6 = r9;
        r2 = r13;
        r5 = r16;
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d2, code lost:
    
        r5 = r2;
        r12 = r3;
        r15 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d6, code lost:
    
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d7, code lost:
    
        r2 = r5 + 1;
        r6 = r9 + 1;
        r7[r5] = r8[r9];
        r13 = r13 - 1;
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e2, code lost:
    
        if (r13 != 1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e4, code lost:
    
        r1 = r12;
        r4 = r15;
        r5 = r16;
        r12 = r2;
        r2 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0108, code lost:
    
        r16 = r16 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x010b, code lost:
    
        if (r6 < 7) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010d, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x010f, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0110, code lost:
    
        if (r1 < 7) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0112, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0114, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0116, code lost:
    
        if ((r1 | r4) != false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0118, code lost:
    
        if (r16 >= 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x011a, code lost:
    
        r16 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0126, code lost:
    
        r14 = r2;
        r10 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012b A[LOOP:1: B:12:0x0033->B:67:0x012b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x006b A[EDGE_INSN: B:76:0x006b->B:24:0x006b BREAK  A[LOOP:1: B:12:0x0033->B:67:0x012b], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void k(int r19, int r20, int r21, int r22) {
        /*
            Method dump skipped, instruction units count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.h0.k(int, int, int, int):void");
    }

    private static int l(int i7) {
        int i8 = 0;
        while (i7 >= 32) {
            i8 |= i7 & 1;
            i7 >>= 1;
        }
        return i7 + i8;
    }

    private void m(int i7, int i8) {
        int[] iArr = this.f7898g;
        int i9 = this.f7897f;
        iArr[i9] = i7;
        this.f7899h[i9] = i8;
        this.f7897f = i9 + 1;
    }

    private static void n(int i7, int i8, int i9) {
        if (i8 <= i9) {
            if (i8 < 0) {
                throw new ArrayIndexOutOfBoundsException(i8);
            }
            if (i9 > i7) {
                throw new ArrayIndexOutOfBoundsException(i9);
            }
            return;
        }
        throw new IllegalArgumentException("fromIndex(" + i8 + ") > toIndex(" + i9 + ")");
    }

    private static void o(Object[] objArr, int i7, int i8) {
        int i9 = i8 - 1;
        while (i7 < i9) {
            Object obj = objArr[i7];
            objArr[i7] = objArr[i9];
            objArr[i9] = obj;
            i9--;
            i7++;
        }
    }

    public void c(Object[] objArr, Comparator comparator, int i7, int i8) {
        this.f7897f = 0;
        n(objArr.length, i7, i8);
        int i9 = i8 - i7;
        if (i9 < 2) {
            return;
        }
        if (i9 < 32) {
            a(objArr, i7, i8, b(objArr, i7, i8, comparator) + i7, comparator);
            return;
        }
        this.f7892a = objArr;
        this.f7893b = comparator;
        this.f7896e = 0;
        int iL = l(i9);
        do {
            int iB = b(objArr, i7, i8, comparator);
            if (iB < iL) {
                int i10 = i9 <= iL ? i9 : iL;
                a(objArr, i7, i7 + i10, iB + i7, comparator);
                iB = i10;
            }
            m(i7, iB);
            h();
            i7 += iB;
            i9 -= iB;
        } while (i9 != 0);
        i();
        this.f7892a = null;
        this.f7893b = null;
        Object[] objArr2 = this.f7895d;
        int i11 = this.f7896e;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr2[i12] = null;
        }
    }
}
