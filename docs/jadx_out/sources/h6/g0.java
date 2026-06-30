package h6;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class g0 extends f0 {
    public static Set b() {
        return x.f8370a;
    }

    public static final Set c(Set set) {
        kotlin.jvm.internal.j.e(set, "<this>");
        int size = set.size();
        return size != 0 ? size != 1 ? set : f0.a(set.iterator().next()) : b();
    }
}
