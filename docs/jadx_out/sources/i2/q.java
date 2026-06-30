package i2;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class q implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f8468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f8469b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f8470c;

    public q(Executor executor, c cVar) {
        this.f8468a = executor;
        this.f8470c = cVar;
    }

    @Override // i2.v
    public final void a(g gVar) {
        synchronized (this.f8469b) {
            try {
                if (this.f8470c == null) {
                    return;
                }
                this.f8468a.execute(new p(this, gVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
