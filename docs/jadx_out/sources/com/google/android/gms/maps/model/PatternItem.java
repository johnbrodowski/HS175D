package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import h2.l;

/* JADX INFO: loaded from: classes.dex */
public class PatternItem extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PatternItem> CREATOR = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Float f1338b;

    public PatternItem(int i7, Float f7) {
        boolean z7 = true;
        if (i7 != 1 && (f7 == null || f7.floatValue() < 0.0f)) {
            z7 = false;
        }
        String strValueOf = String.valueOf(f7);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 45);
        sb.append("Invalid PatternItem: type=");
        sb.append(i7);
        sb.append(" length=");
        sb.append(strValueOf);
        u1.g.b(z7, sb.toString());
        this.f1337a = i7;
        this.f1338b = f7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PatternItem)) {
            return false;
        }
        PatternItem patternItem = (PatternItem) obj;
        return this.f1337a == patternItem.f1337a && u1.f.a(this.f1338b, patternItem.f1338b);
    }

    public int hashCode() {
        return u1.f.b(Integer.valueOf(this.f1337a), this.f1338b);
    }

    public String toString() {
        int i7 = this.f1337a;
        String strValueOf = String.valueOf(this.f1338b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 39);
        sb.append("[PatternItem: type=");
        sb.append(i7);
        sb.append(" length=");
        sb.append(strValueOf);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 2, this.f1337a);
        v1.b.i(parcel, 3, this.f1338b, false);
        v1.b.b(parcel, iA);
    }
}
