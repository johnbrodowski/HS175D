package f2;

import android.graphics.Point;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g2.d f8131a;

    g(g2.d dVar) {
        this.f8131a = dVar;
    }

    public final Point a(LatLng latLng) {
        try {
            return (Point) z1.d.v0(this.f8131a.K(latLng));
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }
}
