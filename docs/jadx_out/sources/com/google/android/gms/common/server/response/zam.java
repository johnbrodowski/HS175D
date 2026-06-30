package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* JADX INFO: loaded from: classes.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f1182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final FastJsonResponse.Field f1183c;

    zam(int i7, String str, FastJsonResponse.Field field) {
        this.f1181a = i7;
        this.f1182b = str;
        this.f1183c = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1181a);
        v1.b.r(parcel, 2, this.f1182b, false);
        v1.b.q(parcel, 3, this.f1183c, i7, false);
        v1.b.b(parcel, iA);
    }

    zam(String str, FastJsonResponse.Field field) {
        this.f1181a = 1;
        this.f1182b = str;
        this.f1183c = field;
    }
}
