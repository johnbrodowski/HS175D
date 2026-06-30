package i0;

import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import l0.l;
import m0.c;
import o0.q;
import o0.s;
import t0.n;
import t0.o;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f8412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e1.a f8413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e1.e f8414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e1.f f8415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final m0.d f8416e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b1.e f8417f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e1.b f8418g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e1.d f8419h = new e1.d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final e1.c f8420i = new e1.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Pools.Pool f8421j;

    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    public static class c extends a {
        public c(Object obj) {
            super("Failed to find any ModelLoaders for model: " + obj);
        }

        public c(Class cls, Class cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class d extends a {
        public d(Class cls) {
            super("Failed to find result encoder for resource class: " + cls);
        }
    }

    public static class e extends a {
        public e(Class cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public h() {
        Pools.Pool poolF = k1.a.f();
        this.f8421j = poolF;
        this.f8412a = new o(poolF);
        this.f8413b = new e1.a();
        this.f8414c = new e1.e();
        this.f8415d = new e1.f();
        this.f8416e = new m0.d();
        this.f8417f = new b1.e();
        this.f8418g = new e1.b();
    }

    private List c(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f8414c.c(cls, cls2)) {
            for (Class cls5 : this.f8417f.b(cls4, cls3)) {
                arrayList.add(new o0.g(cls, cls4, cls5, this.f8414c.b(cls, cls4), this.f8417f.a(cls4, cls5), this.f8421j));
            }
        }
        return arrayList;
    }

    public h a(Class cls, Class cls2, l0.k kVar) {
        this.f8414c.a(kVar, cls, cls2);
        return this;
    }

    public h b(Class cls, Class cls2, n nVar) {
        this.f8412a.a(cls, cls2, nVar);
        return this;
    }

    public List d() {
        List listB = this.f8418g.b();
        if (listB.isEmpty()) {
            throw new b();
        }
        return listB;
    }

    public q e(Class cls, Class cls2, Class cls3) {
        q qVarB = this.f8420i.b(cls, cls2, cls3);
        if (qVarB == null && !this.f8420i.a(cls, cls2, cls3)) {
            List listC = c(cls, cls2, cls3);
            qVarB = listC.isEmpty() ? null : new q(cls, cls2, cls3, listC, this.f8421j);
            this.f8420i.d(cls, cls2, cls3, qVarB);
        }
        return qVarB;
    }

    public List f(Object obj) {
        List listD = this.f8412a.d(obj);
        if (listD.isEmpty()) {
            throw new c(obj);
        }
        return listD;
    }

    public List g(Class cls, Class cls2, Class cls3) {
        List listA = this.f8419h.a(cls, cls2);
        if (listA == null) {
            listA = new ArrayList();
            Iterator it = this.f8412a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class cls4 : this.f8414c.c((Class) it.next(), cls2)) {
                    if (!this.f8417f.b(cls4, cls3).isEmpty() && !listA.contains(cls4)) {
                        listA.add(cls4);
                    }
                }
            }
            this.f8419h.b(cls, cls2, Collections.unmodifiableList(listA));
        }
        return listA;
    }

    public l h(s sVar) {
        l lVarB = this.f8415d.b(sVar.c());
        if (lVarB != null) {
            return lVarB;
        }
        throw new d(sVar.c());
    }

    public m0.c i(Object obj) {
        return this.f8416e.a(obj);
    }

    public l0.d j(Object obj) {
        l0.d dVarB = this.f8413b.b(obj.getClass());
        if (dVarB != null) {
            return dVarB;
        }
        throw new e(obj.getClass());
    }

    public boolean k(s sVar) {
        return this.f8415d.b(sVar.c()) != null;
    }

    public h l(Class cls, Class cls2, l0.k kVar) {
        this.f8414c.d(kVar, cls, cls2);
        return this;
    }

    public h m(Class cls, Class cls2, b1.d dVar) {
        this.f8417f.c(cls, cls2, dVar);
        return this;
    }

    public h n(Class cls, l0.d dVar) {
        this.f8413b.a(cls, dVar);
        return this;
    }

    public h o(Class cls, l lVar) {
        this.f8415d.a(cls, lVar);
        return this;
    }

    public h p(l0.f fVar) {
        this.f8418g.a(fVar);
        return this;
    }

    public h q(c.a aVar) {
        this.f8416e.b(aVar);
        return this;
    }
}
