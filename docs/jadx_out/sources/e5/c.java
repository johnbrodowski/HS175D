package e5;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static String a(String str) {
        int iLastIndexOf;
        return (!f.b(str) || (iLastIndexOf = str.lastIndexOf(".")) == -1) ? "" : str.substring(iLastIndexOf + 1).toLowerCase(Locale.US).trim();
    }

    public static String b(Long l7) {
        return c(l7, true);
    }

    public static String c(Long l7, boolean z7) {
        if (l7 == null || l7.longValue() < 0) {
            return "";
        }
        int i7 = z7 ? 1000 : 1024;
        if (l7.longValue() < i7) {
            return l7 + " B";
        }
        double d8 = i7;
        int iLog = (int) (Math.log(l7.longValue()) / Math.log(d8));
        StringBuilder sb = new StringBuilder();
        sb.append((z7 ? "kMGTPE" : "KMGTPE").charAt(iLog - 1));
        sb.append(z7 ? "" : "i");
        return String.format(Locale.US, "%.1f %sB", Double.valueOf(l7.longValue() / Math.pow(d8, iLog)), sb.toString());
    }
}
