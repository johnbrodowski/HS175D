package t5;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.n f11352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final n5.d f11353c;

    static final class a extends r5.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final n5.n f11354f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final n5.d f11355g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f11356h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f11357i;

        a(i5.r rVar, n5.n nVar, n5.d dVar) {
            super(rVar);
            this.f11354f = nVar;
            this.f11355g = dVar;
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
                this.f10378a.onNext(obj);
                return;
            }
            try {
                Object objApply = this.f11354f.apply(obj);
                if (this.f11357i) {
                    boolean zA = this.f11355g.a(this.f11356h, objApply);
                    this.f11356h = objApply;
                    if (zA) {
                        return;
                    }
                } else {
                    this.f11357i = true;
                    this.f11356h = objApply;
                }
                this.f10378a.onNext(obj);
            } catch (Throwable th) {
                d(th);
            }
        }

        @Override // q5.f
        public Object poll() {
            while (true) {
                Object objPoll = this.f10380c.poll();
                if (objPoll == null) {
                    return null;
                }
                Object objApply = this.f11354f.apply(objPoll);
                if (!this.f11357i) {
                    this.f11357i = true;
                    this.f11356h = objApply;
                    return objPoll;
                }
                if (!this.f11355g.a(this.f11356h, objApply)) {
                    this.f11356h = objApply;
                    return objPoll;
                }
                this.f11356h = objApply;
            }
        }
    }

    public h0(i5.p pVar, n5.n nVar, n5.d dVar) {
        super(pVar);
        this.f11352b = nVar;
        this.f11353c = dVar;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11352b, this.f11353c));
    }
}
