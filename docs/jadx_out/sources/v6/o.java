package v6;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class o extends n {
    public static Integer f(String str) {
        kotlin.jvm.internal.j.e(str, "<this>");
        return g(str, 10);
    }

    public static final Integer g(String str, int i7) {
        boolean z7;
        int i8;
        int i9;
        kotlin.jvm.internal.j.e(str, "<this>");
        b.a(i7);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i10 = 0;
        char cCharAt = str.charAt(0);
        int i11 = -2147483647;
        if (kotlin.jvm.internal.j.g(cCharAt, 48) < 0) {
            i8 = 1;
            if (length == 1) {
                return null;
            }
            if (cCharAt == '-') {
                i11 = Integer.MIN_VALUE;
                z7 = true;
            } else {
                if (cCharAt != '+') {
                    return null;
                }
                z7 = false;
            }
        } else {
            z7 = false;
            i8 = 0;
        }
        int i12 = -59652323;
        while (i8 < length) {
            int i13 = i8 + 1;
            int iB = b.b(str.charAt(i8), i7);
            if (iB < 0) {
                return null;
            }
            if ((i10 < i12 && (i12 != -59652323 || i10 < (i12 = i11 / i7))) || (i9 = i10 * i7) < i11 + iB) {
                return null;
            }
            i10 = i9 - iB;
            i8 = i13;
        }
        return z7 ? Integer.valueOf(i10) : Integer.valueOf(-i10);
    }
}
