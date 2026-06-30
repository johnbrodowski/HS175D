package v2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.core.graphics.drawable.TintAwareDrawable;
import androidx.core.util.ObjectsCompat;
import com.google.android.material.R$attr;
import java.util.BitSet;
import v2.m;
import v2.n;
import v2.o;

/* JADX INFO: loaded from: classes.dex */
public class h extends Drawable implements TintAwareDrawable, p {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f12345w = "h";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final Paint f12346x = new Paint(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f12347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.g[] f12348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o.g[] f12349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BitSet f12350d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12351e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Matrix f12352f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f12353g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Path f12354h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f12355i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final RectF f12356j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Region f12357k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Region f12358l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private m f12359m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Paint f12360n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Paint f12361o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final u2.a f12362p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final n.b f12363q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final n f12364r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private PorterDuffColorFilter f12365s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private PorterDuffColorFilter f12366t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final RectF f12367u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f12368v;

    class a implements n.b {
        a() {
        }

        @Override // v2.n.b
        public void a(o oVar, Matrix matrix, int i7) {
            h.this.f12350d.set(i7, oVar.e());
            h.this.f12348b[i7] = oVar.f(matrix);
        }

        @Override // v2.n.b
        public void b(o oVar, Matrix matrix, int i7) {
            h.this.f12350d.set(i7 + 4, oVar.e());
            h.this.f12349c[i7] = oVar.f(matrix);
        }
    }

    class b implements m.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f12370a;

        b(float f7) {
            this.f12370a = f7;
        }

        @Override // v2.m.c
        public v2.c a(v2.c cVar) {
            return cVar instanceof k ? cVar : new v2.b(this.f12370a, cVar);
        }
    }

    /* synthetic */ h(c cVar, a aVar) {
        this(cVar);
    }

