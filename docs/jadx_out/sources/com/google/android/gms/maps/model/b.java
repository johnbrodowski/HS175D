package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        LatLng latLng = null;
        ArrayList arrayListS = null;
        double dX = 0.0d;
        float fY = 0.0f;
        float fY2 = 0.0f;
        int iC = 0;
        int iC2 = 0;
        boolean zV = false;
        boolean zV2 = false;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            switch (v1.a.u(iA)) {
                case 2:
                    latLng = (LatLng) v1.a.n(parcel, iA, LatLng.CREATOR);
                    break;
                case 3:
                    dX = v1.a.x(parcel, iA);
                    break;
                case 4:
                    fY = v1.a.y(parcel, iA);
                    break;
                case 5:
                    iC = v1.a.C(parcel, iA);
                    break;
                case 6:
                    iC2 = v1.a.C(parcel, iA);
                    break;
                case 7:
                    fY2 = v1.a.y(parcel, iA);
                    break;
                case 8:
                    zV = v1.a.v(parcel, iA);
                    break;
                case 9:
                    zV2 = v1.a.v(parcel, iA);
                    break;
                case 10:
                    arrayListS = v1.a.s(parcel, iA, PatternItem.CREATOR);
                    break;
                default:
                    v1.a.H(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new CircleOptions(latLng, dX, fY, iC, iC2, fY2, zV, zV2, arrayListS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new CircleOptions[i7];
    }
}
