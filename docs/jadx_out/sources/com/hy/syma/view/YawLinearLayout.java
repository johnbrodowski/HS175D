package com.hy.syma.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class YawLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f6637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f6642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f6644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6645i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f6646j;

    public YawLinearLayout(Context context) {
        super(context);
        this.f6637a = 0.0f;
        this.f6638b = 0.0f;
        this.f6639c = 0.0f;
        this.f6645i = false;
        this.f6646j = false;
        a(context);
    }

    private void a(Context context) {
    }

    private void b(int i7, float f7) {
    }

    private void c() {
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        float size = View.MeasureSpec.getSize(i7);
        this.f6637a = size;
        this.f6638b = (size * 30.0f) / 256.0f;
        this.f6639c = View.MeasureSpec.getSize(i8) / 3;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f6646j) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f6642f = motionEvent.getX();
            this.f6643g = motionEvent.getY();
        } else if (action == 1) {
            if (this.f6641e) {
                b(1, 0.0f);
                this.f6641e = false;
            }
            c();
        } else if (action == 2 && this.f6645i && motionEvent.getX() > 0.0f && motionEvent.getX() < getWidth() && motionEvent.getY() > 0.0f && motionEvent.getY() < getHeight()) {
            float x7 = motionEvent.getX() - this.f6642f;
            if (Math.abs(x7) >= this.f6638b) {
                if (!this.f6641e) {
                    this.f6641e = true;
                    this.f6644h = motionEvent.getX();
                    this.f6640d = x7 > 0.0f;
                }
                float x8 = motionEvent.getX();
                float f7 = this.f6644h;
                float f8 = x8 - f7;
                if (this.f6640d) {
                    if (f8 > 0.0f) {
                        this.f6644h = motionEvent.getX();
                        b(2, x7);
                    } else if (f8 < (-this.f6638b)) {
                        this.f6640d = false;
                        this.f6642f = f7;
                        this.f6644h = motionEvent.getX();
                        b(2, f8);
                    }
                } else if (f8 > this.f6638b) {
                    this.f6640d = true;
                    this.f6642f = f7;
                    this.f6644h = motionEvent.getX();
                    b(2, f8);
                } else if (f8 < 0.0f) {
                    this.f6644h = motionEvent.getX();
                    b(2, x7);
                }
            }
        }
        return true;
    }

    public void setTouchEnable(boolean z7) {
        this.f6646j = z7;
    }

    public void setYawEnable(boolean z7) {
        this.f6645i = z7;
    }

    public YawLinearLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6637a = 0.0f;
        this.f6638b = 0.0f;
        this.f6639c = 0.0f;
        this.f6645i = false;
        this.f6646j = false;
        a(context);
    }

    public YawLinearLayout(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6637a = 0.0f;
        this.f6638b = 0.0f;
        this.f6639c = 0.0f;
        this.f6645i = false;
        this.f6646j = false;
    }

    public void setOnClassicMoveListener(u3.b bVar) {
    }
}
