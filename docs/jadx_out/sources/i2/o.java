package i2;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class o implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f8463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f8464b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f8465c;

    public o(Executor executor, b bVar) {
        this.f8463a = executor;
        this.f8465c = bVar;
    }

    @Override // i2.v
    public final void a(g gVar) {
        if (gVar.g()) {
            synchronized (this.f8464b) {
                try {
                    if (this.f8465c == null) {
                        return;
                    }
                    this.f8463a.execute(new n(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
