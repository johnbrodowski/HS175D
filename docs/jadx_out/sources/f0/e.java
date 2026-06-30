package f0;

/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f7875a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7878d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7876b = 7;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7879e = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f7877c = new Object[256];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f7880f = new int[40];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f7881g = new int[40];

    e() {
    }

    private static void a(Object[] objArr, int i7, int i8, int i9) {
        if (i9 == i7) {
            i9++;
        }
        while (i9 < i8) {
            Comparable comparable = (Comparable) objArr[i9];
            int i10 = i7;
            int i11 = i9;
            while (i10 < i11) {
                int i12 = (i10 + i11) >>> 1;
                if (comparable.compareTo(objArr[i12]) < 0) {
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
            objArr[i10] = comparable;
            i9++;
        }
    }

    private static int b(Object[] objArr, int i7, int i8) {
        int i9 = i7 + 1;
        if (i9 == i8) {
            return 1;
        }
        int i10 = i7 + 2;
        if (((Comparable) objArr[i9]).compareTo(objArr[i7]) < 0) {
            while (i10 < i8 && ((Comparable) objArr[i10]).compareTo(objArr[i10 - 1]) < 0) {
                i10++;
            }
            o(objArr, i7, i10);
        } else {
            while (i10 < i8 && ((Comparable) objArr[i10]).compareTo(objArr[i10 - 1]) >= 0) {
                i10++;
            }
        }
        return i10 - i7;
    }

    private Object[] d(int i7) {
        this.f7878d = Math.max(this.f7878d, i7);
        if (this.f7877c.length < i7) {
            int i8 = (i7 >> 1) | i7;
            int i9 = i8 | (i8 >> 2);
            int i10 = i9 | (i9 >> 4);
            int i11 = i10 | (i10 >> 8);
            int i12 = (i11 | (i11 >> 16)) + 1;
            if (i12 >= 0) {
                i7 = Math.min(i12, this.f7875a.length >>> 1);
            }
            this.f7877c = new Object[i7];
        }
        return this.f7877c;
    }

    private static int e(Comparable comparable, Object[] objArr, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12 = i7 + i9;
        if (comparable.compareTo(objArr[i12]) > 0) {
            int i13 = i8 - i9;
            int i14 = 0;
            int i15 = 1;
            while (i15 < i13 && comparable.compareTo(objArr[i12 + i15]) > 0) {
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
            while (i20 < i18 && comparable.compareTo(objArr[i12 - i20]) <= 0) {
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
            if (comparable.compareTo(objArr[i7 + i26]) > 0) {
                i25 = i26 + 1;
            } else {
                i11 = i26;
            }
        }
        return i11;
    }

    private static int f(Comparable comparable, Object[] objArr, int i7, int i8, int i9) {
        int i10;
        int i11;
        int i12 = i7 + i9;
        if (comparable.compareTo(objArr[i12]) < 0) {
            int i13 = i9 + 1;
            int i14 = 0;
            int i15 = 1;
            while (i15 < i13 && comparable.compareTo(objArr[i12 - i15]) < 0) {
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
            while (i20 < i18 && comparable.compareTo(objArr[i12 + i20]) >= 0) {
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
            if (comparable.compareTo(objArr[i7 + i25]) < 0) {
                i10 = i25;
            } else {
                i24 = i25 + 1;
            }
        }
        return i10;
    }

    private void g(int i7) {
        int[] iArr = this.f7880f;
        int i8 = iArr[i7];
        int[] iArr2 = this.f7881g;
        int i9 = iArr2[i7];
        int i10 = i7 + 1;
        int i11 = iArr[i10];
        int i12 = iArr2[i10];
        iArr2[i7] = i9 + i12;
        int i13 = this.f7879e;
        if (i7 == i13 - 3) {
            int i14 = i7 + 2;
            iArr[i10] = iArr[i14];
            iArr2[i10] = iArr2[i14];
        }
        this.f7879e = i13 - 1;
        Object[] objArr = this.f7875a;
        int iF = f((Comparable) objArr[i11], objArr, i8, i9, 0);
        int i15 = i8 + iF;
        int i16 = i9 - iF;
        if (i16 == 0) {
            return;
        }
        Object[] objArr2 = this.f7875a;
        int iE = e((Comparable) objArr2[(i15 + i16) - 1], objArr2, i11, i12, i12 - 1);
        if (iE == 0) {
            return;
        }
        if (i16 <= iE) {
            k(i15, i16, i11, iE);
        } else {
            j(i15, i16, i11, iE);
        }
    }

    private void h() {
        while (true) {
            int i7 = this.f7879e;
            if (i7 <= 1) {
                return;
            }
            int i8 = i7 - 2;
            if (i8 > 0) {
                int[] iArr = this.f7881g;
                int i9 = iArr[i7 - 3];
                int i10 = iArr[i8];
                int i11 = iArr[i7 - 1];
                if (i9 <= i10 + i11) {
                    if (i9 < i11) {
                        i8 = i7 - 3;
                    }
                    g(i8);
                }
            }
            int[] iArr2 = this.f7881g;
            if (iArr2[i8] > iArr2[i7 - 1]) {
                return;
            } else {
                g(i8);
            }
        }
    }

    private void i() {
        while (true) {
            int i7 = this.f7879e;
            if (i7 <= 1) {
                return;
            }
            int i8 = i7 - 2;
            if (i8 > 0) {
                int[] iArr = this.f7881g;
                if (iArr[i7 - 3] < iArr[i7 - 1]) {
                    i8 = i7 - 3;
                }
            }
            g(i8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
    
        r12 = r13;
        r9 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
    
        r12 = r8 - f((java.lang.Comparable) r5[r9], r4, r18, r8, r8 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0084, code lost:
    
        if (r12 == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0086, code lost:
    
        r2 = r2 - r12;
        r7 = r7 - r12;
        r8 = r8 - r12;
        java.lang.System.arraycopy(r4, r7 + 1, r4, r2 + 1, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0090, code lost:
    
        if (r8 != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0092, code lost:
    
        r12 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0094, code lost:
    
        r13 = r2 - 1;
        r14 = r9 - 1;
        r4[r2] = r5[r9];
        r2 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009e, code lost:
    
        if (r2 != 1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a0, code lost:
    
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a2, code lost:
    
        r3 = r2 - e((java.lang.Comparable) r4[r7], r5, 0, r2, r3 - 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ae, code lost:
    
        if (r3 == 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b0, code lost:
    
        r9 = r13 - r3;
        r13 = r14 - r3;
        r2 = r2 - r3;
        java.lang.System.arraycopy(r5, r13 + 1, r4, r9 + 1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00bc, code lost:
    
        if (r2 > 1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00be, code lost:
    
        r3 = r2;
        r12 = r9;
        r9 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c2, code lost:
    
        r13 = r9;
        r9 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c8, code lost:
    
        r9 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c9, code lost:
    
        r14 = r13 - 1;
        r15 = r7 - 1;
        r4[r13] = r4[r7];
        r8 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d3, code lost:
    
        if (r8 != 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d5, code lost:
    
        r3 = r2;
        r12 = r14;
        r7 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fd, code lost:
    
        r11 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0100, code lost:
    
        if (r12 < 7) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0102, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0104, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0105, code lost:
    
        if (r3 < 7) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0107, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0109, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x010b, code lost:
    
        if ((r3 | r12) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010d, code lost:
    
        if (r11 >= 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x010f, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0117, code lost:
    
        r3 = r2;
        r2 = r14;
        r7 = r15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(int r18, int r19, int r20, int r21) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.e.j(int, int, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        r4 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        r6 = f((java.lang.Comparable) r0[r4], r1, r5, r13, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        if (r6 == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006c, code lost:
    
        java.lang.System.arraycopy(r1, r5, r0, r3, r6);
        r3 = r3 + r6;
        r5 = r5 + r6;
        r13 = r13 - r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0072, code lost:
    
        if (r13 > 1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0074, code lost:
    
        r6 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0076, code lost:
    
        r7 = r3 + 1;
        r8 = r4 + 1;
        r0[r3] = r0[r4];
        r15 = r15 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
    
        if (r15 != 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0084, code lost:
    
        r3 = e((java.lang.Comparable) r1[r5], r0, r8, r15, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
    
        if (r3 == 0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008e, code lost:
    
        java.lang.System.arraycopy(r0, r8, r0, r7, r3);
        r4 = r7 + r3;
        r7 = r8 + r3;
        r15 = r15 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0096, code lost:
    
        if (r15 != 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0098, code lost:
    
        r6 = r4;
        r4 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009b, code lost:
    
        r7 = r4;
        r4 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009f, code lost:
    
        r4 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a0, code lost:
    
        r8 = r7 + 1;
        r9 = r5 + 1;
        r0[r7] = r1[r5];
        r13 = r13 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00aa, code lost:
    
        if (r13 != 1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ac, code lost:
    
        r6 = r8;
        r5 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cc, code lost:
    
        r14 = r14 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00cf, code lost:
    
        if (r6 < 7) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d1, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d3, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d4, code lost:
    
        if (r3 < 7) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d6, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d8, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00da, code lost:
    
        if ((r3 | r6) != false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00dc, code lost:
    
        if (r14 >= 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00de, code lost:
    
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e5, code lost:
    
        r3 = r8;
        r5 = r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void k(int r12, int r13, int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.e.k(int, int, int, int):void");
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
        int[] iArr = this.f7880f;
        int i9 = this.f7879e;
        iArr[i9] = i7;
        this.f7881g[i9] = i8;
        this.f7879e = i9 + 1;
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

    public void c(Object[] objArr, int i7, int i8) {
        this.f7879e = 0;
        n(objArr.length, i7, i8);
        int i9 = i8 - i7;
        if (i9 < 2) {
            return;
        }
        if (i9 < 32) {
            a(objArr, i7, i8, b(objArr, i7, i8) + i7);
            return;
        }
        this.f7875a = objArr;
        this.f7878d = 0;
        int iL = l(i9);
        do {
            int iB = b(objArr, i7, i8);
            if (iB < iL) {
                int i10 = i9 <= iL ? i9 : iL;
                a(objArr, i7, i7 + i10, iB + i7);
                iB = i10;
            }
            m(i7, iB);
            h();
            i7 += iB;
            i9 -= iB;
        } while (i9 != 0);
        i();
        this.f7875a = null;
        Object[] objArr2 = this.f7877c;
        int i11 = this.f7878d;
        for (int i12 = 0; i12 < i11; i12++) {
            objArr2[i12] = null;
        }
    }
}
