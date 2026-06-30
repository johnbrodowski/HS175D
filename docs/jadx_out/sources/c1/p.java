package c1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f428a = Collections.newSetFromMap(new WeakHashMap());

    @Override // c1.i
    public void a() {
        Iterator it = j1.i.h(this.f428a).iterator();
        while (it.hasNext()) {
            ((g1.h) it.next()).a();
        }
    }

    public void j() {
        this.f428a.clear();
    }

    public List k() {
        return new ArrayList(this.f428a);
    }

    public void l(g1.h hVar) {
        this.f428a.add(hVar);
    }

    public void m(g1.h hVar) {
        this.f428a.remove(hVar);
    }

    @Override // c1.i
    public void onStart() {
        Iterator it = j1.i.h(this.f428a).iterator();
        while (it.hasNext()) {
            ((g1.h) it.next()).onStart();
        }
    }

    @Override // c1.i
    public void onStop() {
        Iterator it = j1.i.h(this.f428a).iterator();
        while (it.hasNext()) {
            ((g1.h) it.next()).onStop();
        }
    }
}
