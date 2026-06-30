package k0;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.fragment.app.FragmentTransaction;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import k0.a;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f8704w = "e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f8705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f8706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer f8707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f8708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f8709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f8711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private short[] f8712h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f8713i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f8714j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f8715k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int[] f8716l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f8717m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c f8718n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a.InterfaceC0079a f8719o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Bitmap f8720p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f8721q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f8722r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f8723s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f8724t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f8725u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f8726v;

    public e(a.InterfaceC0079a interfaceC0079a, c cVar, ByteBuffer byteBuffer, int i7) {
        this(interfaceC0079a);
        p(cVar, byteBuffer, i7);
    }

    private int i(int i7, int i8, int i9) {
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = i7; i15 < this.f8723s + i7; i15++) {
            byte[] bArr = this.f8715k;
            if (i15 >= bArr.length || i15 >= i8) {
                break;
            }
            int i16 = this.f8705a[bArr[i15] & 255];
            if (i16 != 0) {
                i10 += (i16 >> 24) & 255;
                i11 += (i16 >> 16) & 255;
                i12 += (i16 >> 8) & 255;
                i13 += i16 & 255;
                i14++;
            }
        }
        int i17 = i7 + i9;
        for (int i18 = i17; i18 < this.f8723s + i17; i18++) {
            byte[] bArr2 = this.f8715k;
            if (i18 >= bArr2.length || i18 >= i8) {
                break;
            }
            int i19 = this.f8705a[bArr2[i18] & 255];
            if (i19 != 0) {
                i10 += (i19 >> 24) & 255;
                i11 += (i19 >> 16) & 255;
                i12 += (i19 >> 8) & 255;
                i13 += i19 & 255;
                i14++;
            }
        }
        if (i14 == 0) {
            return 0;
        }
        return ((i10 / i14) << 24) | ((i11 / i14) << 16) | ((i12 / i14) << 8) | (i13 / i14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v27, types: [short] */
    /* JADX WARN: Type inference failed for: r1v29 */
    private void j(b bVar) {
        int i7;
        int i8;
        int i9;
        short s7;
        this.f8710f = 0;
        this.f8711g = 0;
        if (bVar != null) {
            this.f8707c.position(bVar.f8685j);
        }
        if (bVar == null) {
            c cVar = this.f8718n;
            i7 = cVar.f8692f;
            i8 = cVar.f8693g;
        } else {
            i7 = bVar.f8678c;
            i8 = bVar.f8679d;
        }
        int i10 = i7 * i8;
        byte[] bArr = this.f8715k;
        if (bArr == null || bArr.length < i10) {
            this.f8715k = this.f8719o.c(i10);
        }
        if (this.f8712h == null) {
            this.f8712h = new short[4096];
        }
        if (this.f8713i == null) {
            this.f8713i = new byte[4096];
        }
        if (this.f8714j == null) {
            this.f8714j = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
        }
        int iN = n();
        int i11 = 1;
        int i12 = 1 << iN;
        int i13 = i12 + 1;
        int i14 = i12 + 2;
        int i15 = iN + 1;
        int i16 = (1 << i15) - 1;
        for (int i17 = 0; i17 < i12; i17++) {
            this.f8712h[i17] = 0;
            this.f8713i[i17] = (byte) i17;
        }
        int i18 = -1;
        int i19 = i15;
        int i20 = 0;
        int iM = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = i14;
        int i28 = i16;
        int i29 = -1;
        while (true) {
            if (i20 >= i10) {
                break;
            }
            int i30 = 3;
            if (iM == 0) {
                iM = m();
                if (iM <= 0) {
                    this.f8722r = 3;
                    break;
                }
                i21 = 0;
            }
            i23 += (this.f8708d[i21] & 255) << i22;
            i22 += 8;
            i21 += i11;
            iM += i18;
            int i31 = i27;
            int i32 = i19;
            int i33 = i29;
            int i34 = i25;
            while (i22 >= i32) {
                int i35 = i23 & i28;
                i23 >>= i32;
                i22 -= i32;
                if (i35 != i12) {
                    if (i35 > i31) {
                        this.f8722r = i30;
                    } else if (i35 != i13) {
                        int i36 = i15;
                        int i37 = i33;
                        if (i37 == -1) {
                            this.f8714j[i26] = this.f8713i[i35];
                            i33 = i35;
                            i34 = i33;
                            i15 = i36;
                            i26++;
                            i30 = 3;
                            i18 = -1;
                        } else {
                            if (i35 >= i31) {
                                i9 = i13;
                                this.f8714j[i26] = (byte) i34;
                                s7 = i37;
                                i26++;
                            } else {
                                i9 = i13;
                                s7 = i35;
                            }
                            while (s7 >= i12) {
                                this.f8714j[i26] = this.f8713i[s7];
                                s7 = this.f8712h[s7];
                                i26++;
                                i12 = i12;
                            }
                            int i38 = i12;
                            byte[] bArr2 = this.f8713i;
                            int i39 = bArr2[s7] & 255;
                            int i40 = i26 + 1;
                            int i41 = i14;
                            byte b8 = (byte) i39;
                            this.f8714j[i26] = b8;
                            if (i31 < 4096) {
                                this.f8712h[i31] = (short) i37;
                                bArr2[i31] = b8;
                                i31++;
                                if ((i31 & i28) == 0 && i31 < 4096) {
                                    i32++;
                                    i28 += i31;
                                }
                            }
                            i26 = i40;
                            while (i26 > 0) {
                                i26--;
                                this.f8715k[i24] = this.f8714j[i26];
                                i20++;
                                i24++;
                            }
                            i33 = i35;
                            i12 = i38;
                            i13 = i9;
                            i14 = i41;
                            i30 = 3;
                            i18 = -1;
                            i34 = i39;
                            i15 = i36;
                        }
                    }
                    i27 = i31;
                    i19 = i32;
                    i29 = i33;
                    i25 = i34;
                    i11 = 1;
                    i18 = -1;
                    break;
                }
                i32 = i15;
                i31 = i14;
                i28 = i16;
                i18 = -1;
                i33 = -1;
            }
            i29 = i33;
            i27 = i31;
            i19 = i32;
            i25 = i34;
            i13 = i13;
            i11 = 1;
        }
        for (int i42 = i24; i42 < i10; i42++) {
            this.f8715k[i42] = 0;
        }
    }

    private Bitmap l() {
        Bitmap bitmapA = this.f8719o.a(this.f8725u, this.f8724t, this.f8726v ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        bitmapA.setHasAlpha(true);
        return bitmapA;
    }

    private int m() {
        int iN = n();
        if (iN > 0) {
            try {
                if (this.f8708d == null) {
                    this.f8708d = this.f8719o.c(255);
                }
                int i7 = this.f8710f;
                int i8 = this.f8711g;
                int i9 = i7 - i8;
                if (i9 >= iN) {
                    System.arraycopy(this.f8709e, i8, this.f8708d, 0, iN);
                    this.f8711g += iN;
                } else if (this.f8707c.remaining() + i9 >= iN) {
                    System.arraycopy(this.f8709e, this.f8711g, this.f8708d, 0, i9);
                    this.f8711g = this.f8710f;
                    o();
                    int i10 = iN - i9;
                    System.arraycopy(this.f8709e, 0, this.f8708d, i9, i10);
                    this.f8711g += i10;
                } else {
                    this.f8722r = 1;
                }
            } catch (Exception e8) {
                Log.w(f8704w, "Error Reading Block", e8);
                this.f8722r = 1;
            }
        }
        return iN;
    }

    private int n() {
        try {
            o();
            byte[] bArr = this.f8709e;
            int i7 = this.f8711g;
            this.f8711g = i7 + 1;
            return bArr[i7] & 255;
        } catch (Exception unused) {
            this.f8722r = 1;
            return 0;
        }
    }

    private void o() {
        if (this.f8710f > this.f8711g) {
            return;
        }
        if (this.f8709e == null) {
            this.f8709e = this.f8719o.c(16384);
        }
        this.f8711g = 0;
        int iMin = Math.min(this.f8707c.remaining(), 16384);
        this.f8710f = iMin;
        this.f8707c.get(this.f8709e, 0, iMin);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.graphics.Bitmap q(k0.b r18, k0.b r19) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.e.q(k0.b, k0.b):android.graphics.Bitmap");
    }

    @Override // k0.a
    public int a() {
        return this.f8717m;
    }

    @Override // k0.a
    public synchronized Bitmap b() {
        try {
            if (this.f8718n.f8689c <= 0 || this.f8717m < 0) {
                String str = f8704w;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "Unable to decode frame, frameCount=" + this.f8718n.f8689c + ", framePointer=" + this.f8717m);
                }
                this.f8722r = 1;
            }
            int i7 = this.f8722r;
            if (i7 != 1 && i7 != 2) {
                this.f8722r = 0;
                b bVar = (b) this.f8718n.f8691e.get(this.f8717m);
                int i8 = this.f8717m - 1;
                b bVar2 = i8 >= 0 ? (b) this.f8718n.f8691e.get(i8) : null;
                int[] iArr = bVar.f8686k;
                if (iArr == null) {
                    iArr = this.f8718n.f8687a;
                }
                this.f8705a = iArr;
                if (iArr != null) {
                    if (bVar.f8681f) {
                        System.arraycopy(iArr, 0, this.f8706b, 0, iArr.length);
                        int[] iArr2 = this.f8706b;
                        this.f8705a = iArr2;
                        iArr2[bVar.f8683h] = 0;
                    }
                    return q(bVar, bVar2);
                }
                String str2 = f8704w;
                if (Log.isLoggable(str2, 3)) {
                    Log.d(str2, "No valid color table found for frame #" + this.f8717m);
                }
                this.f8722r = 1;
                return null;
            }
            String str3 = f8704w;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to decode frame, status=" + this.f8722r);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // k0.a
    public void c() {
        this.f8717m = (this.f8717m + 1) % this.f8718n.f8689c;
    }

    @Override // k0.a
    public void clear() {
        this.f8718n = null;
        byte[] bArr = this.f8715k;
        if (bArr != null) {
            this.f8719o.b(bArr);
        }
        int[] iArr = this.f8716l;
        if (iArr != null) {
            this.f8719o.d(iArr);
        }
        Bitmap bitmap = this.f8720p;
        if (bitmap != null) {
            this.f8719o.f(bitmap);
        }
        this.f8720p = null;
        this.f8707c = null;
        this.f8726v = false;
        byte[] bArr2 = this.f8708d;
        if (bArr2 != null) {
            this.f8719o.b(bArr2);
        }
        byte[] bArr3 = this.f8709e;
        if (bArr3 != null) {
            this.f8719o.b(bArr3);
        }
    }

    @Override // k0.a
    public int d() {
        return this.f8718n.f8689c;
    }

    @Override // k0.a
    public int e() {
        int i7;
        if (this.f8718n.f8689c <= 0 || (i7 = this.f8717m) < 0) {
            return 0;
        }
        return k(i7);
    }

    @Override // k0.a
    public int f() {
        return this.f8707c.limit() + this.f8715k.length + (this.f8716l.length * 4);
    }

    @Override // k0.a
    public ByteBuffer g() {
        return this.f8707c;
    }

    @Override // k0.a
    public void h() {
        this.f8717m = -1;
    }

    public int k(int i7) {
        if (i7 >= 0) {
            c cVar = this.f8718n;
            if (i7 < cVar.f8689c) {
                return ((b) cVar.f8691e.get(i7)).f8684i;
            }
        }
        return -1;
    }

    public synchronized void p(c cVar, ByteBuffer byteBuffer, int i7) {
        try {
            if (i7 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i7);
            }
            int iHighestOneBit = Integer.highestOneBit(i7);
            this.f8722r = 0;
            this.f8718n = cVar;
            this.f8726v = false;
            this.f8717m = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f8707c = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f8707c.order(ByteOrder.LITTLE_ENDIAN);
            this.f8721q = false;
            Iterator it = cVar.f8691e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((b) it.next()).f8682g == 3) {
                    this.f8721q = true;
                    break;
                }
            }
            this.f8723s = iHighestOneBit;
            int i8 = cVar.f8692f;
            this.f8725u = i8 / iHighestOneBit;
            int i9 = cVar.f8693g;
            this.f8724t = i9 / iHighestOneBit;
            this.f8715k = this.f8719o.c(i8 * i9);
            this.f8716l = this.f8719o.e(this.f8725u * this.f8724t);
        } catch (Throwable th) {
            throw th;
        }
    }

    public e(a.InterfaceC0079a interfaceC0079a) {
        this.f8706b = new int[256];
        this.f8710f = 0;
        this.f8711g = 0;
        this.f8719o = interfaceC0079a;
        this.f8718n = new c();
    }
}
