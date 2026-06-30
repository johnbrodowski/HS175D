package t5;

/* JADX INFO: loaded from: classes.dex */
public final class g extends i5.t implements q5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.p f11290b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.u f11291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.p f11292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11293c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11294d;

        a(i5.u uVar, n5.p pVar) {
            this.f11291a = uVar;
            this.f11292b = pVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11293c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11294d) {
                return;
            }
            this.f11294d = true;
            this.f11291a.a(Boolean.TRUE);
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11294d) {
                c6.a.s(th);
            } else {
                this.f11294d = true;
                this.f11291a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11294d) {
                return;
            }
            try {
                if (this.f11292b.test(obj)) {
                    return;
                }
                this.f11294d = true;
                this.f11293c.dispose();
                this.f11291a.a(Boolean.FALSE);
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11293c.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11293c, bVar)) {
                this.f11293c = bVar;
                this.f11291a.onSubscribe(this);
            }
        }
    }

    public g(i5.p pVar, n5.p pVar2) {
        this.f11289a = pVar;
        this.f11290b = pVar2;
    }

    @Override // q5.a
    public i5.l b() {
        return c6.a.o(new f(this.f11289a, this.f11290b));
    }

    @Override // i5.t
    protected void e(i5.u uVar) {
        this.f11289a.subscribe(new a(uVar, this.f11290b));
    }
}
