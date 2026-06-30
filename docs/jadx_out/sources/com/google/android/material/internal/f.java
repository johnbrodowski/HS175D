package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.ListMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import com.google.android.material.R$dimen;
import com.google.android.material.R$layout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f implements MenuPresenter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NavigationMenuView f2229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    LinearLayout f2230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MenuPresenter.Callback f2231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    MenuBuilder f2232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    c f2234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    LayoutInflater f2235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f2236h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f2237i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    ColorStateList f2238j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ColorStateList f2239k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Drawable f2240l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f2241m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f2242n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f2243o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    boolean f2244p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f2246r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2247s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    int f2248t;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f2245q = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f2249u = -1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final View.OnClickListener f2250v = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z7 = true;
            f.this.y(true);
            MenuItemImpl itemData = ((NavigationMenuItemView) view).getItemData();
            f fVar = f.this;
            boolean zPerformItemAction = fVar.f2232d.performItemAction(itemData, fVar, 0);
            if (itemData != null && itemData.isCheckable() && zPerformItemAction) {
                f.this.f2234f.j(itemData);
            } else {
                z7 = false;
            }
            f.this.y(false);
            if (z7) {
                f.this.updateMenuView(false);
            }
        }
    }

    private static class b extends l {
        public b(View view) {
            super(view);
        }
    }

    private class c extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ArrayList f2252a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MenuItemImpl f2253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f2254c;

        c() {
            h();
        }

        private void a(int i7, int i8) {
            while (i7 < i8) {
                ((g) this.f2252a.get(i7)).f2259b = true;
                i7++;
            }
        }

        private void h() {
            if (this.f2254c) {
                return;
            }
            boolean z7 = true;
            this.f2254c = true;
            this.f2252a.clear();
            this.f2252a.add(new d());
            int size = f.this.f2232d.getVisibleItems().size();
            int i7 = -1;
            int i8 = 0;
            boolean z8 = false;
            int size2 = 0;
            while (i8 < size) {
                MenuItemImpl menuItemImpl = f.this.f2232d.getVisibleItems().get(i8);
                if (menuItemImpl.isChecked()) {
                    j(menuItemImpl);
                }
                if (menuItemImpl.isCheckable()) {
                    menuItemImpl.setExclusiveCheckable(false);
                }
                if (menuItemImpl.hasSubMenu()) {
                    SubMenu subMenu = menuItemImpl.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i8 != 0) {
                            this.f2252a.add(new C0025f(f.this.f2248t, 0));
                        }
                        this.f2252a.add(new g(menuItemImpl));
                        int size3 = this.f2252a.size();
                        int size4 = subMenu.size();
                        int i9 = 0;
                        boolean z9 = false;
                        while (i9 < size4) {
                            MenuItemImpl menuItemImpl2 = (MenuItemImpl) subMenu.getItem(i9);
                            if (menuItemImpl2.isVisible()) {
                                if (!z9 && menuItemImpl2.getIcon() != null) {
                                    z9 = z7;
                                }
                                if (menuItemImpl2.isCheckable()) {
                                    menuItemImpl2.setExclusiveCheckable(false);
                                }
                                if (menuItemImpl.isChecked()) {
                                    j(menuItemImpl);
                                }
                                this.f2252a.add(new g(menuItemImpl2));
                            }
                            i9++;
                            z7 = true;
                        }
                        if (z9) {
                            a(size3, this.f2252a.size());
                        }
                    }
                } else {
                    int groupId = menuItemImpl.getGroupId();
                    if (groupId != i7) {
                        size2 = this.f2252a.size();
                        z8 = menuItemImpl.getIcon() != null;
                        if (i8 != 0) {
                            size2++;
                            ArrayList arrayList = this.f2252a;
                            int i10 = f.this.f2248t;
                            arrayList.add(new C0025f(i10, i10));
                        }
                    } else if (!z8 && menuItemImpl.getIcon() != null) {
                        a(size2, this.f2252a.size());
                        z8 = true;
                    }
                    g gVar = new g(menuItemImpl);
                    gVar.f2259b = z8;
                    this.f2252a.add(gVar);
                    i7 = groupId;
                }
                i8++;
                z7 = true;
            }
            this.f2254c = false;
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            MenuItemImpl menuItemImpl = this.f2253b;
            if (menuItemImpl != null) {
                bundle.putInt("android:menu:checked", menuItemImpl.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.f2252a.size();
            for (int i7 = 0; i7 < size; i7++) {
                e eVar = (e) this.f2252a.get(i7);
                if (eVar instanceof g) {
                    MenuItemImpl menuItemImplA = ((g) eVar).a();
                    View actionView = menuItemImplA != null ? menuItemImplA.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(menuItemImplA.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        public MenuItemImpl c() {
            return this.f2253b;
        }

        int d() {
            int i7 = f.this.f2230b.getChildCount() == 0 ? 0 : 1;
            for (int i8 = 0; i8 < f.this.f2234f.getItemCount(); i8++) {
                if (f.this.f2234f.getItemViewType(i8) == 0) {
                    i7++;
                }
            }
            return i7;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(l lVar, int i7) {
            int itemViewType = getItemViewType(i7);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    ((TextView) lVar.itemView).setText(((g) this.f2252a.get(i7)).a().getTitle());
                    return;
                } else {
                    if (itemViewType != 2) {
                        return;
                    }
                    C0025f c0025f = (C0025f) this.f2252a.get(i7);
                    lVar.itemView.setPadding(0, c0025f.b(), 0, c0025f.a());
                    return;
                }
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar.itemView;
            navigationMenuItemView.setIconTintList(f.this.f2239k);
            f fVar = f.this;
            if (fVar.f2237i) {
                navigationMenuItemView.setTextAppearance(fVar.f2236h);
            }
            ColorStateList colorStateList = f.this.f2238j;
            if (colorStateList != null) {
                navigationMenuItemView.setTextColor(colorStateList);
            }
            Drawable drawable = f.this.f2240l;
            ViewCompat.setBackground(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
            g gVar = (g) this.f2252a.get(i7);
            navigationMenuItemView.setNeedsEmptyIcon(gVar.f2259b);
            navigationMenuItemView.setHorizontalPadding(f.this.f2241m);
            navigationMenuItemView.setIconPadding(f.this.f2242n);
            f fVar2 = f.this;
            if (fVar2.f2244p) {
                navigationMenuItemView.setIconSize(fVar2.f2243o);
            }
            navigationMenuItemView.setMaxLines(f.this.f2246r);
            navigationMenuItemView.initialize(gVar.a(), 0);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public l onCreateViewHolder(ViewGroup viewGroup, int i7) {
            if (i7 == 0) {
                f fVar = f.this;
                return new i(fVar.f2235g, viewGroup, fVar.f2250v);
            }
            if (i7 == 1) {
                return new k(f.this.f2235g, viewGroup);
            }
            if (i7 == 2) {
                return new j(f.this.f2235g, viewGroup);
            }
            if (i7 != 3) {
                return null;
            }
            return new b(f.this.f2230b);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(l lVar) {
            if (lVar instanceof i) {
                ((NavigationMenuItemView) lVar.itemView).c();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f2252a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i7) {
            return i7;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i7) {
            e eVar = (e) this.f2252a.get(i7);
            if (eVar instanceof C0025f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).a().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        public void i(Bundle bundle) {
            MenuItemImpl menuItemImplA;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            MenuItemImpl menuItemImplA2;
            int i7 = bundle.getInt("android:menu:checked", 0);
            if (i7 != 0) {
                this.f2254c = true;
                int size = this.f2252a.size();
                int i8 = 0;
                while (true) {
                    if (i8 >= size) {
                        break;
                    }
                    e eVar = (e) this.f2252a.get(i8);
                    if ((eVar instanceof g) && (menuItemImplA2 = ((g) eVar).a()) != null && menuItemImplA2.getItemId() == i7) {
                        j(menuItemImplA2);
                        break;
                    }
                    i8++;
                }
                this.f2254c = false;
                h();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.f2252a.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    e eVar2 = (e) this.f2252a.get(i9);
                    if ((eVar2 instanceof g) && (menuItemImplA = ((g) eVar2).a()) != null && (actionView = menuItemImplA.getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(menuItemImplA.getItemId())) != null) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        public void j(MenuItemImpl menuItemImpl) {
            if (this.f2253b == menuItemImpl || !menuItemImpl.isCheckable()) {
                return;
            }
            MenuItemImpl menuItemImpl2 = this.f2253b;
            if (menuItemImpl2 != null) {
                menuItemImpl2.setChecked(false);
            }
            this.f2253b = menuItemImpl;
            menuItemImpl.setChecked(true);
        }

        public void k(boolean z7) {
            this.f2254c = z7;
        }

        public void l() {
            h();
            notifyDataSetChanged();
        }
    }

    private static class d implements e {
        d() {
        }
    }

    private interface e {
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.f$f, reason: collision with other inner class name */
    private static class C0025f implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f2256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f2257b;

        public C0025f(int i7, int i8) {
            this.f2256a = i7;
            this.f2257b = i8;
        }

        public int a() {
            return this.f2257b;
        }

        public int b() {
            return this.f2256a;
        }
    }

    private static class g implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MenuItemImpl f2258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f2259b;

        g(MenuItemImpl menuItemImpl) {
            this.f2258a = menuItemImpl;
        }

        public MenuItemImpl a() {
            return this.f2258a;
        }
    }

    private class h extends RecyclerViewAccessibilityDelegate {
        h(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate, androidx.core.view.AccessibilityDelegateCompat
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(f.this.f2234f.d(), 0, false));
        }
    }

    private static class i extends l {
        public i(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(R$layout.design_navigation_item, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    private static class j extends l {
        public j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R$layout.design_navigation_item_separator, viewGroup, false));
        }
    }

    private static class k extends l {
        public k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(R$layout.design_navigation_item_subheader, viewGroup, false));
        }
    }

    private static abstract class l extends RecyclerView.ViewHolder {
        public l(View view) {
            super(view);
        }
    }

    private void z() {
        int i7 = (this.f2230b.getChildCount() == 0 && this.f2245q) ? this.f2247s : 0;
        NavigationMenuView navigationMenuView = this.f2229a;
        navigationMenuView.setPadding(0, i7, 0, navigationMenuView.getPaddingBottom());
    }

    public void b(View view) {
        this.f2230b.addView(view);
        NavigationMenuView navigationMenuView = this.f2229a;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    public void c(WindowInsetsCompat windowInsetsCompat) {
        int systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
        if (this.f2247s != systemWindowInsetTop) {
            this.f2247s = systemWindowInsetTop;
            z();
        }
        NavigationMenuView navigationMenuView = this.f2229a;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, windowInsetsCompat.getSystemWindowInsetBottom());
        ViewCompat.dispatchApplyWindowInsets(this.f2230b, windowInsetsCompat);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean collapseItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    public MenuItemImpl d() {
        return this.f2234f.c();
    }

    public int e() {
        return this.f2230b.getChildCount();
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean expandItemActionView(MenuBuilder menuBuilder, MenuItemImpl menuItemImpl) {
        return false;
    }

    public Drawable f() {
        return this.f2240l;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean flagActionItems() {
        return false;
    }

    public int g() {
        return this.f2241m;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return this.f2233e;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public MenuView getMenuView(ViewGroup viewGroup) {
        if (this.f2229a == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.f2235g.inflate(R$layout.design_navigation_menu, viewGroup, false);
            this.f2229a = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new h(this.f2229a));
            if (this.f2234f == null) {
                this.f2234f = new c();
            }
            int i7 = this.f2249u;
            if (i7 != -1) {
                this.f2229a.setOverScrollMode(i7);
            }
            this.f2230b = (LinearLayout) this.f2235g.inflate(R$layout.design_navigation_item_header, (ViewGroup) this.f2229a, false);
            this.f2229a.setAdapter(this.f2234f);
        }
        return this.f2229a;
    }

    public int h() {
        return this.f2242n;
    }

    public int i() {
        return this.f2246r;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void initForMenu(Context context, MenuBuilder menuBuilder) {
        this.f2235g = LayoutInflater.from(context);
        this.f2232d = menuBuilder;
        this.f2248t = context.getResources().getDimensionPixelOffset(R$dimen.design_navigation_separator_vertical_padding);
    }

    public ColorStateList j() {
        return this.f2238j;
    }

    public ColorStateList k() {
        return this.f2239k;
    }

    public View l(int i7) {
        View viewInflate = this.f2235g.inflate(i7, (ViewGroup) this.f2230b, false);
        b(viewInflate);
        return viewInflate;
    }

    public void m(boolean z7) {
        if (this.f2245q != z7) {
            this.f2245q = z7;
            z();
        }
    }

    public void n(MenuItemImpl menuItemImpl) {
        this.f2234f.j(menuItemImpl);
    }

    public void o(int i7) {
        this.f2233e = i7;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void onCloseMenu(MenuBuilder menuBuilder, boolean z7) {
        MenuPresenter.Callback callback = this.f2231c;
        if (callback != null) {
            callback.onCloseMenu(menuBuilder, z7);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(ListMenuPresenter.VIEWS_TAG);
            if (sparseParcelableArray != null) {
                this.f2229a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.f2234f.i(bundle2);
            }
            SparseArray<Parcelable> sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 != null) {
                this.f2230b.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        if (this.f2229a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f2229a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray(ListMenuPresenter.VIEWS_TAG, sparseArray);
        }
        c cVar = this.f2234f;
        if (cVar != null) {
            bundle.putBundle("android:menu:adapter", cVar.b());
        }
        if (this.f2230b != null) {
            SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
            this.f2230b.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder) {
        return false;
    }

    public void p(Drawable drawable) {
        this.f2240l = drawable;
        updateMenuView(false);
    }

    public void q(int i7) {
        this.f2241m = i7;
        updateMenuView(false);
    }

    public void r(int i7) {
        this.f2242n = i7;
        updateMenuView(false);
    }

    public void s(int i7) {
        if (this.f2243o != i7) {
            this.f2243o = i7;
            this.f2244p = true;
            updateMenuView(false);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void setCallback(MenuPresenter.Callback callback) {
        this.f2231c = callback;
    }

    public void t(ColorStateList colorStateList) {
        this.f2239k = colorStateList;
        updateMenuView(false);
    }

    public void u(int i7) {
        this.f2246r = i7;
        updateMenuView(false);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void updateMenuView(boolean z7) {
        c cVar = this.f2234f;
        if (cVar != null) {
            cVar.l();
        }
    }

    public void v(int i7) {
        this.f2236h = i7;
        this.f2237i = true;
        updateMenuView(false);
    }

    public void w(ColorStateList colorStateList) {
        this.f2238j = colorStateList;
        updateMenuView(false);
    }

    public void x(int i7) {
        this.f2249u = i7;
        NavigationMenuView navigationMenuView = this.f2229a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i7);
        }
    }

    public void y(boolean z7) {
        c cVar = this.f2234f;
        if (cVar != null) {
            cVar.k(z7);
        }
    }
}
