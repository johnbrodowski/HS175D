package b1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f222a = new ArrayList();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final d f225c;

        a(Class cls, Class cls2, d dVar) {
            this.f223a = cls;
            this.f224b = cls2;
            this.f225c = dVar;
        }

        public boolean a(Class cls, Class cls2) {
            return this.f223a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f224b);
        }
    }

    public synchronized d a(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return f.b();
        }
        for (a aVar : this.f222a) {
            if (aVar.a(cls, cls2)) {
                return aVar.f225c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public synchronized List b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        Iterator it = this.f222a.iterator();
        while (it.hasNext()) {
            if (((a) it.next()).a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    public synchronized void c(Class cls, Class cls2, d dVar) {
        this.f222a.add(new a(cls, cls2, dVar));
    }
}
