package t5;

/* JADX INFO: loaded from: classes.dex */
public final class k0 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.f f11426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.f f11427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final n5.a f11428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final n5.a f11429e;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.f f11431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n5.f f11432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final n5.a f11433d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final n5.a f11434e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        l5.b f11435f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f11436g;

        a(i5.r rVar, n5.f fVar, n5.f fVar2, n5.a aVar, n5.a aVar2) {
            this.f11430a = rVar;
            this.f11431b = fVar;
            this.f11432c = fVar2;
            this.f11433d = aVar;
            this.f11434e = aVar2;
        }

        @Override // l5.b
        public void dispose() {
            this.f11435f.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11436g) {
                return;
            }
            try {
                this.f11433d.run();
                this.f11436g = true;
                this.f11430a.onComplete();
                try {
                    this.f11434e.run();
                } catch (Throwable th) {
                    m5.b.b(th);
                    c6.a.s(th);
                }
            } catch (Throwable th2) {
                m5.b.b(th2);
                onError(th2);
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11436g) {
                c6.a.s(th);
                return;
            }
            this.f11436g = true;
            try {
                this.f11432c.accept(th);
            } catch (Throwable th2) {
                m5.b.b(th2);
                th = new m5.a(th, th2);
            }
            this.f11430a.onError(th);
            try {
                this.f11434e.run();
            } catch (Throwable th3) {
                m5.b.b(th3);
                c6.a.s(th3);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11436g) {
                return;
            }
            try {
                this.f11431b.accept(obj);
                this.f11430a.onNext(obj);
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11435f.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11435f, bVar)) {
                this.f11435f = bVar;
                this.f11430a.onSubscribe(this);
            }
        }
    }

    public k0(i5.p pVar, n5.f fVar, n5.f fVar2, n5.a aVar, n5.a aVar2) {
        super(pVar);
        this.f11426b = fVar;
        this.f11427c = fVar2;
        this.f11428d = aVar;
        this.f11429e = aVar2;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11426b, this.f11427c, this.f11428d, this.f11429e));
    }
}
