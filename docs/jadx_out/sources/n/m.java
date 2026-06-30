package n;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class m extends g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final Map f9166i = new HashMap();

    public static void t(f.a aVar) {
        f9166i.remove(aVar);
    }

    public static void u(f.a aVar) {
        f0.a aVar2 = (f0.a) f9166i.get(aVar);
        if (aVar2 != null && aVar2.f7834b > 0) {
            h.c.a(aVar2.get(0));
            throw null;
        }
    }
}
