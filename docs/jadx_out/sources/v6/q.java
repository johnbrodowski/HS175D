package v6;

import h6.t;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class q extends p {

    static final class a extends kotlin.jvm.internal.k implements q6.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ char[] f12528a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f12529b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(char[] cArr, boolean z7) {
            super(2);
            this.f12528a = cArr;
            this.f12529b = z7;
        }

        @Override // q6.o
        public /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
            return b((CharSequence) obj, ((Number) obj2).intValue());
        }

        public final g6.j b(CharSequence $receiver, int i7) {
            kotlin.jvm.internal.j.e($receiver, "$this$$receiver");
            int iN = q.N($receiver, this.f12528a, i7, this.f12529b);
            if (iN < 0) {
                return null;
            }
            return g6.n.a(Integer.valueOf(iN), 1);
        }
    }

    static final class b extends kotlin.jvm.internal.k implements q6.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ List f12530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f12531b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List list, boolean z7) {
            super(2);
            this.f12530a = list;
            this.f12531b = z7;
        }

        @Override // q6.o
        public /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
            return b((CharSequence) obj, ((Number) obj2).intValue());
        }

        public final g6.j b(CharSequence $receiver, int i7) {
            kotlin.jvm.internal.j.e($receiver, "$this$$receiver");
            g6.j jVarE = q.E($receiver, this.f12530a, i7, this.f12531b, false);
            if (jVarE == null) {
                return null;
            }
            return g6.n.a(jVarE.c(), Integer.valueOf(((String) jVarE.d()).length()));
        }
    }

    static final class c extends kotlin.jvm.internal.k implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharSequence f12532a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(CharSequence charSequence) {
            super(1);
            this.f12532a = charSequence;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke(s6.c it) {
            kotlin.jvm.internal.j.e(it, "it");
            return q.m0(this.f12532a, it);
        }
    }

    public static /* synthetic */ boolean A(CharSequence charSequence, char c8, boolean z7, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z7 = false;
        }
        return y(charSequence, c8, z7);
    }

    public static /* synthetic */ boolean B(CharSequence charSequence, CharSequence charSequence2, boolean z7, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z7 = false;
        }
        return z(charSequence, charSequence2, z7);
    }

    public static final boolean C(CharSequence charSequence, CharSequence suffix, boolean z7) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        kotlin.jvm.internal.j.e(suffix, "suffix");
        return (!z7 && (charSequence instanceof String) && (suffix instanceof String)) ? p.i((String) charSequence, (String) suffix, false, 2, null) : Z(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z7);
    }

    public static /* synthetic */ boolean D(CharSequence charSequence, CharSequence charSequence2, boolean z7, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z7 = false;
        }
        return C(charSequence, charSequence2, z7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g6.j E(CharSequence charSequence, Collection collection, int i7, boolean z7, boolean z8) {
        Object next;
        Object next2;
        if (!z7 && collection.size() == 1) {
            String str = (String) t.E(collection);
            int iM = !z8 ? M(charSequence, str, i7, false, 4, null) : R(charSequence, str, i7, false, 4, null);
            if (iM < 0) {
                return null;
            }
            return g6.n.a(Integer.valueOf(iM), str);
        }
        s6.a cVar = !z8 ? new s6.c(s6.f.b(i7, 0), charSequence.length()) : s6.f.f(s6.f.c(i7, G(charSequence)), 0);
        if (charSequence instanceof String) {
            int iA = cVar.a();
            int iB = cVar.b();
            int iC = cVar.c();
            if ((iC > 0 && iA <= iB) || (iC < 0 && iB <= iA)) {
                while (true) {
                    int i8 = iA + iC;
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        if (p.m(str2, 0, (String) charSequence, iA, str2.length(), z7)) {
                            break;
                        }
                    }
                    String str3 = (String) next2;
                    if (str3 != null) {
                        return g6.n.a(Integer.valueOf(iA), str3);
                    }
                    if (iA == iB) {
                        break;
                    }
                    iA = i8;
                }
            }
        } else {
            int iA2 = cVar.a();
            int iB2 = cVar.b();
            int iC2 = cVar.c();
            if ((iC2 > 0 && iA2 <= iB2) || (iC2 < 0 && iB2 <= iA2)) {
                while (true) {
                    int i9 = iA2 + iC2;
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        if (Z(str4, 0, charSequence, iA2, str4.length(), z7)) {
                            break;
                        }
                    }
                    String str5 = (String) next;
                    if (str5 != null) {
                        return g6.n.a(Integer.valueOf(iA2), str5);
                    }
                    if (iA2 == iB2) {
                        break;
                    }
                    iA2 = i9;
                }
            }
        }
        return null;
    }

    public static final s6.c F(CharSequence charSequence) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        return new s6.c(0, charSequence.length() - 1);
    }

    public static final int G(CharSequence charSequence) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int H(CharSequence charSequence, char c8, int i7, boolean z7) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        return (z7 || !(charSequence instanceof String)) ? N(charSequence, new char[]{c8}, i7, z7) : ((String) charSequence).indexOf(c8, i7);
    }

    public static final int I(CharSequence charSequence, String string, int i7, boolean z7) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        kotlin.jvm.internal.j.e(string, "string");
        return (z7 || !(charSequence instanceof String)) ? K(charSequence, string, i7, charSequence.length(), z7, false, 16, null) : ((String) charSequence).indexOf(string, i7);
    }

    private static final int J(CharSequence charSequence, CharSequence charSequence2, int i7, int i8, boolean z7, boolean z8) {
        s6.a cVar = !z8 ? new s6.c(s6.f.b(i7, 0), s6.f.c(i8, charSequence.length())) : s6.f.f(s6.f.c(i7, G(charSequence)), s6.f.b(i8, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iA = cVar.a();
            int iB = cVar.b();
            int iC = cVar.c();
            if ((iC <= 0 || iA > iB) && (iC >= 0 || iB > iA)) {
                return -1;
            }
            while (true) {
                int i9 = iA + iC;
                if (p.m((String) charSequence2, 0, (String) charSequence, iA, charSequence2.length(), z7)) {
                    return iA;
                }
                if (iA == iB) {
                    return -1;
                }
                iA = i9;
            }
        } else {
            int iA2 = cVar.a();
            int iB2 = cVar.b();
            int iC2 = cVar.c();
            if ((iC2 <= 0 || iA2 > iB2) && (iC2 >= 0 || iB2 > iA2)) {
                return -1;
            }
            while (true) {
                int i10 = iA2 + iC2;
                if (Z(charSequence2, 0, charSequence, iA2, charSequence2.length(), z7)) {
                    return iA2;
                }
                if (iA2 == iB2) {
                    return -1;
                }
                iA2 = i10;
            }
        }
    }

    static /* synthetic */ int K(CharSequence charSequence, CharSequence charSequence2, int i7, int i8, boolean z7, boolean z8, int i9, Object obj) {
        if ((i9 & 16) != 0) {
            z8 = false;
        }
        return J(charSequence, charSequence2, i7, i8, z7, z8);
    }

    public static /* synthetic */ int L(CharSequence charSequence, char c8, int i7, boolean z7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        if ((i8 & 4) != 0) {
            z7 = false;
        }
        return H(charSequence, c8, i7, z7);
    }

    public static /* synthetic */ int M(CharSequence charSequence, String str, int i7, boolean z7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 0;
        }
        if ((i8 & 4) != 0) {
            z7 = false;
        }
        return I(charSequence, str, i7, z7);
    }

    public static final int N(CharSequence charSequence, char[] chars, int i7, boolean z7) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        kotlin.jvm.internal.j.e(chars, "chars");
        if (!z7 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(h6.h.q(chars), i7);
        }
        int iB = s6.f.b(i7, 0);
        int iG = G(charSequence);
        if (iB > iG) {
            return -1;
        }
        while (true) {
            int i8 = iB + 1;
            char cCharAt = charSequence.charAt(iB);
            int length = chars.length;
            int i9 = 0;
            while (i9 < length) {
                char c8 = chars[i9];
                i9++;
                if (v6.c.d(c8, cCharAt, z7)) {
                    return iB;
                }
            }
            if (iB == iG) {
                return -1;
            }
            iB = i8;
        }
    }

    public static final int O(CharSequence charSequence, char c8, int i7, boolean z7) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        return (z7 || !(charSequence instanceof String)) ? S(charSequence, new char[]{c8}, i7, z7) : ((String) charSequence).lastIndexOf(c8, i7);
    }

    public static final int P(CharSequence charSequence, String string, int i7, boolean z7) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        kotlin.jvm.internal.j.e(string, "string");
        return (z7 || !(charSequence instanceof String)) ? J(charSequence, string, i7, 0, z7, true) : ((String) charSequence).lastIndexOf(string, i7);
    }

    public static /* synthetic */ int Q(CharSequence charSequence, char c8, int i7, boolean z7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = G(charSequence);
        }
        if ((i8 & 4) != 0) {
            z7 = false;
        }
        return O(charSequence, c8, i7, z7);
    }

    public static /* synthetic */ int R(CharSequence charSequence, String str, int i7, boolean z7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = G(charSequence);
        }
        if ((i8 & 4) != 0) {
            z7 = false;
        }
        return P(charSequence, str, i7, z7);
    }

    public static final int S(CharSequence charSequence, char[] chars, int i7, boolean z7) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        kotlin.jvm.internal.j.e(chars, "chars");
        if (!z7 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(h6.h.q(chars), i7);
        }
        int iC = s6.f.c(i7, G(charSequence));
        if (iC < 0) {
            return -1;
        }
        while (true) {
            int i8 = iC - 1;
            char cCharAt = charSequence.charAt(iC);
            int length = chars.length;
            int i9 = 0;
            while (i9 < length) {
                char c8 = chars[i9];
                i9++;
                if (v6.c.d(c8, cCharAt, z7)) {
                    return iC;
                }
            }
            if (i8 < 0) {
                return -1;
            }
            iC = i8;
        }
    }

    public static final u6.c T(CharSequence charSequence) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        return j0(charSequence, new String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
    }

    public static final List U(CharSequence charSequence) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        return u6.i.h(T(charSequence));
    }

    private static final u6.c V(CharSequence charSequence, char[] cArr, int i7, boolean z7, int i8) {
        e0(i8);
        return new e(charSequence, i7, i8, new a(cArr, z7));
    }

    private static final u6.c W(CharSequence charSequence, String[] strArr, int i7, boolean z7, int i8) {
        e0(i8);
        return new e(charSequence, i7, i8, new b(h6.g.b(strArr), z7));
    }

    static /* synthetic */ u6.c X(CharSequence charSequence, char[] cArr, int i7, boolean z7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            z7 = false;
        }
        if ((i9 & 8) != 0) {
            i8 = 0;
        }
        return V(charSequence, cArr, i7, z7, i8);
    }

    static /* synthetic */ u6.c Y(CharSequence charSequence, String[] strArr, int i7, boolean z7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            z7 = false;
        }
        if ((i9 & 8) != 0) {
            i8 = 0;
        }
        return W(charSequence, strArr, i7, z7, i8);
    }

    public static final boolean Z(CharSequence charSequence, int i7, CharSequence other, int i8, int i9, boolean z7) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        kotlin.jvm.internal.j.e(other, "other");
        if (i8 < 0 || i7 < 0 || i7 > charSequence.length() - i9 || i8 > other.length() - i9) {
            return false;
        }
        int i10 = 0;
        while (i10 < i9) {
            int i11 = i10 + 1;
            if (!v6.c.d(charSequence.charAt(i7 + i10), other.charAt(i10 + i8), z7)) {
                return false;
            }
            i10 = i11;
        }
        return true;
    }

    public static String a0(String str, CharSequence prefix) {
        kotlin.jvm.internal.j.e(str, "<this>");
        kotlin.jvm.internal.j.e(prefix, "prefix");
        if (!l0(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        kotlin.jvm.internal.j.d(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static String b0(String str, CharSequence suffix) {
        kotlin.jvm.internal.j.e(str, "<this>");
        kotlin.jvm.internal.j.e(suffix, "suffix");
        if (!D(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        kotlin.jvm.internal.j.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static String c0(String str, CharSequence delimiter) {
        kotlin.jvm.internal.j.e(str, "<this>");
        kotlin.jvm.internal.j.e(delimiter, "delimiter");
        return d0(str, delimiter, delimiter);
    }

    public static final String d0(String str, CharSequence prefix, CharSequence suffix) {
        kotlin.jvm.internal.j.e(str, "<this>");
        kotlin.jvm.internal.j.e(prefix, "prefix");
        kotlin.jvm.internal.j.e(suffix, "suffix");
        if (str.length() < prefix.length() + suffix.length() || !l0(str, prefix, false, 2, null) || !D(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length(), str.length() - suffix.length());
        kotlin.jvm.internal.j.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final void e0(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException(kotlin.jvm.internal.j.l("Limit must be non-negative, but was ", Integer.valueOf(i7)).toString());
        }
    }

    public static final List f0(CharSequence charSequence, char[] delimiters, boolean z7, int i7) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        kotlin.jvm.internal.j.e(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return g0(charSequence, String.valueOf(delimiters[0]), z7, i7);
        }
        Iterable iterableA = u6.i.a(X(charSequence, delimiters, 0, z7, i7, 2, null));
        ArrayList arrayList = new ArrayList(h6.m.o(iterableA, 10));
        Iterator it = iterableA.iterator();
        while (it.hasNext()) {
            arrayList.add(m0(charSequence, (s6.c) it.next()));
        }
        return arrayList;
    }

    private static final List g0(CharSequence charSequence, String str, boolean z7, int i7) {
        e0(i7);
        int length = 0;
        int I = I(charSequence, str, 0, z7);
        if (I == -1 || i7 == 1) {
            return h6.k.b(charSequence.toString());
        }
        boolean z8 = i7 > 0;
        ArrayList arrayList = new ArrayList(z8 ? s6.f.c(i7, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, I).toString());
            length = str.length() + I;
            if (z8 && arrayList.size() == i7 - 1) {
                break;
            }
            I = I(charSequence, str, length, z7);
        } while (I != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List h0(CharSequence charSequence, char[] cArr, boolean z7, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z7 = false;
        }
        if ((i8 & 4) != 0) {
            i7 = 0;
        }
        return f0(charSequence, cArr, z7, i7);
    }

    public static final u6.c i0(CharSequence charSequence, String[] delimiters, boolean z7, int i7) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        kotlin.jvm.internal.j.e(delimiters, "delimiters");
        return u6.i.f(Y(charSequence, delimiters, 0, z7, i7, 2, null), new c(charSequence));
    }

    public static /* synthetic */ u6.c j0(CharSequence charSequence, String[] strArr, boolean z7, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            z7 = false;
        }
        if ((i8 & 4) != 0) {
            i7 = 0;
        }
        return i0(charSequence, strArr, z7, i7);
    }

    public static final boolean k0(CharSequence charSequence, CharSequence prefix, boolean z7) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        kotlin.jvm.internal.j.e(prefix, "prefix");
        return (!z7 && (charSequence instanceof String) && (prefix instanceof String)) ? p.w((String) charSequence, (String) prefix, false, 2, null) : Z(charSequence, 0, prefix, 0, prefix.length(), z7);
    }

    public static /* synthetic */ boolean l0(CharSequence charSequence, CharSequence charSequence2, boolean z7, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z7 = false;
        }
        return k0(charSequence, charSequence2, z7);
    }

    public static final String m0(CharSequence charSequence, s6.c range) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        kotlin.jvm.internal.j.e(range, "range");
        return charSequence.subSequence(range.g().intValue(), range.f().intValue() + 1).toString();
    }

    public static final String n0(String str, char c8, String missingDelimiterValue) {
        kotlin.jvm.internal.j.e(str, "<this>");
        kotlin.jvm.internal.j.e(missingDelimiterValue, "missingDelimiterValue");
        int iQ = Q(str, c8, 0, false, 6, null);
        if (iQ == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iQ + 1, str.length());
        kotlin.jvm.internal.j.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String o0(String str, char c8, String str2, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            str2 = str;
        }
        return n0(str, c8, str2);
    }

    public static CharSequence p0(CharSequence charSequence) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i7 = 0;
        boolean z7 = false;
        while (i7 <= length) {
            boolean zC = v6.b.c(charSequence.charAt(!z7 ? i7 : length));
            if (z7) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i7++;
            } else {
                z7 = true;
            }
        }
        return charSequence.subSequence(i7, length + 1);
    }

    public static final boolean y(CharSequence charSequence, char c8, boolean z7) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        return L(charSequence, c8, 0, z7, 2, null) >= 0;
    }

    public static final boolean z(CharSequence charSequence, CharSequence other, boolean z7) {
        kotlin.jvm.internal.j.e(charSequence, "<this>");
        kotlin.jvm.internal.j.e(other, "other");
        if (other instanceof String) {
            if (M(charSequence, (String) other, 0, z7, 2, null) < 0) {
                return false;
            }
        } else if (K(charSequence, other, 0, charSequence.length(), z7, false, 16, null) < 0) {
            return false;
        }
        return true;
    }
}
