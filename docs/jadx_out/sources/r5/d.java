package r5;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends CountDownLatch implements i5.r, l5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f10383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f10384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    l5.b f10385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f10386d;

    public d() {
        super(1);
    }

    public final Object a() {
        if (getCount() != 0) {
            try {
                z5.e.b();
                await();
            } catch (InterruptedException e8) {
                dispose();
                throw z5.j.c(e8);
            }
        }
        Throwable th = this.f10384b;
        if (th == null) {
            return this.f10383a;
        }
        throw z5.j.c(th);
    }

    @Override // l5.b
    public final void dispose() {
        this.f10386d = true;
        l5.b bVar = this.f10385c;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    @Override // i5.r
    public final void onComplete() {
        countDown();
    }

    @Override // i5.r
    public final void onSubscribe(l5.b bVar) {
        this.f10385c = bVar;
        if (this.f10386d) {
            bVar.dispose();
        }
    }
}
