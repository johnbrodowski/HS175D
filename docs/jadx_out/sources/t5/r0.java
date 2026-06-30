package t5;

/* JADX INFO: loaded from: classes.dex */
public final class r0 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.p f11808b;

    static final class a extends r5.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final n5.p f11809f;

        a(i5.r rVar, n5.p pVar) {
            super(rVar);
            this.f11809f = pVar;
        }

        @Override // q5.c
        public int a(int i7) {
            return e(i7);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f10382e != 0) {
                this.f10378a.onNext(null);
                return;
            }
            try {
                if (this.f11809f.test(obj)) {
                    this.f10378a.onNext(obj);
                }
            } catch (Throwable th) {
                d(th);
            }
        }

        @Override // q5.f
        public Object poll() {
            Object objPoll;
            do {
                objPoll = this.f10380c.poll();
                if (objPoll == null) {
                    break;
                }
            } while (!this.f11809f.test(objPoll));
            return objPoll;
        }
    }

    public r0(i5.p pVar, n5.p pVar2) {
        super(pVar);
        this.f11808b = pVar2;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11808b));
    }
}
