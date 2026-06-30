package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.List;
import v1.b;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class WakeLockEvent extends StatsEvent {

    @NonNull
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f1184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f1185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f1187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f1188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f1189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f1190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f1191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f1192i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f1193j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f1194k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f1195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final float f1196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f1197n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f1198o;

    WakeLockEvent(int i7, long j7, int i8, String str, int i9, List list, String str2, long j8, int i10, String str3, String str4, float f7, long j9, String str5, boolean z7) {
        this.f1184a = i7;
        this.f1185b = j7;
        this.f1186c = i8;
        this.f1187d = str;
        this.f1188e = str3;
        this.f1189f = str5;
        this.f1190g = i9;
        this.f1191h = list;
        this.f1192i = str2;
        this.f1193j = j8;
        this.f1194k = i10;
        this.f1195l = str4;
        this.f1196m = f7;
        this.f1197n = j9;
        this.f1198o = z7;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int A() {
        return this.f1186c;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long B() {
        return this.f1185b;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String C() {
        List list = this.f1191h;
        String strJoin = list == null ? "" : TextUtils.join(",", list);
        int i7 = this.f1194k;
        String str = this.f1188e;
        String str2 = this.f1195l;
        float f7 = this.f1196m;
        String str3 = this.f1189f;
        int i8 = this.f1190g;
        String str4 = this.f1187d;
        boolean z7 = this.f1198o;
        StringBuilder sb = new StringBuilder();
        sb.append("\t");
        sb.append(str4);
        sb.append("\t");
        sb.append(i8);
        sb.append("\t");
        sb.append(strJoin);
        sb.append("\t");
        sb.append(i7);
        sb.append("\t");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("\t");
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("\t");
        sb.append(f7);
        sb.append("\t");
        sb.append(str3 != null ? str3 : "");
        sb.append("\t");
        sb.append(z7);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = b.a(parcel);
        b.k(parcel, 1, this.f1184a);
        b.o(parcel, 2, this.f1185b);
        b.r(parcel, 4, this.f1187d, false);
        b.k(parcel, 5, this.f1190g);
        b.t(parcel, 6, this.f1191h, false);
        b.o(parcel, 8, this.f1193j);
        b.r(parcel, 10, this.f1188e, false);
        b.k(parcel, 11, this.f1186c);
        b.r(parcel, 12, this.f1192i, false);
        b.r(parcel, 13, this.f1195l, false);
        b.k(parcel, 14, this.f1194k);
        b.h(parcel, 15, this.f1196m);
        b.o(parcel, 16, this.f1197n);
        b.r(parcel, 17, this.f1189f, false);
        b.c(parcel, 18, this.f1198o);
        b.b(parcel, iA);
    }
}
