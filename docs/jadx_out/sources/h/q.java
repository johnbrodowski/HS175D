package h;

import n.j;
import n.l;
import n.n;

/* JADX INFO: loaded from: classes.dex */
public class q extends h.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f8301b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f8302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        n.n f8303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        n.l f8304c;
    }

    public static class b extends g.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public j.c f8305b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f8306c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public n.l f8307d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public n.n f8308e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public l.b f8309f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public l.b f8310g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public l.c f8311h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public l.c f8312i;

        public b() {
            l.b bVar = l.b.Nearest;
            this.f8309f = bVar;
            this.f8310g = bVar;
            l.c cVar = l.c.ClampToEdge;
            this.f8311h = cVar;
            this.f8312i = cVar;
        }
    }

    public q(f fVar) {
        super(fVar);
        this.f8301b = new a();
    }

    @Override // h.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public f0.a a(String str, m.a aVar, b bVar) {
        return null;
    }

    @Override // h.b
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void c(g.d dVar, String str, m.a aVar, b bVar) {
        boolean z7;
        n.n nVar;
        a aVar2 = this.f8301b;
        aVar2.f8302a = str;
        if (bVar == null || (nVar = bVar.f8308e) == null) {
            j.c cVar = null;
            aVar2.f8304c = null;
            if (bVar != null) {
                cVar = bVar.f8305b;
                z7 = bVar.f8306c;
                aVar2.f8304c = bVar.f8307d;
            } else {
                z7 = false;
            }
            aVar2.f8303b = n.a.a(aVar, cVar, z7);
        } else {
            aVar2.f8303b = nVar;
            aVar2.f8304c = bVar.f8307d;
        }
        if (this.f8301b.f8303b.d()) {
            return;
        }
        this.f8301b.f8303b.prepare();
    }

    @Override // h.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public n.l d(g.d dVar, String str, m.a aVar, b bVar) {
        a aVar2 = this.f8301b;
        if (aVar2 == null) {
            return null;
        }
        n.l lVar = aVar2.f8304c;
        if (lVar != null) {
            lVar.B(aVar2.f8303b);
        } else {
            lVar = new n.l(this.f8301b.f8303b);
        }
        if (bVar != null) {
            lVar.m(bVar.f8309f, bVar.f8310g);
            lVar.n(bVar.f8311h, bVar.f8312i);
        }
        return lVar;
    }
}
