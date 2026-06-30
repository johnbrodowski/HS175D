package t5;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class j3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f11411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f11412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final i5.s f11413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f11414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f11415g;

    static final class a extends AtomicBoolean implements i5.r, l5.b {
        private static final long serialVersionUID = -5677354903406201275L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f11417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f11418c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final TimeUnit f11419d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final i5.s f11420e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final v5.c f11421f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final boolean f11422g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        l5.b f11423h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f11424i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Throwable f11425j;

        a(i5.r rVar, long j7, long j8, TimeUnit timeUnit, i5.s sVar, int i7, boolean z7) {
            this.f11416a = rVar;
            this.f11417b = j7;
            this.f11418c = j8;
            this.f11419d = timeUnit;
            this.f11420e = sVar;
            this.f11421f = new v5.c(i7);
            this.f11422g = z7;
        }

        void a() {
            Throwable th;
            if (compareAndSet(false, true)) {
                i5.r rVar = this.f11416a;
                v5.c cVar = this.f11421f;
                boolean z7 = this.f11422g;
                while (!this.f11424i) {
                    if (!z7 && (th = this.f11425j) != null) {
                        cVar.clear();
                        rVar.onError(th);
                        return;
                    }
                    Object objPoll = cVar.poll();
                    if (objPoll == null) {
                        Throwable th2 = this.f11425j;
                        if (th2 != null) {
                            rVar.onError(th2);
                            return;
                        } else {
                            rVar.onComplete();
                            return;
                        }
                    }
                    Object objPoll2 = cVar.poll();
                    if (((Long) objPoll).longValue() >= this.f11420e.b(this.f11419d) - this.f11418c) {
                        rVar.onNext(objPoll2);
                    }
                }
                cVar.clear();
            }
        }

        @Override // l5.b
        public void dispose() {
            if (this.f11424i) {
                return;
            }
            this.f11424i = true;
            this.f11423h.dispose();
            if (compareAndSet(false, true)) {
                this.f11421f.clear();
            }
        }

        @Override // i5.r
        public void onComplete() {
            a();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            this.f11425j = th;
            a();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            v5.c cVar = this.f11421f;
            long jB = this.f11420e.b(this.f11419d);
            long j7 = this.f11418c;
            long j8 = this.f11417b;
            boolean z7 = j8 == Long.MAX_VALUE;
            cVar.m(Long.valueOf(jB), obj);
            while (!cVar.isEmpty()) {
                if (((Long) cVar.n()).longValue() > jB - j7 && (z7 || (cVar.p() >> 1) <= j8)) {
                    return;
                }
                cVar.poll();
                cVar.poll();
            }
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11423h, bVar)) {
                this.f11423h = bVar;
                this.f11416a.onSubscribe(this);
            }
        }
    }

    public j3(i5.p pVar, long j7, long j8, TimeUnit timeUnit, i5.s sVar, int i7, boolean z7) {
        super(pVar);
        this.f11410b = j7;
        this.f11411c = j8;
        this.f11412d = timeUnit;
        this.f11413e = sVar;
        this.f11414f = i7;
        this.f11415g = z7;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(rVar, this.f11410b, this.f11411c, this.f11412d, this.f11413e, this.f11414f, this.f11415g));
    }
}
