package t5;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f12036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f12037c;

    static final class a extends AtomicInteger implements i5.r, l5.b {
        private static final long serialVersionUID = 8600231336733376951L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f12039b;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final n5.n f12043f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        l5.b f12045h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f12046i;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final l5.a f12040c = new l5.a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final z5.c f12042e = new z5.c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicInteger f12041d = new AtomicInteger(1);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicReference f12044g = new AtomicReference();

        /* JADX INFO: renamed from: t5.w0$a$a, reason: collision with other inner class name */
        final class C0152a extends AtomicReference implements i5.u, l5.b {
            private static final long serialVersionUID = -502562646270949838L;

            C0152a() {
            }

            @Override // i5.u
            public void a(Object obj) {
                a.this.f(this, obj);
            }

            @Override // l5.b
            public void dispose() {
                o5.d.a(this);
            }

            @Override // i5.u, i5.c, i5.i
            public void onError(Throwable th) {
                a.this.e(this, th);
            }

            @Override // i5.u, i5.c, i5.i
            public void onSubscribe(l5.b bVar) {
                o5.d.f(this, bVar);
            }
        }

        a(i5.r rVar, n5.n nVar, boolean z7) {
            this.f12038a = rVar;
            this.f12043f = nVar;
            this.f12039b = z7;
        }

        void a() {
            v5.c cVar = (v5.c) this.f12044g.get();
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
            i5.r rVar = this.f12038a;
            AtomicInteger atomicInteger = this.f12041d;
            AtomicReference atomicReference = this.f12044g;
            int iAddAndGet = 1;
            while (!this.f12046i) {
                if (!this.f12039b && ((Throwable) this.f12042e.get()) != null) {
                    Throwable thB = this.f12042e.b();
                    a();
                    rVar.onError(thB);
                    return;
                }
                boolean z7 = atomicInteger.get() == 0;
                v5.c cVar = (v5.c) atomicReference.get();
                Object objPoll = cVar != null ? cVar.poll() : null;
                boolean z8 = objPoll == null;
                if (z7 && z8) {
                    Throwable thB2 = this.f12042e.b();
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
                v5.c cVar2 = (v5.c) this.f12044g.get();
                if (cVar2 != null) {
                    return cVar2;
                }
                cVar = new v5.c(i5.l.bufferSize());
            } while (!o5.c.a(this.f12044g, null, cVar));
            return cVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f12046i = true;
            this.f12045h.dispose();
            this.f12040c.dispose();
        }

        void e(C0152a c0152a, Throwable th) {
            this.f12040c.b(c0152a);
            if (!this.f12042e.a(th)) {
                c6.a.s(th);
                return;
            }
            if (!this.f12039b) {
                this.f12045h.dispose();
                this.f12040c.dispose();
            }
            this.f12041d.decrementAndGet();
            b();
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void f(t5.w0.a.C0152a r3, java.lang.Object r4) {
            /*
                r2 = this;
                l5.a r0 = r2.f12040c
                r0.b(r3)
                int r3 = r2.get()
                if (r3 != 0) goto L4e
                r3 = 0
                r0 = 1
                boolean r1 = r2.compareAndSet(r3, r0)
                if (r1 == 0) goto L4e
                i5.r r1 = r2.f12038a
                r1.onNext(r4)
                java.util.concurrent.atomic.AtomicInteger r4 = r2.f12041d
                int r4 = r4.decrementAndGet()
                if (r4 != 0) goto L21
                r3 = r0
            L21:
                java.util.concurrent.atomic.AtomicReference r4 = r2.f12044g
                java.lang.Object r4 = r4.get()
                v5.c r4 = (v5.c) r4
                if (r3 == 0) goto L47
                if (r4 == 0) goto L33
                boolean r3 = r4.isEmpty()
                if (r3 == 0) goto L47
            L33:
                z5.c r3 = r2.f12042e
                java.lang.Throwable r3 = r3.b()
                if (r3 == 0) goto L41
                i5.r r4 = r2.f12038a
                r4.onError(r3)
                goto L46
            L41:
                i5.r r3 = r2.f12038a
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
                java.util.concurrent.atomic.AtomicInteger r3 = r2.f12041d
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
            throw new UnsupportedOperationException("Method not decompiled: t5.w0.a.f(t5.w0$a$a, java.lang.Object):void");
        }

        @Override // i5.r
        public void onComplete() {
            this.f12041d.decrementAndGet();
            b();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f12041d.decrementAndGet();
            if (!this.f12042e.a(th)) {
                c6.a.s(th);
                return;
            }
            if (!this.f12039b) {
                this.f12040c.dispose();
            }
            b();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            try {
                i5.v vVar = (i5.v) p5.b.e(this.f12043f.apply(obj), "The mapper returned a null SingleSource");
                this.f12041d.getAndIncrement();
                C0152a c0152a = new C0152a();
                if (this.f12040c.c(c0152a)) {
                    vVar.a(c0152a);
                }
            } catch (Throwable th) {
                m5.b.b(th);
                this.f12045h.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12045h, bVar)) {
                this.f12045h = bVar;
                this.f12038a.onSubscribe(this);
            }
        }
    }

    public w0(i5.p pVar, n5.n nVar, boolean z7) {
        super(pVar);
        this.f12036b = nVar;
        this.f12037c = z7;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f12036b, this.f12037c));
    }
}
