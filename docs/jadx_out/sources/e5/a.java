package e5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long[] f7772a = new long[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b5.a f7773b = new C0066a();

    public static List a(Collection collection, Object obj, b5.b bVar) {
        if (collection == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(collection);
        boolean z7 = false;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            if (((Boolean) bVar.apply(arrayList.get(i7), obj)).booleanValue()) {
                arrayList.set(i7, obj);
                z7 = true;
            }
        }
        if (!z7) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static List b(List... listArr) {
        if (listArr == null || listArr.length == 0) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (List list : new CopyOnWriteArrayList(listArr)) {
            if (i(list)) {
                Iterator it = new CopyOnWriteArrayList(list).iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
        }
        return arrayList;
    }

    public static List c(List list) {
        if (list == null) {
            return new ArrayList();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(list);
        ArrayList arrayList = new ArrayList(copyOnWriteArrayList.size());
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static Map d(Map map) {
        if (map == null) {
            return new HashMap();
        }
        Map mapSynchronizedMap = Collections.synchronizedMap(map);
        HashMap map2 = new HashMap();
        map2.putAll(mapSynchronizedMap);
        return map2;
    }

    public static List e(List list) {
        return g(list) ? new ArrayList() : list;
    }

    public static List f(Collection collection, b5.a aVar) {
        if (collection == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (((Boolean) aVar.apply(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static boolean g(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    public static boolean h(Object[] objArr) {
        return objArr == null || objArr.length == 0;
    }

    public static boolean i(Collection collection) {
        return !g(collection);
    }

    public static boolean j(Object[] objArr) {
        return !h(objArr);
    }

    public static List k(Collection collection, b5.a aVar) {
        if (collection == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(aVar.apply(it.next()));
        }
        return arrayList;
    }

    public static List l(List list) {
        return Collections.unmodifiableList(e(list));
    }

    /* JADX INFO: renamed from: e5.a$a, reason: collision with other inner class name */
    static class C0066a implements b5.a {
        C0066a() {
        }

        @Override // b5.a
        public Object apply(Object obj) {
            return obj;
        }
    }
}
