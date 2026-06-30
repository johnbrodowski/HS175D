package i2;

/* JADX INFO: loaded from: classes.dex */
final class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f8462a;

    n(o oVar) {
        this.f8462a = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f8462a.f8464b) {
            try {
                o oVar = this.f8462a;
                if (oVar.f8465c != null) {
                    oVar.f8465c.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
