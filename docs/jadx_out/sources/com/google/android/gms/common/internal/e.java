package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        boolean zV = false;
        boolean zV2 = false;
        IBinder iBinderB = null;
        ConnectionResult connectionResult = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                iC = v1.a.C(parcel, iA);
            } else if (iU == 2) {
                iBinderB = v1.a.B(parcel, iA);
            } else if (iU == 3) {
                connectionResult = (ConnectionResult) v1.a.n(parcel, iA, ConnectionResult.CREATOR);
            } else if (iU == 4) {
                zV = v1.a.v(parcel, iA);
            } else if (iU != 5) {
                v1.a.H(parcel, iA);
            } else {
                zV2 = v1.a.v(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new ResolveAccountResponse(iC, iBinderB, connectionResult, zV, zV2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new ResolveAccountResponse[i7];
    }
}
