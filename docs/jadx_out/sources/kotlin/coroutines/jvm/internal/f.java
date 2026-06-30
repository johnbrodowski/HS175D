package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Field;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    private static final void a(int i7, int i8) {
        if (i8 <= i7) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i7 + ", got " + i8 + ". Please update the Kotlin standard library.").toString());
    }

    private static final e b(a aVar) {
        return (e) aVar.getClass().getAnnotation(e.class);
    }

    private static final int c(a aVar) {
        try {
            Field declaredField = aVar.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(aVar);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num == null ? 0 : num.intValue()) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final StackTraceElement d(a aVar) {
        String strC;
        j.e(aVar, "<this>");
        e eVarB = b(aVar);
        if (eVarB == null) {
            return null;
        }
        a(1, eVarB.v());
        int iC = c(aVar);
        int i7 = iC < 0 ? -1 : eVarB.l()[iC];
        String strB = h.f8822a.b(aVar);
        if (strB == null) {
            strC = eVarB.c();
        } else {
            strC = ((Object) strB) + '/' + eVarB.c();
        }
        return new StackTraceElement(strC, eVarB.m(), eVarB.f(), i7);
    }
}
