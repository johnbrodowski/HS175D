package e0;

import o.h;
import o.i;

/* JADX INFO: loaded from: classes.dex */
public class d extends a implements b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final n.b f7710i = new n.b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h f7711h;

    public d(h hVar) {
        o(hVar);
    }

    public void o(h hVar) {
        this.f7711h = hVar;
        k(hVar.l());
        j(hVar.k());
    }

    public d p(n.b bVar) {
        h hVar = this.f7711h;
        h cVar = hVar instanceof i.c ? new i.c((i.c) hVar) : new h(hVar);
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
