package y;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements f0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final Map f13065a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static boolean f13066b = false;

    public static void e(f.a aVar) {
        f13065a.remove(aVar);
    }

    public static String f() {
        return g(new StringBuilder()).toString();
    }

    public static StringBuilder g(StringBuilder sb) {
        sb.append("Managed buffers/app: { ");
        Iterator it = f13065a.keySet().iterator();
        while (it.hasNext()) {
            sb.append(((f0.a) f13065a.get((f.a) it.next())).f7834b);
            sb.append(" ");
        }
        sb.append("}");
        return sb;
    }

    public static void h(f.a aVar) {
        f0.a aVar2;
        if (f.f.f7823g == null || (aVar2 = (f0.a) f13065a.get(aVar)) == null || aVar2.f7834b <= 0) {
            return;
        }
        h.c.a(aVar2.get(0));
        throw null;
    }
}
