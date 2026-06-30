package t5;

/* JADX INFO: loaded from: classes.dex */
public final class s1 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f11855b;

    static final class a extends r5.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final n5.n f11856f;

        a(i5.r rVar, n5.n nVar) {
            super(rVar);
            this.f11856f = nVar;
        }

        @Override // q5.c
        public int a(int i7) {
            return e(i7);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f10381d) {
                return;
            }
            if (this.f10382e != 0) {
                this.f10378a.onNext(null);
                return;
            }
            try {
                this.f10378a.onNext(p5.b.e(this.f11856f.apply(obj), "The mapper function returned a null value."));
            } catch (Throwable th) {
                d(th);
            }
        }

        @Override // q5.f
        public Object poll() {
            Object objPoll = this.f10380c.poll();
            if (objPoll != null) {
                return p5.b.e(this.f11856f.apply(objPoll), "The mapper function returned a null value.");
            }
            return null;
        }
    }

    public s1(i5.p pVar, n5.n nVar) {
        super(pVar);
        this.f11855b = nVar;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11855b));
    }
}
