package o0;

import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o0.g;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f9749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Pools.Pool f9750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f9751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f9752d;

    public q(Class cls, Class cls2, Class cls3, List list, Pools.Pool pool) {
        this.f9749a = cls;
        this.f9750b = pool;
        this.f9751c = (List) j1.h.c(list);
        this.f9752d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private s b(m0.c cVar, l0.j jVar, int i7, int i8, g.a aVar, List list) throws o {
        int size = this.f9751c.size();
        s sVarA = null;
        for (int i9 = 0; i9 < size; i9++) {
            try {
                sVarA = ((g) this.f9751c.get(i9)).a(cVar, i7, i8, jVar, aVar);
            } catch (o e8) {
                list.add(e8);
            }
            if (sVarA != null) {
                break;
            }
        }
        if (sVarA != null) {
            return sVarA;
        }
        throw new o(this.f9752d, new ArrayList(list));
    }

    public s a(m0.c cVar, l0.j jVar, int i7, int i8, g.a aVar) {
        List list = (List) this.f9750b.acquire();
        try {
            return b(cVar, jVar, i7, i8, aVar, list);
        } finally {
            this.f9750b.release(list);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LoadPath{decodePaths=");
        List list = this.f9751c;
        sb.append(Arrays.toString(list.toArray(new g[list.size()])));
        sb.append('}');
        return sb.toString();
    }
}
