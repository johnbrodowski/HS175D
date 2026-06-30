package i2;

/* JADX INFO: loaded from: classes.dex */
final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g f8471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ s f8472b;

    r(s sVar, g gVar) {
        this.f8472b = sVar;
        this.f8471a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f8472b.f8474b) {
            try {
                s sVar = this.f8472b;
                if (sVar.f8475c != null) {
                    sVar.f8475c.c((Exception) u1.g.j(this.f8471a.e()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
