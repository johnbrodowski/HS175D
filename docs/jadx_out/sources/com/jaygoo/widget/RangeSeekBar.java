package com.jaygoo.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;

/* JADX INFO: loaded from: classes.dex */
public class RangeSeekBar extends View {
    private boolean A;
    private boolean B;
    private Paint C;
    private RectF D;
    private RectF E;
    private b F;
    private b G;
    private b H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence[] f6662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f6663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6664k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6665l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6666m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f6667n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6668o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f6669p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6670q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6671r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected int f6672s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected int f6673t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected int f6674u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected int f6675v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f6676w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6677x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f6678y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f6679z;

    public RangeSeekBar(Context context) {
        this(context, null);
    }

    private void a(boolean z7) {
        b bVar;
        if (!z7 || (bVar = this.H) == null) {
            b bVar2 = this.F;
            if (bVar2 != null) {
                bVar2.r(false);
            }
            b bVar3 = this.G;
            if (bVar3 != null) {
                bVar3.r(false);
                return;
            }
            return;
        }
        b bVar4 = this.F;
        boolean z8 = bVar == bVar4;
        if (bVar4 != null) {
            bVar4.r(z8);
        }
        b bVar5 = this.G;
        if (bVar5 != null) {
            bVar5.r(!z8);
        }
    }

