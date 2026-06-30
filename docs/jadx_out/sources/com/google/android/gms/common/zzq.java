package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f1205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1208d;

    zzq(boolean z7, String str, int i7, int i8) {
        this.f1205a = z7;
        this.f1206b = str;
        this.f1207c = t.a(i7) - 1;
        this.f1208d = g.a(i8) - 1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.c(parcel, 1, this.f1205a);
        v1.b.r(parcel, 2, this.f1206b, false);
        v1.b.k(parcel, 3, this.f1207c);
        v1.b.k(parcel, 4, this.f1208d);
        v1.b.b(parcel, iA);
    }
}
