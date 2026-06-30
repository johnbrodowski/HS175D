package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        int iC2 = 0;
        Scope[] scopeArr = null;
        int iC3 = 0;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                iC = v1.a.C(parcel, iA);
            } else if (iU == 2) {
                iC3 = v1.a.C(parcel, iA);
            } else if (iU == 3) {
                iC2 = v1.a.C(parcel, iA);
            } else if (iU != 4) {
                v1.a.H(parcel, iA);
            } else {
                scopeArr = (Scope[]) v1.a.r(parcel, iA, Scope.CREATOR);
            }
        }
        v1.a.t(parcel, I);
        return new SignInButtonConfig(iC, iC3, iC2, scopeArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new SignInButtonConfig[i7];
    }
}
