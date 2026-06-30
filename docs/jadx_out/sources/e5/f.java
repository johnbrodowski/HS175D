package e5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map f7778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f7779b;

    static {
        HashMap map = new HashMap();
        f7778a = map;
        map.put('\'', "\\'");
        f7778a.put('\"', "\\\"");
        f7778a.put('\\', "\\\\");
        f7778a.put('/', "\\/");
        f7778a.put('\b', "\\b");
        f7778a.put('\n', "\\n");
        f7778a.put('\t', "\\t");
        f7778a.put('\f', "\\f");
        f7778a.put('\r', "\\r");
        f7779b = System.getProperty("line.separator");
    }

    public static List a(String str) {
        if (!b(str)) {
            return a.l(new ArrayList(0));
        }
        String[] strArrSplit = str.split(",");
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            if (b(str2)) {
                arrayList.add(str2);
            }
        }
        return a.l(arrayList);
    }

    public static boolean b(String str) {
        return str != null && str.trim().length() > 0;
    }

    public static boolean c(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return false;
        }
        for (String str : strArr) {
            if (d(str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean d(String str) {
        return !b(str);
    }

    public static boolean e(String str) {
        if (d(str)) {
            return false;
        }
        int length = str.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isDigit(str.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static String f(List list) {
        if (list == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < list.size(); i7++) {
            if (b((String) list.get(i7))) {
                sb.append((String) list.get(i7));
                if (i7 < list.size() - 1) {
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    public static String g(String... strArr) {
        return f(strArr == null ? null : Arrays.asList(strArr));
    }

    public static String h(List list) {
        ArrayList arrayList;
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Number number = (Number) it.next();
                if (number != null) {
                    arrayList.add(number.toString());
                }
            }
        } else {
            arrayList = null;
        }
        return f(arrayList);
    }
}
