package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.core.math.MathUtils;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import s2.a;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final boolean f2188j0 = false;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final Paint f2189k0 = null;
    private s2.a A;
    private CharSequence B;
    private CharSequence C;
    private boolean D;
    private boolean F;
    private Bitmap G;
    private Paint H;
    private float I;
    private float J;
    private int[] K;
    private boolean L;
    private final TextPaint M;
    private final TextPaint N;
    private TimeInterpolator O;
    private TimeInterpolator P;
    private float Q;
    private float R;
    private float S;
    private ColorStateList T;
    private float U;
    private float V;
    private float W;
    private ColorStateList X;
    private float Y;
    private float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f2190a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private StaticLayout f2191a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2192b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f2193b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f2194c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private float f2195c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2196d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f2197d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f2198e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private CharSequence f2199e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f2200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2202g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Rect f2204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Rect f2206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f2208j;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f2213o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ColorStateList f2214p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f2215q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f2216r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f2217s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f2218t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f2219u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f2220v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Typeface f2221w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Typeface f2222x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Typeface f2223y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private s2.a f2224z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2209k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f2210l = 16;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f2211m = 15.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f2212n = 15.0f;
    private boolean E = true;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private int f2201f0 = 1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f2203g0 = 0.0f;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f2205h0 = 1.0f;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f2207i0 = i.f2268n;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    class C0024a implements a.InterfaceC0131a {
        C0024a() {
        }

        @Override // s2.a.InterfaceC0131a
        public void a(Typeface typeface) {
            a.this.d0(typeface);
        }
    }

    class b implements a.InterfaceC0131a {
        b() {
        }

        @Override // s2.a.InterfaceC0131a
        public void a(Typeface typeface) {
            a.this.n0(typeface);
        }
    }

    public a(View view) {
        this.f2190a = view;
        TextPaint textPaint = new TextPaint(129);
        this.M = textPaint;
        this.N = new TextPaint(textPaint);
        this.f2206i = new Rect();
        this.f2204h = new Rect();
        this.f2208j = new RectF();
        this.f2200f = f();
    }

    private boolean D0() {
        return this.f2201f0 > 1 && (!this.D || this.f2196d) && !this.F;
    }

    private void L(TextPaint textPaint) {
        textPaint.setTextSize(this.f2212n);
        textPaint.setTypeface(this.f2221w);
        textPaint.setLetterSpacing(this.Y);
    }

    private void M(TextPaint textPaint) {
        textPaint.setTextSize(this.f2211m);
        textPaint.setTypeface(this.f2222x);
        textPaint.setLetterSpacing(this.Z);
    }

    private void N(float f7) {
        if (this.f2196d) {
            this.f2208j.set(f7 < this.f2200f ? this.f2204h : this.f2206i);
            return;
        }
        this.f2208j.left = S(this.f2204h.left, this.f2206i.left, f7, this.O);
        this.f2208j.top = S(this.f2215q, this.f2216r, f7, this.O);
        this.f2208j.right = S(this.f2204h.right, this.f2206i.right, f7, this.O);
        this.f2208j.bottom = S(this.f2204h.bottom, this.f2206i.bottom, f7, this.O);
    }

    private static boolean O(float f7, float f8) {
        return Math.abs(f7 - f8) < 0.001f;
    }

    private boolean P() {
        return ViewCompat.getLayoutDirection(this.f2190a) == 1;
    }

    private boolean R(CharSequence charSequence, boolean z7) {
        return (z7 ? TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL : TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR).isRtl(charSequence, 0, charSequence.length());
    }

    private static float S(float f7, float f8, float f9, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f9 = timeInterpolator.getInterpolation(f9);
        }
        return j2.a.a(f7, f8, f9);
    }

    private static boolean W(Rect rect, int i7, int i8, int i9, int i10) {
        return rect.left == i7 && rect.top == i8 && rect.right == i9 && rect.bottom == i10;
    }

    private static int a(int i7, int i8, float f7) {
        float f8 = 1.0f - f7;
        return Color.argb((int) ((Color.alpha(i7) * f8) + (Color.alpha(i8) * f7)), (int) ((Color.red(i7) * f8) + (Color.red(i8) * f7)), (int) ((Color.green(i7) * f8) + (Color.green(i8) * f7)), (int) ((Color.blue(i7) * f8) + (Color.blue(i8) * f7)));
    }

    private void a0(float f7) {
        this.f2193b0 = f7;
        ViewCompat.postInvalidateOnAnimation(this.f2190a);
    }

    private void b(boolean z7) {
        StaticLayout staticLayout;
        float f7 = this.J;
        j(this.f2212n, z7);
        CharSequence charSequence = this.C;
        if (charSequence != null && (staticLayout = this.f2191a0) != null) {
            this.f2199e0 = TextUtils.ellipsize(charSequence, this.M, staticLayout.getWidth(), TextUtils.TruncateAt.END);
        }
        CharSequence charSequence2 = this.f2199e0;
        float fMeasureText = charSequence2 != null ? this.M.measureText(charSequence2, 0, charSequence2.length()) : 0.0f;
        int absoluteGravity = GravityCompat.getAbsoluteGravity(this.f2210l, this.D ? 1 : 0);
        int i7 = absoluteGravity & 112;
        if (i7 == 48) {
            this.f2216r = this.f2206i.top;
        } else if (i7 != 80) {
            this.f2216r = this.f2206i.centerY() - ((this.M.descent() - this.M.ascent()) / 2.0f);
        } else {
            this.f2216r = this.f2206i.bottom + this.M.ascent();
        }
        int i8 = absoluteGravity & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (i8 == 1) {
            this.f2218t = this.f2206i.centerX() - (fMeasureText / 2.0f);
        } else if (i8 != 5) {
            this.f2218t = this.f2206i.left;
        } else {
            this.f2218t = this.f2206i.right - fMeasureText;
        }
        j(this.f2211m, z7);
        float height = this.f2191a0 != null ? r13.getHeight() : 0.0f;
        CharSequence charSequence3 = this.C;
        float fMeasureText2 = charSequence3 != null ? this.M.measureText(charSequence3, 0, charSequence3.length()) : 0.0f;
        StaticLayout staticLayout2 = this.f2191a0;
        if (staticLayout2 != null && this.f2201f0 > 1) {
            fMeasureText2 = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f2191a0;
        this.f2197d0 = staticLayout3 != null ? this.f2201f0 > 1 ? staticLayout3.getLineStart(0) : staticLayout3.getLineLeft(0) : 0.0f;
        int absoluteGravity2 = GravityCompat.getAbsoluteGravity(this.f2209k, this.D ? 1 : 0);
        int i9 = absoluteGravity2 & 112;
        if (i9 == 48) {
            this.f2215q = this.f2204h.top;
        } else if (i9 != 80) {
            this.f2215q = this.f2204h.centerY() - (height / 2.0f);
        } else {
            this.f2215q = (this.f2204h.bottom - height) + this.M.descent();
        }
        int i10 = absoluteGravity2 & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (i10 == 1) {
            this.f2217s = this.f2204h.centerX() - (fMeasureText2 / 2.0f);
        } else if (i10 != 5) {
            this.f2217s = this.f2204h.left;
        } else {
            this.f2217s = this.f2204h.right - fMeasureText2;
        }
        k();
        t0(f7);
    }

    private void d() {
        h(this.f2194c);
    }

    private float e(float f7) {
        float f8 = this.f2200f;
        return f7 <= f8 ? j2.a.b(1.0f, 0.0f, this.f2198e, f8, f7) : j2.a.b(0.0f, 1.0f, f8, 1.0f, f7);
    }

    private boolean e0(Typeface typeface) {
        s2.a aVar = this.A;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f2221w == typeface) {
            return false;
        }
        this.f2221w = typeface;
        return true;
    }

    private float f() {
        float f7 = this.f2198e;
        return f7 + ((1.0f - f7) * 0.5f);
    }

    private boolean g(CharSequence charSequence) {
        boolean zP = P();
        return this.E ? R(charSequence, zP) : zP;
    }

    private void h(float f7) {
        float f8;
        N(f7);
        if (!this.f2196d) {
            this.f2219u = S(this.f2217s, this.f2218t, f7, this.O);
            this.f2220v = S(this.f2215q, this.f2216r, f7, this.O);
            t0(S(this.f2211m, this.f2212n, f7, this.P));
            f8 = f7;
        } else if (f7 < this.f2200f) {
            this.f2219u = this.f2217s;
            this.f2220v = this.f2215q;
            t0(this.f2211m);
            f8 = 0.0f;
        } else {
            this.f2219u = this.f2218t;
            this.f2220v = this.f2216r - Math.max(0, this.f2202g);
            t0(this.f2212n);
            f8 = 1.0f;
        }
        TimeInterpolator timeInterpolator = j2.a.f8601b;
        a0(1.0f - S(0.0f, 1.0f, 1.0f - f7, timeInterpolator));
        j0(S(1.0f, 0.0f, f7, timeInterpolator));
        if (this.f2214p != this.f2213o) {
            this.M.setColor(a(y(), w(), f8));
        } else {
            this.M.setColor(w());
        }
        float f9 = this.Y;
        float f10 = this.Z;
        if (f9 != f10) {
            this.M.setLetterSpacing(S(f10, f9, f7, timeInterpolator));
        } else {
            this.M.setLetterSpacing(f9);
        }
        this.M.setShadowLayer(S(this.U, this.Q, f7, null), S(this.V, this.R, f7, null), S(this.W, this.S, f7, null), a(x(this.X), x(this.T), f7));
        if (this.f2196d) {
            this.M.setAlpha((int) (e(f7) * 255.0f));
        }
        ViewCompat.postInvalidateOnAnimation(this.f2190a);
    }

    private void i(float f7) {
        j(f7, false);
    }

    private void j(float f7, boolean z7) {
        boolean z8;
        float f8;
        boolean z9;
        if (this.B == null) {
            return;
        }
        float fWidth = this.f2206i.width();
        float fWidth2 = this.f2204h.width();
        if (O(f7, this.f2212n)) {
            f8 = this.f2212n;
            this.I = 1.0f;
            Typeface typeface = this.f2223y;
            Typeface typeface2 = this.f2221w;
            if (typeface != typeface2) {
                this.f2223y = typeface2;
                z9 = true;
            } else {
                z9 = false;
            }
        } else {
            float f9 = this.f2211m;
            Typeface typeface3 = this.f2223y;
            Typeface typeface4 = this.f2222x;
            if (typeface3 != typeface4) {
                this.f2223y = typeface4;
                z8 = true;
            } else {
                z8 = false;
            }
            if (O(f7, f9)) {
                this.I = 1.0f;
            } else {
                this.I = f7 / this.f2211m;
            }
            float f10 = this.f2212n / this.f2211m;
            fWidth = (!z7 && fWidth2 * f10 > fWidth) ? Math.min(fWidth / f10, fWidth2) : fWidth2;
            f8 = f9;
            z9 = z8;
        }
        if (fWidth > 0.0f) {
            z9 = this.J != f8 || this.L || z9;
            this.J = f8;
            this.L = false;
        }
        if (this.C == null || z9) {
            this.M.setTextSize(this.J);
            this.M.setTypeface(this.f2223y);
            this.M.setLinearText(this.I != 1.0f);
            this.D = g(this.B);
            StaticLayout staticLayoutL = l(D0() ? this.f2201f0 : 1, fWidth, this.D);
            this.f2191a0 = staticLayoutL;
            this.C = staticLayoutL.getText();
        }
    }

    private void j0(float f7) {
        this.f2195c0 = f7;
        ViewCompat.postInvalidateOnAnimation(this.f2190a);
    }

    private void k() {
        Bitmap bitmap = this.G;
        if (bitmap != null) {
            bitmap.recycle();
            this.G = null;
        }
    }

    private StaticLayout l(int i7, float f7, boolean z7) {
        return (StaticLayout) Preconditions.checkNotNull(i.b(this.B, this.M, (int) f7).d(TextUtils.TruncateAt.END).g(z7).c(Layout.Alignment.ALIGN_NORMAL).f(false).i(i7).h(this.f2203g0, this.f2205h0).e(this.f2207i0).a());
    }

    private void n(Canvas canvas, float f7, float f8) {
        int alpha = this.M.getAlpha();
        canvas.translate(f7, f8);
        float f9 = alpha;
        this.M.setAlpha((int) (this.f2195c0 * f9));
        this.f2191a0.draw(canvas);
        this.M.setAlpha((int) (this.f2193b0 * f9));
        int lineBaseline = this.f2191a0.getLineBaseline(0);
        CharSequence charSequence = this.f2199e0;
        float f10 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f10, this.M);
        if (this.f2196d) {
            return;
        }
        String strTrim = this.f2199e0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.M.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f2191a0.getLineEnd(0), str.length()), 0.0f, f10, (Paint) this.M);
    }

    private void o() {
        if (this.G != null || this.f2204h.isEmpty() || TextUtils.isEmpty(this.C)) {
            return;
        }
        h(0.0f);
        int width = this.f2191a0.getWidth();
        int height = this.f2191a0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.G = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f2191a0.draw(new Canvas(this.G));
        if (this.H == null) {
            this.H = new Paint(3);
        }
    }

    private boolean o0(Typeface typeface) {
        s2.a aVar = this.f2224z;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f2222x == typeface) {
            return false;
        }
        this.f2222x = typeface;
        return true;
    }

    private float t(int i7, int i8) {
        return (i8 == 17 || (i8 & 7) == 1) ? (i7 / 2.0f) - (c() / 2.0f) : ((i8 & GravityCompat.END) == 8388613 || (i8 & 5) == 5) ? this.D ? this.f2206i.left : this.f2206i.right - c() : this.D ? this.f2206i.right - c() : this.f2206i.left;
    }

    private void t0(float f7) {
        i(f7);
        boolean z7 = f2188j0 && this.I != 1.0f;
        this.F = z7;
        if (z7) {
            o();
        }
        ViewCompat.postInvalidateOnAnimation(this.f2190a);
    }

    private float u(RectF rectF, int i7, int i8) {
        return (i8 == 17 || (i8 & 7) == 1) ? (i7 / 2.0f) + (c() / 2.0f) : ((i8 & GravityCompat.END) == 8388613 || (i8 & 5) == 5) ? this.D ? rectF.left + c() : this.f2206i.right : this.D ? this.f2206i.right : rectF.left + c();
    }

    private int x(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.K;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int y() {
        return x(this.f2213o);
    }

    public int A() {
        return this.f2209k;
    }

    public void A0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.B, charSequence)) {
            this.B = charSequence;
            this.C = null;
            k();
            U();
        }
    }

    public float B() {
        M(this.N);
        return -this.N.ascent();
    }

    public void B0(TimeInterpolator timeInterpolator) {
        this.P = timeInterpolator;
        U();
    }

    public Typeface C() {
        Typeface typeface = this.f2222x;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public void C0(Typeface typeface) {
        boolean zE0 = e0(typeface);
        boolean zO0 = o0(typeface);
        if (zE0 || zO0) {
            U();
        }
    }

    public float D() {
        return this.f2194c;
    }

    public float E() {
        return this.f2200f;
    }

    public int F() {
        return this.f2207i0;
    }

    public int G() {
        StaticLayout staticLayout = this.f2191a0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float H() {
        return this.f2191a0.getSpacingAdd();
    }

    public float I() {
        return this.f2191a0.getSpacingMultiplier();
    }

    public int J() {
        return this.f2201f0;
    }

    public CharSequence K() {
        return this.B;
    }

    public final boolean Q() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.f2214p;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.f2213o) != null && colorStateList.isStateful());
    }

    void T() {
        this.f2192b = this.f2206i.width() > 0 && this.f2206i.height() > 0 && this.f2204h.width() > 0 && this.f2204h.height() > 0;
    }

    public void U() {
        V(false);
    }

    public void V(boolean z7) {
        if ((this.f2190a.getHeight() <= 0 || this.f2190a.getWidth() <= 0) && !z7) {
            return;
        }
        b(z7);
        d();
    }

    public void X(int i7, int i8, int i9, int i10) {
        if (W(this.f2206i, i7, i8, i9, i10)) {
            return;
        }
        this.f2206i.set(i7, i8, i9, i10);
        this.L = true;
        T();
    }

    public void Y(Rect rect) {
        X(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void Z(int i7) {
        s2.d dVar = new s2.d(this.f2190a.getContext(), i7);
        ColorStateList colorStateList = dVar.f10491a;
        if (colorStateList != null) {
            this.f2214p = colorStateList;
        }
        float f7 = dVar.f10504n;
        if (f7 != 0.0f) {
            this.f2212n = f7;
        }
        ColorStateList colorStateList2 = dVar.f10494d;
        if (colorStateList2 != null) {
            this.T = colorStateList2;
        }
        this.R = dVar.f10499i;
        this.S = dVar.f10500j;
        this.Q = dVar.f10501k;
        this.Y = dVar.f10503m;
        s2.a aVar = this.A;
        if (aVar != null) {
            aVar.c();
        }
        this.A = new s2.a(new C0024a(), dVar.e());
        dVar.h(this.f2190a.getContext(), this.A);
        U();
    }

    public void b0(ColorStateList colorStateList) {
        if (this.f2214p != colorStateList) {
            this.f2214p = colorStateList;
            U();
        }
    }

    public float c() {
        if (this.B == null) {
            return 0.0f;
        }
        L(this.N);
        TextPaint textPaint = this.N;
        CharSequence charSequence = this.B;
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    public void c0(int i7) {
        if (this.f2210l != i7) {
            this.f2210l = i7;
            U();
        }
    }

    public void d0(Typeface typeface) {
        if (e0(typeface)) {
            U();
        }
    }

    public void f0(int i7) {
        this.f2202g = i7;
    }

    public void g0(int i7, int i8, int i9, int i10) {
        if (W(this.f2204h, i7, i8, i9, i10)) {
            return;
        }
        this.f2204h.set(i7, i8, i9, i10);
        this.L = true;
        T();
    }

    public void h0(Rect rect) {
        g0(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void i0(int i7) {
        s2.d dVar = new s2.d(this.f2190a.getContext(), i7);
        ColorStateList colorStateList = dVar.f10491a;
        if (colorStateList != null) {
            this.f2213o = colorStateList;
        }
        float f7 = dVar.f10504n;
        if (f7 != 0.0f) {
            this.f2211m = f7;
        }
        ColorStateList colorStateList2 = dVar.f10494d;
        if (colorStateList2 != null) {
            this.X = colorStateList2;
        }
        this.V = dVar.f10499i;
        this.W = dVar.f10500j;
        this.U = dVar.f10501k;
        this.Z = dVar.f10503m;
        s2.a aVar = this.f2224z;
        if (aVar != null) {
            aVar.c();
        }
        this.f2224z = new s2.a(new b(), dVar.e());
        dVar.h(this.f2190a.getContext(), this.f2224z);
        U();
    }

    public void k0(ColorStateList colorStateList) {
        if (this.f2213o != colorStateList) {
            this.f2213o = colorStateList;
            U();
        }
    }

    public void l0(int i7) {
        if (this.f2209k != i7) {
            this.f2209k = i7;
            U();
        }
    }

    public void m(Canvas canvas) {
        int iSave = canvas.save();
        if (this.C == null || !this.f2192b) {
            return;
        }
        float lineStart = (this.f2219u + (this.f2201f0 > 1 ? this.f2191a0.getLineStart(0) : this.f2191a0.getLineLeft(0))) - (this.f2197d0 * 2.0f);
        this.M.setTextSize(this.J);
        float f7 = this.f2219u;
        float f8 = this.f2220v;
        boolean z7 = this.F && this.G != null;
        float f9 = this.I;
        if (f9 != 1.0f && !this.f2196d) {
            canvas.scale(f9, f9, f7, f8);
        }
        if (z7) {
            canvas.drawBitmap(this.G, f7, f8, this.H);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!D0() || (this.f2196d && this.f2194c <= this.f2200f)) {
            canvas.translate(f7, f8);
            this.f2191a0.draw(canvas);
        } else {
            n(canvas, lineStart, f8);
        }
        canvas.restoreToCount(iSave);
    }

    public void m0(float f7) {
        if (this.f2211m != f7) {
            this.f2211m = f7;
            U();
        }
    }

    public void n0(Typeface typeface) {
        if (o0(typeface)) {
            U();
        }
    }

    public void p(RectF rectF, int i7, int i8) {
        this.D = g(this.B);
        rectF.left = t(i7, i8);
        rectF.top = this.f2206i.top;
        rectF.right = u(rectF, i7, i8);
        rectF.bottom = this.f2206i.top + s();
    }

    public void p0(float f7) {
        float fClamp = MathUtils.clamp(f7, 0.0f, 1.0f);
        if (fClamp != this.f2194c) {
            this.f2194c = fClamp;
            d();
        }
    }

    public ColorStateList q() {
        return this.f2214p;
    }

    public void q0(boolean z7) {
        this.f2196d = z7;
    }

    public int r() {
        return this.f2210l;
    }

    public void r0(float f7) {
        this.f2198e = f7;
        this.f2200f = f();
    }

    public float s() {
        L(this.N);
        return -this.N.ascent();
    }

    public void s0(int i7) {
        this.f2207i0 = i7;
    }

    public void u0(float f7) {
        this.f2203g0 = f7;
    }

    public Typeface v() {
        Typeface typeface = this.f2221w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public void v0(float f7) {
        this.f2205h0 = f7;
    }

    public int w() {
        return x(this.f2214p);
    }

    public void w0(int i7) {
        if (i7 != this.f2201f0) {
            this.f2201f0 = i7;
            k();
            U();
        }
    }

    public void x0(TimeInterpolator timeInterpolator) {
        this.O = timeInterpolator;
        U();
    }

    public void y0(boolean z7) {
        this.E = z7;
    }

    public float z() {
        M(this.N);
        return (-this.N.ascent()) + this.N.descent();
    }

    public final boolean z0(int[] iArr) {
        this.K = iArr;
        if (!Q()) {
            return false;
        }
        U();
        return true;
    }
}
