package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Parcelable.Creator {
    static void a(GetServiceRequest getServiceRequest, Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, getServiceRequest.f1096a);
        v1.b.k(parcel, 2, getServiceRequest.f1097b);
        v1.b.k(parcel, 3, getServiceRequest.f1098c);
        v1.b.r(parcel, 4, getServiceRequest.f1099d, false);
        v1.b.j(parcel, 5, getServiceRequest.f1100e, false);
        v1.b.u(parcel, 6, getServiceRequest.f1101f, i7, false);
        v1.b.d(parcel, 7, getServiceRequest.f1102g, false);
        v1.b.q(parcel, 8, getServiceRequest.f1103h, i7, false);
        v1.b.u(parcel, 10, getServiceRequest.f1104i, i7, false);
        v1.b.u(parcel, 11, getServiceRequest.f1105j, i7, false);
        v1.b.c(parcel, 12, getServiceRequest.f1106k);
        v1.b.k(parcel, 13, getServiceRequest.f1107l);
        v1.b.c(parcel, 14, getServiceRequest.f1108m);
        v1.b.r(parcel, 15, getServiceRequest.A(), false);
        v1.b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        Scope[] scopeArr = GetServiceRequest.f1094o;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.f1095p;
        Feature[] featureArr2 = featureArr;
        String strO = null;
        IBinder iBinderB = null;
        Account account = null;
        String strO2 = null;
        int iC = 0;
        int iC2 = 0;
        int iC3 = 0;
        boolean zV = false;
        int iC4 = 0;
        boolean zV2 = false;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            switch (v1.a.u(iA)) {
                case 1:
                    iC = v1.a.C(parcel, iA);
                    break;
                case 2:
                    iC2 = v1.a.C(parcel, iA);
                    break;
                case 3:
                    iC3 = v1.a.C(parcel, iA);
                    break;
                case 4:
                    strO = v1.a.o(parcel, iA);
                    break;
                case 5:
                    iBinderB = v1.a.B(parcel, iA);
                    break;
                case 6:
                    scopeArr = (Scope[]) v1.a.r(parcel, iA, Scope.CREATOR);
                    break;
                case 7:
                    bundle = v1.a.f(parcel, iA);
                    break;
                case 8:
                    account = (Account) v1.a.n(parcel, iA, Account.CREATOR);
                    break;
                case 9:
                default:
                    v1.a.H(parcel, iA);
                    break;
                case 10:
                    featureArr = (Feature[]) v1.a.r(parcel, iA, Feature.CREATOR);
                    break;
                case 11:
                    featureArr2 = (Feature[]) v1.a.r(parcel, iA, Feature.CREATOR);
                    break;
                case 12:
                    zV = v1.a.v(parcel, iA);
                    break;
                case 13:
                    iC4 = v1.a.C(parcel, iA);
                    break;
                case 14:
                    zV2 = v1.a.v(parcel, iA);
                    break;
                case 15:
                    strO2 = v1.a.o(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new GetServiceRequest(iC, iC2, iC3, strO, iBinderB, scopeArr, bundle, account, featureArr, featureArr2, zV, iC4, zV2, strO2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new GetServiceRequest[i7];
    }
}
