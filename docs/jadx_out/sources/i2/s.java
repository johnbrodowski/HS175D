package i2;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class s implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f8473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f8474b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f8475c;

    public s(Executor executor, d dVar) {
        this.f8473a = executor;
        this.f8475c = dVar;
    }

    @Override // i2.v
    public final void a(g gVar) {
        if (gVar.i() || gVar.g()) {
            return;
        }
        synchronized (this.f8474b) {
            try {
                if (this.f8475c == null) {
                    return;
                }
                this.f8473a.execute(new r(this, gVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
