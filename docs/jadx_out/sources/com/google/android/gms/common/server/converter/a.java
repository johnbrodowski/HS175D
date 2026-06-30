package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        StringToIntConverter stringToIntConverter = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                iC = v1.a.C(parcel, iA);
            } else if (iU != 2) {
                v1.a.H(parcel, iA);
            } else {
                stringToIntConverter = (StringToIntConverter) v1.a.n(parcel, iA, StringToIntConverter.CREATOR);
            }
        }
        v1.a.t(parcel, I);
        return new zaa(iC, stringToIntConverter);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zaa[i7];
    }
}
