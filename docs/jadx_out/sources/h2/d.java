package h2;

import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d2.o f8320a;

    public d(d2.o oVar) {
        this.f8320a = (d2.o) u1.g.j(oVar);
    }

    public final LatLng a() {
        try {
            return this.f8320a.s0();
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }

    public final void b() {
        try {
            this.f8320a.remove();
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }

    public final void c(float f7, float f8) {
        try {
            this.f8320a.z(f7, f8);
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }

    public final void d(LatLng latLng) {
        if (latLng == null) {
            throw new IllegalArgumentException("latlng cannot be null - a position is required.");
        }
        try {
            this.f8320a.B(latLng);
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }

    public final void e(float f7) {
        try {
            this.f8320a.w(f7);
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        try {
            return this.f8320a.N(((d) obj).f8320a);
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }

    public final int hashCode() {
        try {
            return this.f8320a.b();
        } catch (RemoteException e8) {
            throw new f(e8);
        }
    }
}
