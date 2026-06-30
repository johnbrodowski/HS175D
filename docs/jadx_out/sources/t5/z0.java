package t5;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class z0 extends i5.l implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Callable f12166a;

    public z0(Callable callable) {
        this.f12166a = callable;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.f12166a.call();
    }

    @Override // i5.l
    public void subscribeActual(i5.r rVar) {
        r5.i iVar = new r5.i(rVar);
        rVar.onSubscribe(iVar);
        if (iVar.c()) {
            return;
        }
        try {
            iVar.b(p5.b.e(this.f12166a.call(), "Callable returned null"));
        } catch (Throwable th) {
            m5.b.b(th);
            if (iVar.c()) {
                c6.a.s(th);
            } else {
                rVar.onError(th);
            }
        }
    }
}
