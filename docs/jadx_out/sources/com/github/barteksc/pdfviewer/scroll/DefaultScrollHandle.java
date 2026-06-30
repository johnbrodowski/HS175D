package com.github.barteksc.pdfviewer.scroll;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.github.barteksc.pdfviewer.PDFView;
import com.github.barteksc.pdfviewer.R$drawable;
import p1.e;

/* JADX INFO: loaded from: classes.dex */
public class DefaultScrollHandle extends RelativeLayout implements n1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected TextView f836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PDFView f839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f840f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f841g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Runnable f842h;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DefaultScrollHandle.this.d();
        }
    }

    public DefaultScrollHandle(Context context) {
        this(context, false);
    }

    private void e() {
        float x7;
        float width;
        int width2;
        if (this.f839e.v()) {
            x7 = getY();
            width = getHeight();
            width2 = this.f839e.getHeight();
        } else {
            x7 = getX();
            width = getWidth();
            width2 = this.f839e.getWidth();
        }
        this.f835a = ((x7 + this.f835a) / width2) * width;
    }

    private boolean f() {
        PDFView pDFView = this.f839e;
        return (pDFView == null || pDFView.getPageCount() <= 0 || this.f839e.n()) ? false : true;
    }

    private void setPosition(float f7) {
        if (Float.isInfinite(f7) || Float.isNaN(f7)) {
            return;
        }
        float height = this.f839e.v() ? this.f839e.getHeight() : this.f839e.getWidth();
        float fA = f7 - this.f835a;
        if (fA < 0.0f) {
            fA = 0.0f;
        } else if (fA > height - e.a(this.f837c, 40)) {
            fA = height - e.a(this.f837c, 40);
        }
        if (this.f839e.v()) {
            setY(fA);
        } else {
            setX(fA);
        }
        e();
        invalidate();
    }

    @Override // n1.a
    public void a() {
        this.f841g.postDelayed(this.f842h, 1000L);
    }

    @Override // n1.a
    public void b() {
        this.f839e.removeView(this);
    }

    @Override // n1.a
    public boolean c() {
        return getVisibility() == 0;
    }

    @Override // n1.a
    public void d() {
        setVisibility(4);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.f()
            if (r0 != 0) goto Lb
            boolean r5 = super.onTouchEvent(r5)
            return r5
        Lb:
            int r0 = r5.getAction()
            r1 = 1
            if (r0 == 0) goto L29
            if (r0 == r1) goto L25
            r2 = 2
            if (r0 == r2) goto L54
            r2 = 3
            if (r0 == r2) goto L25
            r2 = 5
            if (r0 == r2) goto L29
            r2 = 6
            if (r0 == r2) goto L25
            boolean r5 = super.onTouchEvent(r5)
            return r5
        L25:
            r4.a()
            return r1
        L29:
            com.github.barteksc.pdfviewer.PDFView r0 = r4.f839e
            r0.N()
            android.os.Handler r0 = r4.f841g
            java.lang.Runnable r2 = r4.f842h
            r0.removeCallbacks(r2)
            com.github.barteksc.pdfviewer.PDFView r0 = r4.f839e
            boolean r0 = r0.v()
            if (r0 == 0) goto L49
            float r0 = r5.getRawY()
            float r2 = r4.getY()
            float r0 = r0 - r2
            r4.f840f = r0
            goto L54
        L49:
            float r0 = r5.getRawX()
            float r2 = r4.getX()
            float r0 = r0 - r2
            r4.f840f = r0
        L54:
            com.github.barteksc.pdfviewer.PDFView r0 = r4.f839e
            boolean r0 = r0.v()
            r2 = 0
            if (r0 == 0) goto L78
            float r5 = r5.getRawY()
            float r0 = r4.f840f
            float r5 = r5 - r0
            float r0 = r4.f835a
            float r5 = r5 + r0
            r4.setPosition(r5)
            com.github.barteksc.pdfviewer.PDFView r5 = r4.f839e
            float r0 = r4.f835a
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r0 = r0 / r3
            r5.L(r0, r2)
            goto L92
        L78:
            float r5 = r5.getRawX()
            float r0 = r4.f840f
            float r5 = r5 - r0
            float r0 = r4.f835a
            float r5 = r5 + r0
            r4.setPosition(r5)
            com.github.barteksc.pdfviewer.PDFView r5 = r4.f839e
            float r0 = r4.f835a
            int r3 = r4.getWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            r5.L(r0, r2)
        L92:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.barteksc.pdfviewer.scroll.DefaultScrollHandle.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // n1.a
    public void setPageNum(int i7) {
        String strValueOf = String.valueOf(i7);
        if (this.f836b.getText().equals(strValueOf)) {
            return;
        }
        this.f836b.setText(strValueOf);
    }

    @Override // n1.a
    public void setScroll(float f7) {
        if (c()) {
            this.f841g.removeCallbacks(this.f842h);
        } else {
            show();
        }
        setPosition((this.f839e.v() ? this.f839e.getHeight() : this.f839e.getWidth()) * f7);
    }

    public void setTextColor(int i7) {
        this.f836b.setTextColor(i7);
    }

    public void setTextSize(int i7) {
        this.f836b.setTextSize(1, i7);
    }

    @Override // n1.a
    public void setupLayout(PDFView pDFView) {
        Drawable drawable;
        int i7;
        int i8 = 40;
        int i9 = 65;
        if (pDFView.v()) {
            if (this.f838d) {
                drawable = ContextCompat.getDrawable(this.f837c, R$drawable.default_scroll_handle_left);
                i7 = 9;
            } else {
                drawable = ContextCompat.getDrawable(this.f837c, R$drawable.default_scroll_handle_right);
                i7 = 11;
            }
            i9 = 40;
            i8 = 65;
        } else if (this.f838d) {
            drawable = ContextCompat.getDrawable(this.f837c, R$drawable.default_scroll_handle_top);
            i7 = 10;
        } else {
            drawable = ContextCompat.getDrawable(this.f837c, R$drawable.default_scroll_handle_bottom);
            i7 = 12;
        }
        setBackground(drawable);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(e.a(this.f837c, i8), e.a(this.f837c, i9));
        layoutParams.setMargins(0, 0, 0, 0);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13, -1);
        addView(this.f836b, layoutParams2);
        layoutParams.addRule(i7);
        pDFView.addView(this, layoutParams);
        this.f839e = pDFView;
    }

    @Override // n1.a
    public void show() {
        setVisibility(0);
    }

    public DefaultScrollHandle(Context context, boolean z7) {
        super(context);
        this.f835a = 0.0f;
        this.f841g = new Handler();
        this.f842h = new a();
        this.f837c = context;
        this.f838d = z7;
        this.f836b = new TextView(context);
        setVisibility(4);
        setTextColor(ViewCompat.MEASURED_STATE_MASK);
        setTextSize(16);
    }
}
