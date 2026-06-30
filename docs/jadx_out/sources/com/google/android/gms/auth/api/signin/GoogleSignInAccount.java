package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import x1.e;

/* JADX INFO: loaded from: classes.dex */
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static x1.c f956n = e.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f963g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f964h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f965i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f966j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f967k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f968l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Set f969m = new HashSet();

    GoogleSignInAccount(int i7, String str, String str2, String str3, String str4, Uri uri, String str5, long j7, String str6, List list, String str7, String str8) {
        this.f957a = i7;
        this.f958b = str;
        this.f959c = str2;
        this.f960d = str3;
        this.f961e = str4;
        this.f962f = uri;
        this.f963g = str5;
        this.f964h = j7;
        this.f965i = str6;
        this.f966j = list;
        this.f967k = str7;
        this.f968l = str8;
    }

    public String A() {
        return this.f961e;
    }

    public String B() {
        return this.f960d;
    }

    public String C() {
        return this.f968l;
    }

    public String D() {
        return this.f967k;
    }

    public String E() {
        return this.f958b;
    }

    public String F() {
        return this.f959c;
    }

    public Uri G() {
        return this.f962f;
    }

    public Set H() {
        HashSet hashSet = new HashSet(this.f966j);
        hashSet.addAll(this.f969m);
        return hashSet;
    }

    public String I() {
        return this.f963g;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f965i.equals(this.f965i) && googleSignInAccount.H().equals(H());
    }

    public int hashCode() {
        return ((this.f965i.hashCode() + 527) * 31) + H().hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f957a);
        v1.b.r(parcel, 2, E(), false);
        v1.b.r(parcel, 3, F(), false);
        v1.b.r(parcel, 4, B(), false);
        v1.b.r(parcel, 5, A(), false);
        v1.b.q(parcel, 6, G(), i7, false);
        v1.b.r(parcel, 7, I(), false);
        v1.b.o(parcel, 8, this.f964h);
        v1.b.r(parcel, 9, this.f965i, false);
        v1.b.v(parcel, 10, this.f966j, false);
        v1.b.r(parcel, 11, D(), false);
        v1.b.r(parcel, 12, C(), false);
        v1.b.b(parcel, iA);
    }
}
