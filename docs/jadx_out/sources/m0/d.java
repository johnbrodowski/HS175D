package m0;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import m0.c;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c.a f8935b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f8936a = new HashMap();

    static class a implements c.a {
        a() {
        }

        @Override // m0.c.a
        public Class a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // m0.c.a
        public c b(Object obj) {
            return new b(obj);
        }
    }

    public synchronized c a(Object obj) {
        c.a aVar;
        try {
            j1.h.d(obj);
            aVar = (c.a) this.f8936a.get(obj.getClass());
            if (aVar == null) {
                Iterator it = this.f8936a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    c.a aVar2 = (c.a) it.next();
                    if (aVar2.a().isAssignableFrom(obj.getClass())) {
                        aVar = aVar2;
                        break;
                    }
                }
            }
            if (aVar == null) {
                aVar = f8935b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar.b(obj);
    }

    public synchronized void b(c.a aVar) {
        this.f8936a.put(aVar.a(), aVar);
    }

    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f8937a;

        public b(Object obj) {
            this.f8937a = obj;
        }

        @Override // m0.c
        public Object a() {
            return this.f8937a;
        }

        @Override // m0.c
        public void b() {
        }
    }
}
