package t0;

import androidx.core.util.Pools;
import i0.h;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final c f10711e = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final m f10712f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f10714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f10715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Pools.Pool f10716d;

    private static class a implements m {
        a() {
        }

        @Override // t0.m
        public m.a a(Object obj, int i7, int i8, l0.j jVar) {
            return null;
        }

        @Override // t0.m
        public boolean b(Object obj) {
            return false;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f10717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f10718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final n f10719c;

        public b(Class cls, Class cls2, n nVar) {
            this.f10717a = cls;
            this.f10718b = cls2;
            this.f10719c = nVar;
        }

        public boolean a(Class cls) {
            return this.f10717a.isAssignableFrom(cls);
        }

        public boolean b(Class cls, Class cls2) {
            return a(cls) && this.f10718b.isAssignableFrom(cls2);
        }
    }

    static class c {
        c() {
        }

        public p a(List list, Pools.Pool pool) {
            return new p(list, pool);
        }
    }

    public q(Pools.Pool pool) {
        this(pool, f10711e);
    }

    private void a(Class cls, Class cls2, n nVar, boolean z7) {
        b bVar = new b(cls, cls2, nVar);
        List list = this.f10713a;
        list.add(z7 ? list.size() : 0, bVar);
    }

    private m e(b bVar) {
        return (m) j1.h.d(bVar.f10719c.b(this));
    }

    private static m f() {
        return f10712f;
    }

    synchronized void b(Class cls, Class cls2, n nVar) {
        a(cls, cls2, nVar, true);
    }

    synchronized List c(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b bVar : this.f10713a) {
                if (!this.f10715c.contains(bVar) && bVar.a(cls)) {
                    this.f10715c.add(bVar);
                    arrayList.add(e(bVar));
                    this.f10715c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f10715c.clear();
            throw th;
        }
        return arrayList;
    }

    public synchronized m d(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z7 = false;
            for (b bVar : this.f10713a) {
                if (this.f10715c.contains(bVar)) {
                    z7 = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f10715c.add(bVar);
                    arrayList.add(e(bVar));
                    this.f10715c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f10714b.a(arrayList, this.f10716d);
            }
            if (arrayList.size() == 1) {
                return (m) arrayList.get(0);
            }
            if (!z7) {
                throw new h.c(cls, cls2);
            }
            return f();
        } catch (Throwable th) {
            this.f10715c.clear();
            throw th;
        }
    }

    synchronized List g(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b bVar : this.f10713a) {
            if (!arrayList.contains(bVar.f10718b) && bVar.a(cls)) {
                arrayList.add(bVar.f10718b);
            }
        }
        return arrayList;
    }

    q(Pools.Pool pool, c cVar) {
        this.f10713a = new ArrayList();
        this.f10715c = new HashSet();
        this.f10716d = pool;
        this.f10714b = cVar;
    }
}
