package com.hy.syma.view;

import android.content.Context;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.TextureView;
import e4.e;
import e4.f;
import e4.g;

/* JADX INFO: loaded from: classes.dex */
public class ScaleTextureView extends TextureView implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private e f6500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Matrix f6501i;

    public ScaleTextureView(Context context) {
        super(context);
        this.f6493a = "ScaleTextureView";
        this.f6494b = 1.0f;
        this.f6495c = 1.0f;
        this.f6496d = 0;
        this.f6497e = 0;
        this.f6498f = 0;
        this.f6499g = 0;
        d(context);
    }

    @Override // e4.f
    public void a(float f7, float f8, float f9) {
        this.f6494b *= f7;
        this.f6496d = (int) ((getWidth() / 2) * this.f6494b);
        float height = getHeight() / 2;
        float f10 = this.f6494b;
        this.f6497e = (int) (height * f10);
        if (f10 < 1.0f) {
            this.f6494b = 1.0f;
            this.f6501i.setScale(1.0f, 1.0f);
        } else if (f10 > 15.0f) {
            this.f6494b = 15.0f;
        } else {
            this.f6501i.postScale(f7, f7);
        }
        float f11 = this.f6498f;
        float f12 = this.f6495c;
        float f13 = this.f6494b;
        this.f6498f = (int) ((f11 / f12) * f13);
        this.f6499g = (int) ((this.f6499g / f12) * f13);
        setTransform(this.f6501i);
        Log.i("ScaleTextureView", "onScale: " + f7 + "----" + this.f6494b);
        this.f6495c = this.f6494b;
    }

    @Override // e4.f
    public void b(float f7, float f8) {
        Log.i("ScaleTextureView", "onDrag dx:" + f7 + " dy:" + f8);
        if (this.f6500h.a() || this.f6494b == 1.0f) {
            return;
        }
        if (f7 >= 1.0f || f7 <= -1.0f || f8 >= 1.0f || f8 <= -1.0f) {
            if (f7 >= 0.0f) {
                int i7 = this.f6496d;
                int width = getWidth() / 2;
                int i8 = this.f6498f;
                if (f7 > i7 - (width + i8)) {
                    this.f6498f = this.f6496d - (getWidth() / 2);
                } else {
                    this.f6498f = (int) (i8 + f7);
                }
            } else if (this.f6496d < Math.abs(this.f6498f + f7) + (getWidth() / 2)) {
                this.f6498f = (getWidth() / 2) - this.f6496d;
            } else {
                this.f6498f = (int) (this.f6498f + f7);
            }
            if (f8 >= 0.0f) {
                int i9 = this.f6497e;
                int height = getHeight() / 2;
                int i10 = this.f6499g;
                if (f8 > i9 - (height + i10)) {
                    this.f6499g = this.f6497e - (getHeight() / 2);
                } else {
                    this.f6499g = (int) (i10 + f8);
                }
            } else if (this.f6497e < Math.abs(this.f6499g + f8) + (getHeight() / 2)) {
                this.f6499g = (getHeight() / 2) - this.f6497e;
            } else {
                this.f6499g = (int) (this.f6499g + f8);
            }
            Log.i("ScaleTextureView", " translationX:" + this.f6496d + " x:" + f7 + " ||| centerX: " + this.f6498f + " scale:" + this.f6494b + " tmpX:" + (((this.f6498f / this.f6494b) / getWidth()) * 2.0f) + " tmpY:" + ((((-this.f6499g) / this.f6494b) / getHeight()) * 2.0f));
            this.f6501i.postTranslate(f7, f8);
            setTransform(this.f6501i);
        }
    }

    @Override // e4.f
    public void c(float f7, float f8, float f9, float f10) {
        Log.i("ScaleTextureView", "onFling startX:" + f7 + " startY:" + f8 + " velocityX:" + f9 + " velocityY:" + f10);
    }

    public void d(Context context) {
        this.f6500h = g.a(context, this);
        Matrix matrix = new Matrix();
        this.f6501i = matrix;
        matrix.setScale(1.0f, 1.0f);
        this.f6501i.setTranslate(1.0f, 1.0f);
        setTransform(this.f6501i);
    }

    @Override // android.view.TextureView, android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.f6496d = getWidth() / 2;
        this.f6497e = getHeight() / 2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Log.i("ScaleTextureView", "onTouchEvent event.getAction():" + motionEvent.getAction());
        return this.f6500h.onTouchEvent(motionEvent);
    }

    public ScaleTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6493a = "ScaleTextureView";
        this.f6494b = 1.0f;
        this.f6495c = 1.0f;
        this.f6496d = 0;
        this.f6497e = 0;
        this.f6498f = 0;
        this.f6499g = 0;
        d(context);
    }

    public ScaleTextureView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6493a = "ScaleTextureView";
        this.f6494b = 1.0f;
        this.f6495c = 1.0f;
        this.f6496d = 0;
        this.f6497e = 0;
        this.f6498f = 0;
        this.f6499g = 0;
        d(context);
    }
}
