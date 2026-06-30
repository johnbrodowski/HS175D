package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        String strO = null;
        String strO2 = null;
        String strO3 = null;
        String strO4 = null;
        Uri uri = null;
        String strO5 = null;
        String strO6 = null;
        ArrayList arrayListS = null;
        String strO7 = null;
        String strO8 = null;
        long jF = 0;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            switch (v1.a.u(iA)) {
                case 1:
                    iC = v1.a.C(parcel, iA);
                    break;
                case 2:
                    strO = v1.a.o(parcel, iA);
                    break;
                case 3:
                    strO2 = v1.a.o(parcel, iA);
                    break;
                case 4:
                    strO3 = v1.a.o(parcel, iA);
                    break;
                case 5:
                    strO4 = v1.a.o(parcel, iA);
                    break;
                case 6:
                    uri = (Uri) v1.a.n(parcel, iA, Uri.CREATOR);
                    break;
                case 7:
                    strO5 = v1.a.o(parcel, iA);
                    break;
                case 8:
                    jF = v1.a.F(parcel, iA);
                    break;
                case 9:
                    strO6 = v1.a.o(parcel, iA);
                    break;
                case 10:
                    arrayListS = v1.a.s(parcel, iA, Scope.CREATOR);
                    break;
                case 11:
                    strO7 = v1.a.o(parcel, iA);
                    break;
                case 12:
                    strO8 = v1.a.o(parcel, iA);
                    break;
                default:
                    v1.a.H(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new GoogleSignInAccount(iC, strO, strO2, strO3, strO4, uri, strO5, jF, strO6, arrayListS, strO7, strO8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new GoogleSignInAccount[i7];
    }
}
