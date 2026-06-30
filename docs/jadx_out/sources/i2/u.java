package i2;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class u implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f8478a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f8479b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f8480c;

    public u(Executor executor, e eVar) {
        this.f8478a = executor;
        this.f8480c = eVar;
    }

    @Override // i2.v
    public final void a(g gVar) {
        if (gVar.i()) {
            synchronized (this.f8479b) {
                try {
                    if (this.f8480c == null) {
                        return;
                    }
                    this.f8478a.execute(new t(this, gVar));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
