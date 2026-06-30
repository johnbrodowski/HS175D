package t5;

/* JADX INFO: loaded from: classes.dex */
public final class l0 extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n5.f f11523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n5.a f11524c;

    public l0(i5.l lVar, n5.f fVar, n5.a aVar) {
        super(lVar);
        this.f11523b = fVar;
        this.f11524c = aVar;
    }

    @Override // i5.l
    protected void subscribeActual(i5.r rVar) {
        this.f10983a.subscribe(new r5.j(rVar, this.f11523b, this.f11524c));
    }
}
