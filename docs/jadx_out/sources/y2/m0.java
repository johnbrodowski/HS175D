package y2;

/* JADX INFO: loaded from: classes.dex */
final class m0 extends j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ i2.h f13159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ j0 f13160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ t0 f13161d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    m0(t0 t0Var, i2.h hVar, i2.h hVar2, j0 j0Var) {
        super(hVar);
        this.f13159b = hVar2;
        this.f13160c = j0Var;
        this.f13161d = t0Var;
    }

    @Override // y2.j0
    public final void a() {
        synchronized (this.f13161d.f13178f) {
            try {
                t0.n(this.f13161d, this.f13159b);
                if (this.f13161d.f13183k.getAndIncrement() > 0) {
                    this.f13161d.f13174b.d("Already connected to the service.", new Object[0]);
                }
                t0.p(this.f13161d, this.f13160c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
