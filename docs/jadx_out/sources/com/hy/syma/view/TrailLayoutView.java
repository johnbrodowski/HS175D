package com.hy.syma.view;

import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Xfermode;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.hy.hs_fly2.R;
import com.hy.syma.R$drawable;
import com.hy.syma.model.o;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import t4.m;

/* JADX INFO: loaded from: classes.dex */
public class TrailLayoutView extends View {
    private Thread A;
    private f B;
    private ObjectAnimator C;
    private h D;
    private LinearInterpolator E;
    private final int F;
    private int G;
    private int H;
    private Handler I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f6587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Paint f6588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Path f6589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f6590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f6591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Bitmap f6592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Bitmap f6593g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Canvas f6594h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List f6595i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f6596j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Xfermode f6597k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f6598l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f6599m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f6600n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6601o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f6602p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private e f6603q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f6604r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private StringBuffer f6605s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private i f6606t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6607u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6608v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f6609w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f6610x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f6611y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f6612z;

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i7 = message.what;
            if (i7 == 0) {
                Log.i("TrailLayoutView", "TrailThread:MSG_TRAIL_MOVE " + message.arg1 + " " + message.arg2 + " angle:" + message.obj);
                i unused = TrailLayoutView.this.f6606t;
                return;
            }
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        return;
                    }
                    TrailLayoutView.this.s();
                    return;
                }
                TrailLayoutView trailLayoutView = TrailLayoutView.this;
                trailLayoutView.D = trailLayoutView.new h();
                TrailLayoutView.this.E = new LinearInterpolator();
                if (TrailLayoutView.this.C != null) {
                    TrailLayoutView.this.C.cancel();
                    TrailLayoutView.this.C = null;
                }
                TrailLayoutView trailLayoutView2 = TrailLayoutView.this;
                trailLayoutView2.C = ObjectAnimator.ofObject(trailLayoutView2.B, "move", TrailLayoutView.this.D, TrailLayoutView.this.B.f6619a, TrailLayoutView.this.B.f6620b);
                TrailLayoutView.this.C.setInterpolator(TrailLayoutView.this.E);
                TrailLayoutView.this.C.setDuration(TrailLayoutView.this.B.f6621c);
                TrailLayoutView.this.C.start();
                return;
            }
            List list = (List) message.obj;
            JSONArray jSONArray = new JSONArray();
            for (int i8 = 0; i8 < list.size() && i8 < 95; i8++) {
                try {
                    jSONArray.put(((double) ((Point) list.get(i8)).x) * 1.5d);
                } catch (JSONException e8) {
                    e8.printStackTrace();
                }
                jSONArray.put(((Point) list.get(i8)).y);
            }
            String strG = m.g(t3.c.TRAIL, jSONArray);
            Log.w("TrailLayoutView", "createJson:" + strG + "\n " + jSONArray);
            if (TrailLayoutView.this.f6606t != null) {
                TrailLayoutView.this.f6606t.k(strG);
            }
            TrailLayoutView.this.z();
        }
    }

    class b extends Thread {
        b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            float fT = TrailLayoutView.this.t();
            Log.e("TrailLayoutView", "轨迹飞行总长度：" + fT);
            int i7 = (int) (((float) TrailLayoutView.this.H) * fT);
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (int i8 = 0; i8 < TrailLayoutView.this.f6604r.size() && TrailLayoutView.this.f6612z; i8++) {
                if (i8 > 0) {
                    int i9 = i8 - 1;
                    Point point = new Point(((Point) TrailLayoutView.this.f6604r.get(i9)).x, ((Point) TrailLayoutView.this.f6604r.get(i9)).y);
                    Point point2 = new Point(((Point) TrailLayoutView.this.f6604r.get(i8)).x, ((Point) TrailLayoutView.this.f6604r.get(i8)).y);
                    int i10 = point.x;
                    int i11 = point.y;
                    TrailLayoutView.this.u(i10, i11, point2.x, point2.y);
                    int iU = (int) ((((int) TrailLayoutView.this.u(r9, r10, r11, r12)) / fT) * i7);
                    TrailLayoutView.this.G = iU;
                    TrailLayoutView.this.B.f6619a = point;
                    TrailLayoutView.this.B.f6620b = point2;
                    TrailLayoutView.this.B.f6621c = iU;
                    Message messageObtainMessage = TrailLayoutView.this.I.obtainMessage();
                    messageObtainMessage.what = 2;
                    TrailLayoutView.this.I.sendMessage(messageObtainMessage);
                    try {
                        Thread.sleep(TrailLayoutView.this.G);
                    } catch (InterruptedException e8) {
                        e8.printStackTrace();
                    }
                }
            }
            Log.e("TrailLayoutView", "计划程序时间：" + i7 + ",实际总时间：" + (System.currentTimeMillis() - jCurrentTimeMillis));
            TrailLayoutView.this.f6612z = false;
            TrailLayoutView.this.I.sendEmptyMessage(3);
        }
    }

    public interface c {
    }

    private static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Paint f6615a;

        private d() {
        }
    }

    public enum e {
        DRAW,
        ERASER
    }

    static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Point f6619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Point f6620b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f6621c;

        f() {
        }
    }

    private static class g extends d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Path f6622b;

        private g() {
            super();
        }
    }

    class h implements TypeEvaluator {
        h() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Point evaluate(float f7, Point point, Point point2) {
            Point point3 = new Point();
            point3.x = (int) (point.x + ((point2.x - r1) * f7));
            point3.y = (int) (point.y + (f7 * (point2.y - r6)));
            TrailLayoutView.this.setTrack(point3);
            return point3;
        }
    }

    public interface i {
        void k(String str);
    }

    public TrailLayoutView(Context context) {
        this(context, null);
    }

    private boolean r(float f7, float f8) {
        List list = this.f6604r;
        Point point = (Point) list.get(list.size() - 1);
        if (f7 < 0.0f || f8 < 0.0f || f7 >= this.f6601o || f8 >= this.f6602p || Math.abs(point.x - f7) <= 1.0f || Math.abs(point.y - f8) <= 1.0f) {
            return false;
        }
        this.f6604r.add(new Point((int) f7, (int) f8));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTrack(Point point) {
        this.f6610x = point.x;
        this.f6611y = point.y;
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public double u(float f7, float f8, float f9, float f10) {
        double dAbs = Math.abs(f7 - f9);
        double dAbs2 = Math.abs(f8 - f10);
        return Math.sqrt((dAbs * dAbs) + (dAbs2 * dAbs2));
    }

    private o v(Point point, Point point2) {
        o oVar = new o();
        float f7 = point.x - point2.x;
        float f8 = point.y - point2.y;
        double dPow = Math.pow(f7, 2.0d) + Math.pow(f8, 2.0d);
        if (dPow != 0.0d) {
            oVar.b(Math.sqrt(dPow));
        }
        oVar.c(f7 == 0.0f ? Float.NaN : f8 / f7);
        oVar.a(f8 > 0.0f ? o.a.UP : o.a.DOWN);
        oVar.d(f7);
        oVar.e(f8);
        return oVar;
    }

    private void w() {
        Paint paint = new Paint(5);
        this.f6587a = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f6587a.setFilterBitmap(true);
        Paint paint2 = this.f6587a;
        Paint.Join join = Paint.Join.ROUND;
        paint2.setStrokeJoin(join);
        Paint paint3 = this.f6587a;
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint(5);
        this.f6588b = paint4;
        paint4.setStyle(Paint.Style.FILL);
        this.f6588b.setFilterBitmap(true);
        this.f6588b.setStrokeJoin(join);
        this.f6588b.setStrokeCap(cap);
        this.f6598l = 16.0f;
        this.f6599m = 36.0f;
        this.f6587a.setStrokeWidth(16.0f);
        this.f6587a.setColor(getResources().getColor(R.color.yellow));
        this.f6588b.setStrokeWidth(this.f6598l);
        this.f6588b.setColor(getResources().getColor(R.color.colorAccent));
        this.f6597k = new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
        this.B = new f();
    }

    private void x() {
        this.f6593g = BitmapFactory.decodeResource(getResources(), R$drawable.map_drone);
        this.f6592f = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        this.f6594h = new Canvas(this.f6592f);
    }

    private void y() {
        List list = this.f6595i;
        if (list == null) {
            this.f6595i = new ArrayList(20);
        } else if (list.size() == 20) {
            this.f6595i.remove(0);
        }
        Path path = new Path(this.f6589c);
        Paint paint = new Paint(this.f6587a);
        g gVar = new g();
        gVar.f6622b = path;
        gVar.f6615a = paint;
        this.f6595i.add(gVar);
        this.f6600n = true;
    }

    public e getMode() {
        return this.f6603q;
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Log.w("TrailLayoutView", "createJson:" + getLeft() + " \t" + getTop() + " \t" + getRight() + " \t" + getBottom());
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.removeCallbacksAndMessages(null);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap bitmap = this.f6592f;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
        if (this.f6612z) {
            Log.i("TrailLayoutView", "droneX:" + this.f6610x + "; droneY:" + this.f6611y);
            Bitmap bitmap2 = this.f6593g;
            canvas.drawBitmap(bitmap2, this.f6610x - ((float) (bitmap2.getWidth() / 2)), this.f6611y - ((float) (this.f6593g.getHeight() / 2)), this.f6588b);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        this.f6601o = getWidth();
        this.f6602p = getHeight();
        Log.i("TrailLayoutView", "onSizeChanged:" + this.f6601o + "/" + this.f6602p);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        float x7 = motionEvent.getX();
        float y7 = motionEvent.getY();
        boolean zR = false;
        if (action == 0) {
            s();
            this.f6605s = new StringBuffer();
            this.f6604r.clear();
            this.f6590d = x7;
            this.f6591e = y7;
            if (this.f6589c == null) {
                this.f6589c = new Path();
            }
            this.f6589c.moveTo(x7, y7);
            this.I.removeCallbacksAndMessages(null);
            Point point = new Point();
            point.set((int) x7, (int) y7);
            this.f6604r.add(point);
            if (this.f6592f == null) {
                x();
            }
        } else if (action == 1) {
            Path path = this.f6589c;
            float f7 = this.f6590d;
            float f8 = this.f6591e;
            path.quadTo(f7, f8, (x7 + f7) / 2.0f, (y7 + f8) / 2.0f);
            this.f6594h.drawPath(this.f6589c, this.f6587a);
            invalidate();
            if (this.f6603q == e.DRAW || this.f6600n) {
                y();
            }
            for (int i7 = 0; i7 < this.f6604r.size(); i7++) {
                this.f6605s.append(((Point) this.f6604r.get(i7)).x);
                this.f6605s.append("-");
                this.f6605s.append(((Point) this.f6604r.get(i7)).y);
                this.f6605s.append(i7 % 8 == 0 ? "\n" : "\t");
            }
            Log.i("TrailLayoutView", "stringBuffer:" + this.f6605s.toString());
            Log.w("TrailLayoutView", "i_angle:" + this.f6604r.size());
            ArrayList arrayList = new ArrayList();
            int i8 = 0;
            while (i8 < this.f6604r.size() - 1) {
                Point point2 = (Point) this.f6604r.get(i8);
                i8++;
                arrayList.add(v(point2, (Point) this.f6604r.get(i8)));
            }
            Handler handler = this.I;
            handler.sendMessage(handler.obtainMessage(1, this.f6604r));
            this.f6589c.reset();
        } else if (action == 2) {
            double dU = u(this.f6590d, this.f6591e, x7, y7);
            int i9 = this.f6601o;
            if (dU > i9 / 30) {
                float f9 = this.f6598l;
                if (x7 < f9 / 2.0f) {
                    x7 = f9 / 2.0f;
                } else if (x7 > i9 - (f9 / 2.0f)) {
                    x7 = i9 - (f9 / 2.0f);
                }
                if (y7 < f9 / 2.0f) {
                    y7 = f9 / 2.0f;
                } else {
                    int i10 = this.f6602p;
                    if (y7 > i10 - (f9 / 2.0f)) {
                        y7 = i10 - (f9 / 2.0f);
                    }
                }
                Path path2 = this.f6589c;
                float f10 = this.f6590d;
                float f11 = this.f6591e;
                path2.quadTo(f10, f11, (x7 + f10) / 2.0f, (y7 + f11) / 2.0f);
                if (this.f6603q != e.ERASER || this.f6600n) {
                    zR = r(x7, y7);
                    this.f6594h.drawPath(this.f6589c, this.f6587a);
                    invalidate();
                    this.f6590d = x7;
                    this.f6591e = y7;
                }
            }
        }
        Log.i("TrailLayoutView", "onTouchEvent:" + x7 + "'" + y7 + " isEnableAdd:" + zR + " " + this.f6601o + " " + this.f6602p);
        return true;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (i7 == 4) {
            Handler handler = this.I;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            Log.w("TrailLayoutView", "createJson:" + getLeft() + " \t" + getTop() + " \t" + getRight() + " \t" + getBottom());
        }
    }

    public void s() {
        if (this.f6592f != null) {
            List list = this.f6595i;
            if (list != null) {
                list.clear();
            }
            List list2 = this.f6596j;
            if (list2 != null) {
                list2.clear();
            }
            this.f6600n = false;
            this.f6592f.eraseColor(0);
            invalidate();
        }
        this.f6612z = false;
    }

    public void setCallback(c cVar) {
    }

    public void setEraserSize(float f7) {
        this.f6599m = f7;
    }

    public void setMode(e eVar) {
        if (eVar != this.f6603q) {
            this.f6603q = eVar;
            if (eVar == e.DRAW) {
                this.f6587a.setXfermode(null);
                this.f6587a.setStrokeWidth(this.f6598l);
            } else {
                this.f6587a.setXfermode(this.f6597k);
                this.f6587a.setStrokeWidth(this.f6599m);
            }
        }
    }

    public void setPenAlpha(int i7) {
        this.f6587a.setAlpha(i7);
    }

    public void setPenColor(int i7) {
        this.f6587a.setColor(i7);
    }

    public void setPenRawSize(float f7) {
        this.f6599m = f7;
    }

    public void setSpeed(int i7) {
        this.f6608v = i7;
        this.f6609w = i7;
    }

    public void setTrailListener(i iVar) {
        this.f6606t = iVar;
    }

    public int t() {
        int iU = 0;
        if (this.f6604r.size() > 0) {
            for (int i7 = 1; i7 < this.f6604r.size(); i7++) {
                Point point = (Point) this.f6604r.get(i7 - 1);
                Point point2 = (Point) this.f6604r.get(i7);
                iU = (int) (((double) iU) + u(point.x, point.y, point2.x, point2.y));
            }
        }
        return iU;
    }

    public void z() {
        if (this.f6604r.size() > 0 && !this.f6612z) {
            this.f6612z = true;
            b bVar = new b();
            this.A = bVar;
            bVar.start();
        }
    }

    public TrailLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6603q = e.DRAW;
        this.f6604r = new ArrayList();
        this.f6605s = new StringBuffer();
        this.f6607u = 38;
        this.f6608v = 38;
        this.f6609w = 38;
        this.f6612z = false;
        this.C = null;
        this.F = 600;
        this.G = 600;
        this.H = 8;
        this.I = new a();
        setDrawingCacheEnabled(true);
        w();
    }
}
