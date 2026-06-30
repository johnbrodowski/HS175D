package pl.droidsonroids.gif;

import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class GifViewSavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<GifViewSavedState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final long[][] f10137a;

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GifViewSavedState createFromParcel(Parcel parcel) {
            return new GifViewSavedState(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public GifViewSavedState[] newArray(int i7) {
            return new GifViewSavedState[i7];
        }
    }

    /* synthetic */ GifViewSavedState(Parcel parcel, a aVar) {
        this(parcel);
    }

    void d(Drawable drawable, int i7) {
        if (this.f10137a[i7] == null || !(drawable instanceof b)) {
            return;
        }
        ((b) drawable).j(r3.f10145g.v(r4, r3.f10144f));
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f10137a.length);
        for (long[] jArr : this.f10137a) {
            parcel.writeLongArray(jArr);
        }
    }

    GifViewSavedState(Parcelable parcelable, Drawable... drawableArr) {
        super(parcelable);
        this.f10137a = new long[drawableArr.length][];
        for (int i7 = 0; i7 < drawableArr.length; i7++) {
            Drawable drawable = drawableArr[i7];
            if (drawable instanceof b) {
                this.f10137a[i7] = ((b) drawable).f10145g.k();
            } else {
                this.f10137a[i7] = null;
            }
        }
    }

    private GifViewSavedState(Parcel parcel) {
        super(parcel);
        this.f10137a = new long[parcel.readInt()][];
        int i7 = 0;
        while (true) {
            long[][] jArr = this.f10137a;
            if (i7 >= jArr.length) {
                return;
            }
            jArr[i7] = parcel.createLongArray();
            i7++;
        }
    }

    GifViewSavedState(Parcelable parcelable, long[] jArr) {
        super(parcelable);
        this.f10137a = new long[][]{jArr};
    }
}
