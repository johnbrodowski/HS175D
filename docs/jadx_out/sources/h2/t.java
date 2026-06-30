package h2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.VisibleRegion;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        LatLng latLng = null;
        LatLng latLng2 = null;
        LatLng latLng3 = null;
        LatLng latLng4 = null;
        LatLngBounds latLngBounds = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 2) {
                latLng = (LatLng) v1.a.n(parcel, iA, LatLng.CREATOR);
            } else if (iU == 3) {
                latLng2 = (LatLng) v1.a.n(parcel, iA, LatLng.CREATOR);
            } else if (iU == 4) {
                latLng3 = (LatLng) v1.a.n(parcel, iA, LatLng.CREATOR);
            } else if (iU == 5) {
                latLng4 = (LatLng) v1.a.n(parcel, iA, LatLng.CREATOR);
            } else if (iU != 6) {
                v1.a.H(parcel, iA);
            } else {
                latLngBounds = (LatLngBounds) v1.a.n(parcel, iA, LatLngBounds.CREATOR);
            }
        }
        v1.a.t(parcel, I);
        return new VisibleRegion(latLng, latLng2, latLng3, latLng4, latLngBounds);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new VisibleRegion[i7];
    }
}
