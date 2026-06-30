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
import com.hy.syma.model.n;

/* JADX INFO: loaded from: classes.dex */
public class RockerControlView extends View {
    private static boolean N = false;
    private boolean A;
    private DisplayMetrics B;
    private float C;
    private float D;
    private float E;
    private float F;
    private u3.c G;
    private float H;
    private float I;
    private Context J;
    private ValueAnimator K;
    private ValueAnimator L;
    private boolean M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f6437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f6438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f6439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f6440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Paint f6441e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f6442f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6443g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f6444h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Paint f6445i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Paint f6446j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Paint f6447k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6448l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6449m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6450n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Bitmap f6451o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Bitmap f6452p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Bitmap f6453q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Rect f6454r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Rect f6455s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Rect f6456t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Rect f6457u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private RectF f6458v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private RectF f6459w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6460x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f6461y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f6462z;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float f7 = RockerControlView.this.f6448l;
            float f8 = RockerControlView.this.f6449m;
            RockerControlView.this.p(r2.getWidth() / 2, 0.0f);
            RockerControlView rockerControlView = RockerControlView.this;
            rockerControlView.H = rockerControlView.f6449m;
            RockerControlView.this.p(r2.getWidth() / 2, RockerControlView.this.getHeight());
            RockerControlView rockerControlView2 = RockerControlView.this;
            rockerControlView2.I = rockerControlView2.f6449m;
            if (RockerControlView.N) {
                Log.i("onMeasure", "maxY=" + RockerControlView.this.I + ",minY=" + RockerControlView.this.H);
            }
            RockerControlView.this.p(f7, f8);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            RockerControlView.this.f6448l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (RockerControlView.N) {
                Log.w("RockerControlView", "resetLR " + RockerControlView.this.f6448l + " centerX " + RockerControlView.this.f6442f);
            }
            RockerControlView.this.invalidate();
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            RockerControlView.this.f6449m = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (RockerControlView.N) {
                Log.w("RockerControlView", "resetTB " + RockerControlView.this.f6449m + " centerX " + RockerControlView.this.f6443g);
            }
            RockerControlView.this.invalidate();
        }
    }

    public RockerControlView(Context context) {
        super(context);
        this.f6462z = true;
        this.A = true;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.B = displayMetrics;
        float f7 = displayMetrics.density;
        float f8 = f7 * 2.0f;
        this.C = f8;
        float f9 = f7 * 4.0f;
        this.D = f9;
        float f10 = f8 / 2.0f;
        this.E = f10;
        this.F = f10 + (f9 / 2.0f);
        this.M = false;
        this.J = context;
    }

    private void n() {
        Paint paint = new Paint(1);
        this.f6447k = paint;
        paint.setColor(getResources().getColor(R.color.bg_hold_layout));
        this.f6447k.setAlpha(125);
        Paint paint2 = this.f6447k;
        Paint.Style style = Paint.Style.FILL;
        paint2.setStyle(style);
        this.f6447k.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f6441e = paint3;
        paint3.setColor(-1);
        this.f6441e.setAntiAlias(true);
        this.f6441e.setStrokeWidth(this.D);
        Paint paint4 = this.f6441e;
        Paint.Style style2 = Paint.Style.STROKE;
        paint4.setStyle(style2);
        Paint paint5 = new Paint();
        this.f6445i = paint5;
        paint5.setColor(-1);
        this.f6445i.setAntiAlias(true);
        this.f6445i.setStrokeWidth(this.D);
        this.f6445i.setStyle(style2);
        this.f6445i.setAlpha(192);
        Paint paint6 = new Paint();
        this.f6446j = paint6;
        paint6.setColor(-1);
        this.f6446j.setAntiAlias(true);
        this.f6446j.setStrokeWidth(this.D);
        this.f6446j.setStyle(style);
        this.f6446j.setAlpha(192);
        this.f6453q = BitmapFactory.decodeResource(getResources(), R$drawable.bg_rocker);
        this.f6454r = new Rect(0, 0, this.f6453q.getWidth(), this.f6453q.getHeight());
        this.f6451o = BitmapFactory.decodeResource(getResources(), R$drawable.btn_rocker);
        this.f6456t = new Rect(0, 0, this.f6451o.getWidth(), this.f6451o.getHeight());
        this.f6458v = new RectF();
        this.f6452p = BitmapFactory.decodeResource(getResources(), R$drawable.btn_rocker);
        this.f6457u = new Rect(0, 0, this.f6452p.getWidth(), this.f6451o.getHeight());
        this.f6459w = new RectF();
    }

    private int o(int i7) {
        return View.MeasureSpec.getMode(i7) == 0 ? ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION : View.MeasureSpec.getSize(i7);
    }

    private void s() {
        if (N) {
            Log.w("RockerControlView", "resetLR ");
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.K = valueAnimator;
        valueAnimator.setFloatValues(this.f6448l, this.f6442f);
        this.K.setDuration(200L);
        this.K.start();
        this.K.addUpdateListener(new b());
    }

    private void t() {
        if (N) {
            Log.w("RockerControlView", "resetTB ");
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.L = valueAnimator;
        valueAnimator.setFloatValues(this.f6449m, this.f6443g);
        this.L.setDuration(200L);
        this.L.start();
        this.L.addUpdateListener(new c());
    }

    public float getButtonRadius() {
        return this.f6450n;
    }

    public float getCenterX() {
        return this.f6442f;
    }

    public float getCenterY() {
        return this.f6443g;
    }

    public float getMax() {
        return this.I;
    }

    public float getMin() {
        return this.H;
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
    }

    public int l(int i7, int i8) {
        if (N) {
            Log.i("RockerControlView", "rangPoxXXX:" + i7 + "  " + i8 + "  " + this.f6448l + "  " + this.H + "  " + this.I);
        }
        float f7 = this.f6448l;
        float f8 = this.H;
        int iRound = Math.round((((f7 - f8) * (i8 - i7)) / (this.I - f8)) + i7);
        if (Math.abs(iRound - 128) < this.f6461y / 2.0f) {
            return 128;
        }
        return iRound;
    }

    public int m(int i7, int i8) {
        float f7 = i8 - i7;
        float f8 = this.f6449m;
        float f9 = this.H;
        int iRound = Math.round((f7 - (((f8 - f9) * f7) / (this.I - f9))) + i7);
        if (N) {
            Log.i("RockerControlView", "rangeY:" + iRound);
        }
        if (Math.abs(iRound - 128) < this.f6461y / 2.0f) {
            return 128;
        }
        return iRound;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.f6451o;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f6451o.recycle();
            this.f6451o = null;
        }
        Bitmap bitmap2 = this.f6453q;
        if (bitmap2 == null || bitmap2.isRecycled()) {
            return;
        }
        this.f6453q.recycle();
        this.f6453q = null;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f6455s == null) {
            this.f6455s = new Rect(0, 0, getWidth(), getHeight());
        }
        RectF rectF = this.f6458v;
        float f7 = this.f6448l;
        float f8 = this.f6460x;
        rectF.left = f7 - f8;
        float f9 = this.f6449m;
        rectF.top = f9 - f8;
        rectF.right = f7 + f8;
        rectF.bottom = f9 + f8;
        canvas.drawBitmap(this.f6453q, this.f6454r, this.f6455s, this.f6441e);
        canvas.drawCircle(this.f6448l, this.f6449m, this.f6460x * 0.7f, this.f6446j);
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        if (N) {
            Log.d("onMeasure", "onMeasure");
        }
        int iMin = Math.min(o(i7), o(i8));
        setMeasuredDimension(iMin, iMin);
        post(new a());
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        int iMin = Math.min(i7, i8);
        int width = getWidth();
        int height = getHeight();
        float f7 = iMin;
        float f8 = f7 / 5.0f;
        this.f6460x = f8;
        this.f6461y = f7 / 3.5f;
        this.f6450n = (int) (((double) (iMin / 2)) * 0.25d);
        float f9 = width / 2.0f;
        this.f6442f = f9;
        this.f6443g = height / 2.0f;
        this.f6448l = f9;
        this.f6449m = f9;
        this.f6444h = f9 - f8;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f6462z) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            this.M = true;
        }
        if (N) {
            Log.d("RockerControlView", "onTouchEvent " + motionEvent.getAction());
        }
        if (motionEvent.getAction() == 1) {
            if (this.A) {
                if (N) {
                    Log.d("RockerControlView", "onTouchEvent ACTION_UP reset");
                }
                r();
            } else {
                if (N) {
                    Log.d("RockerControlView", "onTouchEvent ACTION_UP resetLR");
                }
                s();
            }
        } else if (this.M) {
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator2 = this.L;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllUpdateListeners();
            }
            if (N) {
                Log.i("RockerControlView", "onTouchEvent move");
            }
            p(motionEvent.getX(), motionEvent.getY());
            if (N) {
                Log.i("RockerControlView", "onTouchEvent move end");
            }
        }
        u3.c cVar = this.G;
        if (cVar != null) {
            cVar.a(motionEvent.getAction(), l(this.f6437a, this.f6438b), m(this.f6439c, this.f6440d));
        }
        if (N) {
            Log.e("RockerControlView", "onTouchEvent_end " + motionEvent.getAction() + " " + l(this.f6437a, this.f6438b) + " " + m(this.f6439c, this.f6440d));
        }
        return true;
    }

    public void p(float f7, float f8) {
        this.f6448l = f7;
        this.f6449m = f8;
        float f9 = this.f6442f;
        float f10 = (f7 - f9) * (f7 - f9);
        float f11 = this.f6443g;
        double dSqrt = Math.sqrt(f10 + ((f8 - f11) * (f8 - f11)));
        float f12 = this.f6444h;
        if (dSqrt > f12) {
            float f13 = this.f6448l;
            float f14 = this.f6442f;
            this.f6448l = (float) ((((double) ((f13 - f14) * f12)) / dSqrt) + ((double) f14));
            float f15 = this.f6449m;
            float f16 = this.f6443g;
            this.f6449m = (float) ((((double) ((f15 - f16) * f12)) / dSqrt) + ((double) f16));
        }
        invalidate();
    }

    public boolean q(n nVar) {
        if (nVar.a() == 0) {
            this.M = true;
        }
        if (N) {
            Log.d("RockerControlView", "onTouchEvent " + nVar.a());
        }
        if (nVar.a() == 1) {
            if (this.A) {
                if (N) {
                    Log.d("RockerControlView", "onTouchEvent ACTION_UP reset");
                }
                r();
            } else {
                if (N) {
                    Log.d("RockerControlView", "onTouchEvent ACTION_UP resetLR");
                }
                s();
            }
        } else if (this.M) {
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator2 = this.L;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllUpdateListeners();
            }
            if (N) {
                Log.i("RockerControlView", "onTouchEvent move");
            }
            p(nVar.b(), nVar.c());
            if (N) {
                Log.i("RockerControlView", "onTouchEvent move end");
            }
        }
        u3.c cVar = this.G;
        if (cVar != null) {
            cVar.a(nVar.a(), l(this.f6437a, this.f6438b), m(this.f6439c, this.f6440d));
        }
        if (N) {
            Log.e("RockerControlView", "onTouchEvent_end " + nVar.a() + " " + l(this.f6437a, this.f6438b) + " " + m(this.f6439c, this.f6440d));
        }
        return true;
    }

    public void r() {
        s();
        t();
    }

    public void setCanReset(boolean z7) {
        this.A = z7;
    }

    public void setCanTouch(boolean z7) {
        this.f6462z = z7;
    }

    public void setOnMoveChangeListener(u3.c cVar) {
        this.G = cVar;
    }

    public void u(int i7, int i8) {
        this.f6437a = i7;
        this.f6438b = i8;
    }

    public void v(int i7, int i8) {
        this.f6439c = i7;
        this.f6440d = i8;
    }

    public RockerControlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6462z = true;
        this.A = true;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.B = displayMetrics;
        float f7 = displayMetrics.density;
        float f8 = f7 * 2.0f;
        this.C = f8;
        float f9 = f7 * 4.0f;
        this.D = f9;
        float f10 = f8 / 2.0f;
        this.E = f10;
        this.F = f10 + (f9 / 2.0f);
        this.M = false;
        this.J = context;
        n();
    }

    public RockerControlView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6462z = true;
        this.A = true;
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.B = displayMetrics;
        float f7 = displayMetrics.density;
        float f8 = f7 * 2.0f;
        this.C = f8;
        float f9 = f7 * 4.0f;
        this.D = f9;
        float f10 = f8 / 2.0f;
        this.E = f10;
        this.F = f10 + (f9 / 2.0f);
        this.M = false;
        this.J = context;
        n();
    }
}
