package v6;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class s extends r {
    public static String q0(String str, int i7) {
        kotlin.jvm.internal.j.e(str, "<this>");
        if (i7 >= 0) {
            String strSubstring = str.substring(0, s6.f.c(i7, str.length()));
            kotlin.jvm.internal.j.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i7 + " is less than zero.").toString());
    }
}
