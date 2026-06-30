package w5;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
abstract class a extends AtomicReference implements l5.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final FutureTask f12670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final FutureTask f12671d;
    private static final long serialVersionUID = 1811839108042568751L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Runnable f12672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Thread f12673b;

    static {
        Runnable runnable = p5.a.f10074b;
        f12670c = new FutureTask(runnable, null);
        f12671d = new FutureTask(runnable, null);
    }

    a(Runnable runnable) {
        this.f12672a = runnable;
    }

    public final void a(Future future) {
        Future future2;
        do {
            future2 = (Future) get();
            if (future2 == f12670c) {
                return;
            }
            if (future2 == f12671d) {
                future.cancel(this.f12673b != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // l5.b
    public final void dispose() {
        FutureTask futureTask;
        Future future = (Future) get();
        if (future == f12670c || future == (futureTask = f12671d) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.f12673b != Thread.currentThread());
    }
}
