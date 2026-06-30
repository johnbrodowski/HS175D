package c1;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f393a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f395c;

    a() {
    }

    @Override // c1.h
    public void a(i iVar) {
        this.f393a.remove(iVar);
    }

    @Override // c1.h
    public void b(i iVar) {
        this.f393a.add(iVar);
        if (this.f395c) {
            iVar.a();
        } else if (this.f394b) {
            iVar.onStart();
        } else {
            iVar.onStop();
        }
    }

    void c() {
        this.f395c = true;
        Iterator it = j1.i.h(this.f393a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).a();
        }
    }

    void d() {
        this.f394b = true;
        Iterator it = j1.i.h(this.f393a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onStart();
        }
    }

    void e() {
        this.f394b = false;
        Iterator it = j1.i.h(this.f393a).iterator();
        while (it.hasNext()) {
            ((i) it.next()).onStop();
        }
    }
}
