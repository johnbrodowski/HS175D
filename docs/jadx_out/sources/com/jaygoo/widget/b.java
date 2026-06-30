package com.jaygoo.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.core.content.ContextCompat;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private boolean A;
    private Bitmap B;
    private Bitmap C;
    private Bitmap D;
    private ValueAnimator E;
    private String F;
    private RangeSeekBar H;
    private String I;
    private DecimalFormat N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6693h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f6694i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6695j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6696k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6697l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6698m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6699n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6700o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6701p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6702q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6703r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6704s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected int f6705t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected int f6706u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected int f6707v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int f6708w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected float f6709x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f6711z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected float f6710y = 0.0f;
    private boolean G = false;
    private Path J = new Path();
    private Rect K = new Rect();
    private Rect L = new Rect();
    private Paint M = new Paint(1);

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            b.this.f6710y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (b.this.H != null) {
                b.this.H.invalidate();
            }
        }
    }

    /* JADX INFO: renamed from: com.jaygoo.widget.b$b, reason: collision with other inner class name */
    class C0049b extends AnimatorListenerAdapter {
        C0049b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            b bVar = b.this;
            bVar.f6710y = 0.0f;
            if (bVar.H != null) {
                b.this.H.invalidate();
            }
        }
    }

    public b(RangeSeekBar rangeSeekBar, AttributeSet attributeSet, boolean z7) {
        this.H = rangeSeekBar;
        this.A = z7;
        m(attributeSet);
        o();
        n();
    }

    private void d(Canvas canvas, String str) {
        int iWidth;
        this.M.setStyle(Paint.Style.FILL);
        this.M.setColor(this.f6695j);
        int iWidth2 = this.K.width() + this.f6696k + this.f6697l;
        int i7 = this.f6688c;
        if (i7 > 0 && i7 >= iWidth2) {
            iWidth2 = i7;
        }
        Rect rect = this.L;
        int i8 = this.f6702q;
        int i9 = (i8 / 2) - (iWidth2 / 2);
        rect.left = i9;
        int i10 = this.f6708w;
        int i11 = this.f6687b;
        int i12 = this.f6689d;
        int i13 = ((i10 - i11) - i8) - i12;
        rect.top = i13;
        rect.right = i9 + iWidth2;
        rect.bottom = i13 + i11;
        if (this.D == null) {
            int i14 = i8 / 2;
            int i15 = (i10 - i8) - i12;
            int i16 = this.f6691f;
            this.J.reset();
            this.J.moveTo(i14, i15);
            float f7 = i15 - i16;
            this.J.lineTo(i14 - i16, f7);
            this.J.lineTo(i16 + i14, f7);
            this.J.close();
            canvas.drawPath(this.J, this.M);
            Rect rect2 = this.L;
            int i17 = rect2.bottom;
            int i18 = this.f6691f;
            rect2.bottom = i17 - i18;
            rect2.top -= i18;
        }
        int iB = d.b(f(), 1.0f);
        int iWidth3 = (((this.L.width() / 2) - ((int) (this.f6704s * this.f6709x))) - this.H.getLineLeft()) + iB;
        int iWidth4 = (((this.L.width() / 2) - ((int) (this.f6704s * (1.0f - this.f6709x)))) - this.H.getLinePaddingRight()) + iB;
        if (iWidth3 > 0) {
            Rect rect3 = this.L;
            rect3.left += iWidth3;
            rect3.right += iWidth3;
        } else if (iWidth4 > 0) {
            Rect rect4 = this.L;
            rect4.left -= iWidth4;
            rect4.right -= iWidth4;
        }
        Bitmap bitmap = this.D;
        if (bitmap != null) {
            d.c(canvas, bitmap, this.L);
        } else if (this.f6694i > 0.0f) {
            RectF rectF = new RectF(this.L);
            float f8 = this.f6694i;
            canvas.drawRoundRect(rectF, f8, f8, this.M);
        } else {
            canvas.drawRect(this.L, this.M);
        }
        int i19 = this.f6696k;
        if (i19 > 0) {
            iWidth = this.L.left + i19;
        } else {
            int i20 = this.f6697l;
            iWidth = i20 > 0 ? (this.L.right - i20) - this.K.width() : ((iWidth2 - this.K.width()) / 2) + this.L.left;
        }
        int iHeight = this.f6698m > 0 ? this.L.top + this.K.height() + this.f6698m : this.f6699n > 0 ? (this.L.bottom - this.K.height()) - this.f6699n : (this.L.bottom - ((this.f6687b - this.K.height()) / 2)) + 1;
        this.M.setColor(this.f6693h);
        canvas.drawText(str, iWidth, iHeight, this.M);
    }

    private void e(Canvas canvas) {
        Bitmap bitmap = this.C;
        if (bitmap != null && !this.G) {
            canvas.drawBitmap(bitmap, 0.0f, this.H.getLineTop() + ((this.H.getProgressHeight() - this.f6702q) / 2), (Paint) null);
            return;
        }
        Bitmap bitmap2 = this.B;
        if (bitmap2 != null) {
            canvas.drawBitmap(bitmap2, 0.0f, this.H.getLineTop() + ((this.H.getProgressHeight() - this.f6702q) / 2), (Paint) null);
        }
    }

    private Context f() {
        return this.H.getContext();
    }

    private Resources j() {
        if (f() != null) {
            return f().getResources();
        }
        return null;
    }

    private void m(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = f().obtainStyledAttributes(attributeSet, R$styleable.RangeSeekBar);
        if (typedArrayObtainStyledAttributes == null) {
            return;
        }
        this.f6689d = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_indicator_margin, 0.0f);
        this.f6690e = typedArrayObtainStyledAttributes.getResourceId(R$styleable.RangeSeekBar_rsb_indicator_drawable, 0);
        this.f6686a = typedArrayObtainStyledAttributes.getInt(R$styleable.RangeSeekBar_rsb_indicator_show_mode, 1);
        this.f6687b = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_indicator_height, 0.0f);
        this.f6688c = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_indicator_width, 0.0f);
        this.f6692g = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_indicator_text_size, d.b(f(), 14.0f));
        this.f6693h = typedArrayObtainStyledAttributes.getColor(R$styleable.RangeSeekBar_rsb_indicator_text_color, -1);
        this.f6695j = typedArrayObtainStyledAttributes.getColor(R$styleable.RangeSeekBar_rsb_indicator_background_color, ContextCompat.getColor(f(), R$color.colorAccent));
        this.f6696k = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_indicator_padding_left, 0.0f);
        this.f6697l = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_indicator_padding_right, 0.0f);
        this.f6698m = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_indicator_padding_top, 0.0f);
        this.f6699n = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_indicator_padding_bottom, 0.0f);
        this.f6691f = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_indicator_arrow_size, 0.0f);
        this.f6700o = typedArrayObtainStyledAttributes.getResourceId(R$styleable.RangeSeekBar_rsb_thumb_drawable, R$drawable.rsb_default_thumb);
        this.f6701p = typedArrayObtainStyledAttributes.getResourceId(R$styleable.RangeSeekBar_rsb_thumb_inactivated_drawable, 0);
        this.f6702q = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_thumb_size, d.b(f(), 26.0f));
        this.f6703r = typedArrayObtainStyledAttributes.getFloat(R$styleable.RangeSeekBar_rsb_thumb_scale_ratio, 1.0f);
        this.f6694i = typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_indicator_radius, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void n() {
        s(this.f6690e);
        x(this.f6700o);
        y(this.f6701p);
    }

    private void o() {
        if (this.f6687b <= 0 && this.f6686a != 1) {
            throw new IllegalArgumentException("if you want to show indicator, the indicatorHeight must > 0");
        }
        if (this.f6691f <= 0) {
            this.f6691f = this.f6702q / 4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0005 A[PHI: r0
  0x0005: PHI (r0v2 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0003, B:6:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void A(float r3) {
        /*
            r2 = this;
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L7
        L5:
            r3 = r0
            goto Le
        L7:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto Le
            goto L5
        Le:
            r2.f6709x = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jaygoo.widget.b.A(float):void");
    }

    protected boolean b(float f7, float f8) {
        int i7 = (int) (this.f6704s * this.f6709x);
        return f7 > ((float) (this.f6705t + i7)) && f7 < ((float) (this.f6706u + i7)) && f8 > ((float) this.f6707v) && f8 < ((float) this.f6708w);
    }

    protected void c(Canvas canvas) {
        int i7 = (int) (this.f6704s * this.f6709x);
        canvas.save();
        canvas.translate(i7, 0.0f);
        c[] rangeSeekBarState = this.H.getRangeSeekBarState();
        String str = this.F;
        if (this.A) {
            if (str == null) {
                DecimalFormat decimalFormat = this.N;
                str = decimalFormat != null ? decimalFormat.format(rangeSeekBarState[0].f6715b) : rangeSeekBarState[0].f6714a;
            }
        } else if (str == null) {
            DecimalFormat decimalFormat2 = this.N;
            str = decimalFormat2 != null ? decimalFormat2.format(rangeSeekBarState[1].f6715b) : rangeSeekBarState[1].f6714a;
        }
        String str2 = this.I;
        if (str2 != null) {
            str = String.format(str2, str);
        }
        this.M.setTextSize(this.f6692g);
        this.M.getTextBounds(str, 0, str.length(), this.K);
        canvas.translate(this.f6705t, 0.0f);
        if (this.f6686a == 3) {
            w(true);
        }
        if (this.f6711z) {
            d(canvas, str);
        }
        e(canvas);
        canvas.restore();
    }

    public int g() {
        return this.f6691f;
    }

    public int h() {
        return this.f6687b;
    }

    public int i() {
        return this.f6686a;
    }

    public float k() {
        return this.f6703r;
    }

    public int l() {
        return this.f6702q;
    }

    public void p() {
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f6710y, 0.0f);
        this.E = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new a());
        this.E.addListener(new C0049b());
        this.E.start();
    }

    protected void q(int i7, int i8, int i9) {
        o();
        n();
        int i10 = this.f6702q;
        this.f6705t = i7 - (i10 / 2);
        this.f6706u = i7 + (i10 / 2);
        this.f6707v = i8 - (i10 / 2);
        this.f6708w = i8 + (i10 / 2);
        this.f6704s = i9;
    }

    protected void r(boolean z7) {
        this.G = z7;
    }

    public void s(int i7) {
        if (i7 != 0) {
            this.f6690e = i7;
            this.D = BitmapFactory.decodeResource(j(), i7);
        }
    }

    public void t(String str) {
        this.F = str;
    }

    public void u(String str) {
        this.N = new DecimalFormat(str);
    }

    public void v(String str) {
        this.I = str;
    }

    protected void w(boolean z7) {
        int i7 = this.f6686a;
        if (i7 == 0) {
            this.f6711z = z7;
            return;
        }
        if (i7 == 1) {
            this.f6711z = false;
        } else if (i7 == 2 || i7 == 3) {
            this.f6711z = true;
        }
    }

    public void x(int i7) {
        if (i7 == 0 || j() == null) {
            return;
        }
        this.f6700o = i7;
        this.B = d.d(this.f6702q, j().getDrawable(i7));
    }

    public void y(int i7) {
        if (i7 == 0 || j() == null) {
            return;
        }
        this.f6701p = i7;
        this.C = d.d(this.f6702q, j().getDrawable(i7));
    }

    public void z(int i7) {
        this.f6702q = i7;
    }
}
