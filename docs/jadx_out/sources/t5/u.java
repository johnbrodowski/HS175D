package t5;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class u extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f11927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f11928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final z5.i f11929d;

    static final class a extends AtomicInteger implements i5.r, l5.b {
        private static final long serialVersionUID = -6951100001833242599L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.n f11931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f11932c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final C0148a f11934e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final boolean f11936g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        q5.f f11937h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        l5.b f11938i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f11939j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f11940k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        volatile boolean f11941l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f11942m;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final z5.c f11933d = new z5.c();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final o5.k f11935f = new o5.k();

        /* JADX INFO: renamed from: t5.u$a$a, reason: collision with other inner class name */
        static final class C0148a implements i5.r {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final i5.r f11943a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final a f11944b;

            C0148a(i5.r rVar, a aVar) {
                this.f11943a = rVar;
                this.f11944b = aVar;
            }

            @Override // i5.r
            public void onComplete() {
                a aVar = this.f11944b;
                aVar.f11939j = false;
                aVar.a();
            }

            @Override // i5.r
            public void onError(Throwable th) {
                a aVar = this.f11944b;
                if (!aVar.f11933d.a(th)) {
                    c6.a.s(th);
                    return;
                }
                if (!aVar.f11936g) {
                    aVar.f11938i.dispose();
                }
                aVar.f11939j = false;
                aVar.a();
            }

            @Override // i5.r
            public void onNext(Object obj) {
                this.f11943a.onNext(obj);
            }

            @Override // i5.r
            public void onSubscribe(l5.b bVar) {
                this.f11944b.f11935f.b(bVar);
            }
        }

        a(i5.r rVar, n5.n nVar, int i7, boolean z7) {
            this.f11930a = rVar;
            this.f11931b = nVar;
            this.f11932c = i7;
            this.f11936g = z7;
            this.f11934e = new C0148a(rVar, this);
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            i5.r rVar = this.f11930a;
            q5.f fVar = this.f11937h;
            z5.c cVar = this.f11933d;
            while (true) {
                if (!this.f11939j) {
                    if (this.f11941l) {
                        fVar.clear();
                        return;
                    }
                    if (!this.f11936g && ((Throwable) cVar.get()) != null) {
                        fVar.clear();
                        rVar.onError(cVar.b());
                        return;
                    }
                    boolean z7 = this.f11940k;
                    try {
                        Object objPoll = fVar.poll();
                        boolean z8 = objPoll == null;
                        if (z7 && z8) {
                            Throwable thB = cVar.b();
                            if (thB != null) {
                                rVar.onError(thB);
                                return;
                            } else {
                                rVar.onComplete();
                                return;
                            }
                        }
                        if (!z8) {
                            try {
                                i5.p pVar = (i5.p) p5.b.e(this.f11931b.apply(objPoll), "The mapper returned a null ObservableSource");
                                if (pVar instanceof Callable) {
                                    try {
                                        Object objCall = ((Callable) pVar).call();
                                        if (objCall != null && !this.f11941l) {
                                            rVar.onNext(objCall);
                                        }
                                    } catch (Throwable th) {
                                        m5.b.b(th);
                                        cVar.a(th);
                                    }
                                } else {
                                    this.f11939j = true;
                                    pVar.subscribe(this.f11934e);
                                }
                            } catch (Throwable th2) {
                                m5.b.b(th2);
                                this.f11938i.dispose();
                                fVar.clear();
                                cVar.a(th2);
                                rVar.onError(cVar.b());
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        m5.b.b(th3);
                        this.f11938i.dispose();
                        cVar.a(th3);
                        rVar.onError(cVar.b());
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // l5.b
        public void dispose() {
            this.f11941l = true;
            this.f11938i.dispose();
            this.f11935f.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            this.f11940k = true;
            a();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (!this.f11933d.a(th)) {
                c6.a.s(th);
            } else {
                this.f11940k = true;
                a();
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11942m == 0) {
                this.f11937h.offer(obj);
            }
            a();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11938i, bVar)) {
                this.f11938i = bVar;
                if (bVar instanceof q5.b) {
                    q5.b bVar2 = (q5.b) bVar;
                    int iA = bVar2.a(3);
                    if (iA == 1) {
                        this.f11942m = iA;
                        this.f11937h = bVar2;
                        this.f11940k = true;
                        this.f11930a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iA == 2) {
                        this.f11942m = iA;
                        this.f11937h = bVar2;
                        this.f11930a.onSubscribe(this);
                        return;
                    }
                }
                this.f11937h = new v5.c(this.f11932c);
                this.f11930a.onSubscribe(this);
            }
        }
    }

    static final class b extends AtomicInteger implements i5.r, l5.b {
        private static final long serialVersionUID = 8828587559905699186L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final o5.k f11946b = new o5.k();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n5.n f11947c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final i5.r f11948d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f11949e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        q5.f f11950f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        l5.b f11951g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f11952h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f11953i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f11954j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f11955k;

        static final class a implements i5.r {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final i5.r f11956a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final b f11957b;

            a(i5.r rVar, b bVar) {
                this.f11956a = rVar;
                this.f11957b = bVar;
            }

            @Override // i5.r
            public void onComplete() {
                this.f11957b.b();
            }

            @Override // i5.r
            public void onError(Throwable th) {
                this.f11957b.dispose();
                this.f11956a.onError(th);
            }

            @Override // i5.r
            public void onNext(Object obj) {
                this.f11956a.onNext(obj);
            }

            @Override // i5.r
            public void onSubscribe(l5.b bVar) {
                this.f11957b.c(bVar);
            }
        }

        b(i5.r rVar, n5.n nVar, int i7) {
            this.f11945a = rVar;
            this.f11947c = nVar;
            this.f11949e = i7;
            this.f11948d = new a(rVar, this);
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.f11953i) {
                if (!this.f11952h) {
                    boolean z7 = this.f11954j;
                    try {
                        Object objPoll = this.f11950f.poll();
                        boolean z8 = objPoll == null;
                        if (z7 && z8) {
                            this.f11945a.onComplete();
                            return;
                        }
                        if (!z8) {
                            try {
                                i5.p pVar = (i5.p) p5.b.e(this.f11947c.apply(objPoll), "The mapper returned a null ObservableSource");
                                this.f11952h = true;
                                pVar.subscribe(this.f11948d);
                            } catch (Throwable th) {
                                m5.b.b(th);
                                dispose();
                                this.f11950f.clear();
                                this.f11945a.onError(th);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        m5.b.b(th2);
                        dispose();
                        this.f11950f.clear();
                        this.f11945a.onError(th2);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.f11950f.clear();
        }

        void b() {
            this.f11952h = false;
            a();
        }

        void c(l5.b bVar) {
            this.f11946b.c(bVar);
        }

        @Override // l5.b
        public void dispose() {
            this.f11953i = true;
            this.f11946b.dispose();
            this.f11951g.dispose();
            if (getAndIncrement() == 0) {
                this.f11950f.clear();
            }
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11954j) {
                return;
            }
            this.f11954j = true;
            a();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11954j) {
                c6.a.s(th);
                return;
            }
            this.f11954j = true;
            dispose();
            this.f11945a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11954j) {
                return;
            }
            if (this.f11955k == 0) {
                this.f11950f.offer(obj);
            }
            a();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11951g, bVar)) {
                this.f11951g = bVar;
                if (bVar instanceof q5.b) {
                    q5.b bVar2 = (q5.b) bVar;
                    int iA = bVar2.a(3);
                    if (iA == 1) {
                        this.f11955k = iA;
                        this.f11950f = bVar2;
                        this.f11954j = true;
                        this.f11945a.onSubscribe(this);
                        a();
                        return;
                    }
                    if (iA == 2) {
                        this.f11955k = iA;
                        this.f11950f = bVar2;
                        this.f11945a.onSubscribe(this);
                        return;
                    }
                }
                this.f11950f = new v5.c(this.f11949e);
                this.f11945a.onSubscribe(this);
            }
        }
    }

    public u(i5.p pVar, n5.n nVar, int i7, z5.i iVar) {
        super(pVar);
        this.f11927b = nVar;
        this.f11929d = iVar;
        this.f11928c = Math.max(8, i7);
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        if (q2.b(this.f10983a, rVar, this.f11927b)) {
            return;
        }
        if (this.f11929d == z5.i.IMMEDIATE) {
            this.f10983a.subscribe(new b(new b6.e(rVar), this.f11927b, this.f11928c));
        } else {
            this.f10983a.subscribe(new a(rVar, this.f11927b, this.f11928c, this.f11929d == z5.i.END));
        }
    }
}
