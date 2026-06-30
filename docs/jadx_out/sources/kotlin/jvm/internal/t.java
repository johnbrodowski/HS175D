package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u f8844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t6.c[] f8845b;

    static {
        u uVar = null;
        try {
            uVar = (u) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (uVar == null) {
            uVar = new u();
        }
        f8844a = uVar;
        f8845b = new t6.c[0];
    }

    public static t6.c a(Class cls) {
        return f8844a.a(cls);
    }

    public static t6.d b(Class cls) {
        return f8844a.b(cls, "");
    }

    public static t6.f c(l lVar) {
        return f8844a.c(lVar);
    }

    public static String d(k kVar) {
        return f8844a.e(kVar);
    }
}
