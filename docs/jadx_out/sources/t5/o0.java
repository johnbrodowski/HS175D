package t5;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends i5.t implements q5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.p f11653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Object f11655c;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.u f11656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f11657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Object f11658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        l5.b f11659d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f11660e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f11661f;

        a(i5.u uVar, long j7, Object obj) {
            this.f11656a = uVar;
            this.f11657b = j7;
            this.f11658c = obj;
        }

        @Override // l5.b
        public void dispose() {
            this.f11659d.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11661f) {
                return;
            }
            this.f11661f = true;
            Object obj = this.f11658c;
            if (obj != null) {
                this.f11656a.a(obj);
            } else {
                this.f11656a.onError(new NoSuchElementException());
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11661f) {
                c6.a.s(th);
            } else {
                this.f11661f = true;
                this.f11656a.onError(th);
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11661f) {
                return;
            }
            long j7 = this.f11660e;
            if (j7 != this.f11657b) {
                this.f11660e = j7 + 1;
                return;
            }
            this.f11661f = true;
            this.f11659d.dispose();
            this.f11656a.a(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11659d, bVar)) {
                this.f11659d = bVar;
                this.f11656a.onSubscribe(this);
            }
        }
    }

    public o0(i5.p pVar, long j7, Object obj) {
        this.f11653a = pVar;
        this.f11654b = j7;
        this.f11655c = obj;
    }

    @Override // q5.a
    public i5.l b() {
        return c6.a.o(new m0(this.f11653a, this.f11654b, this.f11655c, true));
    }

    @Override // i5.t
    public void e(i5.u uVar) {
        this.f11653a.subscribe(new a(uVar, this.f11654b, this.f11655c));
    }
}
