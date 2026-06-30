package t5;

/* JADX INFO: loaded from: classes.dex */
public final class r2 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.c f11810b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.c f11812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f11814d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f11815e;

        a(i5.r rVar, n5.c cVar) {
            this.f11811a = rVar;
            this.f11812b = cVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11813c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11815e) {
                return;
            }
            this.f11815e = true;
            this.f11811a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11815e) {
                c6.a.s(th);
            } else {
                this.f11815e = true;
                this.f11811a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11815e) {
                return;
            }
            i5.r rVar = this.f11811a;
            Object obj2 = this.f11814d;
            if (obj2 == null) {
                this.f11814d = obj;
                rVar.onNext(obj);
                return;
            }
            try {
                Object objE = p5.b.e(this.f11812b.apply(obj2, obj), "The value returned by the accumulator is null");
                this.f11814d = objE;
                rVar.onNext(objE);
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11813c.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11813c, bVar)) {
                this.f11813c = bVar;
                this.f11811a.onSubscribe(this);
            }
        }
    }

    public r2(i5.p pVar, n5.c cVar) {
        super(pVar);
        this.f11810b = cVar;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11810b));
    }
}
