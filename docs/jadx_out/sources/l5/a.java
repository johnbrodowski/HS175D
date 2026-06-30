package l5;

import java.util.ArrayList;
import z5.j;
import z5.p;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b, o5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    p f8923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f8924b;

    @Override // o5.b
    public boolean a(b bVar) {
        if (!b(bVar)) {
            return false;
        }
        bVar.dispose();
        return true;
    }

    @Override // o5.b
    public boolean b(b bVar) {
        p5.b.e(bVar, "Disposable item is null");
        if (this.f8924b) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f8924b) {
                    return false;
                }
                p pVar = this.f8923a;
                if (pVar != null && pVar.e(bVar)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // o5.b
    public boolean c(b bVar) {
        p5.b.e(bVar, "d is null");
        if (!this.f8924b) {
            synchronized (this) {
                try {
                    if (!this.f8924b) {
                        p pVar = this.f8923a;
                        if (pVar == null) {
                            pVar = new p();
                            this.f8923a = pVar;
                        }
                        pVar.a(bVar);
                        return true;
                    }
                } finally {
                }
            }
        }
        bVar.dispose();
        return false;
    }

    void d(p pVar) {
        if (pVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : pVar.b()) {
            if (obj instanceof b) {
                try {
                    ((b) obj).dispose();
                } catch (Throwable th) {
                    m5.b.b(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new m5.a(arrayList);
            }
            throw j.c((Throwable) arrayList.get(0));
        }
    }

    @Override // l5.b
    public void dispose() {
        if (this.f8924b) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f8924b) {
                    return;
                }
                this.f8924b = true;
                p pVar = this.f8923a;
                this.f8923a = null;
                d(pVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean e() {
        return this.f8924b;
    }
}
