package t5;

/* JADX INFO: loaded from: classes.dex */
public final class c3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.p f11133b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.p f11135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11136c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11137d;

        a(i5.r rVar, n5.p pVar) {
            this.f11134a = rVar;
            this.f11135b = pVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11136c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            this.f11134a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11134a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11137d) {
                this.f11134a.onNext(obj);
                return;
            }
            try {
                if (this.f11135b.test(obj)) {
                    return;
                }
                this.f11137d = true;
                this.f11134a.onNext(obj);
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11136c.dispose();
                this.f11134a.onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11136c, bVar)) {
                this.f11136c = bVar;
                this.f11134a.onSubscribe(this);
            }
        }
    }

    public c3(i5.p pVar, n5.p pVar2) {
        super(pVar);
        this.f11133b = pVar2;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11133b));
    }
}
