package h2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        double dX = 0.0d;
        double dX2 = 0.0d;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 2) {
                dX = v1.a.x(parcel, iA);
            } else if (iU != 3) {
                v1.a.H(parcel, iA);
            } else {
                dX2 = v1.a.x(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new LatLng(dX, dX2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new LatLng[i7];
    }
}
