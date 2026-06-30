package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        StreetViewPanoramaCamera streetViewPanoramaCamera = null;
        String strO = null;
        LatLng latLng = null;
        Integer numD = null;
        StreetViewSource streetViewSource = null;
        byte bW = 0;
        byte bW2 = 0;
        byte bW3 = 0;
        byte bW4 = 0;
        byte bW5 = 0;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            switch (v1.a.u(iA)) {
                case 2:
                    streetViewPanoramaCamera = (StreetViewPanoramaCamera) v1.a.n(parcel, iA, StreetViewPanoramaCamera.CREATOR);
                    break;
                case 3:
                    strO = v1.a.o(parcel, iA);
                    break;
                case 4:
                    latLng = (LatLng) v1.a.n(parcel, iA, LatLng.CREATOR);
                    break;
                case 5:
                    numD = v1.a.D(parcel, iA);
                    break;
                case 6:
                    bW = v1.a.w(parcel, iA);
                    break;
                case 7:
                    bW2 = v1.a.w(parcel, iA);
                    break;
                case 8:
                    bW3 = v1.a.w(parcel, iA);
                    break;
                case 9:
                    bW4 = v1.a.w(parcel, iA);
                    break;
                case 10:
                    bW5 = v1.a.w(parcel, iA);
                    break;
                case 11:
                    streetViewSource = (StreetViewSource) v1.a.n(parcel, iA, StreetViewSource.CREATOR);
                    break;
                default:
                    v1.a.H(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new StreetViewPanoramaOptions(streetViewPanoramaCamera, strO, latLng, numD, bW, bW2, bW3, bW4, bW5, streetViewSource);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new StreetViewPanoramaOptions[i7];
    }
}
