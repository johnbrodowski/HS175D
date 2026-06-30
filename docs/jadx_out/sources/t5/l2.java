package t5;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class l2 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.d f11531b;

    static final class a extends AtomicInteger implements i5.r {
        private static final long serialVersionUID = -7098360935104053232L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final o5.k f11533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i5.p f11534c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final n5.d f11535d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f11536e;

        a(i5.r rVar, n5.d dVar, o5.k kVar, i5.p pVar) {
            this.f11532a = rVar;
            this.f11533b = kVar;
            this.f11534c = pVar;
            this.f11535d = dVar;
        }

        void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f11533b.a()) {
                    this.f11534c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // i5.r
        public void onComplete() {
            this.f11532a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            try {
                n5.d dVar = this.f11535d;
                int i7 = this.f11536e + 1;
                this.f11536e = i7;
                if (dVar.a(Integer.valueOf(i7), th)) {
                    a();
                } else {
                    this.f11532a.onError(th);
                }
            } catch (Throwable th2) {
                m5.b.b(th2);
                this.f11532a.onError(new m5.a(th, th2));
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11532a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f11533b.c(bVar);
        }
    }

    public l2(i5.l lVar, n5.d dVar) {
        super(lVar);
        this.f11531b = dVar;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        o5.k kVar = new o5.k();
        rVar.onSubscribe(kVar);
        new a(rVar, this.f11531b, kVar, this.f10983a).a();
    }
}
