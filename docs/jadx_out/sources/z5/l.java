package z5;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public enum l implements Callable {
    INSTANCE;

    public static Callable a() {
        return INSTANCE;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map call() {
        return new HashMap();
    }
}
