package s6;

import kotlin.jvm.internal.j;
import s6.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends e {
    public static int b(int i7, int i8) {
        return i7 < i8 ? i8 : i7;
    }

    public static int c(int i7, int i8) {
        return i7 > i8 ? i8 : i7;
    }

    public static long d(long j7, long j8) {
        return j7 > j8 ? j8 : j7;
    }

    public static int e(int i7, int i8, int i9) {
        if (i8 <= i9) {
            return i7 < i8 ? i8 : i7 > i9 ? i9 : i7;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i9 + " is less than minimum " + i8 + '.');
    }

    public static a f(int i7, int i8) {
        return a.f10601d.a(i7, i8, -1);
    }

    public static a g(a aVar, int i7) {
        j.e(aVar, "<this>");
        e.a(i7 > 0, Integer.valueOf(i7));
        a.C0133a c0133a = a.f10601d;
        int iA = aVar.a();
        int iB = aVar.b();
        if (aVar.c() <= 0) {
            i7 = -i7;
        }
        return c0133a.a(iA, iB, i7);
    }

    public static c h(int i7, int i8) {
        return i8 <= Integer.MIN_VALUE ? c.f10609e.a() : new c(i7, i8 - 1);
    }
}
