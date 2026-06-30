package g6;

import g6.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static final Object a(Throwable exception) {
        kotlin.jvm.internal.j.e(exception, "exception");
        return new k.b(exception);
    }

    public static final void b(Object obj) throws Throwable {
        if (obj instanceof k.b) {
            throw ((k.b) obj).f8272a;
        }
    }
}
