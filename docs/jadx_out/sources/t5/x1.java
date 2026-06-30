package t5;

/* JADX INFO: loaded from: classes.dex */
public final class x1 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f12095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f12096c;

    static final class a implements i5.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.n f12098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f12099c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final o5.k f12100d = new o5.k();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f12101e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f12102f;

        a(i5.r rVar, n5.n nVar, boolean z7) {
            this.f12097a = rVar;
            this.f12098b = nVar;
            this.f12099c = z7;
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f12102f) {
                return;
            }
            this.f12102f = true;
            this.f12101e = true;
            this.f12097a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f12101e) {
                if (this.f12102f) {
                    c6.a.s(th);
                    return;
                } else {
                    this.f12097a.onError(th);
                    return;
                }
            }
            this.f12101e = true;
            if (this.f12099c && !(th instanceof Exception)) {
                this.f12097a.onError(th);
                return;
            }
            try {
                i5.p pVar = (i5.p) this.f12098b.apply(th);
                if (pVar != null) {
                    pVar.subscribe(this);
                    return;
                }
                NullPointerException nullPointerException = new NullPointerException("Observable is null");
                nullPointerException.initCause(th);
                this.f12097a.onError(nullPointerException);
            } catch (Throwable th2) {
                m5.b.b(th2);
                this.f12097a.onError(new m5.a(th, th2));
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f12102f) {
                return;
            }
            this.f12097a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f12100d.b(bVar);
        }
    }

    public x1(i5.p pVar, n5.n nVar, boolean z7) {
        super(pVar);
        this.f12095b = nVar;
        this.f12096c = z7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        a aVar = new a(rVar, this.f12095b, this.f12096c);
        rVar.onSubscribe(aVar.f12100d);
        this.f10983a.subscribe(aVar);
    }
}
