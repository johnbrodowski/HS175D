package v6;

import h6.y;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.jvm.internal.v;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class p extends o {
    public static final boolean h(String str, String suffix, boolean z7) {
        kotlin.jvm.internal.j.e(str, "<this>");
        kotlin.jvm.internal.j.e(suffix, "suffix");
        return !z7 ? str.endsWith(suffix) : m(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    public static /* synthetic */ boolean i(String str, String str2, boolean z7, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z7 = false;
        }
        return h(str, str2, z7);
    }

    public static boolean j(String str, String str2, boolean z7) {
        return str == null ? str2 == null : !z7 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static Comparator k(v vVar) {
        kotlin.jvm.internal.j.e(vVar, "<this>");
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        kotlin.jvm.internal.j.d(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        return CASE_INSENSITIVE_ORDER;
    }

    public static final boolean l(CharSequence charSequence) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        if (charSequence.length() != 0) {
            Iterable iterableF = q.F(charSequence);
            if (!(iterableF instanceof Collection) || !((Collection) iterableF).isEmpty()) {
                Iterator it = iterableF.iterator();
                while (it.hasNext()) {
                    if (!b.c(charSequence.charAt(((y) it).a()))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static final boolean m(String str, int i7, String other, int i8, int i9, boolean z7) {
        kotlin.jvm.internal.j.e(str, "<this>");
        kotlin.jvm.internal.j.e(other, "other");
        return !z7 ? str.regionMatches(i7, other, i8, i9) : str.regionMatches(z7, i7, other, i8, i9);
    }

    public static /* synthetic */ boolean n(String str, int i7, String str2, int i8, int i9, boolean z7, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            z7 = false;
        }
        return m(str, i7, str2, i8, i9, z7);
    }

    public static String o(CharSequence charSequence, int i7) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        if (i7 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i7 + '.').toString());
        }
        if (i7 == 0) {
            return "";
        }
        int i8 = 1;
        if (i7 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i7];
            for (int i9 = 0; i9 < i7; i9++) {
                cArr[i9] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i7);
        if (1 <= i7) {
            while (true) {
                int i10 = i8 + 1;
                sb.append(charSequence);
                if (i8 == i7) {
                    break;
                }
                i8 = i10;
            }
        }
        String string = sb.toString();
        kotlin.jvm.internal.j.d(string, "{\n                    va…tring()\n                }");
        return string;
    }

    public static final String p(String str, char c8, char c9, boolean z7) {
        kotlin.jvm.internal.j.e(str, "<this>");
        if (!z7) {
            String strReplace = str.replace(c8, c9);
            kotlin.jvm.internal.j.d(strReplace, "this as java.lang.String…replace(oldChar, newChar)");
            return strReplace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i7 = 0;
        while (i7 < str.length()) {
            char cCharAt = str.charAt(i7);
            i7++;
            if (c.d(cCharAt, c8, z7)) {
                cCharAt = c9;
            }
            sb.append(cCharAt);
        }
        String string = sb.toString();
        kotlin.jvm.internal.j.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public static final String q(String str, String oldValue, String newValue, boolean z7) {
        kotlin.jvm.internal.j.e(str, "<this>");
        kotlin.jvm.internal.j.e(oldValue, "oldValue");
        kotlin.jvm.internal.j.e(newValue, "newValue");
        int i7 = 0;
        int I = q.I(str, oldValue, 0, z7);
        if (I < 0) {
            return str;
        }
        int length = oldValue.length();
        int iB = s6.f.b(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i7, I);
            sb.append(newValue);
            i7 = I + length;
            if (I >= str.length()) {
                break;
            }
            I = q.I(str, oldValue, I + iB, z7);
        } while (I > 0);
        sb.append((CharSequence) str, i7, str.length());
        String string = sb.toString();
        kotlin.jvm.internal.j.d(string, "stringBuilder.append(this, i, length).toString()");
        return string;
    }

    public static /* synthetic */ String r(String str, char c8, char c9, boolean z7, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            z7 = false;
        }
        return p(str, c8, c9, z7);
    }

    public static /* synthetic */ String s(String str, String str2, String str3, boolean z7, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            z7 = false;
        }
        return q(str, str2, str3, z7);
    }

    public static boolean t(String str, String prefix, int i7, boolean z7) {
        kotlin.jvm.internal.j.e(str, "<this>");
        kotlin.jvm.internal.j.e(prefix, "prefix");
        return !z7 ? str.startsWith(prefix, i7) : m(str, i7, prefix, 0, prefix.length(), z7);
    }

    public static boolean u(String str, String prefix, boolean z7) {
        kotlin.jvm.internal.j.e(str, "<this>");
        kotlin.jvm.internal.j.e(prefix, "prefix");
        return !z7 ? str.startsWith(prefix) : m(str, 0, prefix, 0, prefix.length(), z7);
    }

    public static /* synthetic */ boolean v(String str, String str2, int i7, boolean z7, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            z7 = false;
        }
        return t(str, str2, i7, z7);
    }

    public static /* synthetic */ boolean w(String str, String str2, boolean z7, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z7 = false;
        }
        return u(str, str2, z7);
    }
}
