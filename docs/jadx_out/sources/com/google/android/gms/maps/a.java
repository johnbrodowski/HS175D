package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        byte bW = -1;
        byte bW2 = -1;
        byte bW3 = -1;
        byte bW4 = -1;
        byte bW5 = -1;
        byte bW6 = -1;
        byte bW7 = -1;
        byte bW8 = -1;
        byte bW9 = -1;
        byte bW10 = -1;
        byte bW11 = -1;
        byte bW12 = -1;
        int iC = 0;
        CameraPosition cameraPosition = null;
        Float fZ = null;
        Float fZ2 = null;
        LatLngBounds latLngBounds = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            switch (v1.a.u(iA)) {
                case 2:
                    bW = v1.a.w(parcel, iA);
                    break;
                case 3:
                    bW2 = v1.a.w(parcel, iA);
                    break;
                case 4:
                    iC = v1.a.C(parcel, iA);
                    break;
                case 5:
                    cameraPosition = (CameraPosition) v1.a.n(parcel, iA, CameraPosition.CREATOR);
                    break;
                case 6:
                    bW3 = v1.a.w(parcel, iA);
                    break;
                case 7:
                    bW4 = v1.a.w(parcel, iA);
                    break;
                case 8:
                    bW5 = v1.a.w(parcel, iA);
                    break;
                case 9:
                    bW6 = v1.a.w(parcel, iA);
                    break;
                case 10:
                    bW7 = v1.a.w(parcel, iA);
                    break;
                case 11:
                    bW8 = v1.a.w(parcel, iA);
                    break;
                case 12:
                    bW9 = v1.a.w(parcel, iA);
                    break;
                case 13:
                default:
                    v1.a.H(parcel, iA);
                    break;
                case 14:
                    bW10 = v1.a.w(parcel, iA);
                    break;
                case 15:
                    bW11 = v1.a.w(parcel, iA);
                    break;
                case 16:
                    fZ = v1.a.z(parcel, iA);
                    break;
                case 17:
                    fZ2 = v1.a.z(parcel, iA);
                    break;
                case 18:
                    latLngBounds = (LatLngBounds) v1.a.n(parcel, iA, LatLngBounds.CREATOR);
                    break;
                case 19:
                    bW12 = v1.a.w(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new GoogleMapOptions(bW, bW2, iC, cameraPosition, bW3, bW4, bW5, bW6, bW7, bW8, bW9, bW10, bW11, fZ, fZ2, latLngBounds, bW12);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new GoogleMapOptions[i7];
    }
}
