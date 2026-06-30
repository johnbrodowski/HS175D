package c5;

import e5.f;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class b {
    static String a(String str) {
        return f.d(str) ? "Zendesk" : str.length() > 23 ? str.substring(0, 23) : str;
    }

    static char b(int i7) {
        if (i7 == 2) {
            return 'V';
        }
        if (i7 == 3) {
            return 'D';
        }
        if (i7 == 5) {
            return 'W';
        }
        if (i7 != 6) {
            return i7 != 7 ? 'I' : 'A';
        }
        return 'E';
    }

    static List c(String str, int i7) {
        int iMin;
        ArrayList arrayList = new ArrayList();
        if (i7 < 1) {
            if (f.b(str)) {
                arrayList.add(str);
                return arrayList;
            }
            arrayList.add("");
            return arrayList;
        }
        if (!f.b(str)) {
            arrayList.add("");
            return arrayList;
        }
        if (str.length() < i7) {
            arrayList.add(str);
            return arrayList;
        }
        int length = str.length();
        int i8 = 0;
        while (i8 < length) {
            int iIndexOf = str.indexOf(f.f7779b, i8);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf, i8 + i7);
                arrayList.add(str.substring(i8, iMin));
                if (iMin >= iIndexOf) {
                    break;
                }
                i8 = iMin;
            }
            i8 = iMin + 1;
        }
        return arrayList;
    }
}
