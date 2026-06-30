package com.hy.syma.widget.scViewPager;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DotsView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List f6648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6651d;

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6649b = 0;
    }

    public void a(int i7) {
        Resources resources = getResources();
        int i8 = 0;
        while (i8 < this.f6649b) {
            ((ImageView) this.f6648a.get(i8)).setImageDrawable(resources.getDrawable(i8 == i7 ? this.f6650c : this.f6651d));
            i8++;
        }
    }

    public void b(int i7, int i8) {
        this.f6650c = i7;
        this.f6651d = i8;
    }

    public void setNumberOfPage(int i7) {
        this.f6649b = i7;
        this.f6648a = new ArrayList();
        for (int i8 = 0; i8 < this.f6649b; i8++) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageDrawable(getResources().getDrawable(this.f6651d));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMarginEnd(5);
            layoutParams.setMarginStart(5);
            addView(imageView, layoutParams);
            this.f6648a.add(imageView);
        }
        a(0);
    }
}
