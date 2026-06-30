package z5;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final class f extends CountDownLatch implements n5.f, n5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f13283a;

    public f() {
        super(1);
    }

    @Override // n5.f
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void accept(Throwable th) {
        this.f13283a = th;
        countDown();
    }

    @Override // n5.a
    public void run() {
        countDown();
    }
}
