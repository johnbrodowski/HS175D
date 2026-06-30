package f2;

import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static g2.a f8127a;

    public static a a(LatLng latLng, float f7) {
        try {
            return new a(c().h0(latLng, f7));
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public static void b(g2.a aVar) {
        f8127a = (g2.a) u1.g.j(aVar);
    }

    private static g2.a c() {
        return (g2.a) u1.g.k(f8127a, "CameraUpdateFactory is not initialized");
    }
}
