package t5;

/* JADX INFO: loaded from: classes.dex */
public final class h1 extends t5.a {

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        l5.b f11359b;

        a(i5.r rVar) {
            this.f11358a = rVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11359b.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            this.f11358a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11358a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11358a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11359b, bVar)) {
                this.f11359b = bVar;
                this.f11358a.onSubscribe(this);
            }
        }
    }

    public h1(i5.p pVar) {
        super(pVar);
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar));
    }
}
