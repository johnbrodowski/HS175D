package g2;

import android.os.Parcel;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends d2.g implements i {
    public j() {
        super("com.google.android.gms.maps.internal.IOnMapClickListener");
    }

    @Override // d2.g
    protected final boolean t0(int i7, Parcel parcel, Parcel parcel2, int i8) {
        if (i7 != 1) {
            return false;
        }
        g((LatLng) d2.h.b(parcel, LatLng.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}
