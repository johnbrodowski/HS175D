package com.hy.syma.widget.scViewPager;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import h.c;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class SCViewPager extends ViewPager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f6652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6653b;

    public SCViewPager(Context context) {
        super(context);
        this.f6653b = true;
        this.f6652a = new ArrayList();
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void onPageScrolled(int i7, float f7, int i8) {
        super.onPageScrolled(i7, f7, i8);
        if (this.f6652a.size() <= 0) {
            return;
        }
        c.a(this.f6652a.get(0));
        throw null;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f6653b) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setCanTouch(boolean z7) {
        this.f6653b = z7;
    }

    public SCViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6653b = true;
        this.f6652a = new ArrayList();
    }
}
