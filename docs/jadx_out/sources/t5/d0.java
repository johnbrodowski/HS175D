package t5;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.p f11158b;

    final class a implements i5.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final o5.k f11159a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i5.r f11160b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f11161c;

        /* JADX INFO: renamed from: t5.d0$a$a, reason: collision with other inner class name */
        final class C0144a implements i5.r {
            C0144a() {
            }

            @Override // i5.r
            public void onComplete() {
                a.this.f11160b.onComplete();
            }

            @Override // i5.r
            public void onError(Throwable th) {
                a.this.f11160b.onError(th);
            }

            @Override // i5.r
            public void onNext(Object obj) {
                a.this.f11160b.onNext(obj);
            }

            @Override // i5.r
            public void onSubscribe(l5.b bVar) {
                a.this.f11159a.c(bVar);
            }
        }

        a(o5.k kVar, i5.r rVar) {
            this.f11159a = kVar;
            this.f11160b = rVar;
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11161c) {
                return;
            }
            this.f11161c = true;
            d0.this.f11157a.subscribe(new C0144a());
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11161c) {
                c6.a.s(th);
            } else {
                this.f11161c = true;
                this.f11160b.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            onComplete();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f11159a.c(bVar);
        }
    }

    public d0(i5.p pVar, i5.p pVar2) {
        this.f11157a = pVar;
        this.f11158b = pVar2;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        o5.k kVar = new o5.k();
        rVar.onSubscribe(kVar);
        this.f11158b.subscribe(new a(kVar, rVar));
    }
}
