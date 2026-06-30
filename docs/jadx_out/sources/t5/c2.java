package t5;

/* JADX INFO: loaded from: classes.dex */
public final class c2 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f11127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11128b;

    static final class a extends r5.b {
        private static final long serialVersionUID = 396518478098735504L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f11130b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f11131c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11132d;

        a(i5.r rVar, long j7, long j8) {
            this.f11129a = rVar;
            this.f11131c = j7;
            this.f11130b = j8;
        }

        @Override // q5.c
        public int a(int i7) {
            if ((i7 & 1) == 0) {
                return 0;
            }
            this.f11132d = true;
            return 1;
        }

        @Override // q5.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long poll() {
            long j7 = this.f11131c;
            if (j7 != this.f11130b) {
                this.f11131c = 1 + j7;
                return Long.valueOf(j7);
            }
            lazySet(1);
            return null;
        }

        @Override // q5.f
        public void clear() {
            this.f11131c = this.f11130b;
            lazySet(1);
        }

        @Override // l5.b
        public void dispose() {
            set(1);
        }

        @Override // q5.f
        public boolean isEmpty() {
            return this.f11131c == this.f11130b;
        }

        void run() {
            if (this.f11132d) {
                return;
            }
            i5.r rVar = this.f11129a;
            long j7 = this.f11130b;
            for (long j8 = this.f11131c; j8 != j7 && get() == 0; j8++) {
                rVar.onNext(Long.valueOf(j8));
            }
            if (get() == 0) {
                lazySet(1);
                rVar.onComplete();
            }
        }
    }

    public c2(long j7, long j8) {
        this.f11127a = j7;
        this.f11128b = j8;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        long j7 = this.f11127a;
        a aVar = new a(rVar, j7, j7 + this.f11128b);
        rVar.onSubscribe(aVar);
        aVar.run();
    }
}
