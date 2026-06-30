package e4;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final float f7761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final float f7762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected f f7763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f7764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f7765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private VelocityTracker f7766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7767g;

    public b(Context context) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f7762b = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f7761a = viewConfiguration.getScaledTouchSlop();
    }

    @Override // e4.e
    public void b(f fVar) {
        this.f7763c = fVar;
    }

    abstract float c(MotionEvent motionEvent);

    abstract float d(MotionEvent motionEvent);

    @Override // e4.e
    public boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int action = motionEvent.getAction();
        if (action == 0) {
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.f7766f = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            } else {
                Log.i("CupcakeGestureDetector", "Velocity tracker is null");
            }
            this.f7764d = c(motionEvent);
            this.f7765e = d(motionEvent);
            this.f7767g = false;
        } else if (action == 1) {
            if (this.f7767g && this.f7766f != null) {
                this.f7764d = c(motionEvent);
                this.f7765e = d(motionEvent);
                this.f7766f.addMovement(motionEvent);
                this.f7766f.computeCurrentVelocity(1000);
                float xVelocity = this.f7766f.getXVelocity();
                float yVelocity = this.f7766f.getYVelocity();
                if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f7762b) {
                    this.f7763c.c(this.f7764d, this.f7765e, -xVelocity, -yVelocity);
                }
            }
            VelocityTracker velocityTracker2 = this.f7766f;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.f7766f = null;
            }
        } else if (action == 2) {
            float fC = c(motionEvent);
            float fD = d(motionEvent);
            float f7 = fC - this.f7764d;
            float f8 = fD - this.f7765e;
            if (!this.f7767g) {
                this.f7767g = Math.sqrt((double) ((f7 * f7) + (f8 * f8))) >= ((double) this.f7761a);
            }
            if (this.f7767g) {
                this.f7763c.b(f7, f8);
                this.f7764d = fC;
                this.f7765e = fD;
                VelocityTracker velocityTracker3 = this.f7766f;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                }
            }
        } else if (action == 3 && (velocityTracker = this.f7766f) != null) {
            velocityTracker.recycle();
            this.f7766f = null;
        }
        return true;
    }
}
