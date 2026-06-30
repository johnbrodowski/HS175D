package z5;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static String a(String str) {
        return "It is not allowed to subscribe with a(n) " + str + " multiple times. Please create a fresh instance of " + str + " and subscribe that to the target source instead.";
    }

    public static void b(Class cls) {
        c6.a.s(new m5.e(a(cls.getName())));
    }

    public static boolean c(AtomicReference atomicReference, l5.b bVar, Class cls) {
        p5.b.e(bVar, "next is null");
        if (o5.c.a(atomicReference, null, bVar)) {
            return true;
        }
        bVar.dispose();
        if (atomicReference.get() == o5.d.DISPOSED) {
            return false;
        }
        b(cls);
        return false;
    }

    public static boolean d(l5.b bVar, l5.b bVar2, Class cls) {
        p5.b.e(bVar2, "next is null");
        if (bVar == null) {
            return true;
        }
        bVar2.dispose();
        if (bVar == o5.d.DISPOSED) {
            return false;
        }
        b(cls);
        return false;
    }
}
