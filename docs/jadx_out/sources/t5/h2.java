package t5;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class h2 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11360b;

    static final class a extends AtomicInteger implements i5.r {
        private static final long serialVersionUID = -7098360935104053232L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final o5.k f11362b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i5.p f11363c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f11364d;

        a(i5.r rVar, long j7, o5.k kVar, i5.p pVar) {
            this.f11361a = rVar;
            this.f11362b = kVar;
            this.f11363c = pVar;
            this.f11364d = j7;
        }

        void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f11362b.a()) {
                    this.f11363c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // i5.r
        public void onComplete() {
            long j7 = this.f11364d;
            if (j7 != Long.MAX_VALUE) {
                this.f11364d = j7 - 1;
            }
            if (j7 != 0) {
                a();
            } else {
                this.f11361a.onComplete();
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11361a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11361a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f11362b.b(bVar);
        }
    }

    public h2(i5.l lVar, long j7) {
        super(lVar);
        this.f11360b = j7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        o5.k kVar = new o5.k();
        rVar.onSubscribe(kVar);
        long j7 = this.f11360b;
        new a(rVar, j7 != Long.MAX_VALUE ? j7 - 1 : Long.MAX_VALUE, kVar, this.f10983a).a();
    }
}
