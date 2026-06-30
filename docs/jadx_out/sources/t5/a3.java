package t5;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class a3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f11008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final i5.s f11009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f11010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f11011f;

    static final class a extends AtomicInteger implements i5.r, l5.b {
        private static final long serialVersionUID = -5677354903406201275L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f11013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f11014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final i5.s f11015d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final v5.c f11016e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final boolean f11017f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        l5.b f11018g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f11019h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f11020i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Throwable f11021j;

        a(i5.r rVar, long j7, TimeUnit timeUnit, i5.s sVar, int i7, boolean z7) {
            this.f11012a = rVar;
            this.f11013b = j7;
            this.f11014c = timeUnit;
            this.f11015d = sVar;
            this.f11016e = new v5.c(i7);
            this.f11017f = z7;
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            i5.r rVar = this.f11012a;
            v5.c cVar = this.f11016e;
            boolean z7 = this.f11017f;
            TimeUnit timeUnit = this.f11014c;
            i5.s sVar = this.f11015d;
            long j7 = this.f11013b;
            int iAddAndGet = 1;
            while (!this.f11019h) {
                boolean z8 = this.f11020i;
                Long l7 = (Long) cVar.n();
                boolean z9 = l7 == null;
                long jB = sVar.b(timeUnit);
                if (!z9 && l7.longValue() > jB - j7) {
                    z9 = true;
                }
                if (z8) {
                    if (!z7) {
                        Throwable th = this.f11021j;
                        if (th != null) {
                            this.f11016e.clear();
                            rVar.onError(th);
                            return;
                        } else if (z9) {
                            rVar.onComplete();
                            return;
                        }
                    } else if (z9) {
                        Throwable th2 = this.f11021j;
                        if (th2 != null) {
                            rVar.onError(th2);
                            return;
                        } else {
                            rVar.onComplete();
                            return;
                        }
                    }
                }
                if (z9) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    cVar.poll();
                    rVar.onNext(cVar.poll());
                }
            }
            this.f11016e.clear();
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11019h) {
                return;
            }
            this.f11019h = true;
            this.f11018g.dispose();
            if (getAndIncrement() == 0) {
                this.f11016e.clear();
            }
        }

        @Override // i5.r
        public void onComplete() {
            this.f11020i = true;
            a();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11021j = th;
            this.f11020i = true;
            a();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            this.f11016e.m(Long.valueOf(this.f11015d.b(this.f11014c)), obj);
            a();
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11018g, bVar)) {
                this.f11018g = bVar;
                this.f11012a.onSubscribe(this);
            }
        }
    }

    public a3(i5.p pVar, long j7, TimeUnit timeUnit, i5.s sVar, int i7, boolean z7) {
        super(pVar);
        this.f11007b = j7;
        this.f11008c = timeUnit;
        this.f11009d = sVar;
        this.f11010e = i7;
        this.f11011f = z7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11007b, this.f11008c, this.f11009d, this.f11010e, this.f11011f));
    }
}
