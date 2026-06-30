package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        int iC2 = 0;
        String[] strArrP = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleF = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                strArrP = v1.a.p(parcel, iA);
            } else if (iU == 2) {
                cursorWindowArr = (CursorWindow[]) v1.a.r(parcel, iA, CursorWindow.CREATOR);
            } else if (iU == 3) {
                iC2 = v1.a.C(parcel, iA);
            } else if (iU == 4) {
                bundleF = v1.a.f(parcel, iA);
            } else if (iU != 1000) {
                v1.a.H(parcel, iA);
            } else {
                iC = v1.a.C(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        DataHolder dataHolder = new DataHolder(iC, strArrP, cursorWindowArr, iC2, bundleF);
        dataHolder.D();
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new DataHolder[i7];
    }
}
