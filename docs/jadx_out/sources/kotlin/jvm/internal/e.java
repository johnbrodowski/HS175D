package kotlin.jvm.internal;

import h6.b0;
import h6.c0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class e implements t6.c, d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8831b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f8832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final HashMap f8833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final HashMap f8834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final HashMap f8835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map f8836g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f8837a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    static {
        List listH = h6.l.h(q6.a.class, Function1.class, q6.o.class, q6.p.class, q6.q.class, q6.r.class, q6.s.class, q6.t.class, q6.u.class, q6.v.class, q6.b.class, q6.c.class, q6.d.class, q6.e.class, q6.f.class, q6.g.class, q6.h.class, q6.i.class, q6.j.class, q6.k.class, q6.l.class, q6.m.class, q6.n.class);
        ArrayList arrayList = new ArrayList(h6.m.o(listH, 10));
        int i7 = 0;
        for (Object obj : listH) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                h6.l.n();
            }
            arrayList.add(g6.n.a((Class) obj, Integer.valueOf(i7)));
            i7 = i8;
        }
        f8832c = c0.g(arrayList);
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        f8833d = map;
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        f8834e = map2;
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        j.d(collectionValues, "primitiveFqNames.values");
        for (String kotlinName : collectionValues) {
            StringBuilder sb = new StringBuilder();
            sb.append("kotlin.jvm.internal.");
            j.d(kotlinName, "kotlinName");
            sb.append(v6.q.o0(kotlinName, '.', null, 2, null));
            sb.append("CompanionObject");
            g6.j jVarA = g6.n.a(sb.toString(), j.l(kotlinName, ".Companion"));
            map3.put(jVarA.c(), jVarA.d());
        }
        for (Map.Entry entry : f8832c.entrySet()) {
            map3.put(((Class) entry.getKey()).getName(), j.l("kotlin.Function", Integer.valueOf(((Number) entry.getValue()).intValue())));
        }
        f8835f = map3;
        LinkedHashMap linkedHashMap = new LinkedHashMap(b0.a(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), v6.q.o0((String) entry2.getValue(), '.', null, 2, null));
        }
        f8836g = linkedHashMap;
    }

    public e(Class jClass) {
        j.e(jClass, "jClass");
        this.f8837a = jClass;
    }

    @Override // kotlin.jvm.internal.d
    public Class a() {
        return this.f8837a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof e) && j.a(p6.a.a(this), p6.a.a((t6.c) obj));
    }

    public int hashCode() {
        return p6.a.a(this).hashCode();
    }

    public String toString() {
        return j.l(a().toString(), " (Kotlin reflection is not available)");
    }
}
