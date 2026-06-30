package f0;

import f0.o;
import java.io.IOException;
import java.io.Reader;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public class n implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f7933e = d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final short[] f7934f = h();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final char[] f7935g = l();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final byte[] f7936h = j();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final byte[] f7937i = i();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final short[] f7938j = f();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final byte[] f7939k = g();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final byte[] f7940l = m();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final byte[] f7941m = k();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final byte[] f7942n = e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f7943a = new a(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f7944b = new a(8);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private o f7945c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o f7946d;

    private void b(String str, o oVar) {
        oVar.P(str);
        o oVar2 = this.f7946d;
        if (oVar2 == null) {
            this.f7946d = oVar;
            this.f7945c = oVar;
            return;
        }
        if (!oVar2.u() && !this.f7946d.C()) {
            this.f7945c = this.f7946d;
            return;
        }
        o oVar3 = this.f7946d;
        oVar.f7953g = oVar3;
        if (oVar3.f7956j == 0) {
            oVar3.f7952f = oVar;
        } else {
            o oVar4 = (o) this.f7944b.pop();
            oVar4.f7954h = oVar;
            oVar.f7955i = oVar4;
        }
        this.f7944b.a(oVar);
        this.f7946d.f7956j++;
    }

    private static byte[] d() {
        return new byte[]{0, 1, 1, 1, 2, 1, 3, 1, 4, 1, 5, 1, 6, 1, 7, 1, 8, 2, 0, 7, 2, 0, 8, 2, 1, 3, 2, 1, 5};
    }

    private static byte[] e() {
        return new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0};
    }

    private static short[] f() {
        return new short[]{0, 0, 11, 14, 16, 19, 28, 34, 40, 43, 54, 62, 70, 79, 81, 90, 93, 96, 105, 108, 111, 113, 116, 119, 130, 138, 146, 157, 159, 170, 173, 176, 187, 190, 193, 196, 201, 206, 207};
    }

    private static byte[] g() {
        return new byte[]{1, 1, 2, 3, 4, 3, 5, 3, 6, 1, 0, 7, 7, 3, 8, 3, 9, 9, 3, 11, 11, 12, 13, 14, 3, 15, 11, 10, 16, 16, 17, 18, 16, 3, 19, 19, 20, 21, 19, 3, 22, 22, 3, 21, 21, 24, 3, 25, 3, 26, 3, 27, 21, 23, 28, 29, 29, 28, 30, 31, 32, 3, 33, 34, 34, 33, 13, 35, 15, 3, 34, 34, 12, 36, 37, 3, 15, 34, 10, 16, 3, 36, 36, 12, 3, 38, 3, 3, 36, 10, 39, 39, 3, 40, 40, 3, 13, 13, 12, 3, 41, 3, 15, 13, 10, 42, 42, 3, 43, 43, 3, 28, 3, 44, 44, 3, 45, 45, 3, 47, 47, 48, 49, 50, 3, 51, 52, 53, 47, 46, 54, 55, 55, 54, 56, 57, 58, 3, 59, 60, 60, 59, 49, 61, 52, 3, 60, 60, 48, 62, Utf8.REPLACEMENT_BYTE, 3, 51, 52, 53, 60, 46, 54, 3, 62, 62, 48, 3, 64, 3, 51, 3, 53, 62, 46, 65, 65, 3, 66, 66, 3, 49, 49, 48, 3, 67, 3, 51, 52, 53, 49, 46, 68, 68, 3, 69, 69, 3, 70, 70, 3, 8, 8, 71, 8, 3, 72, 72, 73, 72, 3, 3, 3, 0};
    }

    private static short[] h() {
        return new short[]{0, 0, 11, 13, 14, 16, 25, 31, 37, 39, 50, 57, 64, 73, 74, 83, 85, 87, 96, 98, 100, 101, 103, 105, 116, 123, 130, 141, 142, 153, 155, 157, 168, 170, 172, 174, 179, 184, 184};
    }

    private static byte[] i() {
        return new byte[]{0, 1, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0};
    }

    private static byte[] j() {
        return new byte[]{0, 9, 2, 1, 2, 7, 4, 4, 2, 9, 7, 7, 7, 1, 7, 2, 2, 7, 2, 2, 1, 2, 2, 9, 7, 7, 9, 1, 9, 2, 2, 9, 2, 2, 2, 3, 3, 0, 0};
    }

    private static byte[] k() {
        return new byte[]{13, 0, 15, 0, 0, 7, 3, 11, 1, 11, 17, 0, 20, 0, 0, 5, 1, 1, 1, 0, 0, 0, 11, 13, 15, 0, 7, 3, 1, 1, 1, 1, 23, 0, 0, 0, 0, 0, 0, 11, 11, 0, 11, 11, 11, 11, 13, 0, 15, 0, 0, 7, 9, 3, 1, 1, 1, 1, 26, 0, 0, 0, 0, 0, 0, 11, 11, 0, 11, 11, 11, 1, 0, 0};
    }

    private static char[] l() {
        return new char[]{'\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '\"', '*', '/', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '\r', ' ', '/', ':', '\t', '\n', '\r', ' ', '/', ':', '\t', '\n', '*', '/', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '\t', '\n', '\r', ' ', ',', '/', '}', '\t', '\n', '\r', ' ', ',', '/', '}', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '\"', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '*', '/', '*', '/', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '*', '/', '*', '/', '\"', '*', '/', '*', '/', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '\t', '\n', '\r', ' ', ',', '/', ']', '\t', '\n', '\r', ' ', ',', '/', ']', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '\"', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '*', '/', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '*', '/', '*', '/', '\r', ' ', '/', '\t', '\n', '\r', ' ', '/', '\t', '\n', 0};
    }

    private static byte[] m() {
        return new byte[]{35, 1, 3, 0, 4, 36, 36, 36, 36, 1, 6, 5, 13, 17, 22, 37, 7, 8, 9, 7, 8, 9, 7, 10, 20, 21, 11, 11, 11, 12, 17, 19, 37, 11, 12, 19, 14, 16, 15, 14, 12, 18, 17, 11, 9, 5, 24, 23, 27, 31, 34, 25, 38, 25, 25, 26, 31, 33, 38, 25, 26, 33, 28, 30, 29, 28, 26, 32, 31, 25, 23, 2, 36, 2};
    }

    private String v(String str) {
        int length = str.length();
        f0 f0Var = new f0(length + 16);
        int i7 = 0;
        while (i7 < length) {
            int i8 = i7 + 1;
            char cCharAt = str.charAt(i7);
            if (cCharAt != '\\') {
                f0Var.append(cCharAt);
                i7 = i8;
            } else {
                if (i8 == length) {
                    break;
                }
                int i9 = i7 + 2;
                char cCharAt2 = str.charAt(i8);
                if (cCharAt2 == 'u') {
                    i7 += 6;
                    f0Var.p(Character.toChars(Integer.parseInt(str.substring(i9, i7), 16)));
                } else {
                    if (cCharAt2 != '\"' && cCharAt2 != '/' && cCharAt2 != '\\') {
                        if (cCharAt2 == 'b') {
                            cCharAt2 = '\b';
                        } else if (cCharAt2 == 'f') {
                            cCharAt2 = '\f';
                        } else if (cCharAt2 == 'n') {
                            cCharAt2 = '\n';
                        } else if (cCharAt2 == 'r') {
                            cCharAt2 = '\r';
                        } else {
                            if (cCharAt2 != 't') {
                                throw new z("Illegal escaped character: \\" + cCharAt2);
                            }
                            cCharAt2 = '\t';
                        }
                    }
                    f0Var.append(cCharAt2);
                    i7 = i9;
                }
            }
        }
        return f0Var.toString();
    }

    @Override // f0.c
    public o a(m.a aVar) {
        try {
            return p(aVar.r("UTF-8"));
        } catch (Exception e8) {
            throw new z("Error parsing file: " + aVar, e8);
        }
    }

    protected void c(String str, boolean z7) {
        b(str, new o(z7));
    }

    protected void n(String str, double d8, String str2) {
        b(str, new o(d8, str2));
    }

    protected void o(String str, long j7, String str2) {
        b(str, new o(j7, str2));
    }

    public o p(Reader reader) {
        char[] cArr;
        int i7;
        try {
            try {
                cArr = new char[1024];
                i7 = 0;
            } catch (IOException e8) {
                throw new z(e8);
            }
        } finally {
            e0.a(reader);
        }
        while (true) {
            int i8 = reader.read(cArr, i7, cArr.length - i7);
            if (i8 == -1) {
                return q(cArr, 0, i7);
            }
            if (i8 == 0) {
                char[] cArr2 = new char[cArr.length * 2];
                System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                cArr = cArr2;
            } else {
                i7 += i8;
            }
            e0.a(reader);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x020d, code lost:
    
        r4 = r10;
        r12 = r22;
        r9 = 2;
        r10 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ab A[LOOP:7: B:107:0x0172->B:134:0x01ab, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x00ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0349 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0343 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0335 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:403:? A[LOOP:5: B:357:0x013a->B:403:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x01b0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f0.o q(char[] r29, int r30, int r31) {
        /*
            Method dump skipped, instruction units count: 1316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.n.q(char[], int, int):f0.o");
    }

    protected void r() {
        this.f7945c = (o) this.f7943a.pop();
        if (this.f7946d.f7956j > 0) {
            this.f7944b.pop();
        }
        a aVar = this.f7943a;
        this.f7946d = aVar.f7834b > 0 ? (o) aVar.peek() : null;
    }

    protected void s(String str) {
        o oVar = new o(o.c.array);
        if (this.f7946d != null) {
            b(str, oVar);
        }
        this.f7943a.a(oVar);
        this.f7946d = oVar;
    }

    protected void t(String str) {
        o oVar = new o(o.c.object);
        if (this.f7946d != null) {
            b(str, oVar);
        }
        this.f7943a.a(oVar);
        this.f7946d = oVar;
    }

    protected void u(String str, String str2) {
        b(str, new o(str2));
    }
}
