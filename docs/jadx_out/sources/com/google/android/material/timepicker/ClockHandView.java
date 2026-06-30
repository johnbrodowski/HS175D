package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ValueAnimator f2861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f2863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f2864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f2866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f2867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f2868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f2869i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Paint f2870j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final RectF f2871k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f2872l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f2873m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2874n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private double f2875o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2876p;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ClockHandView.this.m(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public interface c {
        void a(float f7, boolean z7);
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialClockStyle);
    }

    private void c(Canvas canvas) {
        int height = getHeight() / 2;
        float width = getWidth() / 2;
        float fCos = (this.f2876p * ((float) Math.cos(this.f2875o))) + width;
        float f7 = height;
        float fSin = (this.f2876p * ((float) Math.sin(this.f2875o))) + f7;
        this.f2870j.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f2868h, this.f2870j);
        double dSin = Math.sin(this.f2875o);
        double dCos = Math.cos(this.f2875o);
        this.f2870j.setStrokeWidth(this.f2872l);
        canvas.drawLine(width, f7, r1 + ((int) (dCos * d)), height + ((int) (d * dSin)), this.f2870j);
        canvas.drawCircle(width, f7, this.f2869i, this.f2870j);
    }

    private int e(float f7, float f8) {
        int degrees = (int) Math.toDegrees(Math.atan2(f8 - (getHeight() / 2), f7 - (getWidth() / 2)));
        int i7 = degrees + 90;
        return i7 < 0 ? degrees + 450 : i7;
    }

    private Pair h(float f7) {
        float f8 = f();
        if (Math.abs(f8 - f7) > 180.0f) {
            if (f8 > 180.0f && f7 < 180.0f) {
                f7 += 360.0f;
            }
            if (f8 < 180.0f && f7 > 180.0f) {
                f8 += 360.0f;
            }
        }
        return new Pair(Float.valueOf(f8), Float.valueOf(f7));
    }

    private boolean i(float f7, float f8, boolean z7, boolean z8, boolean z9) {
        float fE = e(f7, f8);
        boolean z10 = false;
        boolean z11 = f() != fE;
        if (z8 && z11) {
            return true;
        }
        if (!z11 && !z7) {
            return false;
        }
        if (z9 && this.f2862b) {
            z10 = true;
        }
        l(fE, z10);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(float f7, boolean z7) {
        float f8 = f7 % 360.0f;
        this.f2873m = f8;
        this.f2875o = Math.toRadians(f8 - 90.0f);
        int height = getHeight() / 2;
        float width = (getWidth() / 2) + (this.f2876p * ((float) Math.cos(this.f2875o)));
        float fSin = height + (this.f2876p * ((float) Math.sin(this.f2875o)));
        RectF rectF = this.f2871k;
        int i7 = this.f2868h;
        rectF.set(width - i7, fSin - i7, width + i7, fSin + i7);
        Iterator it = this.f2867g.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(f8, z7);
        }
        invalidate();
    }

    public void b(c cVar) {
        this.f2867g.add(cVar);
    }

    public RectF d() {
        return this.f2871k;
    }

    public float f() {
        return this.f2873m;
    }

    public int g() {
        return this.f2868h;
    }

    public void j(int i7) {
        this.f2876p = i7;
        invalidate();
    }

    public void k(float f7) {
        l(f7, false);
    }

    public void l(float f7, boolean z7) {
        ValueAnimator valueAnimator = this.f2861a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z7) {
            m(f7, false);
            return;
        }
        Pair pairH = h(f7);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Float) pairH.first).floatValue(), ((Float) pairH.second).floatValue());
        this.f2861a = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(200L);
        this.f2861a.addUpdateListener(new a());
        this.f2861a.addListener(new b());
        this.f2861a.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        c(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        super.onLayout(z7, i7, i8, i9, i10);
        k(f());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z7;
        boolean z8;
        boolean z9;
        int actionMasked = motionEvent.getActionMasked();
        float x7 = motionEvent.getX();
        float y7 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f2863c = x7;
            this.f2864d = y7;
            this.f2865e = true;
            this.f2874n = false;
            z7 = true;
            z8 = false;
            z9 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i7 = (int) (x7 - this.f2863c);
            int i8 = (int) (y7 - this.f2864d);
            this.f2865e = (i7 * i7) + (i8 * i8) > this.f2866f;
            z8 = this.f2874n;
            z9 = actionMasked == 1;
            z7 = false;
        } else {
            z8 = false;
            z7 = false;
            z9 = false;
        }
        this.f2874n |= i(x7, y7, z8, z7, z9);
        return true;
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f2867g = new ArrayList();
        Paint paint = new Paint();
        this.f2870j = paint;
        this.f2871k = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClockHandView, i7, R$style.Widget_MaterialComponents_TimePicker_Clock);
        this.f2876p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClockHandView_materialCircleRadius, 0);
        this.f2868h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClockHandView_selectorSize, 0);
        this.f2872l = getResources().getDimensionPixelSize(R$dimen.material_clock_hand_stroke_width);
        this.f2869i = r6.getDimensionPixelSize(R$dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.ClockHandView_clockHandColor, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        k(0.0f);
        this.f2866f = ViewConfiguration.get(context).getScaledTouchSlop();
        ViewCompat.setImportantForAccessibility(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
