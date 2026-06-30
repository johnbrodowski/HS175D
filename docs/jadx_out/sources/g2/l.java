package g2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends d2.g implements k {
    public l() {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback");
    }

    @Override // d2.g
    protected final boolean t0(int i7, Parcel parcel, Parcel parcel2, int i8) {
        b zVar;
        if (i7 != 1) {
            return false;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            zVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
            zVar = iInterfaceQueryLocalInterface instanceof b ? (b) iInterfaceQueryLocalInterface : new z(strongBinder);
        }
        U(zVar);
        parcel2.writeNoException();
        return true;
    }
}
