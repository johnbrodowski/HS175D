package t5;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class m1 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.s f11567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f11569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f11570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f11571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final TimeUnit f11572f;

    static final class a extends AtomicReference implements l5.b, Runnable {
        private static final long serialVersionUID = 1891866368734007884L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11573a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f11574b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f11575c;

        a(i5.r rVar, long j7, long j8) {
            this.f11573a = rVar;
            this.f11575c = j7;
            this.f11574b = j8;
        }

        public boolean a() {
            return get() == o5.d.DISPOSED;
        }

        public void b(l5.b bVar) {
            o5.d.f(this, bVar);
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a()) {
                return;
            }
            long j7 = this.f11575c;
            this.f11573a.onNext(Long.valueOf(j7));
            if (j7 != this.f11574b) {
                this.f11575c = j7 + 1;
            } else {
                o5.d.a(this);
                this.f11573a.onComplete();
            }
        }
    }

    public m1(long j7, long j8, long j9, long j10, TimeUnit timeUnit, i5.s sVar) {
        this.f11570d = j9;
        this.f11571e = j10;
        this.f11572f = timeUnit;
        this.f11567a = sVar;
        this.f11568b = j7;
        this.f11569c = j8;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        a aVar = new a(rVar, this.f11568b, this.f11569c);
        rVar.onSubscribe(aVar);
        aVar.b(this.f11567a.e(aVar, this.f11570d, this.f11571e, this.f11572f));
    }
}
