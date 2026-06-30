package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zaj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaj> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectionResult f1402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ResolveAccountResponse f1403c;

    zaj(int i7, ConnectionResult connectionResult, ResolveAccountResponse resolveAccountResponse) {
        this.f1401a = i7;
        this.f1402b = connectionResult;
        this.f1403c = resolveAccountResponse;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1401a);
        v1.b.q(parcel, 2, this.f1402b, i7, false);
        v1.b.q(parcel, 3, this.f1403c, i7, false);
        v1.b.b(parcel, iA);
    }
}
