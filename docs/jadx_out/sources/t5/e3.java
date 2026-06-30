package t5;

/* JADX INFO: loaded from: classes.dex */
public final class e3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.p f11223b;

    static final class a implements i5.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11224a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i5.p f11225b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11227d = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final o5.k f11226c = new o5.k();

        a(i5.r rVar, i5.p pVar) {
            this.f11224a = rVar;
            this.f11225b = pVar;
        }

        @Override // i5.r
        public void onComplete() {
            if (!this.f11227d) {
                this.f11224a.onComplete();
            } else {
                this.f11227d = false;
                this.f11225b.subscribe(this);
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11224a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11227d) {
                this.f11227d = false;
            }
            this.f11224a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f11226c.c(bVar);
        }
    }

    public e3(i5.p pVar, i5.p pVar2) {
        super(pVar);
        this.f11223b = pVar2;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        a aVar = new a(rVar, this.f11223b);
        rVar.onSubscribe(aVar.f11226c);
        this.f10983a.subscribe(aVar);
    }
}
