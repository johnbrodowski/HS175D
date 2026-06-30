package com.badlogic.gdx.backends.android.surfaceview;

import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.badlogic.gdx.backends.android.surfaceview.b;

/* JADX INFO: loaded from: classes.dex */
public class GLSurfaceView20API18 extends GLSurfaceViewAPI18 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final b f607l;

    class a extends BaseInputConnection {
        a(View view, boolean z7) {
            super(view, z7);
        }

        private void a(int i7) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            super.sendKeyEvent(new KeyEvent(jUptimeMillis, jUptimeMillis, 0, i7, 0, 0, -1, 0, 6));
            super.sendKeyEvent(new KeyEvent(SystemClock.uptimeMillis(), jUptimeMillis, 1, i7, 0, 0, -1, 0, 6));
        }

        @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int i7, int i8) {
            if (i7 != 1 || i8 != 0) {
                return super.deleteSurroundingText(i7, i8);
            }
            a(67);
            return true;
        }
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (editorInfo != null) {
            editorInfo.imeOptions |= 268435456;
        }
        return new a(this, false);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int i7, int i8) {
        b.a aVarA = this.f607l.a(i7, i8);
        setMeasuredDimension(aVarA.f666a, aVarA.f667b);
    }
}
