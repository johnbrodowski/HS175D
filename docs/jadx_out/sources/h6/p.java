package h6;

import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public abstract class p extends o {
    public static void p(List list) {
        kotlin.jvm.internal.j.e(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }
}
