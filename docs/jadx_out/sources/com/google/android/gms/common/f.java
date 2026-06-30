package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        PendingIntent pendingIntent = null;
        int iC = 0;
        int iC2 = 0;
        String strO = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                iC = v1.a.C(parcel, iA);
            } else if (iU == 2) {
                iC2 = v1.a.C(parcel, iA);
            } else if (iU == 3) {
                pendingIntent = (PendingIntent) v1.a.n(parcel, iA, PendingIntent.CREATOR);
            } else if (iU != 4) {
                v1.a.H(parcel, iA);
            } else {
                strO = v1.a.o(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new ConnectionResult(iC, iC2, pendingIntent, strO);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new ConnectionResult[i7];
    }
}
