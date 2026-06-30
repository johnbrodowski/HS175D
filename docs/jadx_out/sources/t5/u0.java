package t5;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class u0 extends i5.b implements q5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f11959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f11960c;

    static final class a extends AtomicInteger implements l5.b, i5.r {
        private static final long serialVersionUID = 8443155186132538303L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.c f11961a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n5.n f11963c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f11964d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        l5.b f11966f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final z5.c f11962b = new z5.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final l5.a f11965e = new l5.a();

        /* JADX INFO: renamed from: t5.u0$a$a, reason: collision with other inner class name */
        final class C0149a extends AtomicReference implements i5.c, l5.b {
            private static final long serialVersionUID = 8606673141535671828L;

            C0149a() {
            }

            @Override // l5.b
            public void dispose() {
                o5.d.a(this);
            }

            @Override // i5.c, i5.i
            public void onComplete() {
                a.this.a(this);
            }

            @Override // i5.c, i5.i
            public void onError(Throwable th) {
                a.this.b(this, th);
            }

            @Override // i5.c, i5.i
            public void onSubscribe(l5.b bVar) {
                o5.d.f(this, bVar);
            }
        }

        a(i5.c cVar, n5.n nVar, boolean z7) {
            this.f11961a = cVar;
            this.f11963c = nVar;
            this.f11964d = z7;
            lazySet(1);
        }

        void a(C0149a c0149a) {
            this.f11965e.b(c0149a);
            onComplete();
        }

        void b(C0149a c0149a, Throwable th) {
            this.f11965e.b(c0149a);
            onError(th);
        }

        @Override // l5.b
        public void dispose() {
            this.f11966f.dispose();
            this.f11965e.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (decrementAndGet() == 0) {
                Throwable thB = this.f11962b.b();
                if (thB != null) {
                    this.f11961a.onError(thB);
                } else {
                    this.f11961a.onComplete();
                }
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (!this.f11962b.a(th)) {
                c6.a.s(th);
                return;
            }
            if (this.f11964d) {
                if (decrementAndGet() == 0) {
                    this.f11961a.onError(this.f11962b.b());
                    return;
                }
                return;
            }
            dispose();
            if (getAndSet(0) > 0) {
                this.f11961a.onError(this.f11962b.b());
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            try {
                i5.d dVar = (i5.d) p5.b.e(this.f11963c.apply(obj), "The mapper returned a null CompletableSource");
                getAndIncrement();
                C0149a c0149a = new C0149a();
                if (this.f11965e.c(c0149a)) {
                    dVar.a(c0149a);
                }
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11966f.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11966f, bVar)) {
                this.f11966f = bVar;
                this.f11961a.onSubscribe(this);
            }
        }
    }

    public u0(i5.p pVar, n5.n nVar, boolean z7) {
        this.f11958a = pVar;
        this.f11959b = nVar;
        this.f11960c = z7;
    }

    @Override // q5.a
    public i5.l b() {
        return c6.a.o(new t0(this.f11958a, this.f11959b, this.f11960c));
    }

    @Override // i5.b
    protected void c(i5.c cVar) {
        this.f11958a.subscribe(new a(cVar, this.f11959b, this.f11960c));
    }
}
