package t5;

/* JADX INFO: loaded from: classes.dex */
public final class b3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.p f11086b;

    final class a implements i5.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o5.a f11087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f11088b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b6.e f11089c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        l5.b f11090d;

        a(o5.a aVar, b bVar, b6.e eVar) {
            this.f11087a = aVar;
            this.f11088b = bVar;
            this.f11089c = eVar;
        }

        @Override // i5.r
        public void onComplete() {
            this.f11088b.f11095d = true;
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11087a.dispose();
            this.f11089c.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11090d.dispose();
            this.f11088b.f11095d = true;
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11090d, bVar)) {
                this.f11090d = bVar;
                this.f11087a.a(1, bVar);
            }
        }
    }

    static final class b implements i5.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11092a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final o5.a f11093b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11094c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f11095d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f11096e;

        b(i5.r rVar, o5.a aVar) {
            this.f11092a = rVar;
            this.f11093b = aVar;
        }

        @Override // i5.r
        public void onComplete() {
            this.f11093b.dispose();
            this.f11092a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11093b.dispose();
            this.f11092a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11096e) {
                this.f11092a.onNext(obj);
            } else if (this.f11095d) {
                this.f11096e = true;
                this.f11092a.onNext(obj);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11094c, bVar)) {
                this.f11094c = bVar;
                this.f11093b.a(0, bVar);
            }
        }
    }

    public b3(i5.p pVar, i5.p pVar2) {
        super(pVar);
        this.f11086b = pVar2;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        b6.e eVar = new b6.e(rVar);
        o5.a aVar = new o5.a(2);
        eVar.onSubscribe(aVar);
        b bVar = new b(eVar, aVar);
        this.f11086b.subscribe(new a(aVar, bVar, eVar));
        this.f10983a.subscribe(bVar);
    }
}
