package i2;

/* JADX INFO: loaded from: classes.dex */
final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f8466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ q f8467b;

    p(q qVar, g gVar) {
        this.f8467b = qVar;
        this.f8466a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f8467b.f8469b) {
            try {
                q qVar = this.f8467b;
                if (qVar.f8470c != null) {
                    qVar.f8470c.a(this.f8466a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
