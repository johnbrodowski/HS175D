package g2;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends d2.g implements m {
    public n() {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener");
    }

    @Override // d2.g
    protected final boolean t0(int i7, Parcel parcel, Parcel parcel2, int i8) {
        if (i7 != 1) {
            return false;
        }
        boolean zS = S(d2.p.u0(parcel.readStrongBinder()));
        parcel2.writeNoException();
        d2.h.a(parcel2, zS);
        return true;
    }
}
