package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        int iC2 = 0;
        int iC3 = 0;
        int iC4 = 0;
        boolean zV = false;
        String strO = null;
        ArrayList arrayListQ = null;
        String strO2 = null;
        String strO3 = null;
        String strO4 = null;
        String strO5 = null;
        long jF = 0;
        long jF2 = 0;
        long jF3 = 0;
        float fY = 0.0f;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            switch (v1.a.u(iA)) {
                case 1:
                    iC = v1.a.C(parcel, iA);
                    break;
                case 2:
                    jF = v1.a.F(parcel, iA);
                    break;
                case 3:
                case 7:
                case 9:
                default:
                    v1.a.H(parcel, iA);
                    break;
                case 4:
                    strO = v1.a.o(parcel, iA);
                    break;
                case 5:
                    iC3 = v1.a.C(parcel, iA);
                    break;
                case 6:
                    arrayListQ = v1.a.q(parcel, iA);
                    break;
                case 8:
                    jF2 = v1.a.F(parcel, iA);
                    break;
                case 10:
                    strO3 = v1.a.o(parcel, iA);
                    break;
                case 11:
                    iC2 = v1.a.C(parcel, iA);
                    break;
                case 12:
                    strO2 = v1.a.o(parcel, iA);
                    break;
                case 13:
                    strO4 = v1.a.o(parcel, iA);
                    break;
                case 14:
                    iC4 = v1.a.C(parcel, iA);
                    break;
                case 15:
                    fY = v1.a.y(parcel, iA);
                    break;
                case 16:
                    jF3 = v1.a.F(parcel, iA);
                    break;
                case 17:
                    strO5 = v1.a.o(parcel, iA);
                    break;
                case 18:
                    zV = v1.a.v(parcel, iA);
                    break;
            }
        }
        v1.a.t(parcel, I);
        return new WakeLockEvent(iC, jF, iC2, strO, iC3, arrayListQ, strO2, jF2, iC4, strO3, strO4, fY, jF3, strO5, zV);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new WakeLockEvent[i7];
    }
}
