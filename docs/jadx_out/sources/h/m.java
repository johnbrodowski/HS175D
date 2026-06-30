package h;

/* JADX INFO: loaded from: classes.dex */
public class m extends b {

    public static class a extends g.b {
    }

    public m(f fVar) {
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
        f0.a aVar3 = new f0.a();
        aVar3.a(new g.a(aVar.k() + ".atlas", o.i.class));
        return aVar3;
    }

    public d0.j g(g.d dVar, String str, m.a aVar, a aVar2) {
        d0.j jVarH = h((o.i) dVar.j(aVar.k() + ".atlas", o.i.class));
        jVarH.n(aVar);
        return jVarH;
    }

    protected d0.j h(o.i iVar) {
        return new d0.j(iVar);
    }

    public void f(g.d dVar, String str, m.a aVar, a aVar2) {
    }
}
