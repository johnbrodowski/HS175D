package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class zzak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzak> CREATOR = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f1128a;

    zzak(int i7) {
        this.f1128a = i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f1128a;
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, i8);
        v1.b.b(parcel, iA);
    }
}
