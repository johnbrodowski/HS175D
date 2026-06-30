package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.internal.view.SupportMenu;
import androidx.core.text.BidiFormatter;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.j;
import com.google.android.material.internal.m;
import com.google.android.material.internal.q;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import s2.c;
import s2.d;
import t2.b;
import v2.h;

/* JADX INFO: loaded from: classes.dex */
public class a extends h implements TintAwareDrawable, Drawable.Callback, j.b {
    private static final int[] I0 = {R.attr.state_enabled};
    private static final ShapeDrawable J0 = new ShapeDrawable(new OvalShape());
    private float A;
    private int[] A0;
    private float B;
    private boolean B0;
    private ColorStateList C;
    private ColorStateList C0;
    private float D;
    private WeakReference D0;
    private ColorStateList E;
    private TextUtils.TruncateAt E0;
    private CharSequence F;
    private boolean F0;
    private boolean G;
    private int G0;
    private Drawable H;
    private boolean H0;
    private ColorStateList I;
    private float J;
    private boolean K;
    private boolean L;
    private Drawable M;
    private Drawable N;
    private ColorStateList O;
    private float P;
    private CharSequence Q;
    private boolean R;
    private boolean S;
    private Drawable T;
    private ColorStateList U;
    private j2.h V;
    private j2.h W;
    private float X;
    private float Y;
    private float Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f1799a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f1800b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private float f1801c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f1802d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private float f1803e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final Context f1804f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final Paint f1805g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final Paint f1806h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final Paint.FontMetrics f1807i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final RectF f1808j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final PointF f1809k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final Path f1810l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final j f1811m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private int f1812n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private int f1813o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f1814p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private int f1815q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private int f1816r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f1817s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private boolean f1818t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private int f1819u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private int f1820v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private ColorFilter f1821w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private PorterDuffColorFilter f1822x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ColorStateList f1823y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private ColorStateList f1824y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private ColorStateList f1825z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private PorterDuff.Mode f1826z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    public interface InterfaceC0019a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.B = -1.0f;
        this.f1805g0 = new Paint(1);
        this.f1807i0 = new Paint.FontMetrics();
        this.f1808j0 = new RectF();
        this.f1809k0 = new PointF();
        this.f1810l0 = new Path();
        this.f1820v0 = 255;
        this.f1826z0 = PorterDuff.Mode.SRC_IN;
        this.D0 = new WeakReference(null);
        P(context);
        this.f1804f0 = context;
        j jVar = new j(this);
        this.f1811m0 = jVar;
        this.F = "";
        jVar.e().density = context.getResources().getDisplayMetrics().density;
        this.f1806h0 = null;
        int[] iArr = I0;
        setState(iArr);
        q2(iArr);
        this.F0 = true;
        if (b.f10763a) {
            J0.setTint(-1);
        }
    }

    public static a A0(Context context, AttributeSet attributeSet, int i7, int i8) {
        a aVar = new a(context, attributeSet, i7, i8);
        aVar.z1(attributeSet, i7, i8);
        return aVar;
    }

    private void B0(Canvas canvas, Rect rect) {
        if (R2()) {
            q0(rect, this.f1808j0);
            RectF rectF = this.f1808j0;
            float f7 = rectF.left;
            float f8 = rectF.top;
            canvas.translate(f7, f8);
            this.T.setBounds(0, 0, (int) this.f1808j0.width(), (int) this.f1808j0.height());
            this.T.draw(canvas);
            canvas.translate(-f7, -f8);
        }
    }

    private boolean B1(int[] iArr, int[] iArr2) {
        boolean z7;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f1823y;
        int iL = l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f1812n0) : 0);
        boolean state = true;
        if (this.f1812n0 != iL) {
            this.f1812n0 = iL;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f1825z;
        int iL2 = l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f1813o0) : 0);
        if (this.f1813o0 != iL2) {
            this.f1813o0 = iL2;
            zOnStateChange = true;
        }
        int iG = l2.a.g(iL, iL2);
        if ((this.f1814p0 != iG) | (x() == null)) {
            this.f1814p0 = iG;
            a0(ColorStateList.valueOf(iG));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.C;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f1815q0) : 0;
        if (this.f1815q0 != colorForState) {
            this.f1815q0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.C0 == null || !b.e(iArr)) ? 0 : this.C0.getColorForState(iArr, this.f1816r0);
        if (this.f1816r0 != colorForState2) {
            this.f1816r0 = colorForState2;
            if (this.B0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f1811m0.d() == null || this.f1811m0.d().f10491a == null) ? 0 : this.f1811m0.d().f10491a.getColorForState(iArr, this.f1817s0);
        if (this.f1817s0 != colorForState3) {
            this.f1817s0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z8 = s1(getState(), R.attr.state_checked) && this.R;
        if (this.f1818t0 == z8 || this.T == null) {
            z7 = false;
        } else {
            float fR0 = r0();
            this.f1818t0 = z8;
            if (fR0 != r0()) {
                zOnStateChange = true;
                z7 = true;
            } else {
                z7 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.f1824y0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f1819u0) : 0;
        if (this.f1819u0 != colorForState4) {
            this.f1819u0 = colorForState4;
            this.f1822x0 = n2.a.b(this, this.f1824y0, this.f1826z0);
        } else {
            state = zOnStateChange;
        }
        if (x1(this.H)) {
            state |= this.H.setState(iArr);
        }
        if (x1(this.T)) {
            state |= this.T.setState(iArr);
        }
        if (x1(this.M)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.M.setState(iArr3);
        }
        if (b.f10763a && x1(this.N)) {
            state |= this.N.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z7) {
            A1();
        }
        return state;
    }

    private void C0(Canvas canvas, Rect rect) {
        if (this.H0) {
            return;
        }
        this.f1805g0.setColor(this.f1813o0);
        this.f1805g0.setStyle(Paint.Style.FILL);
        this.f1805g0.setColorFilter(q1());
        this.f1808j0.set(rect);
        canvas.drawRoundRect(this.f1808j0, N0(), N0(), this.f1805g0);
    }

    private void D0(Canvas canvas, Rect rect) {
        if (S2()) {
            q0(rect, this.f1808j0);
            RectF rectF = this.f1808j0;
            float f7 = rectF.left;
            float f8 = rectF.top;
            canvas.translate(f7, f8);
            this.H.setBounds(0, 0, (int) this.f1808j0.width(), (int) this.f1808j0.height());
            this.H.draw(canvas);
            canvas.translate(-f7, -f8);
        }
    }

    private void E0(Canvas canvas, Rect rect) {
        if (this.D <= 0.0f || this.H0) {
            return;
        }
        this.f1805g0.setColor(this.f1815q0);
        this.f1805g0.setStyle(Paint.Style.STROKE);
        if (!this.H0) {
            this.f1805g0.setColorFilter(q1());
        }
        RectF rectF = this.f1808j0;
        float f7 = rect.left;
        float f8 = this.D;
        rectF.set(f7 + (f8 / 2.0f), rect.top + (f8 / 2.0f), rect.right - (f8 / 2.0f), rect.bottom - (f8 / 2.0f));
        float f9 = this.B - (this.D / 2.0f);
        canvas.drawRoundRect(this.f1808j0, f9, f9, this.f1805g0);
    }

    private void F0(Canvas canvas, Rect rect) {
        if (this.H0) {
            return;
        }
        this.f1805g0.setColor(this.f1812n0);
        this.f1805g0.setStyle(Paint.Style.FILL);
        this.f1808j0.set(rect);
        canvas.drawRoundRect(this.f1808j0, N0(), N0(), this.f1805g0);
    }

    private void G0(Canvas canvas, Rect rect) {
        if (T2()) {
            t0(rect, this.f1808j0);
            RectF rectF = this.f1808j0;
            float f7 = rectF.left;
            float f8 = rectF.top;
            canvas.translate(f7, f8);
            this.M.setBounds(0, 0, (int) this.f1808j0.width(), (int) this.f1808j0.height());
            if (b.f10763a) {
                this.N.setBounds(this.M.getBounds());
                this.N.jumpToCurrentState();
                this.N.draw(canvas);
            } else {
                this.M.draw(canvas);
            }
            canvas.translate(-f7, -f8);
        }
    }

    private void H0(Canvas canvas, Rect rect) {
        this.f1805g0.setColor(this.f1816r0);
        this.f1805g0.setStyle(Paint.Style.FILL);
        this.f1808j0.set(rect);
        if (!this.H0) {
            canvas.drawRoundRect(this.f1808j0, N0(), N0(), this.f1805g0);
        } else {
            h(new RectF(rect), this.f1810l0);
            super.p(canvas, this.f1805g0, this.f1810l0, u());
        }
    }

    private void I0(Canvas canvas, Rect rect) {
        Paint paint = this.f1806h0;
        if (paint != null) {
            paint.setColor(ColorUtils.setAlphaComponent(ViewCompat.MEASURED_STATE_MASK, 127));
            canvas.drawRect(rect, this.f1806h0);
            if (S2() || R2()) {
                q0(rect, this.f1808j0);
                canvas.drawRect(this.f1808j0, this.f1806h0);
            }
            if (this.F != null) {
                canvas.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f1806h0);
            }
            if (T2()) {
                t0(rect, this.f1808j0);
                canvas.drawRect(this.f1808j0, this.f1806h0);
            }
            this.f1806h0.setColor(ColorUtils.setAlphaComponent(SupportMenu.CATEGORY_MASK, 127));
            s0(rect, this.f1808j0);
            canvas.drawRect(this.f1808j0, this.f1806h0);
            this.f1806h0.setColor(ColorUtils.setAlphaComponent(-16711936, 127));
            u0(rect, this.f1808j0);
            canvas.drawRect(this.f1808j0, this.f1806h0);
        }
    }

    private void J0(Canvas canvas, Rect rect) {
        if (this.F != null) {
            Paint.Align alignY0 = y0(rect, this.f1809k0);
            w0(rect, this.f1808j0);
            if (this.f1811m0.d() != null) {
                this.f1811m0.e().drawableState = getState();
                this.f1811m0.j(this.f1804f0);
            }
            this.f1811m0.e().setTextAlign(alignY0);
            int iSave = 0;
            boolean z7 = Math.round(this.f1811m0.f(m1().toString())) > Math.round(this.f1808j0.width());
            if (z7) {
                iSave = canvas.save();
                canvas.clipRect(this.f1808j0);
            }
            CharSequence charSequenceEllipsize = this.F;
            if (z7 && this.E0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f1811m0.e(), this.f1808j0.width(), this.E0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f1809k0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f1811m0.e());
            if (z7) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    private boolean R2() {
        return this.S && this.T != null && this.f1818t0;
    }

    private boolean S2() {
        return this.G && this.H != null;
    }

    private boolean T2() {
        return this.L && this.M != null;
    }

    private void U2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void V2() {
        this.C0 = this.B0 ? b.d(this.E) : null;
    }

    private void W2() {
        this.N = new RippleDrawable(b.d(k1()), this.M, J0);
    }

    private float e1() {
        Drawable drawable = this.f1818t0 ? this.T : this.H;
        float fCeil = this.J;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(q.c(this.f1804f0, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    private float f1() {
        Drawable drawable = this.f1818t0 ? this.T : this.H;
        float f7 = this.J;
        return (f7 > 0.0f || drawable == null) ? f7 : drawable.getIntrinsicWidth();
    }

    private void g2(ColorStateList colorStateList) {
        if (this.f1823y != colorStateList) {
            this.f1823y = colorStateList;
            onStateChange(getState());
        }
    }

    private void p0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        DrawableCompat.setLayoutDirection(drawable, DrawableCompat.getLayoutDirection(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.M) {
            if (drawable.isStateful()) {
                drawable.setState(b1());
            }
            DrawableCompat.setTintList(drawable, this.O);
            return;
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
        Drawable drawable2 = this.H;
        if (drawable == drawable2 && this.K) {
            DrawableCompat.setTintList(drawable2, this.I);
        }
    }

    private void q0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (S2() || R2()) {
            float f7 = this.X + this.Y;
            float fF1 = f1();
            if (DrawableCompat.getLayoutDirection(this) == 0) {
                float f8 = rect.left + f7;
                rectF.left = f8;
                rectF.right = f8 + fF1;
            } else {
                float f9 = rect.right - f7;
                rectF.right = f9;
                rectF.left = f9 - fF1;
            }
            float fE1 = e1();
            float fExactCenterY = rect.exactCenterY() - (fE1 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fE1;
        }
    }

    private ColorFilter q1() {
        ColorFilter colorFilter = this.f1821w0;
        return colorFilter != null ? colorFilter : this.f1822x0;
    }

    private void s0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (T2()) {
            float f7 = this.f1803e0 + this.f1802d0 + this.P + this.f1801c0 + this.f1800b0;
            if (DrawableCompat.getLayoutDirection(this) == 0) {
                rectF.right = rect.right - f7;
            } else {
                rectF.left = rect.left + f7;
            }
        }
    }

    private static boolean s1(int[] iArr, int i7) {
        if (iArr == null) {
            return false;
        }
        for (int i8 : iArr) {
            if (i8 == i7) {
                return true;
            }
        }
        return false;
    }

    private void t0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (T2()) {
            float f7 = this.f1803e0 + this.f1802d0;
            if (DrawableCompat.getLayoutDirection(this) == 0) {
                float f8 = rect.right - f7;
                rectF.right = f8;
                rectF.left = f8 - this.P;
            } else {
                float f9 = rect.left + f7;
                rectF.left = f9;
                rectF.right = f9 + this.P;
            }
            float fExactCenterY = rect.exactCenterY();
            float f10 = this.P;
            float f11 = fExactCenterY - (f10 / 2.0f);
            rectF.top = f11;
            rectF.bottom = f11 + f10;
        }
    }

    private void u0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (T2()) {
            float f7 = this.f1803e0 + this.f1802d0 + this.P + this.f1801c0 + this.f1800b0;
            if (DrawableCompat.getLayoutDirection(this) == 0) {
                float f8 = rect.right;
                rectF.right = f8;
                rectF.left = f8 - f7;
            } else {
                int i7 = rect.left;
                rectF.left = i7;
                rectF.right = i7 + f7;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void w0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.F != null) {
            float fR0 = this.X + r0() + this.f1799a0;
            float fV0 = this.f1803e0 + v0() + this.f1800b0;
            if (DrawableCompat.getLayoutDirection(this) == 0) {
                rectF.left = rect.left + fR0;
                rectF.right = rect.right - fV0;
            } else {
                rectF.left = rect.left + fV0;
                rectF.right = rect.right - fR0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean w1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private float x0() {
        this.f1811m0.e().getFontMetrics(this.f1807i0);
        Paint.FontMetrics fontMetrics = this.f1807i0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean x1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private static boolean y1(d dVar) {
        ColorStateList colorStateList;
        return (dVar == null || (colorStateList = dVar.f10491a) == null || !colorStateList.isStateful()) ? false : true;
    }

    private boolean z0() {
        return this.S && this.T != null && this.R;
    }

    private void z1(AttributeSet attributeSet, int i7, int i8) {
        TypedArray typedArrayH = m.h(this.f1804f0, attributeSet, R$styleable.Chip, i7, i8, new int[0]);
        this.H0 = typedArrayH.hasValue(R$styleable.Chip_shapeAppearance);
        g2(c.a(this.f1804f0, typedArrayH, R$styleable.Chip_chipSurfaceColor));
        K1(c.a(this.f1804f0, typedArrayH, R$styleable.Chip_chipBackgroundColor));
        Y1(typedArrayH.getDimension(R$styleable.Chip_chipMinHeight, 0.0f));
        int i9 = R$styleable.Chip_chipCornerRadius;
        if (typedArrayH.hasValue(i9)) {
            M1(typedArrayH.getDimension(i9, 0.0f));
        }
        c2(c.a(this.f1804f0, typedArrayH, R$styleable.Chip_chipStrokeColor));
        e2(typedArrayH.getDimension(R$styleable.Chip_chipStrokeWidth, 0.0f));
        D2(c.a(this.f1804f0, typedArrayH, R$styleable.Chip_rippleColor));
        I2(typedArrayH.getText(R$styleable.Chip_android_text));
        d dVarF = c.f(this.f1804f0, typedArrayH, R$styleable.Chip_android_textAppearance);
        dVarF.f10504n = typedArrayH.getDimension(R$styleable.Chip_android_textSize, dVarF.f10504n);
        J2(dVarF);
        int i10 = typedArrayH.getInt(R$styleable.Chip_android_ellipsize, 0);
        if (i10 == 1) {
            v2(TextUtils.TruncateAt.START);
        } else if (i10 == 2) {
            v2(TextUtils.TruncateAt.MIDDLE);
        } else if (i10 == 3) {
            v2(TextUtils.TruncateAt.END);
        }
        X1(typedArrayH.getBoolean(R$styleable.Chip_chipIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            X1(typedArrayH.getBoolean(R$styleable.Chip_chipIconEnabled, false));
        }
        Q1(c.d(this.f1804f0, typedArrayH, R$styleable.Chip_chipIcon));
        int i11 = R$styleable.Chip_chipIconTint;
        if (typedArrayH.hasValue(i11)) {
            U1(c.a(this.f1804f0, typedArrayH, i11));
        }
        S1(typedArrayH.getDimension(R$styleable.Chip_chipIconSize, -1.0f));
        t2(typedArrayH.getBoolean(R$styleable.Chip_closeIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            t2(typedArrayH.getBoolean(R$styleable.Chip_closeIconEnabled, false));
        }
        h2(c.d(this.f1804f0, typedArrayH, R$styleable.Chip_closeIcon));
        r2(c.a(this.f1804f0, typedArrayH, R$styleable.Chip_closeIconTint));
        m2(typedArrayH.getDimension(R$styleable.Chip_closeIconSize, 0.0f));
        C1(typedArrayH.getBoolean(R$styleable.Chip_android_checkable, false));
        J1(typedArrayH.getBoolean(R$styleable.Chip_checkedIconVisible, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            J1(typedArrayH.getBoolean(R$styleable.Chip_checkedIconEnabled, false));
        }
        E1(c.d(this.f1804f0, typedArrayH, R$styleable.Chip_checkedIcon));
        int i12 = R$styleable.Chip_checkedIconTint;
        if (typedArrayH.hasValue(i12)) {
            G1(c.a(this.f1804f0, typedArrayH, i12));
        }
        G2(j2.h.c(this.f1804f0, typedArrayH, R$styleable.Chip_showMotionSpec));
        w2(j2.h.c(this.f1804f0, typedArrayH, R$styleable.Chip_hideMotionSpec));
        a2(typedArrayH.getDimension(R$styleable.Chip_chipStartPadding, 0.0f));
        A2(typedArrayH.getDimension(R$styleable.Chip_iconStartPadding, 0.0f));
        y2(typedArrayH.getDimension(R$styleable.Chip_iconEndPadding, 0.0f));
        N2(typedArrayH.getDimension(R$styleable.Chip_textStartPadding, 0.0f));
        L2(typedArrayH.getDimension(R$styleable.Chip_textEndPadding, 0.0f));
        o2(typedArrayH.getDimension(R$styleable.Chip_closeIconStartPadding, 0.0f));
        j2(typedArrayH.getDimension(R$styleable.Chip_closeIconEndPadding, 0.0f));
        O1(typedArrayH.getDimension(R$styleable.Chip_chipEndPadding, 0.0f));
        C2(typedArrayH.getDimensionPixelSize(R$styleable.Chip_android_maxWidth, Integer.MAX_VALUE));
        typedArrayH.recycle();
    }

    protected void A1() {
        InterfaceC0019a interfaceC0019a = (InterfaceC0019a) this.D0.get();
        if (interfaceC0019a != null) {
            interfaceC0019a.a();
        }
    }

    public void A2(float f7) {
        if (this.Y != f7) {
            float fR0 = r0();
            this.Y = f7;
            float fR02 = r0();
            invalidateSelf();
            if (fR0 != fR02) {
                A1();
            }
        }
    }

    public void B2(int i7) {
        A2(this.f1804f0.getResources().getDimension(i7));
    }

    public void C1(boolean z7) {
        if (this.R != z7) {
            this.R = z7;
            float fR0 = r0();
            if (!z7 && this.f1818t0) {
                this.f1818t0 = false;
            }
            float fR02 = r0();
            invalidateSelf();
            if (fR0 != fR02) {
                A1();
            }
        }
    }

    public void C2(int i7) {
        this.G0 = i7;
    }

    public void D1(int i7) {
        C1(this.f1804f0.getResources().getBoolean(i7));
    }

    public void D2(ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            V2();
            onStateChange(getState());
        }
    }

    public void E1(Drawable drawable) {
        if (this.T != drawable) {
            float fR0 = r0();
            this.T = drawable;
            float fR02 = r0();
            U2(this.T);
            p0(this.T);
            invalidateSelf();
            if (fR0 != fR02) {
                A1();
            }
        }
    }

    public void E2(int i7) {
        D2(AppCompatResources.getColorStateList(this.f1804f0, i7));
    }

    public void F1(int i7) {
        E1(AppCompatResources.getDrawable(this.f1804f0, i7));
    }

    void F2(boolean z7) {
        this.F0 = z7;
    }

    public void G1(ColorStateList colorStateList) {
        if (this.U != colorStateList) {
            this.U = colorStateList;
            if (z0()) {
                DrawableCompat.setTintList(this.T, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void G2(j2.h hVar) {
        this.V = hVar;
    }

    public void H1(int i7) {
        G1(AppCompatResources.getColorStateList(this.f1804f0, i7));
    }

    public void H2(int i7) {
        G2(j2.h.d(this.f1804f0, i7));
    }

    public void I1(int i7) {
        J1(this.f1804f0.getResources().getBoolean(i7));
    }

    public void I2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.F, charSequence)) {
            return;
        }
        this.F = charSequence;
        this.f1811m0.i(true);
        invalidateSelf();
        A1();
    }

    public void J1(boolean z7) {
        if (this.S != z7) {
            boolean zR2 = R2();
            this.S = z7;
            boolean zR22 = R2();
            if (zR2 != zR22) {
                if (zR22) {
                    p0(this.T);
                } else {
                    U2(this.T);
                }
                invalidateSelf();
                A1();
            }
        }
    }

    public void J2(d dVar) {
        this.f1811m0.h(dVar, this.f1804f0);
    }

    public Drawable K0() {
        return this.T;
    }

    public void K1(ColorStateList colorStateList) {
        if (this.f1825z != colorStateList) {
            this.f1825z = colorStateList;
            onStateChange(getState());
        }
    }

    public void K2(int i7) {
        J2(new d(this.f1804f0, i7));
    }

    public ColorStateList L0() {
        return this.U;
    }

    public void L1(int i7) {
        K1(AppCompatResources.getColorStateList(this.f1804f0, i7));
    }

    public void L2(float f7) {
        if (this.f1800b0 != f7) {
            this.f1800b0 = f7;
            invalidateSelf();
            A1();
        }
    }

    public ColorStateList M0() {
        return this.f1825z;
    }

    public void M1(float f7) {
        if (this.B != f7) {
            this.B = f7;
            setShapeAppearanceModel(D().w(f7));
        }
    }

    public void M2(int i7) {
        L2(this.f1804f0.getResources().getDimension(i7));
    }

    public float N0() {
        return this.H0 ? I() : this.B;
    }

    public void N1(int i7) {
        M1(this.f1804f0.getResources().getDimension(i7));
    }

    public void N2(float f7) {
        if (this.f1799a0 != f7) {
            this.f1799a0 = f7;
            invalidateSelf();
            A1();
        }
    }

    public float O0() {
        return this.f1803e0;
    }

    public void O1(float f7) {
        if (this.f1803e0 != f7) {
            this.f1803e0 = f7;
            invalidateSelf();
            A1();
        }
    }

    public void O2(int i7) {
        N2(this.f1804f0.getResources().getDimension(i7));
    }

    public Drawable P0() {
        Drawable drawable = this.H;
        if (drawable != null) {
            return DrawableCompat.unwrap(drawable);
        }
        return null;
    }

    public void P1(int i7) {
        O1(this.f1804f0.getResources().getDimension(i7));
    }

    public void P2(boolean z7) {
        if (this.B0 != z7) {
            this.B0 = z7;
            V2();
            onStateChange(getState());
        }
    }

    public float Q0() {
        return this.J;
    }

    public void Q1(Drawable drawable) {
        Drawable drawableP0 = P0();
        if (drawableP0 != drawable) {
            float fR0 = r0();
            this.H = drawable != null ? DrawableCompat.wrap(drawable).mutate() : null;
            float fR02 = r0();
            U2(drawableP0);
            if (S2()) {
                p0(this.H);
            }
            invalidateSelf();
            if (fR0 != fR02) {
                A1();
            }
        }
    }

    boolean Q2() {
        return this.F0;
    }

    public ColorStateList R0() {
        return this.I;
    }

    public void R1(int i7) {
        Q1(AppCompatResources.getDrawable(this.f1804f0, i7));
    }

    public float S0() {
        return this.A;
    }

    public void S1(float f7) {
        if (this.J != f7) {
            float fR0 = r0();
            this.J = f7;
            float fR02 = r0();
            invalidateSelf();
            if (fR0 != fR02) {
                A1();
            }
        }
    }

    public float T0() {
        return this.X;
    }

    public void T1(int i7) {
        S1(this.f1804f0.getResources().getDimension(i7));
    }

    public ColorStateList U0() {
        return this.C;
    }

    public void U1(ColorStateList colorStateList) {
        this.K = true;
        if (this.I != colorStateList) {
            this.I = colorStateList;
            if (S2()) {
                DrawableCompat.setTintList(this.H, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float V0() {
        return this.D;
    }

    public void V1(int i7) {
        U1(AppCompatResources.getColorStateList(this.f1804f0, i7));
    }

    public Drawable W0() {
        Drawable drawable = this.M;
        if (drawable != null) {
            return DrawableCompat.unwrap(drawable);
        }
        return null;
    }

    public void W1(int i7) {
        X1(this.f1804f0.getResources().getBoolean(i7));
    }

    public CharSequence X0() {
        return this.Q;
    }

    public void X1(boolean z7) {
        if (this.G != z7) {
            boolean zS2 = S2();
            this.G = z7;
            boolean zS22 = S2();
            if (zS2 != zS22) {
                if (zS22) {
                    p0(this.H);
                } else {
                    U2(this.H);
                }
                invalidateSelf();
                A1();
            }
        }
    }

    public float Y0() {
        return this.f1802d0;
    }

    public void Y1(float f7) {
        if (this.A != f7) {
            this.A = f7;
            invalidateSelf();
            A1();
        }
    }

    public float Z0() {
        return this.P;
    }

    public void Z1(int i7) {
        Y1(this.f1804f0.getResources().getDimension(i7));
    }

    @Override // com.google.android.material.internal.j.b
    public void a() {
        A1();
        invalidateSelf();
    }

    public float a1() {
        return this.f1801c0;
    }

    public void a2(float f7) {
        if (this.X != f7) {
            this.X = f7;
            invalidateSelf();
            A1();
        }
    }

    public int[] b1() {
        return this.A0;
    }

    public void b2(int i7) {
        a2(this.f1804f0.getResources().getDimension(i7));
    }

    public ColorStateList c1() {
        return this.O;
    }

    public void c2(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            if (this.H0) {
                k0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void d1(RectF rectF) {
        u0(getBounds(), rectF);
    }

    public void d2(int i7) {
        c2(AppCompatResources.getColorStateList(this.f1804f0, i7));
    }

    @Override // v2.h, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i7 = this.f1820v0;
        int iA = i7 < 255 ? k2.a.a(canvas, bounds.left, bounds.top, bounds.right, bounds.bottom, i7) : 0;
        F0(canvas, bounds);
        C0(canvas, bounds);
        if (this.H0) {
            super.draw(canvas);
        }
        E0(canvas, bounds);
        H0(canvas, bounds);
        D0(canvas, bounds);
        B0(canvas, bounds);
        if (this.F0) {
            J0(canvas, bounds);
        }
        G0(canvas, bounds);
        I0(canvas, bounds);
        if (this.f1820v0 < 255) {
            canvas.restoreToCount(iA);
        }
    }

    public void e2(float f7) {
        if (this.D != f7) {
            this.D = f7;
            this.f1805g0.setStrokeWidth(f7);
            if (this.H0) {
                super.l0(f7);
            }
            invalidateSelf();
        }
    }

    public void f2(int i7) {
        e2(this.f1804f0.getResources().getDimension(i7));
    }

    public TextUtils.TruncateAt g1() {
        return this.E0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f1820v0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f1821w0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.A;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.X + r0() + this.f1799a0 + this.f1811m0.f(m1().toString()) + this.f1800b0 + v0() + this.f1803e0), this.G0);
    }

    @Override // v2.h, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // v2.h, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.H0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.B);
        } else {
            outline.setRoundRect(bounds, this.B);
        }
        outline.setAlpha(getAlpha() / 255.0f);
    }

    public j2.h h1() {
        return this.W;
    }

    public void h2(Drawable drawable) {
        Drawable drawableW0 = W0();
        if (drawableW0 != drawable) {
            float fV0 = v0();
            this.M = drawable != null ? DrawableCompat.wrap(drawable).mutate() : null;
            if (b.f10763a) {
                W2();
            }
            float fV02 = v0();
            U2(drawableW0);
            if (T2()) {
                p0(this.M);
            }
            invalidateSelf();
            if (fV0 != fV02) {
                A1();
            }
        }
    }

    public float i1() {
        return this.Z;
    }

    public void i2(CharSequence charSequence) {
        if (this.Q != charSequence) {
            this.Q = BidiFormatter.getInstance().unicodeWrap(charSequence);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // v2.h, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return w1(this.f1823y) || w1(this.f1825z) || w1(this.C) || (this.B0 && w1(this.C0)) || y1(this.f1811m0.d()) || z0() || x1(this.H) || x1(this.T) || w1(this.f1824y0);
    }

    public float j1() {
        return this.Y;
    }

    public void j2(float f7) {
        if (this.f1802d0 != f7) {
            this.f1802d0 = f7;
            invalidateSelf();
            if (T2()) {
                A1();
            }
        }
    }

    public ColorStateList k1() {
        return this.E;
    }

    public void k2(int i7) {
        j2(this.f1804f0.getResources().getDimension(i7));
    }

    public j2.h l1() {
        return this.V;
    }

    public void l2(int i7) {
        h2(AppCompatResources.getDrawable(this.f1804f0, i7));
    }

    public CharSequence m1() {
        return this.F;
    }

    public void m2(float f7) {
        if (this.P != f7) {
            this.P = f7;
            invalidateSelf();
            if (T2()) {
                A1();
            }
        }
    }

    public d n1() {
        return this.f1811m0.d();
    }

    public void n2(int i7) {
        m2(this.f1804f0.getResources().getDimension(i7));
    }

    public float o1() {
        return this.f1800b0;
    }

    public void o2(float f7) {
        if (this.f1801c0 != f7) {
            this.f1801c0 = f7;
            invalidateSelf();
            if (T2()) {
                A1();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i7) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i7);
        if (S2()) {
            zOnLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(this.H, i7);
        }
        if (R2()) {
            zOnLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(this.T, i7);
        }
        if (T2()) {
            zOnLayoutDirectionChanged |= DrawableCompat.setLayoutDirection(this.M, i7);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i7) {
        boolean zOnLevelChange = super.onLevelChange(i7);
        if (S2()) {
            zOnLevelChange |= this.H.setLevel(i7);
        }
        if (R2()) {
            zOnLevelChange |= this.T.setLevel(i7);
        }
        if (T2()) {
            zOnLevelChange |= this.M.setLevel(i7);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // v2.h, android.graphics.drawable.Drawable, com.google.android.material.internal.j.b
    public boolean onStateChange(int[] iArr) {
        if (this.H0) {
            super.onStateChange(iArr);
        }
        return B1(iArr, b1());
    }

    public float p1() {
        return this.f1799a0;
    }

    public void p2(int i7) {
        o2(this.f1804f0.getResources().getDimension(i7));
    }

    public boolean q2(int[] iArr) {
        if (Arrays.equals(this.A0, iArr)) {
            return false;
        }
        this.A0 = iArr;
        if (T2()) {
            return B1(getState(), iArr);
        }
        return false;
    }

    float r0() {
        if (S2() || R2()) {
            return this.Y + f1() + this.Z;
        }
        return 0.0f;
    }

    public boolean r1() {
        return this.B0;
    }

    public void r2(ColorStateList colorStateList) {
        if (this.O != colorStateList) {
            this.O = colorStateList;
            if (T2()) {
                DrawableCompat.setTintList(this.M, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void s2(int i7) {
        r2(AppCompatResources.getColorStateList(this.f1804f0, i7));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j7) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j7);
        }
    }

    @Override // v2.h, android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        if (this.f1820v0 != i7) {
            this.f1820v0 = i7;
            invalidateSelf();
        }
    }

    @Override // v2.h, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f1821w0 != colorFilter) {
            this.f1821w0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // v2.h, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f1824y0 != colorStateList) {
            this.f1824y0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // v2.h, android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.f1826z0 != mode) {
            this.f1826z0 = mode;
            this.f1822x0 = n2.a.b(this, this.f1824y0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z7, boolean z8) {
        boolean visible = super.setVisible(z7, z8);
        if (S2()) {
            visible |= this.H.setVisible(z7, z8);
        }
        if (R2()) {
            visible |= this.T.setVisible(z7, z8);
        }
        if (T2()) {
            visible |= this.M.setVisible(z7, z8);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public boolean t1() {
        return this.R;
    }

    public void t2(boolean z7) {
        if (this.L != z7) {
            boolean zT2 = T2();
            this.L = z7;
            boolean zT22 = T2();
            if (zT2 != zT22) {
                if (zT22) {
                    p0(this.M);
                } else {
                    U2(this.M);
                }
                invalidateSelf();
                A1();
            }
        }
    }

    public boolean u1() {
        return x1(this.M);
    }

    public void u2(InterfaceC0019a interfaceC0019a) {
        this.D0 = new WeakReference(interfaceC0019a);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    float v0() {
        if (T2()) {
            return this.f1801c0 + this.P + this.f1802d0;
        }
        return 0.0f;
    }

    public boolean v1() {
        return this.L;
    }

    public void v2(TextUtils.TruncateAt truncateAt) {
        this.E0 = truncateAt;
    }

    public void w2(j2.h hVar) {
        this.W = hVar;
    }

    public void x2(int i7) {
        w2(j2.h.d(this.f1804f0, i7));
    }

    Paint.Align y0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.F != null) {
            float fR0 = this.X + r0() + this.f1799a0;
            if (DrawableCompat.getLayoutDirection(this) == 0) {
                pointF.x = rect.left + fR0;
            } else {
                pointF.x = rect.right - fR0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - x0();
        }
        return align;
    }

    public void y2(float f7) {
        if (this.Z != f7) {
            float fR0 = r0();
            this.Z = f7;
            float fR02 = r0();
            invalidateSelf();
            if (fR0 != fR02) {
                A1();
            }
        }
    }

    public void z2(int i7) {
        y2(this.f1804f0.getResources().getDimension(i7));
    }
}
