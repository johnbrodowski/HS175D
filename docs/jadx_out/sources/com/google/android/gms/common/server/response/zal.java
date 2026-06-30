package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zal> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f1179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList f1180c;

    zal(int i7, String str, ArrayList arrayList) {
        this.f1178a = i7;
        this.f1179b = str;
        this.f1180c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1178a);
        v1.b.r(parcel, 2, this.f1179b, false);
        v1.b.v(parcel, 3, this.f1180c, false);
        v1.b.b(parcel, iA);
    }

    zal(String str, Map map) {
        ArrayList arrayList;
        this.f1178a = 1;
        this.f1179b = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (String str2 : map.keySet()) {
                arrayList.add(new zam(str2, (FastJsonResponse.Field) map.get(str2)));
            }
        }
        this.f1180c = arrayList;
    }
}
