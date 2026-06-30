package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import v1.b;
import w1.a;

/* JADX INFO: loaded from: classes.dex */
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1146c;

    public FavaDiagnosticsEntity(int i7, String str, int i8) {
        this.f1144a = i7;
        this.f1145b = str;
        this.f1146c = i8;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = b.a(parcel);
        b.k(parcel, 1, this.f1144a);
        b.r(parcel, 2, this.f1145b, false);
        b.k(parcel, 3, this.f1146c);
        b.b(parcel, iA);
    }
}
