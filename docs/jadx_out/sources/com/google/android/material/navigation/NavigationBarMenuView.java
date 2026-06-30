package com.google.android.material.navigation;

import android.R;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.util.Pools;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.k;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class NavigationBarMenuView extends ViewGroup implements MenuView {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int[] f2323t = {R.attr.state_checked};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int[] f2324u = {-16842910};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TransitionSet f2325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View.OnClickListener f2326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Pools.Pool f2327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseArray f2328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2329e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private NavigationBarItemView[] f2330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f2332h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ColorStateList f2333i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2334j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f2335k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ColorStateList f2336l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f2337m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f2338n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Drawable f2339o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2340p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private SparseArray f2341q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private NavigationBarPresenter f2342r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private MenuBuilder f2343s;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MenuItemImpl itemData = ((NavigationBarItemView) view).getItemData();
            if (NavigationBarMenuView.this.f2343s.performItemAction(itemData, NavigationBarMenuView.this.f2342r, 0)) {
                return;
            }
            itemData.setChecked(true);
        }
    }

    public NavigationBarMenuView(@NonNull Context context) {
        super(context);
        this.f2327c = new Pools.SynchronizedPool(5);
        this.f2328d = new SparseArray(5);
        this.f2331g = 0;
        this.f2332h = 0;
        this.f2341q = new SparseArray(5);
        this.f2336l = d(R.attr.textColorSecondary);
        AutoTransition autoTransition = new AutoTransition();
        this.f2325a = autoTransition;
        autoTransition.setOrdering(0);
        autoTransition.setDuration(115L);
        autoTransition.setInterpolator((TimeInterpolator) new FastOutSlowInInterpolator());
        autoTransition.addTransition(new k());
        this.f2326b = new a();
        ViewCompat.setImportantForAccessibility(this, 1);
    }

    private boolean g(int i7) {
        return i7 != -1;
    }

    private NavigationBarItemView getNewItem() {
        NavigationBarItemView navigationBarItemView = (NavigationBarItemView) this.f2327c.acquire();
        return navigationBarItemView == null ? e(getContext()) : navigationBarItemView;
    }

    private void h() {
        HashSet hashSet = new HashSet();
        for (int i7 = 0; i7 < this.f2343s.size(); i7++) {
            hashSet.add(Integer.valueOf(this.f2343s.getItem(i7).getItemId()));
        }
        for (int i8 = 0; i8 < this.f2341q.size(); i8++) {
            int iKeyAt = this.f2341q.keyAt(i8);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.f2341q.delete(iKeyAt);
            }
        }
    }

    private void setBadgeIfNeeded(@NonNull NavigationBarItemView navigationBarItemView) {
        BadgeDrawable badgeDrawable;
        int id = navigationBarItemView.getId();
        if (g(id) && (badgeDrawable = (BadgeDrawable) this.f2341q.get(id)) != null) {
            navigationBarItemView.setBadge(badgeDrawable);
        }
    }

    public void c() {
        removeAllViews();
        NavigationBarItemView[] navigationBarItemViewArr = this.f2330f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                if (navigationBarItemView != null) {
                    this.f2327c.release(navigationBarItemView);
                    navigationBarItemView.f();
                }
            }
        }
        if (this.f2343s.size() == 0) {
            this.f2331g = 0;
            this.f2332h = 0;
            this.f2330f = null;
            return;
        }
        h();
        this.f2330f = new NavigationBarItemView[this.f2343s.size()];
        boolean zF = f(this.f2329e, this.f2343s.getVisibleItems().size());
        for (int i7 = 0; i7 < this.f2343s.size(); i7++) {
            this.f2342r.c(true);
            this.f2343s.getItem(i7).setCheckable(true);
            this.f2342r.c(false);
            NavigationBarItemView newItem = getNewItem();
            this.f2330f[i7] = newItem;
            newItem.setIconTintList(this.f2333i);
            newItem.setIconSize(this.f2334j);
            newItem.setTextColor(this.f2336l);
            newItem.setTextAppearanceInactive(this.f2337m);
            newItem.setTextAppearanceActive(this.f2338n);
            newItem.setTextColor(this.f2335k);
            Drawable drawable = this.f2339o;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.f2340p);
            }
            newItem.setShifting(zF);
            newItem.setLabelVisibilityMode(this.f2329e);
            MenuItemImpl menuItemImpl = (MenuItemImpl) this.f2343s.getItem(i7);
            newItem.initialize(menuItemImpl, 0);
            newItem.setItemPosition(i7);
            int itemId = menuItemImpl.getItemId();
            newItem.setOnTouchListener((View.OnTouchListener) this.f2328d.get(itemId));
            newItem.setOnClickListener(this.f2326b);
            int i8 = this.f2331g;
            if (i8 != 0 && itemId == i8) {
                this.f2332h = i7;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.f2343s.size() - 1, this.f2332h);
        this.f2332h = iMin;
        this.f2343s.getItem(iMin).setChecked(true);
    }

    public ColorStateList d(int i7) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i7, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateList = AppCompatResources.getColorStateList(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i8 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = f2324u;
        return new ColorStateList(new int[][]{iArr, f2323t, ViewGroup.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i8, defaultColor});
    }

    protected abstract NavigationBarItemView e(Context context);

    protected boolean f(int i7, int i8) {
        if (i7 == -1) {
            if (i8 <= 3) {
                return false;
            }
        } else if (i7 != 0) {
            return false;
        }
        return true;
    }

    SparseArray<BadgeDrawable> getBadgeDrawables() {
        return this.f2341q;
    }

    @Nullable
    public ColorStateList getIconTintList() {
        return this.f2333i;
    }

    @Nullable
    public Drawable getItemBackground() {
        NavigationBarItemView[] navigationBarItemViewArr = this.f2330f;
        return (navigationBarItemViewArr == null || navigationBarItemViewArr.length <= 0) ? this.f2339o : navigationBarItemViewArr[0].getBackground();
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.f2340p;
    }

    @Dimension
    public int getItemIconSize() {
        return this.f2334j;
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.f2338n;
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.f2337m;
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f2335k;
    }

    public int getLabelVisibilityMode() {
        return this.f2329e;
    }

    @Nullable
    protected MenuBuilder getMenu() {
        return this.f2343s;
    }

    public int getSelectedItemId() {
        return this.f2331g;
    }

    protected int getSelectedItemPosition() {
        return this.f2332h;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public int getWindowAnimations() {
        return 0;
    }

    void i(int i7) {
        int size = this.f2343s.size();
        for (int i8 = 0; i8 < size; i8++) {
            MenuItem item = this.f2343s.getItem(i8);
            if (i7 == item.getItemId()) {
                this.f2331g = i7;
                this.f2332h = i8;
                item.setChecked(true);
                return;
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView
    public void initialize(MenuBuilder menuBuilder) {
        this.f2343s = menuBuilder;
    }

    public void j() {
        MenuBuilder menuBuilder = this.f2343s;
        if (menuBuilder == null || this.f2330f == null) {
            return;
        }
        int size = menuBuilder.size();
        if (size != this.f2330f.length) {
            c();
            return;
        }
        int i7 = this.f2331g;
        for (int i8 = 0; i8 < size; i8++) {
            MenuItem item = this.f2343s.getItem(i8);
            if (item.isChecked()) {
                this.f2331g = item.getItemId();
                this.f2332h = i8;
            }
        }
        if (i7 != this.f2331g) {
            TransitionManager.beginDelayedTransition(this, this.f2325a);
        }
        boolean zF = f(this.f2329e, this.f2343s.getVisibleItems().size());
        for (int i9 = 0; i9 < size; i9++) {
            this.f2342r.c(true);
            this.f2330f[i9].setLabelVisibilityMode(this.f2329e);
            this.f2330f[i9].setShifting(zF);
            this.f2330f[i9].initialize((MenuItemImpl) this.f2343s.getItem(i9), 0);
            this.f2342r.c(false);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo).setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(1, this.f2343s.getVisibleItems().size(), false, 1));
    }

    void setBadgeDrawables(SparseArray<BadgeDrawable> sparseArray) {
        this.f2341q = sparseArray;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2330f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setBadge(sparseArray.get(navigationBarItemView.getId()));
            }
        }
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        this.f2333i = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2330f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconTintList(colorStateList);
            }
        }
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f2339o = drawable;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2330f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(drawable);
            }
        }
    }

    public void setItemBackgroundRes(int i7) {
        this.f2340p = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2330f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setItemBackground(i7);
            }
        }
    }

    public void setItemIconSize(@Dimension int i7) {
        this.f2334j = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2330f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setIconSize(i7);
            }
        }
    }

    public void setItemTextAppearanceActive(@StyleRes int i7) {
        this.f2338n = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2330f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceActive(i7);
                ColorStateList colorStateList = this.f2335k;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextAppearanceInactive(@StyleRes int i7) {
        this.f2337m = i7;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2330f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextAppearanceInactive(i7);
                ColorStateList colorStateList = this.f2335k;
                if (colorStateList != null) {
                    navigationBarItemView.setTextColor(colorStateList);
                }
            }
        }
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f2335k = colorStateList;
        NavigationBarItemView[] navigationBarItemViewArr = this.f2330f;
        if (navigationBarItemViewArr != null) {
            for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                navigationBarItemView.setTextColor(colorStateList);
            }
        }
    }

    public void setLabelVisibilityMode(int i7) {
        this.f2329e = i7;
    }

    public void setPresenter(@NonNull NavigationBarPresenter navigationBarPresenter) {
        this.f2342r = navigationBarPresenter;
    }
}
