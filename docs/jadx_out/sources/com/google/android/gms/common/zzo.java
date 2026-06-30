package com.google.android.gms.common;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import z1.b;

/* JADX INFO: loaded from: classes.dex */
public final class zzo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzo> CREATOR = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f1200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f1202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f1203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f1204f;

    zzo(String str, boolean z7, boolean z8, IBinder iBinder, boolean z9, boolean z10) {
        this.f1199a = str;
        this.f1200b = z7;
        this.f1201c = z8;
        this.f1202d = (Context) z1.d.v0(b.a.u0(iBinder));
        this.f1203e = z9;
        this.f1204f = z10;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.IBinder, z1.b] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        String str = this.f1199a;
        int iA = v1.b.a(parcel);
        v1.b.r(parcel, 1, str, false);
        v1.b.c(parcel, 2, this.f1200b);
        v1.b.c(parcel, 3, this.f1201c);
        v1.b.j(parcel, 4, z1.d.w0(this.f1202d), false);
        v1.b.c(parcel, 5, this.f1203e);
        v1.b.c(parcel, 6, this.f1204f);
        v1.b.b(parcel, iA);
    }
}
