package e4;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;

/* JADX INFO: loaded from: classes.dex */
public class d extends c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final ScaleGestureDetector f7770j;

    public d(Context context) {
        super(context);
        this.f7770j = new ScaleGestureDetector(context, new a());
    }

    @Override // e4.e
    public boolean a() {
        return this.f7770j.isInProgress();
    }

    @Override // e4.c, e4.b, e4.e
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.f7770j.onTouchEvent(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    class a implements ScaleGestureDetector.OnScaleGestureListener {
        a() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            float scaleFactor = scaleGestureDetector.getScaleFactor();
            if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                return false;
            }
            d.this.f7763c.a(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        }
    }
}
