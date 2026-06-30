package com.hy.syma.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceView;
import com.hy.syma.activity.MainActivity;
import org.libsdl.app.SDLActivity;

/* JADX INFO: loaded from: classes.dex */
public class ScaleSurfaceView extends SurfaceView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f6478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f6480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f6483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6484j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6485k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6486l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private double f6487m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private double f6488n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private double f6489o;

    public interface a {
    }

    public interface b {
    }

    private class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f6490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f6491b;

        public c(float f7, float f8) {
            this.f6490a = f7;
            this.f6491b = f8;
        }

        public float a() {
            return this.f6490a;
        }

        public float b() {
            return this.f6491b;
        }

        public void c(float f7) {
            this.f6490a = f7;
        }

        public void d(float f7) {
            this.f6491b = f7;
        }
    }

    public interface d {
    }

    public ScaleSurfaceView(Context context) {
        super(context);
        this.f6475a = "ScaleSurfaceView";
        this.f6476b = 0.0f;
        this.f6477c = 0.0f;
        this.f6478d = new c(0.0f, 0.0f);
        this.f6479e = 1.0f;
        this.f6480f = 1.0f;
        this.f6481g = 0;
        this.f6482h = 0;
        this.f6483i = 0;
        this.f6484j = 0;
    }

    private float a(MotionEvent motionEvent) {
        float x7 = motionEvent.getX(0) - motionEvent.getX(1);
        float y7 = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((x7 * x7) + (y7 * y7));
    }

    public d getTouchUPListener() {
        return null;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.f6487m = Math.sqrt((i7 * i7) + (i8 * i8)) / 30.0d;
        this.f6488n = i7 / 40;
        this.f6489o = i8 / 40;
        this.f6481g = getWidth() / 2;
        this.f6482h = getHeight() / 2;
        this.f6485k = i7 / 4;
        this.f6486l = (i8 * 3) / 4;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1) {
            this.f6476b = 0.0f;
            this.f6478d.c(0.0f);
            this.f6478d.d(0.0f);
            if (MainActivity.A7 == 7 && motionEvent.getX() > this.f6485k && motionEvent.getY() < this.f6486l) {
                SDLActivity.nativeSetKcfClick((int) motionEvent.getX(), (int) motionEvent.getY());
            }
        } else if (action == 2) {
            if (motionEvent.getPointerCount() == 2) {
                this.f6478d.c(0.0f);
                this.f6478d.d(0.0f);
                if (this.f6476b == 0.0f) {
                    this.f6476b = a(motionEvent);
                } else {
                    this.f6477c = a(motionEvent);
                    if (Math.abs(r7 - this.f6476b) >= this.f6487m) {
                        this.f6476b = this.f6477c;
                    }
                }
            } else if (motionEvent.getPointerCount() == 1) {
                if (this.f6478d.a() == 0.0f && this.f6478d.b() == 0.0f) {
                    this.f6478d.c(motionEvent.getX());
                    this.f6478d.d(motionEvent.getY());
                } else {
                    float x7 = motionEvent.getX() - this.f6478d.a();
                    float y7 = motionEvent.getY() - this.f6478d.b();
                    if (Math.abs(x7) <= this.f6488n) {
                        Math.abs(y7);
                    }
                }
            }
        }
        return true;
    }

    public void setOnMatrixEvent(a aVar) {
    }

    public void setOnTouchEventListener(b bVar) {
    }

    public void setTouchUPListener(d dVar) {
    }

    public ScaleSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6475a = "ScaleSurfaceView";
        this.f6476b = 0.0f;
        this.f6477c = 0.0f;
        this.f6478d = new c(0.0f, 0.0f);
        this.f6479e = 1.0f;
        this.f6480f = 1.0f;
        this.f6481g = 0;
        this.f6482h = 0;
        this.f6483i = 0;
        this.f6484j = 0;
    }
}
