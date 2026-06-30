package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class NavigationMenuItemView extends ForegroundLinearLayout implements MenuView.ItemView {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f2169q = {R.attr.state_checked};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2170g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2171h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f2172i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final CheckedTextView f2173j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FrameLayout f2174k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MenuItemImpl f2175l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ColorStateList f2176m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2177n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f2178o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AccessibilityDelegateCompat f2179p;

    class a extends AccessibilityDelegateCompat {
        a() {
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCheckable(NavigationMenuItemView.this.f2172i);
        }
    }

    public NavigationMenuItemView(@NonNull Context context) {
        this(context, null);
    }

    private void a() {
        if (d()) {
            this.f2173j.setVisibility(8);
            FrameLayout frameLayout = this.f2174k;
            if (frameLayout != null) {
                LinearLayoutCompat.LayoutParams layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout.getLayoutParams();
                ((ViewGroup.MarginLayoutParams) layoutParams).width = -1;
                this.f2174k.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        this.f2173j.setVisibility(0);
        FrameLayout frameLayout2 = this.f2174k;
        if (frameLayout2 != null) {
            LinearLayoutCompat.LayoutParams layoutParams2 = (LinearLayoutCompat.LayoutParams) frameLayout2.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = -2;
            this.f2174k.setLayoutParams(layoutParams2);
        }
    }

    private StateListDrawable b() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R.attr.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f2169q, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    private boolean d() {
        return this.f2175l.getTitle() == null && this.f2175l.getIcon() == null && this.f2175l.getActionView() != null;
    }

    private void setActionView(@Nullable View view) {
        if (view != null) {
            if (this.f2174k == null) {
                this.f2174k = (FrameLayout) ((ViewStub) findViewById(R$id.design_menu_item_action_area_stub)).inflate();
            }
            this.f2174k.removeAllViews();
            this.f2174k.addView(view);
        }
    }

    public void c() {
        FrameLayout frameLayout = this.f2174k;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f2173j.setCompoundDrawables(null, null, null, null);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.f2175l;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void initialize(MenuItemImpl menuItemImpl, int i7) {
        this.f2175l = menuItemImpl;
        if (menuItemImpl.getItemId() > 0) {
            setId(menuItemImpl.getItemId());
        }
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            ViewCompat.setBackground(this, b());
        }
        setCheckable(menuItemImpl.isCheckable());
        setChecked(menuItemImpl.isChecked());
        setEnabled(menuItemImpl.isEnabled());
        setTitle(menuItemImpl.getTitle());
        setIcon(menuItemImpl.getIcon());
        setActionView(menuItemImpl.getActionView());
        setContentDescription(menuItemImpl.getContentDescription());
        TooltipCompat.setTooltipText(this, menuItemImpl.getTooltipText());
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 1);
        MenuItemImpl menuItemImpl = this.f2175l;
        if (menuItemImpl != null && menuItemImpl.isCheckable() && this.f2175l.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f2169q);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public boolean prefersCondensedTitle() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setCheckable(boolean z7) {
        refreshDrawableState();
        if (this.f2172i != z7) {
            this.f2172i = z7;
            this.f2179p.sendAccessibilityEvent(this.f2173j, 2048);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setChecked(boolean z7) {
        refreshDrawableState();
        this.f2173j.setChecked(z7);
    }

    public void setHorizontalPadding(int i7) {
        setPadding(i7, 0, i7, 0);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            if (this.f2177n) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = DrawableCompat.wrap(drawable).mutate();
                DrawableCompat.setTintList(drawable, this.f2176m);
            }
            int i7 = this.f2170g;
            drawable.setBounds(0, 0, i7, i7);
        } else if (this.f2171h) {
            if (this.f2178o == null) {
                Drawable drawable2 = ResourcesCompat.getDrawable(getResources(), R$drawable.navigation_empty_icon, getContext().getTheme());
                this.f2178o = drawable2;
                if (drawable2 != null) {
                    int i8 = this.f2170g;
                    drawable2.setBounds(0, 0, i8, i8);
                }
            }
            drawable = this.f2178o;
        }
        TextViewCompat.setCompoundDrawablesRelative(this.f2173j, drawable, null, null, null);
    }

    public void setIconPadding(int i7) {
        this.f2173j.setCompoundDrawablePadding(i7);
    }

    public void setIconSize(@Dimension int i7) {
        this.f2170g = i7;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.f2176m = colorStateList;
        this.f2177n = colorStateList != null;
        MenuItemImpl menuItemImpl = this.f2175l;
        if (menuItemImpl != null) {
            setIcon(menuItemImpl.getIcon());
        }
    }

    public void setMaxLines(int i7) {
        this.f2173j.setMaxLines(i7);
    }

    public void setNeedsEmptyIcon(boolean z7) {
        this.f2171h = z7;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setShortcut(boolean z7, char c8) {
    }

    public void setTextAppearance(int i7) {
        TextViewCompat.setTextAppearance(this.f2173j, i7);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f2173j.setTextColor(colorStateList);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setTitle(CharSequence charSequence) {
        this.f2173j.setText(charSequence);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public boolean showsIcon() {
        return true;
    }

    public NavigationMenuItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        a aVar = new a();
        this.f2179p = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(R$layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(R$dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(R$id.design_menu_item_text);
        this.f2173j = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        ViewCompat.setAccessibilityDelegate(checkedTextView, aVar);
    }
}
