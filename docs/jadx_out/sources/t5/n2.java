package t5;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class n2 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f11625b;

    static final class a extends AtomicInteger implements i5.r, l5.b {
        private static final long serialVersionUID = 802743776666017014L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11626a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final e6.c f11629d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final i5.p f11632g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f11633h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicInteger f11627b = new AtomicInteger();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final z5.c f11628c = new z5.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final C0146a f11630e = new C0146a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference f11631f = new AtomicReference();

        /* JADX INFO: renamed from: t5.n2$a$a, reason: collision with other inner class name */
        final class C0146a extends AtomicReference implements i5.r {
            private static final long serialVersionUID = 3254781284376480842L;

            C0146a() {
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
            this.f11626a = rVar;
            this.f11629d = cVar;
            this.f11632g = pVar;
        }

        void a() {
            o5.d.a(this.f11631f);
            z5.k.b(this.f11626a, this, this.f11628c);
        }

        void b(Throwable th) {
            o5.d.a(this.f11631f);
            z5.k.d(this.f11626a, th, this, this.f11628c);
        }

        void c() {
            e();
        }

        public boolean d() {
            return o5.d.b((l5.b) this.f11631f.get());
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this.f11631f);
            o5.d.a(this.f11630e);
        }

        void e() {
            if (this.f11627b.getAndIncrement() == 0) {
                while (!d()) {
                    if (!this.f11633h) {
                        this.f11633h = true;
                        this.f11632g.subscribe(this);
                    }
                    if (this.f11627b.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // i5.r
        public void onComplete() {
            o5.d.a(this.f11630e);
            z5.k.b(this.f11626a, this, this.f11628c);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11633h = false;
            this.f11629d.onNext(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            z5.k.f(this.f11626a, obj, this, this.f11628c);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.c(this.f11631f, bVar);
        }
    }

    public n2(i5.p pVar, n5.n nVar) {
        super(pVar);
        this.f11625b = nVar;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        e6.c cVarD = e6.a.f().d();
        try {
            i5.p pVar = (i5.p) p5.b.e(this.f11625b.apply(cVarD), "The handler returned a null ObservableSource");
            a aVar = new a(rVar, cVarD, this.f10983a);
            rVar.onSubscribe(aVar);
            pVar.subscribe(aVar.f11630e);
            aVar.e();
        } catch (Throwable th) {
            m5.b.b(th);
            o5.e.c(th, rVar);
        }
    }
}
