package com.badlogic.gdx.backends.android.surfaceview;

import android.opengl.GLSurfaceView;
import com.badlogic.gdx.backends.android.surfaceview.b;

/* JADX INFO: loaded from: classes.dex */
public class GLSurfaceView20 extends GLSurfaceView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f606a;

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i7, int i8) {
        b.a aVarA = this.f606a.a(i7, i8);
        setMeasuredDimension(aVarA.f666a, aVarA.f667b);
    }
}
