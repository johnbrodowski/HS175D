package com.hy.syma.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.hy.syma.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public class SlideUnlockView extends View {
    private int A;
    private Bitmap B;
    private boolean C;
    private boolean D;
    private boolean E;
    private int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f6562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Paint f6563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextPaint f6564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextPaint f6565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6568i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6569j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6570k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6571l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6572m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6573n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6574o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Bitmap f6575p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f6576q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6577r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Rect f6578s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private RectF f6579t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private RectF f6580u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f6581v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ValueAnimator f6582w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private b f6583x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Context f6584y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6585z;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SlideUnlockView.this.setCircleX(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    public interface b {
        void a(int i7);
    }

    public SlideUnlockView(Context context) {
        this(context, null);
    }

    private void b(int i7) {
        b bVar = this.f6583x;
        if (bVar != null && i7 != this.f6561b && this.F != i7) {
            bVar.a(i7);
        }
        if (i7 != 2) {
            this.F = i7;
        }
        this.f6561b = i7;
    }

    private int d(int i7) {
        int iC = c(50.0f);
        int size = View.MeasureSpec.getSize(i7);
        int mode = View.MeasureSpec.getMode(i7);
        return mode == 1073741824 ? size : mode == 0 ? ((int) this.f6562c.measureText("")) + getPaddingLeft() + getPaddingRight() : Math.min(iC, size);
    }

    private int e(int i7) {
        int iC = c(250.0f);
        int size = View.MeasureSpec.getSize(i7);
        int mode = View.MeasureSpec.getMode(i7);
        return mode == 1073741824 ? size : mode == 0 ? ((int) this.f6562c.measureText("")) + getPaddingTop() + getPaddingBottom() : Math.min(iC, size);
    }

    private void f() {
        Paint paint = new Paint();
        this.f6562c = paint;
        paint.setColor(this.f6572m);
        this.f6562c.setAntiAlias(true);
        TextPaint textPaint = new TextPaint();
        this.f6564e = textPaint;
        Paint.Align align = Paint.Align.CENTER;
        textPaint.setTextAlign(align);
        this.f6564e.setTextSize(this.f6566g);
        this.f6564e.setAntiAlias(true);
        this.f6564e.setColor(this.f6574o);
        Paint paint2 = new Paint();
        this.f6563d = paint2;
        paint2.setColor(this.f6573n);
        this.f6563d.setAntiAlias(true);
        TextPaint textPaint2 = new TextPaint();
        this.f6565f = textPaint2;
        textPaint2.setColor(-1);
        this.f6565f.setAntiAlias(true);
        this.f6565f.setTextSize(h(20.0f));
        this.f6565f.setTextAlign(align);
        this.f6578s = new Rect();
        this.f6579t = new RectF();
        this.f6580u = new RectF();
    }

    private void g() {
        Paint.FontMetrics fontMetrics = this.f6564e.getFontMetrics();
        this.f6577r = (int) (((this.f6568i >> 1) - (fontMetrics.top / 2.0f)) - (fontMetrics.bottom / 2.0f));
        Bitmap bitmap = this.B;
        if (bitmap != null) {
            this.f6585z = (this.f6560a == 1 ? this.f6567h - this.f6569j : this.f6569j) - (bitmap.getWidth() >> 1);
            this.A = (this.f6568i - this.B.getHeight()) >> 1;
        } else {
            this.f6585z = this.f6560a == 1 ? this.f6567h - this.f6569j : this.f6569j;
            Paint.FontMetrics fontMetrics2 = this.f6564e.getFontMetrics();
            this.A = (int) (((this.f6568i >> 1) - (fontMetrics2.top / 2.0f)) - (fontMetrics2.bottom / 2.0f));
        }
    }

    private void i(int i7, int i8) {
        ValueAnimator valueAnimator = this.f6582w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f6582w = null;
        }
        ValueAnimator valueAnimator2 = new ValueAnimator();
        this.f6582w = valueAnimator2;
        valueAnimator2.setIntValues(i7, i8);
        this.f6582w.setDuration(200L);
        this.f6582w.addUpdateListener(new a());
        this.f6582w.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCircleX(int i7) {
        this.f6570k = i7;
        Rect rect = this.f6578s;
        int i8 = this.f6569j;
        rect.set(i7 - i8, 0, i7 + i8, this.f6568i);
        invalidate();
    }

    public int c(float f7) {
        return (int) ((f7 * this.f6584y.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public b getStateChangeListenter() {
        return this.f6583x;
    }

    public int h(float f7) {
        return (int) ((f7 * this.f6584y.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0077  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onDraw(android.graphics.Canvas r7) {
        /*
            r6 = this;
            super.onDraw(r7)
            java.lang.String r0 = "#00000000"
            int r0 = android.graphics.Color.parseColor(r0)
            r7.drawColor(r0)
            android.graphics.Bitmap r0 = r6.f6575p
            r1 = 0
            if (r0 == 0) goto L17
            android.graphics.Paint r2 = r6.f6562c
            r7.drawBitmap(r0, r1, r1, r2)
            goto L22
        L17:
            android.graphics.RectF r0 = r6.f6579t
            int r2 = r6.f6569j
            float r3 = (float) r2
            float r2 = (float) r2
            android.graphics.Paint r4 = r6.f6563d
            r7.drawRoundRect(r0, r3, r2, r4)
        L22:
            java.lang.String r0 = r6.f6576q
            int r2 = r6.f6567h
            int r2 = r2 * 2
            int r2 = r2 / 3
            float r2 = (float) r2
            int r3 = r6.f6577r
            float r3 = (float) r3
            android.text.TextPaint r4 = r6.f6564e
            r7.drawText(r0, r2, r3, r4)
            android.graphics.Bitmap r0 = r6.B
            if (r0 == 0) goto L43
            int r2 = r6.f6585z
            float r2 = (float) r2
            int r3 = r6.A
            float r3 = (float) r3
            android.text.TextPaint r4 = r6.f6565f
            r7.drawBitmap(r0, r2, r3, r4)
            goto L50
        L43:
            java.lang.String r0 = r6.f6581v
            int r2 = r6.f6585z
            float r2 = (float) r2
            int r3 = r6.A
            float r3 = (float) r3
            android.text.TextPaint r4 = r6.f6565f
            r7.drawText(r0, r2, r3, r4)
        L50:
            boolean r0 = r6.C
            if (r0 == 0) goto L9b
            int r0 = r6.f6560a
            r2 = 1
            if (r0 != r2) goto L77
            int r2 = r6.f6570k
            int r3 = r6.f6569j
            int r4 = r3 << 1
            if (r2 < r4) goto L77
            android.graphics.RectF r0 = r6.f6580u
            int r2 = r2 + r3
            float r2 = (float) r2
            int r3 = r6.f6568i
            float r3 = (float) r3
            r0.set(r1, r1, r2, r3)
            android.graphics.RectF r0 = r6.f6580u
            int r1 = r6.f6569j
            float r2 = (float) r1
            float r1 = (float) r1
            android.graphics.Paint r3 = r6.f6563d
            r7.drawRoundRect(r0, r2, r1, r3)
            goto L9b
        L77:
            if (r0 != 0) goto L9b
            int r0 = r6.f6567h
            int r2 = r6.f6570k
            int r3 = r0 - r2
            int r4 = r6.f6569j
            int r5 = r4 << 1
            if (r3 < r5) goto L9b
            android.graphics.RectF r3 = r6.f6580u
            int r2 = r2 - r4
            float r2 = (float) r2
            float r0 = (float) r0
            int r4 = r6.f6568i
            float r4 = (float) r4
            r3.set(r2, r1, r0, r4)
            android.graphics.RectF r0 = r6.f6580u
            int r1 = r6.f6569j
            float r2 = (float) r1
            float r1 = (float) r1
            android.graphics.Paint r3 = r6.f6563d
            r7.drawRoundRect(r0, r2, r1, r3)
        L9b:
            int r0 = r6.f6570k
            float r0 = (float) r0
            int r1 = r6.f6571l
            float r1 = (float) r1
            int r2 = r6.f6569j
            float r2 = (float) r2
            android.graphics.Paint r3 = r6.f6562c
            r7.drawCircle(r0, r1, r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.view.SlideUnlockView.onDraw(android.graphics.Canvas):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r5, int r6) {
        /*
            r4 = this;
            super.onMeasure(r5, r6)
            android.graphics.Bitmap r0 = r4.f6575p
            if (r0 == 0) goto L16
            int r5 = r0.getWidth()
            r4.f6567h = r5
            android.graphics.Bitmap r5 = r4.f6575p
            int r5 = r5.getHeight()
            r4.f6568i = r5
            goto L22
        L16:
            int r5 = r4.e(r5)
            r4.f6567h = r5
            int r5 = r4.d(r6)
            r4.f6568i = r5
        L22:
            int r5 = r4.f6567h
            int r6 = r4.f6568i
            r4.setMeasuredDimension(r5, r6)
            boolean r5 = r4.D
            if (r5 == 0) goto L5b
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "width = "
            r5.append(r6)
            int r6 = r4.f6567h
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "SlideUnlockView"
            android.util.Log.e(r6, r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = "height = "
            r5.append(r0)
            int r0 = r4.f6568i
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            android.util.Log.e(r6, r5)
        L5b:
            int r5 = r4.f6568i
            int r6 = r5 >> 1
            r4.f6569j = r6
            int r0 = r4.f6561b
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L8a
            if (r0 == r1) goto L6d
            r3 = 2
            if (r0 == r3) goto L8a
            goto La6
        L6d:
            int r0 = r4.f6560a
            if (r0 != r1) goto L80
            int r0 = r4.f6567h
            int r1 = r0 - r6
            r4.f6570k = r1
            r4.f6571l = r6
            android.graphics.Rect r1 = r4.f6578s
            int r0 = r0 - r6
            r1.set(r2, r2, r0, r5)
            goto La6
        L80:
            r4.f6570k = r6
            r4.f6571l = r6
            android.graphics.Rect r6 = r4.f6578s
            r6.set(r2, r2, r5, r5)
            goto La6
        L8a:
            int r0 = r4.f6560a
            if (r0 != r1) goto L98
            r4.f6570k = r6
            r4.f6571l = r6
            android.graphics.Rect r6 = r4.f6578s
            r6.set(r2, r2, r5, r5)
            goto La6
        L98:
            int r0 = r4.f6567h
            int r1 = r0 - r6
            r4.f6570k = r1
            r4.f6571l = r6
            android.graphics.Rect r1 = r4.f6578s
            int r0 = r0 - r6
            r1.set(r2, r2, r0, r5)
        La6:
            android.graphics.RectF r5 = r4.f6579t
            int r6 = r4.f6567h
            float r6 = (float) r6
            int r0 = r4.f6568i
            float r0 = (float) r0
            r1 = 0
            r5.set(r1, r1, r6, r0)
            r4.g()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.view.SlideUnlockView.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                this.E = false;
                if (this.f6560a == 1) {
                    if (this.f6570k > (this.f6567h - this.f6569j) - c(10.0f)) {
                        b(1);
                        i(this.f6570k, this.f6567h - this.f6569j);
                    } else {
                        b(0);
                        i(this.f6570k, this.f6569j);
                    }
                } else if (this.f6570k < this.f6569j + c(10.0f)) {
                    b(1);
                    i(this.f6570k, this.f6569j);
                } else {
                    b(0);
                    i(this.f6570k, this.f6567h - this.f6569j);
                }
            } else if (action == 2) {
                if (this.D) {
                    Log.e("SlideUnlockView", "ACTION_MOVE");
                }
                if (this.E) {
                    if (this.D) {
                        Log.e("SlideUnlockView", "正在滑动");
                    }
                    int x7 = (int) motionEvent.getX();
                    int i7 = this.f6569j;
                    if (x7 < i7) {
                        x7 = i7;
                    }
                    int i8 = this.f6567h;
                    if (x7 > i8 - i7) {
                        x7 = i8 - i7;
                    }
                    setCircleX(x7);
                    b(2);
                }
            }
        } else if (this.f6578s.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (this.D) {
                Log.e("SlideUnlockView", "焦点落在圆内");
            }
            this.E = true;
        } else {
            if (this.D) {
                Log.e("SlideUnlockView", "焦点落在圆外");
            }
            this.E = false;
        }
        return true;
    }

    public void setStateChangeListenter(b bVar) {
        this.f6583x = bVar;
    }

    public void setTextString(String str) {
        this.f6576q = str;
        invalidate();
    }

    public SlideUnlockView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlideUnlockView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6560a = 1;
        this.f6561b = 0;
        this.f6569j = 0;
        this.f6570k = 0;
        this.f6571l = 0;
        this.f6576q = "";
        this.f6577r = 0;
        this.f6581v = "";
        this.f6585z = 0;
        this.A = 0;
        this.C = true;
        this.D = false;
        this.E = false;
        this.F = 0;
        this.f6584y = context;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SlideUnlockView);
            this.f6572m = typedArrayObtainStyledAttributes.getColor(0, -1);
            this.f6573n = typedArrayObtainStyledAttributes.getColor(4, -1);
            this.f6574o = typedArrayObtainStyledAttributes.getColor(6, ViewCompat.MEASURED_STATE_MASK);
            this.f6576q = typedArrayObtainStyledAttributes.getString(5);
            this.f6566g = typedArrayObtainStyledAttributes.getDimension(7, h(16.0f));
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0);
            if (resourceId != 0) {
                this.f6575p = BitmapFactory.decodeResource(getResources(), resourceId);
            }
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(2, 0);
            if (resourceId2 != 0) {
                this.B = BitmapFactory.decodeResource(getResources(), resourceId2);
            }
            int integer = typedArrayObtainStyledAttributes.getInteger(8, 0);
            if (integer >= 0 || integer <= 2) {
                this.f6561b = integer;
            }
            int i8 = typedArrayObtainStyledAttributes.getInt(1, 1);
            if (i8 >= 0 || i8 <= 1) {
                this.f6560a = i8;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        f();
    }
}
