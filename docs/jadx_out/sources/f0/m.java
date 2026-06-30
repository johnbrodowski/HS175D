package f0;

import f0.t;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f7918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7919f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f7921h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f7922i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7914a = "class";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f7915b = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7920g = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final t f7923j = new t();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final t f7924k = new t();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final t f7925l = new t();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final t f7926m = new t();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final t f7927n = new t();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object[] f7928o = {null};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object[] f7929p = {null};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p f7916c = p.minimal;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h0.d f7930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Class f7931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f7932c;

        public a(h0.d dVar) {
            this.f7930a = dVar;
            this.f7931b = dVar.c((h0.b.e(t.class, dVar.e()) || h0.b.e(Map.class, dVar.e())) ? 1 : 0);
            this.f7932c = dVar.g(Deprecated.class);
        }
    }

    public static abstract class b implements d {
    }

    public interface c {
    }

    public interface d {
        Object a(m mVar, o oVar, Class cls);
    }

    private String b(Enum r22) {
        return this.f7920g ? r22.name() : r22.toString();
    }

    private v f(Class cls) {
        v vVar = (v) this.f7923j.d(cls);
        if (vVar != null) {
            return vVar;
        }
        f0.a aVar = new f0.a();
        for (Class superclass = cls; superclass != Object.class; superclass = superclass.getSuperclass()) {
            aVar.a(superclass);
        }
        ArrayList arrayList = new ArrayList();
        for (int i7 = aVar.f7834b - 1; i7 >= 0; i7--) {
            Collections.addAll(arrayList, h0.b.c((Class) aVar.get(i7)));
        }
        v vVar2 = new v(arrayList.size());
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            h0.d dVar = (h0.d) arrayList.get(i8);
            if (!dVar.j() && !dVar.h() && !dVar.i()) {
                if (dVar.f()) {
                    vVar2.l(dVar.d(), new a(dVar));
                } else {
                    try {
                        dVar.l(true);
                        vVar2.l(dVar.d(), new a(dVar));
                    } catch (AccessControlException unused) {
                    }
                }
            }
        }
        if (this.f7921h) {
            vVar2.f8044s.k();
        }
        this.f7923j.l(cls, vVar2);
        return vVar2;
    }

    public void a(String str, Class cls) {
        this.f7924k.l(str, cls);
        this.f7925l.l(cls, str);
    }

    public void c(Object obj, Object obj2) {
        v vVarF = f(obj2.getClass());
        t.a it = f(obj.getClass()).iterator();
        while (it.hasNext()) {
            t.b bVar = (t.b) it.next();
            a aVar = (a) vVarF.d((String) bVar.f8020a);
            h0.d dVar = ((a) bVar.f8021b).f7930a;
            if (aVar == null) {
                throw new z("To object is missing field: " + ((String) bVar.f8020a));
            }
            try {
                aVar.f7930a.k(obj2, dVar.a(obj));
            } catch (h0.e e8) {
                throw new z("Error copying field: " + dVar.d(), e8);
            }
        }
    }

    public Object d(Class cls, m.a aVar) {
        try {
            return k(cls, null, new n().a(aVar));
        } catch (Exception e8) {
            throw new z("Error reading file: " + aVar, e8);
        }
    }

    public Class e(String str) {
        return (Class) this.f7924k.d(str);
    }

    protected boolean g(Class cls, String str) {
        return false;
    }

    protected Object h(Class cls) {
        try {
            return h0.b.h(cls);
        } catch (Exception e8) {
            e = e8;
            try {
                h0.c cVarB = h0.b.b(cls, new Class[0]);
                cVarB.c(true);
                return cVarB.b(new Object[0]);
            } catch (h0.e unused) {
                if (h0.b.e(Enum.class, cls)) {
                    if (cls.getEnumConstants() == null) {
                        cls = cls.getSuperclass();
                    }
                    return cls.getEnumConstants()[0];
                }
                if (cls.isArray()) {
                    throw new z("Encountered JSON object when expected array of type: " + cls.getName(), e);
                }
                if (!h0.b.f(cls) || h0.b.g(cls)) {
                    throw new z("Class cannot be created (missing no-arg constructor): " + cls.getName(), e);
                }
                throw new z("Class cannot be created (non-static member class): " + cls.getName(), e);
            } catch (SecurityException unused2) {
                throw new z("Error constructing instance of class: " + cls.getName(), e);
            } catch (Exception e9) {
                e = e9;
                throw new z("Error constructing instance of class: " + cls.getName(), e);
            }
        }
    }

    public void i(Object obj, o oVar) {
        Class<?> cls = obj.getClass();
        v vVarF = f(cls);
        for (o oVar2 = oVar.f7952f; oVar2 != null; oVar2 = oVar2.f7954h) {
            a aVar = (a) vVarF.d(oVar2.G().replace(" ", "_"));
            if (aVar == null) {
                if (!oVar2.f7951e.equals(this.f7914a) && !this.f7917d && !g(cls, oVar2.f7951e)) {
                    z zVar = new z("Field not found: " + oVar2.f7951e + " (" + cls.getName() + ")");
                    zVar.a(oVar2.Q());
                    throw zVar;
                }
            } else if (!this.f7918e || this.f7919f || !aVar.f7932c) {
                h0.d dVar = aVar.f7930a;
                try {
                    dVar.k(obj, k(dVar.e(), aVar.f7931b, oVar2));
                } catch (z e8) {
                    e8.a(dVar.d() + " (" + cls.getName() + ")");
                    throw e8;
                } catch (h0.e e9) {
                    throw new z("Error accessing field: " + dVar.d() + " (" + cls.getName() + ")", e9);
                } catch (RuntimeException e10) {
                    z zVar2 = new z(e10);
                    zVar2.a(oVar2.Q());
                    zVar2.a(dVar.d() + " (" + cls.getName() + ")");
                    throw zVar2;
                }
            }
        }
    }

    public Object j(Class cls, o oVar) {
        return k(cls, null, oVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:172:0x028b, code lost:
    
        if (r2 != r4) goto L187;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x03be A[RETURN] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object k(java.lang.Class r22, java.lang.Class r23, f0.o r24) {
        /*
            Method dump skipped, instruction units count: 960
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.m.k(java.lang.Class, java.lang.Class, f0.o):java.lang.Object");
    }

    public Object l(String str, Class cls, o oVar) {
        return k(cls, null, oVar.l(str));
    }

    public Object m(String str, Class cls, Object obj, o oVar) {
        o oVarL = oVar.l(str);
        return oVarL == null ? obj : k(cls, null, oVarL);
    }

    public void n(Class cls, d dVar) {
        this.f7926m.l(cls, dVar);
    }

    public void o(String str) {
        this.f7914a = str;
    }

    public void p(boolean z7) {
        this.f7915b = z7;
    }
}
