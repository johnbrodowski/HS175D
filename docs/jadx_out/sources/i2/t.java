package i2;

/* JADX INFO: loaded from: classes.dex */
final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f8476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ u f8477b;

    t(u uVar, g gVar) {
        this.f8477b = uVar;
        this.f8476a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f8477b.f8479b) {
            try {
                u uVar = this.f8477b;
                if (uVar.f8480c != null) {
                    uVar.f8480c.a(this.f8476a.f());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
