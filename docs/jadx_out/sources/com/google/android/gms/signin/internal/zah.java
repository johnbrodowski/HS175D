package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ResolveAccountRequest;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zah extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zah> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ResolveAccountRequest f1400b;

    zah(int i7, ResolveAccountRequest resolveAccountRequest) {
        this.f1399a = i7;
        this.f1400b = resolveAccountRequest;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1399a);
        v1.b.q(parcel, 2, this.f1400b, i7, false);
        v1.b.b(parcel, iA);
    }
}
