package w5;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AtomicLong implements ThreadFactory {
    private static final long serialVersionUID = -7789753024099756196L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f12710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f12711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f12712c;

    static final class a extends Thread implements f {
        a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public g(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.f12710a + '-' + incrementAndGet();
        Thread aVar = this.f12712c ? new a(runnable, str) : new Thread(runnable, str);
        aVar.setPriority(this.f12711b);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return "RxThreadFactory[" + this.f12710a + "]";
    }

    public g(String str, int i7) {
        this(str, i7, false);
    }

    public g(String str, int i7, boolean z7) {
        this.f12710a = str;
        this.f12711b = i7;
        this.f12712c = z7;
    }
}
