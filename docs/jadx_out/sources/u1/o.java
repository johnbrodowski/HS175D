package u1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        boolean zV = false;
        boolean zV2 = false;
        int iC2 = 0;
        int iC3 = 0;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                iC = v1.a.C(parcel, iA);
            } else if (iU == 2) {
                zV = v1.a.v(parcel, iA);
            } else if (iU == 3) {
                zV2 = v1.a.v(parcel, iA);
            } else if (iU == 4) {
                iC2 = v1.a.C(parcel, iA);
            } else if (iU != 5) {
                v1.a.H(parcel, iA);
            } else {
                iC3 = v1.a.C(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new RootTelemetryConfiguration(iC, zV, zV2, iC2, iC3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new RootTelemetryConfiguration[i7];
    }
}
