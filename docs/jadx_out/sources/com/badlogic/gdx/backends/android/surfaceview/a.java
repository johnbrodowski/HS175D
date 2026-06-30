package com.badlogic.gdx.backends.android.surfaceview;

import android.view.View;
import com.badlogic.gdx.backends.android.surfaceview.b;

/* JADX INFO: loaded from: classes.dex */
public class a implements b {
    @Override // com.badlogic.gdx.backends.android.surfaceview.b
    public b.a a(int i7, int i8) {
        return new b.a(View.MeasureSpec.getSize(i7), View.MeasureSpec.getSize(i8));
    }
}
