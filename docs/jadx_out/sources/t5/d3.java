package t5;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class d3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.s f11172b;

    static final class a extends AtomicReference implements i5.r, l5.b {
        private static final long serialVersionUID = 8094547886072529208L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference f11174b = new AtomicReference();

        a(i5.r rVar) {
            this.f11173a = rVar;
        }

        void a(l5.b bVar) {
            o5.d.f(this, bVar);
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this.f11174b);
            o5.d.a(this);
        }

        @Override // i5.r
        public void onComplete() {
            this.f11173a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11173a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11173a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.f(this.f11174b, bVar);
        }
    }

    final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f11175a;

        b(a aVar) {
            this.f11175a = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            d3.this.f10983a.subscribe(this.f11175a);
        }
    }

    public d3(i5.p pVar, i5.s sVar) {
        super(pVar);
        this.f11172b = sVar;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        a aVar = new a(rVar);
        rVar.onSubscribe(aVar);
        aVar.a(this.f11172b.c(new b(aVar)));
    }
}
