package h;

import h.q;
import o.a;

/* JADX INFO: loaded from: classes.dex */
public class d extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a.C0094a f8279b;

    public static class a extends g.b {
    }

    public d(f fVar) {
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
        this.f8279b = new a.C0094a(aVar, false);
        for (int i7 = 0; i7 < this.f8279b.d().length; i7++) {
            aVar3.a(new g.a(b(this.f8279b.c(i7)), n.l.class, new q.b()));
        }
        return aVar3;
    }

    public o.a g(g.d dVar, String str, m.a aVar, a aVar2) {
        int length = this.f8279b.d().length;
        f0.a aVar3 = new f0.a(length);
        for (int i7 = 0; i7 < length; i7++) {
            aVar3.a(new o.j((n.l) dVar.j(this.f8279b.c(i7), n.l.class)));
        }
        return new o.a(this.f8279b, aVar3, true);
    }

    public void f(g.d dVar, String str, m.a aVar, a aVar2) {
    }
}
