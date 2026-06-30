package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.google.android.material.R$attr;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.chip.a;
import com.google.android.material.internal.m;
import com.google.android.material.internal.q;
import j2.h;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import s2.d;
import s2.f;
import v2.i;
import v2.p;

/* JADX INFO: loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements a.InterfaceC0019a, p {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f1764q = R$style.Widget_MaterialComponents_Chip_Action;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Rect f1765r = new Rect();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[] f1766s = {R.attr.state_selected};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int[] f1767t = {R.attr.state_checkable};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.android.material.chip.a f1768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InsetDrawable f1769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RippleDrawable f1770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f1771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f1772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f1774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1777j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1778k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1779l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final c f1780m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Rect f1781n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final RectF f1782o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final f f1783p;

    class a extends f {
        a() {
        }

        @Override // s2.f
        public void a(int i7) {
        }

        @Override // s2.f
        public void b(Typeface typeface, boolean z7) {
            Chip chip = Chip.this;
            chip.setText(chip.f1768a.Q2() ? Chip.this.f1768a.m1() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }
    }

    class b extends ViewOutlineProvider {
        b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (Chip.this.f1768a != null) {
                Chip.this.f1768a.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    private class c extends ExploreByTouchHelper {
        c(Chip chip) {
            super(chip);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected int getVirtualViewAt(float f7, float f8) {
            return (Chip.this.n() && Chip.this.getCloseIconTouchBounds().contains(f7, f8)) ? 1 : 0;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected void getVisibleVirtualViews(List list) {
            list.add(0);
            if (Chip.this.n() && Chip.this.s() && Chip.this.f1771d != null) {
                list.add(1);
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected boolean onPerformActionForVirtualView(int i7, int i8, Bundle bundle) {
            if (i8 != 16) {
                return false;
            }
            if (i7 == 0) {
                return Chip.this.performClick();
            }
            if (i7 == 1) {
                return Chip.this.t();
            }
            return false;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected void onPopulateNodeForHost(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.setCheckable(Chip.this.r());
            accessibilityNodeInfoCompat.setClickable(Chip.this.isClickable());
            if (Chip.this.r() || Chip.this.isClickable()) {
                accessibilityNodeInfoCompat.setClassName(Chip.this.r() ? "android.widget.CompoundButton" : "android.widget.Button");
            } else {
                accessibilityNodeInfoCompat.setClassName("android.view.View");
            }
            accessibilityNodeInfoCompat.setText(Chip.this.getText());
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected void onPopulateNodeForVirtualView(int i7, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (i7 != 1) {
                accessibilityNodeInfoCompat.setContentDescription("");
                accessibilityNodeInfoCompat.setBoundsInParent(Chip.f1765r);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                accessibilityNodeInfoCompat.setContentDescription(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                accessibilityNodeInfoCompat.setContentDescription(Chip.this.getContext().getString(R$string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            accessibilityNodeInfoCompat.setBoundsInParent(Chip.this.getCloseIconTouchBoundsInt());
            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
            accessibilityNodeInfoCompat.setEnabled(Chip.this.isEnabled());
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        protected void onVirtualViewKeyboardFocusChanged(int i7, boolean z7) {
            if (i7 == 1) {
                Chip.this.f1776i = z7;
                Chip.this.refreshDrawableState();
            }
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    private void A() {
        com.google.android.material.chip.a aVar;
        if (TextUtils.isEmpty(getText()) || (aVar = this.f1768a) == null) {
            return;
        }
        int iO0 = (int) (aVar.O0() + this.f1768a.o1() + this.f1768a.v0());
        int iT0 = (int) (this.f1768a.T0() + this.f1768a.p1() + this.f1768a.r0());
        if (this.f1769b != null) {
            Rect rect = new Rect();
            this.f1769b.getPadding(rect);
            iT0 += rect.left;
            iO0 += rect.right;
        }
        ViewCompat.setPaddingRelative(this, iT0, getPaddingTop(), iO0, getPaddingBottom());
    }

    private void B() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            paint.drawableState = aVar.getState();
        }
        d textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.j(getContext(), paint, this.f1783p);
        }
    }

    private void C(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public RectF getCloseIconTouchBounds() {
        this.f1782o.setEmpty();
        if (n() && this.f1771d != null) {
            this.f1768a.d1(this.f1782o);
        }
        return this.f1782o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.f1781n.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.f1781n;
    }

    @Nullable
    private d getTextAppearance() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.n1();
        }
        return null;
    }

    private void i(com.google.android.material.chip.a aVar) {
        aVar.u2(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    private int[] j() {
        ?? IsEnabled = isEnabled();
        int i7 = IsEnabled;
        if (this.f1776i) {
            i7 = IsEnabled + 1;
        }
        int i8 = i7;
        if (this.f1775h) {
            i8 = i7 + 1;
        }
        int i9 = i8;
        if (this.f1774g) {
            i9 = i8 + 1;
        }
        int i10 = i9;
        if (isChecked()) {
            i10 = i9 + 1;
        }
        int[] iArr = new int[i10];
        int i11 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i11 = 1;
        }
        if (this.f1776i) {
            iArr[i11] = 16842908;
            i11++;
        }
        if (this.f1775h) {
            iArr[i11] = 16843623;
            i11++;
        }
        if (this.f1774g) {
            iArr[i11] = 16842919;
            i11++;
        }
        if (isChecked()) {
            iArr[i11] = 16842913;
        }
        return iArr;
    }

    private void l() {
        if (getBackgroundDrawable() == this.f1769b && this.f1768a.getCallback() == null) {
            this.f1768a.setCallback(this.f1769b);
        }
    }

    private boolean m(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 10) {
            return false;
        }
        try {
            Field declaredField = ExploreByTouchHelper.class.getDeclaredField("mHoveredVirtualViewId");
            declaredField.setAccessible(true);
            if (((Integer) declaredField.get(this.f1780m)).intValue() == Integer.MIN_VALUE) {
                return false;
            }
            Method declaredMethod = ExploreByTouchHelper.class.getDeclaredMethod("updateHoveredVirtualView", Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this.f1780m, Integer.MIN_VALUE);
            return true;
        } catch (IllegalAccessException e8) {
            Log.e("Chip", "Unable to send Accessibility Exit event", e8);
            return false;
        } catch (NoSuchFieldException e9) {
            Log.e("Chip", "Unable to send Accessibility Exit event", e9);
            return false;
        } catch (NoSuchMethodException e10) {
            Log.e("Chip", "Unable to send Accessibility Exit event", e10);
            return false;
        } catch (InvocationTargetException e11) {
            Log.e("Chip", "Unable to send Accessibility Exit event", e11);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        com.google.android.material.chip.a aVar = this.f1768a;
        return (aVar == null || aVar.W0() == null) ? false : true;
    }

    private void o(Context context, AttributeSet attributeSet, int i7) {
        TypedArray typedArrayH = m.h(context, attributeSet, R$styleable.Chip, i7, f1764q, new int[0]);
        this.f1777j = typedArrayH.getBoolean(R$styleable.Chip_ensureMinTouchTargetSize, false);
        this.f1779l = (int) Math.ceil(typedArrayH.getDimension(R$styleable.Chip_chipMinTouchTargetSize, (float) Math.ceil(q.c(getContext(), 48))));
        typedArrayH.recycle();
    }

    private void p() {
        setOutlineProvider(new b());
    }

    private void q(int i7, int i8, int i9, int i10) {
        this.f1769b = new InsetDrawable((Drawable) this.f1768a, i7, i8, i9, i10);
    }

    private void setCloseIconHovered(boolean z7) {
        if (this.f1775h != z7) {
            this.f1775h = z7;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z7) {
        if (this.f1774g != z7) {
            this.f1774g = z7;
            refreshDrawableState();
        }
    }

    private void u() {
        if (this.f1769b != null) {
            this.f1769b = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            y();
        }
    }

    private void w(com.google.android.material.chip.a aVar) {
        if (aVar != null) {
            aVar.u2(null);
        }
    }

    private void x() {
        if (n() && s() && this.f1771d != null) {
            ViewCompat.setAccessibilityDelegate(this, this.f1780m);
        } else {
            ViewCompat.setAccessibilityDelegate(this, null);
        }
    }

    private void y() {
        if (t2.b.f10763a) {
            z();
            return;
        }
        this.f1768a.P2(true);
        ViewCompat.setBackground(this, getBackgroundDrawable());
        A();
        l();
    }

    private void z() {
        this.f1770c = new RippleDrawable(t2.b.d(this.f1768a.k1()), getBackgroundDrawable(), null);
        this.f1768a.P2(false);
        ViewCompat.setBackground(this, this.f1770c);
        A();
    }

    @Override // com.google.android.material.chip.a.InterfaceC0019a
    public void a() {
        k(this.f1779l);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return m(motionEvent) || this.f1780m.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f1780m.dispatchKeyEvent(keyEvent) || this.f1780m.getKeyboardFocusedVirtualViewId() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.chip.a aVar = this.f1768a;
        if ((aVar == null || !aVar.u1()) ? false : this.f1768a.q2(j())) {
            invalidate();
        }
    }

    @Nullable
    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f1769b;
        return insetDrawable == null ? this.f1768a : insetDrawable;
    }

    @Nullable
    public Drawable getCheckedIcon() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.K0();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.L0();
        }
        return null;
    }

    @Nullable
    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.M0();
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return Math.max(0.0f, aVar.N0());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f1768a;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.O0();
        }
        return 0.0f;
    }

    @Nullable
    public Drawable getChipIcon() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.P0();
        }
        return null;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.Q0();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.R0();
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.S0();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.T0();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.U0();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.V0();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    @Nullable
    public Drawable getCloseIcon() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.W0();
        }
        return null;
    }

    @Nullable
    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.X0();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.Y0();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.Z0();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.a1();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.c1();
        }
        return null;
    }

    @Override // android.widget.TextView
    @Nullable
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.g1();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.f1780m.getKeyboardFocusedVirtualViewId() == 1 || this.f1780m.getAccessibilityFocusedVirtualViewId() == 1) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    @Nullable
    public h getHideMotionSpec() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.h1();
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.i1();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.j1();
        }
        return 0.0f;
    }

    @Nullable
    public ColorStateList getRippleColor() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.k1();
        }
        return null;
    }

    @NonNull
    public v2.m getShapeAppearanceModel() {
        return this.f1768a.D();
    }

    @Nullable
    public h getShowMotionSpec() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.l1();
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.o1();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            return aVar.p1();
        }
        return 0.0f;
    }

    public boolean k(int i7) {
        this.f1779l = i7;
        if (!v()) {
            if (this.f1769b != null) {
                u();
            } else {
                y();
            }
            return false;
        }
        int iMax = Math.max(0, i7 - this.f1768a.getIntrinsicHeight());
        int iMax2 = Math.max(0, i7 - this.f1768a.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.f1769b != null) {
                u();
            } else {
                y();
            }
            return false;
        }
        int i8 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i9 = iMax > 0 ? iMax / 2 : 0;
        if (this.f1769b != null) {
            Rect rect = new Rect();
            this.f1769b.getPadding(rect);
            if (rect.top == i9 && rect.bottom == i9 && rect.left == i8 && rect.right == i8) {
                y();
                return true;
            }
        }
        if (getMinHeight() != i7) {
            setMinHeight(i7);
        }
        if (getMinWidth() != i7) {
            setMinWidth(i7);
        }
        q(i8, i9, i8, i9);
        y();
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        i.f(this, this.f1768a);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f1766s);
        }
        if (r()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f1767t);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean z7, int i7, Rect rect) {
        super.onFocusChanged(z7, i7, rect);
        this.f1780m.onFocusChanged(z7, i7, rect);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (r() || isClickable()) {
            accessibilityNodeInfo.setClassName(r() ? "android.widget.CompoundButton" : "android.widget.Button");
        } else {
            accessibilityNodeInfo.setClassName("android.view.View");
        }
        accessibilityNodeInfo.setCheckable(r());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(chipGroup.b(this), 1, chipGroup.c() ? chipGroup.o(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i7) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), PointerIconCompat.TYPE_HAND);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void onRtlPropertiesChanged(int i7) {
        super.onRtlPropertiesChanged(i7);
        if (this.f1778k != i7) {
            this.f1778k = i7;
            A();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (r0 != 3) goto L22;
     */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            int r0 = r6.getActionMasked()
            android.graphics.RectF r1 = r5.getCloseIconTouchBounds()
            float r2 = r6.getX()
            float r3 = r6.getY()
            boolean r1 = r1.contains(r2, r3)
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L3a
            if (r0 == r2) goto L2c
            r4 = 2
            if (r0 == r4) goto L21
            r1 = 3
            if (r0 == r1) goto L35
            goto L40
        L21:
            boolean r0 = r5.f1774g
            if (r0 == 0) goto L40
            if (r1 != 0) goto L2a
            r5.setCloseIconPressed(r3)
        L2a:
            r0 = r2
            goto L41
        L2c:
            boolean r0 = r5.f1774g
            if (r0 == 0) goto L35
            r5.t()
            r0 = r2
            goto L36
        L35:
            r0 = r3
        L36:
            r5.setCloseIconPressed(r3)
            goto L41
        L3a:
            if (r1 == 0) goto L40
            r5.setCloseIconPressed(r2)
            goto L2a
        L40:
            r0 = r3
        L41:
            if (r0 != 0) goto L4b
            boolean r6 = super.onTouchEvent(r6)
            if (r6 == 0) goto L4a
            goto L4b
        L4a:
            r2 = r3
        L4b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.Chip.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean r() {
        com.google.android.material.chip.a aVar = this.f1768a;
        return aVar != null && aVar.t1();
    }

    public boolean s() {
        com.google.android.material.chip.a aVar = this.f1768a;
        return aVar != null && aVar.v1();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f1770c) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f1770c) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i7) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.C1(z7);
        }
    }

    public void setCheckableResource(@BoolRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.D1(i7);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z7) {
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar == null) {
            this.f1773f = z7;
            return;
        }
        if (aVar.t1()) {
            boolean zIsChecked = isChecked();
            super.setChecked(z7);
            if (zIsChecked == z7 || (onCheckedChangeListener = this.f1772e) == null) {
                return;
            }
            onCheckedChangeListener.onCheckedChanged(this, z7);
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.E1(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z7) {
        setCheckedIconVisible(z7);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(@BoolRes int i7) {
        setCheckedIconVisible(i7);
    }

    public void setCheckedIconResource(@DrawableRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.F1(i7);
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.G1(colorStateList);
        }
    }

    public void setCheckedIconTintResource(@ColorRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.H1(i7);
        }
    }

    public void setCheckedIconVisible(@BoolRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.I1(i7);
        }
    }

    public void setChipBackgroundColor(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.K1(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(@ColorRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.L1(i7);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.M1(f7);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(@DimenRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.N1(i7);
        }
    }

    public void setChipDrawable(@NonNull com.google.android.material.chip.a aVar) {
        com.google.android.material.chip.a aVar2 = this.f1768a;
        if (aVar2 != aVar) {
            w(aVar2);
            this.f1768a = aVar;
            aVar.F2(false);
            i(this.f1768a);
            k(this.f1779l);
        }
    }

    public void setChipEndPadding(float f7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.O1(f7);
        }
    }

    public void setChipEndPaddingResource(@DimenRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.P1(i7);
        }
    }

    public void setChipIcon(@Nullable Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.Q1(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z7) {
        setChipIconVisible(z7);
    }

    @Deprecated
    public void setChipIconEnabledResource(@BoolRes int i7) {
        setChipIconVisible(i7);
    }

    public void setChipIconResource(@DrawableRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.R1(i7);
        }
    }

    public void setChipIconSize(float f7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.S1(f7);
        }
    }

    public void setChipIconSizeResource(@DimenRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.T1(i7);
        }
    }

    public void setChipIconTint(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.U1(colorStateList);
        }
    }

    public void setChipIconTintResource(@ColorRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.V1(i7);
        }
    }

    public void setChipIconVisible(@BoolRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.W1(i7);
        }
    }

    public void setChipMinHeight(float f7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.Y1(f7);
        }
    }

    public void setChipMinHeightResource(@DimenRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.Z1(i7);
        }
    }

    public void setChipStartPadding(float f7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.a2(f7);
        }
    }

    public void setChipStartPaddingResource(@DimenRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.b2(i7);
        }
    }

    public void setChipStrokeColor(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.c2(colorStateList);
        }
    }

    public void setChipStrokeColorResource(@ColorRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.d2(i7);
        }
    }

    public void setChipStrokeWidth(float f7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.e2(f7);
        }
    }

    public void setChipStrokeWidthResource(@DimenRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.f2(i7);
        }
    }

    @Deprecated
    public void setChipText(@Nullable CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(@StringRes int i7) {
        setText(getResources().getString(i7));
    }

    public void setCloseIcon(@Nullable Drawable drawable) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.h2(drawable);
        }
        x();
    }

    public void setCloseIconContentDescription(@Nullable CharSequence charSequence) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.i2(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z7) {
        setCloseIconVisible(z7);
    }

    @Deprecated
    public void setCloseIconEnabledResource(@BoolRes int i7) {
        setCloseIconVisible(i7);
    }

    public void setCloseIconEndPadding(float f7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.j2(f7);
        }
    }

    public void setCloseIconEndPaddingResource(@DimenRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.k2(i7);
        }
    }

    public void setCloseIconResource(@DrawableRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.l2(i7);
        }
        x();
    }

    public void setCloseIconSize(float f7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.m2(f7);
        }
    }

    public void setCloseIconSizeResource(@DimenRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.n2(i7);
        }
    }

    public void setCloseIconStartPadding(float f7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.o2(f7);
        }
    }

    public void setCloseIconStartPaddingResource(@DimenRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.p2(i7);
        }
    }

    public void setCloseIconTint(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.r2(colorStateList);
        }
    }

    public void setCloseIconTintResource(@ColorRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.s2(i7);
        }
    }

    public void setCloseIconVisible(@BoolRes int i7) {
        setCloseIconVisible(getResources().getBoolean(i7));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i7, int i8, int i9, int i10) {
        if (i7 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i9 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i7, i8, i9, i10);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i7, int i8, int i9, int i10) {
        if (i7 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i9 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i7, i8, i9, i10);
    }

    @Override // android.view.View
    @RequiresApi(21)
    public void setElevation(float f7) {
        super.setElevation(f7);
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.Z(f7);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f1768a == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.v2(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z7) {
        this.f1777j = z7;
        k(this.f1779l);
    }

    @Override // android.widget.TextView
    public void setGravity(int i7) {
        if (i7 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i7);
        }
    }

    public void setHideMotionSpec(@Nullable h hVar) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.w2(hVar);
        }
    }

    public void setHideMotionSpecResource(@AnimatorRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.x2(i7);
        }
    }

    public void setIconEndPadding(float f7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.y2(f7);
        }
    }

    public void setIconEndPaddingResource(@DimenRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.z2(i7);
        }
    }

    public void setIconStartPadding(float f7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.A2(f7);
        }
    }

    public void setIconStartPaddingResource(@DimenRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.B2(i7);
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i7) {
        if (this.f1768a == null) {
            return;
        }
        super.setLayoutDirection(i7);
    }

    @Override // android.widget.TextView
    public void setLines(int i7) {
        if (i7 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i7);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i7) {
        if (i7 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i7);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(@Px int i7) {
        super.setMaxWidth(i7);
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.C2(i7);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i7) {
        if (i7 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i7);
    }

    void setOnCheckedChangeListenerInternal(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f1772e = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f1771d = onClickListener;
        x();
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.D2(colorStateList);
        }
        if (this.f1768a.r1()) {
            return;
        }
        z();
    }

    public void setRippleColorResource(@ColorRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.E2(i7);
            if (this.f1768a.r1()) {
                return;
            }
            z();
        }
    }

    @Override // v2.p
    public void setShapeAppearanceModel(@NonNull v2.m mVar) {
        this.f1768a.setShapeAppearanceModel(mVar);
    }

    public void setShowMotionSpec(@Nullable h hVar) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.G2(hVar);
        }
    }

    public void setShowMotionSpecResource(@AnimatorRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.H2(i7);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z7) {
        if (!z7) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z7);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(aVar.Q2() ? null : charSequence, bufferType);
        com.google.android.material.chip.a aVar2 = this.f1768a;
        if (aVar2 != null) {
            aVar2.I2(charSequence);
        }
    }

    public void setTextAppearance(@Nullable d dVar) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.J2(dVar);
        }
        B();
    }

    public void setTextAppearanceResource(@StyleRes int i7) {
        setTextAppearance(getContext(), i7);
    }

    public void setTextEndPadding(float f7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.L2(f7);
        }
    }

    public void setTextEndPaddingResource(@DimenRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.M2(i7);
        }
    }

    public void setTextStartPadding(float f7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.N2(f7);
        }
    }

    public void setTextStartPaddingResource(@DimenRes int i7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.O2(i7);
        }
    }

    public boolean t() {
        boolean z7 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.f1771d;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z7 = true;
        }
        this.f1780m.sendEventForVirtualView(1, 1);
        return z7;
    }

    public boolean v() {
        return this.f1777j;
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.chipStyle);
    }

    public void setCloseIconVisible(boolean z7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.t2(z7);
        }
        x();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i7) {
        int i8 = f1764q;
        super(w2.a.c(context, attributeSet, i7, i8), attributeSet, i7);
        this.f1781n = new Rect();
        this.f1782o = new RectF();
        this.f1783p = new a();
        Context context2 = getContext();
        C(attributeSet);
        com.google.android.material.chip.a aVarA0 = com.google.android.material.chip.a.A0(context2, attributeSet, i7, i8);
        o(context2, attributeSet, i7);
        setChipDrawable(aVarA0);
        aVarA0.Z(ViewCompat.getElevation(this));
        TypedArray typedArrayH = m.h(context2, attributeSet, R$styleable.Chip, i7, i8, new int[0]);
        boolean zHasValue = typedArrayH.hasValue(R$styleable.Chip_shapeAppearance);
        typedArrayH.recycle();
        this.f1780m = new c(this);
        x();
        if (!zHasValue) {
            p();
        }
        setChecked(this.f1773f);
        setText(aVarA0.m1());
        setEllipsize(aVarA0.g1());
        B();
        if (!this.f1768a.Q2()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        A();
        if (v()) {
            setMinHeight(this.f1779l);
        }
        this.f1778k = ViewCompat.getLayoutDirection(this);
    }

    public void setCheckedIconVisible(boolean z7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.J1(z7);
        }
    }

    public void setChipIconVisible(boolean z7) {
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.X1(z7);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i7) {
        super.setTextAppearance(context, i7);
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.K2(i7);
        }
        B();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i7) {
        super.setTextAppearance(i7);
        com.google.android.material.chip.a aVar = this.f1768a;
        if (aVar != null) {
            aVar.K2(i7);
        }
        B();
    }
}
