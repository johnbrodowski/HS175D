package g2;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class u extends d2.a implements g {
    u(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate");
    }

    @Override // g2.g
    public final void E(boolean z7) {
        Parcel parcelT0 = t0();
        d2.h.a(parcelT0, z7);
        v0(4, parcelT0);
    }

    @Override // g2.g
    public final void c0(boolean z7) {
        Parcel parcelT0 = t0();
        d2.h.a(parcelT0, z7);
        v0(6, parcelT0);
    }

    @Override // g2.g
    public final void p0(boolean z7) {
        Parcel parcelT0 = t0();
        d2.h.a(parcelT0, z7);
        v0(7, parcelT0);
    }

    @Override // g2.g
    public final void s(boolean z7) {
        Parcel parcelT0 = t0();
        d2.h.a(parcelT0, z7);
        v0(2, parcelT0);
    }
}
