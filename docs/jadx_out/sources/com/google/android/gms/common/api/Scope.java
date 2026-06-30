package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u1.g;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Scope> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f1019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1020b;

    Scope(int i7, String str) {
        g.e(str, "scopeUri must not be null or empty");
        this.f1019a = i7;
        this.f1020b = str;
    }

    public String A() {
        return this.f1020b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f1020b.equals(((Scope) obj).f1020b);
        }
        return false;
    }

    public int hashCode() {
        return this.f1020b.hashCode();
    }

    public String toString() {
        return this.f1020b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f1019a;
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, i8);
        v1.b.r(parcel, 2, A(), false);
        v1.b.b(parcel, iA);
    }

    public Scope(String str) {
        this(1, str);
    }
}
