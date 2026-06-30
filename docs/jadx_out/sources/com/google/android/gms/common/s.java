package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        boolean zV = false;
        String strO = null;
        IBinder iBinderB = null;
        boolean zV2 = false;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                strO = v1.a.o(parcel, iA);
            } else if (iU == 2) {
                iBinderB = v1.a.B(parcel, iA);
            } else if (iU == 3) {
                zV = v1.a.v(parcel, iA);
            } else if (iU != 4) {
                v1.a.H(parcel, iA);
            } else {
                zV2 = v1.a.v(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new zzs(strO, iBinderB, zV, zV2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zzs[i7];
    }
}
