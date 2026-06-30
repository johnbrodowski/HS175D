package c1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f418a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f419b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f420c;

    public boolean a(f1.a aVar) {
        boolean z7 = aVar != null && (this.f418a.remove(aVar) || this.f419b.remove(aVar));
        if (z7) {
            aVar.clear();
            aVar.recycle();
        }
        return z7;
    }

    public void b() {
        Iterator it = j1.i.h(this.f418a).iterator();
        while (it.hasNext()) {
            a((f1.a) it.next());
        }
        this.f419b.clear();
    }

    public void c() {
        this.f420c = true;
        for (f1.a aVar : j1.i.h(this.f418a)) {
            if (aVar.isRunning()) {
                aVar.pause();
                this.f419b.add(aVar);
            }
        }
    }

    public void d() {
        for (f1.a aVar : j1.i.h(this.f418a)) {
            if (!aVar.g() && !aVar.isCancelled()) {
                aVar.pause();
                if (this.f420c) {
                    this.f419b.add(aVar);
                } else {
                    aVar.a();
                }
            }
        }
    }

    public void e() {
        this.f420c = false;
        for (f1.a aVar : j1.i.h(this.f418a)) {
            if (!aVar.g() && !aVar.isCancelled() && !aVar.isRunning()) {
                aVar.a();
            }
        }
        this.f419b.clear();
    }

    public void f(f1.a aVar) {
        this.f418a.add(aVar);
        if (this.f420c) {
            this.f419b.add(aVar);
        } else {
            aVar.a();
        }
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f418a.size() + ", isPaused=" + this.f420c + "}";
    }
}
