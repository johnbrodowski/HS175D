package t5;

/* JADX INFO: loaded from: classes.dex */
public final class b2 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f11081b;

    static final class a extends r5.b {
        private static final long serialVersionUID = 396518478098735504L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f11083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f11084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f11085d;

        a(i5.r rVar, long j7, long j8) {
            this.f11082a = rVar;
            this.f11084c = j7;
            this.f11083b = j8;
        }

        @Override // q5.c
        public int a(int i7) {
            if ((i7 & 1) == 0) {
                return 0;
            }
            this.f11085d = true;
            return 1;
        }

        @Override // q5.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Integer poll() {
            long j7 = this.f11084c;
            if (j7 != this.f11083b) {
                this.f11084c = 1 + j7;
                return Integer.valueOf((int) j7);
            }
            lazySet(1);
            return null;
        }

        @Override // q5.f
        public void clear() {
            this.f11084c = this.f11083b;
            lazySet(1);
        }

        @Override // l5.b
        public void dispose() {
            set(1);
        }

        @Override // q5.f
        public boolean isEmpty() {
            return this.f11084c == this.f11083b;
        }

        void run() {
            if (this.f11085d) {
                return;
            }
            i5.r rVar = this.f11082a;
            long j7 = this.f11083b;
            for (long j8 = this.f11084c; j8 != j7 && get() == 0; j8++) {
                rVar.onNext(Integer.valueOf((int) j8));
            }
            if (get() == 0) {
                lazySet(1);
                rVar.onComplete();
            }
        }
    }

    public b2(int i7, int i8) {
        this.f11080a = i7;
        this.f11081b = ((long) i7) + ((long) i8);
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        a aVar = new a(rVar, this.f11080a, this.f11081b);
        rVar.onSubscribe(aVar);
        aVar.run();
    }
}
