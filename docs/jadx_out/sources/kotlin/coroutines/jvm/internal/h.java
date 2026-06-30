package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Method;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f8822a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f8823b = new a(null, null, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f8824c;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f8825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f8826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f8827c;

        public a(Method method, Method method2, Method method3) {
            this.f8825a = method;
            this.f8826b = method2;
            this.f8827c = method3;
        }
    }

    private h() {
    }

    private final a a(kotlin.coroutines.jvm.internal.a aVar) {
        try {
            a aVar2 = new a(Class.class.getDeclaredMethod("getModule", null), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            f8824c = aVar2;
            return aVar2;
        } catch (Exception unused) {
            a aVar3 = f8823b;
            f8824c = aVar3;
            return aVar3;
        }
    }

    public final String b(kotlin.coroutines.jvm.internal.a continuation) {
        j.e(continuation, "continuation");
        a aVarA = f8824c;
        if (aVarA == null) {
            aVarA = a(continuation);
        }
        if (aVarA == f8823b) {
            return null;
        }
        Method method = aVarA.f8825a;
        Object objInvoke = method == null ? null : method.invoke(continuation.getClass(), null);
        if (objInvoke == null) {
            return null;
        }
        Method method2 = aVarA.f8826b;
        Object objInvoke2 = method2 == null ? null : method2.invoke(objInvoke, null);
        if (objInvoke2 == null) {
            return null;
        }
        Method method3 = aVarA.f8827c;
        Object objInvoke3 = method3 == null ? null : method3.invoke(objInvoke2, null);
        if (objInvoke3 instanceof String) {
            return (String) objInvoke3;
        }
        return null;
    }
}
