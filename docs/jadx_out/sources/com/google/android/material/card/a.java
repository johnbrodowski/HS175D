package com.google.android.material.card;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import s2.c;
import t2.b;
import v2.d;
import v2.e;
import v2.h;
import v2.l;
import v2.m;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int[] f1738t = {R.attr.state_checked};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final double f1739u = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialCardView f1740a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f1742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h f1743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f1745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f1746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Drawable f1747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f1748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f1749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f1750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private m f1751l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ColorStateList f1752m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Drawable f1753n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private LayerDrawable f1754o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private h f1755p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private h f1756q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f1758s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f1741b = new Rect();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f1757r = false;

    /* JADX INFO: renamed from: com.google.android.material.card.a$a, reason: collision with other inner class name */
    class C0018a extends InsetDrawable {
        C0018a(Drawable drawable, int i7, int i8, int i9, int i10) {
            super(drawable, i7, i8, i9, i10);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    public a(MaterialCardView materialCardView, AttributeSet attributeSet, int i7, int i8) {
        this.f1740a = materialCardView;
        h hVar = new h(materialCardView.getContext(), attributeSet, i7, i8);
        this.f1742c = hVar;
        hVar.P(materialCardView.getContext());
        hVar.g0(-12303292);
        m.b bVarV = hVar.D().v();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, R$styleable.CardView, i7, R$style.CardView);
        int i9 = R$styleable.CardView_cardCornerRadius;
        if (typedArrayObtainStyledAttributes.hasValue(i9)) {
            bVarV.o(typedArrayObtainStyledAttributes.getDimension(i9, 0.0f));
        }
        this.f1743d = new h();
        R(bVarV.m());
        typedArrayObtainStyledAttributes.recycle();
    }

    private Drawable B(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.f1740a.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(d());
            iCeil = (int) Math.ceil(c());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new C0018a(drawable, iCeil, iCeil2, iCeil, iCeil2);
    }

    private boolean V() {
        return this.f1740a.getPreventCornerOverlap() && !e();
    }

    private boolean W() {
        return this.f1740a.getPreventCornerOverlap() && e() && this.f1740a.getUseCompatPadding();
    }

    private float a() {
        return Math.max(Math.max(b(this.f1751l.q(), this.f1742c.I()), b(this.f1751l.s(), this.f1742c.J())), Math.max(b(this.f1751l.k(), this.f1742c.t()), b(this.f1751l.i(), this.f1742c.s())));
    }

    private void a0(Drawable drawable) {
        if (this.f1740a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.f1740a.getForeground()).setDrawable(drawable);
        } else {
            this.f1740a.setForeground(B(drawable));
        }
    }

    private float b(d dVar, float f7) {
        if (dVar instanceof l) {
            return (float) ((1.0d - f1739u) * ((double) f7));
        }
        if (dVar instanceof e) {
            return f7 / 2.0f;
        }
        return 0.0f;
    }

    private float c() {
        return this.f1740a.getMaxCardElevation() + (W() ? a() : 0.0f);
    }

    private void c0() {
        Drawable drawable;
        if (b.f10763a && (drawable = this.f1753n) != null) {
            ((RippleDrawable) drawable).setColor(this.f1749j);
            return;
        }
        h hVar = this.f1755p;
        if (hVar != null) {
            hVar.a0(this.f1749j);
        }
    }

    private float d() {
        return (this.f1740a.getMaxCardElevation() * 1.5f) + (W() ? a() : 0.0f);
    }

    private boolean e() {
        return this.f1742c.S();
    }

    private Drawable f() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable drawable = this.f1748i;
        if (drawable != null) {
            stateListDrawable.addState(f1738t, drawable);
        }
        return stateListDrawable;
    }

    private Drawable g() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        h hVarI = i();
        this.f1755p = hVarI;
        hVarI.a0(this.f1749j);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, this.f1755p);
        return stateListDrawable;
    }

    private Drawable h() {
        if (!b.f10763a) {
            return g();
        }
        this.f1756q = i();
        return new RippleDrawable(this.f1749j, null, this.f1756q);
    }

    private h i() {
        return new h(this.f1751l);
    }

    private Drawable r() {
        if (this.f1753n == null) {
            this.f1753n = h();
        }
        if (this.f1754o == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f1753n, this.f1743d, f()});
            this.f1754o = layerDrawable;
            layerDrawable.setId(2, R$id.mtrl_card_checked_layer_id);
        }
        return this.f1754o;
    }

    private float t() {
        if (this.f1740a.getPreventCornerOverlap() && this.f1740a.getUseCompatPadding()) {
            return (float) ((1.0d - f1739u) * ((double) this.f1740a.getCardViewRadius()));
        }
        return 0.0f;
    }

    Rect A() {
        return this.f1741b;
    }

    boolean C() {
        return this.f1757r;
    }

    boolean D() {
        return this.f1758s;
    }

    void E(TypedArray typedArray) {
        ColorStateList colorStateListA = c.a(this.f1740a.getContext(), typedArray, R$styleable.MaterialCardView_strokeColor);
        this.f1752m = colorStateListA;
        if (colorStateListA == null) {
            this.f1752m = ColorStateList.valueOf(-1);
        }
        this.f1746g = typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_strokeWidth, 0);
        boolean z7 = typedArray.getBoolean(R$styleable.MaterialCardView_android_checkable, false);
        this.f1758s = z7;
        this.f1740a.setLongClickable(z7);
        this.f1750k = c.a(this.f1740a.getContext(), typedArray, R$styleable.MaterialCardView_checkedIconTint);
        K(c.d(this.f1740a.getContext(), typedArray, R$styleable.MaterialCardView_checkedIcon));
        M(typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconSize, 0));
        L(typedArray.getDimensionPixelSize(R$styleable.MaterialCardView_checkedIconMargin, 0));
        ColorStateList colorStateListA2 = c.a(this.f1740a.getContext(), typedArray, R$styleable.MaterialCardView_rippleColor);
        this.f1749j = colorStateListA2;
        if (colorStateListA2 == null) {
            this.f1749j = ColorStateList.valueOf(l2.a.d(this.f1740a, R$attr.colorControlHighlight));
        }
        I(c.a(this.f1740a.getContext(), typedArray, R$styleable.MaterialCardView_cardForegroundColor));
        c0();
        Z();
        d0();
        this.f1740a.setBackgroundInternal(B(this.f1742c));
        Drawable drawableR = this.f1740a.isClickable() ? r() : this.f1743d;
        this.f1747h = drawableR;
        this.f1740a.setForeground(B(drawableR));
    }

    void F(int i7, int i8) {
        int i9;
        int i10;
        if (this.f1754o != null) {
            int i11 = this.f1744e;
            int i12 = this.f1745f;
            int iCeil = (i7 - i11) - i12;
            int iCeil2 = (i8 - i11) - i12;
            if (this.f1740a.getUseCompatPadding()) {
                iCeil2 -= (int) Math.ceil(d() * 2.0f);
                iCeil -= (int) Math.ceil(c() * 2.0f);
            }
            int i13 = iCeil2;
            int i14 = this.f1744e;
            if (ViewCompat.getLayoutDirection(this.f1740a) == 1) {
                i10 = iCeil;
                i9 = i14;
            } else {
                i9 = iCeil;
                i10 = i14;
            }
            this.f1754o.setLayerInset(2, i9, this.f1744e, i10, i13);
        }
    }

    void G(boolean z7) {
        this.f1757r = z7;
    }

    void H(ColorStateList colorStateList) {
        this.f1742c.a0(colorStateList);
    }

    void I(ColorStateList colorStateList) {
        h hVar = this.f1743d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        hVar.a0(colorStateList);
    }

    void J(boolean z7) {
        this.f1758s = z7;
    }

    void K(Drawable drawable) {
        this.f1748i = drawable;
        if (drawable != null) {
            Drawable drawableWrap = DrawableCompat.wrap(drawable.mutate());
            this.f1748i = drawableWrap;
            DrawableCompat.setTintList(drawableWrap, this.f1750k);
        }
        if (this.f1754o != null) {
            this.f1754o.setDrawableByLayerId(R$id.mtrl_card_checked_layer_id, f());
        }
    }

    void L(int i7) {
        this.f1744e = i7;
    }

    void M(int i7) {
        this.f1745f = i7;
    }

    void N(ColorStateList colorStateList) {
        this.f1750k = colorStateList;
        Drawable drawable = this.f1748i;
        if (drawable != null) {
            DrawableCompat.setTintList(drawable, colorStateList);
        }
    }

    void O(float f7) {
        R(this.f1751l.w(f7));
        this.f1747h.invalidateSelf();
        if (W() || V()) {
            Y();
        }
        if (W()) {
            b0();
        }
    }

    void P(float f7) {
        this.f1742c.b0(f7);
        h hVar = this.f1743d;
        if (hVar != null) {
            hVar.b0(f7);
        }
        h hVar2 = this.f1756q;
        if (hVar2 != null) {
            hVar2.b0(f7);
        }
    }

    void Q(ColorStateList colorStateList) {
        this.f1749j = colorStateList;
        c0();
    }

    void R(m mVar) {
        this.f1751l = mVar;
        this.f1742c.setShapeAppearanceModel(mVar);
        this.f1742c.f0(!r0.S());
        h hVar = this.f1743d;
        if (hVar != null) {
            hVar.setShapeAppearanceModel(mVar);
        }
        h hVar2 = this.f1756q;
        if (hVar2 != null) {
            hVar2.setShapeAppearanceModel(mVar);
        }
        h hVar3 = this.f1755p;
        if (hVar3 != null) {
            hVar3.setShapeAppearanceModel(mVar);
        }
    }

    void S(ColorStateList colorStateList) {
        if (this.f1752m == colorStateList) {
            return;
        }
        this.f1752m = colorStateList;
        d0();
    }

    void T(int i7) {
        if (i7 == this.f1746g) {
            return;
        }
        this.f1746g = i7;
        d0();
    }

    void U(int i7, int i8, int i9, int i10) {
        this.f1741b.set(i7, i8, i9, i10);
        Y();
    }

    void X() {
        Drawable drawable = this.f1747h;
        Drawable drawableR = this.f1740a.isClickable() ? r() : this.f1743d;
        this.f1747h = drawableR;
        if (drawable != drawableR) {
            a0(drawableR);
        }
    }

    void Y() {
        int iA = (int) (((V() || W()) ? a() : 0.0f) - t());
        MaterialCardView materialCardView = this.f1740a;
        Rect rect = this.f1741b;
        materialCardView.i(rect.left + iA, rect.top + iA, rect.right + iA, rect.bottom + iA);
    }

    void Z() {
        this.f1742c.Z(this.f1740a.getCardElevation());
    }

    void b0() {
        if (!C()) {
            this.f1740a.setBackgroundInternal(B(this.f1742c));
        }
        this.f1740a.setForeground(B(this.f1747h));
    }

    void d0() {
        this.f1743d.j0(this.f1746g, this.f1752m);
    }

    void j() {
        Drawable drawable = this.f1753n;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i7 = bounds.bottom;
            this.f1753n.setBounds(bounds.left, bounds.top, bounds.right, i7 - 1);
            this.f1753n.setBounds(bounds.left, bounds.top, bounds.right, i7);
        }
    }

    h k() {
        return this.f1742c;
    }

    ColorStateList l() {
        return this.f1742c.x();
    }

    ColorStateList m() {
        return this.f1743d.x();
    }

    Drawable n() {
        return this.f1748i;
    }

    int o() {
        return this.f1744e;
    }

    int p() {
        return this.f1745f;
    }

    ColorStateList q() {
        return this.f1750k;
    }

    float s() {
        return this.f1742c.I();
    }

    float u() {
        return this.f1742c.y();
    }

    ColorStateList v() {
        return this.f1749j;
    }

    m w() {
        return this.f1751l;
    }

    int x() {
        ColorStateList colorStateList = this.f1752m;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    ColorStateList y() {
        return this.f1752m;
    }

    int z() {
        return this.f1746g;
    }
}
