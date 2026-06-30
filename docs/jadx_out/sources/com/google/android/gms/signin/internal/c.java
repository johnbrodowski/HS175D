package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ResolveAccountResponse;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        ConnectionResult connectionResult = null;
        ResolveAccountResponse resolveAccountResponse = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                iC = v1.a.C(parcel, iA);
            } else if (iU == 2) {
                connectionResult = (ConnectionResult) v1.a.n(parcel, iA, ConnectionResult.CREATOR);
            } else if (iU != 3) {
                v1.a.H(parcel, iA);
            } else {
                resolveAccountResponse = (ResolveAccountResponse) v1.a.n(parcel, iA, ResolveAccountResponse.CREATOR);
            }
        }
        v1.a.t(parcel, I);
        return new zaj(iC, connectionResult, resolveAccountResponse);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zaj[i7];
    }
}
