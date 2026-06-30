package d2;

import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.Parcel;
import z1.b;

/* JADX INFO: loaded from: classes.dex */
public final class k extends a implements i {
    k(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
    }

    @Override // d2.i
    public final z1.b l0(Bitmap bitmap) {
        Parcel parcelT0 = t0();
        h.d(parcelT0, bitmap);
        Parcel parcelU0 = u0(6, parcelT0);
        z1.b bVarU0 = b.a.u0(parcelU0.readStrongBinder());
        parcelU0.recycle();
        return bVarU0;
    }
}
