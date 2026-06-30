package t5;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object[] f12123a;

    static final class a extends r5.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f12124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Object[] f12125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f12127d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile boolean f12128e;

        a(i5.r rVar, Object[] objArr) {
            this.f12124a = rVar;
            this.f12125b = objArr;
        }

        @Override // q5.c
        public int a(int i7) {
            if ((i7 & 1) == 0) {
                return 0;
            }
            this.f12127d = true;
            return 1;
        }

        public boolean b() {
            return this.f12128e;
        }

        void c() {
            Object[] objArr = this.f12125b;
            int length = objArr.length;
            for (int i7 = 0; i7 < length && !b(); i7++) {
                Object obj = objArr[i7];
                if (obj == null) {
                    this.f12124a.onError(new NullPointerException("The " + i7 + "th element is null"));
                    return;
                }
                this.f12124a.onNext(obj);
            }
            if (b()) {
                return;
            }
            this.f12124a.onComplete();
        }

        @Override // q5.f
        public void clear() {
            this.f12126c = this.f12125b.length;
        }

        @Override // l5.b
        public void dispose() {
            this.f12128e = true;
        }

        @Override // q5.f
        public boolean isEmpty() {
            return this.f12126c == this.f12125b.length;
        }

        @Override // q5.f
        public Object poll() {
            int i7 = this.f12126c;
            Object[] objArr = this.f12125b;
            if (i7 == objArr.length) {
                return null;
            }
            this.f12126c = i7 + 1;
            return p5.b.e(objArr[i7], "The array element is null");
        }
    }

    public y0(Object[] objArr) {
        this.f12123a = objArr;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        a aVar = new a(rVar, this.f12123a);
        rVar.onSubscribe(aVar);
        if (aVar.f12127d) {
            return;
        }
        aVar.c();
    }
}
