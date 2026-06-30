package p0;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class h implements p0.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f10003a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f10004b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f10005c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f10006d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f10008f;

    private static final class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f10009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f10010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Class f10011c;

        a(b bVar) {
            this.f10009a = bVar;
        }

        @Override // p0.k
        public void a() {
            this.f10009a.c(this);
        }

        void b(int i7, Class cls) {
            this.f10010b = i7;
            this.f10011c = cls;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f10010b == aVar.f10010b && this.f10011c == aVar.f10011c;
        }

        public int hashCode() {
            int i7 = this.f10010b * 31;
            Class cls = this.f10011c;
            return i7 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            return "Key{size=" + this.f10010b + "array=" + this.f10011c + '}';
        }
    }

    private static final class b extends c {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p0.c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public a a() {
            return new a(this);
        }

        a e(int i7, Class cls) {
            a aVar = (a) b();
            aVar.b(i7, cls);
            return aVar;
        }
    }

    public h(int i7) {
        this.f10007e = i7;
    }

    private void e(int i7, Class cls) {
        NavigableMap navigableMapK = k(cls);
        Integer num = (Integer) navigableMapK.get(Integer.valueOf(i7));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapK.remove(Integer.valueOf(i7));
                return;
            } else {
                navigableMapK.put(Integer.valueOf(i7), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i7 + ", this: " + this);
    }

    private void f() {
        g(this.f10007e);
    }

    private void g(int i7) {
        while (this.f10008f > i7) {
            Object objF = this.f10003a.f();
            j1.h.d(objF);
            p0.a aVarH = h(objF);
            this.f10008f -= aVarH.a(objF) * aVarH.b();
            e(aVarH.a(objF), objF.getClass());
            if (Log.isLoggable(aVarH.getTag(), 2)) {
                Log.v(aVarH.getTag(), "evicted: " + aVarH.a(objF));
            }
        }
    }

    private p0.a h(Object obj) {
        return i(obj.getClass());
    }

    private p0.a i(Class cls) {
        p0.a eVar = (p0.a) this.f10006d.get(cls);
        if (eVar == null) {
            if (cls.equals(int[].class)) {
                eVar = new g();
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: " + cls.getSimpleName());
                }
                eVar = new e();
            }
            this.f10006d.put(cls, eVar);
        }
        return eVar;
    }

    private Object j(a aVar) {
        return this.f10003a.a(aVar);
    }

    private NavigableMap k(Class cls) {
        NavigableMap navigableMap = (NavigableMap) this.f10005c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.f10005c.put(cls, treeMap);
        return treeMap;
    }

    private boolean l() {
        int i7 = this.f10008f;
        return i7 == 0 || this.f10007e / i7 >= 2;
    }

    private boolean m(int i7) {
        return i7 <= this.f10007e / 2;
    }

    private boolean n(int i7, Integer num) {
        return num != null && (l() || num.intValue() <= i7 * 8);
    }

    @Override // p0.b
    public synchronized void a(int i7) {
        try {
            if (i7 >= 40) {
                b();
            } else if (i7 >= 20) {
                g(this.f10007e / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p0.b
    public synchronized void b() {
        g(0);
    }

    @Override // p0.b
    public synchronized void c(Object obj, Class cls) {
        p0.a aVarI = i(cls);
        int iA = aVarI.a(obj);
        int iB = aVarI.b() * iA;
        if (m(iB)) {
            a aVarE = this.f10004b.e(iA, cls);
            this.f10003a.d(aVarE, obj);
            NavigableMap navigableMapK = k(cls);
            Integer num = (Integer) navigableMapK.get(Integer.valueOf(aVarE.f10010b));
            Integer numValueOf = Integer.valueOf(aVarE.f10010b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapK.put(numValueOf, Integer.valueOf(iIntValue));
            this.f10008f += iB;
            f();
        }
    }

    @Override // p0.b
    public Object d(int i7, Class cls) {
        Object objJ;
        p0.a aVarI = i(cls);
        synchronized (this) {
            try {
                Integer num = (Integer) k(cls).ceilingKey(Integer.valueOf(i7));
                objJ = j(n(i7, num) ? this.f10004b.e(num.intValue(), cls) : this.f10004b.e(i7, cls));
                if (objJ != null) {
                    this.f10008f -= aVarI.a(objJ) * aVarI.b();
                    e(aVarI.a(objJ), cls);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objJ != null) {
            return objJ;
        }
        if (Log.isLoggable(aVarI.getTag(), 2)) {
            Log.v(aVarI.getTag(), "Allocated " + i7 + " bytes");
        }
        return aVarI.newArray(i7);
    }
}
