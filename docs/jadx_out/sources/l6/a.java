package l6;

import h6.h;
import java.lang.reflect.Method;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: l6.a$a, reason: collision with other inner class name */
    private static final class C0086a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0086a f8925a = new C0086a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f8926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Method f8927c;

        static {
            Method method;
            Method method2;
            Method[] throwableMethods = Throwable.class.getMethods();
            j.d(throwableMethods, "throwableMethods");
            int length = throwableMethods.length;
            int i7 = 0;
            int i8 = 0;
            while (true) {
                method = null;
                if (i8 >= length) {
                    method2 = null;
                    break;
                }
                method2 = throwableMethods[i8];
                i8++;
                if (j.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    j.d(parameterTypes, "it.parameterTypes");
                    if (j.a(h.r(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
            }
            f8926b = method2;
            int length2 = throwableMethods.length;
            while (true) {
                if (i7 >= length2) {
                    break;
                }
                Method method3 = throwableMethods[i7];
                i7++;
                if (j.a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            f8927c = method;
        }

        private C0086a() {
        }
    }

    public void a(Throwable cause, Throwable exception) {
        j.e(cause, "cause");
        j.e(exception, "exception");
        Method method = C0086a.f8926b;
        if (method == null) {
            return;
        }
        method.invoke(cause, exception);
    }
}
