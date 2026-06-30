package o;

import f0.e0;
import f0.t;
import f0.u;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Comparator;
import n.j;
import n.l;

/* JADX INFO: loaded from: classes.dex */
public class i implements f0.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String[] f9537c = new String[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Comparator f9538d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f9539a = new u(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0.a f9540b = new f0.a();

    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d.b bVar, d.b bVar2) {
            int i7 = bVar.f9569b;
            if (i7 == -1) {
                i7 = Integer.MAX_VALUE;
            }
            int i8 = bVar2.f9569b;
            return i7 - (i8 != -1 ? i8 : Integer.MAX_VALUE);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final f0.a f9556a = new f0.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final f0.a f9557b = new f0.a();

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final m.a f9558a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public l f9559b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final float f9560c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final float f9561d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final boolean f9562e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final j.c f9563f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final l.b f9564g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final l.b f9565h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final l.c f9566i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final l.c f9567j;

            public a(m.a aVar, float f7, float f8, boolean z7, j.c cVar, l.b bVar, l.b bVar2, l.c cVar2, l.c cVar3) {
                this.f9560c = f7;
                this.f9561d = f8;
                this.f9558a = aVar;
                this.f9562e = z7;
                this.f9563f = cVar;
                this.f9564g = bVar;
                this.f9565h = bVar2;
                this.f9566i = cVar2;
                this.f9567j = cVar3;
            }
        }

        public static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public a f9568a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f9569b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public String f9570c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public float f9571d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public float f9572e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f9573f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public int f9574g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public boolean f9575h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public int f9576i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public int f9577j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public int f9578k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            public int f9579l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            public int f9580m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public boolean f9581n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public int[] f9582o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public int[] f9583p;
        }

        public d(m.a aVar, m.a aVar2, boolean z7) {
            float f7;
            float f8;
            l.c cVar;
            l.c cVar2;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(aVar.m()), 64);
            while (true) {
                a aVar3 = null;
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                e0.a(bufferedReader);
                                this.f9557b.sort(i.f9538d);
                                return;
                            }
                            if (line.trim().length() == 0) {
                                break;
                            }
                            if (aVar3 == null) {
                                m.a aVarA = aVar2.a(line);
                                if (i.g(bufferedReader) == 2) {
                                    String[] strArr = i.f9537c;
                                    float f9 = Integer.parseInt(strArr[0]);
                                    float f10 = Integer.parseInt(strArr[1]);
                                    i.g(bufferedReader);
                                    f8 = f10;
                                    f7 = f9;
                                } else {
                                    f7 = 0.0f;
                                    f8 = 0.0f;
                                }
                                String[] strArr2 = i.f9537c;
                                j.c cVarValueOf = j.c.valueOf(strArr2[0]);
                                i.g(bufferedReader);
                                l.b bVarValueOf = l.b.valueOf(strArr2[0]);
                                l.b bVarValueOf2 = l.b.valueOf(strArr2[1]);
                                String strH = i.h(bufferedReader);
                                l.c cVar3 = l.c.ClampToEdge;
                                if (strH.equals("x")) {
                                    cVar = l.c.Repeat;
                                    cVar2 = cVar3;
                                } else if (strH.equals("y")) {
                                    cVar2 = l.c.Repeat;
                                    cVar = cVar3;
                                } else {
                                    cVar = strH.equals("xy") ? l.c.Repeat : cVar3;
                                    cVar2 = cVar;
                                }
                                aVar3 = new a(aVarA, f7, f8, bVarValueOf.c(), cVarValueOf, bVarValueOf, bVarValueOf2, cVar, cVar2);
                                this.f9556a.a(aVar3);
                            } else {
                                String strH2 = i.h(bufferedReader);
                                int iIntValue = strH2.equalsIgnoreCase("true") ? 90 : strH2.equalsIgnoreCase("false") ? 0 : Integer.valueOf(strH2).intValue();
                                i.g(bufferedReader);
                                String[] strArr3 = i.f9537c;
                                int i7 = Integer.parseInt(strArr3[0]);
                                int i8 = Integer.parseInt(strArr3[1]);
                                i.g(bufferedReader);
                                int i9 = Integer.parseInt(strArr3[0]);
                                int i10 = Integer.parseInt(strArr3[1]);
                                b bVar = new b();
                                bVar.f9568a = aVar3;
                                bVar.f9577j = i7;
                                bVar.f9578k = i8;
                                bVar.f9579l = i9;
                                bVar.f9580m = i10;
                                bVar.f9570c = line;
                                bVar.f9575h = iIntValue == 90;
                                bVar.f9576i = iIntValue;
                                if (i.g(bufferedReader) == 4) {
                                    bVar.f9582o = new int[]{Integer.parseInt(strArr3[0]), Integer.parseInt(strArr3[1]), Integer.parseInt(strArr3[2]), Integer.parseInt(strArr3[3])};
                                    if (i.g(bufferedReader) == 4) {
                                        bVar.f9583p = new int[]{Integer.parseInt(strArr3[0]), Integer.parseInt(strArr3[1]), Integer.parseInt(strArr3[2]), Integer.parseInt(strArr3[3])};
                                        i.g(bufferedReader);
                                    }
                                }
                                bVar.f9573f = Integer.parseInt(strArr3[0]);
                                bVar.f9574g = Integer.parseInt(strArr3[1]);
                                i.g(bufferedReader);
                                bVar.f9571d = Integer.parseInt(strArr3[0]);
                                bVar.f9572e = Integer.parseInt(strArr3[1]);
                                bVar.f9569b = Integer.parseInt(i.h(bufferedReader));
                                if (z7) {
                                    bVar.f9581n = true;
                                }
                                this.f9557b.a(bVar);
                            }
                        } catch (Exception e8) {
                            throw new f0.j("Error reading pack file: " + aVar, e8);
                        }
                    } finally {
                        e0.a(bufferedReader);
                    }
                }
            }
        }

        public f0.a a() {
            return this.f9556a;
        }
    }

    public i(d dVar) {
        if (dVar != null) {
            f(dVar);
        }
    }

    private void f(d dVar) {
        t tVar = new t();
        for (d.a aVar : dVar.f9556a) {
            l lVar = aVar.f9559b;
            if (lVar == null) {
                lVar = new l(aVar.f9558a, aVar.f9563f, aVar.f9562e);
                lVar.m(aVar.f9564g, aVar.f9565h);
                lVar.n(aVar.f9566i, aVar.f9567j);
            } else {
                lVar.m(aVar.f9564g, aVar.f9565h);
                lVar.n(aVar.f9566i, aVar.f9567j);
            }
            this.f9539a.add(lVar);
            tVar.l(aVar, lVar);
        }
        for (d.b bVar : dVar.f9557b) {
            int i7 = bVar.f9579l;
            int i8 = bVar.f9580m;
            l lVar2 = (l) tVar.d(bVar.f9568a);
            int i9 = bVar.f9577j;
            int i10 = bVar.f9578k;
            boolean z7 = bVar.f9575h;
            b bVar2 = new b(lVar2, i9, i10, z7 ? i8 : i7, z7 ? i7 : i8);
            bVar2.f9541h = bVar.f9569b;
            bVar2.f9542i = bVar.f9570c;
            bVar2.f9543j = bVar.f9571d;
            bVar2.f9544k = bVar.f9572e;
            bVar2.f9548o = bVar.f9574g;
            bVar2.f9547n = bVar.f9573f;
            bVar2.f9549p = bVar.f9575h;
            bVar2.f9550q = bVar.f9576i;
            bVar2.f9551r = bVar.f9582o;
            bVar2.f9552s = bVar.f9583p;
            if (bVar.f9581n) {
                bVar2.a(false, true);
            }
            this.f9540b.a(bVar2);
        }
    }

    static int g(BufferedReader bufferedReader) throws IOException {
        int iIndexOf;
        String line = bufferedReader.readLine();
        int iIndexOf2 = line.indexOf(58);
        if (iIndexOf2 == -1) {
            throw new f0.j("Invalid line: " + line);
        }
        int i7 = iIndexOf2 + 1;
        int i8 = 0;
        while (i8 < 3 && (iIndexOf = line.indexOf(44, i7)) != -1) {
            f9537c[i8] = line.substring(i7, iIndexOf).trim();
            i7 = iIndexOf + 1;
            i8++;
        }
        f9537c[i8] = line.substring(i7).trim();
        return i8 + 1;
    }

    static String h(BufferedReader bufferedReader) throws IOException {
        String line = bufferedReader.readLine();
        int iIndexOf = line.indexOf(58);
        if (iIndexOf != -1) {
            return line.substring(iIndexOf + 1).trim();
        }
        throw new f0.j("Invalid line: " + line);
    }

    @Override // f0.f
    public void dispose() {
        u.a it = this.f9539a.iterator();
        while (it.hasNext()) {
            ((l) it.next()).dispose();
        }
        this.f9539a.c(0);
    }

    public f0.a e() {
        return this.f9540b;
    }

    public static class b extends j {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f9541h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f9542i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f9543j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f9544k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f9545l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f9546m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f9547n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f9548o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f9549p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f9550q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int[] f9551r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int[] f9552s;

        public b(l lVar, int i7, int i8, int i9, int i10) {
            super(lVar, i7, i8, i9, i10);
            this.f9547n = i9;
            this.f9548o = i10;
            this.f9545l = i9;
            this.f9546m = i10;
        }

        @Override // o.j
        public void a(boolean z7, boolean z8) {
            super.a(z7, z8);
            if (z7) {
                this.f9543j = (this.f9547n - this.f9543j) - l();
            }
            if (z8) {
                this.f9544k = (this.f9548o - this.f9544k) - k();
            }
        }

        public float k() {
            return this.f9549p ? this.f9545l : this.f9546m;
        }

        public float l() {
            return this.f9549p ? this.f9546m : this.f9545l;
        }

        public String toString() {
            return this.f9542i;
        }

        public b(b bVar) {
            i(bVar);
            this.f9541h = bVar.f9541h;
            this.f9542i = bVar.f9542i;
            this.f9543j = bVar.f9543j;
            this.f9544k = bVar.f9544k;
            this.f9545l = bVar.f9545l;
            this.f9546m = bVar.f9546m;
            this.f9547n = bVar.f9547n;
            this.f9548o = bVar.f9548o;
            this.f9549p = bVar.f9549p;
            this.f9550q = bVar.f9550q;
            this.f9551r = bVar.f9551r;
        }
    }

    public static class c extends h {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final b f9553t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        float f9554u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        float f9555v;

        public c(b bVar) {
            this.f9553t = new b(bVar);
            this.f9554u = bVar.f9543j;
            this.f9555v = bVar.f9544k;
            i(bVar);
            t(bVar.f9547n / 2.0f, bVar.f9548o / 2.0f);
            int iC = bVar.c();
            int iB = bVar.b();
            if (bVar.f9549p) {
                super.o(true);
                super.q(bVar.f9543j, bVar.f9544k, iB, iC);
            } else {
                super.q(bVar.f9543j, bVar.f9544k, iC, iB);
            }
            r(1.0f, 1.0f, 1.0f, 1.0f);
        }

        @Override // o.h
        public float k() {
            return (super.k() / this.f9553t.k()) * this.f9553t.f9548o;
        }

        @Override // o.h
        public float l() {
            return (super.l() / this.f9553t.l()) * this.f9553t.f9547n;
        }

        @Override // o.h
        public float m() {
            return super.m() - this.f9553t.f9543j;
        }

        @Override // o.h
        public float n() {
            return super.n() - this.f9553t.f9544k;
        }

        @Override // o.h
        public void q(float f7, float f8, float f9, float f10) {
            b bVar = this.f9553t;
            float f11 = f9 / bVar.f9547n;
            float f12 = f10 / bVar.f9548o;
            float f13 = this.f9554u * f11;
            bVar.f9543j = f13;
            float f14 = this.f9555v * f12;
            bVar.f9544k = f14;
            boolean z7 = bVar.f9549p;
            super.q(f7 + f13, f8 + f14, (z7 ? bVar.f9546m : bVar.f9545l) * f11, (z7 ? bVar.f9545l : bVar.f9546m) * f12);
        }

        @Override // o.h
        public void t(float f7, float f8) {
            b bVar = this.f9553t;
            super.t(f7 - bVar.f9543j, f8 - bVar.f9544k);
        }

        public String toString() {
            return this.f9553t.toString();
        }

        @Override // o.h
        public void u(float f7, float f8) {
            q(m(), n(), f7, f8);
        }

        public c(c cVar) {
            this.f9553t = cVar.f9553t;
            this.f9554u = cVar.f9554u;
            this.f9555v = cVar.f9555v;
            p(cVar);
        }
    }
}
