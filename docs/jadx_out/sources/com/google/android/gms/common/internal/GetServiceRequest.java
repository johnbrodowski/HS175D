package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.b;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new j();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final Scope[] f1094o = new Scope[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final Feature[] f1095p = new Feature[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f1096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f1097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f1098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f1099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    IBinder f1100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Scope[] f1101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Bundle f1102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Account f1103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Feature[] f1104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    Feature[] f1105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f1106k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final int f1107l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f1108m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f1109n;

    GetServiceRequest(int i7, int i8, int i9, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, Feature[] featureArr, Feature[] featureArr2, boolean z7, int i10, boolean z8, String str2) {
        scopeArr = scopeArr == null ? f1094o : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        featureArr = featureArr == null ? f1095p : featureArr;
        featureArr2 = featureArr2 == null ? f1095p : featureArr2;
        this.f1096a = i7;
        this.f1097b = i8;
        this.f1098c = i9;
        if ("com.google.android.gms".equals(str)) {
            this.f1099d = "com.google.android.gms";
        } else {
            this.f1099d = str;
        }
        if (i7 < 2) {
            this.f1103h = iBinder != null ? a.v0(b.a.u0(iBinder)) : null;
        } else {
            this.f1100e = iBinder;
            this.f1103h = account;
        }
        this.f1101f = scopeArr;
        this.f1102g = bundle;
        this.f1104i = featureArr;
        this.f1105j = featureArr2;
        this.f1106k = z7;
        this.f1107l = i10;
        this.f1108m = z8;
        this.f1109n = str2;
    }

    public final String A() {
        return this.f1109n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        j.a(this, parcel, i7);
    }
}
