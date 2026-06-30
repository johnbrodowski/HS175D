package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        ArrayList arrayListS = null;
        String strO = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                iC = v1.a.C(parcel, iA);
            } else if (iU == 2) {
                arrayListS = v1.a.s(parcel, iA, zal.CREATOR);
            } else if (iU != 3) {
                v1.a.H(parcel, iA);
            } else {
                strO = v1.a.o(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new zak(iC, arrayListS, strO);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zak[i7];
    }
}
