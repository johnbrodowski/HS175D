package o0;

import android.util.Log;
import androidx.core.util.Pools;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f9669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f9670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b1.d f9671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Pools.Pool f9672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f9673e;

    interface a {
        s a(s sVar);
    }

    public g(Class cls, Class cls2, Class cls3, List list, b1.d dVar, Pools.Pool pool) {
        this.f9669a = cls;
        this.f9670b = list;
        this.f9671c = dVar;
        this.f9672d = pool;
        this.f9673e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private s b(m0.c cVar, int i7, int i8, l0.j jVar) {
        List list = (List) this.f9672d.acquire();
        try {
            return c(cVar, i7, i8, jVar, list);
        } finally {
            this.f9672d.release(list);
        }
    }

    private s c(m0.c cVar, int i7, int i8, l0.j jVar, List list) throws o {
        int size = this.f9670b.size();
        s sVarA = null;
        for (int i9 = 0; i9 < size; i9++) {
            l0.k kVar = (l0.k) this.f9670b.get(i9);
            try {
                if (kVar.b(cVar.a(), jVar)) {
                    sVarA = kVar.a(cVar.a(), i7, i8, jVar);
                }
            } catch (IOException e8) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + kVar, e8);
                }
                list.add(e8);
            }
            if (sVarA != null) {
                break;
            }
        }
        if (sVarA != null) {
            return sVarA;
        }
        throw new o(this.f9673e, new ArrayList(list));
    }

    public s a(m0.c cVar, int i7, int i8, l0.j jVar, a aVar) {
        return this.f9671c.a(aVar.a(b(cVar, i7, i8, jVar)));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f9669a + ", decoders=" + this.f9670b + ", transcoder=" + this.f9671c + '}';
    }
}
