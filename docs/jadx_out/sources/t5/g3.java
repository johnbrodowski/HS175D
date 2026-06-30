package t5;

/* JADX INFO: loaded from: classes.dex */
public final class g3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11338b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f11340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11341c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f11342d;

        a(i5.r rVar, long j7) {
            this.f11339a = rVar;
            this.f11342d = j7;
        }

        @Override // l5.b
        public void dispose() {
            this.f11341c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11340b) {
                return;
            }
            this.f11340b = true;
            this.f11341c.dispose();
            this.f11339a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11340b) {
                c6.a.s(th);
                return;
            }
            this.f11340b = true;
            this.f11341c.dispose();
            this.f11339a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11340b) {
                return;
            }
            long j7 = this.f11342d;
            long j8 = j7 - 1;
            this.f11342d = j8;
            if (j7 > 0) {
                boolean z7 = j8 == 0;
                this.f11339a.onNext(obj);
                if (z7) {
                    onComplete();
                }
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11341c, bVar)) {
                this.f11341c = bVar;
                if (this.f11342d != 0) {
                    this.f11339a.onSubscribe(this);
                    return;
                }
                this.f11340b = true;
                bVar.dispose();
                o5.e.b(this.f11339a);
            }
        }
    }

    public g3(i5.p pVar, long j7) {
        super(pVar);
        this.f11338b = j7;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11338b));
    }
}
