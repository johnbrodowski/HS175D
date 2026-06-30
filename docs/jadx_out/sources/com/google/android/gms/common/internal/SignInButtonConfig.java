package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class SignInButtonConfig extends AbstractSafeParcelable {
    public static final Parcelable.Creator<SignInButtonConfig> CREATOR = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Scope[] f1127d;

    SignInButtonConfig(int i7, int i8, int i9, Scope[] scopeArr) {
        this.f1124a = i7;
        this.f1125b = i8;
        this.f1126c = i9;
        this.f1127d = scopeArr;
    }

    public int A() {
        return this.f1125b;
    }

    public int B() {
        return this.f1126c;
    }

    public Scope[] C() {
        return this.f1127d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1124a);
        v1.b.k(parcel, 2, A());
        v1.b.k(parcel, 3, B());
        v1.b.u(parcel, 4, C(), i7, false);
        v1.b.b(parcel, iA);
    }

    public SignInButtonConfig(int i7, int i8, Scope[] scopeArr) {
        this(1, i7, i8, null);
    }
}
