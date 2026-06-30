package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        ArrayList arrayListS = null;
        Cap cap = null;
        Cap cap2 = null;
        ArrayList arrayListS2 = null;
        float fY = 0.0f;
        float fY2 = 0.0f;
        int iC = 0;
        boolean zV = false;
        boolean zV2 = false;
        boolean zV3 = false;
        int iC2 = 0;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            switch (v1.a.u(iA)) {
                case 2:
                    arrayListS = v1.a.s(parcel, iA, LatLng.CREATOR);
                    break;
                case 3:
                    fY = v1.a.y(parcel, iA);
                    break;
                case 4:
                    iC = v1.a.C(parcel, iA);
                    break;
                case 5:
                    fY2 = v1.a.y(parcel, iA);
                    break;
                case 6:
                    zV = v1.a.v(parcel, iA);
                    break;
                case 7:
                    zV2 = v1.a.v(parcel, iA);
                    break;
                case 8:
                    zV3 = v1.a.v(parcel, iA);
                    break;
                case 9:
                    cap = (Cap) v1.a.n(parcel, iA, Cap.CREATOR);
                    break;
                case 10:
                    cap2 = (Cap) v1.a.n(parcel, iA, Cap.CREATOR);
                    break;
                case 11:
                    iC2 = v1.a.C(parcel, iA);
                    break;
                case 12:
                    arrayListS2 = v1.a.s(parcel, iA, PatternItem.CREATOR);
                    break;
                default:
                    v1.a.H(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new PolylineOptions(arrayListS, fY, iC, fY2, zV, zV2, zV3, cap, cap2, iC2, arrayListS2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new PolylineOptions[i7];
    }
}
