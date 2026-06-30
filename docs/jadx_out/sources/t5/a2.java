package t5;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a2 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f11002b;

    static final class a implements i5.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final e6.a f11003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference f11004b;

        a(e6.a aVar, AtomicReference atomicReference) {
            this.f11003a = aVar;
            this.f11004b = atomicReference;
        }

        @Override // i5.r
        public void onComplete() {
            this.f11003a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11003a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11003a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            o5.d.f(this.f11004b, bVar);
        }
    }

    static final class b extends AtomicReference implements i5.r, l5.b {
        private static final long serialVersionUID = 854110278590336484L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11005a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        l5.b f11006b;

        b(i5.r rVar) {
            this.f11005a = rVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11006b.dispose();
            o5.d.a(this);
        }

        @Override // i5.r
        public void onComplete() {
            o5.d.a(this);
            this.f11005a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            o5.d.a(this);
            this.f11005a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11005a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11006b, bVar)) {
                this.f11006b = bVar;
                this.f11005a.onSubscribe(this);
            }
        }
    }

    public a2(i5.p pVar, n5.n nVar) {
        super(pVar);
        this.f11002b = nVar;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        e6.a aVarF = e6.a.f();
        try {
            i5.p pVar = (i5.p) p5.b.e(this.f11002b.apply(aVarF), "The selector returned a null ObservableSource");
            b bVar = new b(rVar);
            pVar.subscribe(bVar);
            this.f10983a.subscribe(new a(aVarF, bVar));
        } catch (Throwable th) {
            m5.b.b(th);
            o5.e.c(th, rVar);
        }
    }
}
