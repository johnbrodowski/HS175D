package t5;

/* JADX INFO: loaded from: classes.dex */
public final class u1 extends t5.a {

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        l5.b f11969b;

        a(i5.r rVar) {
            this.f11968a = rVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11969b.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            this.f11968a.onNext(i5.k.a());
            this.f11968a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11968a.onNext(i5.k.b(th));
            this.f11968a.onComplete();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11968a.onNext(i5.k.c(obj));
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11969b, bVar)) {
                this.f11969b = bVar;
                this.f11968a.onSubscribe(this);
            }
        }
    }

    public u1(i5.p pVar) {
        super(pVar);
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar));
    }
}
