package t5;

/* JADX INFO: loaded from: classes.dex */
public final class m3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.p f11583b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.p f11585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l5.b f11586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11587d;

        a(i5.r rVar, n5.p pVar) {
            this.f11584a = rVar;
            this.f11585b = pVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11586c.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11587d) {
                return;
            }
            this.f11587d = true;
            this.f11584a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11587d) {
                c6.a.s(th);
            } else {
                this.f11587d = true;
                this.f11584a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11587d) {
                return;
            }
            try {
                if (this.f11585b.test(obj)) {
                    this.f11584a.onNext(obj);
                    return;
                }
                this.f11587d = true;
                this.f11586c.dispose();
                this.f11584a.onComplete();
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11586c.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11586c, bVar)) {
                this.f11586c = bVar;
                this.f11584a.onSubscribe(this);
            }
        }
    }

    public m3(i5.p pVar, n5.p pVar2) {
        super(pVar);
        this.f11583b = pVar2;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11583b));
    }
}
