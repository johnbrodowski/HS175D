package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class ResolveAccountRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ResolveAccountRequest> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Account f1111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final GoogleSignInAccount f1113d;

    ResolveAccountRequest(int i7, Account account, int i8, GoogleSignInAccount googleSignInAccount) {
        this.f1110a = i7;
        this.f1111b = account;
        this.f1112c = i8;
        this.f1113d = googleSignInAccount;
    }

    public Account A() {
        return this.f1111b;
    }

    public int B() {
        return this.f1112c;
    }

    public GoogleSignInAccount C() {
        return this.f1113d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1110a);
        v1.b.q(parcel, 2, A(), i7, false);
        v1.b.k(parcel, 3, B());
        v1.b.q(parcel, 4, C(), i7, false);
        v1.b.b(parcel, iA);
    }
}
