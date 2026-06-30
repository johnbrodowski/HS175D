package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        Account account = null;
        GoogleSignInAccount googleSignInAccount = null;
        int iC2 = 0;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                iC = v1.a.C(parcel, iA);
            } else if (iU == 2) {
                account = (Account) v1.a.n(parcel, iA, Account.CREATOR);
            } else if (iU == 3) {
                iC2 = v1.a.C(parcel, iA);
            } else if (iU != 4) {
                v1.a.H(parcel, iA);
            } else {
                googleSignInAccount = (GoogleSignInAccount) v1.a.n(parcel, iA, GoogleSignInAccount.CREATOR);
            }
        }
        v1.a.t(parcel, I);
        return new ResolveAccountRequest(iC, account, iC2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new ResolveAccountRequest[i7];
    }
}
