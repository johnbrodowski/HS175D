package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        Bundle bundleF = null;
        int iC2 = 0;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                iC = v1.a.C(parcel, iA);
            } else if (iU == 2) {
                iC2 = v1.a.C(parcel, iA);
            } else if (iU != 3) {
                v1.a.H(parcel, iA);
            } else {
                bundleF = v1.a.f(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new GoogleSignInOptionsExtensionParcelable(iC, iC2, bundleF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new GoogleSignInOptionsExtensionParcelable[i7];
    }
}
