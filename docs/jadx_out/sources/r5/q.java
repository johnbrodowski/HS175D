package r5;

/* JADX INFO: loaded from: classes.dex */
public abstract class q extends s implements i5.r, z5.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final i5.r f10417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final q5.e f10418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected volatile boolean f10419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected volatile boolean f10420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Throwable f10421f;

    public q(i5.r rVar, q5.e eVar) {
        this.f10417b = rVar;
        this.f10418c = eVar;
    }

    @Override // z5.o
    public final int a(int i7) {
        return this.f10422a.addAndGet(i7);
    }

    @Override // z5.o
    public final boolean b() {
        return this.f10419d;
    }

    @Override // z5.o
    public final Throwable d() {
        return this.f10421f;
    }

    @Override // z5.o
    public final boolean done() {
        return this.f10420e;
    }

    public final boolean e() {
        return this.f10422a.getAndIncrement() == 0;
    }

    public final boolean f() {
        return this.f10422a.get() == 0 && this.f10422a.compareAndSet(0, 1);
    }

    protected final void g(Object obj, boolean z7, l5.b bVar) {
        i5.r rVar = this.f10417b;
        q5.e eVar = this.f10418c;
        if (this.f10422a.get() == 0 && this.f10422a.compareAndSet(0, 1)) {
            c(rVar, obj);
            if (a(-1) == 0) {
                return;
            }
        } else {
            eVar.offer(obj);
            if (!e()) {
                return;
            }
        }
        z5.r.c(eVar, rVar, z7, bVar, this);
    }

    protected final void h(Object obj, boolean z7, l5.b bVar) {
        i5.r rVar = this.f10417b;
        q5.e eVar = this.f10418c;
        if (this.f10422a.get() != 0 || !this.f10422a.compareAndSet(0, 1)) {
            eVar.offer(obj);
            if (!e()) {
                return;
            }
        } else if (eVar.isEmpty()) {
            c(rVar, obj);
            if (a(-1) == 0) {
                return;
            }
        } else {
            eVar.offer(obj);
        }
        z5.r.c(eVar, rVar, z7, bVar, this);
    }

    @Override // z5.o
    public void c(i5.r rVar, Object obj) {
    }
}
