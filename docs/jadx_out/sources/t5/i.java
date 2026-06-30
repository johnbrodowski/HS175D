package t5;

/* JADX INFO: loaded from: classes.dex */
public final class i extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.p f11370b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.p f11372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11373c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11374d;

        a(i5.r rVar, n5.p pVar) {
            this.f11371a = rVar;
            this.f11372b = pVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11373c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11374d) {
                return;
            }
            this.f11374d = true;
            this.f11371a.onNext(Boolean.FALSE);
            this.f11371a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11374d) {
                c6.a.s(th);
            } else {
                this.f11374d = true;
                this.f11371a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11374d) {
                return;
            }
            try {
                if (this.f11372b.test(obj)) {
                    this.f11374d = true;
                    this.f11373c.dispose();
                    this.f11371a.onNext(Boolean.TRUE);
                    this.f11371a.onComplete();
                }
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11373c.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11373c, bVar)) {
                this.f11373c = bVar;
                this.f11371a.onSubscribe(this);
            }
        }
    }

    public i(i5.p pVar, n5.p pVar2) {
        super(pVar);
        this.f11370b = pVar2;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11370b));
    }
}
