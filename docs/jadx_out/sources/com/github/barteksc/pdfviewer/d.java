package com.github.barteksc.pdfviewer;

import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class d implements GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener, ScaleGestureDetector.OnScaleGestureListener, View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PDFView f788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private GestureDetector f790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ScaleGestureDetector f791d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f794g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f795h = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f792e = false;

    public d(PDFView pDFView, a aVar) {
        this.f788a = pDFView;
        this.f789b = aVar;
        this.f793f = pDFView.v();
        this.f790c = new GestureDetector(pDFView.getContext(), this);
        this.f791d = new ScaleGestureDetector(pDFView.getContext(), this);
        pDFView.setOnTouchListener(this);
    }

    private void b() {
        if (this.f788a.getScrollHandle() == null || !this.f788a.getScrollHandle().c()) {
            return;
        }
        this.f788a.getScrollHandle().a();
    }

    public void a(boolean z7) {
        if (z7) {
            this.f790c.setOnDoubleTapListener(this);
        } else {
            this.f790c.setOnDoubleTapListener(null);
        }
    }

    public boolean c() {
        return this.f788a.w();
    }

    public void d(MotionEvent motionEvent) {
        this.f788a.D();
        b();
    }

    public void e(boolean z7) {
        this.f792e = z7;
    }

    public void f(boolean z7) {
        this.f793f = z7;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        if (this.f788a.getZoom() < this.f788a.getMidZoom()) {
            this.f788a.T(motionEvent.getX(), motionEvent.getY(), this.f788a.getMidZoom());
            return true;
        }
        if (this.f788a.getZoom() < this.f788a.getMaxZoom()) {
            this.f788a.T(motionEvent.getX(), motionEvent.getY(), this.f788a.getMaxZoom());
            return true;
        }
        this.f788a.K();
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.f789b.j();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f7, float f8) {
        int currentXOffset = (int) this.f788a.getCurrentXOffset();
        int currentYOffset = (int) this.f788a.getCurrentYOffset();
        this.f789b.e(currentXOffset, currentYOffset, (int) f7, (int) f8, currentXOffset * (this.f793f ? 2 : this.f788a.getPageCount()), 0, currentYOffset * (this.f793f ? this.f788a.getPageCount() : 2), 0);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float zoom;
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        float zoom2 = this.f788a.getZoom() * scaleFactor;
        float f7 = 1.0f;
        if (zoom2 >= 1.0f) {
            f7 = 10.0f;
            if (zoom2 > 10.0f) {
                zoom = this.f788a.getZoom();
            }
            this.f788a.P(scaleFactor, new PointF(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY()));
            return true;
        }
        zoom = this.f788a.getZoom();
        scaleFactor = f7 / zoom;
        this.f788a.P(scaleFactor, new PointF(scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY()));
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        this.f795h = true;
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        this.f788a.D();
        b();
        this.f795h = false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f7, float f8) {
        this.f794g = true;
        if (c() || this.f792e) {
            this.f788a.E(-f7, -f8);
        }
        if (!this.f795h || this.f788a.m()) {
            this.f788a.C();
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        n1.a scrollHandle = this.f788a.getScrollHandle();
        if (scrollHandle != null && !this.f788a.n()) {
            if (scrollHandle.c()) {
                scrollHandle.d();
            } else {
                scrollHandle.show();
            }
        }
        this.f788a.performClick();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z7 = this.f790c.onTouchEvent(motionEvent) || this.f791d.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 1 && this.f794g) {
            this.f794g = false;
            d(motionEvent);
        }
        return z7;
    }
}
