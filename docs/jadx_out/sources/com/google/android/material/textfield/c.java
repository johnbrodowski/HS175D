package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class c extends v2.h {
    private int A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Paint f2770y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final RectF f2771z;

    c(v2.m mVar) {
        super(mVar == null ? new v2.m() : mVar);
        this.f2770y = new Paint(1);
        w0();
        this.f2771z = new RectF();
    }

    private void q0(Canvas canvas) {
        if (x0(getCallback())) {
            return;
        }
        canvas.restoreToCount(this.A);
    }

    private void r0(Canvas canvas) {
        Drawable.Callback callback = getCallback();
        if (!x0(callback)) {
            t0(canvas);
            return;
        }
        View view = (View) callback;
        if (view.getLayerType() != 2) {
            view.setLayerType(2, null);
        }
    }

    private void t0(Canvas canvas) {
        this.A = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), null);
    }

    private void w0() {
        this.f2770y.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f2770y.setColor(-1);
        this.f2770y.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    private boolean x0(Drawable.Callback callback) {
        return callback instanceof View;
    }

    @Override // v2.h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        r0(canvas);
        super.draw(canvas);
        canvas.drawRect(this.f2771z, this.f2770y);
        q0(canvas);
    }

    boolean p0() {
        return !this.f2771z.isEmpty();
    }

    void s0() {
        u0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void u0(float f7, float f8, float f9, float f10) {
        RectF rectF = this.f2771z;
        if (f7 == rectF.left && f8 == rectF.top && f9 == rectF.right && f10 == rectF.bottom) {
            return;
        }
        rectF.set(f7, f8, f9, f10);
        invalidateSelf();
    }

    void v0(RectF rectF) {
        u0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
