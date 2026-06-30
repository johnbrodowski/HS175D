package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        boolean zV = false;
        boolean zV2 = false;
        boolean zV3 = false;
        ArrayList arrayListS = null;
        Account account = null;
        String strO = null;
        String strO2 = null;
        ArrayList arrayListS2 = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            switch (v1.a.u(iA)) {
                case 1:
                    iC = v1.a.C(parcel, iA);
                    break;
                case 2:
                    arrayListS = v1.a.s(parcel, iA, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) v1.a.n(parcel, iA, Account.CREATOR);
                    break;
                case 4:
                    zV = v1.a.v(parcel, iA);
                    break;
                case 5:
                    zV2 = v1.a.v(parcel, iA);
                    break;
                case 6:
                    zV3 = v1.a.v(parcel, iA);
                    break;
                case 7:
                    strO = v1.a.o(parcel, iA);
                    break;
                case 8:
                    strO2 = v1.a.o(parcel, iA);
                    break;
                case 9:
                    arrayListS2 = v1.a.s(parcel, iA, GoogleSignInOptionsExtensionParcelable.CREATOR);
                    break;
                default:
                    v1.a.H(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new GoogleSignInOptions(iC, arrayListS, account, zV, zV2, zV3, strO, strO2, arrayListS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new GoogleSignInOptions[i7];
    }
}
