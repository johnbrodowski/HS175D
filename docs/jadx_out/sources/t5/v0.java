package t5;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f12011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f12012c;

    static final class a extends AtomicInteger implements i5.r, l5.b {
        private static final long serialVersionUID = 8600231336733376951L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f12014b;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final n5.n f12018f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        l5.b f12020h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f12021i;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final l5.a f12015c = new l5.a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final z5.c f12017e = new z5.c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicInteger f12016d = new AtomicInteger(1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicReference f12019g = new AtomicReference();

        /* JADX INFO: renamed from: t5.v0$a$a, reason: collision with other inner class name */
        final class C0151a extends AtomicReference implements i5.i, l5.b {
            private static final long serialVersionUID = -502562646270949838L;

            C0151a() {
            }

            @Override // i5.i, i5.u
            public void a(Object obj) {
                a.this.g(this, obj);
            }

            @Override // l5.b
            public void dispose() {
                o5.d.a(this);
            }

            @Override // i5.i
            public void onComplete() {
                a.this.e(this);
            }

            @Override // i5.i
            public void onError(Throwable th) {
                a.this.f(this, th);
            }

            @Override // i5.i
            public void onSubscribe(l5.b bVar) {
                o5.d.f(this, bVar);
            }
        }

        a(i5.r rVar, n5.n nVar, boolean z7) {
            this.f12013a = rVar;
            this.f12018f = nVar;
            this.f12014b = z7;
        }

        void a() {
            v5.c cVar = (v5.c) this.f12019g.get();
            if (cVar != null) {
                cVar.clear();
            }
        }

        void b() {
            if (getAndIncrement() == 0) {
                c();
            }
        }

        void c() {
            i5.r rVar = this.f12013a;
            AtomicInteger atomicInteger = this.f12016d;
            AtomicReference atomicReference = this.f12019g;
            int iAddAndGet = 1;
            while (!this.f12021i) {
                if (!this.f12014b && ((Throwable) this.f12017e.get()) != null) {
                    Throwable thB = this.f12017e.b();
                    a();
                    rVar.onError(thB);
                    return;
                }
                boolean z7 = atomicInteger.get() == 0;
                v5.c cVar = (v5.c) atomicReference.get();
                Object objPoll = cVar != null ? cVar.poll() : null;
                boolean z8 = objPoll == null;
                if (z7 && z8) {
                    Throwable thB2 = this.f12017e.b();
                    if (thB2 != null) {
                        rVar.onError(thB2);
                        return;
                    } else {
                        rVar.onComplete();
                        return;
                    }
                }
                if (z8) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    rVar.onNext(objPoll);
                }
            }
            a();
        }

        v5.c d() {
            v5.c cVar;
            do {
                v5.c cVar2 = (v5.c) this.f12019g.get();
                if (cVar2 != null) {
                    return cVar2;
                }
                cVar = new v5.c(i5.l.bufferSize());
            } while (!o5.c.a(this.f12019g, null, cVar));
            return cVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f12021i = true;
            this.f12020h.dispose();
            this.f12015c.dispose();
        }

        void e(C0151a c0151a) {
            this.f12015c.b(c0151a);
            if (get() == 0) {
                if (compareAndSet(0, 1)) {
                    boolean z7 = this.f12016d.decrementAndGet() == 0;
                    v5.c cVar = (v5.c) this.f12019g.get();
                    if (!z7 || (cVar != null && !cVar.isEmpty())) {
                        if (decrementAndGet() == 0) {
                            return;
                        }
                        c();
                        return;
                    } else {
                        Throwable thB = this.f12017e.b();
                        if (thB != null) {
                            this.f12013a.onError(thB);
                            return;
                        } else {
                            this.f12013a.onComplete();
                            return;
                        }
                    }
                }
            }
            this.f12016d.decrementAndGet();
            b();
        }

        void f(C0151a c0151a, Throwable th) {
            this.f12015c.b(c0151a);
            if (!this.f12017e.a(th)) {
                c6.a.s(th);
                return;
            }
            if (!this.f12014b) {
                this.f12020h.dispose();
                this.f12015c.dispose();
            }
            this.f12016d.decrementAndGet();
            b();
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void g(t5.v0.a.C0151a r3, java.lang.Object r4) {
            /*
                r2 = this;
                l5.a r0 = r2.f12015c
                r0.b(r3)
                int r3 = r2.get()
                if (r3 != 0) goto L4e
                r3 = 0
                r0 = 1
                boolean r1 = r2.compareAndSet(r3, r0)
                if (r1 == 0) goto L4e
                i5.r r1 = r2.f12013a
                r1.onNext(r4)
                java.util.concurrent.atomic.AtomicInteger r4 = r2.f12016d
                int r4 = r4.decrementAndGet()
                if (r4 != 0) goto L21
                r3 = r0
            L21:
                java.util.concurrent.atomic.AtomicReference r4 = r2.f12019g
                java.lang.Object r4 = r4.get()
                v5.c r4 = (v5.c) r4
                if (r3 == 0) goto L47
                if (r4 == 0) goto L33
                boolean r3 = r4.isEmpty()
                if (r3 == 0) goto L47
            L33:
                z5.c r3 = r2.f12017e
                java.lang.Throwable r3 = r3.b()
                if (r3 == 0) goto L41
                i5.r r4 = r2.f12013a
                r4.onError(r3)
                goto L46
            L41:
                i5.r r3 = r2.f12013a
                r3.onComplete()
            L46:
                return
            L47:
                int r3 = r2.decrementAndGet()
                if (r3 != 0) goto L63
                return
            L4e:
                v5.c r3 = r2.d()
                monitor-enter(r3)
                r3.offer(r4)     // Catch: java.lang.Throwable -> L67
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L67
                java.util.concurrent.atomic.AtomicInteger r3 = r2.f12016d
                r3.decrementAndGet()
                int r3 = r2.getAndIncrement()
                if (r3 == 0) goto L63
                return
            L63:
                r2.c()
                return
            L67:
                r4 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L67
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: t5.v0.a.g(t5.v0$a$a, java.lang.Object):void");
        }

        @Override // i5.r
        public void onComplete() {
            this.f12016d.decrementAndGet();
            b();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f12016d.decrementAndGet();
            if (!this.f12017e.a(th)) {
                c6.a.s(th);
                return;
            }
            if (!this.f12014b) {
                this.f12015c.dispose();
            }
            b();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            try {
                i5.j jVar = (i5.j) p5.b.e(this.f12018f.apply(obj), "The mapper returned a null MaybeSource");
                this.f12016d.getAndIncrement();
                C0151a c0151a = new C0151a();
                if (this.f12015c.c(c0151a)) {
                    jVar.a(c0151a);
                }
            } catch (Throwable th) {
                m5.b.b(th);
                this.f12020h.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12020h, bVar)) {
                this.f12020h = bVar;
                this.f12013a.onSubscribe(this);
            }
        }
    }

    public v0(i5.p pVar, n5.n nVar, boolean z7) {
        super(pVar);
        this.f12011b = nVar;
        this.f12012c = z7;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f12011b, this.f12012c));
    }
}
