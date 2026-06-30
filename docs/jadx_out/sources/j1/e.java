package j1;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8591c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f8589a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8592d = 0;

    public e(int i7) {
        this.f8590b = i7;
        this.f8591c = i7;
    }

    private void f() {
        m(this.f8591c);
    }

    public void b() {
        m(0);
    }

    public synchronized Object g(Object obj) {
        return this.f8589a.get(obj);
    }

    public synchronized int h() {
        return this.f8592d;
    }

    protected int i(Object obj) {
        return 1;
    }

    public synchronized Object k(Object obj, Object obj2) {
        if (i(obj2) >= this.f8591c) {
            j(obj, obj2);
            return null;
        }
        Object objPut = this.f8589a.put(obj, obj2);
        if (obj2 != null) {
            this.f8592d += i(obj2);
        }
        if (objPut != null) {
            this.f8592d -= i(objPut);
        }
        f();
        return objPut;
    }

    public synchronized Object l(Object obj) {
        Object objRemove;
        objRemove = this.f8589a.remove(obj);
        if (objRemove != null) {
            this.f8592d -= i(objRemove);
        }
        return objRemove;
    }

    protected synchronized void m(int i7) {
        while (this.f8592d > i7) {
            Map.Entry entry = (Map.Entry) this.f8589a.entrySet().iterator().next();
            Object value = entry.getValue();
            this.f8592d -= i(value);
            Object key = entry.getKey();
            this.f8589a.remove(key);
            j(key, value);
        }
    }

    protected void j(Object obj, Object obj2) {
    }
}
