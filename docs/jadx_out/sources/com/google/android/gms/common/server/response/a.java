package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        int iC2 = 0;
        boolean zV = false;
        int iC3 = 0;
        boolean zV2 = false;
        int iC4 = 0;
        String strO = null;
        String strO2 = null;
        zaa zaaVar = null;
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
                    zV = v1.a.v(parcel, iA);
                    break;
                case 4:
                    iC3 = v1.a.C(parcel, iA);
                    break;
                case 5:
                    zV2 = v1.a.v(parcel, iA);
                    break;
                case 6:
                    strO = v1.a.o(parcel, iA);
                    break;
                case 7:
                    iC4 = v1.a.C(parcel, iA);
                    break;
                case 8:
                    strO2 = v1.a.o(parcel, iA);
                    break;
                case 9:
                    zaaVar = (zaa) v1.a.n(parcel, iA, zaa.CREATOR);
                    break;
                default:
                    v1.a.H(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new FastJsonResponse.Field(iC, iC2, zV, iC3, zV2, strO, iC4, strO2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new FastJsonResponse.Field[i7];
    }
}
