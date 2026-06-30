package t5;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class m2 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n5.p f11576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f11577c;

    static final class a extends AtomicInteger implements i5.r {
        private static final long serialVersionUID = -7098360935104053232L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final o5.k f11579b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final i5.p f11580c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final n5.p f11581d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f11582e;

        a(i5.r rVar, long j7, n5.p pVar, o5.k kVar, i5.p pVar2) {
            this.f11578a = rVar;
            this.f11579b = kVar;
            this.f11580c = pVar2;
            this.f11581d = pVar;
            this.f11582e = j7;
        }

        void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f11579b.a()) {
                    this.f11580c.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // i5.r
        public void onComplete() {
            this.f11578a.onComplete();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            long j7 = this.f11582e;
            if (j7 != Long.MAX_VALUE) {
                this.f11582e = j7 - 1;
            }
            if (j7 == 0) {
                this.f11578a.onError(th);
                return;
            }
            try {
                if (this.f11581d.test(th)) {
                    a();
                } else {
                    this.f11578a.onError(th);
                }
            } catch (Throwable th2) {
                m5.b.b(th2);
                this.f11578a.onError(new m5.a(th, th2));
            }
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11578a.onNext(obj);
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            this.f11579b.c(bVar);
        }
    }

    public m2(i5.l lVar, long j7, n5.p pVar) {
        super(lVar);
        this.f11576b = pVar;
        this.f11577c = j7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        o5.k kVar = new o5.k();
        rVar.onSubscribe(kVar);
        new a(rVar, this.f11577c, this.f11576b, kVar, this.f10983a).a();
    }
}
