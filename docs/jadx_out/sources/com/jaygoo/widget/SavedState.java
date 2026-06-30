package com.jaygoo.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class SavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<SavedState> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f6680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f6681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f6682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6684e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f6685f;

    static class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SavedState createFromParcel(Parcel parcel) {
            return new SavedState(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SavedState[] newArray(int i7) {
            return new SavedState[i7];
        }
    }

    /* synthetic */ SavedState(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeFloat(this.f6680a);
        parcel.writeFloat(this.f6681b);
        parcel.writeFloat(this.f6682c);
        parcel.writeInt(this.f6683d);
        parcel.writeFloat(this.f6684e);
        parcel.writeFloat(this.f6685f);
    }

    SavedState(Parcelable parcelable) {
        super(parcelable);
    }

    private SavedState(Parcel parcel) {
        super(parcel);
        this.f6680a = parcel.readFloat();
        this.f6681b = parcel.readFloat();
        this.f6682c = parcel.readFloat();
        this.f6683d = parcel.readInt();
        this.f6684e = parcel.readFloat();
        this.f6685f = parcel.readFloat();
    }
}
