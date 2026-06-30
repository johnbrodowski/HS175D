package t5;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import t5.g1;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.p f11604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.n f11605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final n5.n f11606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final n5.c f11607e;

    static final class a extends AtomicInteger implements l5.b, g1.b {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        static final Integer f11608n = 1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        static final Integer f11609o = 2;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        static final Integer f11610p = 3;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final Integer f11611q = 4;
        private static final long serialVersionUID = -6071216598687999801L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11612a;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final n5.n f11618g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final n5.n f11619h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final n5.c f11620i;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f11622k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f11623l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        volatile boolean f11624m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final l5.a f11614c = new l5.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final v5.c f11613b = new v5.c(i5.l.bufferSize());

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Map f11615d = new LinkedHashMap();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Map f11616e = new LinkedHashMap();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference f11617f = new AtomicReference();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicInteger f11621j = new AtomicInteger(2);

        a(i5.r rVar, n5.n nVar, n5.n nVar2, n5.c cVar) {
            this.f11612a = rVar;
            this.f11618g = nVar;
            this.f11619h = nVar2;
            this.f11620i = cVar;
        }

        @Override // t5.g1.b
        public void a(Throwable th) {
            if (!z5.j.a(this.f11617f, th)) {
                c6.a.s(th);
            } else {
                this.f11621j.decrementAndGet();
                g();
            }
        }

        @Override // t5.g1.b
        public void b(boolean z7, g1.c cVar) {
            synchronized (this) {
                try {
                    this.f11613b.m(z7 ? f11610p : f11611q, cVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            g();
        }

        @Override // t5.g1.b
        public void c(Throwable th) {
            if (z5.j.a(this.f11617f, th)) {
                g();
            } else {
                c6.a.s(th);
            }
        }

        @Override // t5.g1.b
        public void d(g1.d dVar) {
            this.f11614c.b(dVar);
            this.f11621j.decrementAndGet();
            g();
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11624m) {
                return;
            }
            this.f11624m = true;
            f();
            if (getAndIncrement() == 0) {
                this.f11613b.clear();
            }
        }

        @Override // t5.g1.b
        public void e(boolean z7, Object obj) {
            synchronized (this) {
                try {
                    this.f11613b.m(z7 ? f11608n : f11609o, obj);
                } catch (Throwable th) {
                    throw th;
                }
            }
            g();
        }

        void f() {
            this.f11614c.dispose();
        }

        void g() {
            if (getAndIncrement() != 0) {
                return;
            }
            v5.c cVar = this.f11613b;
            i5.r rVar = this.f11612a;
            int iAddAndGet = 1;
            while (!this.f11624m) {
                if (((Throwable) this.f11617f.get()) != null) {
                    cVar.clear();
                    f();
                    h(rVar);
                    return;
                }
                boolean z7 = this.f11621j.get() == 0;
                Integer num = (Integer) cVar.poll();
                boolean z8 = num == null;
                if (z7 && z8) {
                    this.f11615d.clear();
                    this.f11616e.clear();
                    this.f11614c.dispose();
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
                    if (num == f11608n) {
                        int i7 = this.f11622k;
                        this.f11622k = i7 + 1;
                        this.f11615d.put(Integer.valueOf(i7), objPoll);
                        try {
                            i5.p pVar = (i5.p) p5.b.e(this.f11618g.apply(objPoll), "The leftEnd returned a null ObservableSource");
                            g1.c cVar2 = new g1.c(this, true, i7);
                            this.f11614c.c(cVar2);
                            pVar.subscribe(cVar2);
                            if (((Throwable) this.f11617f.get()) != null) {
                                cVar.clear();
                                f();
                                h(rVar);
                                return;
                            } else {
                                Iterator it = this.f11616e.values().iterator();
                                while (it.hasNext()) {
                                    try {
                                        rVar.onNext(p5.b.e(this.f11620i.apply(objPoll, it.next()), "The resultSelector returned a null value"));
                                    } catch (Throwable th) {
                                        i(th, rVar, cVar);
                                        return;
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            i(th2, rVar, cVar);
                            return;
                        }
                    } else if (num == f11609o) {
                        int i8 = this.f11623l;
                        this.f11623l = i8 + 1;
                        this.f11616e.put(Integer.valueOf(i8), objPoll);
                        try {
                            i5.p pVar2 = (i5.p) p5.b.e(this.f11619h.apply(objPoll), "The rightEnd returned a null ObservableSource");
                            g1.c cVar3 = new g1.c(this, false, i8);
                            this.f11614c.c(cVar3);
                            pVar2.subscribe(cVar3);
                            if (((Throwable) this.f11617f.get()) != null) {
                                cVar.clear();
                                f();
                                h(rVar);
                                return;
                            } else {
                                Iterator it2 = this.f11615d.values().iterator();
                                while (it2.hasNext()) {
                                    try {
                                        rVar.onNext(p5.b.e(this.f11620i.apply(it2.next(), objPoll), "The resultSelector returned a null value"));
                                    } catch (Throwable th3) {
                                        i(th3, rVar, cVar);
                                        return;
                                    }
                                }
                            }
                        } catch (Throwable th4) {
                            i(th4, rVar, cVar);
                            return;
                        }
                    } else if (num == f11610p) {
                        g1.c cVar4 = (g1.c) objPoll;
                        this.f11615d.remove(Integer.valueOf(cVar4.f11322c));
                        this.f11614c.a(cVar4);
                    } else {
                        g1.c cVar5 = (g1.c) objPoll;
                        this.f11616e.remove(Integer.valueOf(cVar5.f11322c));
                        this.f11614c.a(cVar5);
                    }
                }
            }
            cVar.clear();
        }

        void h(i5.r rVar) {
            Throwable thB = z5.j.b(this.f11617f);
            this.f11615d.clear();
            this.f11616e.clear();
            rVar.onError(thB);
        }

        void i(Throwable th, i5.r rVar, v5.c cVar) {
            m5.b.b(th);
            z5.j.a(this.f11617f, th);
            cVar.clear();
            f();
            h(rVar);
        }
    }

    public n1(i5.p pVar, i5.p pVar2, n5.n nVar, n5.n nVar2, n5.c cVar) {
        super(pVar);
        this.f11604b = pVar2;
        this.f11605c = nVar;
        this.f11606d = nVar2;
        this.f11607e = cVar;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        a aVar = new a(rVar, this.f11605c, this.f11606d, this.f11607e);
        rVar.onSubscribe(aVar);
        g1.d dVar = new g1.d(aVar, true);
        aVar.f11614c.c(dVar);
        g1.d dVar2 = new g1.d(aVar, false);
        aVar.f11614c.c(dVar2);
        this.f10983a.subscribe(dVar);
        this.f11604b.subscribe(dVar2);
    }
}
