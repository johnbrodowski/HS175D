package com.hy.syma.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import org.libsdl.app.FrameInfo;

/* JADX INFO: loaded from: classes.dex */
public class MVVideoInfo implements Parcelable {
    public static final Parcelable.Creator<MVVideoInfo> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f5949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List f5950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f5952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int[] f5953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f5954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList f5955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList f5956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f5957i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f5958j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList f5959k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5960l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List f5961m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List f5962n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f5963o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f5964p;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MVVideoInfo createFromParcel(Parcel parcel) {
            return new MVVideoInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MVVideoInfo[] newArray(int i7) {
            return new MVVideoInfo[i7];
        }
    }

    protected MVVideoInfo(Parcel parcel) {
        this.f5949a = parcel.readArrayList(List.class.getClassLoader());
        this.f5950b = parcel.readArrayList(List.class.getClassLoader());
        this.f5951c = parcel.readString();
        this.f5952d = parcel.readArrayList(List.class.getClassLoader());
        Parcelable.Creator<FrameInfo> creator = FrameInfo.CREATOR;
        this.f5954f = parcel.createTypedArrayList(creator);
        this.f5955g = parcel.createTypedArrayList(creator);
        this.f5958j = parcel.readString();
        this.f5960l = parcel.readInt();
        this.f5959k = parcel.readArrayList(List.class.getClassLoader());
        this.f5956h = parcel.createTypedArrayList(MVEffectInfo.CREATOR);
        this.f5957i = parcel.createTypedArrayList(MVCutToInfo.CREATOR);
        this.f5961m = parcel.readArrayList(List.class.getClassLoader());
        this.f5962n = parcel.readArrayList(List.class.getClassLoader());
        this.f5963o = parcel.readInt();
        this.f5964p = parcel.readInt();
        this.f5953e = parcel.createIntArray();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "MVVideoInfo{spss='" + this.f5949a + "', ppss='" + this.f5950b + "', videoPath='" + this.f5951c + "', videoPaths=" + this.f5952d + ", frameInfoList=" + this.f5954f + ", frameInfoEffectList=" + this.f5955g + ", mvStoryboardInfos=" + this.f5956h + ", mvCutInfos=" + this.f5957i + ", musicPath='" + this.f5958j + "', partCountList=" + this.f5959k + ", gpuImageFilterIndex=" + this.f5960l + ", thumblePaths=" + this.f5961m + ", cutToYUVPaths=" + this.f5962n + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeList(this.f5949a);
        parcel.writeList(this.f5950b);
        parcel.writeString(this.f5951c);
        parcel.writeList(this.f5952d);
        parcel.writeTypedList(this.f5954f);
        parcel.writeTypedList(this.f5955g);
        parcel.writeString(this.f5958j);
        parcel.writeInt(this.f5960l);
        parcel.writeList(this.f5959k);
        parcel.writeTypedList(this.f5956h);
        parcel.writeTypedList(this.f5957i);
        parcel.writeList(this.f5961m);
        parcel.writeList(this.f5962n);
        parcel.writeInt(this.f5963o);
        parcel.writeInt(this.f5964p);
        parcel.writeIntArray(this.f5953e);
    }
}
