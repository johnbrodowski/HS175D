package h2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.Tile;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        byte[] bArrG = null;
        int iC2 = 0;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 2) {
                iC = v1.a.C(parcel, iA);
            } else if (iU == 3) {
                iC2 = v1.a.C(parcel, iA);
            } else if (iU != 4) {
                v1.a.H(parcel, iA);
            } else {
                bArrG = v1.a.g(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new Tile(iC, iC2, bArrG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new Tile[i7];
    }
}
