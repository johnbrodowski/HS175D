package g2;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f8233a = "w";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f8234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static x f8235c;

    public static x a(Context context) throws r1.c {
        x yVar;
        u1.g.j(context);
        x xVar = f8235c;
        if (xVar != null) {
            return xVar;
        }
        int iD = com.google.android.gms.common.c.d(context, 13400000);
        if (iD != 0) {
            throw new r1.c(iD);
        }
        Log.i(f8233a, "Making Creator dynamically");
        IBinder iBinder = (IBinder) c(d(context).getClassLoader(), "com.google.android.gms.maps.internal.CreatorImpl");
        if (iBinder == null) {
            yVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
            yVar = iInterfaceQueryLocalInterface instanceof x ? (x) iInterfaceQueryLocalInterface : new y(iBinder);
        }
        f8235c = yVar;
        try {
            yVar.r(z1.d.w0(d(context).getResources()), com.google.android.gms.common.c.f1035d);
            return f8235c;
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    private static Object b(Class cls) {
        try {
            return cls.newInstance();
        } catch (IllegalAccessException unused) {
            String name = cls.getName();
            throw new IllegalStateException(name.length() != 0 ? "Unable to call the default constructor of ".concat(name) : new String("Unable to call the default constructor of "));
        } catch (InstantiationException unused2) {
            String name2 = cls.getName();
            throw new IllegalStateException(name2.length() != 0 ? "Unable to instantiate the dynamic class ".concat(name2) : new String("Unable to instantiate the dynamic class "));
        }
    }

    private static Object c(ClassLoader classLoader, String str) {
        try {
            return b(((ClassLoader) u1.g.j(classLoader)).loadClass(str));
        } catch (ClassNotFoundException unused) {
            String strValueOf = String.valueOf(str);
            throw new IllegalStateException(strValueOf.length() != 0 ? "Unable to find dynamic class ".concat(strValueOf) : new String("Unable to find dynamic class "));
        }
    }

    private static Context d(Context context) {
        Context context2 = f8234b;
        if (context2 != null) {
            return context2;
        }
        Context contextE = e(context);
        f8234b = contextE;
        return contextE;
    }

    private static Context e(Context context) {
        try {
            return DynamiteModule.c(context, DynamiteModule.f1213b, "com.google.android.gms.maps_dynamite").b();
        } catch (Exception e8) {
            Log.e(f8233a, "Failed to load maps module, use legacy", e8);
            return com.google.android.gms.common.c.b(context);
        }
    }
}
