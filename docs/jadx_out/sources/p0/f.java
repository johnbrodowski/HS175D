package p0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9997a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f9998b = new HashMap();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Object f9999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f10000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        a f10001c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        a f10002d;

        public a() {
            this(null);
        }

        public void a(Object obj) {
            if (this.f10000b == null) {
                this.f10000b = new ArrayList();
            }
            this.f10000b.add(obj);
        }

        public Object b() {
            int iC = c();
            if (iC > 0) {
                return this.f10000b.remove(iC - 1);
            }
            return null;
        }

        public int c() {
            List list = this.f10000b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public a(Object obj) {
            this.f10002d = this;
            this.f10001c = this;
            this.f9999a = obj;
        }
    }

    f() {
    }

    private void b(a aVar) {
        e(aVar);
        a aVar2 = this.f9997a;
        aVar.f10002d = aVar2;
        aVar.f10001c = aVar2.f10001c;
        g(aVar);
    }

    private void c(a aVar) {
        e(aVar);
        a aVar2 = this.f9997a;
        aVar.f10002d = aVar2.f10002d;
        aVar.f10001c = aVar2;
        g(aVar);
    }

    private static void e(a aVar) {
        a aVar2 = aVar.f10002d;
        aVar2.f10001c = aVar.f10001c;
        aVar.f10001c.f10002d = aVar2;
    }

    private static void g(a aVar) {
        aVar.f10001c.f10002d = aVar;
        aVar.f10002d.f10001c = aVar;
    }

    public Object a(k kVar) {
        a aVar = (a) this.f9998b.get(kVar);
        if (aVar == null) {
            aVar = new a(kVar);
            this.f9998b.put(kVar, aVar);
        } else {
            kVar.a();
        }
        b(aVar);
        return aVar.b();
    }

    public void d(k kVar, Object obj) {
        a aVar = (a) this.f9998b.get(kVar);
        if (aVar == null) {
            aVar = new a(kVar);
            c(aVar);
            this.f9998b.put(kVar, aVar);
        } else {
            kVar.a();
        }
        aVar.a(obj);
    }

    public Object f() {
        for (a aVar = this.f9997a.f10002d; !aVar.equals(this.f9997a); aVar = aVar.f10002d) {
            Object objB = aVar.b();
            if (objB != null) {
                return objB;
            }
            e(aVar);
            this.f9998b.remove(aVar.f9999a);
            ((k) aVar.f9999a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        a aVar = this.f9997a.f10001c;
        boolean z7 = false;
        while (!aVar.equals(this.f9997a)) {
            sb.append('{');
            sb.append(aVar.f9999a);
            sb.append(':');
            sb.append(aVar.c());
            sb.append("}, ");
            aVar = aVar.f10001c;
            z7 = true;
        }
        if (z7) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
