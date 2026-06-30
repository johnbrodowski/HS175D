package t5;

/* JADX INFO: loaded from: classes.dex */
public final class l3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.p f11537b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.p f11539b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11541d;

        a(i5.r rVar, n5.p pVar) {
            this.f11538a = rVar;
            this.f11539b = pVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11540c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11541d) {
                return;
            }
            this.f11541d = true;
            this.f11538a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11541d) {
                c6.a.s(th);
            } else {
                this.f11541d = true;
                this.f11538a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11541d) {
                return;
            }
            this.f11538a.onNext(obj);
            try {
                if (this.f11539b.test(obj)) {
                    this.f11541d = true;
                    this.f11540c.dispose();
                    this.f11538a.onComplete();
                }
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11540c.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11540c, bVar)) {
                this.f11540c = bVar;
                this.f11538a.onSubscribe(this);
            }
        }
    }

    public l3(i5.p pVar, n5.p pVar2) {
        super(pVar);
        this.f11537b = pVar2;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11537b));
    }
}
