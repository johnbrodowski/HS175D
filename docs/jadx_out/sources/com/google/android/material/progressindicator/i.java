package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
final class i extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f2460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f2461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f2462e;

    public i(LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(linearProgressIndicatorSpec);
        this.f2460c = 300.0f;
    }

    private static void h(Canvas canvas, Paint paint, float f7, float f8, float f9, boolean z7, RectF rectF) {
        canvas.save();
        canvas.translate(f9, 0.0f);
        if (!z7) {
            canvas.rotate(180.0f);
        }
        float f10 = ((-f7) / 2.0f) + f8;
        float f11 = (f7 / 2.0f) - f8;
        canvas.drawRect(-f8, f10, 0.0f, f11, paint);
        canvas.save();
        canvas.translate(0.0f, f10);
        canvas.drawArc(rectF, 180.0f, 90.0f, true, paint);
        canvas.restore();
        canvas.translate(0.0f, f11);
        canvas.drawArc(rectF, 180.0f, -90.0f, true, paint);
        canvas.restore();
    }

    @Override // com.google.android.material.progressindicator.f
    public void a(Canvas canvas, float f7) {
        Rect clipBounds = canvas.getClipBounds();
        this.f2460c = clipBounds.width();
        float f8 = ((LinearProgressIndicatorSpec) this.f2453a).f2405a;
        canvas.translate(clipBounds.left + (clipBounds.width() / 2.0f), clipBounds.top + (clipBounds.height() / 2.0f) + Math.max(0.0f, (clipBounds.height() - ((LinearProgressIndicatorSpec) this.f2453a).f2405a) / 2.0f));
        if (((LinearProgressIndicatorSpec) this.f2453a).f2404i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f2454b.j() && ((LinearProgressIndicatorSpec) this.f2453a).f2409e == 1) || (this.f2454b.i() && ((LinearProgressIndicatorSpec) this.f2453a).f2410f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f2454b.j() || this.f2454b.i()) {
            canvas.translate(0.0f, (((LinearProgressIndicatorSpec) this.f2453a).f2405a * (f7 - 1.0f)) / 2.0f);
        }
        float f9 = this.f2460c;
        canvas.clipRect((-f9) / 2.0f, (-f8) / 2.0f, f9 / 2.0f, f8 / 2.0f);
        a aVar = this.f2453a;
        this.f2461d = ((LinearProgressIndicatorSpec) aVar).f2405a * f7;
        this.f2462e = ((LinearProgressIndicatorSpec) aVar).f2406b * f7;
    }

    @Override // com.google.android.material.progressindicator.f
    public void b(Canvas canvas, Paint paint, float f7, float f8, int i7) {
        if (f7 == f8) {
            return;
        }
        float f9 = this.f2460c;
        float f10 = this.f2462e;
        float f11 = ((-f9) / 2.0f) + f10 + ((f9 - (f10 * 2.0f)) * f7);
        float f12 = ((-f9) / 2.0f) + f10 + ((f9 - (f10 * 2.0f)) * f8);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i7);
        float f13 = this.f2461d;
        canvas.drawRect(f11, (-f13) / 2.0f, f12, f13 / 2.0f, paint);
        float f14 = this.f2462e;
        RectF rectF = new RectF(-f14, -f14, f14, f14);
        h(canvas, paint, this.f2461d, this.f2462e, f11, true, rectF);
        h(canvas, paint, this.f2461d, this.f2462e, f12, false, rectF);
    }

    @Override // com.google.android.material.progressindicator.f
    void c(Canvas canvas, Paint paint) {
        int iA = l2.a.a(((LinearProgressIndicatorSpec) this.f2453a).f2408d, this.f2454b.getAlpha());
        float f7 = ((-this.f2460c) / 2.0f) + this.f2462e;
        float f8 = -f7;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(iA);
        float f9 = this.f2461d;
        canvas.drawRect(f7, (-f9) / 2.0f, f8, f9 / 2.0f, paint);
        float f10 = this.f2462e;
        RectF rectF = new RectF(-f10, -f10, f10, f10);
        h(canvas, paint, this.f2461d, this.f2462e, f7, true, rectF);
        h(canvas, paint, this.f2461d, this.f2462e, f8, false, rectF);
    }

    @Override // com.google.android.material.progressindicator.f
    public int d() {
        return ((LinearProgressIndicatorSpec) this.f2453a).f2405a;
    }

    @Override // com.google.android.material.progressindicator.f
    public int e() {
        return -1;
    }
}
