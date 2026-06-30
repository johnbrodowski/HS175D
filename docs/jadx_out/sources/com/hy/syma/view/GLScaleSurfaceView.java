package com.hy.syma.view;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.hy.syma.activity.MainActivity;
import org.libsdl.app.SDLActivity;

/* JADX INFO: loaded from: classes.dex */
public class GLScaleSurfaceView extends GLSurfaceView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f6304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f6306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f6307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6312i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private double f6313j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private double f6314k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private double f6315l;

    public interface a {
    }

    private class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f6316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f6317b;

        public b(float f7, float f8) {
            this.f6316a = f7;
            this.f6317b = f8;
        }

        public float a() {
            return this.f6316a;
        }

        public float b() {
            return this.f6317b;
        }

        public void c(float f7) {
            this.f6316a = f7;
        }

        public void d(float f7) {
            this.f6317b = f7;
        }
    }

    public GLScaleSurfaceView(Context context) {
        super(context);
        this.f6304a = 0.0f;
        this.f6305b = 0.0f;
        this.f6306c = new b(0.0f, 0.0f);
        this.f6307d = 1.0f;
        this.f6308e = 1.0f;
        this.f6309f = 0;
        this.f6310g = 0;
        this.f6311h = 0;
        this.f6312i = 0;
    }

    private float a(MotionEvent motionEvent) {
        float x7 = motionEvent.getX(0) - motionEvent.getX(1);
        float y7 = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x7 * x7) + (y7 * y7));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.f6313j = Math.sqrt((i7 * i7) + (i8 * i8)) / 30.0d;
        this.f6314k = i7 / 40;
        this.f6315l = i8 / 40;
        this.f6309f = getWidth() / 2;
        this.f6310g = getHeight() / 2;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1) {
            this.f6304a = 0.0f;
            this.f6306c.c(0.0f);
            this.f6306c.d(0.0f);
            if (MainActivity.A7 == 7) {
                SDLActivity.nativeSetKcfClick((int) motionEvent.getX(), (int) motionEvent.getY());
            }
        } else if (action == 2) {
            if (motionEvent.getPointerCount() == 2) {
                this.f6306c.c(0.0f);
                this.f6306c.d(0.0f);
                if (this.f6304a == 0.0f) {
                    this.f6304a = a(motionEvent);
                } else {
                    this.f6305b = a(motionEvent);
                    if (Math.abs(r7 - this.f6304a) >= this.f6313j) {
                        this.f6304a = this.f6305b;
                    }
                }
            } else if (motionEvent.getPointerCount() == 1) {
                if (this.f6306c.a() == 0.0f && this.f6306c.b() == 0.0f) {
                    this.f6306c.c(motionEvent.getX());
                    this.f6306c.d(motionEvent.getY());
                } else {
                    float x7 = motionEvent.getX() - this.f6306c.a();
                    float y7 = motionEvent.getY() - this.f6306c.b();
                    if (Math.abs(x7) <= this.f6314k) {
                        Math.abs(y7);
                    }
                }
            }
        }
        return true;
    }

    public void setOnMatrixEvent(a aVar) {
    }

    public GLScaleSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6304a = 0.0f;
        this.f6305b = 0.0f;
        this.f6306c = new b(0.0f, 0.0f);
        this.f6307d = 1.0f;
        this.f6308e = 1.0f;
        this.f6309f = 0;
        this.f6310g = 0;
        this.f6311h = 0;
        this.f6312i = 0;
    }
}
