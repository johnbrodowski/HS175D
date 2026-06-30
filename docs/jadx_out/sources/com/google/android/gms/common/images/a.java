package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int I = v1.a.I(parcel);
        int iC = 0;
        int iC2 = 0;
        Uri uri = null;
        int iC3 = 0;
        while (parcel.dataPosition() < I) {
            int iA = v1.a.A(parcel);
            int iU = v1.a.u(iA);
            if (iU == 1) {
                iC = v1.a.C(parcel, iA);
            } else if (iU == 2) {
                uri = (Uri) v1.a.n(parcel, iA, Uri.CREATOR);
            } else if (iU == 3) {
                iC3 = v1.a.C(parcel, iA);
            } else if (iU != 4) {
                v1.a.H(parcel, iA);
            } else {
                iC2 = v1.a.C(parcel, iA);
            }
        }
        v1.a.t(parcel, I);
        return new WebImage(iC, uri, iC3, iC2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new WebImage[i7];
    }
}
