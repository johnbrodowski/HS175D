package e4;

import android.content.Context;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f7769i;

    public c(Context context) {
        super(context);
        this.f7768h = -1;
        this.f7769i = 0;
    }

    @Override // e4.b
    float c(MotionEvent motionEvent) {
        try {
            return motionEvent.getX(this.f7769i);
        } catch (Exception unused) {
            return motionEvent.getX();
        }
    }

    @Override // e4.b
    float d(MotionEvent motionEvent) {
        try {
            return motionEvent.getY(this.f7769i);
        } catch (Exception unused) {
            return motionEvent.getY();
        }
    }

    @Override // e4.b, e4.e
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action == 1 || action == 3) {
                this.f7768h = -1;
            } else if (action == 6) {
                int iA = a.a(motionEvent.getAction());
                if (motionEvent.getPointerId(iA) == this.f7768h) {
                    int i7 = iA != 0 ? 0 : 1;
                    this.f7768h = motionEvent.getPointerId(i7);
                    this.f7764d = motionEvent.getX(i7);
                    this.f7765e = motionEvent.getY(i7);
                }
            }
        } else {
            this.f7768h = motionEvent.getPointerId(0);
        }
        int i8 = this.f7768h;
        this.f7769i = motionEvent.findPointerIndex(i8 != -1 ? i8 : 0);
        return super.onTouchEvent(motionEvent);
    }
}
