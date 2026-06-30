package f2;

import android.content.Context;
import android.os.RemoteException;
import g2.w;
import g2.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f8130a = false;

    public static synchronized int a(Context context) {
        u1.g.k(context, "Context is null");
        if (f8130a) {
            return 0;
        }
        try {
            x xVarA = w.a(context);
            try {
                b.b(xVarA.I());
                h2.b.b(xVarA.W());
                f8130a = true;
                return 0;
            } catch (RemoteException e8) {
                throw new h2.f(e8);
            }
        } catch (r1.c e9) {
            return e9.f10355a;
        }
    }
}
