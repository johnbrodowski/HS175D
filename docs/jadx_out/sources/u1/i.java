package u1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        String strO = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                iC = v1.a.C(parcel, iA);
            } else if (iU != 2) {
                v1.a.H(parcel, iA);
            } else {
                strO = v1.a.o(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new ClientIdentity(iC, strO);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new ClientIdentity[i7];
    }
}
