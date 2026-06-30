package i0;

import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class i implements Cloneable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final k f8422n = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected static final f1.d f8423o = new f1.d().g(o0.h.f9676c).V(g.LOW).b0(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f8424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f8425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f8426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f1.d f8427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f8428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected f1.d f8429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private k f8430g = f8422n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f8431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f1.c f8432i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i f8433j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Float f8434k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f8435l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f8436m;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f8438b;

        static {
            int[] iArr = new int[g.values().length];
            f8438b = iArr;
            try {
                iArr[g.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8438b[g.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8438b[g.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8438b[g.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f8437a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8437a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8437a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8437a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8437a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8437a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8437a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8437a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    protected i(c cVar, j jVar, Class cls) {
        this.f8428e = cVar;
        this.f8425b = jVar;
        this.f8424a = cVar.h();
        this.f8426c = cls;
        f1.d dVarN = jVar.n();
        this.f8427d = dVarN;
        this.f8429f = dVarN;
    }

    private f1.a b(g1.h hVar) {
        return c(hVar, null, this.f8430g, this.f8429f.w(), this.f8429f.t(), this.f8429f.s());
    }

    private f1.a c(g1.h hVar, f1.g gVar, k kVar, g gVar2, int i7, int i8) {
        i iVar = this.f8433j;
        if (iVar == null) {
            if (this.f8434k == null) {
                return m(hVar, this.f8429f, gVar, kVar, gVar2, i7, i8);
            }
            f1.g gVar3 = new f1.g(gVar);
            gVar3.k(m(hVar, this.f8429f, gVar3, kVar, gVar2, i7, i8), m(hVar, this.f8429f.clone().a0(this.f8434k.floatValue()), gVar3, kVar, f(gVar2), i7, i8));
            return gVar3;
        }
        if (this.f8436m) {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
        }
        k kVar2 = iVar.f8430g;
        k kVar3 = f8422n.equals(kVar2) ? kVar : kVar2;
        g gVarW = this.f8433j.f8429f.F() ? this.f8433j.f8429f.w() : f(gVar2);
        int iT = this.f8433j.f8429f.t();
        int iS = this.f8433j.f8429f.s();
        if (j1.i.l(i7, i8) && !this.f8433j.f8429f.L()) {
            iT = this.f8429f.t();
            iS = this.f8429f.s();
        }
        f1.g gVar4 = new f1.g(gVar);
        f1.a aVarM = m(hVar, this.f8429f, gVar4, kVar, gVar2, i7, i8);
        this.f8436m = true;
        f1.a aVarC = this.f8433j.c(hVar, gVar4, kVar3, gVarW, iT, iS);
        this.f8436m = false;
        gVar4.k(aVarM, aVarC);
        return gVar4;
    }

    private g f(g gVar) {
        int i7 = a.f8438b[gVar.ordinal()];
        if (i7 == 1) {
            return g.NORMAL;
        }
        if (i7 == 2) {
            return g.HIGH;
        }
        if (i7 == 3 || i7 == 4) {
            return g.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + this.f8429f.w());
    }

    private i l(Object obj) {
        this.f8431h = obj;
        this.f8435l = true;
        return this;
    }

    private f1.a m(g1.h hVar, f1.d dVar, f1.b bVar, k kVar, g gVar, int i7, int i8) {
        dVar.M();
        e eVar = this.f8424a;
        return f1.f.t(eVar, this.f8431h, this.f8426c, dVar, i7, i8, gVar, hVar, this.f8432i, bVar, eVar.c(), kVar.b());
    }

    public i a(f1.d dVar) {
        j1.h.d(dVar);
        this.f8429f = e().a(dVar);
        return this;
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public i clone() {
        try {
            i iVar = (i) super.clone();
            iVar.f8429f = iVar.f8429f.clone();
            iVar.f8430g = iVar.f8430g.clone();
            return iVar;
        } catch (CloneNotSupportedException e8) {
            throw new RuntimeException(e8);
        }
    }

    protected f1.d e() {
        f1.d dVar = this.f8427d;
        f1.d dVar2 = this.f8429f;
        return dVar == dVar2 ? dVar2.clone() : dVar2;
    }

    public g1.h g(ImageView imageView) {
        j1.i.a();
        j1.h.d(imageView);
        if (!this.f8429f.K() && this.f8429f.I() && imageView.getScaleType() != null) {
            if (this.f8429f.D()) {
                this.f8429f = this.f8429f.clone();
            }
            switch (a.f8437a[imageView.getScaleType().ordinal()]) {
                case 1:
                    this.f8429f.N();
                    break;
                case 2:
                    this.f8429f.O();
                    break;
                case 3:
                case 4:
                case 5:
                    this.f8429f.P();
                    break;
                case 6:
                    this.f8429f.O();
                    break;
            }
        }
        return h(this.f8424a.a(imageView, this.f8426c));
    }

    public g1.h h(g1.h hVar) {
        j1.i.a();
        j1.h.d(hVar);
        if (!this.f8435l) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        if (hVar.g() != null) {
            this.f8425b.m(hVar);
        }
        this.f8429f.M();
        f1.a aVarB = b(hVar);
        hVar.e(aVarB);
        this.f8425b.u(hVar, aVarB);
        return hVar;
    }

    public i i(f1.c cVar) {
        this.f8432i = cVar;
        return this;
    }

    public i j(Object obj) {
        return l(obj);
    }

    public i k(String str) {
        return l(str);
    }

    public i n(k kVar) {
        this.f8430g = (k) j1.h.d(kVar);
        return this;
    }
}
