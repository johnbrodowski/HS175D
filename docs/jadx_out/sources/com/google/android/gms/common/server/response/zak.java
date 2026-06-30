package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import u1.g;

/* JADX INFO: loaded from: classes.dex */
public final class zak extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zak> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f1175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList f1176c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f1177d;

    zak(int i7, ArrayList arrayList, String str) {
        this.f1174a = i7;
        HashMap map = new HashMap();
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            zal zalVar = (zal) arrayList.get(i8);
            String str2 = zalVar.f1179b;
            HashMap map2 = new HashMap();
            int size2 = zalVar.f1180c.size();
            for (int i9 = 0; i9 < size2; i9++) {
                zam zamVar = (zam) zalVar.f1180c.get(i9);
                map2.put(zamVar.f1182b, zamVar.f1183c);
            }
            map.put(str2, map2);
        }
        this.f1175b = map;
        this.f1177d = (String) g.j(str);
        A();
    }

    public final void A() {
        Iterator it = this.f1175b.keySet().iterator();
        while (it.hasNext()) {
            Map map = (Map) this.f1175b.get((String) it.next());
            Iterator it2 = map.keySet().iterator();
            while (it2.hasNext()) {
                ((FastJsonResponse.Field) map.get((String) it2.next())).C(this);
            }
        }
    }

    public final String B() {
        return this.f1177d;
    }

    public final Map C(String str) {
        return (Map) this.f1175b.get(str);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        for (String str : this.f1175b.keySet()) {
            sb.append(str);
            sb.append(":\n");
            Map map = (Map) this.f1175b.get(str);
            for (String str2 : map.keySet()) {
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(map.get(str2));
            }
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1174a);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f1175b.keySet()) {
            arrayList.add(new zal(str, (Map) this.f1175b.get(str)));
        }
        v1.b.v(parcel, 2, arrayList, false);
        v1.b.r(parcel, 3, this.f1177d, false);
        v1.b.b(parcel, iA);
    }
}
