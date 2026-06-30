package com.hy.syma.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class b extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f6647a;

    public b(float f7) {
        this.f6647a = f7;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        float f7 = this.f6647a;
        rect.left = (int) (f7 / 2.0f);
        rect.right = (int) (f7 / 2.0f);
        rect.top = (int) f7;
    }
}
