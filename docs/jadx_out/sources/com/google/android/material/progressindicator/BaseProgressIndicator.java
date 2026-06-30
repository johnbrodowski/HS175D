package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;
import com.google.android.material.progressindicator.a;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseProgressIndicator<S extends com.google.android.material.progressindicator.a> extends ProgressBar {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final int f2378o = R$style.Widget_MaterialComponents_ProgressIndicator;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.material.progressindicator.a f2379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f2384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f2385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    r2.a f2386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2387i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2388j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Runnable f2389k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Runnable f2390l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Animatable2Compat.AnimationCallback f2391m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Animatable2Compat.AnimationCallback f2392n;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.k();
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.j();
            BaseProgressIndicator.this.f2385g = -1L;
        }
    }

    class c extends Animatable2Compat.AnimationCallback {
        c() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        public void onAnimationEnd(Drawable drawable) {
            BaseProgressIndicator.this.setIndeterminate(false);
            BaseProgressIndicator.this.o(0, false);
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.o(baseProgressIndicator.f2380b, BaseProgressIndicator.this.f2381c);
        }
    }

    class d extends Animatable2Compat.AnimationCallback {
        d() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        public void onAnimationEnd(Drawable drawable) {
            super.onAnimationEnd(drawable);
            if (BaseProgressIndicator.this.f2387i) {
                return;
            }
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.setVisibility(baseProgressIndicator.f2388j);
        }
    }

    protected BaseProgressIndicator(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(w2.a.c(context, attributeSet, i7, f2378o), attributeSet, i7);
        this.f2385g = -1L;
        this.f2387i = false;
        this.f2388j = 4;
        this.f2389k = new a();
        this.f2390l = new b();
        this.f2391m = new c();
        this.f2392n = new d();
        Context context2 = getContext();
        this.f2379a = i(context2, attributeSet);
        TypedArray typedArrayH = m.h(context2, attributeSet, R$styleable.BaseProgressIndicator, i7, i8, new int[0]);
        this.f2383e = typedArrayH.getInt(R$styleable.BaseProgressIndicator_showDelay, -1);
        this.f2384f = Math.min(typedArrayH.getInt(R$styleable.BaseProgressIndicator_minHideDelay, -1), 1000);
        typedArrayH.recycle();
        this.f2386h = new r2.a();
        this.f2382d = true;
    }

    @Nullable
    private f getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().t();
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        ((e) getCurrentDrawable()).o(false, false, true);
        if (m()) {
            setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.f2384f > 0) {
            this.f2385g = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    private boolean m() {
        return (getProgressDrawable() == null || !getProgressDrawable().isVisible()) && (getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible());
    }

    private void n() {
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().s().d(this.f2391m);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().registerAnimationCallback(this.f2392n);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().registerAnimationCallback(this.f2392n);
        }
    }

    private void p() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().unregisterAnimationCallback(this.f2392n);
            getIndeterminateDrawable().s().h();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().unregisterAnimationCallback(this.f2392n);
        }
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f2379a.f2410f;
    }

    @NonNull
    public int[] getIndicatorColor() {
        return this.f2379a.f2407c;
    }

    public int getShowAnimationBehavior() {
        return this.f2379a.f2409e;
    }

    @ColorInt
    public int getTrackColor() {
        return this.f2379a.f2408d;
    }

    @Px
    public int getTrackCornerRadius() {
        return this.f2379a.f2406b;
    }

    @Px
    public int getTrackThickness() {
        return this.f2379a.f2405a;
    }

    protected void h(boolean z7) {
        if (this.f2382d) {
            ((e) getCurrentDrawable()).o(q(), false, z7);
        }
    }

    abstract com.google.android.material.progressindicator.a i(Context context, AttributeSet attributeSet);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    boolean l() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    public void o(int i7, boolean z7) {
        if (!isIndeterminate()) {
            super.setProgress(i7);
            if (getProgressDrawable() == null || z7) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.f2380b = i7;
            this.f2381c = z7;
            this.f2387i = true;
            if (!getIndeterminateDrawable().isVisible() || this.f2386h.a(getContext().getContentResolver()) == 0.0f) {
                this.f2391m.onAnimationEnd(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().s().f();
            }
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        n();
        if (q()) {
            k();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onDetachedFromWindow() {
        removeCallbacks(this.f2390l);
        removeCallbacks(this.f2389k);
        ((e) getCurrentDrawable()).h();
        p();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i7, int i8) {
        try {
            super.onMeasure(i7, i8);
            f currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            int iE = currentDrawingDelegate.e();
            int iD = currentDrawingDelegate.d();
            setMeasuredDimension(iE < 0 ? getMeasuredWidth() : iE + getPaddingLeft() + getPaddingRight(), iD < 0 ? getMeasuredHeight() : iD + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        h(i7 == 0);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        h(false);
    }

    boolean q() {
        return ViewCompat.isAttachedToWindow(this) && getWindowVisibility() == 0 && l();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    public void setAnimatorDurationScaleProvider(@NonNull r2.a aVar) {
        this.f2386h = aVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f2439c = aVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f2439c = aVar;
        }
    }

    public void setHideAnimationBehavior(int i7) {
        this.f2379a.f2410f = i7;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z7) {
        try {
            if (z7 == isIndeterminate()) {
                return;
            }
            if (q() && z7) {
                throw new IllegalStateException("Cannot switch to indeterminate mode while the progress indicator is visible.");
            }
            e eVar = (e) getCurrentDrawable();
            if (eVar != null) {
                eVar.h();
            }
            super.setIndeterminate(z7);
            e eVar2 = (e) getCurrentDrawable();
            if (eVar2 != null) {
                eVar2.o(q(), false, false);
            }
            this.f2387i = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof h)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((e) drawable).h();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(@ColorInt int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{l2.a.b(getContext(), R$attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f2379a.f2407c = iArr;
        getIndeterminateDrawable().s().c();
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i7) {
        if (isIndeterminate()) {
            return;
        }
        o(i7, false);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(@Nullable Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof com.google.android.material.progressindicator.d)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            com.google.android.material.progressindicator.d dVar = (com.google.android.material.progressindicator.d) drawable;
            dVar.h();
            super.setProgressDrawable(dVar);
            dVar.y(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i7) {
        this.f2379a.f2409e = i7;
        invalidate();
    }

    public void setTrackColor(@ColorInt int i7) {
        com.google.android.material.progressindicator.a aVar = this.f2379a;
        if (aVar.f2408d != i7) {
            aVar.f2408d = i7;
            invalidate();
        }
    }

    public void setTrackCornerRadius(@Px int i7) {
        com.google.android.material.progressindicator.a aVar = this.f2379a;
        if (aVar.f2406b != i7) {
            aVar.f2406b = Math.min(i7, aVar.f2405a / 2);
        }
    }

    public void setTrackThickness(@Px int i7) {
        com.google.android.material.progressindicator.a aVar = this.f2379a;
        if (aVar.f2405a != i7) {
            aVar.f2405a = i7;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i7) {
        if (i7 != 0 && i7 != 4 && i7 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f2388j = i7;
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public h getIndeterminateDrawable() {
        return (h) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    @Nullable
    public com.google.android.material.progressindicator.d getProgressDrawable() {
        return (com.google.android.material.progressindicator.d) super.getProgressDrawable();
    }
}