    private float F() {
        if (O()) {
            return this.f12361o.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean M() {
        c cVar = this.f12347a;
        int i7 = cVar.f12388q;
        return i7 != 1 && cVar.f12389r > 0 && (i7 == 2 || W());
    }

    private boolean N() {
        Paint.Style style = this.f12347a.f12393v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean O() {
        Paint.Style style = this.f12347a.f12393v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f12361o.getStrokeWidth() > 0.0f;
    }

    private void Q() {
        super.invalidateSelf();
    }

    private void T(Canvas canvas) {
        if (M()) {
            canvas.save();
            V(canvas);
            if (!this.f12368v) {
                n(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.f12367u.width() - getBounds().width());
            int iHeight = (int) (this.f12367u.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f12367u.width()) + (this.f12347a.f12389r * 2) + iWidth, ((int) this.f12367u.height()) + (this.f12347a.f12389r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f7 = (getBounds().left - this.f12347a.f12389r) - iWidth;
            float f8 = (getBounds().top - this.f12347a.f12389r) - iHeight;
            canvas2.translate(-f7, -f8);
            n(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f7, f8, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    private static int U(int i7, int i8) {
        return (i7 * (i8 + (i8 >>> 7))) >>> 8;
    }

    private void V(Canvas canvas) {
        canvas.translate(A(), B());
    }

    private PorterDuffColorFilter f(Paint paint, boolean z7) {
        int color;
        int iL;
        if (!z7 || (iL = l((color = paint.getColor()))) == color) {
            return null;
        }
        return new PorterDuffColorFilter(iL, PorterDuff.Mode.SRC_IN);
    }

    private void g(RectF rectF, Path path) {
        h(rectF, path);
        if (this.f12347a.f12381j != 1.0f) {
            this.f12352f.reset();
            Matrix matrix = this.f12352f;
            float f7 = this.f12347a.f12381j;
            matrix.setScale(f7, f7, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f12352f);
        }
        path.computeBounds(this.f12367u, true);
    }

    private void i() {
        m mVarY = D().y(new b(-F()));
        this.f12359m = mVarY;
        this.f12364r.d(mVarY, this.f12347a.f12382k, v(), this.f12354h);
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z7) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z7) {
            colorForState = l(colorForState);
        }
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z7) {
        return (colorStateList == null || mode == null) ? f(paint, z7) : j(colorStateList, mode, z7);
    }

    public static h m(Context context, float f7) {
        int iC = l2.a.c(context, R$attr.colorSurface, h.class.getSimpleName());
        h hVar = new h();
        hVar.P(context);
        hVar.a0(ColorStateList.valueOf(iC));
        hVar.Z(f7);
        return hVar;
    }

    private boolean m0(int[] iArr) {
        boolean z7;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f12347a.f12375d == null || color2 == (colorForState2 = this.f12347a.f12375d.getColorForState(iArr, (color2 = this.f12360n.getColor())))) {
            z7 = false;
        } else {
            this.f12360n.setColor(colorForState2);
            z7 = true;
        }
        if (this.f12347a.f12376e == null || color == (colorForState = this.f12347a.f12376e.getColorForState(iArr, (color = this.f12361o.getColor())))) {
            return z7;
        }
        this.f12361o.setColor(colorForState);
        return true;
    }

    private void n(Canvas canvas) {
        if (this.f12350d.cardinality() > 0) {
            Log.w(f12345w, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f12347a.f12390s != 0) {
            canvas.drawPath(this.f12353g, this.f12362p.c());
        }
        for (int i7 = 0; i7 < 4; i7++) {
            this.f12348b[i7].b(this.f12362p, this.f12347a.f12389r, canvas);
            this.f12349c[i7].b(this.f12362p, this.f12347a.f12389r, canvas);
        }
        if (this.f12368v) {
            int iA = A();
            int iB = B();
            canvas.translate(-iA, -iB);
            canvas.drawPath(this.f12353g, f12346x);
            canvas.translate(iA, iB);
        }
    }

    private boolean n0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f12365s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f12366t;
        c cVar = this.f12347a;
        this.f12365s = k(cVar.f12378g, cVar.f12379h, this.f12360n, true);
        c cVar2 = this.f12347a;
        this.f12366t = k(cVar2.f12377f, cVar2.f12379h, this.f12361o, false);
        c cVar3 = this.f12347a;
        if (cVar3.f12392u) {
            this.f12362p.d(cVar3.f12378g.getColorForState(getState(), 0));
        }
        return (ObjectsCompat.equals(porterDuffColorFilter, this.f12365s) && ObjectsCompat.equals(porterDuffColorFilter2, this.f12366t)) ? false : true;
    }

    private void o(Canvas canvas) {
        q(canvas, this.f12360n, this.f12353g, this.f12347a.f12372a, u());
    }

    private void o0() {
        float fL = L();
        this.f12347a.f12389r = (int) Math.ceil(0.75f * fL);
        this.f12347a.f12390s = (int) Math.ceil(fL * 0.25f);
        n0();
        Q();
    }

    private void q(Canvas canvas, Paint paint, Path path, m mVar, RectF rectF) {
        if (!mVar.u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = mVar.t().a(rectF) * this.f12347a.f12382k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    private void r(Canvas canvas) {
        q(canvas, this.f12361o, this.f12354h, this.f12359m, v());
    }

    private RectF v() {
        this.f12356j.set(u());
        float F = F();
        this.f12356j.inset(F, F);
        return this.f12356j;
    }

    public int A() {
        return (int) (((double) this.f12347a.f12390s) * Math.sin(Math.toRadians(r0.f12391t)));
    }

    public int B() {
        return (int) (((double) this.f12347a.f12390s) * Math.cos(Math.toRadians(r0.f12391t)));
    }

    public int C() {
        return this.f12347a.f12389r;
    }

    public m D() {
        return this.f12347a.f12372a;
    }

    public ColorStateList E() {
        return this.f12347a.f12376e;
    }

    public float G() {
        return this.f12347a.f12383l;
    }

    public ColorStateList H() {
        return this.f12347a.f12378g;
    }

    public float I() {
        return this.f12347a.f12372a.r().a(u());
    }

    public float J() {
        return this.f12347a.f12372a.t().a(u());
    }

    public float K() {
        return this.f12347a.f12387p;
    }

    public float L() {
        return w() + K();
    }

    public void P(Context context) {
        this.f12347a.f12373b = new o2.a(context);
        o0();
    }

    public boolean R() {
        o2.a aVar = this.f12347a.f12373b;
        return aVar != null && aVar.e();
    }

    public boolean S() {
        return this.f12347a.f12372a.u(u());
    }

    public boolean W() {
        return (S() || this.f12353g.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void X(float f7) {
        setShapeAppearanceModel(this.f12347a.f12372a.w(f7));
    }

    public void Y(v2.c cVar) {
        setShapeAppearanceModel(this.f12347a.f12372a.x(cVar));
    }

    public void Z(float f7) {
        c cVar = this.f12347a;
        if (cVar.f12386o != f7) {
            cVar.f12386o = f7;
            o0();
        }
    }

    public void a0(ColorStateList colorStateList) {
        c cVar = this.f12347a;
        if (cVar.f12375d != colorStateList) {
            cVar.f12375d = colorStateList;
            onStateChange(getState());
        }
    }

    public void b0(float f7) {
        c cVar = this.f12347a;
        if (cVar.f12382k != f7) {
            cVar.f12382k = f7;
            this.f12351e = true;
            invalidateSelf();
        }
    }

    public void c0(int i7, int i8, int i9, int i10) {
        c cVar = this.f12347a;
        if (cVar.f12380i == null) {
            cVar.f12380i = new Rect();
        }
        this.f12347a.f12380i.set(i7, i8, i9, i10);
        invalidateSelf();
    }

    public void d0(Paint.Style style) {
        this.f12347a.f12393v = style;
        Q();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f12360n.setColorFilter(this.f12365s);
        int alpha = this.f12360n.getAlpha();
        this.f12360n.setAlpha(U(alpha, this.f12347a.f12384m));
        this.f12361o.setColorFilter(this.f12366t);
        this.f12361o.setStrokeWidth(this.f12347a.f12383l);
        int alpha2 = this.f12361o.getAlpha();
        this.f12361o.setAlpha(U(alpha2, this.f12347a.f12384m));
        if (this.f12351e) {
            i();
            g(u(), this.f12353g);
            this.f12351e = false;
        }
        T(canvas);
        if (N()) {
            o(canvas);
        }
        if (O()) {
            r(canvas);
        }
        this.f12360n.setAlpha(alpha);
        this.f12361o.setAlpha(alpha2);
    }

    public void e0(float f7) {
        c cVar = this.f12347a;
        if (cVar.f12385n != f7) {
            cVar.f12385n = f7;
            o0();
        }
    }

    public void f0(boolean z7) {
        this.f12368v = z7;
    }

    public void g0(int i7) {
        this.f12362p.d(i7);
        this.f12347a.f12392u = false;
        Q();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f12347a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f12347a.f12388q == 2) {
            return;
        }
        if (S()) {
            outline.setRoundRect(getBounds(), I() * this.f12347a.f12382k);
            return;
        }
        g(u(), this.f12353g);
        if (this.f12353g.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(this.f12353g);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f12347a.f12380i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f12357k.set(getBounds());
        g(u(), this.f12353g);
        this.f12358l.setPath(this.f12353g, this.f12357k);
        this.f12357k.op(this.f12358l, Region.Op.DIFFERENCE);
        return this.f12357k;
    }

    protected final void h(RectF rectF, Path path) {
        n nVar = this.f12364r;
        c cVar = this.f12347a;
        nVar.e(cVar.f12372a, cVar.f12382k, rectF, this.f12363q, path);
    }

    public void h0(int i7) {
        c cVar = this.f12347a;
        if (cVar.f12388q != i7) {
            cVar.f12388q = i7;
            Q();
        }
    }

    public void i0(float f7, int i7) {
        l0(f7);
        k0(ColorStateList.valueOf(i7));
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f12351e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.f12347a.f12378g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.f12347a.f12377f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.f12347a.f12376e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.f12347a.f12375d) != null && colorStateList4.isStateful())));
    }

    public void j0(float f7, ColorStateList colorStateList) {
        l0(f7);
        k0(colorStateList);
    }

    public void k0(ColorStateList colorStateList) {
        c cVar = this.f12347a;
        if (cVar.f12376e != colorStateList) {
            cVar.f12376e = colorStateList;
            onStateChange(getState());
        }
    }

    protected int l(int i7) {
        float fL = L() + z();
        o2.a aVar = this.f12347a.f12373b;
        return aVar != null ? aVar.c(i7, fL) : i7;
    }

    public void l0(float f7) {
        this.f12347a.f12383l = f7;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f12347a = new c(this.f12347a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f12351e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.j.b
    protected boolean onStateChange(int[] iArr) {
        boolean z7 = m0(iArr) || n0();
        if (z7) {
            invalidateSelf();
        }
        return z7;
    }

    protected void p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        q(canvas, paint, path, this.f12347a.f12372a, rectF);
    }

    public float s() {
        return this.f12347a.f12372a.j().a(u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        c cVar = this.f12347a;
        if (cVar.f12384m != i7) {
            cVar.f12384m = i7;
            Q();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f12347a.f12374c = colorFilter;
        Q();
    }

    @Override // v2.p
    public void setShapeAppearanceModel(m mVar) {
        this.f12347a.f12372a = mVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTint(int i7) {
        setTintList(ColorStateList.valueOf(i7));
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintList(ColorStateList colorStateList) {
        this.f12347a.f12378g = colorStateList;
        n0();
        Q();
    }

    @Override // android.graphics.drawable.Drawable, androidx.core.graphics.drawable.TintAwareDrawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f12347a;
        if (cVar.f12379h != mode) {
            cVar.f12379h = mode;
            n0();
            Q();
        }
    }

    public float t() {
        return this.f12347a.f12372a.l().a(u());
    }

    protected RectF u() {
        this.f12355i.set(getBounds());
        return this.f12355i;
    }

    public float w() {
        return this.f12347a.f12386o;
    }

    public ColorStateList x() {
        return this.f12347a.f12375d;
    }

    public float y() {
        return this.f12347a.f12382k;
    }

    public float z() {
        return this.f12347a.f12385n;
    }

    public h() {
        this(new m());
    }

    public h(Context context, AttributeSet attributeSet, int i7, int i8) {
        this(m.e(context, attributeSet, i7, i8).m());
    }

    public h(m mVar) {
        this(new c(mVar, null));
    }

    private h(c cVar) {
        this.f12348b = new o.g[4];
        this.f12349c = new o.g[4];
        this.f12350d = new BitSet(8);
        this.f12352f = new Matrix();
        this.f12353g = new Path();
        this.f12354h = new Path();
        this.f12355i = new RectF();
        this.f12356j = new RectF();
        this.f12357k = new Region();
        this.f12358l = new Region();
        Paint paint = new Paint(1);
        this.f12360n = paint;
        Paint paint2 = new Paint(1);
        this.f12361o = paint2;
        this.f12362p = new u2.a();
        this.f12364r = Looper.getMainLooper().getThread() == Thread.currentThread() ? n.k() : new n();
        this.f12367u = new RectF();
        this.f12368v = true;
        this.f12347a = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        Paint paint3 = f12346x;
        paint3.setColor(-1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        n0();
        m0(getState());
        this.f12363q = new a();
    }

    static final class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public m f12372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public o2.a f12373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ColorFilter f12374c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ColorStateList f12375d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ColorStateList f12376e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ColorStateList f12377f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ColorStateList f12378g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f12379h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Rect f12380i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f12381j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f12382k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f12383l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f12384m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f12385n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f12386o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f12387p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f12388q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f12389r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f12390s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public int f12391t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f12392u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public Paint.Style f12393v;

        public c(m mVar, o2.a aVar) {
            this.f12375d = null;
            this.f12376e = null;
            this.f12377f = null;
            this.f12378g = null;
            this.f12379h = PorterDuff.Mode.SRC_IN;
            this.f12380i = null;
            this.f12381j = 1.0f;
            this.f12382k = 1.0f;
            this.f12384m = 255;
            this.f12385n = 0.0f;
            this.f12386o = 0.0f;
            this.f12387p = 0.0f;
            this.f12388q = 0;
            this.f12389r = 0;
            this.f12390s = 0;
            this.f12391t = 0;
            this.f12392u = false;
            this.f12393v = Paint.Style.FILL_AND_STROKE;
            this.f12372a = mVar;
            this.f12373b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h hVar = new h(this, null);
            hVar.f12351e = true;
            return hVar;
        }

        public c(c cVar) {
            this.f12375d = null;
            this.f12376e = null;
            this.f12377f = null;
            this.f12378g = null;
            this.f12379h = PorterDuff.Mode.SRC_IN;
            this.f12380i = null;
            this.f12381j = 1.0f;
            this.f12382k = 1.0f;
            this.f12384m = 255;
            this.f12385n = 0.0f;
            this.f12386o = 0.0f;
            this.f12387p = 0.0f;
            this.f12388q = 0;
            this.f12389r = 0;
            this.f12390s = 0;
            this.f12391t = 0;
            this.f12392u = false;
            this.f12393v = Paint.Style.FILL_AND_STROKE;
            this.f12372a = cVar.f12372a;
            this.f12373b = cVar.f12373b;
            this.f12383l = cVar.f12383l;
            this.f12374c = cVar.f12374c;
            this.f12375d = cVar.f12375d;
            this.f12376e = cVar.f12376e;
            this.f12379h = cVar.f12379h;
            this.f12378g = cVar.f12378g;
            this.f12384m = cVar.f12384m;
            this.f12381j = cVar.f12381j;
            this.f12390s = cVar.f12390s;
            this.f12388q = cVar.f12388q;
            this.f12392u = cVar.f12392u;
            this.f12382k = cVar.f12382k;
            this.f12385n = cVar.f12385n;
            this.f12386o = cVar.f12386o;
            this.f12387p = cVar.f12387p;
            this.f12389r = cVar.f12389r;
            this.f12391t = cVar.f12391t;
            this.f12377f = cVar.f12377f;
            this.f12393v = cVar.f12393v;
            if (cVar.f12380i != null) {
                this.f12380i = new Rect(cVar.f12380i);
            }
        }
    }
}
