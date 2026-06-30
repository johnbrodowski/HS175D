package x4;

import androidx.core.app.FrameMetricsAggregator;

/* JADX INFO: loaded from: classes.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f12894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f12895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f12896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f12897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f12898e;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final j f12907n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f12908o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    int f12909p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    int f12910q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    byte[] f12912s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f12913t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f12914u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f12915v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f12916w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p f12918y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int[] f12893z = {0, 1, 3, 7, 15, 31, 63, 127, 255, FrameMetricsAggregator.EVERY_DURATION, 1023, 2047, 4095, 8191, 16383, 32767, 65535};
    static final int[] A = {16, 17, 18, 0, 8, 7, 9, 6, 10, 5, 11, 4, 12, 3, 13, 2, 14, 1, 15};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f12899f = new int[1];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int[] f12900g = new int[1];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f12901h = new int[1];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f12902i = new int[1];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int[][] f12903j = new int[1][];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int[][] f12904k = new int[1][];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int[] f12905l = new int[1];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int[] f12906m = new int[1];

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final k f12917x = new k();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int[] f12911r = new int[4320];

    i(p pVar, int i7) {
        this.f12918y = pVar;
        this.f12907n = new j(pVar, this);
        this.f12912s = new byte[i7];
        this.f12913t = i7;
        this.f12916w = pVar.f13004k.f12954f != 0;
        this.f12894a = 0;
        d();
    }

    void a() {
        d();
        this.f12912s = null;
        this.f12911r = null;
    }

    int b(int i7) {
        p pVar = this.f12918y;
        int i8 = pVar.f12999f;
        int i9 = this.f12914u;
        int i10 = this.f12915v;
        if (i9 > i10) {
            i10 = this.f12913t;
        }
        int i11 = i10 - i9;
        int i12 = pVar.f13000g;
        if (i11 > i12) {
            i11 = i12;
        }
        if (i11 != 0 && i7 == -5) {
            i7 = 0;
        }
        pVar.f13000g = i12 - i11;
        pVar.f13001h += (long) i11;
        if (this.f12916w && i11 > 0) {
            pVar.f13006m.update(this.f12912s, i9, i11);
        }
        System.arraycopy(this.f12912s, i9, this.f12918y.f12998e, i8, i11);
        int i13 = i8 + i11;
        int i14 = i9 + i11;
        int i15 = this.f12913t;
        if (i14 == i15) {
            if (this.f12915v == i15) {
                this.f12915v = 0;
            }
            int i16 = this.f12915v;
            p pVar2 = this.f12918y;
            int i17 = pVar2.f13000g;
            if (i16 > i17) {
                i16 = i17;
            }
            if (i16 != 0 && i7 == -5) {
                i7 = 0;
            }
            pVar2.f13000g = i17 - i16;
            pVar2.f13001h += (long) i16;
            if (this.f12916w && i16 > 0) {
                pVar2.f13006m.update(this.f12912s, 0, i16);
            }
            System.arraycopy(this.f12912s, 0, this.f12918y.f12998e, i13, i16);
            i13 += i16;
            i14 = i16;
        }
        this.f12918y.f12999f = i13;
        this.f12914u = i14;
        return i7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x02a3, code lost:
    
        r33.f12898e = null;
        r33.f12894a = 9;
        r1 = r33.f12918y;
        r1.f13002i = "invalid bit length repeat";
        r33.f12910q = r4;
        r33.f12909p = r5;
        r1.f12996c = r2;
        r1.f12997d += (long) (r3 - r1.f12995b);
        r1.f12995b = r3;
        r33.f12915v = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02c8, code lost:
    
        return b(-3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0395, code lost:
    
        r33.f12894a = r14;
        r1 = r33.f12918y;
        r1.f13002i = "too many length or distance symbols";
        r33.f12910q = r4;
        r33.f12909p = r5;
        r1.f12996c = r2;
        r1.f12997d += (long) (r3 - r1.f12995b);
        r1.f12995b = r3;
        r33.f12915v = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x03b6, code lost:
    
        return b(-3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01d5, code lost:
    
        r33.f12915v = r6;
        r1 = b(r1);
        r6 = r33.f12915v;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01df, code lost:
    
        if (r33.f12914u == r6) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01e1, code lost:
    
        r33.f12910q = r4;
        r33.f12909p = r5;
        r4 = r33.f12918y;
        r4.f12996c = r2;
        r4.f12997d += (long) (r3 - r4.f12995b);
        r4.f12995b = r3;
        r33.f12915v = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01fb, code lost:
    
        return b(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01fc, code lost:
    
        r33.f12894a = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0200, code lost:
    
        r33.f12910q = r4;
        r33.f12909p = r5;
        r1 = r33.f12918y;
        r1.f12996c = r2;
        r1.f12997d += (long) (r3 - r1.f12995b);
        r1.f12995b = r3;
        r33.f12915v = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x021b, code lost:
    
        return b(1);
     */
    /* JADX WARN: Removed duplicated region for block: B:115:0x032f A[LOOP:6: B:33:0x00a6->B:115:0x032f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x021c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int c(int r34) {
        /*
            Method dump skipped, instruction units count: 1500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x4.i.c(int):int");
    }

    void d() {
        if (this.f12894a == 6) {
            this.f12907n.a(this.f12918y);
        }
        this.f12894a = 0;
        this.f12909p = 0;
        this.f12910q = 0;
        this.f12915v = 0;
        this.f12914u = 0;
        if (this.f12916w) {
            this.f12918y.f13006m.b();
        }
    }
}
