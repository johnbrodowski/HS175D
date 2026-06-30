package com.hy.syma.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class RockerControlSuperView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f6415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RockerControlView f6416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RockerControlView f6417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animation f6418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Animation f6419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6420f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6421g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6422h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6423i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f6424j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6425k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6426l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6427m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6428n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6429o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f6430p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f6431q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f6432r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f6433s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f6434t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Handler f6435u;

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            RockerControlSuperView.this.f6416b.clearAnimation();
            RockerControlSuperView.this.f6416b.startAnimation(RockerControlSuperView.this.f6419e);
            RockerControlSuperView.this.f6416b.setVisibility(4);
            RockerControlSuperView.this.f6417c.clearAnimation();
            RockerControlSuperView.this.f6417c.startAnimation(RockerControlSuperView.this.f6419e);
            RockerControlSuperView.this.f6417c.setVisibility(4);
            RockerControlSuperView.this.f6423i = false;
        }
    }

    public RockerControlSuperView(Context context) {
        this(context, null);
    }

    private void e() {
        if (getChildCount() <= 0) {
            Log.e("RockerControlSuperView", "getChildCount() <= 0");
            return;
        }
        if (!(getChildAt(0) instanceof RockerControlView)) {
            Log.e("RockerControlSuperView", "getChildAt(0) != JoystickControlView");
            return;
        }
        if (this.f6416b == null) {
            this.f6416b = (RockerControlView) getChildAt(0);
        }
        if (this.f6417c == null) {
            this.f6417c = (RockerControlView) getChildAt(1);
        }
        Log.e("RockerControlSuperView", "joyView =" + this.f6416b + "/" + this.f6417c);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        e();
        this.f6426l = i7 / 2;
        this.f6427m = i8 / 2;
        this.f6424j = i7 / 4;
        this.f6425k = (i7 * 3) / 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x012e A[Catch: IllegalArgumentException -> 0x00a0, TryCatch #0 {IllegalArgumentException -> 0x00a0, blocks: (B:8:0x0010, B:19:0x0076, B:21:0x009a, B:26:0x00a3, B:38:0x012a, B:37:0x0127, B:39:0x012e, B:41:0x013b, B:43:0x016f, B:44:0x0180, B:51:0x01ce, B:53:0x01d2, B:55:0x01d6, B:57:0x01da, B:45:0x0183, B:47:0x0187, B:49:0x01bb, B:50:0x01cc, B:58:0x01e3, B:60:0x0200, B:63:0x0212, B:65:0x021d, B:67:0x0221, B:69:0x0245, B:71:0x024e, B:74:0x0255, B:75:0x0257, B:77:0x026a, B:78:0x0278, B:80:0x028b, B:81:0x0299, B:83:0x02ab, B:84:0x02bc, B:107:0x03b2, B:109:0x03ba, B:110:0x03bf, B:112:0x03c3, B:114:0x03c7, B:116:0x03cb, B:118:0x03cf, B:85:0x02e8, B:87:0x02f3, B:89:0x02f7, B:91:0x031b, B:93:0x0321, B:96:0x0327, B:97:0x0329, B:99:0x033a, B:100:0x0344, B:102:0x0357, B:103:0x0365, B:105:0x0377, B:106:0x0388, B:28:0x00a9, B:30:0x00b1, B:33:0x00d8, B:35:0x00e0), top: B:124:0x0010, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e3 A[Catch: IllegalArgumentException -> 0x00a0, TryCatch #0 {IllegalArgumentException -> 0x00a0, blocks: (B:8:0x0010, B:19:0x0076, B:21:0x009a, B:26:0x00a3, B:38:0x012a, B:37:0x0127, B:39:0x012e, B:41:0x013b, B:43:0x016f, B:44:0x0180, B:51:0x01ce, B:53:0x01d2, B:55:0x01d6, B:57:0x01da, B:45:0x0183, B:47:0x0187, B:49:0x01bb, B:50:0x01cc, B:58:0x01e3, B:60:0x0200, B:63:0x0212, B:65:0x021d, B:67:0x0221, B:69:0x0245, B:71:0x024e, B:74:0x0255, B:75:0x0257, B:77:0x026a, B:78:0x0278, B:80:0x028b, B:81:0x0299, B:83:0x02ab, B:84:0x02bc, B:107:0x03b2, B:109:0x03ba, B:110:0x03bf, B:112:0x03c3, B:114:0x03c7, B:116:0x03cb, B:118:0x03cf, B:85:0x02e8, B:87:0x02f3, B:89:0x02f7, B:91:0x031b, B:93:0x0321, B:96:0x0327, B:97:0x0329, B:99:0x033a, B:100:0x0344, B:102:0x0357, B:103:0x0365, B:105:0x0377, B:106:0x0388, B:28:0x00a9, B:30:0x00b1, B:33:0x00d8, B:35:0x00e0), top: B:124:0x0010, inners: #1 }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instruction units count: 1018
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hy.syma.view.RockerControlSuperView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setDoubleHideMode(boolean z7) {
        this.f6422h = z7;
        this.f6423i = false;
        if (z7) {
            this.f6416b.setVisibility(4);
            this.f6417c.setVisibility(4);
        } else {
            this.f6416b.setVisibility(0);
            this.f6417c.setVisibility(0);
        }
    }

    public void setLeftJoystickControlView(RockerControlView rockerControlView) {
        this.f6416b = rockerControlView;
    }

    public void setRightJoystickControlView(RockerControlView rockerControlView) {
        this.f6417c = rockerControlView;
    }

    public RockerControlSuperView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RockerControlSuperView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6415a = true;
        this.f6420f = true;
        this.f6421g = false;
        this.f6422h = false;
        this.f6423i = false;
        this.f6428n = -1;
        this.f6429o = -1;
        this.f6434t = 1;
        this.f6435u = new a();
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.f6418d = alphaAnimation;
        alphaAnimation.setDuration(200L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.f6419e = alphaAnimation2;
        alphaAnimation2.setDuration(200L);
    }
}
