package com.hy.syma.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class MVEffectInfo implements Parcelable {
    public static final Parcelable.Creator<MVEffectInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5948d;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MVEffectInfo createFromParcel(Parcel parcel) {
            return new MVEffectInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MVEffectInfo[] newArray(int i7) {
            return new MVEffectInfo[i7];
        }
    }

    protected MVEffectInfo(Parcel parcel) {
        this.f5945a = parcel.readString();
        this.f5946b = parcel.readString();
        this.f5947c = parcel.readString();
        this.f5948d = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "MVEffectInfo{name='" + this.f5945a + "', path='" + this.f5946b + "', image='" + this.f5947c + "', state=" + this.f5948d + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f5945a);
        parcel.writeString(this.f5946b);
        parcel.writeString(this.f5947c);
        parcel.writeInt(this.f5948d);
    }
}
