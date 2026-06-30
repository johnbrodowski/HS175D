package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        String strO = null;
        ConnectionResult connectionResult = null;
        int iC = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                iC = v1.a.C(parcel, iA);
            } else if (iU == 2) {
                strO = v1.a.o(parcel, iA);
            } else if (iU == 3) {
                pendingIntent = (PendingIntent) v1.a.n(parcel, iA, PendingIntent.CREATOR);
            } else if (iU != 4) {
                v1.a.H(parcel, iA);
            } else {
                connectionResult = (ConnectionResult) v1.a.n(parcel, iA, ConnectionResult.CREATOR);
            }
        }
        v1.a.t(parcel, I);
        return new Status(iC, strO, pendingIntent, connectionResult);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new Status[i7];
    }
}
