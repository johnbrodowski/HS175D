package t5;

/* JADX INFO: loaded from: classes.dex */
public final class j1 extends i5.b implements q5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11397a;

    public j1(i5.p pVar) {
        this.f11397a = pVar;
    }

    @Override // q5.a
    public i5.l b() {
        return c6.a.o(new i1(this.f11397a));
    }

    @Override // i5.b
    public void c(i5.c cVar) {
        this.f11397a.subscribe(new a(cVar));
    }

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.c f11398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        l5.b f11399b;

        a(i5.c cVar) {
            this.f11398a = cVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11399b.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            this.f11398a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11398a.onError(th);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f11399b = bVar;
            this.f11398a.onSubscribe(this);
        }

        @Override // i5.r
        public void onNext(Object obj) {
        }
    }
}
