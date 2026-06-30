package h2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.PatternItem;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        Float fZ = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 2) {
                iC = v1.a.C(parcel, iA);
            } else if (iU != 3) {
                v1.a.H(parcel, iA);
            } else {
                fZ = v1.a.z(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new PatternItem(iC, fZ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new PatternItem[i7];
    }
}
