package h;

import n.j;
import n.l;

/* JADX INFO: loaded from: classes.dex */
public class e extends h.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a f8280b;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f8281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        n.d f8282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        n.c f8283c;
    }

    public static class b extends g.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public j.c f8284b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public n.c f8285c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public n.d f8286d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public l.b f8287e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public l.b f8288f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public l.c f8289g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public l.c f8290h;

        public b() {
            l.b bVar = l.b.Nearest;
            this.f8287e = bVar;
            this.f8288f = bVar;
            l.c cVar = l.c.ClampToEdge;
            this.f8289g = cVar;
            this.f8290h = cVar;
        }
    }

    public e(f fVar) {
        super(fVar);
        this.f8280b = new a();
    }

    @Override // h.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public f0.a a(String str, m.a aVar, b bVar) {
        return null;
    }

    @Override // h.b
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void c(g.d dVar, String str, m.a aVar, b bVar) {
        n.d dVar2;
        a aVar2 = this.f8280b;
        aVar2.f8281a = str;
        if (bVar == null || (dVar2 = bVar.f8286d) == null) {
            aVar2.f8283c = null;
            if (bVar != null) {
                aVar2.f8283c = bVar.f8285c;
            }
            if (str.contains(".ktx") || str.contains(".zktx")) {
                this.f8280b.f8282b = new com.badlogic.gdx.graphics.glutils.b(aVar, false);
            }
        } else {
            aVar2.f8282b = dVar2;
            aVar2.f8283c = bVar.f8285c;
        }
        if (this.f8280b.f8282b.d()) {
            return;
        }
        this.f8280b.f8282b.prepare();
    }

    @Override // h.b
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public n.c d(g.d dVar, String str, m.a aVar, b bVar) {
        a aVar2 = this.f8280b;
        if (aVar2 == null) {
            return null;
        }
        n.c cVar = aVar2.f8283c;
        if (cVar != null) {
            cVar.y(aVar2.f8282b);
        } else {
            cVar = new n.c(this.f8280b.f8282b);
        }
        if (bVar != null) {
            cVar.m(bVar.f8287e, bVar.f8288f);
            cVar.n(bVar.f8289g, bVar.f8290h);
        }
        return cVar;
    }
}
