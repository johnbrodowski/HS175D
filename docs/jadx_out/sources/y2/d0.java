package y2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends a implements IInterface {
    d0(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.assetpacks.protocol.IAssetPackExtractionServiceCallback");
    }

    public final void F(Bundle bundle) {
        Parcel parcelT0 = t0();
        v.c(parcelT0, bundle);
        u0(3, parcelT0);
    }

    public final void T(Bundle bundle, Bundle bundle2) {
        Parcel parcelT0 = t0();
        v.c(parcelT0, bundle);
        v.c(parcelT0, bundle2);
        u0(2, parcelT0);
    }

    public final void V(Bundle bundle) {
        Parcel parcelT0 = t0();
        v.c(parcelT0, bundle);
        u0(4, parcelT0);
    }
}
