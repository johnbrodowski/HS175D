package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import u1.f;

/* JADX INFO: loaded from: classes.dex */
public final class ConnectionResult extends AbstractSafeParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f1000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PendingIntent f1002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f1003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConnectionResult f999e = new ConnectionResult(0);

    @NonNull
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new f();

    ConnectionResult(int i7, int i8, PendingIntent pendingIntent, String str) {
        this.f1000a = i7;
        this.f1001b = i8;
        this.f1002c = pendingIntent;
        this.f1003d = str;
    }

    static String E(int i7) {
        if (i7 == 99) {
            return "UNFINISHED";
        }
        if (i7 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i7) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i7) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return "UNKNOWN_ERROR_CODE(" + i7 + ")";
                }
        }
    }

    public int A() {
        return this.f1001b;
    }

    public String B() {
        return this.f1003d;
    }

    public PendingIntent C() {
        return this.f1002c;
    }

    public boolean D() {
        return (this.f1001b == 0 || this.f1002c == null) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) obj;
        return this.f1001b == connectionResult.f1001b && u1.f.a(this.f1002c, connectionResult.f1002c) && u1.f.a(this.f1003d, connectionResult.f1003d);
    }

    public int hashCode() {
        return u1.f.b(Integer.valueOf(this.f1001b), this.f1002c, this.f1003d);
    }

    public String toString() {
        f.a aVarC = u1.f.c(this);
        aVarC.a("statusCode", E(this.f1001b));
        aVarC.a("resolution", this.f1002c);
        aVarC.a("message", this.f1003d);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int i8 = this.f1000a;
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, i8);
        v1.b.k(parcel, 2, A());
        v1.b.q(parcel, 3, C(), i7, false);
        v1.b.r(parcel, 4, B(), false);
        v1.b.b(parcel, iA);
    }

    public ConnectionResult(int i7) {
        this(i7, null, null);
    }

    public ConnectionResult(int i7, PendingIntent pendingIntent) {
        this(i7, pendingIntent, null);
    }

    public ConnectionResult(int i7, PendingIntent pendingIntent, String str) {
        this(1, i7, pendingIntent, str);
    }
}
