package o0;

import android.util.Log;
import androidx.core.util.Pools;
import i0.h;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import k1.a;
import o0.d;
import o0.g;

/* JADX INFO: loaded from: classes.dex */
class f implements d.a, Runnable, Comparable, a.f {
    private m0.b A;
    private volatile o0.d B;
    private volatile boolean C;
    private volatile boolean D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f9625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Pools.Pool f9626e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private i0.e f9629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    l0.h f9630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private i0.g f9631j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private l f9632k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f9633l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f9634m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    o0.h f9635n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    l0.j f9636o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f9637p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f9638q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private h f9639r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private g f9640s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f9641t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f9642u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Thread f9643v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    l0.h f9644w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private l0.h f9645x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Object f9646y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private l0.a f9647z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final o0.e f9622a = new o0.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f9623b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k1.b f9624c = k1.b.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final d f9627f = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C0096f f9628g = new C0096f();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f9649b;

        static {
            int[] iArr = new int[h.values().length];
            f9649b = iArr;
            try {
                iArr[h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9649b[h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9649b[h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9649b[h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9649b[h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[g.values().length];
            f9648a = iArr2;
            try {
                iArr2[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9648a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9648a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    interface b {
        void a(f fVar);

        void b(s sVar, l0.a aVar);

        void c(o oVar);
    }

    private final class c implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l0.a f9650a;

        c(l0.a aVar) {
            this.f9650a = aVar;
        }

        private Class b(s sVar) {
            return sVar.get().getClass();
        }

        @Override // o0.g.a
        public s a(s sVar) {
            s sVarA;
            l0.m mVar;
            l0.c cVarB;
            l0.h uVar;
            Class clsB = b(sVar);
            l0.l lVarL = null;
            if (this.f9650a != l0.a.RESOURCE_DISK_CACHE) {
                l0.m mVarO = f.this.f9622a.o(clsB);
                i0.e eVar = f.this.f9629h;
                f fVar = f.this;
                mVar = mVarO;
                sVarA = mVarO.a(eVar, sVar, fVar.f9633l, fVar.f9634m);
            } else {
                sVarA = sVar;
                mVar = null;
            }
            if (!sVar.equals(sVarA)) {
                sVar.recycle();
            }
            if (f.this.f9622a.s(sVarA)) {
                lVarL = f.this.f9622a.l(sVarA);
                cVarB = lVarL.b(f.this.f9636o);
            } else {
                cVarB = l0.c.NONE;
            }
            l0.l lVar = lVarL;
            f fVar2 = f.this;
            if (!f.this.f9635n.d(!fVar2.f9622a.t(fVar2.f9644w), this.f9650a, cVarB)) {
                return sVarA;
            }
            if (lVar == null) {
                throw new h.d(sVarA.get().getClass());
            }
            if (cVarB == l0.c.SOURCE) {
                f fVar3 = f.this;
                uVar = new o0.b(fVar3.f9644w, fVar3.f9630i);
            } else {
                if (cVarB != l0.c.TRANSFORMED) {
                    throw new IllegalArgumentException("Unknown strategy: " + cVarB);
                }
                f fVar4 = f.this;
                uVar = new u(fVar4.f9644w, fVar4.f9630i, fVar4.f9633l, fVar4.f9634m, mVar, clsB, fVar4.f9636o);
            }
            r rVarD = r.d(sVarA);
            f.this.f9627f.d(uVar, lVar, rVarD);
            return rVarD;
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private l0.h f9652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l0.l f9653b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private r f9654c;

        d() {
        }

        void a() {
            this.f9652a = null;
            this.f9653b = null;
            this.f9654c = null;
        }

        void b(e eVar, l0.j jVar) {
            try {
                eVar.a().a(this.f9652a, new o0.c(this.f9653b, this.f9654c, jVar));
            } finally {
                this.f9654c.g();
            }
        }

        boolean c() {
            return this.f9654c != null;
        }

        void d(l0.h hVar, l0.l lVar, r rVar) {
            this.f9652a = hVar;
            this.f9653b = lVar;
            this.f9654c = rVar;
        }
    }

    interface e {
        q0.a a();
    }

    /* JADX INFO: renamed from: o0.f$f, reason: collision with other inner class name */
    private static class C0096f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f9655a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f9656b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f9657c;

        C0096f() {
        }

        private boolean a(boolean z7) {
            return (this.f9657c || z7 || this.f9656b) && this.f9655a;
        }

        synchronized boolean b() {
            this.f9656b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f9657c = true;
            return a(false);
        }

        synchronized boolean d(boolean z7) {
            this.f9655a = true;
            return a(z7);
        }

        synchronized void e() {
            this.f9656b = false;
            this.f9655a = false;
            this.f9657c = false;
        }
    }

    private enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    private enum h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    f(e eVar, Pools.Pool pool) {
        this.f9625d = eVar;
        this.f9626e = pool;
    }

    private void A() {
        this.f9624c.c();
        if (this.C) {
            throw new IllegalStateException("Already notified");
        }
        this.C = true;
    }

    private s h(m0.b bVar, Object obj, l0.a aVar) {
        if (obj == null) {
            bVar.b();
            return null;
        }
        try {
            long jB = j1.d.b();
            s sVarI = i(obj, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                o("Decoded result " + sVarI, jB);
            }
            return sVarI;
        } finally {
            bVar.b();
        }
    }

    private s i(Object obj, l0.a aVar) {
        return y(obj, aVar, this.f9622a.g(obj.getClass()));
    }

    private void j() {
        s sVarH;
        if (Log.isLoggable("DecodeJob", 2)) {
            p("Retrieved data", this.f9641t, "data: " + this.f9646y + ", cache key: " + this.f9644w + ", fetcher: " + this.A);
        }
        try {
            sVarH = h(this.A, this.f9646y, this.f9647z);
        } catch (o e8) {
            e8.i(this.f9645x, this.f9647z);
            this.f9623b.add(e8);
            sVarH = null;
        }
        if (sVarH != null) {
            r(sVarH, this.f9647z);
        } else {
            x();
        }
    }

    private o0.d k() {
        int i7 = a.f9649b[this.f9639r.ordinal()];
        if (i7 == 1) {
            return new t(this.f9622a, this);
        }
        if (i7 == 2) {
            return new o0.a(this.f9622a, this);
        }
        if (i7 == 3) {
            return new w(this.f9622a, this);
        }
        if (i7 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f9639r);
    }

    private h l(h hVar) {
        int i7 = a.f9649b[hVar.ordinal()];
        if (i7 == 1) {
            return this.f9635n.a() ? h.DATA_CACHE : l(h.DATA_CACHE);
        }
        if (i7 == 2) {
            return this.f9642u ? h.FINISHED : h.SOURCE;
        }
        if (i7 == 3 || i7 == 4) {
            return h.FINISHED;
        }
        if (i7 == 5) {
            return this.f9635n.b() ? h.RESOURCE_CACHE : l(h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + hVar);
    }

    private int m() {
        return this.f9631j.ordinal();
    }

    private void o(String str, long j7) {
        p(str, j7, null);
    }

    private void p(String str, long j7, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(j1.d.a(j7));
        sb.append(", load key: ");
        sb.append(this.f9632k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    private void q(s sVar, l0.a aVar) {
        A();
        this.f9637p.b(sVar, aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void r(s sVar, l0.a aVar) {
        r rVar;
        if (sVar instanceof p) {
            ((p) sVar).a();
        }
        if (this.f9627f.c()) {
            sVar = r.d(sVar);
            rVar = sVar;
        } else {
            rVar = 0;
        }
        q(sVar, aVar);
        this.f9639r = h.ENCODE;
        try {
            if (this.f9627f.c()) {
                this.f9627f.b(this.f9625d, this.f9636o);
            }
        } finally {
            if (rVar != 0) {
                rVar.g();
            }
            t();
        }
    }

    private void s() {
        A();
        this.f9637p.c(new o("Failed to load resource", new ArrayList(this.f9623b)));
        u();
    }

    private void t() {
        if (this.f9628g.b()) {
            w();
        }
    }

    private void u() {
        if (this.f9628g.c()) {
            w();
        }
    }

    private void w() {
        this.f9628g.e();
        this.f9627f.a();
        this.f9622a.a();
        this.C = false;
        this.f9629h = null;
        this.f9630i = null;
        this.f9636o = null;
        this.f9631j = null;
        this.f9632k = null;
        this.f9637p = null;
        this.f9639r = null;
        this.B = null;
        this.f9643v = null;
        this.f9644w = null;
        this.f9646y = null;
        this.f9647z = null;
        this.A = null;
        this.f9641t = 0L;
        this.D = false;
        this.f9623b.clear();
        this.f9626e.release(this);
    }

    private void x() {
        this.f9643v = Thread.currentThread();
        this.f9641t = j1.d.b();
        boolean zF = false;
        while (!this.D && this.B != null && !(zF = this.B.f())) {
            this.f9639r = l(this.f9639r);
            this.B = k();
            if (this.f9639r == h.SOURCE) {
                a();
                return;
            }
        }
        if ((this.f9639r == h.FINISHED || this.D) && !zF) {
            s();
        }
    }

    private s y(Object obj, l0.a aVar, q qVar) {
        m0.c cVarI = this.f9629h.e().i(obj);
        try {
            return qVar.a(cVarI, this.f9636o, this.f9633l, this.f9634m, new c(aVar));
        } finally {
            cVarI.b();
        }
    }

    private void z() {
        int i7 = a.f9648a[this.f9640s.ordinal()];
        if (i7 == 1) {
            this.f9639r = l(h.INITIALIZE);
            this.B = k();
            x();
        } else if (i7 == 2) {
            x();
        } else {
            if (i7 == 3) {
                j();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f9640s);
        }
    }

    boolean B() {
        h hVarL = l(h.INITIALIZE);
        return hVarL == h.RESOURCE_CACHE || hVarL == h.DATA_CACHE;
    }

    @Override // o0.d.a
    public void a() {
        this.f9640s = g.SWITCH_TO_SOURCE_SERVICE;
        this.f9637p.a(this);
    }

    @Override // o0.d.a
    public void b(l0.h hVar, Exception exc, m0.b bVar, l0.a aVar) {
        bVar.b();
        o oVar = new o("Fetching data failed", exc);
        oVar.j(hVar, aVar, bVar.a());
        this.f9623b.add(oVar);
        if (Thread.currentThread() == this.f9643v) {
            x();
        } else {
            this.f9640s = g.SWITCH_TO_SOURCE_SERVICE;
            this.f9637p.a(this);
        }
    }

    @Override // o0.d.a
    public void d(l0.h hVar, Object obj, m0.b bVar, l0.a aVar, l0.h hVar2) {
        this.f9644w = hVar;
        this.f9646y = obj;
        this.A = bVar;
        this.f9647z = aVar;
        this.f9645x = hVar2;
        if (Thread.currentThread() == this.f9643v) {
            j();
        } else {
            this.f9640s = g.DECODE_DATA;
            this.f9637p.a(this);
        }
    }

    @Override // k1.a.f
    public k1.b e() {
        return this.f9624c;
    }

    public void f() {
        this.D = true;
        o0.d dVar = this.B;
        if (dVar != null) {
            dVar.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int compareTo(f fVar) {
        int iM = m() - fVar.m();
        return iM == 0 ? this.f9638q - fVar.f9638q : iM;
    }

    f n(i0.e eVar, Object obj, l lVar, l0.h hVar, int i7, int i8, Class cls, Class cls2, i0.g gVar, o0.h hVar2, Map map, boolean z7, boolean z8, l0.j jVar, b bVar, int i9) {
        this.f9622a.r(eVar, obj, hVar, i7, i8, hVar2, cls, cls2, gVar, jVar, map, z7, this.f9625d);
        this.f9629h = eVar;
        this.f9630i = hVar;
        this.f9631j = gVar;
        this.f9632k = lVar;
        this.f9633l = i7;
        this.f9634m = i8;
        this.f9635n = hVar2;
        this.f9642u = z8;
        this.f9636o = jVar;
        this.f9637p = bVar;
        this.f9638q = i9;
        this.f9640s = g.INITIALIZE;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.D) {
                s();
            } else {
                z();
            }
        } catch (RuntimeException e8) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.D + ", stage: " + this.f9639r, e8);
            }
            if (this.f9639r != h.ENCODE) {
                s();
            }
            if (!this.D) {
                throw e8;
            }
        }
    }

    void v(boolean z7) {
        if (this.f9628g.d(z7)) {
            w();
        }
    }
}
