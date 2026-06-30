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
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;

/* JADX INFO: loaded from: classes.dex */
public class SensoryLeftView extends View {
    private float A;
    private float B;
    private float C;
    private float D;
    private u3.c E;
    private float F;
    private float G;
    private Context H;
    private ValueAnimator I;
    private ValueAnimator J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f6502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f6504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f6505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f6506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f6507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f6509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f6510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Paint f6511j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f6512k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6513l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6514m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Bitmap f6515n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Bitmap f6516o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Rect f6517p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Rect f6518q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Rect f6519r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private RectF f6520s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6521t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f6522u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6523v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f6524w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private DisplayMetrics f6525x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6526y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6527z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float f7 = SensoryLeftView.this.f6512k;
            float f8 = SensoryLeftView.this.f6513l;
            SensoryLeftView.this.k(r2.getWidth() / 2, 0.0f);
            SensoryLeftView sensoryLeftView = SensoryLeftView.this;
            sensoryLeftView.F = sensoryLeftView.f6513l;
            SensoryLeftView.this.k(r2.getWidth() / 2, SensoryLeftView.this.getHeight());
            SensoryLeftView sensoryLeftView2 = SensoryLeftView.this;
            sensoryLeftView2.G = sensoryLeftView2.f6513l;
            SensoryLeftView.this.k(f7, f8);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SensoryLeftView.this.f6512k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            SensoryLeftView.this.invalidate();
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SensoryLeftView.this.f6513l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            SensoryLeftView.this.invalidate();
        }
    }

    public SensoryLeftView(Context context) {
        super(context);
        this.f6522u = true;
        this.f6523v = 0.0f;
        this.f6524w = true;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f6525x = displayMetrics;
        float f7 = displayMetrics.density;
        this.f6526y = (int) (f7 * 8.0f);
        this.f6527z = (int) (8.0f * f7);
        float f8 = f7 * 2.0f;
        this.A = f8;
        float f9 = f7 * 4.0f;
        this.B = f9;
        float f10 = f8 / 2.0f;
        this.C = f10;
        this.D = f10 + (f9 / 2.0f);
        this.H = context;
    }

    private void i() {
        Paint paint = new Paint(1);
        this.f6511j = paint;
        paint.setColor(getResources().getColor(R.color.bg_hold_layout));
        this.f6511j.setAlpha(125);
        Paint paint2 = this.f6511j;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.f6511j.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f6506e = paint3;
        paint3.setColor(-1);
        this.f6506e.setAntiAlias(true);
        this.f6506e.setStrokeWidth(this.B);
        this.f6506e.setStyle(style);
        Paint paint4 = new Paint();
        this.f6510i = paint4;
        paint4.setColor(-1);
        this.f6510i.setAntiAlias(true);
        this.f6510i.setStrokeWidth(this.B);
        this.f6510i.setStyle(style);
        this.f6510i.setAlpha(192);
        this.f6516o = BitmapFactory.decodeResource(getResources(), R$drawable.f7mini_caokong_bianjiao2);
        this.f6517p = new Rect(0, 0, this.f6516o.getWidth(), this.f6516o.getHeight());
        this.f6515n = BitmapFactory.decodeResource(getResources(), R$drawable.f7mini_caokong_bianjiao1);
        this.f6519r = new Rect(0, 0, this.f6515n.getWidth(), this.f6515n.getHeight());
        this.f6520s = new RectF();
    }

    private int j(int i7) {
        return View.MeasureSpec.getMode(i7) == 0 ? ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION : View.MeasureSpec.getSize(i7);
    }

    private void m() {
        ValueAnimator valueAnimator = new ValueAnimator();
        this.I = valueAnimator;
        valueAnimator.setFloatValues(this.f6512k, this.f6507f);
        this.I.setDuration(200L);
        this.I.start();
        this.I.addUpdateListener(new b());
    }

    private void n() {
        ValueAnimator valueAnimator = new ValueAnimator();
        this.J = valueAnimator;
        valueAnimator.setFloatValues(this.f6513l, this.f6508g);
        this.J.setDuration(200L);
        this.J.start();
        this.J.addUpdateListener(new c());
    }

    public int g(int i7, int i8) {
        float f7 = this.f6512k;
        float f8 = this.F;
        return Math.round((((f7 - f8) * (i8 - i7)) / (this.G - f8)) + i7);
    }

    public float getButtonRadius() {
        return this.f6514m;
    }

    public float getMax() {
        return this.G;
    }

    public float getMin() {
        return this.F;
    }

    public int h(int i7, int i8) {
        float f7 = i8 - i7;
        float f8 = this.f6513l;
        float f9 = this.F;
        return Math.round((f7 - (((f8 - f9) * f7) / (this.G - f9))) + i7);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
    }

    public void k(float f7, float f8) {
        this.f6513l = f8;
        float f9 = this.f6512k;
        float f10 = this.f6507f;
        float f11 = (f9 - f10) * (f9 - f10);
        float f12 = this.f6508g;
        double dSqrt = Math.sqrt(f11 + ((f8 - f12) * (f8 - f12)));
        float f13 = this.f6509h;
        if (dSqrt > f13) {
            float f14 = this.f6513l;
            float f15 = this.f6508g;
            this.f6513l = (float) ((((double) ((f14 - f15) * f13)) / dSqrt) + ((double) f15));
        }
        invalidate();
    }

    public void l() {
        n();
    }

    public void o(int i7, int i8) {
        this.f6504c = i7;
        this.f6505d = i8;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.f6515n;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f6515n.recycle();
            this.f6515n = null;
        }
        Bitmap bitmap2 = this.f6516o;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        this.f6516o.recycle();
        this.f6516o = null;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f6518q == null) {
            this.f6518q = new Rect((int) (((double) getWidth()) * 0.2d), 0, (int) (((double) getWidth()) * 0.8d), getHeight());
        }
        RectF rectF = this.f6520s;
        float f7 = this.f6512k;
        float f8 = this.f6521t;
        rectF.left = f7 - f8;
        float f9 = this.f6513l;
        rectF.top = f9 - f8;
        rectF.right = f7 + f8;
        rectF.bottom = f9 + f8;
        canvas.drawBitmap(this.f6516o, this.f6517p, this.f6518q, this.f6506e);
        canvas.drawBitmap(this.f6515n, this.f6519r, this.f6520s, this.f6510i);
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        Math.min(j(i7), j(i8));
        setMeasuredDimension(j(i7), j(i8));
        post(new a());
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        int iMin = Math.min(i7, i8);
        int width = getWidth();
        int height = getHeight();
        float f7 = iMin / 3.0f;
        this.f6521t = f7;
        this.f6514m = (int) (((double) (iMin / 2)) * 0.25d);
        float f8 = width / 2.0f;
        this.f6507f = f8;
        float f9 = height / 2.0f;
        this.f6508g = f9;
        this.f6512k = f8;
        this.f6513l = f9;
        this.f6509h = f9 - f7;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f6522u) {
            return false;
        }
        if (motionEvent.getAction() != 1) {
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator2 = this.J;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllUpdateListeners();
            }
            k(motionEvent.getX(), motionEvent.getY());
        } else if (this.f6524w) {
            l();
        } else {
            m();
        }
        u3.c cVar = this.E;
        if (cVar != null) {
            cVar.a(motionEvent.getAction(), g(this.f6502a, this.f6503b), h(this.f6504c, this.f6505d));
        }
        return true;
    }

    public void setCanReset(boolean z7) {
        this.f6524w = z7;
    }

    public void setCanTouch(boolean z7) {
        this.f6522u = z7;
    }

    public void setOnMoveChangeListener(u3.c cVar) {
        this.E = cVar;
    }

    public SensoryLeftView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6522u = true;
        this.f6523v = 0.0f;
        this.f6524w = true;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f6525x = displayMetrics;
        float f7 = displayMetrics.density;
        this.f6526y = (int) (f7 * 8.0f);
        this.f6527z = (int) (8.0f * f7);
        float f8 = f7 * 2.0f;
        this.A = f8;
        float f9 = f7 * 4.0f;
        this.B = f9;
        float f10 = f8 / 2.0f;
        this.C = f10;
        this.D = f10 + (f9 / 2.0f);
        this.H = context;
        i();
    }

    public SensoryLeftView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6522u = true;
        this.f6523v = 0.0f;
        this.f6524w = true;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.f6525x = displayMetrics;
        float f7 = displayMetrics.density;
        this.f6526y = (int) (f7 * 8.0f);
        this.f6527z = (int) (8.0f * f7);
        float f8 = f7 * 2.0f;
        this.A = f8;
        float f9 = f7 * 4.0f;
        this.B = f9;
        float f10 = f8 / 2.0f;
        this.C = f10;
        this.D = f10 + (f9 / 2.0f);
        this.H = context;
        i();
    }
}
