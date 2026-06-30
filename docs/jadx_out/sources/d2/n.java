package d2;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class n extends a implements l {
    n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate");
    }

    @Override // d2.l
    public final int b() {
        Parcel parcelU0 = u0(18, t0());
        int i7 = parcelU0.readInt();
        parcelU0.recycle();
        return i7;
    }

    @Override // d2.l
    public final void d0(double d8) {
        Parcel parcelT0 = t0();
        parcelT0.writeDouble(d8);
        v0(5, parcelT0);
    }

    @Override // d2.l
    public final void k0(LatLng latLng) {
        Parcel parcelT0 = t0();
        h.d(parcelT0, latLng);
        v0(3, parcelT0);
    }

    @Override // d2.l
    public final boolean q0(l lVar) {
        Parcel parcelT0 = t0();
        h.c(parcelT0, lVar);
        Parcel parcelU0 = u0(17, parcelT0);
        boolean zE = h.e(parcelU0);
        parcelU0.recycle();
        return zE;
    }
}
