package t5;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class o3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i5.s f11674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f11675c;

    static final class a implements i5.r, l5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final TimeUnit f11677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i5.s f11678c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f11679d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        l5.b f11680e;

        a(i5.r rVar, TimeUnit timeUnit, i5.s sVar) {
            this.f11676a = rVar;
            this.f11678c = sVar;
            this.f11677b = timeUnit;
        }

        @Override // l5.b
        public void dispose() {
            this.f11680e.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            this.f11676a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11676a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            long jB = this.f11678c.b(this.f11677b);
            long j7 = this.f11679d;
            this.f11679d = jB;
            this.f11676a.onNext(new d6.b(obj, jB - j7, this.f11677b));
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11680e, bVar)) {
                this.f11680e = bVar;
                this.f11679d = this.f11678c.b(this.f11677b);
                this.f11676a.onSubscribe(this);
            }
        }
    }

    public o3(i5.p pVar, TimeUnit timeUnit, i5.s sVar) {
        super(pVar);
        this.f11674b = sVar;
        this.f11675c = timeUnit;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11675c, this.f11674b));
    }
}
