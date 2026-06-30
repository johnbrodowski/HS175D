package t5;

/* JADX INFO: loaded from: classes.dex */
public final class j extends i5.t implements q5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.p f11386b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.u f11387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.p f11388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11389c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11390d;

        a(i5.u uVar, n5.p pVar) {
            this.f11387a = uVar;
            this.f11388b = pVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11389c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11390d) {
                return;
            }
            this.f11390d = true;
            this.f11387a.a(Boolean.FALSE);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11390d) {
                c6.a.s(th);
            } else {
                this.f11390d = true;
                this.f11387a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11390d) {
                return;
            }
            try {
                if (this.f11388b.test(obj)) {
                    this.f11390d = true;
                    this.f11389c.dispose();
                    this.f11387a.a(Boolean.TRUE);
                }
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11389c.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11389c, bVar)) {
                this.f11389c = bVar;
                this.f11387a.onSubscribe(this);
            }
        }
    }

    public j(i5.p pVar, n5.p pVar2) {
        this.f11385a = pVar;
        this.f11386b = pVar2;
    }

    @Override // q5.a
    public i5.l b() {
        return c6.a.o(new i(this.f11385a, this.f11386b));
    }

    @Override // i5.t
    protected void e(i5.u uVar) {
        this.f11385a.subscribe(new a(uVar, this.f11386b));
    }
}
