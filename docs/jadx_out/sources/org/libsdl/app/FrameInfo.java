package org.libsdl.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class FrameInfo implements Parcelable, Cloneable {
    public static final Parcelable.Creator<FrameInfo> CREATOR = new Parcelable.Creator<FrameInfo>() { // from class: org.libsdl.app.FrameInfo.1
        @Override // android.os.Parcelable.Creator
        public FrameInfo createFromParcel(Parcel parcel) {
            return new FrameInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public FrameInfo[] newArray(int i7) {
            return new FrameInfo[i7];
        }
    };
    private boolean isIFrame;
    private int size;
    private int start;
    private int time;

    public FrameInfo() {
    }

    public Object clone() {
        try {
            return (FrameInfo) super.clone();
        } catch (CloneNotSupportedException e8) {
            e8.printStackTrace();
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getSize() {
        return this.size;
    }

    public int getStart() {
        return this.start;
    }

    public int getTime() {
        return this.time;
    }

    public boolean isIFrame() {
        return this.isIFrame;
    }

    public void setIFrame(boolean z7) {
        this.isIFrame = z7;
    }

    public void setSize(int i7) {
        this.size = i7;
    }

    public void setStart(int i7) {
        this.start = i7;
    }

    public void setTime(int i7) {
        this.time = i7;
    }

    public String toString() {
        return "FrameInfo{size=" + this.size + ", time=" + this.time + ", isIFrame=" + this.isIFrame + ", start=" + this.start + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.size);
        parcel.writeInt(this.time);
        parcel.writeByte(this.isIFrame ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.start);
    }

    public FrameInfo(int i7, int i8) {
        this.size = i7;
        this.start = i8;
    }

    public FrameInfo(int i7, int i8, boolean z7, int i9) {
        this.size = i7;
        this.time = i8;
        this.isIFrame = z7;
        this.start = i9;
    }

    public FrameInfo(int i7, boolean z7) {
        this.size = i7;
        this.isIFrame = z7;
    }

    protected FrameInfo(Parcel parcel) {
        this.size = parcel.readInt();
        this.time = parcel.readInt();
        this.isIFrame = parcel.readByte() != 0;
        this.start = parcel.readInt();
    }
}
