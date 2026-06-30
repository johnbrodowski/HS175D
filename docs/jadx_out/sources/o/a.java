package o;

import androidx.core.app.FrameMetricsAggregator;
import f0.e0;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n.l;

/* JADX INFO: loaded from: classes.dex */
public class a implements f0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final C0094a f9379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    f0.a f9380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o.b f9381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f9383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9384f;

    /* JADX INFO: renamed from: o.a$a, reason: collision with other inner class name */
    public static class C0094a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f9385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String[] f9386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public m.a f9387c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f9388d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f9389e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f9390f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f9391g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f9392h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f9393i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f9395k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f9396l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f9397m;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f9401q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public b f9403s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f9404t;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f9394j = 1.0f;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f9398n = 1.0f;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f9399o = 1.0f;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f9400p = 1.0f;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final b[][] f9402r = new b[128][];

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f9405u = 1.0f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public char[] f9406v = {'x', 'e', 'a', 'o', 'n', 's', 'r', 'c', 'u', 'm', 'v', 'w', 'z'};

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public char[] f9407w = {'M', 'N', 'B', 'D', 'C', 'E', 'F', 'K', 'A', 'G', 'H', 'I', 'J', 'L', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

        public C0094a(m.a aVar, boolean z7) throws Throwable {
            this.f9387c = aVar;
            this.f9388d = z7;
            e(aVar, z7);
        }

        public b a() {
            for (b[] bVarArr : this.f9402r) {
                if (bVarArr != null) {
                    for (b bVar : bVarArr) {
                        if (bVar != null && bVar.f9412e != 0 && bVar.f9411d != 0) {
                            return bVar;
                        }
                    }
                }
            }
            throw new f0.j("No glyphs found.");
        }

        public b b(char c8) {
            b[] bVarArr = this.f9402r[c8 / 512];
            if (bVarArr != null) {
                return bVarArr[c8 & 511];
            }
            return null;
        }

        public String c(int i7) {
            return this.f9386b[i7];
        }

        public String[] d() {
            return this.f9386b;
        }

        public void e(m.a aVar, boolean z7) throws Throwable {
            int iMax;
            String line;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11;
            float f12;
            BufferedReader bufferedReader;
            b[][] bVarArr;
            int i7;
            b[] bVarArr2;
            String str;
            if (this.f9386b != null) {
                throw new IllegalStateException("Already loaded.");
            }
            this.f9385a = aVar.h();
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(aVar.m()), 512);
            try {
                try {
                    String line2 = bufferedReader2.readLine();
                    try {
                        if (line2 == null) {
                            throw new f0.j("File is empty.");
                        }
                        String strSubstring = line2.substring(line2.indexOf("padding=") + 8);
                        boolean z8 = false;
                        if (strSubstring.substring(0, strSubstring.indexOf(32)).split(",", 4).length != 4) {
                            throw new f0.j("Invalid padding.");
                        }
                        this.f9389e = Integer.parseInt(r3[0]);
                        boolean z9 = true;
                        this.f9390f = Integer.parseInt(r3[1]);
                        this.f9391g = Integer.parseInt(r3[2]);
                        this.f9392h = Integer.parseInt(r3[3]);
                        float f13 = this.f9389e + this.f9391g;
                        String line3 = bufferedReader2.readLine();
                        if (line3 == null) {
                            throw new f0.j("Missing common header.");
                        }
                        String[] strArrSplit = line3.split(" ", 9);
                        if (strArrSplit.length < 3) {
                            throw new f0.j("Invalid common header.");
                        }
                        if (!strArrSplit[1].startsWith("lineHeight=")) {
                            throw new f0.j("Missing: lineHeight");
                        }
                        this.f9393i = Integer.parseInt(strArrSplit[1].substring(11));
                        if (!strArrSplit[2].startsWith("base=")) {
                            throw new f0.j("Missing: base");
                        }
                        float f14 = Integer.parseInt(strArrSplit[2].substring(5));
                        if (strArrSplit.length < 6 || (str = strArrSplit[5]) == null || !str.startsWith("pages=")) {
                            iMax = 1;
                        } else {
                            try {
                                iMax = Math.max(1, Integer.parseInt(strArrSplit[5].substring(6)));
                            } catch (NumberFormatException unused) {
                                iMax = 1;
                            }
                        }
                        this.f9386b = new String[iMax];
                        for (int i8 = 0; i8 < iMax; i8++) {
                            String line4 = bufferedReader2.readLine();
                            if (line4 == null) {
                                throw new f0.j("Missing additional page definitions.");
                            }
                            Matcher matcher = Pattern.compile(".*id=(\\d+)").matcher(line4);
                            if (matcher.find()) {
                                String strGroup = matcher.group(1);
                                try {
                                    if (Integer.parseInt(strGroup) != i8) {
                                        throw new f0.j("Page IDs must be indices starting at 0: " + strGroup);
                                    }
                                } catch (NumberFormatException e8) {
                                    throw new f0.j("Invalid page id: " + strGroup, e8);
                                }
                            }
                            Matcher matcher2 = Pattern.compile(".*file=\"?([^\"]+)\"?").matcher(line4);
                            if (!matcher2.find()) {
                                throw new f0.j("Missing: file");
                            }
                            this.f9386b[i8] = aVar.i().a(matcher2.group(1)).j().replaceAll("\\\\", "/");
                        }
                        float f15 = 0.0f;
                        this.f9396l = 0.0f;
                        while (true) {
                            String line5 = bufferedReader2.readLine();
                            if (line5 == null || line5.startsWith("kernings ") || line5.startsWith("metrics ")) {
                                break;
                            }
                            BufferedReader bufferedReader3 = bufferedReader2;
                            if (line5.startsWith("char ")) {
                                b bVar = new b();
                                StringTokenizer stringTokenizer = new StringTokenizer(line5, " =");
                                stringTokenizer.nextToken();
                                stringTokenizer.nextToken();
                                int i9 = Integer.parseInt(stringTokenizer.nextToken());
                                if (i9 <= 0) {
                                    this.f9403s = bVar;
                                } else if (i9 <= 65535) {
                                    f(i9, bVar);
                                }
                                bVar.f9408a = i9;
                                stringTokenizer.nextToken();
                                bVar.f9409b = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                bVar.f9410c = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                bVar.f9411d = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                bVar.f9412e = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                bVar.f9417j = Integer.parseInt(stringTokenizer.nextToken());
                                stringTokenizer.nextToken();
                                if (z7) {
                                    bVar.f9418k = Integer.parseInt(stringTokenizer.nextToken());
                                } else {
                                    bVar.f9418k = -(bVar.f9412e + Integer.parseInt(stringTokenizer.nextToken()));
                                }
                                stringTokenizer.nextToken();
                                bVar.f9419l = Integer.parseInt(stringTokenizer.nextToken());
                                if (stringTokenizer.hasMoreTokens()) {
                                    stringTokenizer.nextToken();
                                }
                                if (stringTokenizer.hasMoreTokens()) {
                                    try {
                                        bVar.f9421n = Integer.parseInt(stringTokenizer.nextToken());
                                    } catch (NumberFormatException unused2) {
                                    }
                                }
                                if (bVar.f9411d > 0 && bVar.f9412e > 0) {
                                    this.f9396l = Math.min(bVar.f9418k + f14, this.f9396l);
                                }
                            }
                            bufferedReader2 = bufferedReader3;
                            z8 = false;
                        }
                        this.f9396l += this.f9391g;
                        while (true) {
                            line = bufferedReader2.readLine();
                            if (line == null || !line.startsWith("kerning ")) {
                                break;
                            }
                            BufferedReader bufferedReader4 = bufferedReader2;
                            StringTokenizer stringTokenizer2 = new StringTokenizer(line, " =");
                            stringTokenizer2.nextToken();
                            stringTokenizer2.nextToken();
                            int i10 = Integer.parseInt(stringTokenizer2.nextToken());
                            stringTokenizer2.nextToken();
                            int i11 = Integer.parseInt(stringTokenizer2.nextToken());
                            if (i10 >= 0 && i10 <= 65535 && i11 >= 0 && i11 <= 65535) {
                                b bVarB = b((char) i10);
                                stringTokenizer2.nextToken();
                                int i12 = Integer.parseInt(stringTokenizer2.nextToken());
                                if (bVarB != null) {
                                    bVarB.a(i11, i12);
                                }
                            }
                            bufferedReader2 = bufferedReader4;
                            z8 = false;
                        }
                        if (line == null || !line.startsWith("metrics ")) {
                            z9 = z8;
                            f7 = 0.0f;
                            f8 = 0.0f;
                            f9 = 0.0f;
                            f10 = 0.0f;
                            f11 = 0.0f;
                            f12 = 0.0f;
                        } else {
                            StringTokenizer stringTokenizer3 = new StringTokenizer(line, " =");
                            stringTokenizer3.nextToken();
                            stringTokenizer3.nextToken();
                            float f16 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f8 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f9 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f10 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f11 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f12 = Float.parseFloat(stringTokenizer3.nextToken());
                            stringTokenizer3.nextToken();
                            f7 = Float.parseFloat(stringTokenizer3.nextToken());
                            f15 = f16;
                        }
                        b bVarB2 = b(' ');
                        if (bVarB2 == null) {
                            bVarB2 = new b();
                            bVarB2.f9408a = 32;
                            b bVarB3 = b('l');
                            if (bVarB3 == null) {
                                bVarB3 = a();
                            }
                            bVarB2.f9419l = bVarB3.f9419l;
                            f(32, bVarB2);
                        }
                        if (bVarB2.f9411d == 0) {
                            float f17 = this.f9392h;
                            bufferedReader = bufferedReader2;
                            bVarB2.f9411d = (int) (bVarB2.f9419l + f17 + this.f9390f);
                            bVarB2.f9417j = (int) (-f17);
                        } else {
                            bufferedReader = bufferedReader2;
                        }
                        this.f9404t = bVarB2.f9419l;
                        b bVarA = null;
                        for (char c8 : this.f9406v) {
                            bVarA = b(c8);
                            if (bVarA != null) {
                                break;
                            }
                        }
                        if (bVarA == null) {
                            bVarA = a();
                        }
                        this.f9405u = bVarA.f9412e - f13;
                        b bVarB4 = null;
                        for (char c9 : this.f9407w) {
                            bVarB4 = b(c9);
                            if (bVarB4 != null) {
                                break;
                            }
                        }
                        if (bVarB4 == null) {
                            b[][] bVarArr3 = this.f9402r;
                            int length = bVarArr3.length;
                            int i13 = 0;
                            while (i13 < length) {
                                b[] bVarArr4 = bVarArr3[i13];
                                if (bVarArr4 == null) {
                                    bVarArr = bVarArr3;
                                    i7 = length;
                                } else {
                                    bVarArr = bVarArr3;
                                    int length2 = bVarArr4.length;
                                    i7 = length;
                                    int i14 = 0;
                                    while (i14 < length2) {
                                        int i15 = length2;
                                        b bVar2 = bVarArr4[i14];
                                        if (bVar2 != null) {
                                            bVarArr2 = bVarArr4;
                                            int i16 = bVar2.f9412e;
                                            if (i16 != 0 && bVar2.f9411d != 0) {
                                                this.f9394j = Math.max(this.f9394j, i16);
                                            }
                                        } else {
                                            bVarArr2 = bVarArr4;
                                        }
                                        i14++;
                                        length2 = i15;
                                        bVarArr4 = bVarArr2;
                                    }
                                }
                                i13++;
                                bVarArr3 = bVarArr;
                                length = i7;
                            }
                        } else {
                            this.f9394j = bVarB4.f9412e;
                        }
                        float f18 = this.f9394j - f13;
                        this.f9394j = f18;
                        float f19 = f14 - f18;
                        this.f9395k = f19;
                        float f20 = -this.f9393i;
                        this.f9397m = f20;
                        if (z7) {
                            this.f9395k = -f19;
                            this.f9397m = -f20;
                        }
                        if (z9) {
                            this.f9395k = f15;
                            this.f9396l = f8;
                            this.f9397m = f9;
                            this.f9394j = f10;
                            this.f9393i = f11;
                            this.f9404t = f12;
                            this.f9405u = f7;
                        }
                        e0.a(bufferedReader);
                    } catch (Exception e9) {
                        e = e9;
                        throw new f0.j("Error loading font file: " + aVar, e);
                    }
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    e0.a(bufferedReader2);
                    throw th2;
                }
            } catch (Exception e10) {
                e = e10;
            } catch (Throwable th3) {
                th = th3;
                Throwable th22 = th;
                e0.a(bufferedReader2);
                throw th22;
            }
        }

        public void f(int i7, b bVar) {
            b[][] bVarArr = this.f9402r;
            int i8 = i7 / 512;
            b[] bVarArr2 = bVarArr[i8];
            if (bVarArr2 == null) {
                bVarArr2 = new b[512];
                bVarArr[i8] = bVarArr2;
            }
            bVarArr2[i7 & FrameMetricsAggregator.EVERY_DURATION] = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x006c A[PHI: r1 r11
  0x006c: PHI (r1v4 float) = (r1v3 float), (r1v21 float) binds: [B:7:0x004a, B:12:0x0061] A[DONT_GENERATE, DONT_INLINE]
  0x006c: PHI (r11v1 float) = (r11v0 float), (r11v6 float) binds: [B:7:0x004a, B:12:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void g(o.a.b r18, o.j r19) {
            /*
                r17 = this;
                r0 = r18
                r1 = r19
                n.l r2 = r19.f()
                int r3 = r2.y()
                float r3 = (float) r3
                r4 = 1065353216(0x3f800000, float:1.0)
                float r3 = r4 / r3
                int r2 = r2.v()
                float r2 = (float) r2
                float r4 = r4 / r2
                float r2 = r1.f9585b
                float r5 = r1.f9586c
                int r6 = r19.c()
                float r6 = (float) r6
                int r7 = r19.b()
                float r7 = (float) r7
                boolean r8 = r1 instanceof o.i.b
                r9 = 0
                if (r8 == 0) goto L38
                o.i$b r1 = (o.i.b) r1
                float r8 = r1.f9543j
                int r10 = r1.f9548o
                int r11 = r1.f9546m
                int r10 = r10 - r11
                float r10 = (float) r10
                float r1 = r1.f9544k
                float r10 = r10 - r1
                goto L3a
            L38:
                r8 = r9
                r10 = r8
            L3a:
                int r1 = r0.f9409b
                float r11 = (float) r1
                int r12 = r0.f9411d
                int r1 = r1 + r12
                float r1 = (float) r1
                int r13 = r0.f9410c
                float r14 = (float) r13
                int r15 = r0.f9412e
                int r13 = r13 + r15
                float r13 = (float) r13
                int r16 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
                if (r16 <= 0) goto L6c
                float r11 = r11 - r8
                int r16 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                if (r16 >= 0) goto L5e
                float r12 = (float) r12
                float r12 = r12 + r11
                int r12 = (int) r12
                r0.f9411d = r12
                int r12 = r0.f9417j
                float r12 = (float) r12
                float r12 = r12 - r11
                int r11 = (int) r12
                r0.f9417j = r11
                r11 = r9
            L5e:
                float r1 = r1 - r8
                int r8 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                if (r8 <= 0) goto L6c
                int r8 = r0.f9411d
                float r8 = (float) r8
                float r1 = r1 - r6
                float r8 = r8 - r1
                int r1 = (int) r8
                r0.f9411d = r1
                goto L6d
            L6c:
                r6 = r1
            L6d:
                int r1 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
                if (r1 <= 0) goto L99
                float r14 = r14 - r10
                int r1 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
                if (r1 >= 0) goto L81
                float r1 = (float) r15
                float r1 = r1 + r14
                int r1 = (int) r1
                r0.f9412e = r1
                if (r1 >= 0) goto L82
                r1 = 0
                r0.f9412e = r1
                goto L82
            L81:
                r9 = r14
            L82:
                float r13 = r13 - r10
                int r1 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
                if (r1 <= 0) goto L98
                float r13 = r13 - r7
                int r1 = r0.f9412e
                float r1 = (float) r1
                float r1 = r1 - r13
                int r1 = (int) r1
                r0.f9412e = r1
                int r1 = r0.f9418k
                float r1 = (float) r1
                float r1 = r1 + r13
                int r1 = (int) r1
                r0.f9418k = r1
                r14 = r9
                goto L9a
            L98:
                r14 = r9
            L99:
                r7 = r13
            L9a:
                float r11 = r11 * r3
                float r11 = r11 + r2
                r0.f9413f = r11
                float r6 = r6 * r3
                float r2 = r2 + r6
                r0.f9415h = r2
                r1 = r17
                boolean r2 = r1.f9388d
                if (r2 == 0) goto Lb1
                float r14 = r14 * r4
                float r14 = r14 + r5
                r0.f9414g = r14
                float r7 = r7 * r4
                float r5 = r5 + r7
                r0.f9416i = r5
                goto Lb9
            Lb1:
                float r14 = r14 * r4
                float r14 = r14 + r5
                r0.f9416i = r14
                float r7 = r7 * r4
                float r5 = r5 + r7
                r0.f9414g = r5
            Lb9:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: o.a.C0094a.g(o.a$b, o.j):void");
        }

        public void h(float f7) {
            i(f7, f7);
        }

        public void i(float f7, float f8) {
            if (f7 == 0.0f) {
                throw new IllegalArgumentException("scaleX cannot be 0.");
            }
            if (f8 == 0.0f) {
                throw new IllegalArgumentException("scaleY cannot be 0.");
            }
            float f9 = f7 / this.f9399o;
            float f10 = f8 / this.f9400p;
            this.f9393i *= f10;
            this.f9404t *= f9;
            this.f9405u *= f10;
            this.f9394j *= f10;
            this.f9395k *= f10;
            this.f9396l *= f10;
            this.f9397m *= f10;
            this.f9392h *= f9;
            this.f9390f *= f9;
            this.f9389e *= f10;
            this.f9391g *= f10;
            this.f9399o = f7;
            this.f9400p = f8;
        }

        public String toString() {
            String str = this.f9385a;
            return str != null ? str : super.toString();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f9409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f9410c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f9411d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f9412e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f9413f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f9414g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f9415h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f9416i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f9417j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f9418k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f9419l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public byte[][] f9420m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f9421n = 0;

        public void a(int i7, int i8) {
            if (this.f9420m == null) {
                this.f9420m = new byte[128][];
            }
            byte[][] bArr = this.f9420m;
            int i9 = i7 >>> 9;
            byte[] bArr2 = bArr[i9];
            if (bArr2 == null) {
                bArr2 = new byte[512];
                bArr[i9] = bArr2;
            }
            bArr2[i7 & FrameMetricsAggregator.EVERY_DURATION] = (byte) i8;
        }

        public String toString() {
            return Character.toString((char) this.f9408a);
        }
    }

    public a(m.a aVar, j jVar, boolean z7) {
        this(new C0094a(aVar, z7), jVar, true);
    }

    @Override // f0.f
    public void dispose() {
        if (!this.f9384f) {
            return;
        }
        int i7 = 0;
        while (true) {
            f0.a aVar = this.f9380b;
            if (i7 >= aVar.f7834b) {
                return;
            }
            ((j) aVar.get(i7)).f().dispose();
            i7++;
        }
    }

    public float e() {
        return this.f9379a.f9394j;
    }

    public C0094a f() {
        return this.f9379a;
    }

    protected void g(C0094a c0094a) {
        for (b[] bVarArr : c0094a.f9402r) {
            if (bVarArr != null) {
                for (b bVar : bVarArr) {
                    if (bVar != null) {
                        c0094a.g(bVar, (j) this.f9380b.get(bVar.f9421n));
                    }
                }
            }
        }
        b bVar2 = c0094a.f9403s;
        if (bVar2 != null) {
            c0094a.g(bVar2, (j) this.f9380b.get(bVar2.f9421n));
        }
    }

    public o.b h() {
        return new o.b(this, this.f9383e);
    }

    public String toString() {
        String str = this.f9379a.f9385a;
        return str != null ? str : super.toString();
    }

    public a(m.a aVar, boolean z7) {
        this(new C0094a(aVar, z7), (j) null, true);
    }

    public a(m.a aVar, m.a aVar2, boolean z7) {
        this(aVar, aVar2, z7, true);
    }

    public a(m.a aVar, m.a aVar2, boolean z7, boolean z8) {
        this(new C0094a(aVar, z7), new j(new l(aVar2, false)), z8);
        this.f9384f = true;
    }

    public a(C0094a c0094a, j jVar, boolean z7) {
        this(c0094a, jVar != null ? f0.a.m(jVar) : null, z7);
    }

    public a(C0094a c0094a, f0.a aVar, boolean z7) {
        m.a aVarD;
        this.f9382d = c0094a.f9388d;
        this.f9379a = c0094a;
        this.f9383e = z7;
        if (aVar != null && aVar.f7834b != 0) {
            this.f9380b = aVar;
            this.f9384f = false;
        } else {
            String[] strArr = c0094a.f9386b;
            if (strArr != null) {
                int length = strArr.length;
                this.f9380b = new f0.a(length);
                for (int i7 = 0; i7 < length; i7++) {
                    m.a aVar2 = c0094a.f9387c;
                    if (aVar2 == null) {
                        aVarD = f.f.f7820d.a(c0094a.f9386b[i7]);
                    } else {
                        aVarD = f.f.f7820d.d(c0094a.f9386b[i7], aVar2.t());
                    }
                    this.f9380b.a(new j(new l(aVarD, false)));
                }
                this.f9384f = true;
            } else {
                throw new IllegalArgumentException("If no regions are specified, the font data must have an images path.");
            }
        }
        this.f9381c = h();
        g(c0094a);
    }
}
