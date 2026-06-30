package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import u1.g;

/* JADX INFO: loaded from: classes.dex */
@KeepName
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final a f1045k = new b(new String[0], null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f1046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f1047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f1048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CursorWindow[] f1049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f1050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bundle f1051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f1052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1054i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1055j = true;

    DataHolder(int i7, String[] strArr, CursorWindow[] cursorWindowArr, int i8, Bundle bundle) {
        this.f1046a = i7;
        this.f1047b = strArr;
        this.f1049d = cursorWindowArr;
        this.f1050e = i8;
        this.f1051f = bundle;
    }

    public final Bundle A() {
        return this.f1051f;
    }

    public final int B() {
        return this.f1050e;
    }

    public final boolean C() {
        boolean z7;
        synchronized (this) {
            z7 = this.f1054i;
        }
        return z7;
    }

    public final void D() {
        this.f1048c = new Bundle();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            String[] strArr = this.f1047b;
            if (i8 >= strArr.length) {
                break;
            }
            this.f1048c.putInt(strArr[i8], i8);
            i8++;
        }
        this.f1052g = new int[this.f1049d.length];
        int numRows = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.f1049d;
            if (i7 >= cursorWindowArr.length) {
                this.f1053h = numRows;
                return;
            }
            this.f1052g[i7] = numRows;
            numRows += this.f1049d[i7].getNumRows() - (numRows - cursorWindowArr[i7].getStartPosition());
            i7++;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            try {
                if (!this.f1054i) {
                    this.f1054i = true;
                    int i7 = 0;
                    while (true) {
                        CursorWindow[] cursorWindowArr = this.f1049d;
                        if (i7 >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i7].close();
                        i7++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final void finalize() throws Throwable {
        try {
            if (this.f1055j && this.f1049d.length > 0 && !C()) {
                close();
                String string = toString();
                StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 178);
                sb.append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ");
                sb.append(string);
                sb.append(")");
                Log.e("DataBuffer", sb.toString());
            }
        } finally {
            super.finalize();
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        int iA = v1.b.a(parcel);
        v1.b.s(parcel, 1, this.f1047b, false);
        v1.b.u(parcel, 2, this.f1049d, i7, false);
        v1.b.k(parcel, 3, B());
        v1.b.d(parcel, 4, A(), false);
        v1.b.k(parcel, 1000, this.f1046a);
        v1.b.b(parcel, iA);
        if ((i7 & 1) != 0) {
            close();
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String[] f1056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList f1057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f1058c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final HashMap f1059d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f1060e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f1061f;

        private a(String[] strArr, String str) {
            this.f1056a = (String[]) g.j(strArr);
            this.f1057b = new ArrayList();
            this.f1058c = str;
            this.f1059d = new HashMap();
            this.f1060e = false;
            this.f1061f = null;
        }

        /* synthetic */ a(String[] strArr, String str, b bVar) {
            this(strArr, null);
        }
    }
}
