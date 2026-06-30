package zendesk.belvedere;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class MediaResult implements Parcelable, Comparable<MediaResult> {
    public static final Parcelable.Creator<MediaResult> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f13389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f13390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Uri f13391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f13392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f13393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f13394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f13395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f13396h;

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaResult createFromParcel(Parcel parcel) {
            return new MediaResult(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaResult[] newArray(int i7) {
            return new MediaResult[i7];
        }
    }

    /* synthetic */ MediaResult(Parcel parcel, a aVar) {
        this(parcel);
    }

    static MediaResult A() {
        return new MediaResult(null, null, null, null, null, -1L, -1L, -1L);
    }

    public File B() {
        return this.f13389a;
    }

    public long C() {
        return this.f13396h;
    }

    public String D() {
        return this.f13393e;
    }

    public String E() {
        return this.f13392d;
    }

    public Uri F() {
        return this.f13391c;
    }

    public long G() {
        return this.f13394f;
    }

    public Uri H() {
        return this.f13390b;
    }

    public long I() {
        return this.f13395g;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(MediaResult mediaResult) {
        return this.f13391c.compareTo(mediaResult.F());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            MediaResult mediaResult = (MediaResult) obj;
            if (this.f13394f == mediaResult.f13394f && this.f13395g == mediaResult.f13395g && this.f13396h == mediaResult.f13396h) {
                File file = this.f13389a;
                if (file == null ? mediaResult.f13389a != null : !file.equals(mediaResult.f13389a)) {
                    return false;
                }
                Uri uri = this.f13390b;
                if (uri == null ? mediaResult.f13390b != null : !uri.equals(mediaResult.f13390b)) {
                    return false;
                }
                Uri uri2 = this.f13391c;
                if (uri2 == null ? mediaResult.f13391c != null : !uri2.equals(mediaResult.f13391c)) {
                    return false;
                }
                String str = this.f13392d;
                if (str == null ? mediaResult.f13392d != null : !str.equals(mediaResult.f13392d)) {
                    return false;
                }
                String str2 = this.f13393e;
                String str3 = mediaResult.f13393e;
                return str2 != null ? str2.equals(str3) : str3 == null;
            }
        }
        return false;
    }

    public int hashCode() {
        File file = this.f13389a;
        int iHashCode = (file != null ? file.hashCode() : 0) * 31;
        Uri uri = this.f13390b;
        int iHashCode2 = (iHashCode + (uri != null ? uri.hashCode() : 0)) * 31;
        Uri uri2 = this.f13391c;
        int iHashCode3 = (iHashCode2 + (uri2 != null ? uri2.hashCode() : 0)) * 31;
        String str = this.f13392d;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f13393e;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j7 = this.f13394f;
        int i7 = (iHashCode5 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.f13395g;
        int i8 = (i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.f13396h;
        return i8 + ((int) (j9 ^ (j9 >>> 32)));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeSerializable(this.f13389a);
        parcel.writeParcelable(this.f13390b, i7);
        parcel.writeString(this.f13392d);
        parcel.writeString(this.f13393e);
        parcel.writeParcelable(this.f13391c, i7);
        parcel.writeLong(this.f13394f);
        parcel.writeLong(this.f13395g);
        parcel.writeLong(this.f13396h);
    }

    public MediaResult(File file, Uri uri, Uri uri2, String str, String str2, long j7, long j8, long j9) {
        this.f13389a = file;
        this.f13390b = uri;
        this.f13391c = uri2;
        this.f13393e = str2;
        this.f13392d = str;
        this.f13394f = j7;
        this.f13395g = j8;
        this.f13396h = j9;
    }

    private MediaResult(Parcel parcel) {
        this.f13389a = (File) parcel.readSerializable();
        this.f13390b = (Uri) parcel.readParcelable(MediaResult.class.getClassLoader());
        this.f13392d = parcel.readString();
        this.f13393e = parcel.readString();
        this.f13391c = (Uri) parcel.readParcelable(MediaResult.class.getClassLoader());
        this.f13394f = parcel.readLong();
        this.f13395g = parcel.readLong();
        this.f13396h = parcel.readLong();
    }
}
