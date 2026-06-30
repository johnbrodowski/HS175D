package h2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        float fY = 0.0f;
        float fY2 = 0.0f;
        float fY3 = 0.0f;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 2) {
                fY = v1.a.y(parcel, iA);
            } else if (iU == 3) {
                fY2 = v1.a.y(parcel, iA);
            } else if (iU != 4) {
                v1.a.H(parcel, iA);
            } else {
                fY3 = v1.a.y(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new StreetViewPanoramaCamera(fY, fY2, fY3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new StreetViewPanoramaCamera[i7];
    }
}
