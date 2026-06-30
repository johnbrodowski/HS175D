package h;

import h.q;
import o.i;

/* JADX INFO: loaded from: classes.dex */
public class p extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    i.d f8300b;

    public static class a extends g.b {
    }

    public p(f fVar) {
        super(fVar);
    }

    @Override // h.a
    public /* bridge */ /* synthetic */ f0.a a(String str, m.a aVar, g.b bVar) {
        c.a(bVar);
        return d(str, aVar, null);
    }

    @Override // h.o
    public /* bridge */ /* synthetic */ Object c(g.d dVar, String str, m.a aVar, g.b bVar) {
        c.a(bVar);
        return e(dVar, str, aVar, null);
    }

    public f0.a d(String str, m.a aVar, a aVar2) {
        this.f8300b = new i.d(aVar, aVar.i(), false);
        f0.a aVar3 = new f0.a();
        for (i.d.a aVar4 : this.f8300b.a()) {
            q.b bVar = new q.b();
            bVar.f8305b = aVar4.f9563f;
            bVar.f8306c = aVar4.f9562e;
            bVar.f8309f = aVar4.f9564g;
            bVar.f8310g = aVar4.f9565h;
            aVar3.a(new g.a(aVar4.f9558a, n.l.class, bVar));
        }
        return aVar3;
    }

    public o.i e(g.d dVar, String str, m.a aVar, a aVar2) {
        for (i.d.a aVar3 : this.f8300b.a()) {
            aVar3.f9559b = (n.l) dVar.j(aVar3.f9558a.j().replaceAll("\\\\", "/"), n.l.class);
        }
        o.i iVar = new o.i(this.f8300b);
        this.f8300b = null;
        return iVar;
    }
}
