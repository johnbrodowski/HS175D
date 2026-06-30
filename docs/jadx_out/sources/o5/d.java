package o5;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public enum d implements l5.b {
    DISPOSED;

    public static boolean a(AtomicReference atomicReference) {
        l5.b bVar;
        l5.b bVar2 = (l5.b) atomicReference.get();
        d dVar = DISPOSED;
        if (bVar2 == dVar || (bVar = (l5.b) atomicReference.getAndSet(dVar)) == dVar) {
            return false;
        }
        if (bVar == null) {
            return true;
        }
        bVar.dispose();
        return true;
    }

    public static boolean b(l5.b bVar) {
        return bVar == DISPOSED;
    }

    public static boolean c(AtomicReference atomicReference, l5.b bVar) {
        l5.b bVar2;
        do {
            bVar2 = (l5.b) atomicReference.get();
            if (bVar2 == DISPOSED) {
                if (bVar == null) {
                    return false;
                }
                bVar.dispose();
                return false;
            }
        } while (!c.a(atomicReference, bVar2, bVar));
        return true;
    }

    public static void d() {
        c6.a.s(new m5.e("Disposable already set!"));
    }

    public static boolean e(AtomicReference atomicReference, l5.b bVar) {
        l5.b bVar2;
        do {
            bVar2 = (l5.b) atomicReference.get();
            if (bVar2 == DISPOSED) {
                if (bVar == null) {
                    return false;
                }
                bVar.dispose();
                return false;
            }
        } while (!c.a(atomicReference, bVar2, bVar));
        if (bVar2 == null) {
            return true;
        }
        bVar2.dispose();
        return true;
    }

    public static boolean f(AtomicReference atomicReference, l5.b bVar) {
        p5.b.e(bVar, "d is null");
        if (c.a(atomicReference, null, bVar)) {
            return true;
        }
        bVar.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        d();
        return false;
    }

    public static boolean g(AtomicReference atomicReference, l5.b bVar) {
        if (c.a(atomicReference, null, bVar)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        bVar.dispose();
        return false;
    }

    public static boolean h(l5.b bVar, l5.b bVar2) {
        if (bVar2 == null) {
            c6.a.s(new NullPointerException("next is null"));
            return false;
        }
        if (bVar == null) {
            return true;
        }
        bVar2.dispose();
        d();
        return false;
    }

    @Override // l5.b
    public void dispose() {
    }
}
