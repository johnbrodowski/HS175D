package v6;

import h6.t;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends h {

    static final class a extends kotlin.jvm.internal.k implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f12526a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke(String line) {
            kotlin.jvm.internal.j.e(line, "line");
            return line;
        }
    }

    static final class b extends kotlin.jvm.internal.k implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f12527a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f12527a = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke(String line) {
            kotlin.jvm.internal.j.e(line, "line");
            return kotlin.jvm.internal.j.l(this.f12527a, line);
        }
    }

    private static final Function1 b(String str) {
        return str.length() == 0 ? a.f12526a : new b(str);
    }

    public static final String c(String str, String newIndent, String marginPrefix) {
        int i7;
        kotlin.jvm.internal.j.e(str, "<this>");
        kotlin.jvm.internal.j.e(newIndent, "newIndent");
        kotlin.jvm.internal.j.e(marginPrefix, "marginPrefix");
        if (!(!p.l(marginPrefix))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List listU = q.U(str);
        int length = str.length() + (newIndent.length() * listU.size());
        Function1 function1B = b(newIndent);
        int iG = h6.l.g(listU);
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        for (Object obj : listU) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                h6.l.n();
            }
            String str2 = (String) obj;
            String strSubstring = null;
            if ((i8 == 0 || i8 == iG) && p.l(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i10 = 0;
                while (true) {
                    if (i10 >= length2) {
                        i7 = -1;
                        break;
                    }
                    int i11 = i10 + 1;
                    if (!v6.b.c(str2.charAt(i10))) {
                        i7 = i10;
                        break;
                    }
                    i10 = i11;
                }
                if (i7 != -1) {
                    int i12 = i7;
                    if (p.v(str2, marginPrefix, i7, false, 4, null)) {
                        strSubstring = str2.substring(i12 + marginPrefix.length());
                        kotlin.jvm.internal.j.d(strSubstring, "this as java.lang.String).substring(startIndex)");
                    }
                }
                if (strSubstring != null) {
                    str2 = (String) function1B.invoke(strSubstring);
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i8 = i9;
        }
        String string = ((StringBuilder) t.x(arrayList, new StringBuilder(length), (124 & 2) != 0 ? ", " : "\n", (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null)).toString();
        kotlin.jvm.internal.j.d(string, "mapIndexedNotNull { inde…\"\\n\")\n        .toString()");
        return string;
    }

    public static final String d(String str, String marginPrefix) {
        kotlin.jvm.internal.j.e(str, "<this>");
        kotlin.jvm.internal.j.e(marginPrefix, "marginPrefix");
        return c(str, "", marginPrefix);
    }

    public static /* synthetic */ String e(String str, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            str2 = "|";
        }
        return d(str, str2);
    }
}
