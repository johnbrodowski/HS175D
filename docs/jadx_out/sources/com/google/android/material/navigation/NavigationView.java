package com.google.android.material.navigation;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.TintTypedArray;
import androidx.constraintlayout.solver.widgets.analyzer.BasicMeasure;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.e;
import com.google.android.material.internal.f;
import v2.h;
import v2.i;
import v2.m;

/* JADX INFO: loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f2360m = {R.attr.state_checked};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f2361n = {-16842910};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f2362o = R$style.Widget_Design_NavigationView;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f2363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f f2364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    c f2365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f2366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f2367j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MenuInflater f2368k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f2369l;

    class a implements MenuBuilder.Callback {
        a() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public boolean onMenuItemSelected(MenuBuilder menuBuilder, MenuItem menuItem) {
            c cVar = NavigationView.this.f2365h;
            return cVar != null && cVar.onNavigationItemSelected(menuItem);
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        public void onMenuModeChange(MenuBuilder menuBuilder) {
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            NavigationView navigationView = NavigationView.this;
            navigationView.getLocationOnScreen(navigationView.f2367j);
            boolean z7 = NavigationView.this.f2367j[1] == 0;
            NavigationView.this.f2364g.m(z7);
            NavigationView.this.setDrawTopInsetForeground(z7);
            Activity activityA = com.google.android.material.internal.b.a(NavigationView.this.getContext());
            if (activityA != null) {
                NavigationView.this.setDrawBottomInsetForeground((activityA.findViewById(R.id.content).getHeight() == NavigationView.this.getHeight()) && (Color.alpha(activityA.getWindow().getNavigationBarColor()) != 0));
            }
        }
    }

    public interface c {
        boolean onNavigationItemSelected(MenuItem menuItem);
    }

    public NavigationView(@NonNull Context context) {
        this(context, null);
    }

    private ColorStateList d(int i7) {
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
        int[] iArr = f2361n;
        return new ColorStateList(new int[][]{iArr, f2360m, FrameLayout.EMPTY_STATE_SET}, new int[]{colorStateList.getColorForState(iArr, defaultColor), i8, defaultColor});
    }

    private final Drawable e(TintTypedArray tintTypedArray) {
        h hVar = new h(m.b(getContext(), tintTypedArray.getResourceId(R$styleable.NavigationView_itemShapeAppearance, 0), tintTypedArray.getResourceId(R$styleable.NavigationView_itemShapeAppearanceOverlay, 0)).m());
        hVar.a0(s2.c.b(getContext(), tintTypedArray, R$styleable.NavigationView_itemShapeFillColor));
        return new InsetDrawable((Drawable) hVar, tintTypedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetStart, 0), tintTypedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetTop, 0), tintTypedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetEnd, 0), tintTypedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetBottom, 0));
    }

    private boolean f(TintTypedArray tintTypedArray) {
        return tintTypedArray.hasValue(R$styleable.NavigationView_itemShapeAppearance) || tintTypedArray.hasValue(R$styleable.NavigationView_itemShapeAppearanceOverlay);
    }

    private MenuInflater getMenuInflater() {
        if (this.f2368k == null) {
            this.f2368k = new SupportMenuInflater(getContext());
        }
        return this.f2368k;
    }

    private void i() {
        this.f2369l = new b();
        getViewTreeObserver().addOnGlobalLayoutListener(this.f2369l);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    protected void a(WindowInsetsCompat windowInsetsCompat) {
        this.f2364g.c(windowInsetsCompat);
    }

    public View g(int i7) {
        return this.f2364g.l(i7);
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.f2364g.d();
    }

    public int getHeaderCount() {
        return this.f2364g.e();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f2364g.f();
    }

    @Dimension
    public int getItemHorizontalPadding() {
        return this.f2364g.g();
    }

    @Dimension
    public int getItemIconPadding() {
        return this.f2364g.h();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f2364g.k();
    }

    public int getItemMaxLines() {
        return this.f2364g.i();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f2364g.j();
    }

    @NonNull
    public Menu getMenu() {
        return this.f2363f;
    }

    public void h(int i7) {
        this.f2364g.y(true);
        getMenuInflater().inflate(i7, this.f2363f);
        this.f2364g.y(false);
        this.f2364g.updateMenuView(false);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        i.e(this);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f2369l);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i7, int i8) {
        int mode = View.MeasureSpec.getMode(i7);
        if (mode == Integer.MIN_VALUE) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i7), this.f2366i), BasicMeasure.EXACTLY);
        } else if (mode == 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(this.f2366i, BasicMeasure.EXACTLY);
        }
        super.onMeasure(i7, i8);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f2363f.restorePresenterStates(savedState.f2370a);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        savedState.f2370a = bundle;
        this.f2363f.savePresenterStates(bundle);
        return savedState;
    }

    public void setCheckedItem(@IdRes int i7) {
        MenuItem menuItemFindItem = this.f2363f.findItem(i7);
        if (menuItemFindItem != null) {
            this.f2364g.n((MenuItemImpl) menuItemFindItem);
        }
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        super.setElevation(f7);
        i.d(this, f7);
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        this.f2364g.p(drawable);
    }

    public void setItemBackgroundResource(@DrawableRes int i7) {
        setItemBackground(ContextCompat.getDrawable(getContext(), i7));
    }

    public void setItemHorizontalPadding(@Dimension int i7) {
        this.f2364g.q(i7);
    }

    public void setItemHorizontalPaddingResource(@DimenRes int i7) {
        this.f2364g.q(getResources().getDimensionPixelSize(i7));
    }

    public void setItemIconPadding(@Dimension int i7) {
        this.f2364g.r(i7);
    }

    public void setItemIconPaddingResource(int i7) {
        this.f2364g.r(getResources().getDimensionPixelSize(i7));
    }

    public void setItemIconSize(@Dimension int i7) {
        this.f2364g.s(i7);
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        this.f2364g.t(colorStateList);
    }

    public void setItemMaxLines(int i7) {
        this.f2364g.u(i7);
    }

    public void setItemTextAppearance(@StyleRes int i7) {
        this.f2364g.v(i7);
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        this.f2364g.w(colorStateList);
    }

    public void setNavigationItemSelectedListener(@Nullable c cVar) {
        this.f2365h = cVar;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i7) {
        super.setOverScrollMode(i7);
        f fVar = this.f2364g;
        if (fVar != null) {
            fVar.x(i7);
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Bundle f2370a;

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

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2370a = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeBundle(this.f2370a);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public NavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.navigationViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i7) {
        ColorStateList colorStateListD;
        int resourceId;
        boolean z7;
        int i8 = f2362o;
        super(w2.a.c(context, attributeSet, i7, i8), attributeSet, i7);
        f fVar = new f();
        this.f2364g = fVar;
        this.f2367j = new int[2];
        Context context2 = getContext();
        e eVar = new e(context2);
        this.f2363f = eVar;
        TintTypedArray tintTypedArrayI = com.google.android.material.internal.m.i(context2, attributeSet, R$styleable.NavigationView, i7, i8, new int[0]);
        int i9 = R$styleable.NavigationView_android_background;
        if (tintTypedArrayI.hasValue(i9)) {
            ViewCompat.setBackground(this, tintTypedArrayI.getDrawable(i9));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            m mVarM = m.e(context2, attributeSet, i7, i8).m();
            Drawable background = getBackground();
            h hVar = new h(mVarM);
            if (background instanceof ColorDrawable) {
                hVar.a0(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
            }
            hVar.P(context2);
            ViewCompat.setBackground(this, hVar);
        }
        if (tintTypedArrayI.hasValue(R$styleable.NavigationView_elevation)) {
            setElevation(tintTypedArrayI.getDimensionPixelSize(r12, 0));
        }
        setFitsSystemWindows(tintTypedArrayI.getBoolean(R$styleable.NavigationView_android_fitsSystemWindows, false));
        this.f2366i = tintTypedArrayI.getDimensionPixelSize(R$styleable.NavigationView_android_maxWidth, 0);
        int i10 = R$styleable.NavigationView_itemIconTint;
        if (tintTypedArrayI.hasValue(i10)) {
            colorStateListD = tintTypedArrayI.getColorStateList(i10);
        } else {
            colorStateListD = d(R.attr.textColorSecondary);
        }
        int i11 = R$styleable.NavigationView_itemTextAppearance;
        if (tintTypedArrayI.hasValue(i11)) {
            resourceId = tintTypedArrayI.getResourceId(i11, 0);
            z7 = true;
        } else {
            resourceId = 0;
            z7 = false;
        }
        int i12 = R$styleable.NavigationView_itemIconSize;
        if (tintTypedArrayI.hasValue(i12)) {
            setItemIconSize(tintTypedArrayI.getDimensionPixelSize(i12, 0));
        }
        int i13 = R$styleable.NavigationView_itemTextColor;
        ColorStateList colorStateList = tintTypedArrayI.hasValue(i13) ? tintTypedArrayI.getColorStateList(i13) : null;
        if (!z7 && colorStateList == null) {
            colorStateList = d(R.attr.textColorPrimary);
        }
        Drawable drawable = tintTypedArrayI.getDrawable(R$styleable.NavigationView_itemBackground);
        if (drawable == null && f(tintTypedArrayI)) {
            drawable = e(tintTypedArrayI);
        }
        int i14 = R$styleable.NavigationView_itemHorizontalPadding;
        if (tintTypedArrayI.hasValue(i14)) {
            fVar.q(tintTypedArrayI.getDimensionPixelSize(i14, 0));
        }
        int dimensionPixelSize = tintTypedArrayI.getDimensionPixelSize(R$styleable.NavigationView_itemIconPadding, 0);
        setItemMaxLines(tintTypedArrayI.getInt(R$styleable.NavigationView_itemMaxLines, 1));
        eVar.setCallback(new a());
        fVar.o(1);
        fVar.initForMenu(context2, eVar);
        fVar.t(colorStateListD);
        fVar.x(getOverScrollMode());
        if (z7) {
            fVar.v(resourceId);
        }
        fVar.w(colorStateList);
        fVar.p(drawable);
        fVar.r(dimensionPixelSize);
        eVar.addMenuPresenter(fVar);
        addView((View) fVar.getMenuView(this));
        int i15 = R$styleable.NavigationView_menu;
        if (tintTypedArrayI.hasValue(i15)) {
            h(tintTypedArrayI.getResourceId(i15, 0));
        }
        int i16 = R$styleable.NavigationView_headerLayout;
        if (tintTypedArrayI.hasValue(i16)) {
            g(tintTypedArrayI.getResourceId(i16, 0));
        }
        tintTypedArrayI.recycle();
        i();
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f2363f.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.f2364g.n((MenuItemImpl) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
