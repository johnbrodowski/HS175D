package g2;

import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 extends d2.g implements b0 {
    public c0() {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener");
    }

    @Override // d2.g
    protected final boolean t0(int i7, Parcel parcel, Parcel parcel2, int i8) {
        if (i7 != 1) {
            return false;
        }
        f();
        parcel2.writeNoException();
        return true;
    }
}
