package h6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class h extends g {
    public static final boolean k(Object[] objArr, Object obj) {
        kotlin.jvm.internal.j.e(objArr, "<this>");
        return p(objArr, obj) >= 0;
    }

    public static final List l(Object[] objArr) {
        kotlin.jvm.internal.j.e(objArr, "<this>");
        return (List) m(objArr, new ArrayList());
    }

    public static final Collection m(Object[] objArr, Collection destination) {
        kotlin.jvm.internal.j.e(objArr, "<this>");
        kotlin.jvm.internal.j.e(destination, "destination");
        int length = objArr.length;
        int i7 = 0;
        while (i7 < length) {
            Object obj = objArr[i7];
            i7++;
            if (obj != null) {
                destination.add(obj);
            }
        }
        return destination;
    }

    public static s6.c n(Object[] objArr) {
        kotlin.jvm.internal.j.e(objArr, "<this>");
        return new s6.c(0, o(objArr));
    }

    public static int o(Object[] objArr) {
        kotlin.jvm.internal.j.e(objArr, "<this>");
        return objArr.length - 1;
    }

    public static final int p(Object[] objArr, Object obj) {
        kotlin.jvm.internal.j.e(objArr, "<this>");
        int i7 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i7 < length) {
                int i8 = i7 + 1;
                if (objArr[i7] == null) {
                    return i7;
                }
                i7 = i8;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i7 < length2) {
            int i9 = i7 + 1;
            if (kotlin.jvm.internal.j.a(obj, objArr[i7])) {
                return i7;
            }
            i7 = i9;
        }
        return -1;
    }

    public static char q(char[] cArr) {
        kotlin.jvm.internal.j.e(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object r(Object[] objArr) {
        kotlin.jvm.internal.j.e(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static List s(Object[] objArr) {
        kotlin.jvm.internal.j.e(objArr, "<this>");
        int length = objArr.length;
        return length != 0 ? length != 1 ? t(objArr) : k.b(objArr[0]) : l.f();
    }

    public static List t(Object[] objArr) {
        kotlin.jvm.internal.j.e(objArr, "<this>");
        return new ArrayList(l.c(objArr));
    }
}
