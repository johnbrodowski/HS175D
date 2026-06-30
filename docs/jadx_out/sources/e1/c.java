package e1;

import androidx.collection.ArrayMap;
import j1.g;
import java.util.concurrent.atomic.AtomicReference;
import o0.q;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayMap f7717a = new ArrayMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f7718b = new AtomicReference();

    private g c(Class cls, Class cls2, Class cls3) {
        g gVar = (g) this.f7718b.getAndSet(null);
        if (gVar == null) {
            gVar = new g();
        }
        gVar.b(cls, cls2, cls3);
        return gVar;
    }

    public boolean a(Class cls, Class cls2, Class cls3) {
        boolean zContainsKey;
        g gVarC = c(cls, cls2, cls3);
        synchronized (this.f7717a) {
            zContainsKey = this.f7717a.containsKey(gVarC);
        }
        this.f7718b.set(gVarC);
        return zContainsKey;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public q b(Class cls, Class cls2, Class cls3) {
        q qVar;
        g gVarC = c(cls, cls2, cls3);
        synchronized (this.f7717a) {
            qVar = (q) this.f7717a.get(gVarC);
        }
        this.f7718b.set(gVarC);
        return qVar;
    }

    public void d(Class cls, Class cls2, Class cls3, q qVar) {
        synchronized (this.f7717a) {
            this.f7717a.put(new g(cls, cls2, cls3), qVar);
        }
    }
}
