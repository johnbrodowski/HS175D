package t5;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class j2 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f11400b;

    static final class a extends AtomicInteger implements i5.r, l5.b {
        private static final long serialVersionUID = 802743776666017014L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11401a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final e6.c f11404d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final i5.p f11407g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f11408h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicInteger f11402b = new AtomicInteger();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final z5.c f11403c = new z5.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final C0145a f11405e = new C0145a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference f11406f = new AtomicReference();

        /* JADX INFO: renamed from: t5.j2$a$a, reason: collision with other inner class name */
        final class C0145a extends AtomicReference implements i5.r {
            private static final long serialVersionUID = 3254781284376480842L;

            C0145a() {
            }

            @Override // i5.r
            public void onComplete() {
                a.this.a();
            }

            @Override // i5.r
            public void onError(Throwable th) {
                a.this.b(th);
            }

            @Override // i5.r
            public void onNext(Object obj) {
                a.this.c();
            }

            @Override // i5.r
            public void onSubscribe(l5.b bVar) {
                o5.d.f(this, bVar);
            }
        }

        a(i5.r rVar, e6.c cVar, i5.p pVar) {
            this.f11401a = rVar;
            this.f11404d = cVar;
            this.f11407g = pVar;
        }

        void a() {
            o5.d.a(this.f11406f);
            z5.k.b(this.f11401a, this, this.f11403c);
        }

        void b(Throwable th) {
            o5.d.a(this.f11406f);
            z5.k.d(this.f11401a, th, this, this.f11403c);
        }

        void c() {
            e();
        }

        public boolean d() {
            return o5.d.b((l5.b) this.f11406f.get());
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this.f11406f);
            o5.d.a(this.f11405e);
        }

        void e() {
            if (this.f11402b.getAndIncrement() == 0) {
                while (!d()) {
                    if (!this.f11408h) {
                        this.f11408h = true;
                        this.f11407g.subscribe(this);
                    }
                    if (this.f11402b.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // i5.r
        public void onComplete() {
            this.f11408h = false;
            this.f11404d.onNext(0);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            o5.d.a(this.f11405e);
            z5.k.d(this.f11401a, th, this, this.f11403c);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            z5.k.f(this.f11401a, obj, this, this.f11403c);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.c(this.f11406f, bVar);
        }
    }

    public j2(i5.p pVar, n5.n nVar) {
        super(pVar);
        this.f11400b = nVar;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        e6.c cVarD = e6.a.f().d();
        try {
            i5.p pVar = (i5.p) p5.b.e(this.f11400b.apply(cVarD), "The handler returned a null ObservableSource");
            a aVar = new a(rVar, cVarD, this.f10983a);
            rVar.onSubscribe(aVar);
            pVar.subscribe(aVar.f11405e);
            aVar.e();
        } catch (Throwable th) {
            m5.b.b(th);
            o5.e.c(th, rVar);
        }
    }
}
