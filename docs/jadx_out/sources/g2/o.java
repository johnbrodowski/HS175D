package g2;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.maps.model.LatLng;
import z1.b;

/* JADX INFO: loaded from: classes.dex */
public final class o extends d2.a implements a {
    o(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
    }

    @Override // g2.a
    public final z1.b h0(LatLng latLng, float f7) {
        Parcel parcelT0 = t0();
        d2.h.d(parcelT0, latLng);
        parcelT0.writeFloat(f7);
        Parcel parcelU0 = u0(9, parcelT0);
        z1.b bVarU0 = b.a.u0(parcelU0.readStrongBinder());
        parcelU0.recycle();
        return bVarU0;
    }
}
