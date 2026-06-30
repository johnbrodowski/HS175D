package r5;

import i5.u;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final class g extends CountDownLatch implements u, i5.c, i5.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f10387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f10388b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    l5.b f10389c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f10390d;

    public g() {
        super(1);
    }

    @Override // i5.u
    public void a(Object obj) {
        this.f10387a = obj;
        countDown();
    }

    public Object b() {
        if (getCount() != 0) {
            try {
                z5.e.b();
                await();
            } catch (InterruptedException e8) {
                c();
                throw z5.j.c(e8);
            }
        }
        Throwable th = this.f10388b;
        if (th == null) {
            return this.f10387a;
        }
        throw z5.j.c(th);
    }

    void c() {
        this.f10390d = true;
        l5.b bVar = this.f10389c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // i5.c, i5.i
    public void onComplete() {
        countDown();
    }

    @Override // i5.u, i5.c, i5.i
    public void onError(Throwable th) {
        this.f10388b = th;
        countDown();
    }

    @Override // i5.u, i5.c, i5.i
    public void onSubscribe(l5.b bVar) {
        this.f10389c = bVar;
        if (this.f10390d) {
            bVar.dispose();
        }
    }
}
