package y5;

import b7.c;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import m5.e;
import z5.d;

/* JADX INFO: loaded from: classes.dex */
public enum b implements c {
    CANCELLED;

    public static boolean a(AtomicReference atomicReference) {
        c cVar;
        c cVar2 = (c) atomicReference.get();
        b bVar = CANCELLED;
        if (cVar2 == bVar || (cVar = (c) atomicReference.getAndSet(bVar)) == bVar) {
            return false;
        }
        if (cVar == null) {
            return true;
        }
        cVar.cancel();
        return true;
    }

    public static void b(AtomicReference atomicReference, AtomicLong atomicLong, long j7) {
        c cVar = (c) atomicReference.get();
        if (cVar != null) {
            cVar.request(j7);
            return;
        }
        if (f(j7)) {
            d.a(atomicLong, j7);
            c cVar2 = (c) atomicReference.get();
            if (cVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    cVar2.request(andSet);
                }
            }
        }
    }

    public static boolean c(AtomicReference atomicReference, AtomicLong atomicLong, c cVar) {
        if (!e(atomicReference, cVar)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        cVar.request(andSet);
        return true;
    }

    public static void d() {
        c6.a.s(new e("Subscription already set!"));
    }

    public static boolean e(AtomicReference atomicReference, c cVar) {
        p5.b.e(cVar, "d is null");
        if (o5.c.a(atomicReference, null, cVar)) {
            return true;
        }
        cVar.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        d();
        return false;
    }

    public static boolean f(long j7) {
        if (j7 > 0) {
            return true;
        }
        c6.a.s(new IllegalArgumentException("n > 0 required but it was " + j7));
        return false;
    }

    public static boolean g(c cVar, c cVar2) {
        if (cVar2 == null) {
            c6.a.s(new NullPointerException("next is null"));
            return false;
        }
        if (cVar == null) {
            return true;
        }
        cVar2.cancel();
        d();
        return false;
    }

    @Override // b7.c
    public void cancel() {
    }

    @Override // b7.c
    public void request(long j7) {
    }
}
