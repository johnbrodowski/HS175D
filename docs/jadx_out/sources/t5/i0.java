package t5;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.f f11375b;

    static final class a extends r5.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final n5.f f11376f;

        a(i5.r rVar, n5.f fVar) {
            super(rVar);
            this.f11376f = fVar;
        }

        @Override // q5.c
        public int a(int i7) {
            return e(i7);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f10378a.onNext(obj);
            if (this.f10382e == 0) {
                try {
                    this.f11376f.accept(obj);
                } catch (Throwable th) {
                    d(th);
                }
            }
        }

        @Override // q5.f
        public Object poll() {
            Object objPoll = this.f10380c.poll();
            if (objPoll != null) {
                this.f11376f.accept(objPoll);
            }
            return objPoll;
        }
    }

    public i0(i5.p pVar, n5.f fVar) {
        super(pVar);
        this.f11375b = fVar;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11375b));
    }
}
