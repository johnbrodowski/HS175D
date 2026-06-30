package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes.dex */
public class ClientIdentity extends AbstractSafeParcelable {
    public static final Parcelable.Creator<ClientIdentity> CREATOR = new u1.i();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1086b;

    public ClientIdentity(int i7, String str) {
        this.f1085a = i7;
        this.f1086b = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof ClientIdentity)) {
            ClientIdentity clientIdentity = (ClientIdentity) obj;
            if (clientIdentity.f1085a == this.f1085a && u1.f.a(clientIdentity.f1086b, this.f1086b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f1085a;
    }

    public String toString() {
        int i7 = this.f1085a;
        String str = this.f1086b;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12);
        sb.append(i7);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1085a);
        v1.b.r(parcel, 2, this.f1086b, false);
        v1.b.b(parcel, iA);
    }
}
