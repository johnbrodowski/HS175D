package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u1.f;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements ReflectedParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PendingIntent f1031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ConnectionResult f1032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Status f1021e = new Status(-1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Status f1022f = new Status(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Status f1023g = new Status(14);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Status f1024h = new Status(8);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Status f1025i = new Status(15);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Status f1026j = new Status(16);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Status f1028l = new Status(17);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Status f1027k = new Status(18);

    @NonNull
    public static final Parcelable.Creator<Status> CREATOR = new b();

    Status(int i7, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.f1029a = i7;
        this.f1030b = str;
        this.f1031c = pendingIntent;
        this.f1032d = connectionResult;
    }

    public ConnectionResult A() {
        return this.f1032d;
    }

    public int B() {
        return this.f1029a;
    }

    public String C() {
        return this.f1030b;
    }

    public final String D() {
        String str = this.f1030b;
        return str != null ? str : s1.b.a(this.f1029a);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f1029a == status.f1029a && f.a(this.f1030b, status.f1030b) && f.a(this.f1031c, status.f1031c) && f.a(this.f1032d, status.f1032d);
    }

    public int hashCode() {
        return f.b(Integer.valueOf(this.f1029a), this.f1030b, this.f1031c, this.f1032d);
    }

    public String toString() {
        f.a aVarC = f.c(this);
        aVarC.a("statusCode", D());
        aVarC.a("resolution", this.f1031c);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, B());
        v1.b.r(parcel, 2, C(), false);
        v1.b.q(parcel, 3, this.f1031c, i7, false);
        v1.b.q(parcel, 4, A(), i7, false);
        v1.b.b(parcel, iA);
    }

    public Status(int i7) {
        this(i7, null);
    }

    public Status(int i7, String str) {
        this(i7, str, null);
    }

    public Status(int i7, String str, PendingIntent pendingIntent) {
        this(i7, str, pendingIntent, null);
    }
}
