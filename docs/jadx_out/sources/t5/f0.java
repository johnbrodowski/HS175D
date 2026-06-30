package t5;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends t5.a {

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i5.r f11241a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        l5.b f11242b;

        a(i5.r rVar) {
            this.f11241a = rVar;
        }

        @Override // l5.b
        public void dispose() {
            l5.b bVar = this.f11242b;
            this.f11242b = z5.g.INSTANCE;
            this.f11241a = z5.g.c();
            bVar.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            i5.r rVar = this.f11241a;
            this.f11242b = z5.g.INSTANCE;
            this.f11241a = z5.g.c();
            rVar.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            i5.r rVar = this.f11241a;
            this.f11242b = z5.g.INSTANCE;
            this.f11241a = z5.g.c();
            rVar.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11241a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11242b, bVar)) {
                this.f11242b = bVar;
                this.f11241a.onSubscribe(this);
            }
        }
    }

    public f0(i5.p pVar) {
        super(pVar);
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar));
    }
}
