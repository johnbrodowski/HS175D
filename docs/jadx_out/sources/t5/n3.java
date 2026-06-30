package t5;

import i5.s;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class n3 extends t5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f11636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final i5.s f11637d;

    static final class a extends AtomicReference implements i5.r, l5.b, Runnable {
        private static final long serialVersionUID = 786994795061867455L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f11639b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f11640c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final s.c f11641d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        l5.b f11642e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f11643f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f11644g;

        a(i5.r rVar, long j7, TimeUnit timeUnit, s.c cVar) {
            this.f11638a = rVar;
            this.f11639b = j7;
            this.f11640c = timeUnit;
            this.f11641d = cVar;
        }

        @Override // l5.b
        public void dispose() {
            this.f11642e.dispose();
            this.f11641d.dispose();
        }

        @Override // i5.r
        public void onComplete() {
            if (this.f11644g) {
                return;
            }
            this.f11644g = true;
            this.f11638a.onComplete();
            this.f11641d.dispose();
        }

        @Override // i5.r
        public void onError(Throwable th) {
            if (this.f11644g) {
                c6.a.s(th);
                return;
            }
            this.f11644g = true;
            this.f11638a.onError(th);
            this.f11641d.dispose();
        }

        @Override // i5.r
        public void onNext(Object obj) {
            if (this.f11643f || this.f11644g) {
                return;
            }
            this.f11643f = true;
            this.f11638a.onNext(obj);
            l5.b bVar = (l5.b) get();
            if (bVar != null) {
                bVar.dispose();
            }
            o5.d.c(this, this.f11641d.c(this, this.f11639b, this.f11640c));
        }

        @Override // i5.r
        public void onSubscribe(l5.b bVar) {
            if (o5.d.h(this.f11642e, bVar)) {
                this.f11642e = bVar;
                this.f11638a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f11643f = false;
        }
    }

    public n3(i5.p pVar, long j7, TimeUnit timeUnit, i5.s sVar) {
        super(pVar);
        this.f11635b = j7;
        this.f11636c = timeUnit;
        this.f11637d = sVar;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new a(new b6.e(rVar), this.f11635b, this.f11636c, this.f11637d.a()));
    }
}
