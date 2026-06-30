package x4;

import java.io.ByteArrayOutputStream;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes.dex */
final class l {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static byte[] f12948o = {0, 0, -1, -1};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f12949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f12950b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    long f12952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f12953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f12954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f12955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    i f12956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p f12957i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12958j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f12951c = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f12959k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte[] f12960l = new byte[4];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    h f12961m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ByteArrayOutputStream f12962n = null;

    class a extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12963a;

        a(int i7) {
            this.f12963a = i7;
        }
    }

    l(p pVar) {
        this.f12957i = pVar;
    }

    private void a(int i7, long j7) {
        for (int i8 = 0; i8 < i7; i8++) {
            this.f12960l[i8] = (byte) (255 & j7);
            j7 >>= 8;
        }
        this.f12957i.f13006m.update(this.f12960l, 0, i7);
    }

    private int f(int i7, int i8) throws a {
        if (this.f12962n == null) {
            this.f12962n = new ByteArrayOutputStream();
        }
        while (this.f12952d > 0) {
            p pVar = this.f12957i;
            int i9 = pVar.f12996c;
            if (i9 == 0) {
                throw new a(i7);
            }
            pVar.f12996c = i9 - 1;
            pVar.f12997d++;
            byte[] bArr = pVar.f12994a;
            int i10 = pVar.f12995b;
            byte b8 = bArr[i10];
            this.f12962n.write(bArr, i10, 1);
            p pVar2 = this.f12957i;
            pVar2.f13006m.update(pVar2.f12994a, pVar2.f12995b, 1);
            this.f12957i.f12995b++;
            this.f12952d--;
            i7 = i8;
        }
        return i7;
    }

    private int g(int i7, int i8, int i9) throws a {
        if (this.f12959k == -1) {
            this.f12959k = i7;
            this.f12952d = 0L;
        }
        while (true) {
            int i10 = this.f12959k;
            if (i10 <= 0) {
                if (i7 == 2) {
                    this.f12952d &= WebSocketProtocol.PAYLOAD_SHORT_MAX;
                } else if (i7 == 4) {
                    this.f12952d &= 4294967295L;
                }
                this.f12959k = -1;
                return i8;
            }
            p pVar = this.f12957i;
            int i11 = pVar.f12996c;
            if (i11 == 0) {
                throw new a(i8);
            }
            pVar.f12996c = i11 - 1;
            pVar.f12997d++;
            long j7 = this.f12952d;
            byte[] bArr = pVar.f12994a;
            int i12 = pVar.f12995b;
            pVar.f12995b = i12 + 1;
            this.f12952d = j7 | ((long) ((bArr[i12] & 255) << ((i7 - i10) * 8)));
            this.f12959k = i10 - 1;
            i8 = i9;
        }
    }

    private int h(int i7, int i8) throws a {
        if (this.f12962n == null) {
            this.f12962n = new ByteArrayOutputStream();
        }
        while (true) {
            p pVar = this.f12957i;
            int i9 = pVar.f12996c;
            if (i9 == 0) {
                throw new a(i7);
            }
            pVar.f12996c = i9 - 1;
            pVar.f12997d++;
            byte[] bArr = pVar.f12994a;
            int i10 = pVar.f12995b;
            byte b8 = bArr[i10];
            if (b8 != 0) {
                this.f12962n.write(bArr, i10, 1);
            }
            p pVar2 = this.f12957i;
            pVar2.f13006m.update(pVar2.f12994a, pVar2.f12995b, 1);
            this.f12957i.f12995b++;
            if (b8 == 0) {
                return i8;
            }
            i7 = i8;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0421, code lost:
    
        r3 = r27.f12957i;
        r4 = r3.f12996c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0425, code lost:
    
        if (r4 != 0) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0427, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0428, code lost:
    
        r3.f12996c = r4 - 1;
        r3.f12997d++;
        r2 = r3.f12994a;
        r4 = r3.f12995b;
        r3.f12995b = r4 + 1;
        r27.f12952d = ((long) ((r2[r4] & 255) << 24)) & 4278190080L;
        r27.f12949a = 3;
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x044d, code lost:
    
        r3 = r27.f12957i;
        r4 = r3.f12996c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0451, code lost:
    
        if (r4 != 0) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0453, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0454, code lost:
    
        r3.f12996c = r4 - 1;
        r3.f12997d++;
        r6 = r27.f12952d;
        r2 = r3.f12994a;
        r4 = r3.f12995b;
        r3.f12995b = r4 + 1;
        r27.f12952d = r6 + (((long) ((r2[r4] & 255) << 16)) & 16711680);
        r27.f12949a = 4;
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0478, code lost:
    
        r3 = r27.f12957i;
        r4 = r3.f12996c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x047c, code lost:
    
        if (r4 != 0) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x047e, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x047f, code lost:
    
        r3.f12996c = r4 - 1;
        r3.f12997d++;
        r4 = r27.f12952d;
        r2 = r3.f12994a;
        r6 = r3.f12995b;
        r3.f12995b = r6 + 1;
        r27.f12952d = r4 + (((long) ((r2[r6] & 255) << 8)) & 65280);
        r27.f12949a = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x04a3, code lost:
    
        r2 = r27.f12957i;
        r3 = r2.f12996c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x04a7, code lost:
    
        if (r3 != 0) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x04a9, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x04aa, code lost:
    
        r2.f12996c = r3 - 1;
        r2.f12997d++;
        r3 = r27.f12952d;
        r0 = r2.f12994a;
        r5 = r2.f12995b;
        r2.f12995b = r5 + 1;
        r3 = r3 + (((long) r0[r5]) & 255);
        r27.f12952d = r3;
        r2.f13006m.a(r3);
        r27.f12949a = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x04cf, code lost:
    
        return 2;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0117 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:268:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0169 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x019f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x02f8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0326 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0354 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    int b(int r28) {
        /*
            Method dump skipped, instruction units count: 1292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x4.l.b(int):int");
    }

    int c() {
        i iVar = this.f12956h;
        if (iVar == null) {
            return 0;
        }
        iVar.a();
        return 0;
    }

    int d(int i7) {
        this.f12957i.f13002i = null;
        this.f12956h = null;
        this.f12954f = 0;
        if (i7 < 0) {
            i7 = -i7;
        } else if ((1073741824 & i7) != 0) {
            this.f12954f = 4;
            int i8 = (-1073741825) & i7;
            i7 = i8 < 48 ? i7 & 15 : i8;
        } else {
            if ((i7 & (-32)) != 0) {
                this.f12954f = 4;
            } else {
                this.f12954f = (i7 >> 4) + 1;
                if (i7 < 48) {
                }
            }
        }
        if (i7 < 8 || i7 > 15) {
            c();
            return -2;
        }
        this.f12955g = i7;
        this.f12956h = new i(this.f12957i, 1 << i7);
        e();
        return 0;
    }

    int e() {
        p pVar = this.f12957i;
        if (pVar == null) {
            return -2;
        }
        pVar.f13001h = 0L;
        pVar.f12997d = 0L;
        pVar.f13002i = null;
        this.f12949a = 14;
        this.f12959k = -1;
        this.f12956h.d();
        return 0;
    }
}
