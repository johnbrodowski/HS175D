package x4;

import androidx.core.view.MotionEventCompat;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Cloneable {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final a[] f12833h0 = {new a(0, 0, 0, 0, 0), new a(4, 4, 8, 4, 1), new a(4, 5, 16, 8, 1), new a(4, 6, 32, 32, 1), new a(4, 4, 16, 16, 2), new a(8, 16, 32, 32, 2), new a(8, 16, 128, 128, 2), new a(8, 32, 128, 256, 2), new a(32, 128, 258, 1024, 2), new a(32, 258, 258, 4096, 2)};

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final String[] f12834i0 = {"need dictionary", "stream end", "", "file error", "stream error", "data error", "insufficient memory", "buffer error", "incompatible version", ""};
    int A;
    int B;
    int C;
    int D;
    int E;
    int F;
    int G;
    int H;
    int I;
    int J;
    int T;
    int U;
    byte[] W;
    int X;
    int Y;
    int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    p f12835a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    int f12836a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f12837b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    int f12838b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    byte[] f12839c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    int f12840c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f12841d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    int f12842d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f12843e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    short f12844e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f12845f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    int f12846f0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    byte f12849h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    byte f12850i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f12851j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f12852k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f12853l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f12854m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    byte[] f12855n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f12856o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    short[] f12857p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    short[] f12858q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    int f12859r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f12860s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f12861t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    int f12862u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f12863v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    int f12864w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    int f12865x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    int f12866y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    int f12867z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f12847g = 1;
    n N = new n();
    n O = new n();
    n P = new n();
    short[] Q = new short[16];
    short[] R = new short[16];
    int[] S = new int[573];
    byte[] V = new byte[573];

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    h f12848g0 = null;
    short[] K = new short[1146];
    short[] L = new short[122];
    short[] M = new short[78];

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f12869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12870c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12871d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f12872e;

        a(int i7, int i8, int i9, int i10, int i11) {
            this.f12868a = i7;
            this.f12869b = i8;
            this.f12870c = i9;
            this.f12871d = i10;
            this.f12872e = i11;
        }
    }

    d(p pVar) {
        this.f12835a = pVar;
    }

    static boolean L(short[] sArr, int i7, int i8, byte[] bArr) {
        short s7 = sArr[i7 * 2];
        short s8 = sArr[i8 * 2];
        if (s7 >= s8) {
            return s7 == s8 && bArr[i7] <= bArr[i8];
        }
        return true;
    }

    private int m(int i7, int i8, int i9, int i10, int i11) {
        int i12;
        p pVar = this.f12835a;
        pVar.f13002i = null;
        if (i7 == -1) {
            i7 = 6;
        }
        if (i9 < 0) {
            i9 = -i9;
            i12 = 0;
        } else if (i9 > 15) {
            i9 -= 16;
            pVar.f13006m = new b();
            i12 = 2;
        } else {
            i12 = 1;
        }
        if (i10 < 1 || i10 > 9 || i8 != 8 || i9 < 9 || i9 > 15 || i7 < 0 || i7 > 9 || i11 < 0 || i11 > 2) {
            return -2;
        }
        this.f12835a.f13003j = this;
        this.f12847g = i12;
        this.f12853l = i9;
        int i13 = 1 << i9;
        this.f12852k = i13;
        this.f12854m = i13 - 1;
        int i14 = i10 + 7;
        this.f12861t = i14;
        int i15 = 1 << i14;
        this.f12860s = i15;
        this.f12862u = i15 - 1;
        this.f12863v = (i10 + 9) / 3;
        this.f12855n = new byte[i13 * 2];
        this.f12857p = new short[i13];
        this.f12858q = new short[i15];
        int i16 = 1 << (i10 + 6);
        this.X = i16;
        this.f12839c = new byte[i16 * 3];
        this.f12841d = i16 * 3;
        this.Z = i16;
        this.W = new byte[i16];
        this.G = i7;
        this.H = i11;
        this.f12850i = (byte) i8;
        return n();
    }

    private byte[] r(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private int[] s(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        return iArr2;
    }

    private short[] t(short[] sArr) {
        int length = sArr.length;
        short[] sArr2 = new short[length];
        System.arraycopy(sArr, 0, sArr2, 0, length);
        return sArr2;
    }

    void A(short[] sArr, int i7) {
        int i8 = this.S[i7];
        int i9 = i7 << 1;
        while (true) {
            int i10 = this.T;
            if (i9 > i10) {
                break;
            }
            if (i9 < i10) {
                int[] iArr = this.S;
                int i11 = i9 + 1;
                if (L(sArr, iArr[i11], iArr[i9], this.V)) {
                    i9 = i11;
                }
            }
            if (L(sArr, i8, this.S[i9], this.V)) {
                break;
            }
            int[] iArr2 = this.S;
            iArr2[i7] = iArr2[i9];
            int i12 = i9;
            i9 <<= 1;
            i7 = i12;
        }
        this.S[i7] = i8;
    }

    final void B(int i7) {
        C((byte) (i7 >> 8));
        C((byte) i7);
    }

    final void C(byte b8) {
        byte[] bArr = this.f12839c;
        int i7 = this.f12845f;
        this.f12845f = i7 + 1;
        bArr[i7] = b8;
    }

    final void D(byte[] bArr, int i7, int i8) {
        System.arraycopy(bArr, i7, this.f12839c, this.f12845f, i8);
        this.f12845f += i8;
    }

    final void E(int i7) {
        C((byte) i7);
        C((byte) (i7 >>> 8));
    }

    void F(short[] sArr, int i7) {
        int i8;
        int i9;
        short s7 = sArr[1];
        if (s7 == 0) {
            i8 = 138;
            i9 = 3;
        } else {
            i8 = 7;
            i9 = 4;
        }
        short s8 = -1;
        sArr[((i7 + 1) * 2) + 1] = -1;
        int i10 = 0;
        int i11 = 0;
        while (i10 <= i7) {
            i10++;
            short s9 = sArr[(i10 * 2) + 1];
            i11++;
            if (i11 >= i8 || s7 != s9) {
                if (i11 < i9) {
                    short[] sArr2 = this.M;
                    int i12 = s7 * 2;
                    sArr2[i12] = (short) (sArr2[i12] + i11);
                } else if (s7 != 0) {
                    if (s7 != s8) {
                        short[] sArr3 = this.M;
                        int i13 = s7 * 2;
                        sArr3[i13] = (short) (sArr3[i13] + 1);
                    }
                    short[] sArr4 = this.M;
                    sArr4[32] = (short) (sArr4[32] + 1);
                } else if (i11 <= 10) {
                    short[] sArr5 = this.M;
                    sArr5[34] = (short) (sArr5[34] + 1);
                } else {
                    short[] sArr6 = this.M;
                    sArr6[36] = (short) (sArr6[36] + 1);
                }
                if (s9 == 0) {
                    s8 = s7;
                    i8 = 138;
                } else if (s7 == s9) {
                    i8 = 6;
                    s8 = s7;
                } else {
                    s8 = s7;
                    i8 = 7;
                    i9 = 4;
                    i11 = 0;
                }
                i9 = 3;
                i11 = 0;
            }
            s7 = s9;
        }
    }

    void G(int i7, int i8, int i9) {
        H(i7 - 257, 5);
        int i10 = i8 - 1;
        H(i10, 5);
        H(i9 - 4, 4);
        for (int i11 = 0; i11 < i9; i11++) {
            H(this.M[(n.f12978g[i11] * 2) + 1], 3);
        }
        J(this.K, i7 - 1);
        J(this.L, i10);
    }

    void H(int i7, int i8) {
        int i9 = this.f12846f0;
        if (i9 <= 16 - i8) {
            this.f12844e0 = (short) (((i7 << i9) & 65535) | this.f12844e0);
            this.f12846f0 = i9 + i8;
            return;
        }
        short s7 = (short) (((i7 << i9) & 65535) | this.f12844e0);
        this.f12844e0 = s7;
        E(s7);
        int i10 = this.f12846f0;
        this.f12844e0 = (short) (i7 >>> (16 - i10));
        this.f12846f0 = i10 + (i8 - 16);
    }

    final void I(int i7, short[] sArr) {
        int i8 = i7 * 2;
        H(sArr[i8] & 65535, sArr[i8 + 1] & 65535);
    }

    void J(short[] sArr, int i7) {
        int i8;
        int i9;
        int i10 = 1;
        short s7 = sArr[1];
        if (s7 == 0) {
            i8 = 138;
            i9 = 3;
        } else {
            i8 = 7;
            i9 = 4;
        }
        short s8 = -1;
        int i11 = 0;
        int i12 = 0;
        while (i11 <= i7) {
            i11++;
            short s9 = sArr[(i11 * 2) + i10];
            int i13 = i12 + 1;
            if (i13 >= i8 || s7 != s9) {
                if (i13 < i9) {
                    do {
                        I(s7, this.M);
                        i13--;
                    } while (i13 != 0);
                } else if (s7 != 0) {
                    if (s7 != s8) {
                        I(s7, this.M);
                    } else {
                        i12 = i13;
                    }
                    I(16, this.M);
                    H(i12 - 3, 2);
                } else if (i13 <= 10) {
                    I(17, this.M);
                    H(i12 - 2, 3);
                } else {
                    I(18, this.M);
                    H(i12 - 10, 7);
                }
                if (s9 == 0) {
                    s8 = s7;
                    i8 = 138;
                } else if (s7 == s9) {
                    i8 = 6;
                    s8 = s7;
                } else {
                    s8 = s7;
                    i8 = 7;
                    i9 = 4;
                    i12 = 0;
                }
                i9 = 3;
                i12 = 0;
            } else {
                i12 = i13;
            }
            s7 = s9;
            i10 = 1;
        }
    }

    void K() {
        int i7 = 0;
        int i8 = 0;
        while (i7 < 7) {
            i8 += this.K[i7 * 2];
            i7++;
        }
        int i9 = 0;
        while (i7 < 128) {
            i9 += this.K[i7 * 2];
            i7++;
        }
        while (i7 < 256) {
            i8 += this.K[i7 * 2];
            i7++;
        }
        this.f12849h = (byte) (i8 <= (i9 >>> 2) ? 1 : 0);
    }

    void M() {
        n nVar = this.N;
        nVar.f12983a = this.K;
        nVar.f12985c = m.f12967h;
        n nVar2 = this.O;
        nVar2.f12983a = this.L;
        nVar2.f12985c = m.f12968i;
        n nVar3 = this.P;
        nVar3.f12983a = this.M;
        nVar3.f12985c = m.f12969j;
        this.f12844e0 = (short) 0;
        this.f12846f0 = 0;
        this.f12842d0 = 8;
        x();
    }

    void a() {
        H(2, 3);
        short[] sArr = m.f12965f;
        I(256, sArr);
        e();
        if ((this.f12842d0 + 11) - this.f12846f0 < 9) {
            H(2, 3);
            I(256, sArr);
            e();
        }
        this.f12842d0 = 7;
    }

    void b(int i7, int i8, boolean z7) {
        int i9;
        int iG;
        int i10;
        if (this.G > 0) {
            if (this.f12849h == 2) {
                K();
            }
            this.N.b(this);
            this.O.b(this);
            iG = g();
            i9 = (this.f12836a0 + 10) >>> 3;
            i10 = (this.f12838b0 + 10) >>> 3;
            if (i10 <= i9) {
                i9 = i10;
            }
        } else {
            i9 = i8 + 5;
            iG = 0;
            i10 = i9;
        }
        if (i8 + 4 <= i9 && i7 != -1) {
            c(i7, i8, z7);
        } else if (i10 == i9) {
            H((z7 ? 1 : 0) + 2, 3);
            h(m.f12965f, m.f12966g);
        } else {
            H((z7 ? 1 : 0) + 4, 3);
            G(this.N.f12984b + 1, this.O.f12984b + 1, iG + 1);
            h(this.K, this.L);
        }
        x();
        if (z7) {
            f();
        }
    }

    void c(int i7, int i8, boolean z7) {
        H(z7 ? 1 : 0, 3);
        i(i7, i8, true);
    }

    public Object clone() {
        d dVar = (d) super.clone();
        dVar.f12839c = r(dVar.f12839c);
        dVar.Z = dVar.Z;
        dVar.W = r(dVar.W);
        dVar.f12855n = r(dVar.f12855n);
        dVar.f12857p = t(dVar.f12857p);
        dVar.f12858q = t(dVar.f12858q);
        dVar.K = t(dVar.K);
        dVar.L = t(dVar.L);
        dVar.M = t(dVar.M);
        dVar.Q = t(dVar.Q);
        dVar.R = t(dVar.R);
        dVar.S = s(dVar.S);
        dVar.V = r(dVar.V);
        dVar.N.f12983a = dVar.K;
        dVar.O.f12983a = dVar.L;
        dVar.P.f12983a = dVar.M;
        h hVar = dVar.f12848g0;
        if (hVar != null) {
            dVar.f12848g0 = (h) hVar.clone();
        }
        return dVar;
    }

    boolean d(int i7, int i8) {
        byte[] bArr = this.f12839c;
        int i9 = this.Z;
        int i10 = this.Y;
        bArr[(i10 * 2) + i9] = (byte) (i7 >>> 8);
        bArr[i9 + (i10 * 2) + 1] = (byte) i7;
        this.W[i10] = (byte) i8;
        this.Y = i10 + 1;
        if (i7 == 0) {
            short[] sArr = this.K;
            int i11 = i8 * 2;
            sArr[i11] = (short) (sArr[i11] + 1);
        } else {
            this.f12840c0++;
            short[] sArr2 = this.K;
            int i12 = (n.f12980i[i8] + 257) * 2;
            sArr2[i12] = (short) (sArr2[i12] + 1);
            short[] sArr3 = this.L;
            int iC = n.c(i7 - 1) * 2;
            sArr3[iC] = (short) (sArr3[iC] + 1);
        }
        int i13 = this.Y;
        if ((i13 & 8191) == 0 && this.G > 2) {
            int i14 = i13 * 8;
            int i15 = this.A - this.f12864w;
            for (int i16 = 0; i16 < 30; i16++) {
                i14 = (int) (((long) i14) + (((long) this.L[i16 * 2]) * (((long) n.f12976e[i16]) + 5)));
            }
            int i17 = i14 >>> 3;
            if (this.f12840c0 < this.Y / 2 && i17 < i15 / 2) {
                return true;
            }
        }
        return this.Y == this.X - 1;
    }

    void e() {
        int i7 = this.f12846f0;
        if (i7 == 16) {
            E(this.f12844e0);
            this.f12844e0 = (short) 0;
            this.f12846f0 = 0;
        } else if (i7 >= 8) {
            C((byte) this.f12844e0);
            this.f12844e0 = (short) (this.f12844e0 >>> 8);
            this.f12846f0 -= 8;
        }
    }

    void f() {
        int i7 = this.f12846f0;
        if (i7 > 8) {
            E(this.f12844e0);
        } else if (i7 > 0) {
            C((byte) this.f12844e0);
        }
        this.f12844e0 = (short) 0;
        this.f12846f0 = 0;
    }

    int g() {
        F(this.K, this.N.f12984b);
        F(this.L, this.O.f12984b);
        this.P.b(this);
        int i7 = 18;
        while (i7 >= 3 && this.M[(n.f12978g[i7] * 2) + 1] == 0) {
            i7--;
        }
        this.f12836a0 += ((i7 + 1) * 3) + 14;
        return i7;
    }

    void h(short[] sArr, short[] sArr2) {
        if (this.Y != 0) {
            int i7 = 0;
            do {
                byte[] bArr = this.f12839c;
                int i8 = this.Z;
                int i9 = i7 * 2;
                int i10 = (bArr[i8 + i9 + 1] & 255) | ((bArr[i8 + i9] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK);
                int i11 = this.W[i7] & 255;
                i7++;
                if (i10 == 0) {
                    I(i11, sArr);
                } else {
                    byte b8 = n.f12980i[i11];
                    I(b8 + 257, sArr);
                    int i12 = n.f12975d[b8];
                    if (i12 != 0) {
                        H(i11 - n.f12981j[b8], i12);
                    }
                    int i13 = i10 - 1;
                    int iC = n.c(i13);
                    I(iC, sArr2);
                    int i14 = n.f12976e[iC];
                    if (i14 != 0) {
                        H(i13 - n.f12982k[iC], i14);
                    }
                }
            } while (i7 < this.Y);
        }
        I(256, sArr);
        this.f12842d0 = sArr[513];
    }

    void i(int i7, int i8, boolean z7) {
        f();
        this.f12842d0 = 8;
        if (z7) {
            E((short) i8);
            E((short) (~i8));
        }
        D(this.f12855n, i7, i8);
    }

    int j(int i7) {
        int i8;
        if (i7 <= 4 && i7 >= 0) {
            p pVar = this.f12835a;
            if (pVar.f12998e != null && ((pVar.f12994a != null || pVar.f12996c == 0) && ((i8 = this.f12837b) != 666 || i7 == 4))) {
                if (pVar.f13000g == 0) {
                    pVar.f13002i = f12834i0[7];
                    return -5;
                }
                int i9 = this.f12851j;
                this.f12851j = i7;
                if (i8 == 42) {
                    if (this.f12847g == 2) {
                        w().a(this);
                        this.f12837b = 113;
                        this.f12835a.f13006m.b();
                    } else {
                        int i10 = (((this.f12853l - 8) << 4) + 8) << 8;
                        int i11 = ((this.G - 1) & 255) >> 1;
                        if (i11 > 3) {
                            i11 = 3;
                        }
                        int i12 = i10 | (i11 << 6);
                        if (this.A != 0) {
                            i12 |= 32;
                        }
                        this.f12837b = 113;
                        B(i12 + (31 - (i12 % 31)));
                        if (this.A != 0) {
                            long value = this.f12835a.f13006m.getValue();
                            B((int) (value >>> 16));
                            B((int) (value & WebSocketProtocol.PAYLOAD_SHORT_MAX));
                        }
                        this.f12835a.f13006m.b();
                    }
                }
                if (this.f12845f != 0) {
                    this.f12835a.e();
                    if (this.f12835a.f13000g == 0) {
                        this.f12851j = -1;
                        return 0;
                    }
                } else {
                    p pVar2 = this.f12835a;
                    if (pVar2.f12996c == 0 && i7 <= i9 && i7 != 4) {
                        pVar2.f13002i = f12834i0[7];
                        return -5;
                    }
                }
                int i13 = this.f12837b;
                if (i13 == 666) {
                    p pVar3 = this.f12835a;
                    if (pVar3.f12996c != 0) {
                        pVar3.f13002i = f12834i0[7];
                        return -5;
                    }
                }
                if (this.f12835a.f12996c != 0 || this.C != 0 || (i7 != 0 && i13 != 666)) {
                    int i14 = f12833h0[this.G].f12872e;
                    int iP = i14 != 0 ? i14 != 1 ? i14 != 2 ? -1 : p(i7) : o(i7) : q(i7);
                    if (iP == 2 || iP == 3) {
                        this.f12837b = 666;
                    }
                    if (iP == 0 || iP == 2) {
                        if (this.f12835a.f13000g == 0) {
                            this.f12851j = -1;
                        }
                        return 0;
                    }
                    if (iP == 1) {
                        if (i7 == 1) {
                            a();
                        } else {
                            c(0, 0, false);
                            if (i7 == 3) {
                                for (int i15 = 0; i15 < this.f12860s; i15++) {
                                    this.f12858q[i15] = 0;
                                }
                            }
                        }
                        this.f12835a.e();
                        if (this.f12835a.f13000g == 0) {
                            this.f12851j = -1;
                            return 0;
                        }
                    }
                }
                if (i7 != 4) {
                    return 0;
                }
                int i16 = this.f12847g;
                if (i16 <= 0) {
                    return 1;
                }
                if (i16 == 2) {
                    long value2 = this.f12835a.f13006m.getValue();
                    C((byte) (value2 & 255));
                    C((byte) ((value2 >> 8) & 255));
                    C((byte) ((value2 >> 16) & 255));
                    C((byte) ((value2 >> 24) & 255));
                    C((byte) (this.f12835a.f12997d & 255));
                    C((byte) ((this.f12835a.f12997d >> 8) & 255));
                    C((byte) ((this.f12835a.f12997d >> 16) & 255));
                    C((byte) (255 & (this.f12835a.f12997d >> 24)));
                    w().b(value2);
                } else {
                    long value3 = this.f12835a.f13006m.getValue();
                    B((int) (value3 >>> 16));
                    B((int) (value3 & WebSocketProtocol.PAYLOAD_SHORT_MAX));
                }
                this.f12835a.e();
                int i17 = this.f12847g;
                if (i17 > 0) {
                    this.f12847g = -i17;
                }
                return this.f12845f != 0 ? 0 : 1;
            }
            pVar.f13002i = f12834i0[4];
        }
        return -2;
    }

    int k() {
        int i7 = this.f12837b;
        if (i7 != 42 && i7 != 113 && i7 != 666) {
            return -2;
        }
        this.f12839c = null;
        this.W = null;
        this.f12858q = null;
        this.f12857p = null;
        this.f12855n = null;
        return i7 == 113 ? -3 : 0;
    }

    int l(int i7, int i8) {
        return m(i7, 8, i8, 8, 0);
    }

    int n() {
        p pVar = this.f12835a;
        pVar.f13001h = 0L;
        pVar.f12997d = 0L;
        pVar.f13002i = null;
        pVar.f13005l = 2;
        this.f12845f = 0;
        this.f12843e = 0;
        int i7 = this.f12847g;
        if (i7 < 0) {
            this.f12847g = -i7;
        }
        this.f12837b = this.f12847g == 0 ? 113 : 42;
        pVar.f13006m.b();
        this.f12851j = 0;
        M();
        y();
        return 0;
    }

    int o(int i7) {
        boolean zD;
        int i8;
        int i9;
        int i10;
        int i11 = 0;
        while (true) {
            if (this.C < 262) {
                u();
                int i12 = this.C;
                if (i12 < 262 && i7 == 0) {
                    return 0;
                }
                if (i12 == 0) {
                    v(i7 == 4);
                    return this.f12835a.f13000g == 0 ? i7 == 4 ? 2 : 0 : i7 == 4 ? 3 : 1;
                }
            }
            if (this.C >= 3) {
                int i13 = this.f12859r << this.f12863v;
                byte[] bArr = this.f12855n;
                int i14 = this.A;
                int i15 = (i13 ^ (bArr[i14 + 2] & 255)) & this.f12862u;
                this.f12859r = i15;
                short[] sArr = this.f12858q;
                short s7 = sArr[i15];
                this.f12857p[this.f12854m & i14] = s7;
                sArr[i15] = (short) i14;
                i11 = s7 & 65535;
            }
            if (i11 != 0 && ((this.A - i11) & 65535) <= this.f12852k - 262 && this.H != 2) {
                this.f12865x = z(i11);
            }
            int i16 = this.f12865x;
            if (i16 >= 3) {
                zD = d(this.A - this.B, i16 - 3);
                int i17 = this.C;
                int i18 = this.f12865x;
                int i19 = i17 - i18;
                this.C = i19;
                if (i18 > this.F || i19 < 3) {
                    int i20 = this.A + i18;
                    this.A = i20;
                    this.f12865x = 0;
                    byte[] bArr2 = this.f12855n;
                    this.f12859r = ((bArr2[i20 + 1] & 255) ^ ((bArr2[i20] & 255) << this.f12863v)) & this.f12862u;
                } else {
                    this.f12865x = i18 - 1;
                    do {
                        i8 = this.A;
                        int i21 = i8 + 1;
                        this.A = i21;
                        int i22 = ((this.f12859r << this.f12863v) ^ (this.f12855n[i8 + 3] & 255)) & this.f12862u;
                        this.f12859r = i22;
                        short[] sArr2 = this.f12858q;
                        short s8 = sArr2[i22];
                        i9 = s8 & 65535;
                        this.f12857p[this.f12854m & i21] = s8;
                        sArr2[i22] = (short) i21;
                        i10 = this.f12865x - 1;
                        this.f12865x = i10;
                    } while (i10 != 0);
                    this.A = i8 + 2;
                    i11 = i9;
                }
            } else {
                zD = d(0, this.f12855n[this.A] & 255);
                this.C--;
                this.A++;
            }
            if (zD) {
                v(false);
                if (this.f12835a.f13000g == 0) {
                    return 0;
                }
            }
        }
    }

    int p(int i7) {
        int i8;
        int i9;
        int i10 = 0;
        while (true) {
            if (this.C < 262) {
                u();
                int i11 = this.C;
                if (i11 < 262 && i7 == 0) {
                    return 0;
                }
                if (i11 == 0) {
                    if (this.f12867z != 0) {
                        d(0, this.f12855n[this.A - 1] & 255);
                        this.f12867z = 0;
                    }
                    v(i7 == 4);
                    return this.f12835a.f13000g == 0 ? i7 == 4 ? 2 : 0 : i7 == 4 ? 3 : 1;
                }
            }
            if (this.C >= 3) {
                int i12 = this.f12859r << this.f12863v;
                byte[] bArr = this.f12855n;
                int i13 = this.A;
                int i14 = (i12 ^ (bArr[i13 + 2] & 255)) & this.f12862u;
                this.f12859r = i14;
                short[] sArr = this.f12858q;
                short s7 = sArr[i14];
                this.f12857p[this.f12854m & i13] = s7;
                sArr[i14] = (short) i13;
                i10 = s7 & 65535;
            }
            int i15 = this.f12865x;
            this.D = i15;
            this.f12866y = this.B;
            this.f12865x = 2;
            if (i10 != 0 && i15 < this.F && ((this.A - i10) & 65535) <= this.f12852k - 262) {
                if (this.H != 2) {
                    this.f12865x = z(i10);
                }
                int i16 = this.f12865x;
                if (i16 <= 5 && (this.H == 1 || (i16 == 3 && this.A - this.B > 4096))) {
                    this.f12865x = 2;
                }
            }
            int i17 = this.D;
            if (i17 >= 3 && this.f12865x <= i17) {
                int i18 = this.A;
                int i19 = (this.C + i18) - 3;
                boolean zD = d((i18 - 1) - this.f12866y, i17 - 3);
                int i20 = this.C;
                int i21 = this.D;
                this.C = i20 - (i21 - 1);
                this.D = i21 - 2;
                do {
                    i8 = this.A;
                    int i22 = i8 + 1;
                    this.A = i22;
                    if (i22 <= i19) {
                        int i23 = ((this.f12859r << this.f12863v) ^ (this.f12855n[i8 + 3] & 255)) & this.f12862u;
                        this.f12859r = i23;
                        short[] sArr2 = this.f12858q;
                        short s8 = sArr2[i23];
                        this.f12857p[this.f12854m & i22] = s8;
                        sArr2[i23] = (short) i22;
                        i10 = s8 & 65535;
                    }
                    i9 = this.D - 1;
                    this.D = i9;
                } while (i9 != 0);
                this.f12867z = 0;
                this.f12865x = 2;
                this.A = i8 + 2;
                if (zD) {
                    v(false);
                    if (this.f12835a.f13000g == 0) {
                        return 0;
                    }
                } else {
                    continue;
                }
            } else if (this.f12867z != 0) {
                if (d(0, this.f12855n[this.A - 1] & 255)) {
                    v(false);
                }
                this.A++;
                this.C--;
                if (this.f12835a.f13000g == 0) {
                    return 0;
                }
            } else {
                this.f12867z = 1;
                this.A++;
                this.C--;
            }
        }
    }

    int q(int i7) {
        int i8 = this.f12841d;
        int i9 = 65535 > i8 + (-5) ? i8 - 5 : 65535;
        while (true) {
            if (this.C <= 1) {
                u();
                int i10 = this.C;
                if (i10 == 0 && i7 == 0) {
                    return 0;
                }
                if (i10 == 0) {
                    v(i7 == 4);
                    return this.f12835a.f13000g == 0 ? i7 == 4 ? 2 : 0 : i7 == 4 ? 3 : 1;
                }
            }
            int i11 = this.A + this.C;
            this.A = i11;
            this.C = 0;
            int i12 = this.f12864w + i9;
            if (i11 == 0 || i11 >= i12) {
                this.C = i11 - i12;
                this.A = i12;
                v(false);
                if (this.f12835a.f13000g == 0) {
                    return 0;
                }
            }
            if (this.A - this.f12864w >= this.f12852k - 262) {
                v(false);
                if (this.f12835a.f13000g == 0) {
                    return 0;
                }
            }
        }
    }

    void u() {
        int i7;
        int i8;
        do {
            int i9 = this.f12856o;
            int i10 = this.C;
            int i11 = this.A;
            int i12 = (i9 - i10) - i11;
            if (i12 == 0 && i11 == 0 && i10 == 0) {
                i12 = this.f12852k;
            } else if (i12 == -1) {
                i12--;
            } else {
                int i13 = this.f12852k;
                if (i11 >= (i13 + i13) - 262) {
                    byte[] bArr = this.f12855n;
                    System.arraycopy(bArr, i13, bArr, 0, i13);
                    int i14 = this.B;
                    int i15 = this.f12852k;
                    this.B = i14 - i15;
                    this.A -= i15;
                    this.f12864w -= i15;
                    int i16 = this.f12860s;
                    int i17 = i16;
                    do {
                        short[] sArr = this.f12858q;
                        i16--;
                        int i18 = sArr[i16] & 65535;
                        i7 = this.f12852k;
                        sArr[i16] = i18 >= i7 ? (short) (i18 - i7) : (short) 0;
                        i17--;
                    } while (i17 != 0);
                    int i19 = i7;
                    do {
                        short[] sArr2 = this.f12857p;
                        i7--;
                        int i20 = sArr2[i7] & 65535;
                        i8 = this.f12852k;
                        sArr2[i7] = i20 >= i8 ? (short) (i20 - i8) : (short) 0;
                        i19--;
                    } while (i19 != 0);
                    i12 += i8;
                }
            }
            p pVar = this.f12835a;
            if (pVar.f12996c == 0) {
                return;
            }
            int iK = this.C + pVar.k(this.f12855n, this.A + this.C, i12);
            this.C = iK;
            if (iK >= 3) {
                byte[] bArr2 = this.f12855n;
                int i21 = this.A;
                this.f12859r = ((bArr2[i21 + 1] & 255) ^ ((bArr2[i21] & 255) << this.f12863v)) & this.f12862u;
            }
            if (iK >= 262) {
                return;
            }
        } while (this.f12835a.f12996c != 0);
    }

    void v(boolean z7) {
        int i7 = this.f12864w;
        b(i7 >= 0 ? i7 : -1, this.A - i7, z7);
        this.f12864w = this.A;
        this.f12835a.e();
    }

    synchronized h w() {
        try {
            if (this.f12848g0 == null) {
                this.f12848g0 = new h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f12848g0;
    }

    void x() {
        for (int i7 = 0; i7 < 286; i7++) {
            this.K[i7 * 2] = 0;
        }
        for (int i8 = 0; i8 < 30; i8++) {
            this.L[i8 * 2] = 0;
        }
        for (int i9 = 0; i9 < 19; i9++) {
            this.M[i9 * 2] = 0;
        }
        this.K[512] = 1;
        this.f12838b0 = 0;
        this.f12836a0 = 0;
        this.f12840c0 = 0;
        this.Y = 0;
    }

    void y() {
        this.f12856o = this.f12852k * 2;
        this.f12858q[this.f12860s - 1] = 0;
        for (int i7 = 0; i7 < this.f12860s - 1; i7++) {
            this.f12858q[i7] = 0;
        }
        a aVar = f12833h0[this.G];
        this.F = aVar.f12869b;
        this.I = aVar.f12868a;
        this.J = aVar.f12870c;
        this.E = aVar.f12871d;
        this.A = 0;
        this.f12864w = 0;
        this.C = 0;
        this.D = 2;
        this.f12865x = 2;
        this.f12867z = 0;
        this.f12859r = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b6, code lost:
    
        r14 = r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int z(int r19) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x4.d.z(int):int");
    }
}
