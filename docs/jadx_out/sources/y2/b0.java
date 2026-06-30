package y2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 extends u implements c0 {
    public b0() {
        super("com.google.android.play.core.assetpacks.protocol.IAssetPackExtractionService");
    }

    @Override // y2.u
    protected final boolean t0(int i7, Parcel parcel, Parcel parcel2, int i8) {
        d0 d0Var = null;
        if (i7 == 2) {
            Bundle bundle = (Bundle) v.a(parcel, Bundle.CREATOR);
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.play.core.assetpacks.protocol.IAssetPackExtractionServiceCallback");
                d0Var = iInterfaceQueryLocalInterface instanceof d0 ? (d0) iInterfaceQueryLocalInterface : new d0(strongBinder);
            }
            v.b(parcel);
            J(bundle, d0Var);
            return true;
        }
        if (i7 != 3) {
            return false;
        }
        Bundle bundle2 = (Bundle) v.a(parcel, Bundle.CREATOR);
        IBinder strongBinder2 = parcel.readStrongBinder();
        if (strongBinder2 != null) {
            IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.play.core.assetpacks.protocol.IAssetPackExtractionServiceCallback");
            d0Var = iInterfaceQueryLocalInterface2 instanceof d0 ? (d0) iInterfaceQueryLocalInterface2 : new d0(strongBinder2);
        }
        v.b(parcel);
        x(bundle2, d0Var);
        return true;
    }
}
