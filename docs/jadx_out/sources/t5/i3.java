package t5;

/* JADX INFO: loaded from: classes.dex */
public final class i3 extends t5.a {

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        l5.b f11383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f11384c;

        a(i5.r rVar) {
            this.f11382a = rVar;
        }

        void a() {
            Object obj = this.f11384c;
            if (obj != null) {
                this.f11384c = null;
                this.f11382a.onNext(obj);
            }
            this.f11382a.onComplete();
        }

        @Override // l5.b
        public void dispose() {
            this.f11384c = null;
            this.f11383b.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            a();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11384c = null;
            this.f11382a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11384c = obj;
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11383b, bVar)) {
                this.f11383b = bVar;
                this.f11382a.onSubscribe(this);
            }
        }
    }

    public i3(i5.p pVar) {
        super(pVar);
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar));
    }
}
