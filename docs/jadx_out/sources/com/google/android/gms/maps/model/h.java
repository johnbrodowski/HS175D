package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        IBinder iBinderB = null;
        boolean zV = false;
        float fY = 0.0f;
        float fY2 = 0.0f;
        boolean zV2 = true;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 2) {
                iBinderB = v1.a.B(parcel, iA);
            } else if (iU == 3) {
                zV = v1.a.v(parcel, iA);
            } else if (iU == 4) {
                fY = v1.a.y(parcel, iA);
            } else if (iU == 5) {
                zV2 = v1.a.v(parcel, iA);
            } else if (iU != 6) {
                v1.a.H(parcel, iA);
            } else {
                fY2 = v1.a.y(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new TileOverlayOptions(iBinderB, zV, fY, zV2, fY2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new TileOverlayOptions[i7];
    }
}
