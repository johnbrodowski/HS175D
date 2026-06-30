package t5;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends t5.a {

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f11204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11205c;

        a(i5.r rVar) {
            this.f11203a = rVar;
        }

        @Override // i5.r
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(i5.k kVar) {
            if (this.f11204b) {
                if (kVar.g()) {
                    c6.a.s(kVar.d());
                }
            } else if (kVar.g()) {
                this.f11205c.dispose();
                onError(kVar.d());
            } else if (!kVar.f()) {
                this.f11203a.onNext(kVar.e());
            } else {
                this.f11205c.dispose();
                onComplete();
            }
        }

        @Override // l5.b
        public void dispose() {
            this.f11205c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11204b) {
                return;
            }
            this.f11204b = true;
            this.f11203a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11204b) {
                c6.a.s(th);
            } else {
                this.f11204b = true;
                this.f11203a.onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11205c, bVar)) {
                this.f11205c = bVar;
                this.f11203a.onSubscribe(this);
            }
        }
    }

    public e0(i5.p pVar) {
        super(pVar);
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar));
    }
}
