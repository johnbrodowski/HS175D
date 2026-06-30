package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f2412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f2413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f2414f;

    public b(CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(circularProgressIndicatorSpec);
        this.f2411c = 1;
    }

    private void h(Canvas canvas, Paint paint, float f7, float f8, float f9, boolean z7, RectF rectF) {
        float f10 = z7 ? -1.0f : 1.0f;
        canvas.save();
        canvas.rotate(f9);
        float f11 = f7 / 2.0f;
        float f12 = f10 * f8;
        canvas.drawRect((this.f2414f - f11) + f8, Math.min(0.0f, this.f2411c * f12), (this.f2414f + f11) - f8, Math.max(0.0f, f12 * this.f2411c), paint);
        canvas.translate((this.f2414f - f11) + f8, 0.0f);
        canvas.drawArc(rectF, 180.0f, (-f10) * 90.0f * this.f2411c, true, paint);
        canvas.translate(f7 - (f8 * 2.0f), 0.0f);
        canvas.drawArc(rectF, 0.0f, f10 * 90.0f * this.f2411c, true, paint);
        canvas.restore();
    }

    private int i() {
        a aVar = this.f2453a;
        return ((CircularProgressIndicatorSpec) aVar).f2398g + (((CircularProgressIndicatorSpec) aVar).f2399h * 2);
    }

    @Override // com.google.android.material.progressindicator.f
    public void a(Canvas canvas, float f7) {
        a aVar = this.f2453a;
        float f8 = (((CircularProgressIndicatorSpec) aVar).f2398g / 2.0f) + ((CircularProgressIndicatorSpec) aVar).f2399h;
        canvas.translate(f8, f8);
        canvas.rotate(-90.0f);
        float f9 = -f8;
        canvas.clipRect(f9, f9, f8, f8);
        this.f2411c = ((CircularProgressIndicatorSpec) this.f2453a).f2400i == 0 ? 1 : -1;
        this.f2412d = ((CircularProgressIndicatorSpec) r5).f2405a * f7;
        this.f2413e = ((CircularProgressIndicatorSpec) r5).f2406b * f7;
        this.f2414f = (((CircularProgressIndicatorSpec) r5).f2398g - ((CircularProgressIndicatorSpec) r5).f2405a) / 2.0f;
        if ((this.f2454b.j() && ((CircularProgressIndicatorSpec) this.f2453a).f2409e == 2) || (this.f2454b.i() && ((CircularProgressIndicatorSpec) this.f2453a).f2410f == 1)) {
            this.f2414f += ((1.0f - f7) * ((CircularProgressIndicatorSpec) this.f2453a).f2405a) / 2.0f;
        } else if ((this.f2454b.j() && ((CircularProgressIndicatorSpec) this.f2453a).f2409e == 1) || (this.f2454b.i() && ((CircularProgressIndicatorSpec) this.f2453a).f2410f == 2)) {
            this.f2414f -= ((1.0f - f7) * ((CircularProgressIndicatorSpec) this.f2453a).f2405a) / 2.0f;
        }
    }

    @Override // com.google.android.material.progressindicator.f
    void b(Canvas canvas, Paint paint, float f7, float f8, int i7) {
        if (f7 == f8) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i7);
        paint.setStrokeWidth(this.f2412d);
        int i8 = this.f2411c;
        float f9 = f7 * 360.0f * i8;
        float f10 = (f8 >= f7 ? f8 - f7 : (f8 + 1.0f) - f7) * 360.0f * i8;
        float f11 = this.f2414f;
        canvas.drawArc(new RectF(-f11, -f11, f11, f11), f9, f10, false, paint);
        if (this.f2413e <= 0.0f || Math.abs(f10) >= 360.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        float f12 = this.f2413e;
        RectF rectF = new RectF(-f12, -f12, f12, f12);
        h(canvas, paint, this.f2412d, this.f2413e, f9, true, rectF);
        h(canvas, paint, this.f2412d, this.f2413e, f9 + f10, false, rectF);
    }

    @Override // com.google.android.material.progressindicator.f
    void c(Canvas canvas, Paint paint) {
        int iA = l2.a.a(((CircularProgressIndicatorSpec) this.f2453a).f2408d, this.f2454b.getAlpha());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(iA);
        paint.setStrokeWidth(this.f2412d);
        float f7 = this.f2414f;
        canvas.drawArc(new RectF(-f7, -f7, f7, f7), 0.0f, 360.0f, false, paint);
    }

    @Override // com.google.android.material.progressindicator.f
    public int d() {
        return i();
    }

    @Override // com.google.android.material.progressindicator.f
    public int e() {
        return i();
    }
}
