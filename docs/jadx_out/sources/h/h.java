package h;

import f0.t;
import h.q;
import java.util.Iterator;
import n.l;
import x.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected f0.a f8292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected a f8293c;

    public static class a extends g.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public q.b f8294b;

        public a() {
            q.b bVar = new q.b();
            this.f8294b = bVar;
            l.b bVar2 = l.b.Linear;
            bVar.f8310g = bVar2;
            bVar.f8309f = bVar2;
            l.c cVar = l.c.Repeat;
            bVar.f8312i = cVar;
            bVar.f8311h = cVar;
        }
    }

    public h(f fVar) {
        super(fVar);
        this.f8292b = new f0.a();
        this.f8293c = new a();
    }

    @Override // h.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public f0.a a(String str, m.a aVar, a aVar2) {
        f0.a aVar3 = new f0.a();
        u.b bVarG = g(aVar, aVar2);
        if (bVarG == null) {
            return aVar3;
        }
        t.b bVar = new t.b();
        bVar.f8020a = str;
        bVar.f8021b = bVarG;
        synchronized (this.f8292b) {
            this.f8292b.a(bVar);
        }
        q.b bVar2 = aVar2 != null ? aVar2.f8294b : this.f8293c.f8294b;
        Iterator it = bVarG.f12203d.iterator();
        while (it.hasNext()) {
            f0.a aVar4 = ((u.c) it.next()).f12214i;
            if (aVar4 != null) {
                Iterator it2 = aVar4.iterator();
                while (it2.hasNext()) {
                    aVar3.a(new g.a(((u.j) it2.next()).f12239b, n.l.class, bVar2));
                }
            }
        }
        return aVar3;
    }

    public abstract u.b g(m.a aVar, a aVar2);

    @Override // h.b
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public p.e d(g.d dVar, String str, m.a aVar, a aVar2) {
        u.b bVar;
        synchronized (this.f8292b) {
            int i7 = 0;
            bVar = null;
            while (true) {
                try {
                    f0.a aVar3 = this.f8292b;
                    if (i7 >= aVar3.f7834b) {
                        break;
                    }
                    if (((String) ((t.b) aVar3.get(i7)).f8020a).equals(str)) {
                        bVar = (u.b) ((t.b) this.f8292b.get(i7)).f8021b;
                        this.f8292b.g(i7);
                    }
                    i7++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (bVar == null) {
            return null;
        }
        p.e eVar = new p.e(bVar, new j.a(dVar));
        Iterator it = eVar.h().iterator();
        while (it.hasNext()) {
            if (((f0.f) it.next()) instanceof n.l) {
                it.remove();
            }
        }
        return eVar;
    }

    @Override // h.b
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void c(g.d dVar, String str, m.a aVar, a aVar2) {
    }
}
