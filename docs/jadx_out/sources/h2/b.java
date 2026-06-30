package h2;

import android.graphics.Bitmap;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d2.i f8318a;

    public static a a(Bitmap bitmap) {
        try {
            return new a(c().l0(bitmap));
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }

    public static void b(d2.i iVar) {
        if (f8318a != null) {
            return;
        }
        f8318a = (d2.i) u1.g.j(iVar);
    }

    private static d2.i c() {
        return (d2.i) u1.g.k(f8318a, "IBitmapDescriptorFactory is not initialized");
    }
}
