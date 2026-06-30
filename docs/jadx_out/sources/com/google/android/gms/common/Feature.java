package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u1.f;

/* JADX INFO: loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Feature> CREATOR = new r1.e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f1006c;

    public Feature(String str, int i7, long j7) {
        this.f1004a = str;
        this.f1005b = i7;
        this.f1006c = j7;
    }

    public String A() {
        return this.f1004a;
    }

    public long B() {
        long j7 = this.f1006c;
        return j7 == -1 ? this.f1005b : j7;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (((A() != null && A().equals(feature.A())) || (A() == null && feature.A() == null)) && B() == feature.B()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return u1.f.b(A(), Long.valueOf(B()));
    }

    public final String toString() {
        f.a aVarC = u1.f.c(this);
        aVarC.a("name", A());
        aVarC.a("version", Long.valueOf(B()));
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.r(parcel, 1, A(), false);
        v1.b.k(parcel, 2, this.f1005b);
        v1.b.o(parcel, 3, B());
        v1.b.b(parcel, iA);
    }
}
