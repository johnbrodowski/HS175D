package g2;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.maps.model.LatLng;
import z1.b;

/* JADX INFO: loaded from: classes.dex */
public final class r extends d2.a implements d {
    r(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IProjectionDelegate");
    }

    @Override // g2.d
    public final z1.b K(LatLng latLng) {
        Parcel parcelT0 = t0();
        d2.h.d(parcelT0, latLng);
        Parcel parcelU0 = u0(2, parcelT0);
        z1.b bVarU0 = b.a.u0(parcelU0.readStrongBinder());
        parcelU0.recycle();
        return bVarU0;
    }
}
