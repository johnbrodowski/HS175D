package d0;

import f0.m;
import f0.t;
import f0.z;
import o.a;
import o.i;

/* JADX INFO: loaded from: classes.dex */
public class j implements f0.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Class[] f7150d = {o.a.class, n.b.class, f.class, e0.c.class, e0.d.class, e0.e.class, e0.f.class, d0.a.class, d0.b.class, d0.c.class, d0.d.class, d0.e.class, d0.f.class, g.class, h.class, i.class, k.class, l.class, m.class, n.class, o.class, p.class, q.class, r.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    t f7151a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    o.i f7152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f7153c;

    class a extends f0.m {
        a() {
        }

        @Override // f0.m
        protected boolean g(Class cls, String str) {
            return str.equals("parent");
        }

        @Override // f0.m
        public void i(Object obj, f0.o oVar) {
            if (oVar.s("parent")) {
                String str = (String) l("parent", String.class, oVar);
                Class<?> superclass = obj.getClass();
                do {
                    try {
                        c(j.this.g(str, superclass), obj);
                    } catch (f0.j unused) {
                        superclass = superclass.getSuperclass();
                    }
                } while (superclass != Object.class);
                z zVar = new z("Unable to find parent resource with name: " + str);
                zVar.a(oVar.f7952f.Q());
                throw zVar;
            }
            super.i(obj, oVar);
        }

        @Override // f0.m
        public Object k(Class cls, Class cls2, f0.o oVar) {
            return (oVar == null || !oVar.D() || h0.b.e(CharSequence.class, cls)) ? super.k(cls, cls2, oVar) : j.this.g(oVar.j(), cls);
        }
    }

    class b extends m.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f7155a;

        b(j jVar) {
            this.f7155a = jVar;
        }

        private void c(f0.m mVar, Class cls, f0.o oVar) {
            Class cls2 = cls == f.class ? e0.b.class : cls;
            for (f0.o oVar2 = oVar.f7952f; oVar2 != null; oVar2 = oVar2.f7954h) {
                Object objJ = mVar.j(cls, oVar2);
                if (objJ != null) {
                    try {
                        j.this.e(oVar2.f7951e, objJ, cls2);
                        if (cls2 != e0.b.class && h0.b.e(e0.b.class, cls2)) {
                            j.this.e(oVar2.f7951e, objJ, e0.b.class);
                        }
                    } catch (Exception e8) {
                        throw new z("Error reading " + h0.b.d(cls) + ": " + oVar2.f7951e, e8);
                    }
                }
            }
        }

