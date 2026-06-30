package h2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaLink;
import com.google.android.gms.maps.model.StreetViewPanoramaLocation;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        StreetViewPanoramaLink[] streetViewPanoramaLinkArr = null;
        LatLng latLng = null;
        String strO = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 2) {
                streetViewPanoramaLinkArr = (StreetViewPanoramaLink[]) v1.a.r(parcel, iA, StreetViewPanoramaLink.CREATOR);
            } else if (iU == 3) {
                latLng = (LatLng) v1.a.n(parcel, iA, LatLng.CREATOR);
            } else if (iU != 4) {
                v1.a.H(parcel, iA);
            } else {
                strO = v1.a.o(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new StreetViewPanoramaLocation(streetViewPanoramaLinkArr, latLng, strO);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new StreetViewPanoramaLocation[i7];
    }
}
