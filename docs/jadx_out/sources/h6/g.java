package h6;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends f {
    public static List b(Object[] objArr) {
        kotlin.jvm.internal.j.e(objArr, "<this>");
        List listA = i.a(objArr);
        kotlin.jvm.internal.j.d(listA, "asList(this)");
        return listA;
    }

    public static byte[] c(byte[] bArr, byte[] destination, int i7, int i8, int i9) {
        kotlin.jvm.internal.j.e(bArr, "<this>");
        kotlin.jvm.internal.j.e(destination, "destination");
        System.arraycopy(bArr, i8, destination, i7, i9 - i8);
        return destination;
    }

    public static /* synthetic */ byte[] d(byte[] bArr, byte[] bArr2, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i7 = 0;
        }
        if ((i10 & 4) != 0) {
            i8 = 0;
        }
        if ((i10 & 8) != 0) {
            i9 = bArr.length;
        }
        return c(bArr, bArr2, i7, i8, i9);
    }

    public static byte[] e(byte[] bArr, int i7, int i8) {
        kotlin.jvm.internal.j.e(bArr, "<this>");
        e.a(i8, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i7, i8);
        kotlin.jvm.internal.j.d(bArrCopyOfRange, "copyOfRange(this, fromIndex, toIndex)");
        return bArrCopyOfRange;
    }

    public static Object[] f(Object[] objArr, int i7, int i8) {
        kotlin.jvm.internal.j.e(objArr, "<this>");
        e.a(i8, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i7, i8);
        kotlin.jvm.internal.j.d(objArrCopyOfRange, "copyOfRange(this, fromIndex, toIndex)");
        return objArrCopyOfRange;
    }

    public static final void g(int[] iArr, int i7, int i8, int i9) {
        kotlin.jvm.internal.j.e(iArr, "<this>");
        Arrays.fill(iArr, i8, i9, i7);
    }

    public static void h(Object[] objArr, Object obj, int i7, int i8) {
        kotlin.jvm.internal.j.e(objArr, "<this>");
        Arrays.fill(objArr, i7, i8, obj);
    }

    public static /* synthetic */ void i(int[] iArr, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i8 = 0;
        }
        if ((i10 & 4) != 0) {
            i9 = iArr.length;
        }
        g(iArr, i7, i8, i9);
    }

    public static /* synthetic */ void j(Object[] objArr, Object obj, int i7, int i8, int i9, Object obj2) {
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            i8 = objArr.length;
        }
        h(objArr, obj, i7, i8);
    }
}
