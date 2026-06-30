package n;

import g.b;
import h.q;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import n.j;
import n.n;

/* JADX INFO: loaded from: classes.dex */
public class l extends g {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static g.d f9148j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Map f9149k = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    n f9150i;

    class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f9151a;

        a(int i7) {
            this.f9151a = i7;
        }

        @Override // g.b.a
        public void a(g.d dVar, String str, Class cls) {
            dVar.y(str, this.f9151a);
        }
    }

    public enum b {
        Nearest(9728),
        Linear(9729),
        MipMap(9987),
        MipMapNearestNearest(9984),
        MipMapLinearNearest(9985),
        MipMapNearestLinear(9986),
        MipMapLinearLinear(9987);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f9160a;

        b(int i7) {
            this.f9160a = i7;
        }

        public int b() {
            return this.f9160a;
        }

        public boolean c() {
            int i7 = this.f9160a;
            return (i7 == 9728 || i7 == 9729) ? false : true;
        }
    }

    public enum c {
        MirroredRepeat(33648),
        ClampToEdge(33071),
        Repeat(10497);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f9165a;

        c(int i7) {
            this.f9165a = i7;
        }

        public int b() {
            return this.f9165a;
        }
    }

    public l(m.a aVar, boolean z7) {
        this(aVar, (j.c) null, z7);
    }

    private static void t(f.a aVar, l lVar) {
        Map map = f9149k;
        f0.a aVar2 = (f0.a) map.get(aVar);
        if (aVar2 == null) {
            aVar2 = new f0.a();
        }
        aVar2.a(lVar);
        map.put(aVar, aVar2);
    }

    public static void u(f.a aVar) {
        f9149k.remove(aVar);
    }

    public static String w() {
        StringBuilder sb = new StringBuilder();
        sb.append("Managed textures/app: { ");
        Iterator it = f9149k.keySet().iterator();
        while (it.hasNext()) {
            sb.append(((f0.a) f9149k.get((f.a) it.next())).f7834b);
            sb.append(" ");
        }
        sb.append("}");
        return sb.toString();
    }

    public static void z(f.a aVar) {
        f0.a aVar2 = (f0.a) f9149k.get(aVar);
        if (aVar2 == null) {
            return;
        }
        g.d dVar = f9148j;
        if (dVar == null) {
            for (int i7 = 0; i7 < aVar2.f7834b; i7++) {
                ((l) aVar2.get(i7)).C();
            }
            return;
        }
        dVar.h();
        f0.a<l> aVar3 = new f0.a(aVar2);
        for (l lVar : aVar3) {
            String strK = f9148j.k(lVar);
            if (strK == null) {
                lVar.C();
            } else {
                int iO = f9148j.o(strK);
                f9148j.y(strK, 0);
                lVar.f9112b = 0;
                q.b bVar = new q.b();
                bVar.f8308e = lVar.x();
                bVar.f8309f = lVar.i();
                bVar.f8310g = lVar.g();
                bVar.f8311h = lVar.k();
                bVar.f8312i = lVar.l();
                bVar.f8306c = lVar.f9150i.i();
                bVar.f8307d = lVar;
                bVar.f8186a = new a(iO);
                f9148j.A(strK);
                lVar.f9112b = f.f.f7822f.r();
                f9148j.u(strK, l.class, bVar);
            }
        }
        aVar2.clear();
        aVar2.b(aVar3);
    }

    public boolean A() {
        return this.f9150i.b();
    }

    public void B(n nVar) {
        if (this.f9150i != null && nVar.b() != this.f9150i.b()) {
            throw new f0.j("New data must have the same managed status as the old data");
        }
        this.f9150i = nVar;
        if (!nVar.d()) {
            nVar.prepare();
        }
        e();
        g.r(3553, nVar);
        p(this.f9113c, this.f9114d, true);
        q(this.f9115e, this.f9116f, true);
        o(this.f9117g, true);
        f.f.f7822f.i(this.f9111a, 0);
    }

    protected void C() {
        if (!A()) {
            throw new f0.j("Tried to reload unmanaged Texture");
        }
        this.f9112b = f.f.f7822f.r();
        B(this.f9150i);
    }

    @Override // f0.f
    public void dispose() {
        if (this.f9112b == 0) {
            return;
        }
        f();
        if (this.f9150i.b()) {
            Map map = f9149k;
            if (map.get(f.f.f7817a) != null) {
                ((f0.a) map.get(f.f.f7817a)).h(this, true);
            }
        }
    }

    public String toString() {
        n nVar = this.f9150i;
        return nVar instanceof y.a ? nVar.toString() : super.toString();
    }

    public int v() {
        return this.f9150i.getHeight();
    }

    public n x() {
        return this.f9150i;
    }

    public int y() {
        return this.f9150i.a();
    }

    public l(m.a aVar, j.c cVar, boolean z7) {
        this(n.a.a(aVar, cVar, z7));
    }

    public l(n nVar) {
        this(3553, f.f.f7822f.r(), nVar);
    }

    protected l(int i7, int i8, n nVar) {
        super(i7, i8);
        B(nVar);
        if (nVar.b()) {
            t(f.f.f7817a, this);
        }
    }
}
