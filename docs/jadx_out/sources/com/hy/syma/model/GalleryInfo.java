package com.hy.syma.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class GalleryInfo implements Parcelable {
    public static final Parcelable.Creator<GalleryInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f5936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f5937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f5938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f5939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5940h;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GalleryInfo createFromParcel(Parcel parcel) {
            return new GalleryInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GalleryInfo[] newArray(int i7) {
            return new GalleryInfo[i7];
        }
    }

    public GalleryInfo(boolean z7) {
        this.f5933a = -1;
        this.f5940h = z7;
    }

    public String A() {
        return this.f5938f;
    }

    public long B() {
        return this.f5937e;
    }

    public String C() {
        return this.f5935c;
    }

    public String D() {
        return this.f5934b;
    }

    public boolean E() {
        return this.f5934b.contains(".jpeg") || this.f5934b.contains(".jpg") || this.f5934b.contains(".mp4");
    }

    public boolean F() {
        return this.f5939g;
    }

    public boolean G() {
        return this.f5933a == 0;
    }

    public void H(String str) {
        this.f5938f = str;
    }

    public void I(long j7) {
        this.f5937e = j7;
    }

    public void J(String str) {
        this.f5935c = str;
    }

    public void K(String str) {
        this.f5934b = str;
    }

    public void L(boolean z7) {
        this.f5939g = z7;
    }

    public void M(String str) {
        if (str.contains(".mp4")) {
            this.f5933a = 1;
            return;
        }
        if (str.contains(".jpeg") || str.contains(".jpg") || str.contains(".JPEG") || str.contains(".JPG")) {
            this.f5933a = 0;
        } else {
            this.f5933a = -1;
        }
    }

    public long d() {
        return this.f5936d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "GalleryInfo{type=" + this.f5933a + ", path='" + this.f5934b + "', isSD='" + this.f5939g + "', name='" + this.f5935c + "', duration=" + this.f5936d + ", ftpPath='" + this.f5938f + "', lastModified=" + this.f5937e + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeByte((byte) this.f5933a);
        parcel.writeString(this.f5934b);
        parcel.writeString(this.f5935c);
        parcel.writeLong(this.f5936d);
    }

    public GalleryInfo() {
        this.f5933a = -1;
        this.f5940h = false;
    }

    public GalleryInfo(int i7, String str, String str2, long j7, long j8) {
        this.f5940h = false;
        this.f5933a = i7;
        this.f5934b = str;
        this.f5935c = str2;
        this.f5936d = j7;
        this.f5937e = j8;
    }

    protected GalleryInfo(Parcel parcel) {
        this.f5933a = -1;
        this.f5940h = false;
        this.f5933a = parcel.readByte();
        this.f5934b = parcel.readString();
        this.f5935c = parcel.readString();
        this.f5936d = parcel.readLong();
    }
}
