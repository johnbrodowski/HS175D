package kotlin.jvm.internal;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static List a(Object obj) {
        if (obj instanceof r6.a) {
            e(obj, "kotlin.collections.MutableList");
        }
        return b(obj);
    }

    public static List b(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e8) {
            throw d(e8);
        }
    }

    private static Throwable c(Throwable th) {
        return j.k(th, w.class.getName());
    }

    public static ClassCastException d(ClassCastException classCastException) {
        throw ((ClassCastException) c(classCastException));
    }

    public static void e(Object obj, String str) {
        f((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void f(String str) {
        throw d(new ClassCastException(str));
    }
}
