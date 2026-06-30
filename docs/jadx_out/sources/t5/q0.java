package t5;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class q0 extends i5.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable f11765a;

    public q0(Callable callable) {
        this.f11765a = callable;
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        try {
            th = (Throwable) p5.b.e(this.f11765a.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th) {
            th = th;
            m5.b.b(th);
        }
        o5.e.c(th, rVar);
    }
}
