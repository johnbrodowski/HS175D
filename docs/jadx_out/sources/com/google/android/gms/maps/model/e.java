package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListS = null;
        float fY = 0.0f;
        int iC = 0;
        int iC2 = 0;
        boolean zV = false;
        boolean zV2 = false;
        boolean zV3 = false;
        int iC3 = 0;
        float fY2 = 0.0f;
        ArrayList arrayListS2 = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            switch (v1.a.u(iA)) {
                case 2:
                    arrayListS2 = v1.a.s(parcel, iA, LatLng.CREATOR);
                    break;
                case 3:
                    v1.a.E(parcel, iA, arrayList, e.class.getClassLoader());
                    break;
                case 4:
                    fY2 = v1.a.y(parcel, iA);
                    break;
                case 5:
                    iC = v1.a.C(parcel, iA);
                    break;
                case 6:
                    iC2 = v1.a.C(parcel, iA);
                    break;
                case 7:
                    fY = v1.a.y(parcel, iA);
                    break;
                case 8:
                    zV = v1.a.v(parcel, iA);
                    break;
                case 9:
                    zV2 = v1.a.v(parcel, iA);
                    break;
                case 10:
                    zV3 = v1.a.v(parcel, iA);
                    break;
                case 11:
                    iC3 = v1.a.C(parcel, iA);
                    break;
                case 12:
                    arrayListS = v1.a.s(parcel, iA, PatternItem.CREATOR);
                    break;
                default:
                    v1.a.H(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new PolygonOptions(arrayListS2, arrayList, fY2, iC, iC2, fY, zV, zV2, zV3, iC3, arrayListS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new PolygonOptions[i7];
    }
}
