package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        String strO = null;
        ArrayList arrayListS = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                iC = v1.a.C(parcel, iA);
            } else if (iU == 2) {
                strO = v1.a.o(parcel, iA);
            } else if (iU != 3) {
                v1.a.H(parcel, iA);
            } else {
                arrayListS = v1.a.s(parcel, iA, zam.CREATOR);
            }
        }
        v1.a.t(parcel, I);
        return new zal(iC, strO, arrayListS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zal[i7];
    }
}
