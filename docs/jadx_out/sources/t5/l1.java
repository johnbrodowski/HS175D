package t5;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class l1 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i5.s f11525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f11527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f11528d;

    static final class a extends AtomicReference implements l5.b, Runnable {
        private static final long serialVersionUID = 346773832286157679L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i5.r f11529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f11530b;

        a(i5.r rVar) {
            this.f11529a = rVar;
        }

        public void a(l5.b bVar) {
            o5.d.f(this, bVar);
        }

        @Override // l5.b
        public void dispose() {
            o5.d.a(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() != o5.d.DISPOSED) {
                i5.r rVar = this.f11529a;
                long j7 = this.f11530b;
                this.f11530b = 1 + j7;
                rVar.onNext(Long.valueOf(j7));
            }
        }
    }

    public l1(long j7, long j8, TimeUnit timeUnit, i5.s sVar) {
        this.f11526b = j7;
        this.f11527c = j8;
        this.f11528d = timeUnit;
        this.f11525a = sVar;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        a aVar = new a(rVar);
        rVar.onSubscribe(aVar);
        aVar.a(this.f11525a.e(aVar, this.f11526b, this.f11527c, this.f11528d));
    }
}
