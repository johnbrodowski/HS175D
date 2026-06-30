package u1;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        RootTelemetryConfiguration rootTelemetryConfiguration = null;
        int[] iArrJ = null;
        int[] iArrJ2 = null;
        boolean zV = false;
        boolean zV2 = false;
        int iC = 0;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            switch (v1.a.u(iA)) {
                case 1:
                    rootTelemetryConfiguration = (RootTelemetryConfiguration) v1.a.n(parcel, iA, RootTelemetryConfiguration.CREATOR);
                    break;
                case 2:
                    zV = v1.a.v(parcel, iA);
                    break;
                case 3:
                    zV2 = v1.a.v(parcel, iA);
                    break;
                case 4:
                    iArrJ = v1.a.j(parcel, iA);
                    break;
                case 5:
                    iC = v1.a.C(parcel, iA);
                    break;
                case 6:
                    iArrJ2 = v1.a.j(parcel, iA);
                    break;
                default:
                    v1.a.H(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, zV, zV2, iArrJ, iC, iArrJ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new ConnectionTelemetryConfiguration[i7];
    }
}
