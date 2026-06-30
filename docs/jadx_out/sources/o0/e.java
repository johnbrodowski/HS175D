package o0;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import o0.f;
import t0.m;

/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f9605a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f9606b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i0.e f9607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f9608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Class f9611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f.e f9612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l0.j f9613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map f9614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Class f9615k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f9616l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f9617m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private l0.h f9618n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i0.g f9619o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private h f9620p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f9621q;

    e() {
    }

    void a() {
        this.f9607c = null;
        this.f9608d = null;
        this.f9618n = null;
        this.f9611g = null;
        this.f9615k = null;
        this.f9613i = null;
        this.f9619o = null;
        this.f9614j = null;
        this.f9620p = null;
        this.f9605a.clear();
        this.f9616l = false;
        this.f9606b.clear();
        this.f9617m = false;
    }

    List b() {
        if (!this.f9617m) {
            this.f9617m = true;
            this.f9606b.clear();
            List listF = f();
            int size = listF.size();
            for (int i7 = 0; i7 < size; i7++) {
                m.a aVar = (m.a) listF.get(i7);
                if (!this.f9606b.contains(aVar.f10696a)) {
                    this.f9606b.add(aVar.f10696a);
                }
                for (int i8 = 0; i8 < aVar.f10697b.size(); i8++) {
                    if (!this.f9606b.contains(aVar.f10697b.get(i8))) {
                        this.f9606b.add(aVar.f10697b.get(i8));
                    }
                }
            }
        }
        return this.f9606b;
    }

    q0.a c() {
        return this.f9612h.a();
    }

    h d() {
        return this.f9620p;
    }

    int e() {
        return this.f9610f;
    }

    List f() {
        if (!this.f9616l) {
            this.f9616l = true;
            this.f9605a.clear();
            List listF = this.f9607c.e().f(this.f9608d);
            int size = listF.size();
            for (int i7 = 0; i7 < size; i7++) {
                m.a aVarA = ((t0.m) listF.get(i7)).a(this.f9608d, this.f9609e, this.f9610f, this.f9613i);
                if (aVarA != null) {
                    this.f9605a.add(aVarA);
                }
            }
        }
        return this.f9605a;
    }

    q g(Class cls) {
        return this.f9607c.e().e(cls, this.f9611g, this.f9615k);
    }

    List h(File file) {
        return this.f9607c.e().f(file);
    }

    l0.j i() {
        return this.f9613i;
    }

    i0.g j() {
        return this.f9619o;
    }

    List k() {
        return this.f9607c.e().g(this.f9608d.getClass(), this.f9611g, this.f9615k);
    }

    l0.l l(s sVar) {
        return this.f9607c.e().h(sVar);
    }

    l0.h m() {
        return this.f9618n;
    }

    l0.d n(Object obj) {
        return this.f9607c.e().j(obj);
    }

    l0.m o(Class cls) {
        l0.m mVar = (l0.m) this.f9614j.get(cls);
        if (mVar != null) {
            return mVar;
        }
        if (!this.f9614j.isEmpty() || !this.f9621q) {
            return v0.b.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    int p() {
        return this.f9609e;
    }

    boolean q(Class cls) {
        return g(cls) != null;
    }

    e r(i0.e eVar, Object obj, l0.h hVar, int i7, int i8, h hVar2, Class cls, Class cls2, i0.g gVar, l0.j jVar, Map map, boolean z7, f.e eVar2) {
        this.f9607c = eVar;
        this.f9608d = obj;
        this.f9618n = hVar;
        this.f9609e = i7;
        this.f9610f = i8;
        this.f9620p = hVar2;
        this.f9611g = cls;
        this.f9612h = eVar2;
        this.f9615k = cls2;
        this.f9619o = gVar;
        this.f9613i = jVar;
        this.f9614j = map;
        this.f9621q = z7;
        return this;
    }

    boolean s(s sVar) {
        return this.f9607c.e().k(sVar);
    }

    boolean t(l0.h hVar) {
        List listF = f();
        int size = listF.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (((m.a) listF.get(i7)).f10696a.equals(hVar)) {
                return true;
            }
        }
        return false;
    }
}
