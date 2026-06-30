package u1;

import android.os.IBinder;
import android.os.Parcel;
import z1.b;

/* JADX INFO: loaded from: classes.dex */
public final class r extends c2.a implements l {
    r(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // u1.l
    public final int o0() {
        Parcel parcelT0 = t0(2, u0());
        int i7 = parcelT0.readInt();
        parcelT0.recycle();
        return i7;
    }

    @Override // u1.l
    public final z1.b u() {
        Parcel parcelT0 = t0(1, u0());
        z1.b bVarU0 = b.a.u0(parcelT0.readStrongBinder());
        parcelT0.recycle();
        return bVarU0;
    }
}
