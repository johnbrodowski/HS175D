package t5;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class i2 extends t5.a {

    static final class a extends AtomicInteger implements i5.r {
        private static final long serialVersionUID = -7098360935104053232L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final o5.k f11380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i5.p f11381c;

        a(i5.r rVar, n5.e eVar, o5.k kVar, i5.p pVar) {
            this.f11379a = rVar;
            this.f11380b = kVar;
            this.f11381c = pVar;
        }

        void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                do {
                    this.f11381c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }

        @Override // i5.r
        public void onComplete() {
            try {
                throw null;
            } catch (Throwable th) {
                m5.b.b(th);
                this.f11379a.onError(th);
            }
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11379a.onError(th);
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11379a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f11380b.b(bVar);
        }
    }

    public i2(i5.l lVar, n5.e eVar) {
        super(lVar);
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        o5.k kVar = new o5.k();
        rVar.onSubscribe(kVar);
        new a(rVar, null, kVar, this.f10983a).a();
    }
}
