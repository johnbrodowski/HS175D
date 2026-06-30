package t5;

/* JADX INFO: loaded from: classes.dex */
public final class y2 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f12133b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f12135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f12136c;

        a(i5.r rVar, long j7) {
            this.f12134a = rVar;
            this.f12135b = j7;
        }

        @Override // l5.b
        public void dispose() {
            this.f12136c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            this.f12134a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f12134a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            long j7 = this.f12135b;
            if (j7 != 0) {
                this.f12135b = j7 - 1;
            } else {
                this.f12134a.onNext(obj);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f12136c = bVar;
            this.f12134a.onSubscribe(this);
        }
    }

    public y2(i5.p pVar, long j7) {
        super(pVar);
        this.f12133b = j7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f12133b));
    }
}
