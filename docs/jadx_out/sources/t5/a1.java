package t5;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Future f10999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f11000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f11001c;

    public a1(Future future, long j7, TimeUnit timeUnit) {
        this.f10999a = future;
        this.f11000b = j7;
        this.f11001c = timeUnit;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        r5.i iVar = new r5.i(rVar);
        rVar.onSubscribe(iVar);
        if (iVar.c()) {
            return;
        }
        try {
            TimeUnit timeUnit = this.f11001c;
            iVar.b(p5.b.e(timeUnit != null ? this.f10999a.get(this.f11000b, timeUnit) : this.f10999a.get(), "Future returned null"));
        } catch (Throwable th) {
            m5.b.b(th);
            if (iVar.c()) {
                return;
            }
            rVar.onError(th);
        }
    }
}
