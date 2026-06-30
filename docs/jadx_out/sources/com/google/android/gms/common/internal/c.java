package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        IBinder iBinderB = null;
        Scope[] scopeArr = null;
        Integer numD = null;
        Integer numD2 = null;
        Account account = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            switch (v1.a.u(iA)) {
                case 1:
                    iC = v1.a.C(parcel, iA);
                    break;
                case 2:
                    iBinderB = v1.a.B(parcel, iA);
                    break;
                case 3:
                    scopeArr = (Scope[]) v1.a.r(parcel, iA, Scope.CREATOR);
                    break;
                case 4:
                    numD = v1.a.D(parcel, iA);
                    break;
                case 5:
                    numD2 = v1.a.D(parcel, iA);
                    break;
                case 6:
                    account = (Account) v1.a.n(parcel, iA, Account.CREATOR);
                    break;
                default:
                    v1.a.H(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new AuthAccountRequest(iC, iBinderB, scopeArr, numD, numD2, account);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new AuthAccountRequest[i7];
    }
}
