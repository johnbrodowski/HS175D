package t5;

/* JADX INFO: loaded from: classes.dex */
public final class f extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.p f11236b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11237a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.p f11238b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11239c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11240d;

        a(i5.r rVar, n5.p pVar) {
            this.f11237a = rVar;
            this.f11238b = pVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11239c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11240d) {
                return;
            }
            this.f11240d = true;
            this.f11237a.onNext(Boolean.TRUE);
            this.f11237a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11240d) {
                c6.a.s(th);
            } else {
                this.f11240d = true;
                this.f11237a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11240d) {
                return;
            }
            try {
                if (this.f11238b.test(obj)) {
                    return;
                }
                this.f11240d = true;
                this.f11239c.dispose();
                this.f11237a.onNext(Boolean.FALSE);
                this.f11237a.onComplete();
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11239c.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11239c, bVar)) {
                this.f11239c = bVar;
                this.f11237a.onSubscribe(this);
            }
        }
    }

    public f(i5.p pVar, n5.p pVar2) {
        super(pVar);
        this.f11236b = pVar2;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11236b));
    }
}
