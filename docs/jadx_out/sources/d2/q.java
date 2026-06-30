package d2;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class q extends a implements o {
    q(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate");
    }

    @Override // d2.o
    public final void B(LatLng latLng) {
        Parcel parcelT0 = t0();
        h.d(parcelT0, latLng);
        v0(3, parcelT0);
    }

    @Override // d2.o
    public final boolean N(o oVar) {
        Parcel parcelT0 = t0();
        h.c(parcelT0, oVar);
        Parcel parcelU0 = u0(16, parcelT0);
        boolean zE = h.e(parcelU0);
        parcelU0.recycle();
        return zE;
    }

    @Override // d2.o
    public final int b() {
        Parcel parcelU0 = u0(17, t0());
        int i7 = parcelU0.readInt();
        parcelU0.recycle();
        return i7;
    }

    @Override // d2.o
    public final void remove() {
        v0(1, t0());
    }

    @Override // d2.o
    public final LatLng s0() {
        Parcel parcelU0 = u0(4, t0());
        LatLng latLng = (LatLng) h.b(parcelU0, LatLng.CREATOR);
        parcelU0.recycle();
        return latLng;
    }

    @Override // d2.o
    public final void w(float f7) {
        Parcel parcelT0 = t0();
        parcelT0.writeFloat(f7);
        v0(22, parcelT0);
    }

    @Override // d2.o
    public final void z(float f7, float f8) {
        Parcel parcelT0 = t0();
        parcelT0.writeFloat(f7);
        parcelT0.writeFloat(f8);
        v0(19, parcelT0);
    }
}
