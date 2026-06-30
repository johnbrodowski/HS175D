package com.google.android.material.floatingactionbutton;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.ColorUtils;
import v2.m;
import v2.n;

/* JADX INFO: loaded from: classes.dex */
class c extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f2070b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    float f2076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2077i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2078j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2079k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2080l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2081m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private m f2083o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f2084p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f2069a = n.k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f2071c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f2072d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RectF f2073e = new RectF();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final RectF f2074f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f2075g = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2082n = true;

    private class b extends Drawable.ConstantState {
        private b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return c.this;
        }
    }

    c(m mVar) {
        this.f2083o = mVar;
        Paint paint = new Paint(1);
        this.f2070b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    private Shader a() {
        copyBounds(this.f2072d);
        float fHeight = this.f2076h / r1.height();
        return new LinearGradient(0.0f, r1.top, 0.0f, r1.bottom, new int[]{ColorUtils.compositeColors(this.f2077i, this.f2081m), ColorUtils.compositeColors(this.f2078j, this.f2081m), ColorUtils.compositeColors(ColorUtils.setAlphaComponent(this.f2078j, 0), this.f2081m), ColorUtils.compositeColors(ColorUtils.setAlphaComponent(this.f2080l, 0), this.f2081m), ColorUtils.compositeColors(this.f2080l, this.f2081m), ColorUtils.compositeColors(this.f2079k, this.f2081m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    protected RectF b() {
        this.f2074f.set(getBounds());
        return this.f2074f;
    }

    void c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f2081m = colorStateList.getColorForState(getState(), this.f2081m);
        }
        this.f2084p = colorStateList;
        this.f2082n = true;
        invalidateSelf();
    }

    public void d(float f7) {
        if (this.f2076h != f7) {
            this.f2076h = f7;
            this.f2070b.setStrokeWidth(f7 * 1.3333f);
            this.f2082n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f2082n) {
            this.f2070b.setShader(a());
            this.f2082n = false;
        }
        float strokeWidth = this.f2070b.getStrokeWidth() / 2.0f;
        copyBounds(this.f2072d);
        this.f2073e.set(this.f2072d);
        float fMin = Math.min(this.f2083o.r().a(b()), this.f2073e.width() / 2.0f);
        if (this.f2083o.u(b())) {
            this.f2073e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f2073e, fMin, fMin, this.f2070b);
        }
    }

    void e(int i7, int i8, int i9, int i10) {
        this.f2077i = i7;
        this.f2078j = i8;
        this.f2079k = i9;
        this.f2080l = i10;
    }

    public void f(m mVar) {
        this.f2083o = mVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f2075g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f2076h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f2083o.u(b())) {
            outline.setRoundRect(getBounds(), this.f2083o.r().a(b()));
            return;
        }
        copyBounds(this.f2072d);
        this.f2073e.set(this.f2072d);
        this.f2069a.d(this.f2083o, 1.0f, this.f2073e, this.f2071c);
        if (this.f2071c.isConvex()) {
            outline.setConvexPath(this.f2071c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (!this.f2083o.u(b())) {
            return true;
        }
        int iRound = Math.round(this.f2076h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f2084p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f2082n = true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f2084p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f2081m)) != this.f2081m) {
            this.f2082n = true;
            this.f2081m = colorForState;
        }
        if (this.f2082n) {
            invalidateSelf();
        }
        return this.f2082n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        this.f2070b.setAlpha(i7);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2070b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
