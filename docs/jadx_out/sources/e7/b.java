package e7;

import android.content.Intent;
import android.os.Bundle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static String f7801a = "ZENDESK_CONFIGURATION";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f7802b = new b();

    public static b h() {
        return f7802b;
    }

    public List a(List list, a aVar) {
        ArrayList arrayList = new ArrayList(list);
        if (e(list, aVar.getClass()) == null) {
            arrayList.add(aVar);
        }
        return arrayList;
    }

    public void b(Bundle bundle, a aVar) {
        bundle.putSerializable(f7801a, aVar);
    }

    public void c(Intent intent, a aVar) {
        intent.putExtra(f7801a, aVar);
    }

    public void d(Map map, a aVar) {
        map.put(f7801a, aVar);
    }

    public a e(List list, Class cls) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (cls.isInstance(aVar)) {
                return aVar;
            }
        }
        return null;
    }

    public a f(Bundle bundle, Class cls) {
        if (bundle == null || !bundle.containsKey(f7801a)) {
            return null;
        }
        Serializable serializable = bundle.getSerializable(f7801a);
        if (cls.isInstance(serializable)) {
            return (a) serializable;
        }
        return null;
    }

    public a g(Map map, Class cls) {
        if (map == null || !map.containsKey(f7801a)) {
            return null;
        }
        Object obj = map.get(f7801a);
        if (cls.isInstance(obj)) {
            return (a) obj;
        }
        return null;
    }
}
