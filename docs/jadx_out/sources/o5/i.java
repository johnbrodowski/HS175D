package o5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i implements l5.b, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List f9959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f9960b;

    @Override // o5.b
    public boolean a(l5.b bVar) {
        if (!b(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // o5.b
    public boolean b(l5.b bVar) {
        p5.b.e(bVar, "Disposable item is null");
        if (this.f9960b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f9960b) {
                    return false;
                }
                List list = this.f9959a;
                if (list != null && list.remove(bVar)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // o5.b
    public boolean c(l5.b bVar) {
        p5.b.e(bVar, "d is null");
        if (!this.f9960b) {
            synchronized (this) {
                try {
                    if (!this.f9960b) {
                        List linkedList = this.f9959a;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f9959a = linkedList;
                        }
                        linkedList.add(bVar);
                        return true;
                    }
                } finally {
                }
            }
        }
        bVar.dispose();
        return false;
    }

    void d(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                ((l5.b) it.next()).dispose();
            } catch (Throwable th) {
                m5.b.b(th);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new m5.a(arrayList);
            }
            throw z5.j.c((Throwable) arrayList.get(0));
        }
    }

    @Override // l5.b
    public void dispose() {
        if (this.f9960b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f9960b) {
                    return;
                }
                this.f9960b = true;
                List list = this.f9959a;
                this.f9959a = null;
                d(list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
