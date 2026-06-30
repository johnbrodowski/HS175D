package n;

import g.b;
import h.e;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c extends g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static g.d f9106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Map f9107k = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected d f9108i;

    class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9109a;

        a(int i7) {
            this.f9109a = i7;
        }

        @Override // g.b.a
        public void a(g.d dVar, String str, Class cls) {
            dVar.y(str, this.f9109a);
        }
    }

    public c(d dVar) {
        super(34067);
        this.f9108i = dVar;
        y(dVar);
    }

    public static void t(f.a aVar) {
        f9107k.remove(aVar);
    }

    public static String v() {
        StringBuilder sb = new StringBuilder();
        sb.append("Managed cubemap/app: { ");
        Iterator it = f9107k.keySet().iterator();
        while (it.hasNext()) {
            sb.append(((f0.a) f9107k.get((f.a) it.next())).f7834b);
            sb.append(" ");
        }
        sb.append("}");
        return sb.toString();
    }

    public static void w(f.a aVar) {
        f0.a aVar2 = (f0.a) f9107k.get(aVar);
        if (aVar2 == null) {
            return;
        }
        g.d dVar = f9106j;
        if (dVar == null) {
            for (int i7 = 0; i7 < aVar2.f7834b; i7++) {
                ((c) aVar2.get(i7)).z();
            }
            return;
        }
        dVar.h();
        f0.a<c> aVar3 = new f0.a(aVar2);
        for (c cVar : aVar3) {
            String strK = f9106j.k(cVar);
            if (strK == null) {
                cVar.z();
            } else {
                int iO = f9106j.o(strK);
                f9106j.y(strK, 0);
                cVar.f9112b = 0;
                e.b bVar = new e.b();
                bVar.f8286d = cVar.u();
                bVar.f8287e = cVar.i();
                bVar.f8288f = cVar.g();
                bVar.f8289g = cVar.k();
                bVar.f8290h = cVar.l();
                bVar.f8285c = cVar;
                bVar.f8186a = new a(iO);
                f9106j.A(strK);
                cVar.f9112b = f.f.f7822f.r();
                f9106j.u(strK, c.class, bVar);
            }
        }
        aVar2.clear();
        aVar2.b(aVar3);
    }

    @Override // f0.f
    public void dispose() {
        if (this.f9112b == 0) {
            return;
        }
        f();
        if (this.f9108i.b()) {
            Map map = f9107k;
            if (map.get(f.f.f7817a) != null) {
                ((f0.a) map.get(f.f.f7817a)).h(this, true);
            }
        }
    }

    public d u() {
        return this.f9108i;
    }

    public boolean x() {
        return this.f9108i.b();
    }

    public void y(d dVar) {
        if (!dVar.d()) {
            dVar.prepare();
        }
        e();
        p(this.f9113c, this.f9114d, true);
        q(this.f9115e, this.f9116f, true);
        o(this.f9117g, true);
        dVar.e();
        f.f.f7822f.i(this.f9111a, 0);
    }

    protected void z() {
        if (!x()) {
            throw new f0.j("Tried to reload an unmanaged Cubemap");
        }
        this.f9112b = f.f.f7822f.r();
        y(this.f9108i);
    }
}
