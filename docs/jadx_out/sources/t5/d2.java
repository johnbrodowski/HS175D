package t5;

/* JADX INFO: loaded from: classes.dex */
public final class d2 extends i5.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.c f11166b;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.i f11167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final n5.c f11168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f11169c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f11170d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        l5.b f11171e;

        a(i5.i iVar, n5.c cVar) {
            this.f11167a = iVar;
            this.f11168b = cVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11171e.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11169c) {
                return;
            }
            this.f11169c = true;
            Object obj = this.f11170d;
            this.f11170d = null;
            if (obj != null) {
                this.f11167a.a(obj);
            } else {
                this.f11167a.onComplete();
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11169c) {
                c6.a.s(th);
                return;
            }
            this.f11169c = true;
            this.f11170d = null;
            this.f11167a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11169c) {
                return;
            }
            Object obj2 = this.f11170d;
            if (obj2 == null) {
                this.f11170d = obj;
                return;
            }
            try {
                this.f11170d = p5.b.e(this.f11168b.apply(obj2, obj), "The reducer returned a null value");
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11171e.dispose();
                onError(th);
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11171e, bVar)) {
                this.f11171e = bVar;
                this.f11167a.onSubscribe(this);
            }
        }
    }

    public d2(i5.p pVar, n5.c cVar) {
        this.f11165a = pVar;
        this.f11166b = cVar;
    }

    @Override // i5.h
    protected void d(i5.i iVar) {
        this.f11165a.subscribe(new a(iVar, this.f11166b));
    }
}
