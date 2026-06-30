package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.q;
import s2.c;
import t2.b;
import v2.h;
import v2.m;
import v2.p;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final boolean f1710t = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialButton f1711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m f1712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f1718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuff.Mode f1719i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f1720j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f1721k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f1722l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f1723m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f1724n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f1725o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f1726p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1727q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private LayerDrawable f1728r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f1729s;

    a(MaterialButton materialButton, m mVar) {
        this.f1711a = materialButton;
        this.f1712b = mVar;
    }

    private void E(int i7, int i8) {
        int paddingStart = ViewCompat.getPaddingStart(this.f1711a);
        int paddingTop = this.f1711a.getPaddingTop();
        int paddingEnd = ViewCompat.getPaddingEnd(this.f1711a);
        int paddingBottom = this.f1711a.getPaddingBottom();
        int i9 = this.f1715e;
        int i10 = this.f1716f;
        this.f1716f = i8;
        this.f1715e = i7;
        if (!this.f1725o) {
            F();
        }
        ViewCompat.setPaddingRelative(this.f1711a, paddingStart, (paddingTop + i7) - i9, paddingEnd, (paddingBottom + i8) - i10);
    }

    private void F() {
        this.f1711a.setInternalBackground(a());
        h hVarF = f();
        if (hVarF != null) {
            hVarF.Z(this.f1729s);
        }
    }

    private void G(m mVar) {
        if (f() != null) {
            f().setShapeAppearanceModel(mVar);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(mVar);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(mVar);
        }
    }

    private void H() {
        h hVarF = f();
        h hVarN = n();
        if (hVarF != null) {
            hVarF.j0(this.f1718h, this.f1721k);
            if (hVarN != null) {
                hVarN.i0(this.f1718h, this.f1724n ? l2.a.d(this.f1711a, R$attr.colorSurface) : 0);
            }
        }
    }

    private InsetDrawable I(Drawable drawable) {
        return new InsetDrawable(drawable, this.f1713c, this.f1715e, this.f1714d, this.f1716f);
    }

    private Drawable a() {
        h hVar = new h(this.f1712b);
        hVar.P(this.f1711a.getContext());
        DrawableCompat.setTintList(hVar, this.f1720j);
        PorterDuff.Mode mode = this.f1719i;
        if (mode != null) {
            DrawableCompat.setTintMode(hVar, mode);
        }
        hVar.j0(this.f1718h, this.f1721k);
        h hVar2 = new h(this.f1712b);
        hVar2.setTint(0);
        hVar2.i0(this.f1718h, this.f1724n ? l2.a.d(this.f1711a, R$attr.colorSurface) : 0);
        if (f1710t) {
            h hVar3 = new h(this.f1712b);
            this.f1723m = hVar3;
            DrawableCompat.setTint(hVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(b.d(this.f1722l), I(new LayerDrawable(new Drawable[]{hVar2, hVar})), this.f1723m);
            this.f1728r = rippleDrawable;
            return rippleDrawable;
        }
        t2.a aVar = new t2.a(this.f1712b);
        this.f1723m = aVar;
        DrawableCompat.setTintList(aVar, b.d(this.f1722l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{hVar2, hVar, this.f1723m});
        this.f1728r = layerDrawable;
        return I(layerDrawable);
    }

    private h g(boolean z7) {
        LayerDrawable layerDrawable = this.f1728r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return f1710t ? (h) ((LayerDrawable) ((InsetDrawable) this.f1728r.getDrawable(0)).getDrawable()).getDrawable(!z7 ? 1 : 0) : (h) this.f1728r.getDrawable(!z7 ? 1 : 0);
    }

    private h n() {
        return g(true);
    }

    void A(ColorStateList colorStateList) {
        if (this.f1721k != colorStateList) {
            this.f1721k = colorStateList;
            H();
        }
    }

    void B(int i7) {
        if (this.f1718h != i7) {
            this.f1718h = i7;
            H();
        }
    }

    void C(ColorStateList colorStateList) {
        if (this.f1720j != colorStateList) {
            this.f1720j = colorStateList;
            if (f() != null) {
                DrawableCompat.setTintList(f(), this.f1720j);
            }
        }
    }

    void D(PorterDuff.Mode mode) {
        if (this.f1719i != mode) {
            this.f1719i = mode;
            if (f() == null || this.f1719i == null) {
                return;
            }
            DrawableCompat.setTintMode(f(), this.f1719i);
        }
    }

    int b() {
        return this.f1717g;
    }

    public int c() {
        return this.f1716f;
    }

    public int d() {
        return this.f1715e;
    }

    public p e() {
        LayerDrawable layerDrawable = this.f1728r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f1728r.getNumberOfLayers() > 2 ? (p) this.f1728r.getDrawable(2) : (p) this.f1728r.getDrawable(1);
    }

    h f() {
        return g(false);
    }

    ColorStateList h() {
        return this.f1722l;
    }

    m i() {
        return this.f1712b;
    }

    ColorStateList j() {
        return this.f1721k;
    }

    int k() {
        return this.f1718h;
    }

    ColorStateList l() {
        return this.f1720j;
    }

    PorterDuff.Mode m() {
        return this.f1719i;
    }

    boolean o() {
        return this.f1725o;
    }

    boolean p() {
        return this.f1727q;
    }

    void q(TypedArray typedArray) {
        this.f1713c = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetLeft, 0);
        this.f1714d = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetRight, 0);
        this.f1715e = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetTop, 0);
        this.f1716f = typedArray.getDimensionPixelOffset(R$styleable.MaterialButton_android_insetBottom, 0);
        int i7 = R$styleable.MaterialButton_cornerRadius;
        if (typedArray.hasValue(i7)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(i7, -1);
            this.f1717g = dimensionPixelSize;
            y(this.f1712b.w(dimensionPixelSize));
            this.f1726p = true;
        }
        this.f1718h = typedArray.getDimensionPixelSize(R$styleable.MaterialButton_strokeWidth, 0);
        this.f1719i = q.i(typedArray.getInt(R$styleable.MaterialButton_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.f1720j = c.a(this.f1711a.getContext(), typedArray, R$styleable.MaterialButton_backgroundTint);
        this.f1721k = c.a(this.f1711a.getContext(), typedArray, R$styleable.MaterialButton_strokeColor);
        this.f1722l = c.a(this.f1711a.getContext(), typedArray, R$styleable.MaterialButton_rippleColor);
        this.f1727q = typedArray.getBoolean(R$styleable.MaterialButton_android_checkable, false);
        this.f1729s = typedArray.getDimensionPixelSize(R$styleable.MaterialButton_elevation, 0);
        int paddingStart = ViewCompat.getPaddingStart(this.f1711a);
        int paddingTop = this.f1711a.getPaddingTop();
        int paddingEnd = ViewCompat.getPaddingEnd(this.f1711a);
        int paddingBottom = this.f1711a.getPaddingBottom();
        if (typedArray.hasValue(R$styleable.MaterialButton_android_background)) {
            s();
        } else {
            F();
        }
        ViewCompat.setPaddingRelative(this.f1711a, paddingStart + this.f1713c, paddingTop + this.f1715e, paddingEnd + this.f1714d, paddingBottom + this.f1716f);
    }

    void r(int i7) {
        if (f() != null) {
            f().setTint(i7);
        }
    }

    void s() {
        this.f1725o = true;
        this.f1711a.setSupportBackgroundTintList(this.f1720j);
        this.f1711a.setSupportBackgroundTintMode(this.f1719i);
    }

    void t(boolean z7) {
        this.f1727q = z7;
    }

    void u(int i7) {
        if (this.f1726p && this.f1717g == i7) {
            return;
        }
        this.f1717g = i7;
        this.f1726p = true;
        y(this.f1712b.w(i7));
    }

    public void v(int i7) {
        E(this.f1715e, i7);
    }

    public void w(int i7) {
        E(i7, this.f1716f);
    }

    void x(ColorStateList colorStateList) {
        if (this.f1722l != colorStateList) {
            this.f1722l = colorStateList;
            boolean z7 = f1710t;
            if (z7 && (this.f1711a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f1711a.getBackground()).setColor(b.d(colorStateList));
            } else {
                if (z7 || !(this.f1711a.getBackground() instanceof t2.a)) {
                    return;
                }
                ((t2.a) this.f1711a.getBackground()).setTintList(b.d(colorStateList));
            }
        }
    }

    void y(m mVar) {
        this.f1712b = mVar;
        G(mVar);
    }

    void z(boolean z7) {
        this.f1724n = z7;
        H();
    }
}
