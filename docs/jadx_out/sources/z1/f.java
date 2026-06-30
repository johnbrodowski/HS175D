package z1;

import android.content.Context;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f13252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f13253b;

    public static class a extends Exception {
        public a(String str) {
            super(str);
        }

        public a(String str, Throwable th) {
            super(str, th);
        }
    }

    protected f(String str) {
        this.f13252a = str;
    }

    protected abstract Object a(IBinder iBinder);

    protected final Object b(Context context) throws a {
        if (this.f13253b == null) {
            u1.g.j(context);
            Context contextB = com.google.android.gms.common.d.b(context);
            if (contextB == null) {
                throw new a("Could not get remote context.");
            }
            try {
                this.f13253b = a((IBinder) contextB.getClassLoader().loadClass(this.f13252a).newInstance());
            } catch (ClassNotFoundException e8) {
                throw new a("Could not load creator class.", e8);
            } catch (IllegalAccessException e9) {
                throw new a("Could not access creator.", e9);
            } catch (InstantiationException e10) {
                throw new a("Could not instantiate creator.", e10);
            }
        }
        return this.f13253b;
    }
}
