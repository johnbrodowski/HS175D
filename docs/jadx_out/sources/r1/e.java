package r1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        long jF = -1;
        int iC = 0;
        String strO = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                strO = v1.a.o(parcel, iA);
            } else if (iU == 2) {
                iC = v1.a.C(parcel, iA);
            } else if (iU != 3) {
                v1.a.H(parcel, iA);
            } else {
                jF = v1.a.F(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new Feature(strO, iC, jF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new Feature[i7];
    }
}
