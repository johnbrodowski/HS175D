package com.hy.syma.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class MVCutToInfo implements Parcelable {
    public static final Parcelable.Creator<MVCutToInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5944d;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MVCutToInfo createFromParcel(Parcel parcel) {
            return new MVCutToInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MVCutToInfo[] newArray(int i7) {
            return new MVCutToInfo[i7];
        }
    }

    protected MVCutToInfo(Parcel parcel) {
        this.f5941a = parcel.readInt();
        this.f5942b = parcel.readInt();
        this.f5943c = parcel.readInt();
        this.f5944d = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "MVCutToInfo{duration=" + this.f5941a + ", rId=" + this.f5942b + ", stateTag=" + this.f5943c + ", loadState=" + this.f5944d + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f5941a);
        parcel.writeInt(this.f5942b);
        parcel.writeInt(this.f5943c);
    }
}
