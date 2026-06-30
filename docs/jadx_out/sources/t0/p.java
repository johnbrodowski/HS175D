package t0;

import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import m0.b;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
class p implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool f10704b;

    static class a implements m0.b, b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f10705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Pools.Pool f10706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f10707c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private i0.g f10708d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private b.a f10709e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f10710f;

        a(List list, Pools.Pool pool) {
            this.f10706b = pool;
            j1.h.c(list);
            this.f10705a = list;
            this.f10707c = 0;
        }

        private void g() {
            if (this.f10707c >= this.f10705a.size() - 1) {
                this.f10709e.c(new o0.o("Fetch failed", new ArrayList(this.f10710f)));
            } else {
                this.f10707c++;
                d(this.f10708d, this.f10709e);
            }
        }

        @Override // m0.b
        public Class a() {
            return ((m0.b) this.f10705a.get(0)).a();
        }

        @Override // m0.b
        public void b() {
            this.f10706b.release(this.f10710f);
            this.f10710f = null;
            Iterator it = this.f10705a.iterator();
            while (it.hasNext()) {
                ((m0.b) it.next()).b();
            }
        }

        @Override // m0.b.a
        public void c(Exception exc) {
            this.f10710f.add(exc);
            g();
        }

        @Override // m0.b
        public void cancel() {
            Iterator it = this.f10705a.iterator();
            while (it.hasNext()) {
                ((m0.b) it.next()).cancel();
            }
        }

        @Override // m0.b
        public void d(i0.g gVar, b.a aVar) {
            this.f10708d = gVar;
            this.f10709e = aVar;
            this.f10710f = (List) this.f10706b.acquire();
            ((m0.b) this.f10705a.get(this.f10707c)).d(gVar, this);
        }

        @Override // m0.b.a
        public void e(Object obj) {
            if (obj != null) {
                this.f10709e.e(obj);
            } else {
                g();
            }
        }

        @Override // m0.b
        public l0.a f() {
            return ((m0.b) this.f10705a.get(0)).f();
        }
    }

    p(List list, Pools.Pool pool) {
        this.f10703a = list;
        this.f10704b = pool;
    }

    @Override // t0.m
    public m.a a(Object obj, int i7, int i8, l0.j jVar) {
        m.a aVarA;
        int size = this.f10703a.size();
        ArrayList arrayList = new ArrayList(size);
        l0.h hVar = null;
        for (int i9 = 0; i9 < size; i9++) {
            m mVar = (m) this.f10703a.get(i9);
            if (mVar.b(obj) && (aVarA = mVar.a(obj, i7, i8, jVar)) != null) {
                hVar = aVarA.f10696a;
                arrayList.add(aVarA.f10698c);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new m.a(hVar, new a(arrayList, this.f10704b));
    }

    @Override // t0.m
    public boolean b(Object obj) {
        Iterator it = this.f10703a.iterator();
        while (it.hasNext()) {
            if (((m) it.next()).b(obj)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MultiModelLoader{modelLoaders=");
        List list = this.f10703a;
        sb.append(Arrays.toString(list.toArray(new m[list.size()])));
        sb.append('}');
        return sb.toString();
    }
}
