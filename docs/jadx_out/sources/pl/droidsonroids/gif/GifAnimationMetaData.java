package pl.droidsonroids.gif;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class GifAnimationMetaData implements Serializable, Parcelable {
    public static final Parcelable.Creator<GifAnimationMetaData> CREATOR = new a();
    private static final long serialVersionUID = 5692363926580237325L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f10113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f10114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f10115g;

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GifAnimationMetaData createFromParcel(Parcel parcel) {
            return new GifAnimationMetaData(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GifAnimationMetaData[] newArray(int i7) {
            return new GifAnimationMetaData[i7];
        }
    }

    /* synthetic */ GifAnimationMetaData(Parcel parcel, a aVar) {
        this(parcel);
    }

    public boolean d() {
        return this.f10113e > 1 && this.f10110b > 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        int i7 = this.f10109a;
        String str = String.format(Locale.ENGLISH, "GIF: size: %dx%d, frames: %d, loops: %s, duration: %d", Integer.valueOf(this.f10112d), Integer.valueOf(this.f10111c), Integer.valueOf(this.f10113e), i7 == 0 ? "Infinity" : Integer.toString(i7), Integer.valueOf(this.f10110b));
        if (!d()) {
            return str;
        }
        return "Animated " + str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f10109a);
        parcel.writeInt(this.f10110b);
        parcel.writeInt(this.f10111c);
        parcel.writeInt(this.f10112d);
        parcel.writeInt(this.f10113e);
        parcel.writeLong(this.f10115g);
        parcel.writeLong(this.f10114f);
    }

    private GifAnimationMetaData(Parcel parcel) {
        this.f10109a = parcel.readInt();
        this.f10110b = parcel.readInt();
        this.f10111c = parcel.readInt();
        this.f10112d = parcel.readInt();
        this.f10113e = parcel.readInt();
        this.f10115g = parcel.readLong();
        this.f10114f = parcel.readLong();
    }
}
