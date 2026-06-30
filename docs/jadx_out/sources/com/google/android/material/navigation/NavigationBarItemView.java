package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R$dimen;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$string;
import com.google.android.material.badge.BadgeDrawable;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class NavigationBarItemView extends FrameLayout implements MenuView.ItemView {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f2305q = {R.attr.state_checked};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f2307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f2308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f2309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f2312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ViewGroup f2313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextView f2314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final TextView f2315j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2316k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private MenuItemImpl f2317l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ColorStateList f2318m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Drawable f2319n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f2320o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BadgeDrawable f2321p;

    class a implements View.OnLayoutChangeListener {
        a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
            if (NavigationBarItemView.this.f2312g.getVisibility() == 0) {
                NavigationBarItemView navigationBarItemView = NavigationBarItemView.this;
                navigationBarItemView.k(navigationBarItemView.f2312g);
            }
        }
    }

    public NavigationBarItemView(@NonNull Context context) {
        super(context);
        this.f2316k = -1;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f2312g = (ImageView) findViewById(R$id.navigation_bar_item_icon_view);
        ViewGroup viewGroup = (ViewGroup) findViewById(R$id.navigation_bar_item_labels_group);
        this.f2313h = viewGroup;
        TextView textView = (TextView) findViewById(R$id.navigation_bar_item_small_label_view);
        this.f2314i = textView;
        TextView textView2 = (TextView) findViewById(R$id.navigation_bar_item_large_label_view);
        this.f2315j = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f2306a = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        viewGroup.setTag(R$id.mtrl_view_tag_bottom_padding, Integer.valueOf(viewGroup.getPaddingBottom()));
        ViewCompat.setImportantForAccessibility(textView, 2);
        ViewCompat.setImportantForAccessibility(textView2, 2);
        setFocusable(true);
        c(textView.getTextSize(), textView2.getTextSize());
        ImageView imageView = this.f2312g;
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new a());
        }
    }

    private void c(float f7, float f8) {
        this.f2307b = f7 - f8;
        this.f2308c = (f8 * 1.0f) / f7;
        this.f2309d = (f7 * 1.0f) / f8;
    }

    private FrameLayout d(View view) {
        ImageView imageView = this.f2312g;
        if (view == imageView && com.google.android.material.badge.a.f1536a) {
            return (FrameLayout) imageView.getParent();
        }
        return null;
    }

    private boolean e() {
        return this.f2321p != null;
    }

    private static void g(View view, int i7, int i8) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i7;
        layoutParams.gravity = i8;
        view.setLayoutParams(layoutParams);
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i7 = 0;
        for (int i8 = 0; i8 < iIndexOfChild; i8++) {
            View childAt = viewGroup.getChildAt(i8);
            if ((childAt instanceof NavigationBarItemView) && childAt.getVisibility() == 0) {
                i7++;
            }
        }
        return i7;
    }

    private int getSuggestedIconHeight() {
        BadgeDrawable badgeDrawable = this.f2321p;
        int minimumHeight = badgeDrawable != null ? badgeDrawable.getMinimumHeight() / 2 : 0;
        return Math.max(minimumHeight, ((FrameLayout.LayoutParams) this.f2312g.getLayoutParams()).topMargin) + this.f2312g.getMeasuredWidth() + minimumHeight;
    }

    private int getSuggestedIconWidth() {
        BadgeDrawable badgeDrawable = this.f2321p;
        int minimumWidth = badgeDrawable == null ? 0 : badgeDrawable.getMinimumWidth() - this.f2321p.j();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f2312g.getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.f2312g.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    private static void h(View view, float f7, float f8, int i7) {
        view.setScaleX(f7);
        view.setScaleY(f8);
        view.setVisibility(i7);
    }

    private void i(View view) {
        if (e() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            com.google.android.material.badge.a.a(this.f2321p, view, d(view));
        }
    }

    private void j(View view) {
        if (e()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                com.google.android.material.badge.a.d(this.f2321p, view);
            }
            this.f2321p = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(View view) {
        if (e()) {
            com.google.android.material.badge.a.e(this.f2321p, view, d(view));
        }
    }

    private static void l(View view, int i7) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i7);
    }

    void f() {
        j(this.f2312g);
    }

    @Nullable
    public BadgeDrawable getBadge() {
        return this.f2321p;
    }

    @DrawableRes
    protected int getItemBackgroundResId() {
        return R$drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    @Nullable
    public MenuItemImpl getItemData() {
        return this.f2317l;
    }

    @DimenRes
    protected int getItemDefaultMarginResId() {
        return R$dimen.mtrl_navigation_bar_item_default_margin;
    }

    @LayoutRes
    protected abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f2316k;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f2313h.getLayoutParams();
        return getSuggestedIconHeight() + layoutParams.topMargin + this.f2313h.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f2313h.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.f2313h.getMeasuredWidth() + layoutParams.rightMargin);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void initialize(MenuItemImpl menuItemImpl, int i7) {
        this.f2317l = menuItemImpl;
        setCheckable(menuItemImpl.isCheckable());
        setChecked(menuItemImpl.isChecked());
        setEnabled(menuItemImpl.isEnabled());
        setIcon(menuItemImpl.getIcon());
        setTitle(menuItemImpl.getTitle());
        setId(menuItemImpl.getItemId());
        if (!TextUtils.isEmpty(menuItemImpl.getContentDescription())) {
            setContentDescription(menuItemImpl.getContentDescription());
        }
        TooltipCompat.setTooltipText(this, !TextUtils.isEmpty(menuItemImpl.getTooltipText()) ? menuItemImpl.getTooltipText() : menuItemImpl.getTitle());
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 1);
        MenuItemImpl menuItemImpl = this.f2317l;
        if (menuItemImpl != null && menuItemImpl.isCheckable() && this.f2317l.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f2305q);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        BadgeDrawable badgeDrawable = this.f2321p;
        if (badgeDrawable != null && badgeDrawable.isVisible()) {
            CharSequence title = this.f2317l.getTitle();
            if (!TextUtils.isEmpty(this.f2317l.getContentDescription())) {
                title = this.f2317l.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.f2321p.h()));
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
        accessibilityNodeInfoCompatWrap.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            accessibilityNodeInfoCompatWrap.setClickable(false);
            accessibilityNodeInfoCompatWrap.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
        }
        accessibilityNodeInfoCompatWrap.setRoleDescription(getResources().getString(R$string.item_view_role_description));
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public boolean prefersCondensedTitle() {
        return false;
    }

    void setBadge(@NonNull BadgeDrawable badgeDrawable) {
        this.f2321p = badgeDrawable;
        ImageView imageView = this.f2312g;
        if (imageView != null) {
            i(imageView);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setCheckable(boolean z7) {
        refreshDrawableState();
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setChecked(boolean z7) {
        this.f2315j.setPivotX(r0.getWidth() / 2);
        this.f2315j.setPivotY(r0.getBaseline());
        this.f2314i.setPivotX(r0.getWidth() / 2);
        this.f2314i.setPivotY(r0.getBaseline());
        int i7 = this.f2310e;
        if (i7 != -1) {
            if (i7 == 0) {
                if (z7) {
                    g(this.f2312g, this.f2306a, 49);
                    ViewGroup viewGroup = this.f2313h;
                    l(viewGroup, ((Integer) viewGroup.getTag(R$id.mtrl_view_tag_bottom_padding)).intValue());
                    this.f2315j.setVisibility(0);
                } else {
                    g(this.f2312g, this.f2306a, 17);
                    l(this.f2313h, 0);
                    this.f2315j.setVisibility(4);
                }
                this.f2314i.setVisibility(4);
            } else if (i7 == 1) {
                ViewGroup viewGroup2 = this.f2313h;
                l(viewGroup2, ((Integer) viewGroup2.getTag(R$id.mtrl_view_tag_bottom_padding)).intValue());
                if (z7) {
                    g(this.f2312g, (int) (this.f2306a + this.f2307b), 49);
                    h(this.f2315j, 1.0f, 1.0f, 0);
                    TextView textView = this.f2314i;
                    float f7 = this.f2308c;
                    h(textView, f7, f7, 4);
                } else {
                    g(this.f2312g, this.f2306a, 49);
                    TextView textView2 = this.f2315j;
                    float f8 = this.f2309d;
                    h(textView2, f8, f8, 4);
                    h(this.f2314i, 1.0f, 1.0f, 0);
                }
            } else if (i7 == 2) {
                g(this.f2312g, this.f2306a, 17);
                this.f2315j.setVisibility(8);
                this.f2314i.setVisibility(8);
            }
        } else if (this.f2311f) {
            if (z7) {
                g(this.f2312g, this.f2306a, 49);
                ViewGroup viewGroup3 = this.f2313h;
                l(viewGroup3, ((Integer) viewGroup3.getTag(R$id.mtrl_view_tag_bottom_padding)).intValue());
                this.f2315j.setVisibility(0);
            } else {
                g(this.f2312g, this.f2306a, 17);
                l(this.f2313h, 0);
                this.f2315j.setVisibility(4);
            }
            this.f2314i.setVisibility(4);
        } else {
            ViewGroup viewGroup4 = this.f2313h;
            l(viewGroup4, ((Integer) viewGroup4.getTag(R$id.mtrl_view_tag_bottom_padding)).intValue());
            if (z7) {
                g(this.f2312g, (int) (this.f2306a + this.f2307b), 49);
                h(this.f2315j, 1.0f, 1.0f, 0);
                TextView textView3 = this.f2314i;
                float f9 = this.f2308c;
                h(textView3, f9, f9, 4);
            } else {
                g(this.f2312g, this.f2306a, 49);
                TextView textView4 = this.f2315j;
                float f10 = this.f2309d;
                h(textView4, f10, f10, 4);
                h(this.f2314i, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z7);
    }

    @Override // android.view.View, androidx.appcompat.view.menu.MenuView.ItemView
    public void setEnabled(boolean z7) {
        super.setEnabled(z7);
        this.f2314i.setEnabled(z7);
        this.f2315j.setEnabled(z7);
        this.f2312g.setEnabled(z7);
        if (z7) {
            ViewCompat.setPointerIcon(this, PointerIconCompat.getSystemIcon(getContext(), PointerIconCompat.TYPE_HAND));
        } else {
            ViewCompat.setPointerIcon(this, null);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setIcon(@Nullable Drawable drawable) {
        if (drawable == this.f2319n) {
            return;
        }
        this.f2319n = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = DrawableCompat.wrap(drawable).mutate();
            this.f2320o = drawable;
            ColorStateList colorStateList = this.f2318m;
            if (colorStateList != null) {
                DrawableCompat.setTintList(drawable, colorStateList);
            }
        }
        this.f2312g.setImageDrawable(drawable);
    }

    public void setIconSize(int i7) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f2312g.getLayoutParams();
        layoutParams.width = i7;
        layoutParams.height = i7;
        this.f2312g.setLayoutParams(layoutParams);
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        Drawable drawable;
        this.f2318m = colorStateList;
        if (this.f2317l == null || (drawable = this.f2320o) == null) {
            return;
        }
        DrawableCompat.setTintList(drawable, colorStateList);
        this.f2320o.invalidateSelf();
    }

    public void setItemBackground(int i7) {
        setItemBackground(i7 == 0 ? null : ContextCompat.getDrawable(getContext(), i7));
    }

    public void setItemPosition(int i7) {
        this.f2316k = i7;
    }

    public void setLabelVisibilityMode(int i7) {
        if (this.f2310e != i7) {
            this.f2310e = i7;
            MenuItemImpl menuItemImpl = this.f2317l;
            if (menuItemImpl != null) {
                setChecked(menuItemImpl.isChecked());
            }
        }
    }

    public void setShifting(boolean z7) {
        if (this.f2311f != z7) {
            this.f2311f = z7;
            MenuItemImpl menuItemImpl = this.f2317l;
            if (menuItemImpl != null) {
                setChecked(menuItemImpl.isChecked());
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setShortcut(boolean z7, char c8) {
    }

    public void setTextAppearanceActive(@StyleRes int i7) {
        TextViewCompat.setTextAppearance(this.f2315j, i7);
        c(this.f2314i.getTextSize(), this.f2315j.getTextSize());
    }

    public void setTextAppearanceInactive(@StyleRes int i7) {
        TextViewCompat.setTextAppearance(this.f2314i, i7);
        c(this.f2314i.getTextSize(), this.f2315j.getTextSize());
    }

    public void setTextColor(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f2314i.setTextColor(colorStateList);
            this.f2315j.setTextColor(colorStateList);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void setTitle(@Nullable CharSequence charSequence) {
        this.f2314i.setText(charSequence);
        this.f2315j.setText(charSequence);
        MenuItemImpl menuItemImpl = this.f2317l;
        if (menuItemImpl == null || TextUtils.isEmpty(menuItemImpl.getContentDescription())) {
            setContentDescription(charSequence);
        }
        MenuItemImpl menuItemImpl2 = this.f2317l;
        if (menuItemImpl2 != null && !TextUtils.isEmpty(menuItemImpl2.getTooltipText())) {
            charSequence = this.f2317l.getTooltipText();
        }
        TooltipCompat.setTooltipText(this, charSequence);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public boolean showsIcon() {
        return true;
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        ViewCompat.setBackground(this, drawable);
    }
}
