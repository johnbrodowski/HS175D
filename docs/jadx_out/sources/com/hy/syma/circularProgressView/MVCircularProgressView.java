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
import android.os.Handler;
import android.os.Message;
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
public class MVCircularProgressView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f5749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f5751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f5754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f5755g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f5756h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f5757i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5758j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5759k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5760l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f5761m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f5762n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f5763o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f5764p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f5765q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f5766r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ValueAnimator f5767s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ValueAnimator f5768t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private AnimatorSet f5769u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f5770v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Handler f5771w;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MVCircularProgressView.this.f5757i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
    }

    class b extends Handler {
        b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            if (MVCircularProgressView.this.getProgress() < MVCircularProgressView.this.getMaxProgress()) {
                MVCircularProgressView mVCircularProgressView = MVCircularProgressView.this;
                mVCircularProgressView.setProgress(mVCircularProgressView.getProgress() + 10.0f);
            }
            sendEmptyMessageDelayed(0, 50L);
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MVCircularProgressView.this.f5765q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MVCircularProgressView.this.invalidate();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MVCircularProgressView.this.f5766r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MVCircularProgressView.this.invalidate();
        }
    }

    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f5776a = false;

        e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5776a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f5776a) {
                return;
            }
            MVCircularProgressView.this.i();
        }
    }

    class f implements ValueAnimator.AnimatorUpdateListener {
        f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MVCircularProgressView.this.f5756h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MVCircularProgressView.this.invalidate();
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {
        g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MVCircularProgressView.this.f5757i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
    }

    class h implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f5780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f5781b;

        h(float f7, float f8) {
            this.f5780a = f7;
            this.f5781b = f8;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MVCircularProgressView.this.f5765q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MVCircularProgressView mVCircularProgressView = MVCircularProgressView.this;
            mVCircularProgressView.f5756h = (this.f5780a - mVCircularProgressView.f5765q) + this.f5781b;
            MVCircularProgressView.this.invalidate();
        }
    }

    public MVCircularProgressView(Context context) {
        super(context);
        this.f5750b = 0;
        this.f5771w = new b();
        g(null, 0);
    }

    private AnimatorSet f(float f7) {
        float f8 = (((r0 - 1) * 360.0f) / this.f5763o) + 15.0f;
        float f9 = ((f8 - 15.0f) * f7) - 90.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(15.0f, f8);
        valueAnimatorOfFloat.setDuration((this.f5760l / this.f5763o) / 2);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.0f));
        valueAnimatorOfFloat.addUpdateListener(new f());
        int i7 = this.f5763o;
        float f10 = (0.5f + f7) * 720.0f;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat((f7 * 720.0f) / i7, f10 / i7);
        valueAnimatorOfFloat2.setDuration((this.f5760l / this.f5763o) / 2);
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.addUpdateListener(new g());
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f9, (f9 + f8) - 15.0f);
        valueAnimatorOfFloat3.setDuration((this.f5760l / this.f5763o) / 2);
        valueAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator(1.0f));
        valueAnimatorOfFloat3.addUpdateListener(new h(f8, f9));
        int i8 = this.f5763o;
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f10 / i8, ((f7 + 1.0f) * 720.0f) / i8);
        valueAnimatorOfFloat4.setDuration((this.f5760l / this.f5763o) / 2);
        valueAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat4.addUpdateListener(new a());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfFloat).with(valueAnimatorOfFloat2);
        animatorSet.play(valueAnimatorOfFloat3).with(valueAnimatorOfFloat4).after(valueAnimatorOfFloat2);
        return animatorSet;
    }

    private void h(AttributeSet attributeSet, int i7) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.CircularProgressView, i7, 0);
        Resources resources = getResources();
        this.f5754f = typedArrayObtainStyledAttributes.getFloat(8, resources.getInteger(R.integer.cpv_default_progress));
        this.f5755g = typedArrayObtainStyledAttributes.getFloat(7, resources.getInteger(R.integer.cpv_default_max_progress));
        this.f5758j = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.cpv_default_thickness));
        this.f5752d = typedArrayObtainStyledAttributes.getBoolean(6, resources.getBoolean(R.bool.cpv_default_is_indeterminate));
        this.f5753e = typedArrayObtainStyledAttributes.getBoolean(0, resources.getBoolean(R.bool.cpv_default_anim_autostart));
        float f7 = typedArrayObtainStyledAttributes.getFloat(9, resources.getInteger(R.integer.cpv_default_start_angle));
        this.f5770v = f7;
        this.f5765q = f7;
        this.f5759k = resources.getColor(R.color.yellow);
        this.f5760l = typedArrayObtainStyledAttributes.getInteger(1, resources.getInteger(R.integer.cpv_default_anim_duration));
        this.f5761m = typedArrayObtainStyledAttributes.getInteger(3, resources.getInteger(R.integer.cpv_default_anim_swoop_duration));
        this.f5762n = typedArrayObtainStyledAttributes.getInteger(4, resources.getInteger(R.integer.cpv_default_anim_sync_duration));
        this.f5763o = typedArrayObtainStyledAttributes.getInteger(2, resources.getInteger(R.integer.cpv_default_anim_steps));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void l() {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        RectF rectF = this.f5751c;
        int i7 = this.f5758j;
        int i8 = this.f5750b;
        rectF.set(paddingLeft + i7, paddingTop + i7, (i8 - paddingLeft) - i7, (i8 - paddingTop) - i7);
    }

    private void m() {
        this.f5749a.setColor(this.f5759k);
        this.f5749a.setStyle(Paint.Style.STROKE);
        this.f5749a.setStrokeWidth(this.f5758j);
        this.f5749a.setStrokeCap(Paint.Cap.BUTT);
    }

    protected void g(AttributeSet attributeSet, int i7) {
        this.f5764p = new ArrayList();
        h(attributeSet, i7);
        this.f5749a = new Paint(1);
        m();
        this.f5751c = new RectF();
    }

    public int getColor() {
        return this.f5759k;
    }

    public float getMaxProgress() {
        return this.f5755g;
    }

    public float getProgress() {
        return this.f5754f;
    }

    public int getThickness() {
        return this.f5758j;
    }

    public void i() {
        int i7 = 0;
        ValueAnimator valueAnimator = this.f5767s;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f5767s.cancel();
        }
        ValueAnimator valueAnimator2 = this.f5768t;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.f5768t.cancel();
        }
        AnimatorSet animatorSet = this.f5769u;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.f5769u.cancel();
        }
        if (!this.f5752d) {
            float f7 = this.f5770v;
            this.f5765q = f7;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f7, 360.0f + f7);
            this.f5767s = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(this.f5761m);
            this.f5767s.setInterpolator(new DecelerateInterpolator(2.0f));
            this.f5767s.addUpdateListener(new c());
            this.f5767s.start();
            this.f5766r = 0.0f;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, this.f5754f);
            this.f5768t = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.setDuration(this.f5762n);
            this.f5768t.setInterpolator(new LinearInterpolator());
            this.f5768t.addUpdateListener(new d());
            this.f5768t.start();
            return;
        }
        this.f5756h = 15.0f;
        this.f5769u = new AnimatorSet();
        AnimatorSet animatorSet2 = null;
        while (i7 < this.f5763o) {
            AnimatorSet animatorSetF = f(i7);
            AnimatorSet.Builder builderPlay = this.f5769u.play(animatorSetF);
            if (animatorSet2 != null) {
                builderPlay.after(animatorSet2);
            }
            i7++;
            animatorSet2 = animatorSetF;
        }
        this.f5769u.addListener(new e());
        this.f5769u.start();
        Iterator it = this.f5764p.iterator();
        if (it.hasNext()) {
            h.c.a(it.next());
            throw null;
        }
    }

    public void j() {
        i();
    }

    public void k() {
        ValueAnimator valueAnimator = this.f5767s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f5767s = null;
        }
        ValueAnimator valueAnimator2 = this.f5768t;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
            this.f5768t = null;
        }
        AnimatorSet animatorSet = this.f5769u;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f5769u = null;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f5753e) {
            j();
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f7 = ((isInEditMode() ? this.f5754f : this.f5766r) / this.f5755g) * 360.0f;
        if (this.f5752d) {
            canvas.drawArc(this.f5751c, this.f5765q + this.f5757i, this.f5756h, false, this.f5749a);
        } else {
            canvas.drawArc(this.f5751c, this.f5765q, f7, false, this.f5749a);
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
        this.f5750b = measuredWidth;
        setMeasuredDimension(paddingLeft + measuredWidth, measuredWidth + paddingTop);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        if (i7 >= i8) {
            i7 = i8;
        }
        this.f5750b = i7;
        l();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (i7 == 0) {
            setProgress(0.0f);
            this.f5771w.sendEmptyMessage(0);
        } else if (i7 == 4) {
            this.f5771w.removeCallbacksAndMessages(null);
        }
    }

    public void setColor(int i7) {
        this.f5759k = i7;
        m();
        invalidate();
    }

    public void setIndeterminate(boolean z7) {
        boolean z8 = this.f5752d;
        boolean z9 = z8 == z7;
        this.f5752d = z7;
        if (z9) {
            i();
        }
        if (z8 != z7) {
            Iterator it = this.f5764p.iterator();
            if (it.hasNext()) {
                h.c.a(it.next());
                throw null;
            }
        }
    }

    public void setMaxProgress(float f7) {
        this.f5755g = f7;
        invalidate();
    }

    public void setProgress(float f7) {
        this.f5754f = f7;
        invalidate();
        Iterator it = this.f5764p.iterator();
        if (it.hasNext()) {
            h.c.a(it.next());
            throw null;
        }
    }

    public void setThickness(int i7) {
        this.f5758j = i7;
        m();
        l();
        invalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        int visibility = getVisibility();
        super.setVisibility(i7);
        if (i7 != visibility) {
            if (i7 == 0) {
                i();
            } else if (i7 == 8 || i7 == 4) {
                k();
            }
        }
    }

    public MVCircularProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5750b = 0;
        this.f5771w = new b();
        g(attributeSet, 0);
    }

    public MVCircularProgressView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f5750b = 0;
        this.f5771w = new b();
        g(attributeSet, i7);
    }
}
