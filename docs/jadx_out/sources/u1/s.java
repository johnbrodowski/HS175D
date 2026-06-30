package u1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class s extends c2.b implements l {
    public s() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static l u0(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return iInterfaceQueryLocalInterface instanceof l ? (l) iInterfaceQueryLocalInterface : new r(iBinder);
    }

    @Override // c2.b
    protected final boolean t0(int i7, Parcel parcel, Parcel parcel2, int i8) {
        if (i7 == 1) {
            z1.b bVarU = u();
            parcel2.writeNoException();
            c2.c.b(parcel2, bVarU);
        } else {
            if (i7 != 2) {
                return false;
            }
            int iO0 = o0();
            parcel2.writeNoException();
            parcel2.writeInt(iO0);
        }
        return true;
    }
}
