package com.hy.syma.circularProgressView;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.hy.hs_fly2.R;
import com.hy.syma.R$styleable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CircularProgressView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f5717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f5719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f5722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f5723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f5724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f5725i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5726j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5727k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5728l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f5729m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f5730n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f5731o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f5732p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f5733q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f5734r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ValueAnimator f5735s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ValueAnimator f5736t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private AnimatorSet f5737u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f5738v;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircularProgressView.this.f5733q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CircularProgressView.this.invalidate();
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircularProgressView.this.f5734r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CircularProgressView.this.invalidate();
        }
    }

    class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f5741a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5741a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f5741a) {
                return;
            }
            CircularProgressView.this.j();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircularProgressView.this.f5724h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CircularProgressView.this.invalidate();
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {
        e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircularProgressView.this.f5725i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
    }

    class f implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f5745a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f5746b;

        f(float f7, float f8) {
            this.f5745a = f7;
            this.f5746b = f8;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircularProgressView.this.f5733q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CircularProgressView circularProgressView = CircularProgressView.this;
            circularProgressView.f5724h = (this.f5745a - circularProgressView.f5733q) + this.f5746b;
            CircularProgressView.this.invalidate();
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {
        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircularProgressView.this.f5725i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
    }

    public CircularProgressView(Context context) {
        super(context);
        this.f5718b = 0;
        g(null, 0);
    }

    private AnimatorSet f(float f7) {
        float f8 = (((r0 - 1) * 360.0f) / this.f5731o) + 15.0f;
        float f9 = ((f8 - 15.0f) * f7) - 90.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(15.0f, f8);
        valueAnimatorOfFloat.setDuration((this.f5728l / this.f5731o) / 2);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.0f));
        valueAnimatorOfFloat.addUpdateListener(new d());
        int i7 = this.f5731o;
        float f10 = (0.5f + f7) * 720.0f;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat((f7 * 720.0f) / i7, f10 / i7);
        valueAnimatorOfFloat2.setDuration((this.f5728l / this.f5731o) / 2);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new e());
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f9, (f9 + f8) - 15.0f);
        valueAnimatorOfFloat3.setDuration((this.f5728l / this.f5731o) / 2);
        valueAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator(1.0f));
        valueAnimatorOfFloat3.addUpdateListener(new f(f8, f9));
        int i8 = this.f5731o;
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f10 / i8, ((f7 + 1.0f) * 720.0f) / i8);
        valueAnimatorOfFloat4.setDuration((this.f5728l / this.f5731o) / 2);
        valueAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat4.addUpdateListener(new g());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfFloat).with(valueAnimatorOfFloat2);
        animatorSet.play(valueAnimatorOfFloat3).with(valueAnimatorOfFloat4).after(valueAnimatorOfFloat2);
        return animatorSet;
    }

    private void h(AttributeSet attributeSet, int i7) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.CircularProgressView, i7, 0);
        Resources resources = getResources();
        this.f5722f = typedArrayObtainStyledAttributes.getFloat(8, resources.getInteger(R.integer.cpv_default_progress));
        this.f5723g = typedArrayObtainStyledAttributes.getFloat(7, resources.getInteger(R.integer.cpv_default_max_progress));
        this.f5726j = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.cpv_default_thickness));
        this.f5720d = typedArrayObtainStyledAttributes.getBoolean(6, resources.getBoolean(R.bool.cpv_default_is_indeterminate));
        this.f5721e = typedArrayObtainStyledAttributes.getBoolean(0, resources.getBoolean(R.bool.cpv_default_anim_autostart));
        float f7 = typedArrayObtainStyledAttributes.getFloat(9, resources.getInteger(R.integer.cpv_default_start_angle));
        this.f5738v = f7;
        this.f5733q = f7;
        this.f5727k = resources.getColor(R.color.yellow);
        this.f5728l = typedArrayObtainStyledAttributes.getInteger(1, resources.getInteger(R.integer.cpv_default_anim_duration));
        this.f5729m = typedArrayObtainStyledAttributes.getInteger(3, resources.getInteger(R.integer.cpv_default_anim_swoop_duration));
        this.f5730n = typedArrayObtainStyledAttributes.getInteger(4, resources.getInteger(R.integer.cpv_default_anim_sync_duration));
        this.f5731o = typedArrayObtainStyledAttributes.getInteger(2, resources.getInteger(R.integer.cpv_default_anim_steps));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void m() {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        RectF rectF = this.f5719c;
        int i7 = this.f5726j;
        int i8 = this.f5718b;
        rectF.set(paddingLeft + i7, paddingTop + i7, (i8 - paddingLeft) - i7, (i8 - paddingTop) - i7);
    }

    private void n() {
        this.f5717a.setColor(this.f5727k);
        this.f5717a.setStyle(Paint.Style.STROKE);
        this.f5717a.setStrokeWidth(this.f5726j);
        this.f5717a.setStrokeCap(Paint.Cap.BUTT);
    }

    protected void g(AttributeSet attributeSet, int i7) {
        this.f5732p = new ArrayList();
        h(attributeSet, i7);
        this.f5717a = new Paint(1);
        n();
        this.f5719c = new RectF();
    }

    public int getColor() {
        return this.f5727k;
    }

    public float getMaxProgress() {
        return this.f5723g;
    }

    public float getProgress() {
        return this.f5722f;
    }

    public int getThickness() {
        return this.f5726j;
    }

    public boolean i() {
        return this.f5720d;
    }

    public void j() {
        int i7 = 0;
        ValueAnimator valueAnimator = this.f5735s;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f5735s.cancel();
        }
        ValueAnimator valueAnimator2 = this.f5736t;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.f5736t.cancel();
        }
        AnimatorSet animatorSet = this.f5737u;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f5737u.cancel();
        }
        if (!this.f5720d) {
            float f7 = this.f5738v;
            this.f5733q = f7;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f7, 360.0f + f7);
            this.f5735s = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(this.f5729m);
            this.f5735s.setInterpolator(new DecelerateInterpolator(2.0f));
            this.f5735s.addUpdateListener(new a());
            this.f5735s.start();
            this.f5734r = 0.0f;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, this.f5722f);
            this.f5736t = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.setDuration(this.f5730n);
            this.f5736t.setInterpolator(new LinearInterpolator());
            this.f5736t.addUpdateListener(new b());
            this.f5736t.start();
            return;
        }
        this.f5724h = 15.0f;
        this.f5737u = new AnimatorSet();
        AnimatorSet animatorSet2 = null;
        while (i7 < this.f5731o) {
            AnimatorSet animatorSetF = f(i7);
            AnimatorSet.Builder builderPlay = this.f5737u.play(animatorSetF);
            if (animatorSet2 != null) {
                builderPlay.after(animatorSet2);
            }
            i7++;
            animatorSet2 = animatorSetF;
        }
        this.f5737u.addListener(new c());
        this.f5737u.start();
        Iterator it = this.f5732p.iterator();
        if (it.hasNext()) {
            h.c.a(it.next());
            throw null;
        }
    }

    public void k() {
        j();
    }

    public void l() {
        ValueAnimator valueAnimator = this.f5735s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f5735s = null;
        }
        ValueAnimator valueAnimator2 = this.f5736t;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.f5736t = null;
        }
        AnimatorSet animatorSet = this.f5737u;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f5737u = null;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f5721e) {
            k();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f7 = ((isInEditMode() ? this.f5722f : this.f5734r) / this.f5723g) * 360.0f;
        if (this.f5720d) {
            canvas.drawArc(this.f5719c, this.f5733q + this.f5725i, this.f5724h, false, this.f5717a);
        } else {
            canvas.drawArc(this.f5719c, this.f5733q, f7, false, this.f5717a);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int measuredWidth = getMeasuredWidth() - paddingLeft;
        int measuredHeight = getMeasuredHeight() - paddingTop;
        if (measuredWidth >= measuredHeight) {
            measuredWidth = measuredHeight;
        }
        this.f5718b = measuredWidth;
        setMeasuredDimension(paddingLeft + measuredWidth, measuredWidth + paddingTop);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        if (i7 >= i8) {
            i7 = i8;
        }
        this.f5718b = i7;
        m();
    }

    public void setColor(int i7) {
        this.f5727k = i7;
        n();
        invalidate();
    }

    public void setIndeterminate(boolean z7) {
        boolean z8 = this.f5720d;
        boolean z9 = z8 == z7;
        this.f5720d = z7;
        if (z9) {
            j();
        }
        if (z8 != z7) {
            Iterator it = this.f5732p.iterator();
            if (it.hasNext()) {
                h.c.a(it.next());
                throw null;
            }
        }
    }

    public void setMaxProgress(float f7) {
        this.f5723g = f7;
        invalidate();
    }

    public void setProgress(float f7) {
        this.f5722f = f7;
        invalidate();
        Iterator it = this.f5732p.iterator();
        if (it.hasNext()) {
            h.c.a(it.next());
            throw null;
        }
    }

    public void setThickness(int i7) {
        this.f5726j = i7;
        n();
        m();
        invalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        int visibility = getVisibility();
        super.setVisibility(i7);
        if (i7 != visibility) {
            if (i7 == 0) {
                j();
            } else if (i7 == 8 || i7 == 4) {
                l();
            }
        }
    }

    public CircularProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5718b = 0;
        g(attributeSet, 0);
    }

    public CircularProgressView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f5718b = 0;
        g(attributeSet, i7);
    }
}
