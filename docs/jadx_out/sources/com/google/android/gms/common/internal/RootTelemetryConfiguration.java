package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u1.o;

/* JADX INFO: loaded from: classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new o();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f1120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1123e;

    public RootTelemetryConfiguration(int i7, boolean z7, boolean z8, int i8, int i9) {
        this.f1119a = i7;
        this.f1120b = z7;
        this.f1121c = z8;
        this.f1122d = i8;
        this.f1123e = i9;
    }

    public int A() {
        return this.f1122d;
    }

    public int B() {
        return this.f1123e;
    }

    public boolean C() {
        return this.f1120b;
    }

    public boolean D() {
        return this.f1121c;
    }

    public int E() {
        return this.f1119a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, E());
        v1.b.c(parcel, 2, C());
        v1.b.c(parcel, 3, D());
        v1.b.k(parcel, 4, A());
        v1.b.k(parcel, 5, B());
        v1.b.b(parcel, iA);
    }
}
