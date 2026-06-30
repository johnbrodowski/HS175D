package t0;

import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f10699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f10700b;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f10701a = new HashMap();

        /* JADX INFO: renamed from: t0.o$a$a, reason: collision with other inner class name */
        private static class C0137a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final List f10702a;

            public C0137a(List list) {
                this.f10702a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f10701a.clear();
        }

        public List b(Class cls) {
            C0137a c0137a = (C0137a) this.f10701a.get(cls);
            if (c0137a == null) {
                return null;
            }
            return c0137a.f10702a;
        }

        public void c(Class cls, List list) {
            if (((C0137a) this.f10701a.put(cls, new C0137a(list))) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public o(Pools.Pool pool) {
        this(new q(pool));
    }

    private static Class b(Object obj) {
        return obj.getClass();
    }

    private List e(Class cls) {
        List listB = this.f10700b.b(cls);
        if (listB != null) {
            return listB;
        }
        List listUnmodifiableList = Collections.unmodifiableList(this.f10699a.c(cls));
        this.f10700b.c(cls, listUnmodifiableList);
        return listUnmodifiableList;
    }

    public synchronized void a(Class cls, Class cls2, n nVar) {
        this.f10699a.b(cls, cls2, nVar);
        this.f10700b.a();
    }

    public synchronized List c(Class cls) {
        return this.f10699a.g(cls);
    }

    public synchronized List d(Object obj) {
        ArrayList arrayList;
        List listE = e(b(obj));
        int size = listE.size();
        arrayList = new ArrayList(size);
        for (int i7 = 0; i7 < size; i7++) {
            m mVar = (m) listE.get(i7);
            if (mVar.b(obj)) {
                arrayList.add(mVar);
            }
        }
        return arrayList;
    }

    o(q qVar) {
        this.f10700b = new a();
        this.f10699a = qVar;
    }
}
