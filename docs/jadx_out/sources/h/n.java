package h;

/* JADX INFO: loaded from: classes.dex */
public class n extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j.b f8299b;

    public static class a extends g.b {
    }

    public n(f fVar) {
        super(fVar);
    }

    @Override // h.a
    public /* bridge */ /* synthetic */ f0.a a(String str, m.a aVar, g.b bVar) {
        c.a(bVar);
        return e(str, aVar, null);
    }

    @Override // h.b
    public /* bridge */ /* synthetic */ void c(g.d dVar, String str, m.a aVar, g.b bVar) {
        c.a(bVar);
        f(dVar, str, aVar, null);
    }

    @Override // h.b
    public /* bridge */ /* synthetic */ Object d(g.d dVar, String str, m.a aVar, g.b bVar) {
        c.a(bVar);
        return g(dVar, str, aVar, null);
    }

    public f0.a e(String str, m.a aVar, a aVar2) {
        return null;
    }

    public void f(g.d dVar, String str, m.a aVar, a aVar2) {
        this.f8299b = f.f.f7819c.b(aVar);
    }

    public j.b g(g.d dVar, String str, m.a aVar, a aVar2) {
        j.b bVar = this.f8299b;
        this.f8299b = null;
        return bVar;
    }
}
