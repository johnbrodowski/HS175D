package t5;

/* JADX INFO: loaded from: classes.dex */
public final class w extends t5.a {

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        l5.b f12034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f12035c;

        a(i5.r rVar) {
            this.f12033a = rVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f12034b.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            this.f12033a.onNext(Long.valueOf(this.f12035c));
            this.f12033a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f12033a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f12035c++;
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12034b, bVar)) {
                this.f12034b = bVar;
                this.f12033a.onSubscribe(this);
            }
        }
    }

    public w(i5.p pVar) {
        super(pVar);
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar));
    }
}
