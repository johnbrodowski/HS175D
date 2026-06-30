package t5;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends i5.h implements q5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11598b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.i f11599a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f11600b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11601c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f11602d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f11603e;

        a(i5.i iVar, long j7) {
            this.f11599a = iVar;
            this.f11600b = j7;
        }

        @Override // l5.b
        public void dispose() {
            this.f11601c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11603e) {
                return;
            }
            this.f11603e = true;
            this.f11599a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11603e) {
                c6.a.s(th);
            } else {
                this.f11603e = true;
                this.f11599a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11603e) {
                return;
            }
            long j7 = this.f11602d;
            if (j7 != this.f11600b) {
                this.f11602d = j7 + 1;
                return;
            }
            this.f11603e = true;
            this.f11601c.dispose();
            this.f11599a.a(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11601c, bVar)) {
                this.f11601c = bVar;
                this.f11599a.onSubscribe(this);
            }
        }
    }

    public n0(i5.p pVar, long j7) {
        this.f11597a = pVar;
        this.f11598b = j7;
    }

    @Override // q5.a
    public i5.l b() {
        return c6.a.o(new m0(this.f11597a, this.f11598b, null, false));
    }

    @Override // i5.h
    public void d(i5.i iVar) {
        this.f11597a.subscribe(new a(iVar, this.f11598b));
    }
}
