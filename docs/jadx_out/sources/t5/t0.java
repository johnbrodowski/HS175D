package t5;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class t0 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f11887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f11888c;

    public t0(i5.p pVar, n5.n nVar, boolean z7) {
        super(pVar);
        this.f11887b = nVar;
        this.f11888c = z7;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11887b, this.f11888c));
    }

    static final class a extends r5.b implements i5.r {
        private static final long serialVersionUID = 8443155186132538303L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11889a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n5.n f11891c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f11892d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        l5.b f11894f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final z5.c f11890b = new z5.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final l5.a f11893e = new l5.a();

        /* JADX INFO: renamed from: t5.t0$a$a, reason: collision with other inner class name */
        final class C0147a extends AtomicReference implements i5.c, l5.b {
            private static final long serialVersionUID = 8606673141535671828L;

            C0147a() {
            }

            @Override // l5.b
            public void dispose() {
                o5.d.a(this);
            }

            @Override // i5.c, i5.i
            public void onComplete() {
                a.this.b(this);
            }

            @Override // i5.c, i5.i
            public void onError(Throwable th) {
                a.this.c(this, th);
            }

            @Override // i5.c, i5.i
            public void onSubscribe(l5.b bVar) {
                o5.d.f(this, bVar);
            }
        }

        a(i5.r rVar, n5.n nVar, boolean z7) {
            this.f11889a = rVar;
            this.f11891c = nVar;
            this.f11892d = z7;
            lazySet(1);
        }

        @Override // q5.c
        public int a(int i7) {
            return i7 & 2;
        }

        void b(C0147a c0147a) {
            this.f11893e.b(c0147a);
            onComplete();
        }

        void c(C0147a c0147a, Throwable th) {
            this.f11893e.b(c0147a);
            onError(th);
        }

        @Override // l5.b
        public void dispose() {
            this.f11894f.dispose();
            this.f11893e.dispose();
        }

        @Override // q5.f
        public boolean isEmpty() {
            return true;
        }

        @Override // i5.r
        public void onComplete() {
            if (decrementAndGet() == 0) {
                Throwable thB = this.f11890b.b();
                if (thB != null) {
                    this.f11889a.onError(thB);
                } else {
                    this.f11889a.onComplete();
                }
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (!this.f11890b.a(th)) {
                c6.a.s(th);
                return;
            }
            if (this.f11892d) {
                if (decrementAndGet() == 0) {
                    this.f11889a.onError(this.f11890b.b());
                    return;
                }
                return;
            }
            dispose();
            if (getAndSet(0) > 0) {
                this.f11889a.onError(this.f11890b.b());
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            try {
                i5.d dVar = (i5.d) p5.b.e(this.f11891c.apply(obj), "The mapper returned a null CompletableSource");
                getAndIncrement();
                C0147a c0147a = new C0147a();
                if (this.f11893e.c(c0147a)) {
                    dVar.a(c0147a);
                }
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11894f.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11894f, bVar)) {
                this.f11894f = bVar;
                this.f11889a.onSubscribe(this);
            }
        }

        @Override // q5.f
        public Object poll() {
            return null;
        }

        @Override // q5.f
        public void clear() {
        }
    }
}
