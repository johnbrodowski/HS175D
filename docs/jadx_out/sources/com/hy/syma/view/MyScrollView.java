package com.hy.syma.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class MyScrollView extends NestedScrollView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Timer f6382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimerTask f6383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f6384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6386f;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MyScrollView.this.f6384d += MyScrollView.this.f6385e;
            MyScrollView myScrollView = MyScrollView.this;
            myScrollView.scrollTo(0, (int) myScrollView.f6384d);
        }
    }

    public MyScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6381a = true;
        this.f6382b = new Timer();
        this.f6384d = 0.0f;
        this.f6385e = 0.5f;
        this.f6386f = false;
        e();
    }

    public static float d(float f7) {
        return TypedValue.applyDimension(1, f7, Resources.getSystem().getDisplayMetrics());
    }

    private void e() {
        this.f6385e = d(45.0f) + 1.0f;
        Log.i("MYScrollview", "rollSpeed:" + this.f6385e + "; ");
    }

    public void f() {
        if (this.f6383c == null) {
            a aVar = new a();
            this.f6383c = aVar;
            this.f6382b.schedule(aVar, 1L, 3000L);
        }
    }

    public void g() {
        TimerTask timerTask = this.f6383c;
        if (timerTask != null) {
            timerTask.cancel();
            this.f6383c = null;
            this.f6384d = 0.0f;
            scrollTo(0, (int) 0.0f);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f6381a) {
            return false;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    protected void onScrollChanged(int i7, int i8, int i9, int i10) {
        super.onScrollChanged(i7, i8, i9, i10);
        int scrollY = getScrollY();
        View childAt = getChildAt(0);
        Log.i("MYScrollview", "onlyChild.getHeight:" + childAt.getHeight());
        if (childAt.getHeight() <= scrollY + getHeight()) {
            this.f6384d = 0.0f;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f6381a) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAutoScroll(boolean z7) {
        this.f6386f = z7;
    }

    public void setNoScroll(boolean z7) {
        this.f6381a = z7;
    }
}
