package t5;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class g1 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.p f11299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.n f11300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final n5.n f11301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final n5.c f11302e;

    static final class a extends AtomicInteger implements l5.b, b {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final Integer f11303n = 1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final Integer f11304o = 2;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final Integer f11305p = 3;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final Integer f11306q = 4;
        private static final long serialVersionUID = -6071216598687999801L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11307a;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final n5.n f11313g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final n5.n f11314h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final n5.c f11315i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f11317k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f11318l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        volatile boolean f11319m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final l5.a f11309c = new l5.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final v5.c f11308b = new v5.c(i5.l.bufferSize());

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Map f11310d = new LinkedHashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Map f11311e = new LinkedHashMap();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference f11312f = new AtomicReference();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicInteger f11316j = new AtomicInteger(2);

        a(i5.r rVar, n5.n nVar, n5.n nVar2, n5.c cVar) {
            this.f11307a = rVar;
            this.f11313g = nVar;
            this.f11314h = nVar2;
            this.f11315i = cVar;
        }

        @Override // t5.g1.b
        public void a(Throwable th) {
            if (!z5.j.a(this.f11312f, th)) {
                c6.a.s(th);
            } else {
                this.f11316j.decrementAndGet();
                g();
            }
        }

        @Override // t5.g1.b
        public void b(boolean z7, c cVar) {
            synchronized (this) {
                try {
                    this.f11308b.m(z7 ? f11305p : f11306q, cVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            g();
        }

        @Override // t5.g1.b
        public void c(Throwable th) {
            if (z5.j.a(this.f11312f, th)) {
                g();
            } else {
                c6.a.s(th);
            }
        }

        @Override // t5.g1.b
        public void d(d dVar) {
            this.f11309c.b(dVar);
            this.f11316j.decrementAndGet();
            g();
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11319m) {
                return;
            }
            this.f11319m = true;
            f();
            if (getAndIncrement() == 0) {
                this.f11308b.clear();
            }
        }

        @Override // t5.g1.b
        public void e(boolean z7, Object obj) {
            synchronized (this) {
                try {
                    this.f11308b.m(z7 ? f11303n : f11304o, obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            g();
        }

        void f() {
            this.f11309c.dispose();
        }

        void g() {
            if (getAndIncrement() != 0) {
                return;
            }
            v5.c cVar = this.f11308b;
            i5.r rVar = this.f11307a;
            int iAddAndGet = 1;
            while (!this.f11319m) {
                if (((Throwable) this.f11312f.get()) != null) {
                    cVar.clear();
                    f();
                    h(rVar);
                    return;
                }
                boolean z7 = this.f11316j.get() == 0;
                Integer num = (Integer) cVar.poll();
                boolean z8 = num == null;
                if (z7 && z8) {
                    Iterator it = this.f11310d.values().iterator();
                    while (it.hasNext()) {
                        ((e6.d) it.next()).onComplete();
                    }
                    this.f11310d.clear();
                    this.f11311e.clear();
                    this.f11309c.dispose();
                    rVar.onComplete();
                    return;
                }
                if (z8) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    Object objPoll = cVar.poll();
                    if (num == f11303n) {
                        e6.d dVarE = e6.d.e();
                        int i7 = this.f11317k;
                        this.f11317k = i7 + 1;
                        this.f11310d.put(Integer.valueOf(i7), dVarE);
                        try {
                            i5.p pVar = (i5.p) p5.b.e(this.f11313g.apply(objPoll), "The leftEnd returned a null ObservableSource");
                            c cVar2 = new c(this, true, i7);
                            this.f11309c.c(cVar2);
                            pVar.subscribe(cVar2);
                            if (((Throwable) this.f11312f.get()) != null) {
                                cVar.clear();
                                f();
                                h(rVar);
                                return;
                            } else {
                                try {
                                    rVar.onNext(p5.b.e(this.f11315i.apply(objPoll, dVarE), "The resultSelector returned a null value"));
                                    Iterator it2 = this.f11311e.values().iterator();
                                    while (it2.hasNext()) {
                                        dVarE.onNext(it2.next());
                                    }
                                } catch (Throwable th) {
                                    i(th, rVar, cVar);
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            i(th2, rVar, cVar);
                            return;
                        }
                    } else if (num == f11304o) {
                        int i8 = this.f11318l;
                        this.f11318l = i8 + 1;
                        this.f11311e.put(Integer.valueOf(i8), objPoll);
                        try {
                            i5.p pVar2 = (i5.p) p5.b.e(this.f11314h.apply(objPoll), "The rightEnd returned a null ObservableSource");
                            c cVar3 = new c(this, false, i8);
                            this.f11309c.c(cVar3);
                            pVar2.subscribe(cVar3);
                            if (((Throwable) this.f11312f.get()) != null) {
                                cVar.clear();
                                f();
                                h(rVar);
                                return;
                            } else {
                                Iterator it3 = this.f11310d.values().iterator();
                                while (it3.hasNext()) {
                                    ((e6.d) it3.next()).onNext(objPoll);
                                }
                            }
                        } catch (Throwable th3) {
                            i(th3, rVar, cVar);
                            return;
                        }
                    } else if (num == f11305p) {
                        c cVar4 = (c) objPoll;
                        e6.d dVar = (e6.d) this.f11310d.remove(Integer.valueOf(cVar4.f11322c));
                        this.f11309c.a(cVar4);
                        if (dVar != null) {
                            dVar.onComplete();
                        }
                    } else if (num == f11306q) {
                        c cVar5 = (c) objPoll;
                        this.f11311e.remove(Integer.valueOf(cVar5.f11322c));
                        this.f11309c.a(cVar5);
                    }
                }
            }
            cVar.clear();
        }

        void h(i5.r rVar) {
            Throwable thB = z5.j.b(this.f11312f);
            Iterator it = this.f11310d.values().iterator();
            while (it.hasNext()) {
                ((e6.d) it.next()).onError(thB);
            }
            this.f11310d.clear();
            this.f11311e.clear();
            rVar.onError(thB);
        }

        void i(Throwable th, i5.r rVar, v5.c cVar) {
            m5.b.b(th);
            z5.j.a(this.f11312f, th);
            cVar.clear();
            f();
            h(rVar);
        }
    }

    interface b {
        void a(Throwable th);

        void b(boolean z7, c cVar);

        void c(Throwable th);

        void d(d dVar);

        void e(boolean z7, Object obj);
    }

    static final class c extends AtomicReference implements i5.r, l5.b {
        private static final long serialVersionUID = 1883890389173668373L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f11320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f11321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f11322c;

        c(b bVar, boolean z7, int i7) {
            this.f11320a = bVar;
            this.f11321b = z7;
            this.f11322c = i7;
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this);
        }

        @Override // i5.r
        public void onComplete() {
            this.f11320a.b(this.f11321b, this);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11320a.c(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (o5.d.a(this)) {
                this.f11320a.b(this.f11321b, this);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.f(this, bVar);
        }
    }

    static final class d extends AtomicReference implements i5.r, l5.b {
        private static final long serialVersionUID = 1883890389173668373L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f11323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f11324b;

        d(b bVar, boolean z7) {
            this.f11323a = bVar;
            this.f11324b = z7;
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this);
        }

        @Override // i5.r
        public void onComplete() {
            this.f11323a.d(this);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11323a.a(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11323a.e(this.f11324b, obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.f(this, bVar);
        }
    }

    public g1(i5.p pVar, i5.p pVar2, n5.n nVar, n5.n nVar2, n5.c cVar) {
        super(pVar);
        this.f11299b = pVar2;
        this.f11300c = nVar;
        this.f11301d = nVar2;
        this.f11302e = cVar;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        a aVar = new a(rVar, this.f11300c, this.f11301d, this.f11302e);
        rVar.onSubscribe(aVar);
        d dVar = new d(aVar, true);
        aVar.f11309c.c(dVar);
        d dVar2 = new d(aVar, false);
        aVar.f11309c.c(dVar2);
        this.f10983a.subscribe(dVar);
        this.f11299b.subscribe(dVar2);
    }
}
