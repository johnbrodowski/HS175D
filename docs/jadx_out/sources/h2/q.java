package h2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        float fY = 0.0f;
        float fY2 = 0.0f;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 2) {
                fY = v1.a.y(parcel, iA);
            } else if (iU != 3) {
                v1.a.H(parcel, iA);
            } else {
                fY2 = v1.a.y(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new StreetViewPanoramaOrientation(fY, fY2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new StreetViewPanoramaOrientation[i7];
    }
}
