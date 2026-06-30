package com.hy.syma.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes.dex */
public class ScaleImageView extends AppCompatImageView implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f6470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f6471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix f6472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6474e;

    public ScaleImageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6470a = new Matrix();
        this.f6471b = new Matrix();
        this.f6472c = new Matrix();
        this.f6473d = true;
        b(context);
    }

    private void b(Context context) {
        this.f6474e = ((Activity) context).getWindowManager().getDefaultDisplay().getWidth();
    }

    private void c() {
        Matrix matrix = this.f6472c;
        if (matrix == null) {
            return;
        }
        matrix.reset();
        setImageMatrix(getDisplayMatrix());
    }

    public void a() {
        Drawable drawable;
        this.f6473d = false;
        super.setScaleType(ImageView.ScaleType.MATRIX);
        int i7 = this.f6474e;
        if ((i7 == 480 || i7 == 320 || i7 == 240) && (drawable = getDrawable()) != null) {
            float width = getWidth();
            float height = getHeight();
            if (getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
                width = (int) (width * 0.8f);
                height = (int) (height * 0.8f);
                layoutParams.width = (int) width;
                layoutParams.height = (int) height;
                setLayoutParams(layoutParams);
            } else if (getLayoutParams() instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) getLayoutParams();
                width = (int) (width * 0.8f);
                height = (int) (height * 0.8f);
                layoutParams2.width = (int) width;
                layoutParams2.height = (int) height;
                setLayoutParams(layoutParams2);
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            this.f6470a.reset();
            this.f6470a.postScale(0.8f, 0.8f);
            this.f6470a.postTranslate((width - (intrinsicWidth * 0.8f)) / 2.0f, (height - (intrinsicHeight * 0.8f)) / 2.0f);
            c();
        }
    }

    protected Matrix getDisplayMatrix() {
        this.f6471b.set(this.f6470a);
        this.f6471b.postConcat(this.f6472c);
        return this.f6471b;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeGlobalOnLayoutListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (this.f6473d) {
            a();
        }
    }

    public ScaleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6470a = new Matrix();
        this.f6471b = new Matrix();
        this.f6472c = new Matrix();
        this.f6473d = true;
        b(context);
    }

    public ScaleImageView(Context context) {
        super(context);
        this.f6470a = new Matrix();
        this.f6471b = new Matrix();
        this.f6472c = new Matrix();
        this.f6473d = true;
        b(context);
    }
}
