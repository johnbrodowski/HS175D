package com.hy.syma.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;

/* JADX INFO: loaded from: classes.dex */
public class SensoryRightView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f6531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f6534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f6535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Paint f6536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6537g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f6538h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Bitmap f6539i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Bitmap f6540j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Rect f6541k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Rect f6542l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private RectF f6543m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6544n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6545o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f6546p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6547q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DisplayMetrics f6548r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6549s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6550t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6551u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6552v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6553w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Context f6554x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ValueAnimator f6555y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ValueAnimator f6556z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float f7 = SensoryRightView.this.f6537g;
            float f8 = SensoryRightView.this.f6538h;
            SensoryRightView.this.n(r2.getWidth() / 2, 0.0f);
            SensoryRightView sensoryRightView = SensoryRightView.this;
            sensoryRightView.f6552v = sensoryRightView.f6538h;
            SensoryRightView.this.n(r2.getWidth() / 2, SensoryRightView.this.getHeight());
            SensoryRightView sensoryRightView2 = SensoryRightView.this;
            sensoryRightView2.f6553w = sensoryRightView2.f6538h;
            Log.i("onMeasure0", "maxY=" + SensoryRightView.this.f6553w + ",minY=" + SensoryRightView.this.f6552v);
            SensoryRightView.this.n(f7, f8);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SensoryRightView.this.f6537g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            Log.w("SensoryRightView", "resetLR " + SensoryRightView.this.f6537g + " centerX " + SensoryRightView.this.f6532b);
            SensoryRightView.this.invalidate();
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SensoryRightView.this.f6538h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            Log.w("SensoryRightView", "resetTB " + SensoryRightView.this.f6538h + " centerX " + SensoryRightView.this.f6533c);
            SensoryRightView.this.invalidate();
        }
    }

    public SensoryRightView(Context context) {
        super(context);
        this.f6545o = true;
        this.f6546p = true;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f6548r = displayMetrics;
        float f7 = displayMetrics.density;
        float f8 = f7 * 2.0f;
        this.f6549s = f8;
        this.f6550t = f7 * 4.0f;
        this.f6551u = f8 / 2.0f;
        this.f6554x = context;
    }

    private void k() {
        Paint paint = new Paint(1);
        this.f6536f = paint;
        paint.setColor(getResources().getColor(R.color.bg_hold_layout));
        this.f6536f.setAlpha(125);
        Paint paint2 = this.f6536f;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.f6536f.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f6531a = paint3;
        paint3.setColor(-1);
        this.f6531a.setAntiAlias(true);
        this.f6531a.setStrokeWidth(this.f6550t);
        this.f6531a.setStyle(style);
        Paint paint4 = new Paint();
        this.f6535e = paint4;
        paint4.setColor(-1);
        this.f6535e.setAntiAlias(true);
        this.f6535e.setStrokeWidth(this.f6550t);
        this.f6535e.setStyle(style);
        this.f6535e.setAlpha(192);
        this.f6540j = BitmapFactory.decodeResource(getResources(), R$drawable.bg_rocker);
        this.f6541k = new Rect(0, 0, this.f6540j.getWidth(), this.f6540j.getHeight());
        this.f6543m = new RectF();
    }

    private boolean l(float f7, float f8) {
        float f9 = this.f6532b;
        float f10 = (f7 - f9) * (f7 - f9);
        float f11 = this.f6533c;
        double dSqrt = Math.sqrt(f10 + ((f8 - f11) * (f8 - f11)));
        Log.w("SensoryRightView", "isCanDownMove: " + dSqrt + " /" + this.f6532b);
        return dSqrt > ((double) (this.f6532b / 2.0f));
    }

    private int m(int i7) {
        return View.MeasureSpec.getMode(i7) == 0 ? ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION : View.MeasureSpec.getSize(i7);
    }

    private void p() {
        Log.w("SensoryRightView", "resetLR ");
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f6555y = valueAnimator;
        valueAnimator.setFloatValues(this.f6537g, this.f6532b);
        this.f6555y.setDuration(200L);
        this.f6555y.start();
        this.f6555y.addUpdateListener(new b());
    }

    private void q() {
        Log.w("SensoryRightView", "resetTB ");
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f6556z = valueAnimator;
        valueAnimator.setFloatValues(this.f6538h, this.f6533c);
        this.f6556z.setDuration(200L);
        this.f6556z.start();
        this.f6556z.addUpdateListener(new c());
    }

    public float getMax() {
        return this.f6553w;
    }

    public float getMin() {
        return this.f6552v;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
    }

    public void n(float f7, float f8) {
        this.f6537g = f7;
        this.f6538h = f8;
        float f9 = this.f6532b;
        float f10 = (f7 - f9) * (f7 - f9);
        float f11 = this.f6533c;
        double dSqrt = Math.sqrt(f10 + ((f8 - f11) * (f8 - f11)));
        float f12 = this.f6534d;
        if (dSqrt > f12) {
            float f13 = this.f6537g;
            float f14 = this.f6532b;
            this.f6537g = (float) ((((double) ((f13 - f14) * f12)) / dSqrt) + ((double) f14));
            float f15 = this.f6538h;
            float f16 = this.f6533c;
            this.f6538h = (float) ((((double) ((f15 - f16) * f12)) / dSqrt) + ((double) f16));
        }
        invalidate();
    }

    public void o() {
        p();
        q();
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Log.d("onMeasure0", "onMeasure onAttachedToWindow:");
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Log.d("onMeasure0", "onMeasure onDetachedFromWindow");
        Bitmap bitmap = this.f6539i;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f6539i.recycle();
            this.f6539i = null;
        }
        Bitmap bitmap2 = this.f6540j;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        this.f6540j.recycle();
        this.f6540j = null;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f6542l == null) {
            this.f6542l = new Rect(0, 0, getWidth(), getHeight());
        }
        RectF rectF = this.f6543m;
        float f7 = this.f6537g;
        float f8 = this.f6544n;
        rectF.left = f7 - f8;
        float f9 = this.f6538h;
        rectF.top = f9 - f8;
        rectF.right = f7 + f8;
        rectF.bottom = f9 + f8;
        canvas.drawBitmap(this.f6540j, this.f6541k, this.f6542l, this.f6536f);
        if (this.f6547q) {
            this.f6535e.setColor(getResources().getColor(R.color.yellow));
        } else {
            this.f6535e.setColor(-1);
        }
        canvas.drawCircle(this.f6537g, this.f6538h, this.f6544n, this.f6535e);
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        Log.d("onMeasure0", "onMeasure");
        int iMin = Math.min(m(i7), m(i8));
        setMeasuredDimension(iMin, iMin);
        post(new a());
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        int iMin = Math.min(i7, i8);
        int width = getWidth();
        int height = getHeight();
        float f7 = iMin / 4.0f;
        this.f6544n = f7;
        float f8 = width / 2.0f;
        this.f6532b = f8;
        this.f6533c = height / 2.0f;
        this.f6537g = f8;
        this.f6538h = f8;
        this.f6534d = f8 - f7;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f6545o) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            if (l(motionEvent.getX(), motionEvent.getY())) {
                return false;
            }
            this.f6547q = true;
        } else if (motionEvent.getAction() == 1) {
            this.f6547q = false;
            o();
        }
        return true;
    }

    public void setCanReset(boolean z7) {
        this.f6546p = z7;
    }

    public void setCanTouch(boolean z7) {
        this.f6545o = z7;
    }

    public SensoryRightView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6545o = true;
        this.f6546p = true;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f6548r = displayMetrics;
        float f7 = displayMetrics.density;
        float f8 = f7 * 2.0f;
        this.f6549s = f8;
        this.f6550t = f7 * 4.0f;
        this.f6551u = f8 / 2.0f;
        this.f6554x = context;
        k();
    }

    public SensoryRightView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6545o = true;
        this.f6546p = true;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f6548r = displayMetrics;
        float f7 = displayMetrics.density;
        float f8 = f7 * 2.0f;
        this.f6549s = f8;
        this.f6550t = f7 * 4.0f;
        this.f6551u = f8 / 2.0f;
        this.f6554x = context;
        k();
    }

    public void setOnMoveChangeListener(u3.d dVar) {
    }
}
