package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$dimen;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.m;
import com.google.android.material.internal.q;
import v2.h;
import v2.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationBarView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.material.navigation.a f2351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NavigationBarMenuView f2352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NavigationBarPresenter f2353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ColorStateList f2354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private MenuInflater f2355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f2356f;

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Bundle f2357a;

        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i7) {
                return new SavedState[i7];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private void d(Parcel parcel, ClassLoader classLoader) {
            this.f2357a = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeBundle(this.f2357a);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            d(parcel, classLoader == null ? getClass().getClassLoader() : classLoader);
        }
    }

    class a implements MenuBuilder.Callback {
        a() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
            NavigationBarView.a(NavigationBarView.this);
            return (NavigationBarView.this.f2356f == null || NavigationBarView.this.f2356f.onNavigationItemSelected(menuItem)) ? false : true;
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public void onMenuModeChange(MenuBuilder menuBuilder) {
        }
    }

    class b implements q.e {
        b() {
        }

        @Override // com.google.android.material.internal.q.e
        public WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat, q.f fVar) {
            fVar.f2304d += windowInsetsCompat.getSystemWindowInsetBottom();
            boolean z7 = ViewCompat.getLayoutDirection(view) == 1;
            int systemWindowInsetLeft = windowInsetsCompat.getSystemWindowInsetLeft();
            int systemWindowInsetRight = windowInsetsCompat.getSystemWindowInsetRight();
            fVar.f2301a += z7 ? systemWindowInsetRight : systemWindowInsetLeft;
            int i7 = fVar.f2303c;
            if (!z7) {
                systemWindowInsetLeft = systemWindowInsetRight;
            }
            fVar.f2303c = i7 + systemWindowInsetLeft;
            fVar.a(view);
            return windowInsetsCompat;
        }
    }

    public interface c {
    }

    public interface d {
        boolean onNavigationItemSelected(MenuItem menuItem);
    }

    public NavigationBarView(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(w2.a.c(context, attributeSet, i7, i8), attributeSet, i7);
        NavigationBarPresenter navigationBarPresenter = new NavigationBarPresenter();
        this.f2353c = navigationBarPresenter;
        Context context2 = getContext();
        int[] iArr = R$styleable.NavigationBarView;
        int i9 = R$styleable.NavigationBarView_itemTextAppearanceInactive;
        int i10 = R$styleable.NavigationBarView_itemTextAppearanceActive;
        TintTypedArray tintTypedArrayI = m.i(context2, attributeSet, iArr, i7, i8, i9, i10);
        com.google.android.material.navigation.a aVar = new com.google.android.material.navigation.a(context2, getClass(), getMaxItemCount());
        this.f2351a = aVar;
        NavigationBarMenuView navigationBarMenuViewE = e(context2);
        this.f2352b = navigationBarMenuViewE;
        navigationBarPresenter.b(navigationBarMenuViewE);
        navigationBarPresenter.a(1);
        navigationBarMenuViewE.setPresenter(navigationBarPresenter);
        aVar.addMenuPresenter(navigationBarPresenter);
        navigationBarPresenter.initForMenu(getContext(), aVar);
        int i11 = R$styleable.NavigationBarView_itemIconTint;
        if (tintTypedArrayI.hasValue(i11)) {
            navigationBarMenuViewE.setIconTintList(tintTypedArrayI.getColorStateList(i11));
        } else {
            navigationBarMenuViewE.setIconTintList(navigationBarMenuViewE.d(R.attr.textColorSecondary));
        }
        setItemIconSize(tintTypedArrayI.getDimensionPixelSize(R$styleable.NavigationBarView_itemIconSize, getResources().getDimensionPixelSize(R$dimen.mtrl_navigation_bar_item_default_icon_size)));
        if (tintTypedArrayI.hasValue(i9)) {
            setItemTextAppearanceInactive(tintTypedArrayI.getResourceId(i9, 0));
        }
        if (tintTypedArrayI.hasValue(i10)) {
            setItemTextAppearanceActive(tintTypedArrayI.getResourceId(i10, 0));
        }
        int i12 = R$styleable.NavigationBarView_itemTextColor;
        if (tintTypedArrayI.hasValue(i12)) {
            setItemTextColor(tintTypedArrayI.getColorStateList(i12));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            ViewCompat.setBackground(this, d(context2));
        }
        if (tintTypedArrayI.hasValue(R$styleable.NavigationBarView_elevation)) {
            setElevation(tintTypedArrayI.getDimensionPixelSize(r10, 0));
        }
        DrawableCompat.setTintList(getBackground().mutate(), s2.c.b(context2, tintTypedArrayI, R$styleable.NavigationBarView_backgroundTint));
        setLabelVisibilityMode(tintTypedArrayI.getInteger(R$styleable.NavigationBarView_labelVisibilityMode, -1));
        int resourceId = tintTypedArrayI.getResourceId(R$styleable.NavigationBarView_itemBackground, 0);
        if (resourceId != 0) {
            navigationBarMenuViewE.setItemBackgroundRes(resourceId);
        } else {
            setItemRippleColor(s2.c.b(context2, tintTypedArrayI, R$styleable.NavigationBarView_itemRippleColor));
        }
        int i13 = R$styleable.NavigationBarView_menu;
        if (tintTypedArrayI.hasValue(i13)) {
            f(tintTypedArrayI.getResourceId(i13, 0));
        }
        tintTypedArrayI.recycle();
        addView(navigationBarMenuViewE);
        aVar.setCallback(new a());
        c();
    }

    static /* synthetic */ c a(NavigationBarView navigationBarView) {
        navigationBarView.getClass();
        return null;
    }

    private void c() {
        q.b(this, new b());
    }

    private h d(Context context) {
        h hVar = new h();
        Drawable background = getBackground();
        if (background instanceof ColorDrawable) {
            hVar.a0(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
        }
        hVar.P(context);
        return hVar;
    }

    private MenuInflater getMenuInflater() {
        if (this.f2355e == null) {
            this.f2355e = new SupportMenuInflater(getContext());
        }
        return this.f2355e;
    }

    protected abstract NavigationBarMenuView e(Context context);

    public void f(int i7) {
        this.f2353c.c(true);
        getMenuInflater().inflate(i7, this.f2351a);
        this.f2353c.c(false);
        this.f2353c.updateMenuView(true);
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f2352b.getItemBackground();
    }

    @DrawableRes
    @Deprecated
    public int getItemBackgroundResource() {
        return this.f2352b.getItemBackgroundRes();
    }

    @Dimension
    public int getItemIconSize() {
        return this.f2352b.getItemIconSize();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f2352b.getIconTintList();
    }

    @Nullable
    public ColorStateList getItemRippleColor() {
        return this.f2354d;
    }

    @StyleRes
    public int getItemTextAppearanceActive() {
        return this.f2352b.getItemTextAppearanceActive();
    }

    @StyleRes
    public int getItemTextAppearanceInactive() {
        return this.f2352b.getItemTextAppearanceInactive();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f2352b.getItemTextColor();
    }

    public int getLabelVisibilityMode() {
        return this.f2352b.getLabelVisibilityMode();
    }

    public abstract int getMaxItemCount();

    @NonNull
    public Menu getMenu() {
        return this.f2351a;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public MenuView getMenuView() {
        return this.f2352b;
    }

    @NonNull
    protected NavigationBarPresenter getPresenter() {
        return this.f2353c;
    }

    @IdRes
    public int getSelectedItemId() {
        return this.f2352b.getSelectedItemId();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        i.e(this);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f2351a.restorePresenterStates(savedState.f2357a);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f2357a = bundle;
        this.f2351a.savePresenterStates(bundle);
        return savedState;
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        super.setElevation(f7);
        i.d(this, f7);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f2352b.setItemBackground(drawable);
        this.f2354d = null;
    }

    public void setItemBackgroundResource(@DrawableRes int i7) {
        this.f2352b.setItemBackgroundRes(i7);
        this.f2354d = null;
    }

    public void setItemIconSize(@Dimension int i7) {
        this.f2352b.setItemIconSize(i7);
    }

    public void setItemIconSizeRes(@DimenRes int i7) {
        setItemIconSize(getResources().getDimensionPixelSize(i7));
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.f2352b.setIconTintList(colorStateList);
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f2354d == colorStateList) {
            if (colorStateList != null || this.f2352b.getItemBackground() == null) {
                return;
            }
            this.f2352b.setItemBackground(null);
            return;
        }
        this.f2354d = colorStateList;
        if (colorStateList == null) {
            this.f2352b.setItemBackground(null);
        } else {
            this.f2352b.setItemBackground(new RippleDrawable(t2.b.a(colorStateList), null, null));
        }
    }

    public void setItemTextAppearanceActive(@StyleRes int i7) {
        this.f2352b.setItemTextAppearanceActive(i7);
    }

    public void setItemTextAppearanceInactive(@StyleRes int i7) {
        this.f2352b.setItemTextAppearanceInactive(i7);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f2352b.setItemTextColor(colorStateList);
    }

    public void setLabelVisibilityMode(int i7) {
        if (this.f2352b.getLabelVisibilityMode() != i7) {
            this.f2352b.setLabelVisibilityMode(i7);
            this.f2353c.updateMenuView(false);
        }
    }

    public void setOnItemReselectedListener(@Nullable c cVar) {
    }

    public void setOnItemSelectedListener(@Nullable d dVar) {
        this.f2356f = dVar;
    }

    public void setSelectedItemId(@IdRes int i7) {
        MenuItem menuItemFindItem = this.f2351a.findItem(i7);
        if (menuItemFindItem == null || this.f2351a.performItemAction(menuItemFindItem, this.f2353c, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }
}
