package e1;

import java.util.ArrayList;
import java.util.List;
import l0.k;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f7721a = new ArrayList();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f7722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class f7723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final k f7724c;

        public a(Class cls, Class cls2, k kVar) {
            this.f7722a = cls;
            this.f7723b = cls2;
            this.f7724c = kVar;
        }

        public boolean a(Class cls, Class cls2) {
            return this.f7722a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f7723b);
        }
    }

    public synchronized void a(k kVar, Class cls, Class cls2) {
        this.f7721a.add(new a(cls, cls2, kVar));
    }

    public synchronized List b(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (a aVar : this.f7721a) {
            if (aVar.a(cls, cls2)) {
                arrayList.add(aVar.f7724c);
            }
        }
        return arrayList;
    }

    public synchronized List c(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (a aVar : this.f7721a) {
            if (aVar.a(cls, cls2)) {
                arrayList.add(aVar.f7723b);
            }
        }
        return arrayList;
    }

    public synchronized void d(k kVar, Class cls, Class cls2) {
        this.f7721a.add(0, new a(cls, cls2, kVar));
    }
}
