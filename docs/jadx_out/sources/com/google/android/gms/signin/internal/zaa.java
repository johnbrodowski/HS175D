package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Intent f1398c;

    zaa(int i7, int i8, Intent intent) {
        this.f1396a = i7;
        this.f1397b = i8;
        this.f1398c = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1396a);
        v1.b.k(parcel, 2, this.f1397b);
        v1.b.q(parcel, 3, this.f1398c, i7, false);
        v1.b.b(parcel, iA);
    }
}
