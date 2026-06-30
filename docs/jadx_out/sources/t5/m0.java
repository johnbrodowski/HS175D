package t5;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Object f11558c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f11559d;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f11561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Object f11562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f11563d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        l5.b f11564e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f11565f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f11566g;

        a(i5.r rVar, long j7, Object obj, boolean z7) {
            this.f11560a = rVar;
            this.f11561b = j7;
            this.f11562c = obj;
            this.f11563d = z7;
        }

        @Override // l5.b
        public void dispose() {
            this.f11564e.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11566g) {
                return;
            }
            this.f11566g = true;
            Object obj = this.f11562c;
            if (obj == null && this.f11563d) {
                this.f11560a.onError(new NoSuchElementException());
                return;
            }
            if (obj != null) {
                this.f11560a.onNext(obj);
            }
            this.f11560a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11566g) {
                c6.a.s(th);
            } else {
                this.f11566g = true;
                this.f11560a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11566g) {
                return;
            }
            long j7 = this.f11565f;
            if (j7 != this.f11561b) {
                this.f11565f = j7 + 1;
                return;
            }
            this.f11566g = true;
            this.f11564e.dispose();
            this.f11560a.onNext(obj);
            this.f11560a.onComplete();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11564e, bVar)) {
                this.f11564e = bVar;
                this.f11560a.onSubscribe(this);
            }
        }
    }

    public m0(i5.p pVar, long j7, Object obj, boolean z7) {
        super(pVar);
        this.f11557b = j7;
        this.f11558c = obj;
        this.f11559d = z7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11557b, this.f11558c, this.f11559d));
    }
}
