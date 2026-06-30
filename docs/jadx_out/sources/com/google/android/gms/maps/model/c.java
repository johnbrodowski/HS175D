package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        IBinder iBinderB = null;
        LatLng latLng = null;
        LatLngBounds latLngBounds = null;
        float fY = 0.0f;
        float fY2 = 0.0f;
        float fY3 = 0.0f;
        float fY4 = 0.0f;
        float fY5 = 0.0f;
        float fY6 = 0.0f;
        float fY7 = 0.0f;
        boolean zV = false;
        boolean zV2 = false;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            switch (v1.a.u(iA)) {
                case 2:
                    iBinderB = v1.a.B(parcel, iA);
                    break;
                case 3:
                    latLng = (LatLng) v1.a.n(parcel, iA, LatLng.CREATOR);
                    break;
                case 4:
                    fY = v1.a.y(parcel, iA);
                    break;
                case 5:
                    fY2 = v1.a.y(parcel, iA);
                    break;
                case 6:
                    latLngBounds = (LatLngBounds) v1.a.n(parcel, iA, LatLngBounds.CREATOR);
                    break;
                case 7:
                    fY3 = v1.a.y(parcel, iA);
                    break;
                case 8:
                    fY4 = v1.a.y(parcel, iA);
                    break;
                case 9:
                    zV = v1.a.v(parcel, iA);
                    break;
                case 10:
                    fY5 = v1.a.y(parcel, iA);
                    break;
                case 11:
                    fY6 = v1.a.y(parcel, iA);
                    break;
                case 12:
                    fY7 = v1.a.y(parcel, iA);
                    break;
                case 13:
                    zV2 = v1.a.v(parcel, iA);
                    break;
                default:
                    v1.a.H(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new GroundOverlayOptions(iBinderB, latLng, fY, fY2, latLngBounds, fY3, fY4, zV, fY5, fY6, fY7, zV2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new GroundOverlayOptions[i7];
    }
}
