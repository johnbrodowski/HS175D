package e7;

import android.content.Intent;
import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f7803a = new b();

    public static List a(List list, a aVar) {
        return f7803a.a(list, aVar);
    }

    public static void b(Bundle bundle, a aVar) {
        f7803a.b(bundle, aVar);
    }

    public static void c(Intent intent, a aVar) {
        f7803a.c(intent, aVar);
    }

    public static a d(List list, Class cls) {
        return f7803a.e(list, cls);
    }

    public static a e(Bundle bundle, Class cls) {
        return f7803a.f(bundle, cls);
    }

    public static a f(Map map, Class cls) {
        return f7803a.g(map, cls);
    }
}
