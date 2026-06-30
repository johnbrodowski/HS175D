package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;

/* JADX INFO: loaded from: classes.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StringToIntConverter f1155b;

    zaa(int i7, StringToIntConverter stringToIntConverter) {
        this.f1154a = i7;
        this.f1155b = stringToIntConverter;
    }

    public static zaa A(FastJsonResponse.a aVar) {
        if (aVar instanceof StringToIntConverter) {
            return new zaa((StringToIntConverter) aVar);
        }
        throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
    }

    public final FastJsonResponse.a B() {
        StringToIntConverter stringToIntConverter = this.f1155b;
        if (stringToIntConverter != null) {
            return stringToIntConverter;
        }
        throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.k(parcel, 1, this.f1154a);
        v1.b.q(parcel, 2, this.f1155b, i7, false);
        v1.b.b(parcel, iA);
    }

    private zaa(StringToIntConverter stringToIntConverter) {
        this.f1154a = 1;
        this.f1155b = stringToIntConverter;
    }
}
