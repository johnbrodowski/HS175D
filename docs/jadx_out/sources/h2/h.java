package h2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        LatLng latLng = null;
        float fY = 0.0f;
        float fY2 = 0.0f;
        float fY3 = 0.0f;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 2) {
                latLng = (LatLng) v1.a.n(parcel, iA, LatLng.CREATOR);
            } else if (iU == 3) {
                fY = v1.a.y(parcel, iA);
            } else if (iU == 4) {
                fY2 = v1.a.y(parcel, iA);
            } else if (iU != 5) {
                v1.a.H(parcel, iA);
            } else {
                fY3 = v1.a.y(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new CameraPosition(latLng, fY, fY2, fY3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new CameraPosition[i7];
    }
}
