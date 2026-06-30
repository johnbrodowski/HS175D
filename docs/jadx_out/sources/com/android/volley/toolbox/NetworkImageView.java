package com.android.volley.toolbox;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class NetworkImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f542c;

    class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final /* synthetic */ boolean f544b;

        a(boolean z7) {
            this.f544b = z7;
        }
    }

    public NetworkImageView(Context context) {
        this(context, null);
    }

    private void a(boolean z7) {
        int width = getWidth();
        int height = getHeight();
        if (width == 0 && height == 0) {
            return;
        }
        if (TextUtils.isEmpty(this.f540a)) {
            setImageBitmap(null);
        } else {
            new a(z7);
            throw null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        super.onLayout(z7, i7, i8, i9, i10);
        a(true);
    }

    public void setDefaultImageResId(int i7) {
        this.f541b = i7;
    }

    public void setErrorImageResId(int i7) {
        this.f542c = i7;
    }

    public NetworkImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NetworkImageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
