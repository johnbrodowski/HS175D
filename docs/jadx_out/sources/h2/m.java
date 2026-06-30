package h2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PointOfInterest;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        LatLng latLng = null;
        String strO = null;
        String strO2 = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 2) {
                latLng = (LatLng) v1.a.n(parcel, iA, LatLng.CREATOR);
            } else if (iU == 3) {
                strO = v1.a.o(parcel, iA);
            } else if (iU != 4) {
                v1.a.H(parcel, iA);
            } else {
                strO2 = v1.a.o(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new PointOfInterest(latLng, strO, strO2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new PointOfInterest[i7];
    }
}
