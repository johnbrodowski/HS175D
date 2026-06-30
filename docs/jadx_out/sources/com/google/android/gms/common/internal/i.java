package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        Bundle bundleF = null;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
        int iC = 0;
        Feature[] featureArr = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                bundleF = v1.a.f(parcel, iA);
            } else if (iU == 2) {
                featureArr = (Feature[]) v1.a.r(parcel, iA, Feature.CREATOR);
            } else if (iU == 3) {
                iC = v1.a.C(parcel, iA);
            } else if (iU != 4) {
                v1.a.H(parcel, iA);
            } else {
                connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) v1.a.n(parcel, iA, ConnectionTelemetryConfiguration.CREATOR);
            }
        }
        v1.a.t(parcel, I);
        return new zzk(bundleF, featureArr, iC, connectionTelemetryConfiguration);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zzk[i7];
    }
}
