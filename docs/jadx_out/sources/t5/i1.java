package t5;

/* JADX INFO: loaded from: classes.dex */
public final class i1 extends t5.a {
    public i1(i5.p pVar) {
        super(pVar);
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar));
    }

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11377a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        l5.b f11378b;

        a(i5.r rVar) {
            this.f11377a = rVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11378b.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            this.f11377a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11377a.onError(th);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f11378b = bVar;
            this.f11377a.onSubscribe(this);
        }

        @Override // i5.r
        public void onNext(Object obj) {
        }
    }
}
