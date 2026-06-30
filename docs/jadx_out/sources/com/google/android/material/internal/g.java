package com.google.android.material.internal;

import android.content.Context;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.SubMenuBuilder;

/* JADX INFO: loaded from: classes.dex */
public class g extends SubMenuBuilder {
    public g(Context context, e eVar, MenuItemImpl menuItemImpl) {
        super(context, eVar, menuItemImpl);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder
    public void onItemsChanged(boolean z7) {
        super.onItemsChanged(z7);
        ((MenuBuilder) getParentMenu()).onItemsChanged(z7);
    }
}
