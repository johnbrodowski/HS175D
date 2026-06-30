package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        boolean zV = false;
        int iC = 0;
        String strO = null;
        int iC2 = 0;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                zV = v1.a.v(parcel, iA);
            } else if (iU == 2) {
                strO = v1.a.o(parcel, iA);
            } else if (iU == 3) {
                iC2 = v1.a.C(parcel, iA);
            } else if (iU != 4) {
                v1.a.H(parcel, iA);
            } else {
                iC = v1.a.C(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new zzq(zV, strO, iC2, iC);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zzq[i7];
    }
}
