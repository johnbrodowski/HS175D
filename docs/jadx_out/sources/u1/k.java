package u1;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.SignInButtonConfig;
import z1.b;

/* JADX INFO: loaded from: classes.dex */
public final class k extends b2.a implements e {
    k(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    @Override // u1.e
    public final z1.b n(z1.b bVar, SignInButtonConfig signInButtonConfig) {
        Parcel parcelT0 = t0();
        b2.b.a(parcelT0, bVar);
        b2.b.b(parcelT0, signInButtonConfig);
        Parcel parcelU0 = u0(2, parcelT0);
        z1.b bVarU0 = b.a.u0(parcelU0.readStrongBinder());
        parcelU0.recycle();
        return bVarU0;
    }
}
