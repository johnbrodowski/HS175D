package f2;

import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import d2.o;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g2.b f8128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f8129b;

    public interface a {
        void f();
    }

    public interface b {
        void g(LatLng latLng);
    }

    /* JADX INFO: renamed from: f2.c$c, reason: collision with other inner class name */
    public interface InterfaceC0070c {
        boolean a(h2.d dVar);
    }

    public c(g2.b bVar) {
        this.f8128a = (g2.b) u1.g.j(bVar);
    }

    public final h2.c a(CircleOptions circleOptions) {
        try {
            return new h2.c(this.f8128a.y(circleOptions));
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public final h2.d b(MarkerOptions markerOptions) {
        try {
            o oVarN0 = this.f8128a.n0(markerOptions);
            if (oVarN0 != null) {
                return new h2.d(oVarN0);
            }
            return null;
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public final h2.e c(PolylineOptions polylineOptions) {
        try {
            return new h2.e(this.f8128a.X(polylineOptions));
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public final void d() {
        try {
            this.f8128a.clear();
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public final CameraPosition e() {
        try {
            return this.f8128a.Q();
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public final g f() {
        try {
            return new g(this.f8128a.G());
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public final i g() {
        try {
            if (this.f8129b == null) {
                this.f8129b = new i(this.f8128a.q());
            }
            return this.f8129b;
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public final void h(f2.a aVar) {
        try {
            this.f8128a.r0(aVar.a());
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public final void i(int i7) {
        try {
            this.f8128a.h(i7);
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public final void j(a aVar) {
        try {
            if (aVar == null) {
                this.f8128a.Y(null);
            } else {
                this.f8128a.Y(new k(this, aVar));
            }
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public final void k(b bVar) {
        try {
            if (bVar == null) {
                this.f8128a.p(null);
            } else {
                this.f8128a.p(new l(this, bVar));
            }
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }

    public final void l(InterfaceC0070c interfaceC0070c) {
        try {
            if (interfaceC0070c == null) {
                this.f8128a.R(null);
            } else {
                this.f8128a.R(new j(this, interfaceC0070c));
            }
        } catch (RemoteException e8) {
            throw new h2.f(e8);
        }
    }
}
