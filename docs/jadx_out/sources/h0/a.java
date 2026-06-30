package h0;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static Object a(Class cls, int i7) {
        return Array.newInstance((Class<?>) cls, i7);
    }

    public static void b(Object obj, int i7, Object obj2) {
        Array.set(obj, i7, obj2);
    }
}
