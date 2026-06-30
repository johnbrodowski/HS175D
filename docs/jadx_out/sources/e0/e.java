package e0;

import o.h;
import o.i;
import o.j;

/* JADX INFO: loaded from: classes.dex */
public class e extends a implements b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private j f7712h;

    public e(j jVar) {
        o(jVar);
    }

    public void o(j jVar) {
        this.f7712h = jVar;
        if (jVar != null) {
            k(jVar.c());
            j(jVar.b());
        }
    }

    public b p(n.b bVar) {
        j jVar = this.f7712h;
        h cVar = jVar instanceof i.b ? new i.c((i.b) jVar) : new h(jVar);
        cVar.s(bVar);
        cVar.u(c(), b());
        d dVar = new d(cVar);
        dVar.i(f());
        dVar.m(a());
        dVar.n(e());
        dVar.h(d());
        return dVar;
    }
}
