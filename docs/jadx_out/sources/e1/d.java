package e1;

import androidx.collection.ArrayMap;
import j1.g;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f7719a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayMap f7720b = new ArrayMap();

    public List a(Class cls, Class cls2) {
        List list;
        g gVar = (g) this.f7719a.getAndSet(null);
        if (gVar == null) {
            gVar = new g(cls, cls2);
        } else {
            gVar.a(cls, cls2);
        }
        synchronized (this.f7720b) {
            list = (List) this.f7720b.get(gVar);
        }
        this.f7719a.set(gVar);
        return list;
    }

    public void b(Class cls, Class cls2, List list) {
        synchronized (this.f7720b) {
            this.f7720b.put(new g(cls, cls2), list);
        }
    }
}
