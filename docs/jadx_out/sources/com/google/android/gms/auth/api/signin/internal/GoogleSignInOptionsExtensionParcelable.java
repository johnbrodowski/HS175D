package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import v1.b;

/* JADX INFO: loaded from: classes.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f998c;

    GoogleSignInOptionsExtensionParcelable(int i7, int i8, Bundle bundle) {
        this.f996a = i7;
        this.f997b = i8;
        this.f998c = bundle;
    }

    public int A() {
        return this.f997b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = b.a(parcel);
        b.k(parcel, 1, this.f996a);
        b.k(parcel, 2, A());
        b.d(parcel, 3, this.f998c, false);
        b.b(parcel, iA);
    }
}
