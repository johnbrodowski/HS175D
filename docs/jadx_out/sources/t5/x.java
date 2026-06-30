package t5;

/* JADX INFO: loaded from: classes.dex */
public final class x extends i5.t implements q5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f12087a;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.u f12088a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        l5.b f12089b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f12090c;

        a(i5.u uVar) {
            this.f12088a = uVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f12089b.dispose();
            this.f12089b = o5.d.DISPOSED;
        }

        @Override // i5.r
        public void onComplete() {
            this.f12089b = o5.d.DISPOSED;
            this.f12088a.a(Long.valueOf(this.f12090c));
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f12089b = o5.d.DISPOSED;
            this.f12088a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f12090c++;
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f12089b, bVar)) {
                this.f12089b = bVar;
                this.f12088a.onSubscribe(this);
            }
        }
    }

    public x(i5.p pVar) {
        this.f12087a = pVar;
    }

    @Override // q5.a
    public i5.l b() {
        return c6.a.o(new w(this.f12087a));
    }

    @Override // i5.t
    public void e(i5.u uVar) {
        this.f12087a.subscribe(new a(uVar));
    }
}
