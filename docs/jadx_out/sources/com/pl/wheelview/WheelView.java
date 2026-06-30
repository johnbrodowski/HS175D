package com.pl.wheelview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import com.pl.whellview.R$styleable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class WheelView extends View {
    private int A;
    private int B;
    private boolean C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    Interpolator H;
    int I;
    private int J;
    private int K;
    private int L;
    private boolean M;
    private HandlerThread N;
    private Handler O;
    private int P;
    private Handler Q;
    private LinearGradient R;
    private LinearGradient S;
    private d[] T;
    private int U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f6838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f6839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f6840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f6842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f6843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f6844g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f6845h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f6846i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f6847j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f6848k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6849l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6850m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6851n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6852o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private VelocityTracker f6853p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Paint f6854q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Paint f6855r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6856s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f6857t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f6858u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f6859v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f6860w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f6861x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f6862y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f6863z;

    abstract class a implements Runnable {
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f6864a;

        b(int i7) {
            this.f6864a = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            int iF;
            int iF2;
            WheelView.this.I();
            int selected = WheelView.this.getSelected();
            if (selected != -1) {
                iF2 = (int) ((d) WheelView.this.f6842e.get(selected)).f();
            } else {
                synchronized (WheelView.this.T) {
                    try {
                        iF = 0;
                        if (this.f6864a <= 0) {
                            int length = WheelView.this.T.length - 1;
                            while (true) {
                                if (length >= 0) {
                                    if (WheelView.this.T[length] != null && WheelView.this.T[length].a()) {
                                        iF = (int) WheelView.this.T[length].f();
                                        break;
                                    }
                                    length--;
                                } else {
                                    break;
                                }
                            }
                        } else {
                            int i7 = 0;
                            while (true) {
                                if (i7 < WheelView.this.T.length) {
                                    if (WheelView.this.T[i7] != null && WheelView.this.T[i7].a()) {
                                        iF = (int) WheelView.this.T[i7].f();
                                        break;
                                    }
                                    i7++;
                                } else {
                                    break;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                iF2 = iF;
            }
            int i8 = iF2 > 0 ? iF2 : iF2 * (-1);
            int i9 = iF2 <= 0 ? -1 : 1;
            int i10 = WheelView.this.f6848k;
            while (true) {
                if (i8 == 0) {
                    break;
                }
                i8 -= i10;
                if (i8 < 0) {
                    WheelView.this.P -= i8 * i9;
                    WheelView.this.I();
                    WheelView.this.postInvalidate();
                    try {
                        Thread.sleep(10L);
                        break;
                    } catch (InterruptedException e8) {
                        e8.printStackTrace();
                    }
                } else {
                    WheelView.this.P -= i10 * i9;
                    WheelView.this.I();
                    WheelView.this.postInvalidate();
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e9) {
                        e9.printStackTrace();
                    }
                }
            }
            WheelView.this.M(this.f6864a);
        }
    }

    private class c extends Handler {
        c(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = WheelView.this.L;
            if (WheelView.this.O == null) {
            }
            switch (message.what) {
                case 10010:
                    WheelView.o(WheelView.this);
                    WheelView wheelView = WheelView.this;
                    wheelView.L = (int) (wheelView.H.getInterpolation(wheelView.J / 200.0f) * WheelView.this.I);
                    WheelView wheelView2 = WheelView.this;
                    wheelView2.D(wheelView2.K > 0 ? WheelView.this.L - i7 : (WheelView.this.L - i7) * (-1));
                    if (WheelView.this.J < 200 && WheelView.this.M && (WheelView.this.J < 40 || Math.abs(i7 - WheelView.this.L) >= WheelView.this.f6848k)) {
                        WheelView.this.O.sendEmptyMessageDelayed(10010, 10L);
                    } else {
                        WheelView.this.M = false;
                        WheelView.this.O.sendEmptyMessage(10011);
                    }
                    break;
                case 10011:
                    WheelView wheelView3 = WheelView.this;
                    wheelView3.O(wheelView3.K > 0 ? WheelView.this.f6848k : WheelView.this.f6848k * (-1));
                    WheelView.this.f6841d = false;
                    WheelView.this.M = false;
                    WheelView.this.L = 0;
                    WheelView.this.I = 0;
                    break;
                case 10012:
                    WheelView.this.P += WheelView.this.K > 0 ? WheelView.this.L - i7 : (WheelView.this.L - i7) * (-1);
                    WheelView.this.L = 0;
                    WheelView.this.f6841d = false;
                    WheelView.this.M = false;
                    WheelView.this.I();
                    WheelView.this.postInvalidate();
                    break;
            }
        }
    }

    public interface e {
    }

    public WheelView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f6841d = false;
        this.f6842e = new ArrayList();
        this.f6843f = new ArrayList();
        this.f6846i = 0L;
        this.f6847j = 1.0f;
        this.f6848k = 1;
        this.f6849l = 2;
        this.f6850m = 100;
        this.f6856s = ViewCompat.MEASURED_STATE_MASK;
        this.f6857t = 2.0f;
        this.f6858u = 14.0f;
        this.f6859v = 22.0f;
        this.f6860w = 50.0f;
        this.f6861x = 7;
        this.f6862y = ViewCompat.MEASURED_STATE_MASK;
        this.f6863z = SupportMenu.CATEGORY_MASK;
        this.A = -654311425;
        this.B = -1056964609;
        this.C = true;
        this.D = true;
        this.E = true;
        this.F = true;
        this.G = false;
        this.H = new DecelerateInterpolator(2.0f);
        this.J = 0;
        this.M = false;
        K(context, attributeSet);
        L();
    }

    private void C(int i7) {
        this.P -= i7;
        I();
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(int i7) {
        this.P -= i7;
        I();
        postInvalidate();
    }

    private void E(int i7) {
        this.P -= i7;
        I();
        postInvalidate();
    }

    private void F(Canvas canvas) {
        if (this.f6854q == null) {
            Paint paint = new Paint();
            this.f6854q = paint;
            paint.setColor(this.f6856s);
            this.f6854q.setAntiAlias(true);
            this.f6854q.setStrokeWidth(this.f6857t);
        }
        float f7 = this.f6839b;
        float f8 = this.f6860w;
        float f9 = this.f6857t;
        canvas.drawLine(0.0f, ((f7 / 2.0f) - (f8 / 2.0f)) + f9, this.f6838a, ((f7 / 2.0f) - (f8 / 2.0f)) + f9, this.f6854q);
        float f10 = this.f6839b;
        float f11 = this.f6860w;
        float f12 = this.f6857t;
        canvas.drawLine(0.0f, ((f10 / 2.0f) + (f11 / 2.0f)) - f12, this.f6838a, ((f10 / 2.0f) + (f11 / 2.0f)) - f12, this.f6854q);
    }

    private synchronized void G(Canvas canvas) {
        if (this.G) {
            return;
        }
        synchronized (this.T) {
            try {
                for (d dVar : this.T) {
                    if (dVar != null) {
                        dVar.b(canvas, getMeasuredWidth());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void H(Canvas canvas) {
        if (this.f6855r == null) {
            this.f6855r = new Paint();
            float f7 = this.f6860w;
            int i7 = this.A;
            int i8 = this.B;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.R = new LinearGradient(0.0f, 0.0f, 0.0f, f7, i7, i8, tileMode);
            float f8 = this.f6839b;
            this.S = new LinearGradient(0.0f, f8 - this.f6860w, 0.0f, f8, this.B, this.A, tileMode);
        }
        this.f6855r.setShader(this.R);
        canvas.drawRect(0.0f, 0.0f, this.f6838a, (this.f6861x / 2) * this.f6860w, this.f6855r);
        this.f6855r.setShader(this.S);
        float f9 = this.f6839b;
        canvas.drawRect(0.0f, f9 - ((this.f6861x / 2) * this.f6860w), this.f6838a, f9, this.f6855r);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        if (this.f6842e.isEmpty()) {
            return;
        }
        int i7 = 0;
        if (this.F) {
            if (this.P > this.f6860w * this.f6842e.size()) {
                this.P %= ((int) this.f6860w) * this.f6842e.size();
            } else {
                int i8 = this.P;
                if (i8 < 0) {
                    this.P = (i8 % (((int) this.f6860w) * this.f6842e.size())) + (((int) this.f6860w) * this.f6842e.size());
                }
            }
            float f7 = ((d) this.f6842e.get(0)).f6870d + this.P;
            int iAbs = (int) Math.abs(f7 / this.f6860w);
            int i9 = (int) (f7 - (this.f6860w * iAbs));
            synchronized (this.T) {
                while (i7 < this.T.length) {
                    try {
                        int size = iAbs + i7;
                        if (size < 0) {
                            size += this.f6842e.size();
                        } else if (size >= this.f6842e.size()) {
                            size -= this.f6842e.size();
                        }
                        this.T[i7] = (d) this.f6842e.get(size);
                        this.T[i7].e(((int) (this.f6860w * ((i7 - size) % this.f6842e.size()))) - i9);
                        i7++;
                    } finally {
                    }
                }
            }
            return;
        }
        float f8 = this.P;
        float size2 = this.f6860w * this.f6842e.size();
        int i10 = this.f6861x;
        float f9 = this.f6860w;
        if (f8 > (size2 - ((i10 / 2) * f9)) - f9) {
            float f10 = this.f6861x / 2;
            float f11 = this.f6860w;
            this.P = (int) (((f9 * this.f6842e.size()) - (f10 * f11)) - f11);
            Handler handler = this.O;
            if (handler != null) {
                handler.removeMessages(10010);
                this.O.sendEmptyMessage(10012);
            }
        } else if (this.P < ((-i10) / 2) * f9) {
            this.P = (int) (((-i10) / 2) * f9);
            Handler handler2 = this.O;
            if (handler2 != null) {
                handler2.removeMessages(10010);
                this.O.sendEmptyMessage(10012);
            }
        }
        float f12 = ((d) this.f6842e.get(0)).f6870d + this.P;
        float f13 = this.f6860w;
        int i11 = (int) (f12 / f13);
        int i12 = (int) (f12 - (f13 * i11));
        synchronized (this.T) {
            while (i7 < this.T.length) {
                try {
                    int i13 = i11 + i7;
                    if (i13 < 0 || i13 >= this.f6842e.size()) {
                        i13 = -1;
                    }
                    if (i13 == -1) {
                        this.T[i7] = null;
                    } else {
                        this.T[i7] = (d) this.f6842e.get(i13);
                        this.T[i7].e(((int) (this.f6860w * (i7 - i13))) - i12);
                    }
                    i7++;
                } finally {
                }
            }
        }
    }

    private synchronized void J(int i7, long j7) {
        try {
            this.J = 0;
            int iAbs = Math.abs(i7 / 10);
            if (((long) this.K) * j7 > 0) {
                this.I += iAbs;
            } else {
                this.I = iAbs;
            }
            this.K = (int) j7;
            this.M = true;
            this.O.sendEmptyMessage(10010);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void K(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.WheelView);
        this.f6860w = (int) typedArrayObtainStyledAttributes.getDimension(R$styleable.WheelView_unitHeight, this.f6860w);
        this.f6861x = typedArrayObtainStyledAttributes.getInt(R$styleable.WheelView_itemNumber, this.f6861x);
        this.f6858u = typedArrayObtainStyledAttributes.getDimension(R$styleable.WheelView_normalTextSize, this.f6858u);
        this.f6859v = typedArrayObtainStyledAttributes.getDimension(R$styleable.WheelView_selectedTextSize, this.f6859v);
        this.f6862y = typedArrayObtainStyledAttributes.getColor(R$styleable.WheelView_normalTextColor, this.f6862y);
        this.f6863z = typedArrayObtainStyledAttributes.getColor(R$styleable.WheelView_selectedTextColor, this.f6863z);
        this.f6856s = typedArrayObtainStyledAttributes.getColor(R$styleable.WheelView_lineColor, this.f6856s);
        this.f6857t = typedArrayObtainStyledAttributes.getDimension(R$styleable.WheelView_lineHeight, this.f6857t);
        this.D = typedArrayObtainStyledAttributes.getBoolean(R$styleable.WheelView_noEmpty, true);
        this.C = typedArrayObtainStyledAttributes.getBoolean(R$styleable.WheelView_isEnable, true);
        this.E = typedArrayObtainStyledAttributes.getBoolean(R$styleable.WheelView_isCyclic, true);
        this.A = typedArrayObtainStyledAttributes.getColor(R$styleable.WheelView_maskDarkColor, -654311425);
        this.B = typedArrayObtainStyledAttributes.getColor(R$styleable.WheelView_maskLightColor, -1056964609);
        typedArrayObtainStyledAttributes.recycle();
        float f7 = context.getResources().getDisplayMetrics().density;
        this.f6847j = f7;
        this.f6848k = (int) (1.0f * f7);
        this.f6849l = (int) (f7 * 2.0f);
        int i7 = this.f6861x;
        this.f6839b = i7 * this.f6860w;
        this.T = new d[i7 + 2];
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f6850m = ViewConfiguration.getTapTimeout();
        this.f6852o = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f6851n = viewConfiguration.getScaledMaximumFlingVelocity();
        this.Q = new Handler(Looper.getMainLooper());
    }

    private void L() {
        this.G = true;
        this.f6842e.clear();
        for (int i7 = 0; i7 < this.f6843f.size(); i7++) {
            d dVar = new d(this, null);
            dVar.f6867a = i7;
            dVar.h((String) this.f6843f.get(i7));
            dVar.f6869c = 0;
            dVar.f6870d = (int) (i7 * this.f6860w);
            this.f6842e.add(dVar);
        }
        this.G = false;
        a(this.E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(int i7) {
        if (this.D) {
            synchronized (this.T) {
                try {
                    I();
                    int i8 = 0;
                    for (d dVar : this.T) {
                        if (dVar != null && dVar.g()) {
                            int iF = (int) dVar.f();
                            N(dVar);
                            E(iF);
                            return;
                        }
                    }
                    if (i7 > 0) {
                        while (true) {
                            d[] dVarArr = this.T;
                            if (i8 >= dVarArr.length) {
                                break;
                            }
                            d dVar2 = dVarArr[i8];
                            if (dVar2 != null && dVar2.a()) {
                                int iF2 = (int) this.T[i8].f();
                                N(this.T[i8]);
                                E(iF2);
                                return;
                            }
                            i8++;
                        }
                    } else {
                        for (int length = this.T.length - 1; length >= 0; length--) {
                            d dVar3 = this.T[length];
                            if (dVar3 != null && dVar3.a()) {
                                int iF3 = (int) this.T[length].f();
                                N(this.T[length]);
                                E(iF3);
                                return;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void N(d dVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void O(int i7) {
        Handler handler = this.O;
        if (handler == null) {
            return;
        }
        handler.post(new b(i7));
    }

    private void a(boolean z7) {
        if (this.f6843f.size() < this.f6861x + 2) {
            this.F = false;
        } else {
            this.F = z7;
        }
    }

    static /* synthetic */ int o(WheelView wheelView) {
        int i7 = wheelView.J;
        wheelView.J = i7 + 1;
        return i7;
    }

    public int getItemNumber() {
        return this.f6861x;
    }

    public int getListSize() {
        ArrayList arrayList = this.f6842e;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public int getSelected() {
        synchronized (this.T) {
            try {
                for (d dVar : this.T) {
                    if (dVar != null && dVar.g()) {
                        return dVar.f6867a;
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String getSelectedText() {
        synchronized (this.T) {
            try {
                for (d dVar : this.T) {
                    if (dVar != null && dVar.g()) {
                        return dVar.c();
                    }
                }
                return "";
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        HandlerThread handlerThread = new HandlerThread("goOnHandlerThread");
        this.N = handlerThread;
        handlerThread.setPriority(1);
        this.N.start();
        this.O = new c(this.N.getLooper());
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        HandlerThread handlerThread = this.N;
        if (handlerThread != null && handlerThread.isAlive()) {
            this.N.quit();
            this.O = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f6838a = getWidth();
        F(canvas);
        G(canvas);
        H(canvas);
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        int mode = View.MeasureSpec.getMode(i8);
        if (mode == Integer.MIN_VALUE) {
            int size = View.MeasureSpec.getSize(i8);
            float f7 = size;
            if (f7 < this.f6839b && size != 0) {
                this.f6839b = f7;
                this.f6860w = (int) (f7 / this.f6861x);
            }
        } else if (mode == 1073741824) {
            this.f6839b = View.MeasureSpec.getSize(i8);
            this.f6860w = (int) (r4 / this.f6861x);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i7), (int) this.f6839b);
        if (Math.abs(this.f6840c - this.f6839b) > 0.1d) {
            int selected = getSelected();
            L();
            if (selected != -1) {
                setDefault(selected);
            } else {
                setDefault(this.U);
            }
            this.f6840c = this.f6839b;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.C) {
            return true;
        }
        if (this.f6853p == null) {
            this.f6853p = VelocityTracker.obtain();
        }
        this.f6853p.addMovement(motionEvent);
        int y7 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            if (this.f6841d) {
                this.M = false;
                Handler handler = this.O;
                if (handler != null) {
                    handler.removeMessages(10010);
                    this.O.sendEmptyMessage(10012);
                }
            }
            this.f6841d = true;
            this.f6844g = (int) motionEvent.getY();
            this.f6845h = (int) motionEvent.getY();
            this.f6846i = System.currentTimeMillis();
        } else if (action == 1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f6846i;
            VelocityTracker velocityTracker = this.f6853p;
            velocityTracker.computeCurrentVelocity(1000, this.f6851n);
            int yVelocity = (int) velocityTracker.getYVelocity();
            if (Math.abs(yVelocity) > this.f6852o) {
                J(yVelocity, y7 - this.f6844g);
            } else {
                if (Math.abs(y7 - this.f6844g) > this.f6849l || jCurrentTimeMillis > this.f6850m) {
                    O(y7 - this.f6844g);
                } else {
                    int i7 = this.f6844g;
                    float f7 = i7;
                    float f8 = this.f6860w;
                    int i8 = this.f6861x;
                    if (f7 >= ((i8 / 2) * f8) + ((f8 * 1.0f) / 3.0f) || i7 <= 0) {
                        float f9 = i7;
                        float f10 = this.f6839b;
                        if (f9 <= (f10 - ((i8 / 2) * f8)) - ((1.0f * f8) / 3.0f) || i7 >= f10) {
                            M(y7 - i7);
                        } else {
                            C(-((int) (f8 / 3.0f)));
                            O((-((int) this.f6860w)) / 3);
                        }
                    } else {
                        C((int) (f8 / 3.0f));
                        O(((int) this.f6860w) / 3);
                    }
                }
                this.f6841d = false;
            }
            this.f6853p.recycle();
            this.f6853p = null;
        } else if (action == 2) {
            this.M = false;
            this.f6841d = true;
            C(y7 - this.f6845h);
            this.f6845h = y7;
        }
        return true;
    }

    public void setCyclic(boolean z7) {
        this.E = z7;
        a(z7);
    }

    public void setData(ArrayList<String> arrayList) {
        this.f6843f = arrayList;
        L();
    }

    public void setDefault(int i7) {
        this.U = i7;
        if (!this.f6842e.isEmpty() && i7 <= this.f6842e.size() - 1) {
            this.P = 0;
            Iterator it = this.f6842e.iterator();
            while (it.hasNext()) {
                ((d) it.next()).f6871e = 0;
            }
            I();
            E((int) ((d) this.f6842e.get(i7)).f());
        }
    }

    public void setEnable(boolean z7) {
        this.C = z7;
    }

    public void setItemNumber(int i7) {
        this.f6861x = i7;
        this.f6839b = i7 * this.f6860w;
        this.T = new d[i7 + 2];
        requestLayout();
    }

    public void setOnSelectListener(e eVar) {
    }

    private class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f6867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f6868b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f6869c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f6870d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6871e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private TextPaint f6872f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Rect f6873g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f6874h;

        private d() {
            this.f6867a = 0;
            this.f6868b = "";
            this.f6869c = 0;
            this.f6870d = 0;
            this.f6871e = 0;
            this.f6874h = true;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public synchronized boolean a() {
            /*
                r3 = this;
                monitor-enter(r3)
                int r0 = r3.f6870d     // Catch: java.lang.Throwable -> L46
                int r1 = r3.f6871e     // Catch: java.lang.Throwable -> L46
                int r0 = r0 + r1
                float r0 = (float) r0     // Catch: java.lang.Throwable -> L46
                com.pl.wheelview.WheelView r1 = com.pl.wheelview.WheelView.this     // Catch: java.lang.Throwable -> L46
                int r1 = com.pl.wheelview.WheelView.g(r1)     // Catch: java.lang.Throwable -> L46
                int r1 = r1 / 2
                float r1 = (float) r1     // Catch: java.lang.Throwable -> L46
                com.pl.wheelview.WheelView r2 = com.pl.wheelview.WheelView.this     // Catch: java.lang.Throwable -> L46
                float r2 = com.pl.wheelview.WheelView.n(r2)     // Catch: java.lang.Throwable -> L46
                float r1 = r1 * r2
                com.pl.wheelview.WheelView r2 = com.pl.wheelview.WheelView.this     // Catch: java.lang.Throwable -> L46
                float r2 = com.pl.wheelview.WheelView.n(r2)     // Catch: java.lang.Throwable -> L46
                float r1 = r1 - r2
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 <= 0) goto L48
                int r0 = r3.f6870d     // Catch: java.lang.Throwable -> L46
                int r1 = r3.f6871e     // Catch: java.lang.Throwable -> L46
                int r0 = r0 + r1
                float r0 = (float) r0     // Catch: java.lang.Throwable -> L46
                com.pl.wheelview.WheelView r1 = com.pl.wheelview.WheelView.this     // Catch: java.lang.Throwable -> L46
                int r1 = com.pl.wheelview.WheelView.g(r1)     // Catch: java.lang.Throwable -> L46
                int r1 = r1 / 2
                float r1 = (float) r1     // Catch: java.lang.Throwable -> L46
                com.pl.wheelview.WheelView r2 = com.pl.wheelview.WheelView.this     // Catch: java.lang.Throwable -> L46
                float r2 = com.pl.wheelview.WheelView.n(r2)     // Catch: java.lang.Throwable -> L46
                float r1 = r1 * r2
                com.pl.wheelview.WheelView r2 = com.pl.wheelview.WheelView.this     // Catch: java.lang.Throwable -> L46
                float r2 = com.pl.wheelview.WheelView.n(r2)     // Catch: java.lang.Throwable -> L46
                float r1 = r1 + r2
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 < 0) goto L44
                goto L48
            L44:
                r0 = 1
                goto L49
            L46:
                r0 = move-exception
                goto L4b
            L48:
                r0 = 0
            L49:
                monitor-exit(r3)
                return r0
            L4b:
                monitor-exit(r3)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.pl.wheelview.WheelView.d.a():boolean");
        }

        public void b(Canvas canvas, int i7) {
            if (d()) {
                if (this.f6872f == null) {
                    TextPaint textPaint = new TextPaint();
                    this.f6872f = textPaint;
                    textPaint.setAntiAlias(true);
                }
                if (this.f6873g == null) {
                    this.f6873g = new Rect();
                }
                if (a()) {
                    this.f6872f.setColor(WheelView.this.f6863z);
                    float f7 = f();
                    if (f7 <= 0.0f) {
                        f7 *= -1.0f;
                    }
                    this.f6872f.setTextSize(WheelView.this.f6858u + ((WheelView.this.f6859v - WheelView.this.f6858u) * (1.0f - (f7 / WheelView.this.f6860w))));
                } else {
                    this.f6872f.setColor(WheelView.this.f6862y);
                    this.f6872f.setTextSize(WheelView.this.f6858u);
                }
                if (WheelView.this.f6860w < Math.max(WheelView.this.f6859v, WheelView.this.f6858u)) {
                    this.f6872f.setTextSize(WheelView.this.f6860w - (WheelView.this.f6857t * 2.0f));
                }
                if (this.f6874h) {
                    String str = (String) TextUtils.ellipsize(this.f6868b, this.f6872f, i7, TextUtils.TruncateAt.END);
                    this.f6868b = str;
                    this.f6872f.getTextBounds(str, 0, str.length(), this.f6873g);
                    if (WheelView.this.f6859v == WheelView.this.f6858u) {
                        this.f6874h = false;
                    }
                }
                canvas.drawText(this.f6868b, (this.f6869c + (WheelView.this.f6838a / 2.0f)) - (this.f6873g.width() / 2.0f), this.f6870d + this.f6871e + (WheelView.this.f6860w / 2.0f) + (this.f6873g.height() / 2.0f), this.f6872f);
            }
        }

        public String c() {
            return this.f6868b;
        }

        public synchronized boolean d() {
            if (this.f6870d + this.f6871e <= WheelView.this.f6839b) {
                if (this.f6870d + this.f6871e + WheelView.this.f6860w >= 0.0f) {
                    return true;
                }
            }
            return false;
        }

        public synchronized void e(int i7) {
            this.f6871e = i7;
        }

        public synchronized float f() {
            return ((WheelView.this.f6839b / 2.0f) - (WheelView.this.f6860w / 2.0f)) - (this.f6870d + this.f6871e);
        }

        public synchronized boolean g() {
            boolean z7 = false;
            if (this.f6873g == null) {
                return false;
            }
            if (this.f6870d + this.f6871e >= (((WheelView.this.f6861x / 2) * WheelView.this.f6860w) - (WheelView.this.f6860w / 2.0f)) + (this.f6873g.height() / 2.0f)) {
                if (this.f6870d + this.f6871e <= (((WheelView.this.f6861x / 2) * WheelView.this.f6860w) + (WheelView.this.f6860w / 2.0f)) - (this.f6873g.height() / 2.0f)) {
                    z7 = true;
                }
            }
            return z7;
        }

        public void h(String str) {
            this.f6874h = true;
            this.f6868b = str;
        }

        /* synthetic */ d(WheelView wheelView, a aVar) {
            this();
        }
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6841d = false;
        this.f6842e = new ArrayList();
        this.f6843f = new ArrayList();
        this.f6846i = 0L;
        this.f6847j = 1.0f;
        this.f6848k = 1;
        this.f6849l = 2;
        this.f6850m = 100;
        this.f6856s = ViewCompat.MEASURED_STATE_MASK;
        this.f6857t = 2.0f;
        this.f6858u = 14.0f;
        this.f6859v = 22.0f;
        this.f6860w = 50.0f;
        this.f6861x = 7;
        this.f6862y = ViewCompat.MEASURED_STATE_MASK;
        this.f6863z = SupportMenu.CATEGORY_MASK;
        this.A = -654311425;
        this.B = -1056964609;
        this.C = true;
        this.D = true;
        this.E = true;
        this.F = true;
        this.G = false;
        this.H = new DecelerateInterpolator(2.0f);
        this.J = 0;
        this.M = false;
        K(context, attributeSet);
        L();
    }

    public WheelView(Context context) {
        super(context);
        this.f6841d = false;
        this.f6842e = new ArrayList();
        this.f6843f = new ArrayList();
        this.f6846i = 0L;
        this.f6847j = 1.0f;
        this.f6848k = 1;
        this.f6849l = 2;
        this.f6850m = 100;
        this.f6856s = ViewCompat.MEASURED_STATE_MASK;
        this.f6857t = 2.0f;
        this.f6858u = 14.0f;
        this.f6859v = 22.0f;
        this.f6860w = 50.0f;
        this.f6861x = 7;
        this.f6862y = ViewCompat.MEASURED_STATE_MASK;
        this.f6863z = SupportMenu.CATEGORY_MASK;
        this.A = -654311425;
        this.B = -1056964609;
        this.C = true;
        this.D = true;
        this.E = true;
        this.F = true;
        this.G = false;
        this.H = new DecelerateInterpolator(2.0f);
        this.J = 0;
        this.M = false;
        L();
    }
}
