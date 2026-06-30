package zendesk.belvedere;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MediaIntent implements Parcelable {
    public static final Parcelable.Creator<MediaIntent> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f13375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Intent f13377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f13378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f13379e;

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public MediaIntent createFromParcel(Parcel parcel) {
            return new MediaIntent(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public MediaIntent[] newArray(int i7) {
            return new MediaIntent[i7];
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f13380a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final o f13381b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f13382c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f13383d = false;

        b(int i7, q qVar, o oVar) {
            this.f13382c = i7;
            this.f13380a = qVar;
            this.f13381b = oVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public MediaIntent a() {
            Pair pairC = this.f13380a.c(this.f13382c);
            MediaIntent mediaIntent = (MediaIntent) pairC.first;
            MediaResult mediaResult = (MediaResult) pairC.second;
            if (mediaIntent.C()) {
                this.f13381b.e(this.f13382c, mediaResult);
            }
            return mediaIntent;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q f13384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f13385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f13386c = "*/*";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        List f13387d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f13388e = false;

        c(int i7, q qVar) {
            this.f13384a = qVar;
            this.f13385b = i7;
        }

        public c a(boolean z7) {
            this.f13388e = z7;
            return this;
        }

        public MediaIntent b() {
            return this.f13384a.f(this.f13385b, this.f13386c, this.f13388e, this.f13387d);
        }

        public c c(String str) {
            this.f13386c = str;
            this.f13387d = new ArrayList();
            return this;
        }
    }

    MediaIntent(int i7, Intent intent, String str, boolean z7, int i8) {
        this.f13376b = i7;
        this.f13377c = intent;
        this.f13378d = str;
        this.f13375a = z7;
        this.f13379e = i8;
    }

    static MediaIntent D() {
        return new MediaIntent(-1, null, null, false, -1);
    }

    public String A() {
        return this.f13378d;
    }

    public int B() {
        return this.f13379e;
    }

    public boolean C() {
        return this.f13375a;
    }

    public void E(Fragment fragment) {
        fragment.startActivityForResult(this.f13377c, this.f13376b);
    }

    public Intent d() {
        return this.f13377c;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f13376b);
        parcel.writeParcelable(this.f13377c, i7);
        parcel.writeString(this.f13378d);
        parcel.writeBooleanArray(new boolean[]{this.f13375a});
        parcel.writeInt(this.f13379e);
    }

    MediaIntent(Parcel parcel) {
        this.f13376b = parcel.readInt();
        this.f13377c = (Intent) parcel.readParcelable(MediaIntent.class.getClassLoader());
        this.f13378d = parcel.readString();
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.f13375a = zArr[0];
        this.f13379e = parcel.readInt();
    }
}
