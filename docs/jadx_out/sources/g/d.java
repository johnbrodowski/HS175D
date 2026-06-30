package g;

import f0.f;
import f0.i0;
import f0.j;
import f0.k0;
import f0.q;
import f0.s;
import f0.t;
import f0.u;
import g.b;
import h.i;
import h.k;
import h.m;
import h.n;
import h.p;
import java.util.Iterator;
import java.util.Stack;
import n.l;
import o.g;

/* JADX INFO: loaded from: classes.dex */
public class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final t f8200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final t f8201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final t f8202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final u f8203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final t f8204e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final f0.a f8205f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final g0.a f8206g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Stack f8207h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f8208i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f8209j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f8210k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final h.f f8211l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    q f8212m;

    public d(h.f fVar) {
        this(fVar, true);
    }

    private boolean C() {
        b.a aVar;
        c cVar = (c) this.f8207h.peek();
        try {
            if (!cVar.f8199m) {
                if (!cVar.g()) {
                    return false;
                }
            }
        } catch (RuntimeException e8) {
            cVar.f8199m = true;
            z(cVar.f8188b, e8);
        }
        if (this.f8207h.size() == 1) {
            this.f8208i++;
            this.f8210k = 0;
        }
        this.f8207h.pop();
        if (cVar.f8199m) {
            return true;
        }
        a aVar2 = cVar.f8188b;
        e(aVar2.f8182a, aVar2.f8183b, cVar.b());
        a aVar3 = cVar.f8188b;
        b bVar = aVar3.f8184c;
        if (bVar != null && (aVar = bVar.f8186a) != null) {
            aVar.a(this, aVar3.f8182a, aVar3.f8183b);
        }
        long jA = i0.a();
        this.f8212m.a("Loaded: " + ((jA - cVar.f8191e) / 1000000.0f) + "ms " + cVar.f8188b);
        return true;
    }

    private void f(a aVar) {
        h.a aVarM = m(aVar.f8183b, aVar.f8182a);
        if (aVarM != null) {
            this.f8207h.push(new c(this, aVar, aVarM, this.f8206g));
            this.f8210k++;
        } else {
            throw new j("No loader for type: " + h0.b.d(aVar.f8183b));
        }
    }

    private void p(Throwable th) {
        this.f8212m.c("Error loading asset.", th);
        if (this.f8207h.isEmpty()) {
            throw new j(th);
        }
        c cVar = (c) this.f8207h.pop();
        a aVar = cVar.f8188b;
        if (cVar.f8193g && cVar.f8194h != null) {
            Iterator it = cVar.f8194h.iterator();
            while (it.hasNext()) {
                A(((a) it.next()).f8182a);
            }
        }
        this.f8207h.clear();
        throw new j(th);
    }

    private void q(String str) {
        f0.a<String> aVar = (f0.a) this.f8202c.d(str);
        if (aVar == null) {
            return;
        }
        for (String str2 : aVar) {
            ((e) ((t) this.f8200a.d((Class) this.f8201b.d(str2))).d(str2)).d();
            q(str2);
        }
    }

    private synchronized void s(String str, a aVar) {
        try {
            f0.a aVar2 = (f0.a) this.f8202c.d(str);
            if (aVar2 == null) {
                aVar2 = new f0.a();
                this.f8202c.l(str, aVar2);
            }
            aVar2.a(aVar.f8182a);
            if (t(aVar.f8182a)) {
                this.f8212m.a("Dependency already loaded: " + aVar);
                ((e) ((t) this.f8200a.d((Class) this.f8201b.d(aVar.f8182a))).d(aVar.f8182a)).d();
                q(aVar.f8182a);
            } else {
                this.f8212m.e("Loading dependency: " + aVar);
                f(aVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void v() {
        b.a aVar;
        a aVar2 = (a) this.f8205f.g(0);
        if (!t(aVar2.f8182a)) {
            this.f8212m.e("Loading: " + aVar2);
            f(aVar2);
            return;
        }
        this.f8212m.a("Already loaded: " + aVar2);
        ((e) ((t) this.f8200a.d((Class) this.f8201b.d(aVar2.f8182a))).d(aVar2.f8182a)).d();
        q(aVar2.f8182a);
        b bVar = aVar2.f8184c;
        if (bVar != null && (aVar = bVar.f8186a) != null) {
            aVar.a(this, aVar2.f8182a, aVar2.f8183b);
        }
        this.f8208i++;
    }

    public synchronized void A(String str) {
        if (this.f8207h.size() > 0) {
            c cVar = (c) this.f8207h.firstElement();
            if (cVar.f8188b.f8182a.equals(str)) {
                cVar.f8199m = true;
                this.f8212m.e("Unload (from tasks): " + str);
                return;
            }
        }
        int i7 = 0;
        while (true) {
            f0.a aVar = this.f8205f;
            if (i7 >= aVar.f7834b) {
                i7 = -1;
                break;
            } else if (((a) aVar.get(i7)).f8182a.equals(str)) {
                break;
            } else {
                i7++;
            }
        }
        if (i7 != -1) {
            this.f8209j--;
            this.f8205f.g(i7);
            this.f8212m.e("Unload (from queue): " + str);
            return;
        }
        Class cls = (Class) this.f8201b.d(str);
        if (cls == null) {
            throw new j("Asset not loaded: " + str);
        }
        e eVar = (e) ((t) this.f8200a.d(cls)).d(str);
        eVar.a();
        if (eVar.c() <= 0) {
            this.f8212m.e("Unload (dispose): " + str);
            if (eVar.b(Object.class) instanceof f) {
                ((f) eVar.b(Object.class)).dispose();
            }
            this.f8201b.o(str);
            ((t) this.f8200a.d(cls)).o(str);
        } else {
            this.f8212m.e("Unload (decrement): " + str);
        }
        f0.a<String> aVar2 = (f0.a) this.f8202c.d(str);
        if (aVar2 != null) {
            for (String str2 : aVar2) {
                if (t(str2)) {
                    A(str2);
                }
            }
        }
        if (eVar.c() <= 0) {
            this.f8202c.o(str);
        }
    }

    public synchronized boolean B() {
        boolean z7 = false;
        try {
            if (this.f8207h.size() == 0) {
                while (this.f8205f.f7834b != 0 && this.f8207h.size() == 0) {
                    v();
                }
                if (this.f8207h.size() == 0) {
                    return true;
                }
            }
            if (C() && this.f8205f.f7834b == 0) {
                if (this.f8207h.size() == 0) {
                    z7 = true;
                }
            }
            return z7;
        } catch (Throwable th) {
            p(th);
            return this.f8205f.f7834b == 0;
        }
    }

    @Override // f0.f
    public synchronized void dispose() {
        this.f8212m.a("Disposing.");
        g();
        this.f8206g.dispose();
    }

    protected void e(String str, Class cls, Object obj) {
        this.f8201b.l(str, cls);
        t tVar = (t) this.f8200a.d(cls);
        if (tVar == null) {
            tVar = new t();
            this.f8200a.l(cls, tVar);
        }
        tVar.l(str, new e(obj));
    }

    public synchronized void g() {
        try {
            this.f8205f.clear();
            while (!B()) {
            }
            s sVar = new s();
            while (this.f8201b.f8002a > 0) {
                sVar.clear();
                f0.a<String> aVarD = this.f8201b.j().d();
                Iterator it = aVarD.iterator();
                while (it.hasNext()) {
                    sVar.j((String) it.next(), 0);
                }
                Iterator it2 = aVarD.iterator();
                while (it2.hasNext()) {
                    f0.a<String> aVar = (f0.a) this.f8202c.d((String) it2.next());
                    if (aVar != null) {
                        for (String str : aVar) {
                            sVar.j(str, sVar.d(str, 0) + 1);
                        }
                    }
                }
                for (String str2 : aVarD) {
                    if (sVar.d(str2, 0) == 0) {
                        A(str2);
                    }
                }
            }
            this.f8200a.clear();
            this.f8201b.clear();
            this.f8202c.clear();
            this.f8208i = 0;
            this.f8209j = 0;
            this.f8210k = 0;
            this.f8205f.clear();
            this.f8207h.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void h() {
        this.f8212m.a("Waiting for loading to complete...");
        while (!B()) {
            g0.d.a();
        }
        this.f8212m.a("Loading complete.");
    }

    public synchronized Object i(String str) {
        Object objB;
        try {
            Class cls = (Class) this.f8201b.d(str);
            if (cls == null) {
                throw new j("Asset not loaded: " + str);
            }
            t tVar = (t) this.f8200a.d(cls);
            if (tVar == null) {
                throw new j("Asset not loaded: " + str);
            }
            e eVar = (e) tVar.d(str);
            if (eVar == null) {
                throw new j("Asset not loaded: " + str);
            }
            objB = eVar.b(cls);
            if (objB == null) {
                throw new j("Asset not loaded: " + str);
            }
        } catch (Throwable th) {
            throw th;
        }
        return objB;
    }

    public synchronized Object j(String str, Class cls) {
        Object objB;
        try {
            t tVar = (t) this.f8200a.d(cls);
            if (tVar == null) {
                throw new j("Asset not loaded: " + str);
            }
            e eVar = (e) tVar.d(str);
            if (eVar == null) {
                throw new j("Asset not loaded: " + str);
            }
            objB = eVar.b(cls);
            if (objB == null) {
                throw new j("Asset not loaded: " + str);
            }
        } catch (Throwable th) {
            throw th;
        }
        return objB;
    }

    public synchronized String k(Object obj) {
        t.c it = this.f8200a.j().iterator();
        while (it.hasNext()) {
            t tVar = (t) this.f8200a.d((Class) it.next());
            t.c it2 = tVar.j().iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                Object objB = ((e) tVar.d(str)).b(Object.class);
                if (objB == obj || obj.equals(objB)) {
                    return str;
                }
            }
        }
        return null;
    }

    public synchronized f0.a l(String str) {
        return (f0.a) this.f8202c.d(str);
    }

    public h.a m(Class cls, String str) {
        t tVar = (t) this.f8204e.d(cls);
        h.a aVar = null;
        if (tVar != null && tVar.f8002a >= 1) {
            if (str == null) {
                return (h.a) tVar.d("");
            }
            t.a it = tVar.c().iterator();
            int length = -1;
            while (it.hasNext()) {
                t.b bVar = (t.b) it.next();
                if (((String) bVar.f8020a).length() > length && str.endsWith((String) bVar.f8020a)) {
                    aVar = (h.a) bVar.f8021b;
                    length = ((String) bVar.f8020a).length();
                }
            }
        }
        return aVar;
    }

    public q n() {
        return this.f8212m;
    }

    public synchronized int o(String str) {
        Class cls;
        cls = (Class) this.f8201b.d(str);
        if (cls == null) {
            throw new j("Asset not loaded: " + str);
        }
        return ((e) ((t) this.f8200a.d(cls)).d(str)).c();
    }

    synchronized void r(String str, f0.a aVar) {
        try {
            u uVar = this.f8203d;
            Iterator it = aVar.iterator();
            while (it.hasNext()) {
                a aVar2 = (a) it.next();
                if (!uVar.contains(aVar2.f8182a)) {
                    uVar.add(aVar2.f8182a);
                    s(str, aVar2);
                }
            }
            uVar.c(32);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean t(String str) {
        if (str == null) {
            return false;
        }
        return this.f8201b.a(str);
    }

    public synchronized void u(String str, Class cls, b bVar) {
        try {
            if (m(cls, str) == null) {
                throw new j("No loader for type: " + h0.b.d(cls));
            }
            if (this.f8205f.f7834b == 0) {
                this.f8208i = 0;
                this.f8209j = 0;
                this.f8210k = 0;
            }
            int i7 = 0;
            while (true) {
                f0.a aVar = this.f8205f;
                if (i7 < aVar.f7834b) {
                    a aVar2 = (a) aVar.get(i7);
                    if (aVar2.f8182a.equals(str) && !aVar2.f8183b.equals(cls)) {
                        throw new j("Asset with name '" + str + "' already in preload queue, but has different type (expected: " + h0.b.d(cls) + ", found: " + h0.b.d(aVar2.f8183b) + ")");
                    }
                    i7++;
                } else {
                    for (int i8 = 0; i8 < this.f8207h.size(); i8++) {
                        a aVar3 = ((c) this.f8207h.get(i8)).f8188b;
                        if (aVar3.f8182a.equals(str) && !aVar3.f8183b.equals(cls)) {
                            throw new j("Asset with name '" + str + "' already in task list, but has different type (expected: " + h0.b.d(cls) + ", found: " + h0.b.d(aVar3.f8183b) + ")");
                        }
                    }
                    Class cls2 = (Class) this.f8201b.d(str);
                    if (cls2 != null && !cls2.equals(cls)) {
                        throw new j("Asset with name '" + str + "' already loaded, but has different type (expected: " + h0.b.d(cls) + ", found: " + h0.b.d(cls2) + ")");
                    }
                    this.f8209j++;
                    a aVar4 = new a(str, cls, bVar);
                    this.f8205f.a(aVar4);
                    this.f8212m.a("Queued: " + aVar4);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void w(Class cls, h.a aVar) {
        x(cls, null, aVar);
    }

    public synchronized void x(Class cls, String str, h.a aVar) {
        try {
            if (cls == null) {
                throw new IllegalArgumentException("type cannot be null.");
            }
            if (aVar == null) {
                throw new IllegalArgumentException("loader cannot be null.");
            }
            this.f8212m.a("Loader set: " + h0.b.d(cls) + " -> " + h0.b.d(aVar.getClass()));
            t tVar = (t) this.f8204e.d(cls);
            if (tVar == null) {
                t tVar2 = this.f8204e;
                t tVar3 = new t();
                tVar2.l(cls, tVar3);
                tVar = tVar3;
            }
            if (str == null) {
                str = "";
            }
            tVar.l(str, aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void y(String str, int i7) {
        Class cls = (Class) this.f8201b.d(str);
        if (cls == null) {
            throw new j("Asset not loaded: " + str);
        }
        ((e) ((t) this.f8200a.d(cls)).d(str)).e(i7);
    }

    public d(h.f fVar, boolean z7) {
        this.f8200a = new t();
        this.f8201b = new t();
        this.f8202c = new t();
        this.f8203d = new u();
        this.f8204e = new t();
        this.f8205f = new f0.a();
        this.f8207h = new Stack();
        this.f8208i = 0;
        this.f8209j = 0;
        this.f8210k = 0;
        this.f8212m = new q("AssetManager", 0);
        this.f8211l = fVar;
        if (z7) {
            w(o.a.class, new h.d(fVar));
            w(j.a.class, new i(fVar));
            w(n.j.class, new k(fVar));
            w(j.b.class, new n(fVar));
            w(o.i.class, new p(fVar));
            w(l.class, new h.q(fVar));
            w(d0.j.class, new m(fVar));
            w(o.d.class, new h.j(fVar));
            w(v.a.class, new v.b(fVar));
            w(o.f.class, new g(fVar));
            w(f0.k.class, new h.g(fVar));
            x(p.e.class, ".g3dj", new s.a(new f0.n(), fVar));
            x(p.e.class, ".g3db", new s.a(new k0(), fVar));
            x(p.e.class, ".obj", new s.c(fVar));
            w(y.g.class, new h.l(fVar));
            w(n.c.class, new h.e(fVar));
        }
        this.f8206g = new g0.a(1, "AssetManager");
    }

    protected void z(a aVar, RuntimeException runtimeException) {
        throw runtimeException;
    }
}
