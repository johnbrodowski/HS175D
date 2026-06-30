package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Locale;
import u1.f;
import v1.b;

/* JADX INFO: loaded from: classes.dex */
public final class WebImage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WebImage> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f1075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1077d;

    WebImage(int i7, Uri uri, int i8, int i9) {
        this.f1074a = i7;
        this.f1075b = uri;
        this.f1076c = i8;
        this.f1077d = i9;
    }

    public final Uri A() {
        return this.f1075b;
    }

    public final int a() {
        return this.f1076c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof WebImage)) {
            WebImage webImage = (WebImage) obj;
            if (f.a(this.f1075b, webImage.f1075b) && this.f1076c == webImage.f1076c && this.f1077d == webImage.f1077d) {
                return true;
            }
        }
        return false;
    }

    public final int getHeight() {
        return this.f1077d;
    }

    public final int hashCode() {
        return f.b(this.f1075b, Integer.valueOf(this.f1076c), Integer.valueOf(this.f1077d));
    }

    public final String toString() {
        return String.format(Locale.US, "Image %dx%d %s", Integer.valueOf(this.f1076c), Integer.valueOf(this.f1077d), this.f1075b.toString());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = b.a(parcel);
        b.k(parcel, 1, this.f1074a);
        b.q(parcel, 2, A(), i7, false);
        b.k(parcel, 3, a());
        b.k(parcel, 4, getHeight());
        b.b(parcel, iA);
    }
}
