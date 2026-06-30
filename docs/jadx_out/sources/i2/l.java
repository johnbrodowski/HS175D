package i2;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
final class l implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f8461a = new CountDownLatch(1);

    /* synthetic */ l(k kVar) {
    }

    @Override // i2.e
    public final void a(Object obj) {
        this.f8461a.countDown();
    }

    @Override // i2.b
    public final void b() {
        this.f8461a.countDown();
    }

    @Override // i2.d
    public final void c(Exception exc) {
        this.f8461a.countDown();
    }

    public final void d() throws InterruptedException {
        this.f8461a.await();
    }
}
