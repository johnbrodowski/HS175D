package h6;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class f0 {
    public static final Set a(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        kotlin.jvm.internal.j.d(setSingleton, "singleton(element)");
        return setSingleton;
    }
}