    private void d(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.RangeSeekBar);
        this.f6654a = typedArrayObtainStyledAttributes.getInt(R$styleable.RangeSeekBar_rsb_mode, 2);
        this.f6669p = typedArrayObtainStyledAttributes.getFloat(R$styleable.RangeSeekBar_rsb_min, 0.0f);
        this.f6670q = typedArrayObtainStyledAttributes.getFloat(R$styleable.RangeSeekBar_rsb_max, 100.0f);
        this.f6667n = typedArrayObtainStyledAttributes.getFloat(R$styleable.RangeSeekBar_rsb_range_interval, 0.0f);
        this.f6664k = typedArrayObtainStyledAttributes.getColor(R$styleable.RangeSeekBar_rsb_progress_color, -11806366);
        this.f6663j = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_progress_radius, -1.0f);
        this.f6665l = typedArrayObtainStyledAttributes.getColor(R$styleable.RangeSeekBar_rsb_progress_default_color, -2631721);
        this.f6666m = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_progress_height, d.b(getContext(), 2.0f));
        this.f6655b = typedArrayObtainStyledAttributes.getInt(R$styleable.RangeSeekBar_rsb_tick_mark_mode, 0);
        this.f6659f = typedArrayObtainStyledAttributes.getInt(R$styleable.RangeSeekBar_rsb_tick_mark_gravity, 1);
        this.f6656c = typedArrayObtainStyledAttributes.getInt(R$styleable.RangeSeekBar_rsb_tick_mark_number, 1);
        this.f6662i = typedArrayObtainStyledAttributes.getTextArray(R$styleable.RangeSeekBar_rsb_tick_mark_text_array);
        this.f6657d = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_tick_mark_text_margin, d.b(getContext(), 7.0f));
        this.f6658e = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.RangeSeekBar_rsb_tick_mark_text_size, d.b(getContext(), 12.0f));
        int i7 = R$styleable.RangeSeekBar_rsb_tick_mark_text_color;
        this.f6660g = typedArrayObtainStyledAttributes.getColor(i7, this.f6665l);
        this.f6661h = typedArrayObtainStyledAttributes.getColor(i7, this.f6664k);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void e() {
        this.C.setStyle(Paint.Style.FILL);
        this.C.setColor(this.f6665l);
        this.C.setTextSize(this.f6658e);
    }

    private void f() {
        if (this.G == null) {
            this.f6672s = (int) (((this.F.h() + this.F.g()) + ((this.F.l() * this.F.k()) / 2.0f)) - (this.f6666m / 2));
        } else {
            this.f6672s = (int) (Math.max((this.F.h() + this.F.g()) + ((this.F.l() * this.F.k()) / 2.0f), (this.G.h() + this.G.g()) + (this.G.l() / 2)) - (this.f6666m / 2));
        }
        this.f6673t = this.f6672s + this.f6666m;
        if (this.f6663j < 0.0f) {
            this.f6663j = (int) ((getLineBottom() - getLineTop()) * 0.45f);
        }
    }

    private void g() {
        b bVar = this.H;
        if (bVar == null || bVar.k() <= 1.0f || !this.B) {
            return;
        }
        this.B = false;
        this.H.z((int) (r0.l() / this.H.k()));
        this.H.q(getLineLeft(), getLineBottom(), this.f6671r);
    }

    private void h() {
        b bVar = this.H;
        if (bVar == null || bVar.k() <= 1.0f || this.B) {
            return;
        }
        this.B = true;
        this.H.z((int) (r0.l() * this.H.k()));
        this.H.q(getLineLeft(), getLineBottom(), this.f6671r);
    }

    protected float b(MotionEvent motionEvent) {
        return motionEvent.getX();
    }

    protected float c(MotionEvent motionEvent) {
        return motionEvent.getY();
    }

    public b getLeftSeekBar() {
        return this.F;
    }

    public int getLineBottom() {
        return this.f6673t;
    }

    public int getLineLeft() {
        return this.f6674u;
    }

    public int getLinePaddingRight() {
        return this.f6676w;
    }

    public int getLineRight() {
        return this.f6675v;
    }

    public int getLineTop() {
        return this.f6672s;
    }

    public int getLineWidth() {
        return this.f6671r;
    }

    public float getMaxProgress() {
        return this.f6670q;
    }

    public float getMinProgress() {
        return this.f6669p;
    }

    public int getProgressColor() {
        return this.f6664k;
    }

    public int getProgressDefaultColor() {
        return this.f6665l;
    }

    public int getProgressHeight() {
        return this.f6666m;
    }

    public float getProgressRadius() {
        return this.f6663j;
    }

    public float getRangeInterval() {
        return this.f6667n;
    }

    public c[] getRangeSeekBarState() {
        float f7 = this.f6670q - this.f6669p;
        c cVar = new c();
        cVar.f6715b = this.f6669p + (f7 * this.F.f6709x);
        if (this.f6656c > 1) {
            int iFloor = (int) Math.floor(r3 * r2);
            CharSequence[] charSequenceArr = this.f6662i;
            if (charSequenceArr != null && iFloor >= 0 && iFloor < charSequenceArr.length) {
                cVar.f6714a = charSequenceArr[iFloor].toString();
            }
            if (iFloor == 0) {
                cVar.f6716c = true;
            } else if (iFloor == this.f6656c) {
                cVar.f6717d = true;
            }
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(cVar.f6715b);
            cVar.f6714a = stringBuffer.toString();
            if (d.a(this.F.f6709x, 0.0f) == 0) {
                cVar.f6716c = true;
            } else if (d.a(this.F.f6709x, 1.0f) == 0) {
                cVar.f6717d = true;
            }
        }
        c cVar2 = new c();
        b bVar = this.G;
        if (bVar != null) {
            cVar2.f6715b = this.f6669p + (f7 * bVar.f6709x);
            if (this.f6656c > 1) {
                int iFloor2 = (int) Math.floor(r3 * r0);
                CharSequence[] charSequenceArr2 = this.f6662i;
                if (charSequenceArr2 != null && iFloor2 >= 0 && iFloor2 < charSequenceArr2.length) {
                    cVar2.f6714a = charSequenceArr2[iFloor2].toString();
                }
                if (iFloor2 == 0) {
                    cVar2.f6716c = true;
                } else if (iFloor2 == this.f6656c) {
                    cVar2.f6717d = true;
                }
            } else {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(cVar2.f6715b);
                cVar2.f6714a = stringBuffer2.toString();
                if (d.a(this.G.f6709x, 0.0f) == 0) {
                    cVar2.f6716c = true;
                } else if (d.a(this.G.f6709x, 1.0f) == 0) {
                    cVar2.f6717d = true;
                }
            }
        }
        return new c[]{cVar, cVar2};
    }

    public b getRightSeekBar() {
        return this.G;
    }

    public int getSeekBarMode() {
        return this.f6654a;
    }

    public int getTickMarkGravity() {
        return this.f6659f;
    }

    public int getTickMarkInRangeTextColor() {
        return this.f6661h;
    }

    public int getTickMarkMode() {
        return this.f6655b;
    }

    public int getTickMarkNumber() {
        return this.f6656c;
    }

    public CharSequence[] getTickMarkTextArray() {
        return this.f6662i;
    }

    public int getTickMarkTextColor() {
        return this.f6660g;
    }

    public int getTickMarkTextMargin() {
        return this.f6657d;
    }

    public int getTickMarkTextSize() {
        return this.f6658e;
    }

    public void i(float f7, float f8, float f9, int i7) {
        if (f8 <= f7) {
            throw new IllegalArgumentException("setRange() max must be greater than min ! #max:" + f8 + " #min:" + f7);
        }
        if (f9 < 0.0f) {
            throw new IllegalArgumentException("setRange() interval must be greater than zero ! #interval:" + f9);
        }
        float f10 = f8 - f7;
        if (f9 >= f10) {
            throw new IllegalArgumentException("setRange() interval must be less than (max - min) ! #interval:" + f9 + " #max - min:" + f10);
        }
        if (i7 < 1) {
            throw new IllegalArgumentException("setRange() tickMarkNumber must be greater than 1 ! #tickMarkNumber:" + i7);
        }
        this.f6670q = f8;
        this.f6669p = f7;
        this.f6656c = i7;
        float f11 = 1.0f / i7;
        this.f6678y = f11;
        this.f6667n = f9;
        float f12 = f9 / f10;
        this.f6679z = f12;
        int i8 = (int) ((f12 / f11) + (f12 % f11 != 0.0f ? 1 : 0));
        this.f6668o = i8;
        if (i7 > 1) {
            b bVar = this.G;
            if (bVar != null) {
                b bVar2 = this.F;
                float f13 = bVar2.f6709x;
                if ((i8 * f11) + f13 > 1.0f || (i8 * f11) + f13 <= bVar.f6709x) {
                    float f14 = bVar.f6709x;
                    if (f14 - (i8 * f11) >= 0.0f && f14 - (i8 * f11) < f13) {
                        bVar2.f6709x = f14 - (f11 * i8);
                    }
                } else {
                    bVar.f6709x = f13 + (f11 * i8);
                }
            } else if (1.0f - (i8 * f11) >= 0.0f) {
                float f15 = 1.0f - (i8 * f11);
                b bVar3 = this.F;
                if (f15 < bVar3.f6709x) {
                    bVar3.f6709x = 1.0f - (f11 * i8);
                }
            }
        } else {
            b bVar4 = this.G;
            if (bVar4 != null) {
                b bVar5 = this.F;
                float f16 = bVar5.f6709x;
                if (f16 + f12 > 1.0f || f16 + f12 <= bVar4.f6709x) {
                    float f17 = bVar4.f6709x;
                    if (f17 - f12 >= 0.0f && f17 - f12 < f16) {
                        bVar5.f6709x = f17 - f12;
                    }
                } else {
                    bVar4.f6709x = f16 + f12;
                }
            } else if (1.0f - f12 >= 0.0f) {
                float f18 = 1.0f - f12;
                b bVar6 = this.F;
                if (f18 < bVar6.f6709x) {
                    bVar6.f6709x = 1.0f - f12;
                }
            }
        }
        invalidate();
    }

    public void j(float f7, float f8) {
        float fMin = Math.min(f7, f8);
        float fMax = Math.max(fMin, f8);
        float f9 = fMax - fMin;
        float f10 = this.f6667n;
        if (f9 < f10) {
            fMin = fMax - f10;
        }
        float f11 = this.f6669p;
        if (fMin < f11) {
            throw new IllegalArgumentException("setValue() min < (preset min - offsetValue) . #min:" + fMin + " #preset min:" + fMax);
        }
        float f12 = this.f6670q;
        if (fMax > f12) {
            throw new IllegalArgumentException("setValue() max > (preset max - offsetValue) . #max:" + fMax + " #preset max:" + fMax);
        }
        float f13 = f12 - f11;
        int i7 = this.f6656c;
        if (i7 > 1) {
            int i8 = (int) (f13 / i7);
            if (((int) Math.abs(fMin - f11)) % i8 != 0 || ((int) Math.abs(fMax - this.f6669p)) % i8 != 0) {
                throw new IllegalArgumentException("The current value must be at the equal point");
            }
            this.F.f6709x = Math.abs(fMin - this.f6669p) / f13;
            b bVar = this.G;
            if (bVar != null) {
                bVar.f6709x = Math.abs(fMax - this.f6669p) / f13;
            }
        } else {
            this.F.f6709x = Math.abs(fMin - f11) / f13;
            b bVar2 = this.G;
            if (bVar2 != null) {
                bVar2.f6709x = Math.abs(fMax - this.f6669p) / f13;
            }
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float fMeasureText;
        super.onDraw(canvas);
        CharSequence[] charSequenceArr = this.f6662i;
        if (charSequenceArr != null) {
            int length = this.f6671r / (charSequenceArr.length - 1);
            int i7 = 0;
            while (true) {
                CharSequence[] charSequenceArr2 = this.f6662i;
                if (i7 >= charSequenceArr2.length) {
                    break;
                }
                String string = charSequenceArr2[i7].toString();
                this.C.setColor(this.f6660g);
                if (this.f6655b == 1) {
                    int i8 = this.f6659f;
                    fMeasureText = i8 == 2 ? (getLineLeft() + (i7 * length)) - this.C.measureText(string) : i8 == 1 ? (getLineLeft() + (i7 * length)) - (this.C.measureText(string) / 2.0f) : getLineLeft() + (i7 * length);
                } else {
                    float f7 = Float.parseFloat(string);
                    c[] rangeSeekBarState = getRangeSeekBarState();
                    if (d.a(f7, rangeSeekBarState[0].f6715b) != -1 && d.a(f7, rangeSeekBarState[1].f6715b) != 1 && this.f6654a == 2) {
                        this.C.setColor(this.f6661h);
                    }
                    float lineLeft = getLineLeft();
                    float f8 = this.f6671r;
                    float f9 = this.f6669p;
                    fMeasureText = (lineLeft + ((f8 * (f7 - f9)) / (this.f6670q - f9))) - (this.C.measureText(string) / 2.0f);
                }
                canvas.drawText(string, fMeasureText, getLineTop() - this.f6657d, this.C);
                i7++;
            }
        }
        this.C.setColor(this.f6665l);
        RectF rectF = this.D;
        float f10 = this.f6663j;
        canvas.drawRoundRect(rectF, f10, f10, this.C);
        this.C.setColor(this.f6664k);
        if (this.f6654a == 2) {
            this.E.top = getLineTop();
            RectF rectF2 = this.E;
            b bVar = this.F;
            rectF2.left = bVar.f6705t + (bVar.l() / 2) + (this.f6671r * this.F.f6709x);
            RectF rectF3 = this.E;
            b bVar2 = this.G;
            rectF3.right = bVar2.f6705t + (bVar2.l() / 2) + (this.f6671r * this.G.f6709x);
            this.E.bottom = getLineBottom();
            RectF rectF4 = this.E;
            float f11 = this.f6663j;
            canvas.drawRoundRect(rectF4, f11, f11, this.C);
        } else {
            this.E.top = getLineTop();
            RectF rectF5 = this.E;
            b bVar3 = this.F;
            rectF5.left = bVar3.f6705t + (bVar3.l() / 2);
            RectF rectF6 = this.E;
            b bVar4 = this.F;
            rectF6.right = bVar4.f6705t + (bVar4.l() / 2) + (this.f6671r * this.F.f6709x);
            this.E.bottom = getLineBottom();
            RectF rectF7 = this.E;
            float f12 = this.f6663j;
            canvas.drawRoundRect(rectF7, f12, f12, this.C);
        }
        if (this.F.i() == 3) {
            this.F.w(true);
        }
        this.F.c(canvas);
        b bVar5 = this.G;
        if (bVar5 != null) {
            if (bVar5.i() == 3) {
                this.G.w(true);
            }
            this.G.c(canvas);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        int size = View.MeasureSpec.getSize(i8);
        int mode = View.MeasureSpec.getMode(i8);
        int lineTop = (getLineTop() * 2) + this.f6666m;
        super.onMeasure(i7, mode == 1073741824 ? View.MeasureSpec.makeMeasureSpec(size, BasicMeasure.EXACTLY) : mode == Integer.MIN_VALUE ? View.MeasureSpec.makeMeasureSpec(lineTop, Integer.MIN_VALUE) : View.MeasureSpec.makeMeasureSpec(lineTop, BasicMeasure.EXACTLY));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        i(savedState.f6680a, savedState.f6681b, savedState.f6682c, savedState.f6683d);
        j(savedState.f6684e, savedState.f6685f);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f6680a = this.f6669p;
        savedState.f6681b = this.f6670q;
        savedState.f6682c = this.f6667n;
        savedState.f6683d = this.f6656c;
        c[] rangeSeekBarState = getRangeSeekBarState();
        savedState.f6684e = rangeSeekBarState[0].f6715b;
        savedState.f6685f = rangeSeekBarState[1].f6715b;
        return savedState;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        int iL = (this.F.l() / 2) + getPaddingLeft();
        this.f6674u = iL;
        int paddingRight = (i7 - iL) - getPaddingRight();
        this.f6675v = paddingRight;
        this.f6671r = paddingRight - this.f6674u;
        this.f6676w = i7 - paddingRight;
        this.D.set(getLineLeft(), getLineTop(), getLineRight(), getLineBottom());
        this.F.q(getLineLeft(), getLineBottom(), this.f6671r);
        b bVar = this.G;
        if (bVar != null) {
            bVar.q(getLineLeft(), getLineBottom(), this.f6671r);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 602
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jaygoo.widget.RangeSeekBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void setEnabled(boolean z7) {
        super.setEnabled(z7);
        this.A = z7;
    }

    public void setIndicatorText(String str) {
        b bVar = this.F;
        if (bVar != null) {
            bVar.t(str);
        }
        b bVar2 = this.G;
        if (bVar2 != null) {
            bVar2.t(str);
        }
    }

    public void setIndicatorTextDecimalFormat(String str) {
        b bVar = this.F;
        if (bVar != null) {
            bVar.u(str);
        }
        b bVar2 = this.G;
        if (bVar2 != null) {
            bVar2.u(str);
        }
    }

    public void setIndicatorTextStringFormat(String str) {
        b bVar = this.F;
        if (bVar != null) {
            bVar.v(str);
        }
        b bVar2 = this.G;
        if (bVar2 != null) {
            bVar2.v(str);
        }
    }

    public void setLineBottom(int i7) {
        this.f6673t = i7;
    }

    public void setLineLeft(int i7) {
        this.f6674u = i7;
    }

    public void setLineRight(int i7) {
        this.f6675v = i7;
    }

    public void setLineTop(int i7) {
        this.f6672s = i7;
    }

    public void setLineWidth(int i7) {
        this.f6671r = i7;
    }

    public void setOnRangeChangedListener(a aVar) {
    }

    public void setProgressColor(int i7) {
        this.f6664k = i7;
    }

    public void setProgressDefaultColor(int i7) {
        this.f6665l = i7;
    }

    public void setProgressHeight(int i7) {
        this.f6666m = i7;
    }

    public void setProgressRadius(float f7) {
        this.f6663j = f7;
    }

    public void setRangeInterval(float f7) {
        this.f6667n = f7;
    }

    public void setSeekBarMode(int i7) {
        this.f6654a = i7;
    }

    public void setTickMarkGravity(int i7) {
        this.f6659f = i7;
    }

    public void setTickMarkInRangeTextColor(int i7) {
        this.f6661h = i7;
    }

    public void setTickMarkMode(int i7) {
        this.f6655b = i7;
    }

    public void setTickMarkNumber(int i7) {
        this.f6656c = i7;
    }

    public void setTickMarkTextArray(CharSequence[] charSequenceArr) {
        this.f6662i = charSequenceArr;
    }

    public void setTickMarkTextColor(int i7) {
        this.f6660g = i7;
    }

    public void setTickMarkTextMargin(int i7) {
        this.f6657d = i7;
    }

    public void setTickMarkTextSize(int i7) {
        this.f6658e = i7;
    }

    public void setTypeface(Typeface typeface) {
        this.C.setTypeface(typeface);
    }

    public void setValue(float f7) {
        j(f7, this.f6670q);
    }

    public RangeSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6656c = 1;
        this.A = true;
        this.B = false;
        this.C = new Paint();
        this.D = new RectF();
        this.E = new RectF();
        d(attributeSet);
        e();
        if (this.f6654a == 2) {
            this.F = new b(this, attributeSet, true);
            this.G = new b(this, attributeSet, false);
        } else {
            this.F = new b(this, attributeSet, true);
            this.G = null;
        }
        i(this.f6669p, this.f6670q, this.f6667n, this.f6656c);
        f();
    }
}
