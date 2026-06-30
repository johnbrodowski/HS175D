package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ScrimInsetsFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Drawable f2181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Rect f2182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f2183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2185e;

    class a implements OnApplyWindowInsetsListener {
        a() {
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
            ScrimInsetsFrameLayout scrimInsetsFrameLayout = ScrimInsetsFrameLayout.this;
            if (scrimInsetsFrameLayout.f2182b == null) {
                scrimInsetsFrameLayout.f2182b = new Rect();
            }
            ScrimInsetsFrameLayout.this.f2182b.set(windowInsetsCompat.getSystemWindowInsetLeft(), windowInsetsCompat.getSystemWindowInsetTop(), windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom());
            ScrimInsetsFrameLayout.this.a(windowInsetsCompat);
            ScrimInsetsFrameLayout.this.setWillNotDraw(!windowInsetsCompat.hasSystemWindowInsets() || ScrimInsetsFrameLayout.this.f2181a == null);
            ViewCompat.postInvalidateOnAnimation(ScrimInsetsFrameLayout.this);
            return windowInsetsCompat.consumeSystemWindowInsets();
        }
    }

    public ScrimInsetsFrameLayout(@NonNull Context context) {
        this(context, null);
    }

    protected void a(WindowInsetsCompat windowInsetsCompat) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.f2182b == null || this.f2181a == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        if (this.f2184d) {
            this.f2183c.set(0, 0, width, this.f2182b.top);
            this.f2181a.setBounds(this.f2183c);
            this.f2181a.draw(canvas);
        }
        if (this.f2185e) {
            this.f2183c.set(0, height - this.f2182b.bottom, width, height);
            this.f2181a.setBounds(this.f2183c);
            this.f2181a.draw(canvas);
        }
        Rect rect = this.f2183c;
        Rect rect2 = this.f2182b;
        rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
        this.f2181a.setBounds(this.f2183c);
        this.f2181a.draw(canvas);
        Rect rect3 = this.f2183c;
        Rect rect4 = this.f2182b;
        rect3.set(width - rect4.right, rect4.top, width, height - rect4.bottom);
        this.f2181a.setBounds(this.f2183c);
        this.f2181a.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f2181a;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f2181a;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z7) {
        this.f2185e = z7;
    }

    public void setDrawTopInsetForeground(boolean z7) {
        this.f2184d = z7;
    }

    public void setScrimInsetForeground(@Nullable Drawable drawable) {
        this.f2181a = drawable;
    }

    public ScrimInsetsFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrimInsetsFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f2183c = new Rect();
        this.f2184d = true;
        this.f2185e = true;
        TypedArray typedArrayH = m.h(context, attributeSet, R$styleable.ScrimInsetsFrameLayout, i7, R$style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.f2181a = typedArrayH.getDrawable(R$styleable.ScrimInsetsFrameLayout_insetForeground);
        typedArrayH.recycle();
        setWillNotDraw(true);
        ViewCompat.setOnApplyWindowInsetsListener(this, new a());
    }
}
