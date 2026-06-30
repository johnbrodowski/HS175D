package w5;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class i extends a implements Callable {
    private static final long serialVersionUID = 1811839108042568751L;

    public i(Runnable runnable) {
        super(runnable);
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Void call() {
        this.f12673b = Thread.currentThread();
        try {
            this.f12672a.run();
            return null;
        } finally {
            lazySet(a.f12670c);
            this.f12673b = null;
        }
    }
}
