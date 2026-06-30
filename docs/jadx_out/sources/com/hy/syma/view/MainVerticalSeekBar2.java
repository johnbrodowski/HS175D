package com.hy.syma.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.hy.syma.R$drawable;

/* JADX INFO: loaded from: classes.dex */
public class MainVerticalSeekBar2 extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f6357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f6358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6362f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f6364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6365i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f6366j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RectF f6367k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ValueAnimator f6368l;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            Number number = (Number) valueAnimator.getAnimatedValue();
            MainVerticalSeekBar2.this.f6362f = number.intValue();
            MainVerticalSeekBar2.this.invalidate();
        }
    }

    public interface b {
    }

    public MainVerticalSeekBar2(Context context) {
        this(context, null);
    }

    private void b(MotionEvent motionEvent, boolean z7) {
        if (z7 && this.f6361e) {
            d();
            return;
        }
        this.f6362f = (int) ((1.0f - (motionEvent.getY() / getHeight())) * this.f6363g);
        Log.d(MainVerticalSeekBar2.class.getName(), "event.getY():" + motionEvent.getY() + " progress:" + this.f6362f);
        int i7 = this.f6362f;
        int i8 = this.f6363g;
        if (i7 >= i8) {
            this.f6362f = i8;
        } else if (i7 <= 0) {
            this.f6362f = 0;
        }
        invalidate();
    }

    private void c() {
        Paint paint = new Paint(1);
        this.f6357a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f6357a.setAntiAlias(true);
        this.f6358b = BitmapFactory.decodeResource(getResources(), R$drawable.du);
        this.f6366j = new Rect(0, 0, this.f6358b.getWidth(), this.f6358b.getHeight());
        this.f6367k = new RectF();
        this.f6365i = this.f6366j.bottom >> 1;
    }

    private void d() {
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f6368l = valueAnimator;
        valueAnimator.setFloatValues(this.f6362f, this.f6363g / 2);
        this.f6368l.setDuration(200L);
        this.f6368l.start();
        this.f6368l.addUpdateListener(new a());
    }

    public int getMax() {
        return this.f6363g;
    }

    public b getOnSeekBarChangeListener() {
        return null;
    }

    public int getProgress() {
        return this.f6362f;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.f6358b;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f6358b.recycle();
        this.f6358b = null;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f6364h == 0.0f) {
            RectF rectF = this.f6367k;
            Rect rect = this.f6366j;
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
            rectF.left = getWidth() / 3.0f;
            this.f6367k.right = (getWidth() * 2) / 3.0f;
            this.f6359c = getWidth() / 4.0f;
            this.f6364h = getHeight() - this.f6359c;
        }
        RectF rectF2 = this.f6367k;
        float f7 = (((r1 - this.f6362f) * 1.0f) / this.f6363g) * this.f6364h;
        rectF2.top = f7;
        rectF2.bottom = f7 + (this.f6359c / 2.0f);
        canvas.drawBitmap(this.f6358b, this.f6366j, rectF2, this.f6357a);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            java.lang.Class<com.hy.syma.view.MainVerticalSeekBar2> r0 = com.hy.syma.view.MainVerticalSeekBar2.class
            java.lang.String r0 = r0.getName()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "event.getY():"
            r1.append(r2)
            float r2 = r4.getY()
            r1.append(r2)
            java.lang.String r2 = " canTouch:"
            r1.append(r2)
            boolean r2 = r3.f6360d
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            android.util.Log.d(r0, r1)
            boolean r0 = r3.f6360d
            r1 = 1
            if (r0 == 0) goto L43
            int r0 = r4.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 == 0) goto L3f
            if (r0 == r1) goto L3b
            r2 = 2
            if (r0 == r2) goto L3f
            goto L43
        L3b:
            r3.b(r4, r1)
            goto L43
        L3f:
            r0 = 0
            r3.b(r4, r0)
        L43:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.view.MainVerticalSeekBar2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCanTouch(boolean z7) {
        Log.d(MainVerticalSeekBar2.class.getName(), "setCanTouch canTouch:" + z7);
        this.f6360d = z7;
    }

    public void setMax(int i7) {
        this.f6363g = i7;
    }

    public void setOnSeekBarChangeListener(b bVar) {
    }

    public void setProgress(int i7) {
        this.f6362f = i7;
        invalidate();
    }

    public void setResetCenter(boolean z7) {
        this.f6361e = z7;
    }

    public MainVerticalSeekBar2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        c();
    }

    public MainVerticalSeekBar2(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6360d = false;
        this.f6361e = false;
        this.f6362f = 50;
        this.f6363g = 85;
        this.f6364h = 0.0f;
        this.f6365i = 0;
        c();
    }
}
