package t5;

/* JADX INFO: loaded from: classes.dex */
public final class c1 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b7.a f11124a;

    static final class a implements i5.g, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        b7.c f11126b;

        a(i5.r rVar) {
            this.f11125a = rVar;
        }

        @Override // b7.b
        public void b(b7.c cVar) {
            if (y5.b.g(this.f11126b, cVar)) {
                this.f11126b = cVar;
                this.f11125a.onSubscribe(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        @Override // l5.b
        public void dispose() {
            this.f11126b.cancel();
            this.f11126b = y5.b.CANCELLED;
        }

        @Override // b7.b
        public void onComplete() {
            this.f11125a.onComplete();
        }

        @Override // b7.b
        public void onError(Throwable th) {
            this.f11125a.onError(th);
        }

        @Override // b7.b
        public void onNext(Object obj) {
            this.f11125a.onNext(obj);
        }
    }

    public c1(b7.a aVar) {
        this.f11124a = aVar;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f11124a.a(new a(rVar));
    }
}