        @Override // f0.m.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(f0.m mVar, f0.o oVar, Class cls) {
            for (f0.o oVar2 = oVar.f7952f; oVar2 != null; oVar2 = oVar2.f7954h) {
                try {
                    Class clsE = mVar.e(oVar2.G());
                    if (clsE == null) {
                        clsE = h0.b.a(oVar2.G());
                    }
                    c(mVar, clsE, oVar2);
                } catch (h0.e e8) {
                    throw new z(e8);
                }
            }
            return this.f7155a;
        }
    }

    class c extends m.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m.a f7157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j f7158b;

        c(m.a aVar, j jVar) {
            this.f7157a = aVar;
            this.f7158b = jVar;
        }

        @Override // f0.m.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public o.a a(f0.m mVar, f0.o oVar, Class cls) {
            o.a aVar;
            String str = (String) mVar.l("file", String.class, oVar);
            int iIntValue = ((Integer) mVar.m("scaledSize", Integer.TYPE, -1, oVar)).intValue();
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = (Boolean) mVar.m("flip", Boolean.class, bool, oVar);
            Boolean bool3 = (Boolean) mVar.m("markupEnabled", Boolean.class, bool, oVar);
            m.a aVarA = this.f7157a.i().a(str);
            if (!aVarA.c()) {
                aVarA = f.f.f7820d.a(str);
            }
            if (!aVarA.c()) {
                throw new z("Font file not found: " + aVarA);
            }
            String strH = aVarA.h();
            try {
                f0.a aVarL = this.f7158b.l(strH);
                if (aVarL != null) {
                    aVar = new o.a(new a.C0094a(aVarA, bool2.booleanValue()), aVarL, true);
                } else {
                    o.j jVar = (o.j) this.f7158b.q(strH, o.j.class);
                    if (jVar != null) {
                        aVar = new o.a(aVarA, jVar, bool2.booleanValue());
                    } else {
                        m.a aVarA2 = aVarA.i().a(strH + ".png");
                        aVar = aVarA2.c() ? new o.a(aVarA, aVarA2, bool2.booleanValue()) : new o.a(aVarA, bool2.booleanValue());
                    }
                }
                aVar.f().f9401q = bool3.booleanValue();
                if (iIntValue != -1) {
                    aVar.f().h(iIntValue / aVar.e());
                }
                return aVar;
            } catch (RuntimeException e8) {
                throw new z("Error loading bitmap font: " + aVarA, e8);
            }
        }
    }

    class d extends m.b {
        d() {
        }

        @Override // f0.m.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public n.b a(f0.m mVar, f0.o oVar, Class cls) {
            if (oVar.D()) {
                return (n.b) j.this.g(oVar.j(), n.b.class);
            }
            String str = (String) mVar.m("hex", String.class, null, oVar);
            if (str != null) {
                return n.b.h(str);
            }
            Class cls2 = Float.TYPE;
            return new n.b(((Float) mVar.m("r", cls2, Float.valueOf(0.0f), oVar)).floatValue(), ((Float) mVar.m("g", cls2, Float.valueOf(0.0f), oVar)).floatValue(), ((Float) mVar.m("b", cls2, Float.valueOf(0.0f), oVar)).floatValue(), ((Float) mVar.m("a", cls2, Float.valueOf(1.0f), oVar)).floatValue());
        }
    }

    class e extends m.b {
        e() {
        }

        @Override // f0.m.d
        public Object a(f0.m mVar, f0.o oVar, Class cls) {
            String str = (String) mVar.l("name", String.class, oVar);
            n.b bVar = (n.b) mVar.l("color", n.b.class, oVar);
            if (bVar == null) {
                throw new z("TintedDrawable missing color: " + oVar);
            }
            e0.b bVarP = j.this.p(str, bVar);
            if (bVarP instanceof e0.a) {
                ((e0.a) bVarP).l(oVar.f7951e + " (" + str + ", " + bVar + ")");
            }
            return bVarP;
        }
    }

    public static class f {
    }

    public j(o.i iVar) {
        Class[] clsArr = f7150d;
        this.f7153c = new t(clsArr.length);
        for (Class cls : clsArr) {
            this.f7153c.l(cls.getSimpleName(), cls);
        }
        this.f7152b = iVar;
        f(iVar);
    }

    @Override // f0.f
    public void dispose() {
        o.i iVar = this.f7152b;
        if (iVar != null) {
            iVar.dispose();
        }
        t.e it = this.f7151a.t().iterator();
        while (it.hasNext()) {
            t.e it2 = ((t) it.next()).t().iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next instanceof f0.f) {
                    ((f0.f) next).dispose();
                }
            }
        }
    }

    public void e(String str, Object obj, Class cls) {
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        if (obj == null) {
            throw new IllegalArgumentException("resource cannot be null.");
        }
        t tVar = (t) this.f7151a.d(cls);
        if (tVar == null) {
            tVar = new t((cls == o.j.class || cls == e0.b.class || cls == o.h.class) ? 256 : 64);
            this.f7151a.l(cls, tVar);
        }
        tVar.l(str, obj);
    }

    public void f(o.i iVar) {
        f0.a aVarE = iVar.e();
        int i7 = aVarE.f7834b;
        for (int i8 = 0; i8 < i7; i8++) {
            i.b bVar = (i.b) aVarE.get(i8);
            String str = bVar.f9542i;
            if (bVar.f9541h != -1) {
                str = str + "_" + bVar.f9541h;
            }
            e(str, bVar, o.j.class);
        }
    }

    public Object g(String str, Class cls) {
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        if (cls == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        if (cls == e0.b.class) {
            return h(str);
        }
        if (cls == o.j.class) {
            return k(str);
        }
        if (cls == o.c.class) {
            return j(str);
        }
        if (cls == o.h.class) {
            return m(str);
        }
        t tVar = (t) this.f7151a.d(cls);
        if (tVar == null) {
            throw new f0.j("No " + cls.getName() + " registered with name: " + str);
        }
        Object objD = tVar.d(str);
        if (objD != null) {
            return objD;
        }
        throw new f0.j("No " + cls.getName() + " registered with name: " + str);
    }

    public e0.b h(String str) {
        e0.b dVar;
        e0.b dVar2;
        e0.b eVar = (e0.b) q(str, e0.b.class);
        if (eVar != null) {
            return eVar;
        }
        try {
            o.j jVarK = k(str);
            if (jVarK instanceof i.b) {
                i.b bVar = (i.b) jVarK;
                if (bVar.f9551r != null) {
                    dVar2 = new e0.c(j(str));
                } else if (bVar.f9549p || bVar.f9545l != bVar.f9547n || bVar.f9546m != bVar.f9548o) {
                    dVar2 = new e0.d(m(str));
                }
                eVar = dVar2;
            }
            if (eVar == null) {
                eVar = new e0.e(jVarK);
            }
        } catch (f0.j unused) {
        }
        if (eVar == null) {
            o.c cVar = (o.c) q(str, o.c.class);
            if (cVar != null) {
                dVar = new e0.c(cVar);
            } else {
                o.h hVar = (o.h) q(str, o.h.class);
                if (hVar == null) {
                    throw new f0.j("No Drawable, NinePatch, TextureRegion, Texture, or Sprite registered with name: " + str);
                }
                dVar = new e0.d(hVar);
            }
            eVar = dVar;
        }
        if (eVar instanceof e0.a) {
            ((e0.a) eVar).l(str);
        }
        e(str, eVar, e0.b.class);
        return eVar;
    }

    protected f0.m i(m.a aVar) {
        a aVar2 = new a();
        aVar2.o(null);
        aVar2.p(false);
        aVar2.n(j.class, new b(this));
        aVar2.n(o.a.class, new c(aVar, this));
        aVar2.n(n.b.class, new d());
        aVar2.n(f.class, new e());
        t.a it = this.f7153c.iterator();
        while (it.hasNext()) {
            t.b bVar = (t.b) it.next();
            aVar2.a((String) bVar.f8020a, (Class) bVar.f8021b);
        }
        return aVar2;
    }

    public o.c j(String str) {
        int[] iArr;
        o.c cVar = (o.c) q(str, o.c.class);
        if (cVar != null) {
            return cVar;
        }
        try {
            o.j jVarK = k(str);
            if ((jVarK instanceof i.b) && (iArr = ((i.b) jVarK).f9551r) != null) {
                cVar = new o.c(jVarK, iArr[0], iArr[1], iArr[2], iArr[3]);
                if (((i.b) jVarK).f9552s != null) {
                    cVar.m(r2[0], r2[1], r2[2], r2[3]);
                }
            }
            if (cVar == null) {
                cVar = new o.c(jVarK);
            }
            e(str, cVar, o.c.class);
            return cVar;
        } catch (f0.j unused) {
            throw new f0.j("No NinePatch, TextureRegion, or Texture registered with name: " + str);
        }
    }

    public o.j k(String str) {
        o.j jVar = (o.j) q(str, o.j.class);
        if (jVar != null) {
            return jVar;
        }
        n.l lVar = (n.l) q(str, n.l.class);
        if (lVar != null) {
            o.j jVar2 = new o.j(lVar);
            e(str, jVar2, o.j.class);
            return jVar2;
        }
        throw new f0.j("No TextureRegion or Texture registered with name: " + str);
    }

    public f0.a l(String str) {
        o.j jVar = (o.j) q(str + "_0", o.j.class);
        if (jVar == null) {
            return null;
        }
        f0.a aVar = new f0.a();
        int i7 = 1;
        while (jVar != null) {
            aVar.a(jVar);
            jVar = (o.j) q(str + "_" + i7, o.j.class);
            i7++;
        }
        return aVar;
    }

    public o.h m(String str) {
        o.h hVar = (o.h) q(str, o.h.class);
        if (hVar != null) {
            return hVar;
        }
        try {
            o.j jVarK = k(str);
            if (jVarK instanceof i.b) {
                i.b bVar = (i.b) jVarK;
                if (bVar.f9549p || bVar.f9545l != bVar.f9547n || bVar.f9546m != bVar.f9548o) {
                    hVar = new i.c(bVar);
                }
            }
            if (hVar == null) {
                hVar = new o.h(jVarK);
            }
            e(str, hVar, o.h.class);
            return hVar;
        } catch (f0.j unused) {
            throw new f0.j("No NinePatch, TextureRegion, or Texture registered with name: " + str);
        }
    }

    public void n(m.a aVar) {
        try {
            i(aVar).d(j.class, aVar);
        } catch (z e8) {
            throw new z("Error reading file: " + aVar, e8);
        }
    }

    public e0.b o(e0.b bVar, n.b bVar2) {
        e0.b bVarP;
        if (bVar instanceof e0.e) {
            bVarP = ((e0.e) bVar).p(bVar2);
        } else if (bVar instanceof e0.c) {
            bVarP = ((e0.c) bVar).q(bVar2);
        } else {
            if (!(bVar instanceof e0.d)) {
                throw new f0.j("Unable to copy, unknown drawable type: " + bVar.getClass());
            }
            bVarP = ((e0.d) bVar).p(bVar2);
        }
        if (bVarP instanceof e0.a) {
            e0.a aVar = (e0.a) bVarP;
            if (bVar instanceof e0.a) {
                aVar.l(((e0.a) bVar).g() + " (" + bVar2 + ")");
            } else {
                aVar.l(" (" + bVar2 + ")");
            }
        }
        return bVarP;
    }

    public e0.b p(String str, n.b bVar) {
        return o(h(str), bVar);
    }

    public Object q(String str, Class cls) {
        if (str == null) {
            throw new IllegalArgumentException("name cannot be null.");
        }
        if (cls == null) {
            throw new IllegalArgumentException("type cannot be null.");
        }
        t tVar = (t) this.f7151a.d(cls);
        if (tVar == null) {
            return null;
        }
        return tVar.d(str);
    }
}
