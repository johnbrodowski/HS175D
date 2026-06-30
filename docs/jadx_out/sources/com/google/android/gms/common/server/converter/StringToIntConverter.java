package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.a {
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap f1148b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray f1149c = new SparseArray();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList f1150d = null;

    StringToIntConverter(int i7, ArrayList arrayList) {
        this.f1147a = i7;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            zaa zaaVar = (zaa) obj;
            A(zaaVar.f1152b, zaaVar.f1153c);
        }
    }

    public final StringToIntConverter A(String str, int i7) {
        this.f1148b.put(str, Integer.valueOf(i7));
        this.f1149c.put(i7, str);
        return this;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.a
    public final /* synthetic */ Object d(Object obj) {
        String str = (String) this.f1149c.get(((Integer) obj).intValue());
        return (str == null && this.f1148b.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1147a);
        ArrayList arrayList = new ArrayList();
        for (String str : this.f1148b.keySet()) {
            arrayList.add(new zaa(str, ((Integer) this.f1148b.get(str)).intValue()));
        }
        v1.b.v(parcel, 2, arrayList, false);
        v1.b.b(parcel, iA);
    }

    public static final class zaa extends AbstractSafeParcelable {
        public static final Parcelable.Creator<zaa> CREATOR = new c();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f1151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f1152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f1153c;

        zaa(int i7, String str, int i8) {
            this.f1151a = i7;
            this.f1152b = str;
            this.f1153c = i8;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            int iA = v1.b.a(parcel);
            v1.b.k(parcel, 1, this.f1151a);
            v1.b.r(parcel, 2, this.f1152b, false);
            v1.b.k(parcel, 3, this.f1153c);
            v1.b.b(parcel, iA);
        }

        zaa(String str, int i7) {
            this.f1151a = 1;
            this.f1152b = str;
            this.f1153c = i7;
        }
    }
}
