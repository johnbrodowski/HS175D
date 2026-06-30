package g2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;

/* JADX INFO: loaded from: classes.dex */
public final class z extends d2.a implements b {
    z(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate");
    }

    @Override // g2.b
    public final d G() {
        d rVar;
        Parcel parcelU0 = u0(26, t0());
        IBinder strongBinder = parcelU0.readStrongBinder();
        if (strongBinder == null) {
            rVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IProjectionDelegate");
            rVar = iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new r(strongBinder);
        }
        parcelU0.recycle();
        return rVar;
    }

    @Override // g2.b
    public final CameraPosition Q() {
        Parcel parcelU0 = u0(1, t0());
        CameraPosition cameraPosition = (CameraPosition) d2.h.b(parcelU0, CameraPosition.CREATOR);
        parcelU0.recycle();
        return cameraPosition;
    }

    @Override // g2.b
    public final void R(m mVar) {
        Parcel parcelT0 = t0();
        d2.h.c(parcelT0, mVar);
        v0(30, parcelT0);
    }

    @Override // g2.b
    public final d2.r X(PolylineOptions polylineOptions) {
        Parcel parcelT0 = t0();
        d2.h.d(parcelT0, polylineOptions);
        Parcel parcelU0 = u0(9, parcelT0);
        d2.r rVarU0 = d2.b.u0(parcelU0.readStrongBinder());
        parcelU0.recycle();
        return rVarU0;
    }

    @Override // g2.b
    public final void Y(b0 b0Var) {
        Parcel parcelT0 = t0();
        d2.h.c(parcelT0, b0Var);
        v0(97, parcelT0);
    }

    @Override // g2.b
    public final void clear() {
        v0(14, t0());
    }

    @Override // g2.b
    public final void h(int i7) {
        Parcel parcelT0 = t0();
        parcelT0.writeInt(i7);
        v0(16, parcelT0);
    }

    @Override // g2.b
    public final d2.o n0(MarkerOptions markerOptions) {
        Parcel parcelT0 = t0();
        d2.h.d(parcelT0, markerOptions);
        Parcel parcelU0 = u0(11, parcelT0);
        d2.o oVarU0 = d2.p.u0(parcelU0.readStrongBinder());
        parcelU0.recycle();
        return oVarU0;
    }

    @Override // g2.b
    public final void p(i iVar) {
        Parcel parcelT0 = t0();
        d2.h.c(parcelT0, iVar);
        v0(28, parcelT0);
    }

    @Override // g2.b
    public final g q() {
        g uVar;
        Parcel parcelU0 = u0(25, t0());
        IBinder strongBinder = parcelU0.readStrongBinder();
        if (strongBinder == null) {
            uVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
            uVar = iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new u(strongBinder);
        }
        parcelU0.recycle();
        return uVar;
    }

    @Override // g2.b
    public final void r0(z1.b bVar) {
        Parcel parcelT0 = t0();
        d2.h.c(parcelT0, bVar);
        v0(4, parcelT0);
    }

    @Override // g2.b
    public final d2.l y(CircleOptions circleOptions) {
        Parcel parcelT0 = t0();
        d2.h.d(parcelT0, circleOptions);
        Parcel parcelU0 = u0(35, parcelT0);
        d2.l lVarU0 = d2.m.u0(parcelU0.readStrongBinder());
        parcelU0.recycle();
        return lVarU0;
    }
}
