package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        LatLng latLng = null;
        String strO = null;
        String strO2 = null;
        IBinder iBinderB = null;
        float fY = 0.0f;
        float fY2 = 0.0f;
        float fY3 = 0.0f;
        float fY4 = 0.0f;
        float fY5 = 0.0f;
        boolean zV = false;
        boolean zV2 = false;
        boolean zV3 = false;
        float fY6 = 0.5f;
        float fY7 = 1.0f;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            switch (v1.a.u(iA)) {
                case 2:
                    latLng = (LatLng) v1.a.n(parcel, iA, LatLng.CREATOR);
                    break;
                case 3:
                    strO = v1.a.o(parcel, iA);
                    break;
                case 4:
                    strO2 = v1.a.o(parcel, iA);
                    break;
                case 5:
                    iBinderB = v1.a.B(parcel, iA);
                    break;
                case 6:
                    fY = v1.a.y(parcel, iA);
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
                    zV3 = v1.a.v(parcel, iA);
                    break;
                case 11:
                    fY3 = v1.a.y(parcel, iA);
                    break;
                case 12:
                    fY6 = v1.a.y(parcel, iA);
                    break;
                case 13:
                    fY4 = v1.a.y(parcel, iA);
                    break;
                case 14:
                    fY7 = v1.a.y(parcel, iA);
                    break;
                case 15:
                    fY5 = v1.a.y(parcel, iA);
                    break;
                default:
                    v1.a.H(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new MarkerOptions(latLng, strO, strO2, iBinderB, fY, fY2, zV, zV2, zV3, fY3, fY6, fY4, fY7, fY5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new MarkerOptions[i7];
    }
}
