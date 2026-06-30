package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;

/* JADX INFO: loaded from: classes.dex */
public final class a extends MenuBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f2373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2374b;

    public a(Context context, Class cls, int i7) {
        super(context);
        this.f2373a = cls;
        this.f2374b = i7;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    protected MenuItem addInternal(int i7, int i8, int i9, CharSequence charSequence) {
        if (size() + 1 <= this.f2374b) {
            stopDispatchingItemsChanged();
            MenuItem menuItemAddInternal = super.addInternal(i7, i8, i9, charSequence);
            if (menuItemAddInternal instanceof MenuItemImpl) {
                ((MenuItemImpl) menuItemAddInternal).setExclusiveCheckable(true);
            }
            startDispatchingItemsChanged();
            return menuItemAddInternal;
        }
        String simpleName = this.f2373a.getSimpleName();
        throw new IllegalArgumentException("Maximum number of items supported by " + simpleName + " is " + this.f2374b + ". Limit can be checked with " + simpleName + "#getMaxItemCount()");
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder, android.view.Menu
    public SubMenu addSubMenu(int i7, int i8, int i9, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f2373a.getSimpleName() + " does not support submenus");
    }
}
