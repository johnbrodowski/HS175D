package y2;

/* JADX INFO: loaded from: classes.dex */
final class n0 extends j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ t0 f13163b;

    n0(t0 t0Var) {
        this.f13163b = t0Var;
    }

    @Override // y2.j0
    public final void a() {
        synchronized (this.f13163b.f13178f) {
            try {
                if (this.f13163b.f13183k.get() > 0 && this.f13163b.f13183k.decrementAndGet() > 0) {
                    this.f13163b.f13174b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                t0 t0Var = this.f13163b;
                if (t0Var.f13185m != null) {
                    t0Var.f13174b.d("Unbind from service.", new Object[0]);
                    t0 t0Var2 = this.f13163b;
                    t0Var2.f13173a.unbindService(t0Var2.f13184l);
                    this.f13163b.f13179g = false;
                    this.f13163b.f13185m = null;
                    this.f13163b.f13184l = null;
                }
                this.f13163b.w();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
