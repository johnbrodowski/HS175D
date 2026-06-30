package g2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import z1.b;

/* JADX INFO: loaded from: classes.dex */
public final class t extends d2.a implements f {
    t(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate");
    }

    @Override // g2.f
    public final void a() {
        v0(5, t0());
    }

    @Override // g2.f
    public final void c(Bundle bundle) {
        Parcel parcelT0 = t0();
        d2.h.d(parcelT0, bundle);
        Parcel parcelU0 = u0(7, parcelT0);
        if (parcelU0.readInt() != 0) {
            bundle.readFromParcel(parcelU0);
        }
        parcelU0.recycle();
    }

    @Override // g2.f
    public final void d(Bundle bundle) {
        Parcel parcelT0 = t0();
        d2.h.d(parcelT0, bundle);
        v0(2, parcelT0);
    }

    @Override // g2.f
    public final z1.b e() {
        Parcel parcelU0 = u0(8, t0());
        z1.b bVarU0 = b.a.u0(parcelU0.readStrongBinder());
        parcelU0.recycle();
        return bVarU0;
    }

    @Override // g2.f
    public final void k(p pVar) {
        Parcel parcelT0 = t0();
        d2.h.c(parcelT0, pVar);
        v0(9, parcelT0);
    }

    @Override // g2.f
    public final void onPause() {
        v0(4, t0());
    }

    @Override // g2.f
    public final void onResume() {
        v0(3, t0());
    }
}
