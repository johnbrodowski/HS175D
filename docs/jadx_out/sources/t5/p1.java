package t5;

/* JADX INFO: loaded from: classes.dex */
public final class p1 extends i5.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11718a;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.i f11719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        l5.b f11720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f11721c;

        a(i5.i iVar) {
            this.f11719a = iVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11720b.dispose();
            this.f11720b = o5.d.DISPOSED;
        }

        @Override // i5.r
        public void onComplete() {
            this.f11720b = o5.d.DISPOSED;
            Object obj = this.f11721c;
            if (obj == null) {
                this.f11719a.onComplete();
            } else {
                this.f11721c = null;
                this.f11719a.a(obj);
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11720b = o5.d.DISPOSED;
            this.f11721c = null;
            this.f11719a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11721c = obj;
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11720b, bVar)) {
                this.f11720b = bVar;
                this.f11719a.onSubscribe(this);
            }
        }
    }

    public p1(i5.p pVar) {
        this.f11718a = pVar;
    }

    @Override // i5.h
    protected void d(i5.i iVar) {
        this.f11718a.subscribe(new a(iVar));
    }
}
