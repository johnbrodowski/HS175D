package t5;

/* JADX INFO: loaded from: classes.dex */
public final class y1 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f12129b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.n f12131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f12132c;

        a(i5.r rVar, n5.n nVar) {
            this.f12130a = rVar;
            this.f12131b = nVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f12132c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            this.f12130a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            try {
                Object objApply = this.f12131b.apply(th);
                if (objApply != null) {
                    this.f12130a.onNext(objApply);
                    this.f12130a.onComplete();
                } else {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th);
                    this.f12130a.onError(nullPointerException);
                }
            } catch (Throwable th2) {
                m5.b.b(th2);
                this.f12130a.onError(new m5.a(th, th2));
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f12130a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12132c, bVar)) {
                this.f12132c = bVar;
                this.f12130a.onSubscribe(this);
            }
        }
    }

    public y1(i5.p pVar, n5.n nVar) {
        super(pVar);
        this.f12129b = nVar;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f12129b));
    }
}
