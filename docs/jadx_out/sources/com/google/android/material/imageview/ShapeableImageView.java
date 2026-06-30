package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import s2.c;
import v2.h;
import v2.m;
import v2.n;
import v2.p;

/* JADX INFO: loaded from: classes.dex */
public class ShapeableImageView extends AppCompatImageView implements p {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f2131s = R$style.Widget_MaterialComponents_ShapeableImageView;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f2132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f2133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f2134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f2135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Paint f2136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f2137f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ColorStateList f2138g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h f2139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private m f2140i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f2141j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Path f2142k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2143l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2144m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2145n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2146o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2147p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f2148q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f2149r;

    class a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f2150a = new Rect();

        a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (ShapeableImageView.this.f2140i == null) {
                return;
            }
            if (ShapeableImageView.this.f2139h == null) {
                ShapeableImageView.this.f2139h = new h(ShapeableImageView.this.f2140i);
            }
            ShapeableImageView.this.f2133b.round(this.f2150a);
            ShapeableImageView.this.f2139h.setBounds(this.f2150a);
            ShapeableImageView.this.f2139h.getOutline(outline);
        }
    }

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    private void e(Canvas canvas) {
        if (this.f2138g == null) {
            return;
        }
        this.f2135d.setStrokeWidth(this.f2141j);
        int colorForState = this.f2138g.getColorForState(getDrawableState(), this.f2138g.getDefaultColor());
        if (this.f2141j <= 0.0f || colorForState == 0) {
            return;
        }
        this.f2135d.setColor(colorForState);
        canvas.drawPath(this.f2137f, this.f2135d);
    }

    private boolean f() {
        return (this.f2147p == Integer.MIN_VALUE && this.f2148q == Integer.MIN_VALUE) ? false : true;
    }

    private boolean g() {
        return getLayoutDirection() == 1;
    }

    private void h(int i7, int i8) {
        this.f2133b.set(getPaddingLeft(), getPaddingTop(), i7 - getPaddingRight(), i8 - getPaddingBottom());
        this.f2132a.d(this.f2140i, 1.0f, this.f2133b, this.f2137f);
        this.f2142k.rewind();
        this.f2142k.addPath(this.f2137f);
        this.f2134c.set(0.0f, 0.0f, i7, i8);
        this.f2142k.addRect(this.f2134c, Path.Direction.CCW);
    }

    @Dimension
    public int getContentPaddingBottom() {
        return this.f2146o;
    }

    @Dimension
    public final int getContentPaddingEnd() {
        int i7 = this.f2148q;
        return i7 != Integer.MIN_VALUE ? i7 : g() ? this.f2143l : this.f2145n;
    }

    @Dimension
    public int getContentPaddingLeft() {
        int i7;
        int i8;
        if (f()) {
            if (g() && (i8 = this.f2148q) != Integer.MIN_VALUE) {
                return i8;
            }
            if (!g() && (i7 = this.f2147p) != Integer.MIN_VALUE) {
                return i7;
            }
        }
        return this.f2143l;
    }

    @Dimension
    public int getContentPaddingRight() {
        int i7;
        int i8;
        if (f()) {
            if (g() && (i8 = this.f2147p) != Integer.MIN_VALUE) {
                return i8;
            }
            if (!g() && (i7 = this.f2148q) != Integer.MIN_VALUE) {
                return i7;
            }
        }
        return this.f2145n;
    }

    @Dimension
    public final int getContentPaddingStart() {
        int i7 = this.f2147p;
        return i7 != Integer.MIN_VALUE ? i7 : g() ? this.f2145n : this.f2143l;
    }

    @Dimension
    public int getContentPaddingTop() {
        return this.f2144m;
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    @Dimension
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @NonNull
    public m getShapeAppearanceModel() {
        return this.f2140i;
    }

    @Nullable
    public ColorStateList getStrokeColor() {
        return this.f2138g;
    }

    @Dimension
    public float getStrokeWidth() {
        return this.f2141j;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setLayerType(2, null);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        setLayerType(0, null);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f2142k, this.f2136e);
        e(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        if (!this.f2149r && isLayoutDirectionResolved()) {
            this.f2149r = true;
            if (isPaddingRelative() || f()) {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            } else {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        h(i7, i8);
    }

    @Override // android.view.View
    public void setPadding(int i7, int i8, int i9, int i10) {
        super.setPadding(i7 + getContentPaddingLeft(), i8 + getContentPaddingTop(), i9 + getContentPaddingRight(), i10 + getContentPaddingBottom());
    }

    @Override // android.view.View
    public void setPaddingRelative(int i7, int i8, int i9, int i10) {
        super.setPaddingRelative(i7 + getContentPaddingStart(), i8 + getContentPaddingTop(), i9 + getContentPaddingEnd(), i10 + getContentPaddingBottom());
    }

    @Override // v2.p
    public void setShapeAppearanceModel(@NonNull m mVar) {
        this.f2140i = mVar;
        h hVar = this.f2139h;
        if (hVar != null) {
            hVar.setShapeAppearanceModel(mVar);
        }
        h(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        this.f2138g = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(@ColorRes int i7) {
        setStrokeColor(AppCompatResources.getColorStateList(getContext(), i7));
    }

    public void setStrokeWidth(@Dimension float f7) {
        if (this.f2141j != f7) {
            this.f2141j = f7;
            invalidate();
        }
    }

    public void setStrokeWidthResource(@DimenRes int i7) {
        setStrokeWidth(getResources().getDimensionPixelSize(i7));
    }

    public ShapeableImageView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShapeableImageView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        int i8 = f2131s;
        super(w2.a.c(context, attributeSet, i7, i8), attributeSet, i7);
        this.f2132a = n.k();
        this.f2137f = new Path();
        this.f2149r = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f2136e = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f2133b = new RectF();
        this.f2134c = new RectF();
        this.f2142k = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R$styleable.ShapeableImageView, i7, i8);
        this.f2138g = c.a(context2, typedArrayObtainStyledAttributes, R$styleable.ShapeableImageView_strokeColor);
        this.f2141j = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_strokeWidth, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPadding, 0);
        this.f2143l = dimensionPixelSize;
        this.f2144m = dimensionPixelSize;
        this.f2145n = dimensionPixelSize;
        this.f2146o = dimensionPixelSize;
        this.f2143l = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingLeft, dimensionPixelSize);
        this.f2144m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingTop, dimensionPixelSize);
        this.f2145n = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingRight, dimensionPixelSize);
        this.f2146o = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingBottom, dimensionPixelSize);
        this.f2147p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingStart, Integer.MIN_VALUE);
        this.f2148q = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ShapeableImageView_contentPaddingEnd, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f2135d = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f2140i = m.e(context2, attributeSet, i7, i8).m();
        setOutlineProvider(new a());
    }
}
