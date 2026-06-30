package pl.droidsonroids.gif;

import android.content.Context;
import android.net.Uri;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.ImageView;
import pl.droidsonroids.gif.e;

/* JADX INFO: loaded from: classes.dex */
public class GifImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f10119a;

    public GifImageView(Context context) {
        super(context);
    }

    private void a(e.a aVar) {
        this.f10119a = aVar.f10188a;
        int i7 = aVar.f10186c;
        if (i7 > 0) {
            super.setImageResource(i7);
        }
        int i8 = aVar.f10187d;
        if (i8 > 0) {
            super.setBackgroundResource(i8);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof GifViewSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        GifViewSavedState gifViewSavedState = (GifViewSavedState) parcelable;
        super.onRestoreInstanceState(gifViewSavedState.getSuperState());
        gifViewSavedState.d(getDrawable(), 0);
        gifViewSavedState.d(getBackground(), 1);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new GifViewSavedState(super.onSaveInstanceState(), this.f10119a ? getDrawable() : null, this.f10119a ? getBackground() : null);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        if (e.e(this, false, i7)) {
            return;
        }
        super.setBackgroundResource(i7);
    }

    public void setFreezesAnimation(boolean z7) {
        this.f10119a = z7;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i7) {
        if (e.e(this, true, i7)) {
            return;
        }
        super.setImageResource(i7);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        if (e.d(this, uri)) {
            return;
        }
        super.setImageURI(uri);
    }

    public GifImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(e.c(this, attributeSet, 0, 0));
    }

    public GifImageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        a(e.c(this, attributeSet, i7, 0));
    }
}
