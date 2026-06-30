package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            if (v1.a.u(iA) != 1) {
                v1.a.H(parcel, iA);
            } else {
                iC = v1.a.C(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new zzak(iC);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zzak[i7];
    }
}
