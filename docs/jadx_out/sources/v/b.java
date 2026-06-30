package v;

import f0.m;
import f0.t;
import g.d;
import h.f;

/* JADX INFO: loaded from: classes.dex */
public class b extends h.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected f0.a f12337b;

    public static class a extends g.b {
    }

    public b(f fVar) {
        super(fVar);
        this.f12337b = new f0.a();
    }

    @Override // h.a
    public /* bridge */ /* synthetic */ f0.a a(String str, m.a aVar, g.b bVar) {
        h.c.a(bVar);
        return e(str, aVar, null);
    }

    @Override // h.b
    public /* bridge */ /* synthetic */ void c(d dVar, String str, m.a aVar, g.b bVar) {
        h.c.a(bVar);
        f(dVar, str, aVar, null);
    }

    @Override // h.b
    public /* bridge */ /* synthetic */ Object d(d dVar, String str, m.a aVar, g.b bVar) {
        h.c.a(bVar);
        g(dVar, str, aVar, null);
        return null;
    }

    public f0.a e(String str, m.a aVar, a aVar2) {
        h.c.a(new m().d(c.class, aVar));
        synchronized (this.f12337b) {
            t.b bVar = new t.b();
            bVar.f8020a = str;
            bVar.f8021b = null;
            this.f12337b.a(bVar);
            throw null;
        }
    }

    public v.a g(d dVar, String str, m.a aVar, a aVar2) {
        synchronized (this.f12337b) {
            int i7 = 0;
            while (true) {
                try {
                    f0.a aVar3 = this.f12337b;
                    if (i7 >= aVar3.f7834b) {
                        break;
                    }
                    t.b bVar = (t.b) aVar3.get(i7);
                    if (((String) bVar.f8020a).equals(str)) {
                        h.c.a(bVar.f8021b);
                        this.f12337b.g(i7);
                        break;
                    }
                    i7++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw null;
    }

    public void f(d dVar, String str, m.a aVar, a aVar2) {
    }
}
