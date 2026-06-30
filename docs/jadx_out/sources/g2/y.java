package g2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.StreetViewPanoramaOptions;

/* JADX INFO: loaded from: classes.dex */
public final class y extends d2.a implements x {
    y(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICreator");
    }

    @Override // g2.x
    public final a I() {
        a oVar;
        Parcel parcelU0 = u0(4, t0());
        IBinder strongBinder = parcelU0.readStrongBinder();
        if (strongBinder == null) {
            oVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            oVar = iInterfaceQueryLocalInterface instanceof a ? (a) iInterfaceQueryLocalInterface : new o(strongBinder);
        }
        parcelU0.recycle();
        return oVar;
    }

    @Override // g2.x
    public final d2.i W() {
        Parcel parcelU0 = u0(5, t0());
        d2.i iVarU0 = d2.j.u0(parcelU0.readStrongBinder());
        parcelU0.recycle();
        return iVarU0;
    }

    @Override // g2.x
    public final f Z(z1.b bVar, StreetViewPanoramaOptions streetViewPanoramaOptions) {
        f tVar;
        Parcel parcelT0 = t0();
        d2.h.c(parcelT0, bVar);
        d2.h.d(parcelT0, streetViewPanoramaOptions);
        Parcel parcelU0 = u0(7, parcelT0);
        IBinder strongBinder = parcelU0.readStrongBinder();
        if (strongBinder == null) {
            tVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate");
            tVar = iInterfaceQueryLocalInterface instanceof f ? (f) iInterfaceQueryLocalInterface : new t(strongBinder);
        }
        parcelU0.recycle();
        return tVar;
    }

    @Override // g2.x
    public final void r(z1.b bVar, int i7) {
        Parcel parcelT0 = t0();
        d2.h.c(parcelT0, bVar);
        parcelT0.writeInt(i7);
        v0(6, parcelT0);
    }

    @Override // g2.x
    public final c t(z1.b bVar, GoogleMapOptions googleMapOptions) {
        c a0Var;
        Parcel parcelT0 = t0();
        d2.h.c(parcelT0, bVar);
        d2.h.d(parcelT0, googleMapOptions);
        Parcel parcelU0 = u0(3, parcelT0);
        IBinder strongBinder = parcelU0.readStrongBinder();
        if (strongBinder == null) {
            a0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            a0Var = iInterfaceQueryLocalInterface instanceof c ? (c) iInterfaceQueryLocalInterface : new a0(strongBinder);
        }
        parcelU0.recycle();
        return a0Var;
    }
}
