package com.hy.syma.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.animation.LinearInterpolator;
import android.widget.Scroller;
import android.widget.TextView;
import com.hy.syma.R$styleable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class MarqueeTextView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Scroller f6371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6374d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6375e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6376f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6377g;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f6378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f6379b;

        a(int i7, int i8) {
            this.f6378a = i7;
            this.f6379b = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            MarqueeTextView.this.f6371a.startScroll(MarqueeTextView.this.f6373c, 0, this.f6378a, 0, this.f6379b);
            MarqueeTextView.this.invalidate();
            MarqueeTextView.this.f6374d = false;
        }
    }

    public MarqueeTextView(Context context) {
        this(context, null);
    }

    private int d() {
        TextPaint paint = getPaint();
        Rect rect = new Rect();
        String string = getText().toString();
        paint.getTextBounds(string, 0, string.length(), rect);
        return rect.width();
    }

    private void e(Context context, AttributeSet attributeSet, int i7) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.MarqueeTextView);
        this.f6372b = typedArrayObtainStyledAttributes.getInt(1, 10000);
        this.f6376f = typedArrayObtainStyledAttributes.getInt(2, 100);
        this.f6377g = typedArrayObtainStyledAttributes.getInt(0, 1000);
        typedArrayObtainStyledAttributes.recycle();
        setSingleLine();
        setEllipsize(null);
    }

    @Override // android.widget.TextView, android.view.View
    public void computeScroll() {
        super.computeScroll();
        Scroller scroller = this.f6371a;
        if (scroller == null || !scroller.isFinished() || this.f6374d) {
            return;
        }
        if (this.f6376f == 101) {
            h();
            return;
        }
        this.f6374d = true;
        this.f6373c = getWidth() * (-1);
        this.f6375e = false;
        f();
    }

    public void f() {
        if (this.f6374d) {
            setHorizontallyScrolling(true);
            if (this.f6371a == null) {
                Scroller scroller = new Scroller(getContext(), new LinearInterpolator());
                this.f6371a = scroller;
                setScroller(scroller);
            }
            int iD = d();
            int i7 = iD - this.f6373c;
            int iIntValue = Double.valueOf((this.f6372b * i7) / 1000).intValue();
            Log.i("resumeScroll", "scrollingLen:" + iD + "; mXPaused:" + this.f6373c + "; distance:" + i7 + "; duration:" + iIntValue);
            if (this.f6375e) {
                new Handler(Looper.getMainLooper()).postDelayed(new a(i7, iIntValue), this.f6377g);
                return;
            }
            this.f6371a.startScroll(this.f6373c, 0, i7, 0, iIntValue);
            invalidate();
            this.f6374d = false;
        }
    }

    public void g() {
        this.f6373c = 0;
        this.f6374d = true;
        this.f6375e = true;
        f();
    }

    public int getRndDuration() {
        return this.f6372b;
    }

    public int getScrollFirstDelay() {
        return this.f6377g;
    }

    public int getScrollMode() {
        return this.f6376f;
    }

    public void h() {
        Scroller scroller = this.f6371a;
        if (scroller == null) {
            return;
        }
        this.f6374d = true;
        scroller.startScroll(0, 0, 0, 0, 0);
    }

    public void setRndDuration(int i7) {
        this.f6372b = i7;
    }

    public void setScrollFirstDelay(int i7) {
        this.f6377g = i7;
    }

    public void setScrollMode(int i7) {
        this.f6376f = i7;
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MarqueeTextView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6373c = 0;
        this.f6374d = true;
        this.f6375e = true;
        e(context, attributeSet, i7);
    }
}
