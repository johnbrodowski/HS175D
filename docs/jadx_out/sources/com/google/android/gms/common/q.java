package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        boolean zV = false;
        boolean zV2 = false;
        boolean zV3 = false;
        boolean zV4 = false;
        String strO = null;
        IBinder iBinderB = null;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            switch (v1.a.u(iA)) {
                case 1:
                    strO = v1.a.o(parcel, iA);
                    break;
                case 2:
                    zV = v1.a.v(parcel, iA);
                    break;
                case 3:
                    zV2 = v1.a.v(parcel, iA);
                    break;
                case 4:
                    iBinderB = v1.a.B(parcel, iA);
                    break;
                case 5:
                    zV3 = v1.a.v(parcel, iA);
                    break;
                case 6:
                    zV4 = v1.a.v(parcel, iA);
                    break;
                default:
                    v1.a.H(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new zzo(strO, zV, zV2, iBinderB, zV3, zV4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zzo[i7];
    }
}
