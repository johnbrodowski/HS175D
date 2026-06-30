package t5;

/* JADX INFO: loaded from: classes.dex */
public final class e2 extends i5.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f11217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.c f11218c;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.u f11219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.c f11220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f11221c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        l5.b f11222d;

        a(i5.u uVar, n5.c cVar, Object obj) {
            this.f11219a = uVar;
            this.f11221c = obj;
            this.f11220b = cVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11222d.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            Object obj = this.f11221c;
            this.f11221c = null;
            if (obj != null) {
                this.f11219a.a(obj);
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            Object obj = this.f11221c;
            this.f11221c = null;
            if (obj != null) {
                this.f11219a.onError(th);
            } else {
                c6.a.s(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            Object obj2 = this.f11221c;
            if (obj2 != null) {
                try {
                    this.f11221c = p5.b.e(this.f11220b.apply(obj2, obj), "The reducer returned a null value");
                } catch (Throwable th) {
                    m5.b.b(th);
                    this.f11222d.dispose();
                    onError(th);
                }
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11222d, bVar)) {
                this.f11222d = bVar;
                this.f11219a.onSubscribe(this);
            }
        }
    }

    public e2(i5.p pVar, Object obj, n5.c cVar) {
        this.f11216a = pVar;
        this.f11217b = obj;
        this.f11218c = cVar;
    }

    @Override // i5.t
    protected void e(i5.u uVar) {
        this.f11216a.subscribe(new a(uVar, this.f11218c, this.f11217b));
    }
}
