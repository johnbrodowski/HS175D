package com.hy.syma.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.appcompat.widget.AppCompatSeekBar;

/* JADX INFO: loaded from: classes.dex */
public class VerticalSeek extends AppCompatSeekBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f6629f;

    public VerticalSeek(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6627d = false;
        this.f6628e = true;
        this.f6626c = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    private void a() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    private void e(MotionEvent motionEvent) {
        float f7;
        int height = getHeight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i7 = (height - paddingTop) - paddingBottom;
        int y7 = (int) motionEvent.getY();
        int i8 = height - paddingBottom;
        float f8 = 0.0f;
        if (y7 > i8) {
            f7 = 0.0f;
        } else if (y7 < paddingTop) {
            f7 = 1.0f;
        } else {
            f8 = this.f6629f;
            f7 = ((i7 - y7) + paddingTop) / i7;
        }
        setProgress((int) (f8 + (f7 * getMax())));
    }

    public boolean b() {
        return this.f6627d;
    }

    void c() {
        this.f6624a = true;
    }

    void d() {
        this.f6624a = false;
        if (this.f6628e) {
            return;
        }
        setProgress(getMax() / 2);
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        canvas.rotate(-90.0f);
        canvas.translate(-getHeight(), 0.0f);
        super.onDraw(canvas);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i7, int i8) {
        super.onMeasure(i8, i7);
        setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i8, i7, i10, i9);
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                if (this.f6624a) {
                    e(motionEvent);
                    d();
                    setPressed(false);
                } else {
                    c();
                    e(motionEvent);
                    d();
                }
                onSizeChanged(getWidth(), getHeight(), 0, 0);
                invalidate();
            } else if (action == 2) {
                if (this.f6624a) {
                    e(motionEvent);
                } else if (Math.abs(motionEvent.getY() - this.f6625b) > this.f6626c) {
                    setPressed(true);
                    invalidate();
                    c();
                    e(motionEvent);
                    a();
                }
                onSizeChanged(getWidth(), getHeight(), 0, 0);
            }
        } else if (b()) {
            this.f6625b = motionEvent.getY();
        } else {
            setPressed(true);
            invalidate();
            c();
            e(motionEvent);
            a();
            onSizeChanged(getWidth(), getHeight(), 0, 0);
        }
        return true;
    }

    public void setInScrollingContainer(boolean z7) {
        this.f6627d = z7;
    }

    public void setNotReset(boolean z7) {
        this.f6628e = z7;
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i7) {
        super.setProgress(i7);
        onSizeChanged(getWidth(), getHeight(), 0, 0);
    }

    public VerticalSeek(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6627d = false;
        this.f6628e = true;
    }

    public VerticalSeek(Context context) {
        super(context);
        this.f6627d = false;
        this.f6628e = true;
    }
}
