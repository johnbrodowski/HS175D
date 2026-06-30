package t5;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable f11072a;

    public b0(Callable callable) {
        this.f11072a = callable;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        try {
            ((i5.p) p5.b.e(this.f11072a.call(), "null ObservableSource supplied")).subscribe(rVar);
        } catch (Throwable th) {
            m5.b.b(th);
            o5.e.c(th, rVar);
        }
    }
}
