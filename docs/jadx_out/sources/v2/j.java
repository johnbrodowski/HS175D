package v2;

/* JADX INFO: loaded from: classes.dex */
public final class j extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f12394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f12395b;

    public j(f fVar, float f7) {
        this.f12394a = fVar;
        this.f12395b = f7;
    }

    @Override // v2.f
    boolean a() {
        return this.f12394a.a();
    }

    @Override // v2.f
    public void b(float f7, float f8, float f9, o oVar) {
        this.f12394a.b(f7, f8 - this.f12395b, f9, oVar);
    }
}
