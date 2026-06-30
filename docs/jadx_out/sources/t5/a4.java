package t5;

import i5.s;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a4 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f11023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f11024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final i5.s f11025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f11026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f11027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f11028h;

    static final class a extends r5.q implements l5.b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final long f11029g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final TimeUnit f11030h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final i5.s f11031i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final int f11032j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final boolean f11033k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final long f11034l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final s.c f11035m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        long f11036n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        long f11037o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        l5.b f11038p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        e6.d f11039q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        volatile boolean f11040r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final AtomicReference f11041s;

        /* JADX INFO: renamed from: t5.a4$a$a, reason: collision with other inner class name */
        static final class RunnableC0141a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final long f11042a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final a f11043b;

            RunnableC0141a(long j7, a aVar) {
                this.f11042a = j7;
                this.f11043b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = this.f11043b;
                if (((r5.q) aVar).f10419d) {
                    aVar.f11040r = true;
                    aVar.k();
                } else {
                    ((r5.q) aVar).f10418c.offer(this);
                }
                if (aVar.e()) {
                    aVar.l();
                }
            }
        }

        a(i5.r rVar, long j7, TimeUnit timeUnit, i5.s sVar, int i7, long j8, boolean z7) {
            super(rVar, new v5.a());
            this.f11041s = new AtomicReference();
            this.f11029g = j7;
            this.f11030h = timeUnit;
            this.f11031i = sVar;
            this.f11032j = i7;
            this.f11034l = j8;
            this.f11033k = z7;
            if (z7) {
                this.f11035m = sVar.a();
            } else {
                this.f11035m = null;
            }
        }

        @Override // l5.b
        public void dispose() {
            this.f10419d = true;
        }

        void k() {
            o5.d.a(this.f11041s);
            s.c cVar = this.f11035m;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        void l() {
            v5.a aVar = (v5.a) this.f10418c;
            i5.r rVar = this.f10417b;
            e6.d dVarF = this.f11039q;
            int iA = 1;
            while (!this.f11040r) {
                boolean z7 = this.f10420e;
                Object objPoll = aVar.poll();
                boolean z8 = objPoll == null;
                boolean z9 = objPoll instanceof RunnableC0141a;
                if (z7 && (z8 || z9)) {
                    this.f11039q = null;
                    aVar.clear();
                    k();
                    Throwable th = this.f10421f;
                    if (th != null) {
                        dVarF.onError(th);
                        return;
                    } else {
                        dVarF.onComplete();
                        return;
                    }
                }
                if (z8) {
                    iA = a(-iA);
                    if (iA == 0) {
                        return;
                    }
                } else if (z9) {
                    RunnableC0141a runnableC0141a = (RunnableC0141a) objPoll;
                    if (this.f11033k || this.f11037o == runnableC0141a.f11042a) {
                        dVarF.onComplete();
                        this.f11036n = 0L;
                        dVarF = e6.d.f(this.f11032j);
                        this.f11039q = dVarF;
                        rVar.onNext(dVarF);
                    }
                } else {
                    dVarF.onNext(z5.n.h(objPoll));
                    long j7 = this.f11036n + 1;
                    if (j7 >= this.f11034l) {
                        this.f11037o++;
                        this.f11036n = 0L;
                        dVarF.onComplete();
                        dVarF = e6.d.f(this.f11032j);
                        this.f11039q = dVarF;
                        this.f10417b.onNext(dVarF);
                        if (this.f11033k) {
                            l5.b bVar = (l5.b) this.f11041s.get();
                            bVar.dispose();
                            s.c cVar = this.f11035m;
                            RunnableC0141a runnableC0141a2 = new RunnableC0141a(this.f11037o, this);
                            long j8 = this.f11029g;
                            l5.b bVarD = cVar.d(runnableC0141a2, j8, j8, this.f11030h);
                            if (!o5.c.a(this.f11041s, bVar, bVarD)) {
                                bVarD.dispose();
                            }
                        }
                    } else {
                        this.f11036n = j7;
                    }
                }
            }
            this.f11038p.dispose();
            aVar.clear();
            k();
        }

        @Override // i5.r
        public void onComplete() {
            this.f10420e = true;
            if (e()) {
                l();
            }
            this.f10417b.onComplete();
            k();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f10421f = th;
            this.f10420e = true;
            if (e()) {
                l();
            }
            this.f10417b.onError(th);
            k();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11040r) {
                return;
            }
            if (f()) {
                e6.d dVar = this.f11039q;
                dVar.onNext(obj);
                long j7 = this.f11036n + 1;
                if (j7 >= this.f11034l) {
                    this.f11037o++;
                    this.f11036n = 0L;
                    dVar.onComplete();
                    e6.d dVarF = e6.d.f(this.f11032j);
                    this.f11039q = dVarF;
                    this.f10417b.onNext(dVarF);
                    if (this.f11033k) {
                        ((l5.b) this.f11041s.get()).dispose();
                        s.c cVar = this.f11035m;
                        RunnableC0141a runnableC0141a = new RunnableC0141a(this.f11037o, this);
                        long j8 = this.f11029g;
                        o5.d.c(this.f11041s, cVar.d(runnableC0141a, j8, j8, this.f11030h));
                    }
                } else {
                    this.f11036n = j7;
                }
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.f10418c.offer(z5.n.l(obj));
                if (!e()) {
                    return;
                }
            }
            l();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            l5.b bVarE;
            if (o5.d.h(this.f11038p, bVar)) {
                this.f11038p = bVar;
                i5.r rVar = this.f10417b;
                rVar.onSubscribe(this);
                if (this.f10419d) {
                    return;
                }
                e6.d dVarF = e6.d.f(this.f11032j);
                this.f11039q = dVarF;
                rVar.onNext(dVarF);
                RunnableC0141a runnableC0141a = new RunnableC0141a(this.f11037o, this);
                if (this.f11033k) {
                    s.c cVar = this.f11035m;
                    long j7 = this.f11029g;
                    bVarE = cVar.d(runnableC0141a, j7, j7, this.f11030h);
                } else {
                    i5.s sVar = this.f11031i;
                    long j8 = this.f11029g;
                    bVarE = sVar.e(runnableC0141a, j8, j8, this.f11030h);
                }
                o5.d.c(this.f11041s, bVarE);
            }
        }
    }

    static final class b extends r5.q implements i5.r, l5.b, Runnable {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final Object f11044o = new Object();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final long f11045g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final TimeUnit f11046h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final i5.s f11047i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final int f11048j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        l5.b f11049k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        e6.d f11050l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final AtomicReference f11051m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        volatile boolean f11052n;

        b(i5.r rVar, long j7, TimeUnit timeUnit, i5.s sVar, int i7) {
            super(rVar, new v5.a());
            this.f11051m = new AtomicReference();
            this.f11045g = j7;
            this.f11046h = timeUnit;
            this.f11047i = sVar;
            this.f11048j = i7;
        }

        @Override // l5.b
        public void dispose() {
            this.f10419d = true;
        }

        void i() {
            o5.d.a(this.f11051m);
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
        
            r2.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
        
            r2.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
        
            r7.f11050l = null;
            r0.clear();
            i();
            r0 = r7.f10421f;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
        
            if (r0 == null) goto L11;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void j() {
            /*
                r7 = this;
                q5.e r0 = r7.f10418c
                v5.a r0 = (v5.a) r0
                i5.r r1 = r7.f10417b
                e6.d r2 = r7.f11050l
                r3 = 1
            L9:
                boolean r4 = r7.f11052n
                boolean r5 = r7.f10420e
                java.lang.Object r6 = r0.poll()
                if (r5 == 0) goto L2e
                if (r6 == 0) goto L19
                java.lang.Object r5 = t5.a4.b.f11044o
                if (r6 != r5) goto L2e
            L19:
                r1 = 0
                r7.f11050l = r1
                r0.clear()
                r7.i()
                java.lang.Throwable r0 = r7.f10421f
                if (r0 == 0) goto L2a
                r2.onError(r0)
                goto L2d
            L2a:
                r2.onComplete()
            L2d:
                return
            L2e:
                if (r6 != 0) goto L38
                int r3 = -r3
                int r3 = r7.a(r3)
                if (r3 != 0) goto L9
                return
            L38:
                java.lang.Object r5 = t5.a4.b.f11044o
                if (r6 != r5) goto L53
                r2.onComplete()
                if (r4 != 0) goto L4d
                int r2 = r7.f11048j
                e6.d r2 = e6.d.f(r2)
                r7.f11050l = r2
                r1.onNext(r2)
                goto L9
            L4d:
                l5.b r4 = r7.f11049k
                r4.dispose()
                goto L9
            L53:
                java.lang.Object r4 = z5.n.h(r6)
                r2.onNext(r4)
                goto L9
            */
            throw new UnsupportedOperationException("Method not decompiled: t5.a4.b.j():void");
        }

        @Override // i5.r
        public void onComplete() {
            this.f10420e = true;
            if (e()) {
                j();
            }
            i();
            this.f10417b.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f10421f = th;
            this.f10420e = true;
            if (e()) {
                j();
            }
            i();
            this.f10417b.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11052n) {
                return;
            }
            if (f()) {
                this.f11050l.onNext(obj);
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.f10418c.offer(z5.n.l(obj));
                if (!e()) {
                    return;
                }
            }
            j();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11049k, bVar)) {
                this.f11049k = bVar;
                this.f11050l = e6.d.f(this.f11048j);
                i5.r rVar = this.f10417b;
                rVar.onSubscribe(this);
                rVar.onNext(this.f11050l);
                if (this.f10419d) {
                    return;
                }
                i5.s sVar = this.f11047i;
                long j7 = this.f11045g;
                o5.d.c(this.f11051m, sVar.e(this, j7, j7, this.f11046h));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10419d) {
                this.f11052n = true;
                i();
            }
            this.f10418c.offer(f11044o);
            if (e()) {
                j();
            }
        }
    }

    static final class c extends r5.q implements l5.b, Runnable {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final long f11053g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final long f11054h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final TimeUnit f11055i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final s.c f11056j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final int f11057k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final List f11058l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        l5.b f11059m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        volatile boolean f11060n;

        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final e6.d f11061a;

            a(e6.d dVar) {
                this.f11061a = dVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.i(this.f11061a);
            }
        }

        static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final e6.d f11063a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final boolean f11064b;

            b(e6.d dVar, boolean z7) {
                this.f11063a = dVar;
                this.f11064b = z7;
            }
        }

        c(i5.r rVar, long j7, long j8, TimeUnit timeUnit, s.c cVar, int i7) {
            super(rVar, new v5.a());
            this.f11053g = j7;
            this.f11054h = j8;
            this.f11055i = timeUnit;
            this.f11056j = cVar;
            this.f11057k = i7;
            this.f11058l = new LinkedList();
        }

        @Override // l5.b
        public void dispose() {
            this.f10419d = true;
        }

        void i(e6.d dVar) {
            this.f10418c.offer(new b(dVar, false));
            if (e()) {
                k();
            }
        }

        void j() {
            this.f11056j.dispose();
        }

        void k() {
            v5.a aVar = (v5.a) this.f10418c;
            i5.r rVar = this.f10417b;
            List list = this.f11058l;
            int iA = 1;
            while (!this.f11060n) {
                boolean z7 = this.f10420e;
                Object objPoll = aVar.poll();
                boolean z8 = objPoll == null;
                boolean z9 = objPoll instanceof b;
                if (z7 && (z8 || z9)) {
                    aVar.clear();
                    Throwable th = this.f10421f;
                    if (th != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((e6.d) it.next()).onError(th);
                        }
                    } else {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((e6.d) it2.next()).onComplete();
                        }
                    }
                    j();
                    list.clear();
                    return;
                }
                if (z8) {
                    iA = a(-iA);
                    if (iA == 0) {
                        return;
                    }
                } else if (z9) {
                    b bVar = (b) objPoll;
                    if (!bVar.f11064b) {
                        list.remove(bVar.f11063a);
                        bVar.f11063a.onComplete();
                        if (list.isEmpty() && this.f10419d) {
                            this.f11060n = true;
                        }
                    } else if (!this.f10419d) {
                        e6.d dVarF = e6.d.f(this.f11057k);
                        list.add(dVarF);
                        rVar.onNext(dVarF);
                        this.f11056j.c(new a(dVarF), this.f11053g, this.f11055i);
                    }
                } else {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((e6.d) it3.next()).onNext(objPoll);
                    }
                }
            }
            this.f11059m.dispose();
            j();
            aVar.clear();
            list.clear();
        }

        @Override // i5.r
        public void onComplete() {
            this.f10420e = true;
            if (e()) {
                k();
            }
            this.f10417b.onComplete();
            j();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f10421f = th;
            this.f10420e = true;
            if (e()) {
                k();
            }
            this.f10417b.onError(th);
            j();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (f()) {
                Iterator it = this.f11058l.iterator();
                while (it.hasNext()) {
                    ((e6.d) it.next()).onNext(obj);
                }
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.f10418c.offer(obj);
                if (!e()) {
                    return;
                }
            }
            k();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11059m, bVar)) {
                this.f11059m = bVar;
                this.f10417b.onSubscribe(this);
                if (this.f10419d) {
                    return;
                }
                e6.d dVarF = e6.d.f(this.f11057k);
                this.f11058l.add(dVarF);
                this.f10417b.onNext(dVarF);
                this.f11056j.c(new a(dVarF), this.f11053g, this.f11055i);
                s.c cVar = this.f11056j;
                long j7 = this.f11054h;
                cVar.d(this, j7, j7, this.f11055i);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = new b(e6.d.f(this.f11057k), true);
            if (!this.f10419d) {
                this.f10418c.offer(bVar);
            }
            if (e()) {
                k();
            }
        }
    }

    public a4(i5.p pVar, long j7, long j8, TimeUnit timeUnit, i5.s sVar, long j9, int i7, boolean z7) {
        super(pVar);
        this.f11022b = j7;
        this.f11023c = j8;
        this.f11024d = timeUnit;
        this.f11025e = sVar;
        this.f11026f = j9;
        this.f11027g = i7;
        this.f11028h = z7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        b6.e eVar = new b6.e(rVar);
        long j7 = this.f11022b;
        long j8 = this.f11023c;
        if (j7 != j8) {
            this.f10983a.subscribe(new c(eVar, j7, j8, this.f11024d, this.f11025e.a(), this.f11027g));
            return;
        }
        long j9 = this.f11026f;
        if (j9 == Long.MAX_VALUE) {
            this.f10983a.subscribe(new b(eVar, this.f11022b, this.f11024d, this.f11025e, this.f11027g));
        } else {
            this.f10983a.subscribe(new a(eVar, j7, this.f11024d, this.f11025e, this.f11027g, j9, this.f11028h));
        }
    }
}
