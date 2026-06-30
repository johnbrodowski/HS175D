package com.hy.syma.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes.dex */
public class CameraVideoImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6285b;

    public interface a {
    }

    public CameraVideoImageView(Context context) {
        super(context);
        this.f6284a = 0;
        this.f6285b = false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setCameraVideoInterface(a aVar) {
    }

    public void setTouchEnable(boolean z7) {
        this.f6285b = z7;
    }

    public CameraVideoImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6284a = 0;
        this.f6285b = false;
    }
}
