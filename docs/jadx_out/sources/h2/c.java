package h2;

import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d2.l f8319a;

    public c(d2.l lVar) {
        this.f8319a = (d2.l) u1.g.j(lVar);
    }

    public final void a(LatLng latLng) {
        try {
            this.f8319a.k0(latLng);
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }

    public final void b(double d8) {
        try {
            this.f8319a.d0(d8);
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        try {
            return this.f8319a.q0(((c) obj).f8319a);
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }

    public final int hashCode() {
        try {
            return this.f8319a.b();
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }
}
