package h;

/* JADX INFO: loaded from: classes.dex */
public class k extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    n.j f8296b;

    public static class a extends g.b {
    }

    public k(f fVar) {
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
        this.f8296b = null;
        this.f8296b = new n.j(aVar);
    }

    public n.j g(g.d dVar, String str, m.a aVar, a aVar2) {
        n.j jVar = this.f8296b;
        this.f8296b = null;
        return jVar;
    }
}
