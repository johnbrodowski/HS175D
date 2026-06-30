package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u1.q;

/* JADX INFO: loaded from: classes.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new q();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RootTelemetryConfiguration f1087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f1088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f1089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f1090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int[] f1092f;

    public ConnectionTelemetryConfiguration(RootTelemetryConfiguration rootTelemetryConfiguration, boolean z7, boolean z8, int[] iArr, int i7, int[] iArr2) {
        this.f1087a = rootTelemetryConfiguration;
        this.f1088b = z7;
        this.f1089c = z8;
        this.f1090d = iArr;
        this.f1091e = i7;
        this.f1092f = iArr2;
    }

    public int A() {
        return this.f1091e;
    }

    public int[] B() {
        return this.f1090d;
    }

    public int[] C() {
        return this.f1092f;
    }

    public boolean D() {
        return this.f1088b;
    }

    public boolean E() {
        return this.f1089c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.q(parcel, 1, this.f1087a, i7, false);
        v1.b.c(parcel, 2, D());
        v1.b.c(parcel, 3, E());
        v1.b.l(parcel, 4, B(), false);
        v1.b.k(parcel, 5, A());
        v1.b.l(parcel, 6, C(), false);
        v1.b.b(parcel, iA);
    }
}
