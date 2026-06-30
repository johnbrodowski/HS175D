package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$plurals;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.j;
import com.google.android.material.internal.m;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import s2.c;
import s2.d;
import v2.h;

/* JADX INFO: loaded from: classes.dex */
public class BadgeDrawable extends Drawable implements j.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f1501q = R$style.Widget_MaterialComponents_Badge;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f1502r = R$attr.badgeStyle;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f1503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f1504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f1505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f1506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f1507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f1508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f1509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final SavedState f1510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f1511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f1512j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1513k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f1514l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f1515m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f1516n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private WeakReference f1517o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private WeakReference f1518p;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f1533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FrameLayout f1534b;

        a(View view, FrameLayout frameLayout) {
            this.f1533a = view;
            this.f1534b = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            BadgeDrawable.this.F(this.f1533a, this.f1534b);
        }
    }

    private BadgeDrawable(Context context) {
        this.f1503a = new WeakReference(context);
        m.c(context);
        Resources resources = context.getResources();
        this.f1506d = new Rect();
        this.f1504b = new h();
        this.f1507e = resources.getDimensionPixelSize(R$dimen.mtrl_badge_radius);
        this.f1509g = resources.getDimensionPixelSize(R$dimen.mtrl_badge_long_text_horizontal_padding);
        this.f1508f = resources.getDimensionPixelSize(R$dimen.mtrl_badge_with_text_radius);
        j jVar = new j(this);
        this.f1505c = jVar;
        jVar.e().setTextAlign(Paint.Align.CENTER);
        this.f1510h = new SavedState(context);
        A(R$style.TextAppearance_MaterialComponents_Badge);
    }

    private void A(int i7) {
        Context context = (Context) this.f1503a.get();
        if (context == null) {
            return;
        }
        z(new d(context, i7));
    }

    private void D(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != R$id.mtrl_anchor_parent) {
            WeakReference weakReference = this.f1518p;
            if (weakReference == null || weakReference.get() != viewGroup) {
                E(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(R$id.mtrl_anchor_parent);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int iIndexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(iIndexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, iIndexOfChild);
                this.f1518p = new WeakReference(frameLayout);
                frameLayout.post(new a(view, frameLayout));
            }
        }
    }

    private static void E(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    private void G() {
        Context context = (Context) this.f1503a.get();
        WeakReference weakReference = this.f1517o;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f1506d);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference weakReference2 = this.f1518p;
        ViewGroup viewGroup = weakReference2 != null ? (FrameLayout) weakReference2.get() : null;
        if (viewGroup != null || com.google.android.material.badge.a.f1536a) {
            if (viewGroup == null) {
                viewGroup = (ViewGroup) view.getParent();
            }
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        }
        b(context, rect2, view);
        com.google.android.material.badge.a.f(this.f1506d, this.f1511i, this.f1512j, this.f1515m, this.f1516n);
        this.f1504b.X(this.f1514l);
        if (rect.equals(this.f1506d)) {
            return;
        }
        this.f1504b.setBounds(this.f1506d);
    }

    private void H() {
        this.f1513k = ((int) Math.pow(10.0d, ((double) k()) - 1.0d)) - 1;
    }

    private void b(Context context, Rect rect, View view) {
        int i7 = this.f1510h.f1530l + this.f1510h.f1532n;
        int i8 = this.f1510h.f1527i;
        if (i8 == 8388691 || i8 == 8388693) {
            this.f1512j = rect.bottom - i7;
        } else {
            this.f1512j = rect.top + i7;
        }
        if (l() <= 9) {
            float f7 = !n() ? this.f1507e : this.f1508f;
            this.f1514l = f7;
            this.f1516n = f7;
            this.f1515m = f7;
        } else {
            float f8 = this.f1508f;
            this.f1514l = f8;
            this.f1516n = f8;
            this.f1515m = (this.f1505c.f(g()) / 2.0f) + this.f1509g;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(n() ? R$dimen.mtrl_badge_text_horizontal_edge_offset : R$dimen.mtrl_badge_horizontal_edge_offset);
        int i9 = this.f1510h.f1529k + this.f1510h.f1531m;
        int i10 = this.f1510h.f1527i;
        if (i10 == 8388659 || i10 == 8388691) {
            this.f1511i = ViewCompat.getLayoutDirection(view) == 0 ? (rect.left - this.f1515m) + dimensionPixelSize + i9 : ((rect.right + this.f1515m) - dimensionPixelSize) - i9;
        } else {
            this.f1511i = ViewCompat.getLayoutDirection(view) == 0 ? ((rect.right + this.f1515m) - dimensionPixelSize) - i9 : (rect.left - this.f1515m) + dimensionPixelSize + i9;
        }
    }

    public static BadgeDrawable c(Context context) {
        return d(context, null, f1502r, f1501q);
    }

    private static BadgeDrawable d(Context context, AttributeSet attributeSet, int i7, int i8) {
        BadgeDrawable badgeDrawable = new BadgeDrawable(context);
        badgeDrawable.o(context, attributeSet, i7, i8);
        return badgeDrawable;
    }

    static BadgeDrawable e(Context context, SavedState savedState) {
        BadgeDrawable badgeDrawable = new BadgeDrawable(context);
        badgeDrawable.q(savedState);
        return badgeDrawable;
    }

    private void f(Canvas canvas) {
        Rect rect = new Rect();
        String strG = g();
        this.f1505c.e().getTextBounds(strG, 0, strG.length(), rect);
        canvas.drawText(strG, this.f1511i, this.f1512j + (rect.height() / 2), this.f1505c.e());
    }

    private String g() {
        if (l() <= this.f1513k) {
            return NumberFormat.getInstance().format(l());
        }
        Context context = (Context) this.f1503a.get();
        return context == null ? "" : context.getString(R$string.mtrl_exceed_max_badge_number_suffix, Integer.valueOf(this.f1513k), "+");
    }

    private void o(Context context, AttributeSet attributeSet, int i7, int i8) {
        TypedArray typedArrayH = m.h(context, attributeSet, R$styleable.Badge, i7, i8, new int[0]);
        x(typedArrayH.getInt(R$styleable.Badge_maxCharacterCount, 4));
        int i9 = R$styleable.Badge_number;
        if (typedArrayH.hasValue(i9)) {
            y(typedArrayH.getInt(i9, 0));
        }
        t(p(context, typedArrayH, R$styleable.Badge_backgroundColor));
        int i10 = R$styleable.Badge_badgeTextColor;
        if (typedArrayH.hasValue(i10)) {
            v(p(context, typedArrayH, i10));
        }
        u(typedArrayH.getInt(R$styleable.Badge_badgeGravity, 8388661));
        w(typedArrayH.getDimensionPixelOffset(R$styleable.Badge_horizontalOffset, 0));
        B(typedArrayH.getDimensionPixelOffset(R$styleable.Badge_verticalOffset, 0));
        typedArrayH.recycle();
    }

    private static int p(Context context, TypedArray typedArray, int i7) {
        return c.a(context, typedArray, i7).getDefaultColor();
    }

    private void q(SavedState savedState) {
        x(savedState.f1523e);
        if (savedState.f1522d != -1) {
            y(savedState.f1522d);
        }
        t(savedState.f1519a);
        v(savedState.f1520b);
        u(savedState.f1527i);
        w(savedState.f1529k);
        B(savedState.f1530l);
        r(savedState.f1531m);
        s(savedState.f1532n);
        C(savedState.f1528j);
    }

    private void z(d dVar) {
        Context context;
        if (this.f1505c.d() == dVar || (context = (Context) this.f1503a.get()) == null) {
            return;
        }
        this.f1505c.h(dVar, context);
        G();
    }

    public void B(int i7) {
        this.f1510h.f1530l = i7;
        G();
    }

    public void C(boolean z7) {
        setVisible(z7, false);
        this.f1510h.f1528j = z7;
        if (!com.google.android.material.badge.a.f1536a || i() == null || z7) {
            return;
        }
        ((ViewGroup) i().getParent()).invalidate();
    }

    public void F(View view, FrameLayout frameLayout) {
        this.f1517o = new WeakReference(view);
        boolean z7 = com.google.android.material.badge.a.f1536a;
        if (z7 && frameLayout == null) {
            D(view);
        } else {
            this.f1518p = new WeakReference(frameLayout);
        }
        if (!z7) {
            E(view);
        }
        G();
        invalidateSelf();
    }

    @Override // com.google.android.material.internal.j.b
    public void a() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f1504b.draw(canvas);
        if (n()) {
            f(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f1510h.f1521c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f1506d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f1506d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public CharSequence h() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!n()) {
            return this.f1510h.f1524f;
        }
        if (this.f1510h.f1525g <= 0 || (context = (Context) this.f1503a.get()) == null) {
            return null;
        }
        return l() <= this.f1513k ? context.getResources().getQuantityString(this.f1510h.f1525g, l(), Integer.valueOf(l())) : context.getString(this.f1510h.f1526h, Integer.valueOf(this.f1513k));
    }

    public FrameLayout i() {
        WeakReference weakReference = this.f1518p;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public int j() {
        return this.f1510h.f1529k;
    }

    public int k() {
        return this.f1510h.f1523e;
    }

    public int l() {
        if (n()) {
            return this.f1510h.f1522d;
        }
        return 0;
    }

    public SavedState m() {
        return this.f1510h;
    }

    public boolean n() {
        return this.f1510h.f1522d != -1;
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.j.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    void r(int i7) {
        this.f1510h.f1531m = i7;
        G();
    }

    void s(int i7) {
        this.f1510h.f1532n = i7;
        G();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i7) {
        this.f1510h.f1521c = i7;
        this.f1505c.e().setAlpha(i7);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void t(int i7) {
        this.f1510h.f1519a = i7;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i7);
        if (this.f1504b.x() != colorStateListValueOf) {
            this.f1504b.a0(colorStateListValueOf);
            invalidateSelf();
        }
    }

    public void u(int i7) {
        if (this.f1510h.f1527i != i7) {
            this.f1510h.f1527i = i7;
            WeakReference weakReference = this.f1517o;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            View view = (View) this.f1517o.get();
            WeakReference weakReference2 = this.f1518p;
            F(view, weakReference2 != null ? (FrameLayout) weakReference2.get() : null);
        }
    }

    public void v(int i7) {
        this.f1510h.f1520b = i7;
        if (this.f1505c.e().getColor() != i7) {
            this.f1505c.e().setColor(i7);
            invalidateSelf();
        }
    }

    public void w(int i7) {
        this.f1510h.f1529k = i7;
        G();
    }

    public void x(int i7) {
        if (this.f1510h.f1523e != i7) {
            this.f1510h.f1523e = i7;
            H();
            this.f1505c.i(true);
            G();
            invalidateSelf();
        }
    }

    public void y(int i7) {
        int iMax = Math.max(0, i7);
        if (this.f1510h.f1522d != iMax) {
            this.f1510h.f1522d = iMax;
            this.f1505c.i(true);
            G();
            invalidateSelf();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f1519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1521c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1522d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1523e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private CharSequence f1524f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f1525g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f1526h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f1527i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f1528j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f1529k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f1530l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f1531m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f1532n;

        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i7) {
                return new SavedState[i7];
            }
        }

        public SavedState(Context context) {
            this.f1521c = 255;
            this.f1522d = -1;
            this.f1520b = new d(context, R$style.TextAppearance_MaterialComponents_Badge).f10491a.getDefaultColor();
            this.f1524f = context.getString(R$string.mtrl_badge_numberless_content_description);
            this.f1525g = R$plurals.mtrl_badge_content_description;
            this.f1526h = R$string.mtrl_exceed_max_badge_number_content_description;
            this.f1528j = true;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            parcel.writeInt(this.f1519a);
            parcel.writeInt(this.f1520b);
            parcel.writeInt(this.f1521c);
            parcel.writeInt(this.f1522d);
            parcel.writeInt(this.f1523e);
            parcel.writeString(this.f1524f.toString());
            parcel.writeInt(this.f1525g);
            parcel.writeInt(this.f1527i);
            parcel.writeInt(this.f1529k);
            parcel.writeInt(this.f1530l);
            parcel.writeInt(this.f1531m);
            parcel.writeInt(this.f1532n);
            parcel.writeInt(this.f1528j ? 1 : 0);
        }

        protected SavedState(Parcel parcel) {
            this.f1521c = 255;
            this.f1522d = -1;
            this.f1519a = parcel.readInt();
            this.f1520b = parcel.readInt();
            this.f1521c = parcel.readInt();
            this.f1522d = parcel.readInt();
            this.f1523e = parcel.readInt();
            this.f1524f = parcel.readString();
            this.f1525g = parcel.readInt();
            this.f1527i = parcel.readInt();
            this.f1529k = parcel.readInt();
            this.f1530l = parcel.readInt();
            this.f1531m = parcel.readInt();
            this.f1532n = parcel.readInt();
            this.f1528j = parcel.readInt() != 0;
        }
    }
}
