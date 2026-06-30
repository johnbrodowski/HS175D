package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class k extends c2.a implements b {
    k(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.gms.common.internal.b
    public final Account b0() {
        Parcel parcelT0 = t0(2, u0());
        Account account = (Account) c2.c.a(parcelT0, Account.CREATOR);
        parcelT0.recycle();
        return account;
    }
}
