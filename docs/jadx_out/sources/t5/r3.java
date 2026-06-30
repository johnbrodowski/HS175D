package t5;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class r3 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.s f11816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f11818c;

    static final class a extends AtomicReference implements l5.b, Runnable {
        private static final long serialVersionUID = -2809475196591179431L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11819a;

        a(i5.r rVar) {
            this.f11819a = rVar;
        }

        public boolean a() {
            return get() == o5.d.DISPOSED;
        }

        public void b(l5.b bVar) {
            o5.d.g(this, bVar);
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
            this.f11819a.onNext(0L);
            lazySet(o5.e.INSTANCE);
            this.f11819a.onComplete();
        }
    }

    public r3(long j7, TimeUnit timeUnit, i5.s sVar) {
        this.f11817b = j7;
        this.f11818c = timeUnit;
        this.f11816a = sVar;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        a aVar = new a(rVar);
        rVar.onSubscribe(aVar);
        aVar.b(this.f11816a.d(aVar, this.f11817b, this.f11818c));
    }
}
