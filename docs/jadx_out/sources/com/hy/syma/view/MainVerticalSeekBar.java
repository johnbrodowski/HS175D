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
public class MainVerticalSeekBar extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f6343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f6344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6345c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6346d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6347e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f6350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f6352j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RectF f6353k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ValueAnimator f6354l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b f6355m;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            Number number = (Number) valueAnimator.getAnimatedValue();
            MainVerticalSeekBar.this.f6348f = number.intValue();
            MainVerticalSeekBar.this.invalidate();
        }
    }

    public interface b {
        void a(int i7);
    }

    public MainVerticalSeekBar(Context context) {
        this(context, null);
    }

    private void b(MotionEvent motionEvent, boolean z7) {
        if (z7 && this.f6347e) {
            d();
            b bVar = this.f6355m;
            if (bVar != null) {
                bVar.a(50);
                return;
            }
            return;
        }
        this.f6348f = (int) ((1.0f - (motionEvent.getY() / getHeight())) * this.f6349g);
        Log.d(MainVerticalSeekBar.class.getName(), "event.getY():" + motionEvent.getY() + " progress:" + this.f6348f);
        int i7 = this.f6348f;
        int i8 = this.f6349g;
        if (i7 >= i8) {
            this.f6348f = i8;
        } else if (i7 <= 0) {
            this.f6348f = 0;
        }
        invalidate();
        b bVar2 = this.f6355m;
        if (bVar2 != null) {
            bVar2.a(this.f6348f);
        }
    }

    private void c() {
        Paint paint = new Paint(1);
        this.f6343a = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f6343a.setAntiAlias(true);
        this.f6344b = BitmapFactory.decodeResource(getResources(), R$drawable.eptz_yuan);
        this.f6352j = new Rect(0, 0, this.f6344b.getWidth(), this.f6344b.getHeight());
        this.f6353k = new RectF();
        this.f6351i = this.f6352j.bottom >> 1;
    }

    private void d() {
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f6354l = valueAnimator;
        valueAnimator.setFloatValues(this.f6348f, this.f6349g / 2);
        this.f6354l.setDuration(200L);
        this.f6354l.start();
        this.f6354l.addUpdateListener(new a());
    }

    public int getMax() {
        return this.f6349g;
    }

    public b getOnSeekBarChangeListener() {
        return this.f6355m;
    }

    public int getProgress() {
        return this.f6348f;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.f6344b;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.f6344b.recycle();
        this.f6344b = null;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f6350h == 0.0f) {
            RectF rectF = this.f6353k;
            Rect rect = this.f6352j;
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
            rectF.left = getWidth() / 7.0f;
            this.f6353k.right = (getWidth() * 6) / 7.0f;
            this.f6345c = (getWidth() * 5) / 7.0f;
            this.f6350h = getHeight() - this.f6345c;
        }
        RectF rectF2 = this.f6353k;
        float f7 = (((r1 - this.f6348f) * 1.0f) / this.f6349g) * this.f6350h;
        rectF2.top = f7;
        rectF2.bottom = f7 + this.f6345c;
        canvas.drawBitmap(this.f6344b, this.f6352j, rectF2, this.f6343a);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            boolean r0 = r3.f6346d
            r1 = 1
            if (r0 == 0) goto L1b
            int r0 = r4.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 == 0) goto L17
            if (r0 == r1) goto L13
            r2 = 2
            if (r0 == r2) goto L17
            goto L1b
        L13:
            r3.b(r4, r1)
            goto L1b
        L17:
            r0 = 0
            r3.b(r4, r0)
        L1b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.view.MainVerticalSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setCanTouch(boolean z7) {
        this.f6346d = z7;
    }

    public void setMax(int i7) {
        this.f6349g = i7;
    }

    public void setOnSeekBarChangeListener(b bVar) {
        this.f6355m = bVar;
    }

    public void setProgress(int i7) {
        this.f6348f = i7;
        invalidate();
    }

    public void setResetCenter(boolean z7) {
        this.f6347e = z7;
    }

    public MainVerticalSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        c();
    }

    public MainVerticalSeekBar(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6346d = false;
        this.f6347e = false;
        this.f6348f = 0;
        this.f6349g = 100;
        this.f6350h = 0.0f;
        this.f6351i = 0;
        c();
    }
}
