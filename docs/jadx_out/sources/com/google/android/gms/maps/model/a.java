package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        IBinder iBinderB = null;
        Float fZ = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 2) {
                iC = v1.a.C(parcel, iA);
            } else if (iU == 3) {
                iBinderB = v1.a.B(parcel, iA);
            } else if (iU != 4) {
                v1.a.H(parcel, iA);
            } else {
                fZ = v1.a.z(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new Cap(iC, iBinderB, fZ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new Cap[i7];
    }
}
