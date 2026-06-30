package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class AuthAccountRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AuthAccountRequest> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IBinder f1079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Scope[] f1080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f1081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f1082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Account f1083f;

    AuthAccountRequest(int i7, IBinder iBinder, Scope[] scopeArr, Integer num, Integer num2, Account account) {
        this.f1078a = i7;
        this.f1079b = iBinder;
        this.f1080c = scopeArr;
        this.f1081d = num;
        this.f1082e = num2;
        this.f1083f = account;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1078a);
        v1.b.j(parcel, 2, this.f1079b, false);
        v1.b.u(parcel, 3, this.f1080c, i7, false);
        v1.b.m(parcel, 4, this.f1081d, false);
        v1.b.m(parcel, 5, this.f1082e, false);
        v1.b.q(parcel, 6, this.f1083f, i7, false);
        v1.b.b(parcel, iA);
    }
}
